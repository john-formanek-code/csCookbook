# Přepočet všech vzorců kapitoly 04 v LibreOffice.
# Spuštění: py-docai -I vzorce.py   (potřebuje openpyxl a soffice; mezisoubory jdou do složky z proměnné PRAC)
import openpyxl,re,os,sys,subprocess,datetime,glob,csv,pathlib
from openpyxl.worksheet.formula import ArrayFormula
ZDE=pathlib.Path(__file__).resolve().parent; KOD=ZDE.parent; TEX=ZDE.parents[2]/'otazky'/'04'
PRAC=os.environ.get('PRAC','/tmp/claude-1000/s/395981239741/scratchpad/prt/topics/04/prac/overeni'); PROFIL=os.environ.get('PROFIL','/tmp/claude-1000/s/395981239741/scratchpad/prt/topics/04/lo')
F={'KDYŽ':'IF','A':'AND','NEBO':'OR','SUMA':'SUM','PRŮMĚR':'AVERAGE','ČETNOSTI':'FREQUENCY','POČET':'COUNT','POČET2':'COUNTA','SVYHLEDAT':'VLOOKUP','INDEX':'INDEX','POZVYHLEDAT':'MATCH',
'NEPŘÍMÝ.ODKAZ':'INDIRECT','SOUČIN.MATIC':'MMULT','INVERZE':'MINVERSE','DETERMINANT':'MDETERM','SOUČIN.SKALÁRNÍ':'SUMPRODUCT','HODNOTA.NA.TEXT':'TEXT','ČÁST':'MID','ZLEVA':'LEFT','ZPRAVA':'RIGHT','DÉLKA':'LEN',
'VELKÁ':'UPPER','HODNOTA':'VALUE','DNES':'TODAY','DEN':'DAY','MĚSÍC':'MONTH','ROK':'YEAR','DATUM':'DATE','DENTÝDNE':'WEEKDAY','ZAOKROUHLIT':'ROUND','CELÁ.ČÁST':'INT','BUDHODNOTA':'FV','SOUČHODNOTA':'PV',
'POČET.OBDOBÍ':'NPER','ÚROKOVÁ.MÍRA':'RATE','PLATBA':'PMT','PLATBA.ÚROK':'IPMT','PLATBA.ZÁKLAD':'PPMT','DPOČET':'DCOUNT','DPOČET2':'DCOUNTA','DSUMA':'DSUM','DPRŮMĚR':'DAVERAGE','DZÍSKAT':'DGET','ODMOCNINA':'SQRT'}
def en(f):
    o=[]
    for i,c in enumerate(re.split(r'("(?:[^"]|"")*")',f)):
        if i%2: o.append(c); continue
        c=re.sub(r'(?<=\d),(?=\d)','.',c).replace(';',',').replace('NEPRAVDA','FALSE').replace('PRAVDA','TRUE')
        o.append(re.sub(r'([A-ZÁČĎÉĚÍŇÓŘŠŤÚŮÝŽ][A-ZÁČĎÉĚÍŇÓŘŠŤÚŮÝŽ.0-9]*)\(',lambda m:F.get(m.group(1),m.group(1))+'(',c))
    return ''.join(o)
wb=openpyxl.Workbook(); wb.remove(wb.active); T=[]; n={}
def list_(jm,data=None):
    ws=wb.create_sheet(jm)
    for k,v in (data or {}).items(): ws[k]=v
    return ws
def t(ws,f,cekam,kde=None,pole=None,tol=0.005):
    if not kde: n[ws.title]=n.get(ws.title,0)+1; kde=f'AA{n[ws.title]}'
    if pole: ws[pole.split(':')[0]]=ArrayFormula(pole,en(f)); kde=pole
    else: ws[kde]=en(f)
    T.append((ws.title,kde,f,cekam,tol))
