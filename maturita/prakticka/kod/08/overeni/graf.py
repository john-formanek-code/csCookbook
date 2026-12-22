"""Pořadí kategorií v pruhovém grafu z P70, s. 4: tři varianty na třech snímcích.
Spuštění: py-docai graf.py výstup.pptx"""
import sys
from pptx import Presentation
from pptx.util import Inches
from pptx.chart.data import CategoryChartData
from pptx.enum.chart import XL_CHART_TYPE
p=Presentation()
def g(kat,rev):
    T={'A':(25,15,18),'B':(20,13,15),'C':(32,14,23),'D':(27,17,20)}
    cd=CategoryChartData(); cd.categories=['Kategorie '+x for x in kat]
    for i,n in enumerate(('Excel','PowerPoint','Word')): cd.add_series(n,[T[k][i] for k in kat])
    s=p.slides.add_slide(p.slide_layouts[5]); s.shapes.title.text=f'{kat} obraceno={rev}'
    c=s.shapes.add_chart(XL_CHART_TYPE.BAR_CLUSTERED,Inches(1),Inches(2),Inches(8),Inches(4.5),cd).chart; c.has_legend=True
    c.category_axis.reverse_order=rev
g('ABCD',False); g('ABCD',True); g('DCBA',False); p.save(sys.argv[1])
