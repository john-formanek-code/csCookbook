import java.io.*;
import java.net.URI;
import java.util.*;
import javax.tools.*;

// Ověřuje tvrzení „tohle nepůjde přeložit“ v kapitole 12: přeloží úryvky v paměti a vypíše první chybu.
public class ChybyPrekladu {
    static class Zdroj extends SimpleJavaFileObject {
        final String kod;
        Zdroj(String jmeno, String kod) {
            super(URI.create("string:///" + jmeno.replace('.', '/') + ".java"), Kind.SOURCE);
            this.kod = kod;
        }
        @Override public CharSequence getCharContent(boolean i) { return kod; }
    }

    // přeložené třídy zahazuje, na disk se nic nezapíše
    static class DoPameti extends ForwardingJavaFileManager<JavaFileManager> {
        DoPameti(JavaFileManager m) { super(m); }
        @Override public JavaFileObject getJavaFileForOutput(Location l, String jmeno, JavaFileObject.Kind k, FileObject f) {
            return new SimpleJavaFileObject(URI.create("mem:///" + jmeno + ".class"), k) {
                @Override public OutputStream openOutputStream() { return new ByteArrayOutputStream(); }
            };
        }
    }

    static void zkus(String popis, String... zdroje) {
        JavaCompiler jc = ToolProvider.getSystemJavaCompiler();
        DiagnosticCollector<JavaFileObject> d = new DiagnosticCollector<>();
        List<JavaFileObject> l = new ArrayList<>();
        for (int i = 0; i < zdroje.length; i += 2) l.add(new Zdroj(zdroje[i], zdroje[i + 1]));
        jc.getTask(null, new DoPameti(jc.getStandardFileManager(d, null, null)), d, List.of("-proc:none"), null, l).call();
        String v = "přeloží se";
        for (Diagnostic<?> x : d.getDiagnostics()) {
            if (x.getKind() == Diagnostic.Kind.ERROR) { v = x.getMessage(Locale.ENGLISH).split("\n")[0]; break; }
        }
        System.out.println(popis + ": " + v);
    }

