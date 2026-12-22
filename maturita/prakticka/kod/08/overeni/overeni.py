"""Kontrola k tématu 08: dědění formátu z předlohy a co je uvnitř souboru .pptx s vloženým grafem.
Spuštění: py-docai overeni.py <pracovní složka>"""
import sys, os, zipfile, io
from pptx import Presentation
from pptx.util import Pt, Inches
from pptx.dml.color import RGBColor
from pptx.chart.data import CategoryChartData
from pptx.enum.chart import XL_CHART_TYPE
from lxml import etree
import openpyxl

d = sys.argv[1]; os.makedirs(d, exist_ok=True)
A = '{http://schemas.openxmlformats.org/drawingml/2006/main}'
P = '{http://schemas.openxmlformats.org/presentationml/2006/main}'

p = Presentation()
for t in ('prvni', 'druhy', 'treti'):
    s = p.slides.add_slide(p.slide_layouts[1]); s.shapes.title.text = t; s.placeholders[1].text = 'text'
# třetí snímek: ruční formát nadpisu (zelená)
r = p.slides[2].shapes.title.text_frame.paragraphs[0].runs[0]
r.font.color.rgb = RGBColor(0, 128, 0)
# předloha: nadpisy modře a tučně
ts = p.slide_master.element.find(f'{P}txStyles/{P}titleStyle/{A}lvl1pPr/{A}defRPr')
ts.set('b', '1')
for f in ts.findall(A + 'solidFill'): ts.remove(f)
f = etree.SubElement(ts, A + 'solidFill'); etree.SubElement(f, A + 'srgbClr').set('val', '0000FF'); ts.insert(0, f)
# graf vložený i se sešitem (údaje z tabulky v P70, s. 4)
cd = CategoryChartData(); cd.categories = ['Kategorie ' + x for x in 'ABCD']
for n, v in (('Excel', (25, 20, 32, 27)), ('PowerPoint', (15, 13, 14, 17)), ('Word', (18, 15, 23, 20))): cd.add_series(n, v)
s = p.slides.add_slide(p.slide_layouts[5]); s.shapes.title.text = 'graf'
s.shapes.add_chart(XL_CHART_TYPE.BAR_CLUSTERED, Inches(1), Inches(2), Inches(8), Inches(4.5), cd)
f = os.path.join(d, 'test.pptx'); p.save(f)
z = zipfile.ZipFile(f); emb = [n for n in z.namelist() if 'embeddings' in n]
print('uvnitř souboru:', emb)
wb = openpyxl.load_workbook(io.BytesIO(z.read(emb[0]))); print([[c.value for c in r] for r in wb.active.iter_rows()])
for i in (1, 2, 3):
    x = z.read(f'ppt/slides/slide{i}.xml').decode(); print('snímek', i, 'vlastní barva v souboru:', 'srgbClr' in x)