def rad(jm): return list(csv.reader(open(ZDE/jm,encoding='utf-8'),delimiter=';'))
num=lambda x:float(x) if re.fullmatch(r'-?\d+(\.\d+)?',x) else x
# --- obilí
w=list_('obili',{'B1':8.5,'B2':0.005,'A5':100,'A6':150,'A7':400,'A8':80,'B5':200,'B6':800,'B7':1000,'B8':1500})
V={l.split('  ')[0].strip():l.split('  ',1)[1].strip() for x in ('obili','energie','slevy','rodne-cislo') for l in open(KOD/f'{x}.txt',encoding='utf-8') if l.strip()}
def soubor(jm): return [l.rstrip('\n').split('  ',1) for l in open(KOD/jm,encoding='utf-8') if l.strip()]
def posun(f,d): return re.sub(r'(?<![A-Z$])(\$?[A-Z]{1,2})(\d+)(?![\d(])',lambda m:m.group(1)+str(int(m.group(2))+d),f)
ob=dict(soubor('obili.txt'))
for i,(p,b,v) in enumerate(((.01,850,841.5),(.04,1275,1224),(.05,3400,3230),(.075,680,629))):
    for k,c in (('C5',p),('D5',b),('E5',v)): t(w,posun(ob[k],i),c,k[0]+str(5+i))
t(w,ob['E9'],5924.5,'E9'); t(w,'=SUMA(E5:E8)/2',2962.25); t(w,'="Celkem "&E9&" t"','Celkem 5924,5 t')
# --- H4 TOP5
P=[[193,699,-3,699,8429,1068,10479,10538,10681,8400],[86,86,1901,132,2930,1881,441,9174,2725,5721],[196,196,1786,2624,1900,2136,16800,1142,4,3591],[-3,733,1848,1867,699,8429,295,3591,8730,86],[84,1173,2860,10487,1068,9133,1140,441,1686,2038]]
C=[5921,23884,23577,61127,54280,57129,68862,62161,61074,41378]
w=list_('TOP5',{'D11':24.25})
for i,r in enumerate(P):
    for j,x in enumerate(r): w.cell(4+i,3+j,x)
    w.cell(4+i,13,sum(r))
for j,x in enumerate(C): w.cell(9,3+j,x)
w.cell(9,13,sum(C))
t(w,'=C4*$D$11',4680.25); t(w,'=C4/C$9',193/5921,tol=1e-6); t(w,'=C4/$C$9',193/5921,tol=1e-6); t(w,'=M4/M$9',0.1114,tol=5e-5)
from openpyxl.workbook.defined_name import DefinedName
wb.defined_names['Kurz']=DefinedName('Kurz',attr_text="TOP5!$D$11"); t(w,'=C4*Kurz',4680.25)
# --- energie
w=list_('energie',{'D1':.08,'D2':1.35,'D3':.1,'D4':.02}); D=rad('energie.csv'); eg=dict(soubor('energie.txt'))
OC={'Tesco':(60480,51520,83700,1674,85374),'Modeta':(864000,736000,1026000,0,1026000),'Alfatex':(540000,460000,567000,56700,623700),'ICOM':(162000,138000,218700,0,218700)}
for i,(f,s,e) in enumerate(D):
    r=7+i; w[f'A{r}']=f; w[f'B{r}']=int(s); w[f'E{r}']=int(e)
    for k,z in zip('CDFGH',(0,1,2,3,4)): t(w,posun(eg[k+'7'],i),OC[f][z] if f in OC else None,f'{k}{r}')
t(w,'=SUMA(H7:H23)',10408419,'H24'); t(w,'=E7*$D$2',83700); t(w,'=E12*$D$2*$D$4',4374)
# --- slevy
w=list_('slevy',{'L4':datetime.date(2005,4,20),'F5':.2,'F6':.4}); D=rad('slevy.csv'); sl=dict(soubor('slevy.txt'))
OC={3:(600,4,6,9,240),19:(4920,5,4.8,7.2,1968),7:(2800,10,2.8,11.2,560),1:(1300,11,0,6.5,0)}
for i,(d,c,k) in enumerate(D):
    r=11+i; w[f'C{r}']=datetime.date.fromisoformat(d); w[f'D{r}']=float(c); w[f'E{r}']=int(k)
    for s,z in zip('FGHIJ',range(5)): t(w,posun(sl[s+'11'],i),OC[i+1][z] if i+1 in OC else None,f'{s}{r}')