    public static void main(String[] args) {
        String zam = "class Z { private String jmeno; Z(String j) { jmeno = j; } } ";
        zkus("private z jiné třídy", "T", zam + "class T { void f(Z z) { z.jmeno = \"x\"; } }");
        zkus("private z potomka", "T", zam + "class T extends Z { T() { super(\"a\"); } String f() { return jmeno; } }");
        zkus("private cizí instance téže třídy", "T", "class T { private int a; int f(T t) { return t.a; } }");
        zkus("potomek bez super", "T", zam + "class T extends Z { T() { } }");
        zkus("potomek bez konstruktoru", "T", zam + "class T extends Z { }");
        zkus("new bez parametrů, když je jen konstruktor s parametrem", "T", zam + "class T { Z z = new Z(); }");
        zkus("super až na druhém řádku", "T", zam + "class T extends Z { T() { int a = 1; super(\"a\"); } }");
        zkus("instanční metoda z main", "T", "class T { void f() { } public static void main(String[] a) { f(); } }");
        zkus("instanční atribut z main", "T", "class T { int x; public static void main(String[] a) { x = 1; } }");
        zkus("this ve statické metodě", "T", "class T { int x; static void f() { this.x = 1; } }");
        zkus("new abstraktní třídy", "T", "abstract class A { } class T { A a = new A(); }");
        zkus("new rozhraní", "T", "interface I { } class T { I a = new I(); }");
        zkus("abstraktní třída bez abstraktní metody", "T", "abstract class A { void f() { } } class T extends A { }");
        zkus("abstraktní metoda v obyčejné třídě", "T", "class T { abstract void f(); }");
        zkus("nedoplněná abstraktní metoda", "T", "abstract class A { abstract double obsah(); } class T extends A { }");
        zkus("překlep u @Override", "T", "class T { @Override public String tostring() { return \"\"; } }");
        zkus("překlep bez @Override", "T", "class T { public String tostring() { return \"\"; } }");
        zkus("metoda potomka přes typ předka", "T", "class Z { } class P extends Z { void a() { } } class T { void f() { Z z = new P(); z.a(); } }");
        zkus("předek do potomka bez přetypování", "T", "class Z { } class P extends Z { } class T { P p = new Z(); }");
        zkus("přetypování mezi nesouvisejícími třídami", "T", "class A { } class B { } class T { Object f(A a) { return (B) a; } }");
        zkus("implementace rozhraní bez public", "T", "interface I { String f(); } class T implements I { String f() { return \"\"; } }");
        zkus("užší viditelnost při přepsání", "T", "class T { protected String toString() { return \"\"; } }");
        zkus("změna final atributu", "T", "class T { final int a = 1; void f() { a = 2; } }");
        zkus("změna atributu rozhraní", "T", "interface I { int A = 1; } class T implements I { void f() { A = 2; } }");
        zkus("private atribut v rozhraní", "T", "interface I { private int a = 1; }");
        zkus("default metoda v rozhraní", "T", "interface I { default int f() { return 1; } } class T implements I { }");
        zkus("tělo bez default v rozhraní", "T", "interface I { int f() { return 1; } }");
        zkus("přepsání final metody", "T", "class A { final void f() { } } class T extends A { void f() { } }");
        zkus("potomek final třídy", "T", "class T extends String { }");
        zkus("dva předci", "T", "class A { } class B { } class T extends A, B { }");
        zkus("dvě rozhraní", "T", "interface A { } interface B { } class T implements A, B { }");
        zkus("stejná signatura, jiný návratový typ", "T", "class T { int f(int a) { return a; } double f(int b) { return b; } }");
        zkus("signatura se liší jen pořadím typů", "T", "class T { void f(int a, String b) { } void f(String b, int a) { } }");
        zkus("nejednoznačné přetížení", "T", "class T { void f(int a, double b) { } void f(double a, int b) { } void g() { f(1, 1); } }");
        zkus("double do int parametru", "T", "class K { void setPolomer(int p) { } } class T { void f(K k) { k.setPolomer(2.5); } }");
        zkus("new enum", "T", "enum D { PO, UT } class T { D d = new D(); }");
        zkus("veřejný konstruktor enum", "T", "enum T { PO; public T() { } }");
        zkus("konstruktor enum bez modifikátoru", "T", "enum T { PO; T() { } }");
        zkus("case s názvem typu", "T", "enum D { PO, UT } class T { void f(D d) { switch (d) { case D.PO: break; } } }");
        zkus("přiřazení čísla do enum", "T", "enum D { PO, UT } class T { D d = 1; }");
        zkus("potomek enum", "T", "enum D { PO } class T extends D { }");
        zkus("hodnoty enum bez středníku před metodou", "T", "enum T { PO, UT int f() { return 1; } }");
        zkus("lokální proměnná bez hodnoty", "T", "class T { int f() { int a; return a; } }");
        zkus("atribut bez hodnoty", "T", "class T { int a; int f() { return a; } }");
        zkus("proměnná z cyklu po cyklu", "T", "class T { int f() { for (int i = 0; i < 3; i++) { } return i; } }");
        zkus("konstruktor s void", "T", "class T { int a; void T(int a) { this.a = a; } T f() { return new T(1); } }");
        zkus("jmeno = jmeno místo this", "T", "class T { String jmeno; T(String jmeno) { jmeno = jmeno; } }");
        String a = "package a; public class A { protected int p; int b; public int c; protected void pm() { } }";
        zkus("protected z jiného balíčku", "a.A", a, "b.T", "package b; class T { int f(a.A x) { return x.p; } }");
        zkus("protected z potomka v jiném balíčku", "a.A", a, "b.T", "package b; class T extends a.A { int f() { return p; } }");
        zkus("bez modifikátoru z jiného balíčku", "a.A", a, "b.T", "package b; class T { int f(a.A x) { return x.b; } }");
        zkus("bez modifikátoru z potomka v jiném balíčku", "a.A", a, "b.T", "package b; class T extends a.A { int f() { return b; } }");
        zkus("protected z téhož balíčku", "a.A", a, "a.T", "package a; class T { int f(A x) { return x.p + x.b; } }");
        zkus("public z jiného balíčku", "a.A", a, "b.T", "package b; import a.A; class T { int f(A x) { return x.c; } }");
        zkus("neveřejná třída z jiného balíčku", "a.B", "package a; class B { }", "b.T", "package b; class T { a.B x; }");
        zkus("soukromá metoda s tělem v rozhraní", "I", "interface I { private int f() { return 1; } }");
        zkus("instanceof s proměnnou (Java 16+)", "T", "class T { int f(Object o) { if (o instanceof String s) { return s.length(); } return 0; } }");
        zkus("equals(Pozice) s @Override", "T", "class T { @Override public boolean equals(T t) { return true; } }");
        zkus("public třída v jinak pojmenovaném souboru", "Jiny", "public class T { }");
    }
}
