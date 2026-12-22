# Přepočet vzorců otázky 02 v LibreOffice (bez okna).
# Spuštění: py-docai -I vzorce.py   (openpyxl a soffice; mezisoubory jdou do složky z proměnné PRAC)
import openpyxl,re,os,subprocess,datetime,pathlib
KOD=pathlib.Path(__file__).resolve().parent.parent
PRAC=os.environ.get('PRAC','/tmp/claude-1000/s/395981239741/scratchpad/prgt/topics/02')
F={'KDYŽ':'IF','A':'AND','NEBO':'OR','SUMA':'SUM','PRŮMĚR':'AVERAGE','POČET':'COUNT','POČET2':'COUNTA','HODNOTA.NA.TEXT':'TEXT','ČÁST':'MID','ZLEVA':'LEFT','ZPRAVA':'RIGHT','DÉLKA':'LEN','VELKÁ':'UPPER','HODNOTA':'VALUE',
'DEN':'DAY','MĚSÍC':'MONTH','ROK':'YEAR','DATUM':'DATE','DENTÝDNE':'WEEKDAY','ZAOKROUHLIT':'ROUND','CELÁ.ČÁST':'INT'}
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
def t(ws,f,cekam,kde=None,tol=0.005):
    if not kde: n[ws.title]=n.get(ws.title,0)+1; kde=f'AA{n[ws.title]}'
    ws[kde]=en(f); T.append((ws.title,kde,f,cekam,tol))
def posun(f,r,s=0):  # kopírování o r řádků a s sloupců
    def g(m):
        c,x=m.group(2),int(m.group(4))
        if not m.group(1): c=openpyxl.utils.get_column_letter(openpyxl.utils.column_index_from_string(c)+s)
        return m.group(1)+c+m.group(3)+str(x if m.group(3) else x+r)
    return re.sub(r'(?<![A-Z$])(\$?)([A-Z]{1,2})(\$?)(\d+)(?![\d(])',g,f)
assert posun('=A1+$B1+C$1+$D$1',2,2)=='=C3+$B3+E$1+$D$1'
def soubor(jm): return [l.rstrip('\n').split('  ',1) for l in open(KOD/jm,encoding='utf-8') if l.strip()]
# násobilka se smíšenou adresou a bez dolarů
w=L('nasobilka',{'B1':1,'C1':2,'D1':3,'A2':1,'A3':2,'A4':3}); v=L('bez',{'B1':1,'C1':2,'D1':3,'A2':1,'A3':2,'A4':3})
for r in range(3):
    for s in range(3):
        k=f'{"BCD"[s]}{2+r}'; t(w,posun('=$A2*B$1',r,s),(r+1)*(s+1),k); t(v,posun('=A2*B1',r,s),{'D2':6}.get(k),k)
# podíly
w=L('podil',{'B2':200,'B3':300,'B4':500,'C2':150,'C3':450,'C4':600}); t(w,'=SUMA(B2:B4)',1000,'B5'); t(w,'=SUMA(C2:C4)',1200,'C5')
for r,(a,b) in enumerate(((.2,.125),(.3,.375),(.5,.5))): t(w,posun('=B2/B$5',r),a,f'E{2+r}',1e-9); t(w,posun('=B2/B$5',r,1),b,f'F{2+r}',1e-9)
# obilí
w=L('obili',{'B1':8.5,'B2':.005,'A5':100,'A6':150,'A7':400,'A8':80,'B5':200,'B6':800,'B7':1000,'B8':1500}); ob=dict(soubor('obili.txt'))
for i,x in enumerate(((.01,850,841.5),(.04,1275,1224),(.05,3400,3230),(.075,680,629))):
    for k,c in zip(('C5','D5','E5'),x): t(w,posun(ob[k],i),c,k[0]+str(5+i),1e-6)
t(w,ob['E9'],5924.5,'E9')
# prospěch
w=L('prospech'); f=''.join(l.strip() for l in open(KOD/'prospech.txt',encoding='utf-8'))
for i,(z,p,m,o) in enumerate((([1,1,1,1,1,5,1,1,1,1,1],1.36,5,'neprospěl'),([1,2,2,4,2,2,4,2,2,2,1],2.18,4,'prospěl'),([3,1,2,1,2,1,2,1,1,1,2],1.55,3,'velmi dobrý'),([1,1,2,1,2,1,2,1,2,1,2],1.45,2,'vyznamenání'))):
    for j,x in enumerate(z): w.cell(5+i,2+j,x)
    t(w,f'=PRŮMĚR(B{5+i}:L{5+i})',p,f'M{5+i}',.0051); t(w,f'=MAX(B{5+i}:L{5+i})',m); t(w,posun(f,i),o,f'N{5+i}')
# rodné číslo
rc=soubor('rodne-cislo.txt'); w=L('rc')
for i,o in enumerate((('736028/5163',60,'žena',10,73,1973,'1973-10-28'),('050622/3223',6,'muž',6,5,2005,'2005-06-22'))):
    w[f'A{2+i}']=o[0]
    for (k,g),c in zip(rc,o[1:]): t(w,posun(g,i),c,f'{k[0]}{2+i}')
    t(w,f'=KDYŽ(ČÁST(A{2+i};3;2)>50;"žena";"muž")','žena'); t(w,f'=KDYŽ(HODNOTA(ČÁST(A{2+i};3;2))>50;"žena";"muž")',('žena','muž')[i])
