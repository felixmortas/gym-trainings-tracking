package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes3.dex */
public abstract class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final L f30995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pb.c[] f30996b;

    static {
        L l10 = null;
        try {
            l10 = (L) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (l10 == null) {
            l10 = new L();
        }
        f30995a = l10;
        f30996b = new Pb.c[0];
    }

    public static Pb.e a(AbstractC2191m abstractC2191m) {
        return f30995a.a(abstractC2191m);
    }

    public static Pb.c b(Class cls) {
        return f30995a.b(cls);
    }

    public static Pb.d c(Class cls) {
        return f30995a.c(cls, "");
    }

    public static Pb.g d(t tVar) {
        return f30995a.d(tVar);
    }

    public static Pb.h e(v vVar) {
        return f30995a.e(vVar);
    }

    public static Pb.j f(z zVar) {
        return f30995a.f(zVar);
    }

    public static Pb.k g(B b10) {
        return f30995a.g(b10);
    }

    public static Pb.l h(D d10) {
        return f30995a.h(d10);
    }

    public static String i(InterfaceC2190l interfaceC2190l) {
        return f30995a.i(interfaceC2190l);
    }

    public static String j(r rVar) {
        return f30995a.j(rVar);
    }
}
