# Přepočet vzorců otázky 03 v LibreOffice (bez okna).
# Spuštění: py-docai -I vzorce.py   (openpyxl a soffice; mezisoubory jdou do složky z proměnné PRAC)
# Data zaměstnanců čte z přípravy na praktickou zkoušku (prakticka/kod/04/overeni/zamestnanci.csv).
import openpyxl,re,os,subprocess,csv,pathlib
from openpyxl.worksheet.formula import ArrayFormula
ZDE=pathlib.Path(__file__).resolve(); MAT=ZDE.parents[4]
PRAC=os.environ.get('PRAC','/tmp/claude-1000/s/395981239741/scratchpad/prgt/topics/03')
F={'KDYŽ':'IF','SUMA':'SUM','PRŮMĚR':'AVERAGE','ČETNOSTI':'FREQUENCY','SVYHLEDAT':'VLOOKUP','VVYHLEDAT':'HLOOKUP','INDEX':'INDEX','POZVYHLEDAT':'MATCH','SOUČIN.MATIC':'MMULT','INVERZE':'MINVERSE','DETERMINANT':'MDETERM','SOUČIN.SKALÁRNÍ':'SUMPRODUCT',
'BUDHODNOTA':'FV','SOUČHODNOTA':'PV','POČET.OBDOBÍ':'NPER','ÚROKOVÁ.MÍRA':'RATE','PLATBA':'PMT','ZAOKROUHLIT':'ROUND','DPOČET':'DCOUNT','DSUMA':'DSUM','DPRŮMĚR':'DAVERAGE','DZÍSKAT':'DGET','SMODCH':'STDEVP'}
def en(f):
    o=[]
    for i,c in enumerate(re.split(r'("(?:[^"]|"")*")',f)):
        if i%2: o.append(c); continue
        c=re.sub(r'(?<=\d),(?=\d)','.',c).replace(';',',').replace('NEPRAVDA','FALSE').replace('PRAVDA','TRUE')
        o.append(re.sub(r'([A-ZÁČĎÉĚÍŇÓŘŠŤÚŮÝŽ][A-ZÁČĎÉĚÍŇÓŘŠŤÚŮÝŽ.0-9]*)\(',lambda m:F.get(m.group(1),m.group(1))+'(',c))
    return ''.join(o)
wb=openpyxl.Workbook(); wb.remove(wb.active); T=[]; n={}
def L(jm,data=None):
    ws=wb.create_sheet(jm)
    for k,v in (data or {}).items(): ws[k]=v
    return ws
def t(ws,f,cekam,kde=None,pole=None,tol=0.005):
    if not kde: n[ws.title]=n.get(ws.title,0)+1; kde=f'AA{n[ws.title]}'
    if pole: ws[pole.split(':')[0]]=ArrayFormula(pole,en(f)); kde=pole
    else: ws[kde]=en(f)
    T.append((ws.title,kde,f,cekam,tol))
# matice
w=L('matice',{'A1':1,'B1':2,'A2':3,'B2':4,'D1':5,'E1':6,'D2':7,'E2':8})
t(w,'=SOUČIN.MATIC(A1:B2;D1:E2)',[19,22,43,50],pole='G1:H2'); t(w,'=SOUČIN.MATIC(D1:E2;A1:B2)',[23,34,31,46],pole='G4:H5'); t(w,'=DETERMINANT(A1:B2)',-2)
w=L('soustava',{'A1':3,'B1':-2,'C1':2,'A2':5,'B2':3,'C2':-3,'A3':8,'B3':2,'C3':-3,'E1':12,'E2':1,'E3':3})
t(w,'=DETERMINANT(A1:C3)',-19); t(w,'=SOUČIN.MATIC(INVERZE(A1:C3);E1:E3)',[2,4,7],pole='G1:G3')
w=L('sklad',{'B6':64,'B7':32,'B8':128,'C6':4,'C7':6,'C8':8}); t(w,'=SOUČIN.SKALÁRNÍ(B6:B8;C6:C8)',1472)
w=L('vektor',{'C3':3,'D3':6,'D4':3,'D5':8}); t(w,'=D3:D5*C3',[18,9,24],pole='E3:E5')
# test 29 žáků (P92, list zadání)
B=[26,29,3,21,20,22,24,6,19,25,23,18,7,27,17,14,15,18,4,19,16,29,15,24,21,26,28,14,8]
w=L('test',{'A4':0,'B4':10,'C4':5,'A5':11,'B5':15,'C5':4,'A6':16,'B6':20,'C6':3,'A7':21,'B7':25,'C7':2,'A8':26,'B8':30,'C8':1,**{f'{"ABCDE"[i]}11':i+1 for i in range(5)},**{f'{"ABCDE"[i]}12':x for i,x in enumerate(('výborně','chvalitebně','dobře','dostatečně','nedostatečně'))},**{f'D{73+i}':i+1 for i in range(5)}})
zn=lambda b:5 if b<=10 else 4 if b<=15 else 3 if b<=20 else 2 if b<=25 else 1
for i,b in enumerate(B,18):
    w[f'B{i}']=b; t(w,f'=SVYHLEDAT(B{i};$A$4:$C$8;3;1)',zn(b),f'C{i}'); t(w,f'=KDYŽ(B{i}<=10;5;KDYŽ(B{i}<=15;4;KDYŽ(B{i}<=20;3;KDYŽ(B{i}<=25;2;1))))',zn(b),f'D{i}')
