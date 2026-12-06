package Tb;

/* JADX INFO: loaded from: classes3.dex */
final class O0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G f7703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0940m f7704b;

    public O0(G g10, InterfaceC0940m interfaceC0940m) {
        this.f7703a = g10;
        this.f7704b = interfaceC0940m;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f7704b.h(this.f7703a, p293vb.H.f36859a);
    }
}