t(w,'=SUMA(F11:F30)',33536.8,'F31'); t(w,'=SUMA(J11:J30)',4270,'J31'); t(w,sl['J32'],.1273,'J32',tol=5e-5)
t(w,'=D11*E11',1300); t(w,'=D12*E12',614.4); t(w,'=C11-$L$4',11); t(w,'=C11+14','2005-05-15')
# --- objednávka a sklad
w=list_('Sklad'); 
for i,(a,c) in enumerate(((1,230),(2,387),(3,456),(4,121),(5,155),(6,225),(7,87),(8,65),(9,280),(10,80),(11,58),(12,522),(13,44)),3): w[f'A{i}']=a; w[f'D{i}']=c
w['C14']='MATICE'; w['C11']='PATKA'; w['C12']='NOHA'
w=list_('Formular',{'O12':9,'M19':3,'A11':1,'A12':2,'A13':3,'A14':4,'A15':5,'B11':.2,'B12':.3,'B13':.4,'B14':.5,'B15':.75,'P1':1,'P2':10,'P3':50,'Q1':0,'Q2':.05,'Q3':.1,'O13':500})
S='SVYHLEDAT(O12;Sklad!$A$2:$D$77;4;NEPRAVDA)'
t(w,'='+S,280); t(w,'=SVYHLEDAT(M19;$A$11:$B$15;2;NEPRAVDA)',.4); t(w,f'=IFERROR({S};"neznámý výrobek")',280); t(w,f'=IFERROR({S};"neznámý výrobek")'.replace('O12','O13'),'neznámý výrobek'); t(w,'='+S.replace('O12','O13'),'#N/A')
t(w,'=SVYHLEDAT(O12;Sklad!A2:D77;4;)',280); t(w,'=SVYHLEDAT(49;$P$1:$Q$3;2;PRAVDA)',.05); t(w,'=SVYHLEDAT(50;$P$1:$Q$3;2;PRAVDA)',.1)
t(w,'=INDEX(Sklad!A2:A77;POZVYHLEDAT("NOHA";Sklad!C2:C77;0))',10)
# --- rodné číslo
rc=soubor('rodne-cislo.txt'); w=list_('rc')
OC=[('736028/5163','7360285163','v pořádku',60,'žena',10,73,1973,'1973-10-28'),('050622/3223','0506223223','v pořádku',6,'muž',6,5,2005,'2005-06-22'),('025313/1249','0253131249','chyba',53,'žena',3,2,2002,'2002-03-13')]
for i,o in enumerate(OC):
    w[f'A{2+i}']=o[0]
    for (k,f),c in zip(rc,o[1:]): t(w,posun(f,i),c,f'{k[0]}{2+i}')
t(w,'=KDYŽ(ČÁST(A2;3;2)>50;"žena";"muž")','žena'); t(w,'=KDYŽ(ČÁST(A3;3;2)>50;"žena";"muž")','žena'); t(w,'=KDYŽ(HODNOTA(ČÁST(A2;3;2))>50;"žena";"muž")','žena'); t(w,'=KDYŽ(HODNOTA(ČÁST(A3;3;2))>50;"žena";"muž")','muž')
# --- finance
w=list_('finance')
for f,c in (('=BUDHODNOTA(7,5%;12;0;-100000)',238177.96),('=SOUČHODNOTA(8%;25;0;1000000)',-146017.90),('=POČET.OBDOBÍ(5%;0;-10000;20000)',14.2067),('=ÚROKOVÁ.MÍRA(8;0;-500000;800000)',.0605),
 ('=BUDHODNOTA(6%/12;24;-1000;-10000;1)',36830.71),('=BUDHODNOTA(6%/12;24;-1000;-10000)',36703.55),('=BUDHODNOTA(2,5%/12;12;-1000)',12138.46),('=PLATBA(6%/12;12;100000)',-8606.64),('=PLATBA.ÚROK(6%/12;1;12;100000)',-500),('=PLATBA.ZÁKLAD(6%/12;1;12;100000)',-8106.64),
 ('=PLATBA.ÚROK(6%/12;2;12;100000)',-459.47),('=-12*PLATBA(6%/12;12;100000)',103279.72),('=ROUNDUP(POČET.OBDOBÍ(5%;0;-10000;20000);0)',15),('=10000*1,05^14',19799.32),('=BUDHODNOTA(0,075;12;;-100000)',238177.96),
 ('=BUDHODNOTA(6%;24;0;-10000)',40489.35),('=BUDHODNOTA(6%/12;24;0;-10000)',11271.60),('=POČET.OBDOBÍ(5%;0;10000;20000)','#NUM!'),
 ('=-2^2',4),('=ZAOKROUHLIT(1284;-2)',1300),('=ZAOKROUHLIT(-14,2;0)',-14),('=ROUNDUP(14,2;0)',15),('=ROUNDUP(-14,2;0)',-15),('=ROUNDDOWN(-14,2;0)',-14),('=CELÁ.ČÁST(-14,2)',-15),
 ('=1/0','#DIV/0!'),('="abc"+1','#VALUE!'),('=DATUM(1973;10;28)','1973-10-28')): t(w,f,c,tol=1e-18 if 'e-17' in str(c) else 5e-3 if abs(c if isinstance(c,(int,float)) else 1)>1 else 5e-5)
