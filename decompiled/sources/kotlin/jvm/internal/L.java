package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes3.dex */
public class L {
    public Pb.c b(Class cls) {
        return new C2186h(cls);
    }

    public Pb.d c(Class cls, String str) {
        return new y(cls, str);
    }

    public String i(InterfaceC2190l interfaceC2190l) {
        String string = interfaceC2190l.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public String j(r rVar) {
        return i(rVar);
    }

    public Pb.e a(AbstractC2191m abstractC2191m) {
        return abstractC2191m;
    }

    public Pb.g d(t tVar) {
        return tVar;
    }

    public Pb.h e(v vVar) {
        return vVar;
    }

    public Pb.j f(z zVar) {
        return zVar;
    }

    public Pb.k g(B b10) {
        return b10;
    }

    public Pb.l h(D d10) {
        return d10;
    }
}
