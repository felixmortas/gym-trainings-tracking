package Tb;

/* JADX INFO: loaded from: classes3.dex */
public abstract class D0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Yb.F f7674a = new Yb.F("COMPLETING_ALREADY");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Yb.F f7675b = new Yb.F("COMPLETING_WAITING_CHILDREN");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Yb.F f7676c = new Yb.F("COMPLETING_RETRY");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Yb.F f7677d = new Yb.F("TOO_LATE_TO_CANCEL");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Yb.F f7678e = new Yb.F("SEALED");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final C0923d0 f7679f = new C0923d0(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final C0923d0 f7680g = new C0923d0(true);

    public static final Object g(Object obj) {
        return obj instanceof InterfaceC0947p0 ? new C0949q0((InterfaceC0947p0) obj) : obj;
    }

    public static final Object h(Object obj) {
        InterfaceC0947p0 interfaceC0947p0;
        C0949q0 c0949q0 = obj instanceof C0949q0 ? (C0949q0) obj : null;
        return (c0949q0 == null || (interfaceC0947p0 = c0949q0.f7766a) == null) ? obj : interfaceC0947p0;
    }
}