# --- matice
w=list_('matice',{'A1':3,'B1':-2,'C1':2,'A2':5,'B2':3,'C2':-3,'A3':8,'B3':2,'C3':-3,'E1':12,'E2':1,'E3':3})
t(w,'=DETERMINANT(A1:C3)',-19); t(w,'=SOUČIN.MATIC(INVERZE(A1:C3);E1:E3)',[2,4,7],pole='G1:G3'); t(w,'=SOUČIN.MATIC(A1:C3;E1:E3)',[3*12-2+6,60+3-9,96+2-9],pole='H1:H3'); t(w,'=SOUČIN.MATIC(E1:E3;INVERZE(A1:C3))','#VALUE!')
w=list_('sklad2',{'C3':3,'D3':6,'D4':3,'D5':8}); 
for i,(a,b) in enumerate(((64,4),(32,6),(1024,1),(2048,1),(512,2),(256,4),(128,8)),6): w[f'B{i}']=a; w[f'C{i}']=b
t(w,'=SOUČIN.SKALÁRNÍ(B6:B12;C6:C12)',6592)
w=list_('vektor',{'C3':3,'D3':6,'D4':3,'D5':8}); t(w,'=D3:D5*C3',[18,9,24],pole='E3:E5')
# --- zaměstnanci
w=list_('zam'); Z=rad('zamestnanci.csv')
for i,r in enumerate(Z,1):
    for j,x in enumerate(r,1): w.cell(i,j,num(x) if i>1 else x)
for i,(a,b) in enumerate(((0,'A'),(2,'B'),(5,'C'),(10,'D'),(20,'E'),(30,'F'),(40,'G')),2): w[f'L{i}']=a; w[f'M{i}']=b
sk=re.sub(r'\s+','',open(KOD/'skupina.txt',encoding='utf-8').read()); g=lambda p:'GFEDCBA'[[p>=40,p>=30,p>=20,p>=10,p>=5,p>=2,True].index(True)]
for i in range(30):
    p=float(Z[i+1][8]); t(w,posun(sk,i),g(p),f'J{i+2}'); t(w,posun('=SVYHLEDAT(I2;$L$2:$M$8;2;PRAVDA)',i) if i else '=SVYHLEDAT(I2;$L$2:$M$8;2;PRAVDA)',g(p),f'K{i+2}')
for f,c in (('=COUNTIFS(F2:F31;"dělník";G2:G31;">13000";I2:I31;"<15")',4),('=COUNTIFS(F2:F31;"dělník";G2:G31;">13000")',8),('=COUNTIFS(F2:F31;"dělník";I2:I31;"<15")',8),('=COUNTIF(F2:F31;"dělník")',14),('=COUNTIF(C2:C31;"elektro")',10),
 ('=SUMIF(C2:C31;"elektro";G2:G31)',150600),('=SUMIFS(G2:G31;C2:C31;"elektro";F2:F31;"dělník")',92100),('=AVERAGEIF(F2:F31;"dělník";G2:G31)',13214.29),('=MAX(G2:G31)',35000),('=MIN(G2:G31)',12000),('=LARGE(G2:G31;2)',22000),('=RANK(G2;$G$2:$G$31)',4),
 ('=SUBTOTAL(9;G2:G31)',508900),('=PRŮMĚR(G2:G31)',16963.33),('=MEDIAN(G2:G31)',16300),('=SUMIF(F2:F31;"dělník";G2:G31)',185000),('=COUNTIF(F2:F31;"referent")',5),('=SUMA(H2:H31)',27),('=G2>20000',True),('=SUMIF(C2:C31;"elektro";G2:G31)/SUMA(G2:G31)',.2959)): t(w,f,c)