# teplota, funkce y = 3x + 1, řazení a filtr
w=L('ruzne',{'B4':8,'C4':19,'D4':12}); t(w,'=(B4+C4+2*D4)/4',12.75); t(w,'=B4+C4+2*D4/4',33); t(w,'=PRŮMĚR(B4:D4)',13)
w=L('primka')
for i in range(11): w[f'A{4+i}']=i-5; t(w,f'=3*A{4+i}+1',3*(i-5)+1,f'B{4+i}')
w=L('filtr',{'D2':34,'D3':52,'D4':27,'D5':61,'D6':41}); t(w,'=PRŮMĚR(D2:D6)',43); t(w,'=SUBTOTAL(1;D2:D6)',47.5)
for r in (3,4,6): w.row_dimensions[r].hidden=True
w.auto_filter.ref='D1:D6'; w['D1']='Věk'; w.auto_filter.add_filter_column(0,['34','61'])
# COUNTIF, SUMIF, POČET
w=L('ovoce',{'A2':'jablka','A3':'pomeranče','A4':'broskve','A5':'jablka','B2':32,'B3':54,'B4':75,'B5':86,'D2':5,'D3':0,'D4':'xx'})
for f,c in (('=COUNTIF(A2:A5;"jablka")',2),('=COUNTIF(B2:B5;">55")',2),('=COUNTIF(B2:B5;"<>"&B4)',3),('=COUNTIF(A2:A5;"*")',4),('=SUMIF(A2:A5;"jablka";B2:B5)',118),('=POČET(A2:B5)',4),('=COUNTIF(B2:B5;">=32")-COUNTIF(B2:B5;">85")',3),
 ('=COUNTIF(A2:A5;"?????es")',0),('=COUNTIF(A2:A5;"jab*")',2),('=POČET(D2:D5)',2),('=POČET2(D2:D5)',3)): t(w,f,c)
# text, datum, logika, zaokrouhlení
w=L('text',{'A5':'Dnes je pěkný den.','A2':datetime.date(2009,8,10),'A3':datetime.date(2005,6,22),'B3':datetime.date(2026,3,1),'B2':25,'C31':None,'E1':1,'E2':3,'E4':1,'E5':3,'E6':0})
for f,c in (('=DÉLKA(A5)',18),('=ZLEVA(A5;7)','Dnes je'),('=ZPRAVA(A5;4)','den.'),('=ČÁST(A5;9;5)','pěkný'),('=VELKÁ(A5)','DNES JE PĚKNÝ DEN.'),('=DENTÝDNE(A2;2)',1),('=DATEDIF(A3;B3;"y")',20),('=ROK(B3)-ROK(A3)',21),
 ('=KDYŽ(A(B2>=10;B2<=20);"ano";"ne")','ne'),('=KDYŽ(C31>200;"velké";KDYŽ(C31<100;"malé";"mezi"))','malé'),('=KDYŽ(C31="";"";KDYŽ(C31<100;"malé";"velké"))',None),('=PRŮMĚR(E1:E3)',2),('=PRŮMĚR(E4:E6)',4/3),
 ('=-2^2',4),('=ZAOKROUHLIT(1284;-2)',1300),('=ZAOKROUHLIT(14,2;0)',14),('=ROUNDUP(14,2;0)',15),('=ROUNDDOWN(14,2;0)',14),('=CELÁ.ČÁST(14,2)',14),('=ZAOKROUHLIT(-14,2;0)',-14),('=ROUNDUP(-14,2;0)',-15),('=ROUNDDOWN(-14,2;0)',-14),('=CELÁ.ČÁST(-14,2)',-15)): t(w,f,c)
assert abs(0.5-0.4-0.1+2.8e-17)<1e-18  # LibreOffice takový zbytek při odčítání zaokrouhlí na nulu, Excel ho ukáže
p=pathlib.Path(PRAC)/'prac'; p.mkdir(parents=True,exist_ok=True); wb.save(p/'o.xlsx')
e={k:v for k,v in os.environ.items() if k not in('DISPLAY','WAYLAND_DISPLAY')}
subprocess.run(['soffice',f'-env:UserInstallation=file://{PRAC}/lo','--headless','--convert-to','xlsx:Calc MS Excel 2007 XML','--outdir',str(p/'v'),str(p/'o.xlsx')],env=e,check=True,capture_output=True,timeout=55)
r=openpyxl.load_workbook(p/'v'/'o.xlsx',data_only=True); zle=0
for l,k,f,c,tol in T:
    x=r[l][k].value
    if isinstance(x,datetime.datetime): x=x.date().isoformat()
    ok=c is None or x==c or isinstance(c,(int,float)) and isinstance(x,(int,float)) and abs(x-c)<=tol
    if not ok: zle+=1; print('NESEDÍ',l,k,f,'vyšlo',x,'čekáno',c)
print(len(T),'vzorců, neshod',zle)