for f,c in (('=PRŮMĚR(B18:B46)',18.55),('=SUMA(B18:B46)',538),('=MEDIAN(B18:B46)',19),('=COUNTIF($C$18:$C$46;1)',6),('=SVYHLEDAT(19;$A$4:$C$8;3;1)',3),('=SVYHLEDAT(15;$A$4:$C$8;3;1)',4),('=SVYHLEDAT(26;$A$4:$C$8;3;1)',1),('=SVYHLEDAT(19;$A$4:$C$8;3;0)','#N/A'),('=VVYHLEDAT(C18;$A$11:$E$12;2;0)','výborně')): t(w,f,c)
t(w,'=ČETNOSTI(C18:C46;D73:D77)',[6,7,7,4,5],pole='E73:E77')
# finance
w=L('finance')
for f,c in (('=BUDHODNOTA(7,5%;12;0;-100000)',238177.96),('=100000*1,075^12',238177.96),('=SOUČHODNOTA(8%;25;0;1000000)',-146017.90),('=POČET.OBDOBÍ(5%;0;-10000;20000)',14.21),('=ÚROKOVÁ.MÍRA(8;0;-500000;800000)*100',6.05),('=BUDHODNOTA(6%/12;24;-1000;-10000;1)',36830.71),
 ('=BUDHODNOTA(6%/12;24;-1000;-10000)',36703.55),('=BUDHODNOTA(2,5%/12;12;-1000)',12138.46),('=BUDHODNOTA(6%;24;0;-10000)',40489.35),('=BUDHODNOTA(6%/12;24;0;-10000)',11271.60),('=10000*1,05^14',19799.32),('=PLATBA(6%/12;12;100000)',-8606.64),('=-12*PLATBA(6%/12;12;100000)',103279.72),('=POČET.OBDOBÍ(5%;0;10000;20000)','#NUM!')): t(w,f,c)
# splátkový kalendář
w=L('splatky',{'F1':100000}); t(w,'=-PLATBA(6%/12;12;100000)',8606.64,'B1')
OC={1:(500,8106.64,91893.36),2:(459.47,8147.18,83746.18),12:(42.82,8563.82,0)}
for i in range(1,13):
    r=i+1; o=OC.get(i,(None,)*3); z='F1' if i==1 else f'E{r-1}'
    t(w,f'={z}*0,5%',o[0],f'C{r}'); t(w,f'=$B$1-C{r}',o[1],f'D{r}'); t(w,f'={z}-D{r}',o[2],f'E{r}')
# zaměstnanci
Z=list(csv.reader(open(MAT/'prakticka/kod/04/overeni/zamestnanci.csv',encoding='utf-8'),delimiter=';')); w=L('zam')
for i,r in enumerate(Z,1):
    for j,x in enumerate(r,1): w.cell(i,j,float(x) if re.fullmatch(r'\d+',x) else x)
for i,x in enumerate(('Oddělení','Funkce','elektro','dělník')): w[f'{"LM"[i%2]}{1+i//2}']=x
for f,c in (('=SUMIFS(G2:G31;C2:C31;"elektro";F2:F31;"dělník")',92100),('=DSUMA(A1:I31;"Plat";L1:M2)',92100),('=COUNTIFS(C2:C31;"elektro";F2:F31;"dělník")',7),('=AVERAGEIF(F2:F31;"dělník";G2:G31)',13214.29),('=PRŮMĚR(G2:G31)',16963.33),('=MEDIAN(G2:G31)',16300),('=COUNTIF(G2:G31;"<=15000")',15),('=COUNTIF(G2:G31;">=17600")',15),
 ('=(SUMA(G2:G31)-35000+1000000)/30',49130),('=LARGE(G2:G31;2)',22000),('=(13214,29+19475+18160+35000+15000+21040)/6',20314.88)): t(w,f,c)