for o,l,d,u in (('elektro',10,9,15060),('požární',5,2,17060),('ředitelství',2,4,25000),('sanita',3,3,16733.33),('stavební',5,3,17660),('strojní',5,6,16900)):
    t(w,f'=COUNTIF(C2:C31;"{o}")',l); t(w,f'=SUMIF(C2:C31;"{o}";H2:H31)',d); t(w,f'=AVERAGEIF(C2:C31;"{o}";G2:G31)',u)
for o,l,u in (('dělník',14,13214.29),('mistr',4,19475),('referent',5,18160),('ředitel',1,35000),('sekretářka',1,15000),('vedoucí oddělení',5,21040)): t(w,f'=COUNTIF(F2:F31;"{o}")',l); t(w,f'=AVERAGEIF(F2:F31;"{o}";G2:G31)',u)
KT={'dělník':(0,1,4,4,5,0,0),'mistr':(0,1,1,0,1,1,0),'referent':(1,0,1,1,1,1,0),'ředitel':(0,0,0,0,0,1,0),'sekretářka':(0,0,0,1,0,0,0),'vedoucí oddělení':(0,1,0,1,2,1,0)}
for f,r in KT.items():
    for s,c in zip('ABCDEFG',r): t(w,f'=COUNTIFS(F2:F31;"{f}";J2:J31;"{s}")',c)
for o,r in {'elektro':(8,1,1),'požární':(4,1,0),'ředitelství':(1,1,0),'sanita':(1,0,2),'stavební':(2,2,1),'strojní':(4,1,0)}.items():
    for s,c in zip(('SŠ','VŠ','ZŠ'),r): t(w,f'=COUNTIFS(C2:C31;"{o}";E2:E31;"{s}")',c)
# --- COUNTIF z nápovědy
w=list_('ovoce',{'A2':'jablka','A3':'pomeranče','A4':'broskve','A5':'jablka','B2':32,'B3':54,'B4':75,'B5':86})
for f,c in (('=COUNTIF(A2:A5;"jablka")',2),('=COUNTIF(B2:B5;">55")',2),('=COUNTIF(B2:B5;"<>"&B4)',3),('=COUNTIFS(B2:B5;">=32";B2:B5;"<=85")',3),('=COUNTIF(A2:A5;"*")',4),('=SUMIF(A2:A5;"jablka";B2:B5)',118),('=COUNTIF(A2:A5;"?????es")',0),('=COUNTIF(B2:B5;">=32")-COUNTIF(B2:B5;">85")',3)): t(w,f,c)
# --- četnosti
w=list_('cetnosti',{'B27':1,'B28':2,'B29':3,'B30':4,'B31':5})
for i,r in enumerate(rad('cetnosti.csv'),15):
    for j,x in enumerate(r,2): w.cell(i,j,int(x))
t(w,'=ČETNOSTI(B15:G24;B27:B31)',[9,10,15,12,14],pole='C27:C31')
# --- databázové funkce
w=list_('db')
for i,r in enumerate((('Prostředek','staří','cena','spotřeba','najeto','jméno','rok výroby'),('auto',20,400,5,10000,'Škoda',2024),('moto',10,1500,4,20000,'KTM',2023),('kolo',15,8000,0,30000,'Favorit',2022),('auto',5,2000,5,100000,'Fiat',2021),('auto',7,4000,6,40000,None,2020),('moto',15,10000,7,50000,'Yamaha',2019),('kolo',10,5000,0,60000,'Merida',2018)),4):
    for j,x in enumerate(r,2): w.cell(i,j,x)
w['P4']='Prostředek'; w['Q4']='cena'; w['P5']='auto'; w['Q5']='>500'; w['P13']='Prostředek'; w['Q13']='cena'; w['P14']='auto'; w['Q14']='>2500'
for f,c in (('DMAX','spotřeba'),6),(('DPRŮMĚR','spotřeba'),5.5),(('DSUMA','cena'),6000),(('DPOČET','cena'),2),(('DPOČET2','jméno'),1): t(w,f'={f[0]}($B$4:$H$11;"{f[1]}";P4:Q5)',c)
t(w,'=DZÍSKAT($B$4:$H$11;"cena";P13:Q14)',4000)
# --- rozvoz zboží (řádky 22-39 školního sešitu)
w=list_('rozvoz')
for r,x in zip((22,23,24,25,27,28,29,31,32,33,35,36,37),(5,50,200,100,20,80,100,20,65,10,20,75,10)): w[f'C{r}']=x
for k,f,c in (('C26','=SUBTOTAL(9;C22:C25)',355),('C30','=SUBTOTAL(9;C27:C29)',200),('C34','=SUBTOTAL(9;C31:C33)',95),('C38','=SUBTOTAL(9;C35:C37)',105),('C39','=SUBTOTAL(9;C22:C37)',755),('C40','=SUMA(C22:C38)',1510)): t(w,f,c,k)
# --- drobnosti
w=list_('ruzne',{'A5':'Dnes je pěkný den.','B1':1,'C1':2,'D1':3,'A2':1,'A3':2,'A4':3,'C31':168,'C32':250,'C33':50})
for f,c in (('=DÉLKA(A5)',18),('=ZLEVA(A5;7)','Dnes je'),('=ZPRAVA(A5;4)','den.'),('=ČÁST(A5;9;5)','pěkný'),('=VELKÁ(A5)','DNES JE PĚKNÝ DEN.'),('=$A2*B$1',1),('=$A4*D$1',9),
 ('=KDYŽ(C31>200;"velké";KDYŽ(C31<100;"malé";"mezi"))','mezi'),('=KDYŽ(C32>200;"velké";KDYŽ(C32<100;"malé";"mezi"))','velké'),('=KDYŽ(C33>200;"velké";KDYŽ(C33<100;"malé";"mezi"))','malé'),('=KDYŽ(C31>200;"velké";KDYŽ(Z99<100;"malé";"mezi"))','malé')): t(w,f,c)
D=datetime.date; w=list_('datum',{'A2':D(2005,6,22),'B2':D(2026,3,1),'A3':D(2009,8,10),'C4':15,'C5':25,'C6':10})
for f,c in (('=DATEDIF(A2;B2;"Y")',20),('=ROK(B2)-ROK(A2)',21),('="Den: "&HODNOTA.NA.TEXT(A3;"dddd")','Den: pondělí'),('=DENTÝDNE(A3;2)',1),('=DENTÝDNE(A3)',2),('=KDYŽ(A(C4>=10;C4<=20);"ano";"ne")','ano'),('=KDYŽ(A(C5>=10;C5<=20);"ano";"ne")','ne'),('=KDYŽ(A(C6>=10;C6<=20);"ano";"ne")','ano')): t(w,f,c)
now=D.today(); w=list_('naroz',{'B2':now.day,'C2':now.month,'B3':now.day,'C3':now.month%12+1})
N='=KDYŽ(A(B2=DEN(DNES());C2=MĚSÍC(DNES()));"MÁ";"NEMÁ")'; t(w,N,'MÁ'); t(w,N.replace('B2','B3').replace('C2','C3'),'NEMÁ')
w=list_('vlastni',{'A1':3,'B1':3.004,'A2':10,'B2':0}); t(w,'=-A1^2',9); t(w,'=5-A1^2',-4); t(w,'=ZAOKROUHLIT(A1;2)=ZAOKROUHLIT(B1;2)',True); t(w,'=IFERROR(A2/B2;"doplň data")','doplň data')
w=list_('adr',{'A1':1,'B1':10,'C1':100,'D1':1000}); t(w,'=A1+$B1+C$1+$D$1',1111)
# --- vlastní formáty (kontrola přes TEXT v české lokalizaci)
w=list_('formaty'); FM=[(123456,'# ##0','123 456'),(193400,'# ##0 ','193'),(193400,'# ##0  ','0'),(51184000,'# ##0,00  " mil. €"','51,18 mil. €'),(5,'000','005'),(1.5,'#,##','1,5'),(-5,'0;0','5'),(-5,'0;-0','-5'),(-5,'0;0-','5-'),(0,'0;-0;;@',''),
 (-5,'[<0]"záporné";[<1000]"malé";"velké"','záporné'),(5,'[<0]"záporné";[<1000]"malé";"velké"','malé'),(20000,'[<0]"záporné";[<1000]"malé";"velké"','velké'),(5,'[<0]"záporné";[<1000]"malé "0;"velké "0','malé 5'),(1.5,'[h]:mm','36:00'),(1.5,'h:mm','12:00'),(2.6,'0','3'),(-193400,'# ##0 ;-# ##0 ','-193')]