# rozšířený filtr, souhrny a kontingenční tabulka nad stejnými daty
for i,x in enumerate(('Funkce','Plat','Délka praxe')): w[f'{"OPQ"[i]}1']=x
for k,x in {'O2':'dělník','P2':'>13000','O3':'dělník','Q3':'<15'}.items(): w[k]=x
for f,c in (('=DPOČET(A1:I31;"Plat";O1:Q3)',12),('=COUNTIFS(F2:F31;"dělník";G2:G31;">13000";I2:I31;"<15")',4),('=COUNTIFS(F2:F31;"dělník";G2:G31;">13000")',8),('=COUNTIFS(F2:F31;"dělník";I2:I31;"<15")',8),('=SUMA(G2:G31)',508900),('=SUMIF(C2:C31;"elektro";G2:G31)',150600),('=AVERAGEIF(C2:C31;"elektro";G2:G31)',15060),('=SUMIF(C2:C31;"elektro";H2:H31)',9),('=100*SUMIF(C2:C31;"elektro";G2:G31)/SUMA(G2:G31)',29.59)): t(w,f,c)
for o,l,u in (('dělník',14,13214.29),('mistr',4,19475),('referent',5,18160),('ředitel',1,35000),('sekretářka',1,15000),('vedoucí oddělení',5,21040)): t(w,f'=COUNTIF(F2:F31;"{o}")',l); t(w,f'=AVERAGEIF(F2:F31;"{o}";G2:G31)',u)
for o,r in {'elektro':(8,1,1),'požární':(4,1,0),'ředitelství':(1,1,0),'sanita':(1,0,2),'stavební':(2,2,1),'strojní':(4,1,0)}.items():
    for v,c in zip(('SŠ','VŠ','ZŠ'),r): t(w,f'=COUNTIFS(C2:C31;"{o}";E2:E31;"{v}")',c)
# databázové funkce (P56, list zdroj)
w=L('db')
for i,r in enumerate((('Prostředek','staří','cena','spotřeba','najeto','jméno','rok výroby'),('auto',20,400,5,10000,'Škoda',2024),('moto',10,1500,4,20000,'KTM',2023),('kolo',15,8000,0,30000,'Favorit',2022),('auto',5,2000,5,100000,'Fiat',2021),('auto',7,4000,6,40000,None,2020),('moto',15,10000,7,50000,'Yamaha',2019),('kolo',10,5000,0,60000,'Merida',2018)),4):
    for j,x in enumerate(r,2): w.cell(i,j,x)
for k,x in {'P4':'Prostředek','Q4':'cena','P5':'auto','Q5':'>500','P7':'Prostředek','Q7':'cena','P8':'auto','Q8':'>2500'}.items(): w[k]=x
for f,c in (('=DSUMA($B$4:$H$11;"cena";P4:Q5)',6000),('=DPRŮMĚR($B$4:$H$11;"spotřeba";P4:Q5)',5.5),('=DPOČET($B$4:$H$11;"cena";P4:Q5)',2),('=DZÍSKAT($B$4:$H$11;"cena";P7:Q8)',4000)): t(w,f,c)
# souhrn rozvozu zboží (P50, list Příklad)
w=L('rozvoz')
for r,x in zip((22,23,24,25,27,28,29,31,32,33,35,36,37),(5,50,200,100,20,80,100,20,65,10,20,75,10)): w[f'C{r}']=x
for k,f,c in (('C26','=SUBTOTAL(9;C22:C25)',355),('C30','=SUBTOTAL(9;C27:C29)',200),('C34','=SUBTOTAL(9;C31:C33)',95),('C38','=SUBTOTAL(9;C35:C37)',105),('C39','=SUBTOTAL(9;C22:C37)',755)): t(w,f,c,k)
# vážený průměr a směrodatná odchylka
w=L('ruzne',{'A2':1,'A3':2,'A4':4,'B2':6,'B3':3,'B4':1,'C1':3,'C2':3,'C3':3,'C4':3,'D1':1,'D2':1,'D3':5,'D4':5}); t(w,'=SOUČIN.SKALÁRNÍ(A2:A4;B2:B4)/SUMA(B2:B4)',1.6); t(w,'=PRŮMĚR(A2:A4)',2.33); t(w,'=SMODCH(C1:C4)',0); t(w,'=SMODCH(D1:D4)',2)
p=pathlib.Path(PRAC)/'prac'; p.mkdir(parents=True,exist_ok=True); wb.save(p/'o.xlsx')
e={k:v for k,v in os.environ.items() if k not in('DISPLAY','WAYLAND_DISPLAY')}
subprocess.run(['soffice',f'-env:UserInstallation=file://{PRAC}/lo','--headless','--convert-to','xlsx:Calc MS Excel 2007 XML','--outdir',str(p/'v'),str(p/'o.xlsx')],env=e,check=True,capture_output=True,timeout=55)
r=openpyxl.load_workbook(p/'v'/'o.xlsx',data_only=True); zle=0
for l,k,f,c,tol in T:
    if ':' in k: x=[b.value for a in r[l][k] for b in a]
    else: x,c=[r[l][k].value],[c]
    for y,z in zip(x,c):
        if not (z is None or y==z or isinstance(z,(int,float)) and isinstance(y,(int,float)) and abs(y-z)<=tol): zle+=1; print('NESEDÍ',l,k,f,'vyšlo',y,'čekáno',z)
print(len(T),'vzorců, neshod',zle)