for i,(v,f,c) in enumerate(FM,1):
    w[f'A{i}']=v; w[f'B{i}']=f; w[f'C{i}']=f'=TEXT(A{i},B{i})'; T.append(('formaty',f'C{i}','formát '+f,c,0))
os.makedirs(PRAC,exist_ok=True); src=f'{PRAC}/vzorce.xlsx'; wb.save(src); out=f'{PRAC}/vysledek'; os.makedirs(out,exist_ok=True)
subprocess.run(['soffice',f'-env:UserInstallation=file://{PROFIL}','--headless','--convert-to','xlsx','--outdir',out,src],check=True,stdout=subprocess.DEVNULL,stderr=subprocess.DEVNULL,timeout=90)
R=openpyxl.load_workbook(out+'/vzorce.xlsx',data_only=True); zle=0
def stejne(a,c,tol):
    if c is None: return True
    if isinstance(a,(datetime.date,datetime.datetime)): return a.strftime('%Y-%m-%d')==c
    if isinstance(c,str) and re.fullmatch(r'\d{4}-\d\d-\d\d',c) and isinstance(a,(int,float)): return (datetime.date(1899,12,30)+datetime.timedelta(int(a))).isoformat()==c
    if isinstance(c,bool) or isinstance(a,bool): return bool(a)==bool(c)
    if isinstance(c,(int,float)): return isinstance(a,(int,float)) and abs(a-c)<=tol
    return re.sub('[\u00a0\u202f]',' ',str(a or ''))==c
for l,k,f,c,tol in T:
    if ':' in k: a=[x[0].value for x in R[l][k]]; ok=all(stejne(x,y,tol) for x,y in zip(a,c)) and len(a)==len(c)
    else: a=R[l][k].value; ok=stejne(a,c,tol)
    if not ok: zle+=1; print('NESEDÍ',l,k,f,'vyšlo',repr(a),'čekám',repr(c))
print(f'přepočítáno {len(T)} vzorců, nesedí {zle}')
# --- jsou v testu všechny vzorce z textu?
mam={re.sub(r'\s+','',x[2]) for x in T}; POPIS={'=$G2>20000':'pravidlo PF','=$G7>0':'pravidlo PF','=B3>B$30':'pravidlo PF','=SUMA(B3:B28)/10':'data školy chybí','=E7*D2':'ukázka chyby','=E8*D3':'ukázka chyby','=C3+$B3+E$1+$D$1':'posunutý odkaz','=Test!C4':'odkaz','=\'FirmaA\'!B5':'odkaz',
 '=SUMA(B5:B15;D5:D15)':'ukázka zápisu','=MIN(NEPŘÍMÝ.ODKAZ(B4))':'pojmenovaná oblast','=MAX(CJZ)':'chyba ze školního sešitu, ověřeno v něm','=':'znak','=DNES()':'dnes','=DENTÝDNE(A2;2)':'testováno na A3','="Den:"&HODNOTA.NA.TEXT(A2;"dddd")':'testováno na A3','=SUMA(Prostredky[cena])':'excelová tabulka','="=dělník"':'kritérium','=PRŮMĚR($B$2:$B$10)':'ukázka','=SUMA(A1A5)':'ukázka chyby','=Funkce':'zdroj seznamu',
 # LibreOffice se tu chová jinak než Excel, výsledek je podle dokumentace Microsoftu: zbytek po dvojkovém uložení čísel, #ČÍSLO! u odmocniny a u DZÍSKAT s víc záznamy
 '=1*(0,5-0,4-0,1)':'Excel -2,8E-17, stejně jako IEEE 754','=ODMOCNINA(-1)':'Excel #ČÍSLO!','=DZÍSKAT($B$4:$H$11;"cena";P4:Q5)':'Excel #ČÍSLO!','=KDYŽ(A(B2>=10;B2<=20);"ano";"ne")':'testováno na C4:C6'}
ch=0
for f in sorted(TEX.glob('*.tex')):
    for m in re.finditer(r'\\(kr|texttt)\{(=(?:[^{}]|\{[^{}]*\})*)\}',f.read_text(encoding='utf-8')):
        x=re.sub(r'\s+','',m.group(2).replace('\\allowbreak','').replace('\\%','%'))
        if x not in mam and x not in POPIS: ch+=1; print('NENÍ V TESTU',f.name,m.group(2))
print('vzorců z textu mimo test:',ch); sys.exit(bool(zle or ch))
