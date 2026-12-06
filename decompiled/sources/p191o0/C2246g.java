package p191o0;

/* JADX INFO: renamed from: o0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2246g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2243d f33137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f33138b;

    public C2246g() {
        this(InterfaceC2243d.f33130a);
    }

    public synchronized void a() {
        while (!this.f33138b) {
            wait();
        }
    }

    public synchronized void b() {
        boolean z10 = false;
        while (!this.f33138b) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z10 = true;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized boolean c() {
        boolean z10;
        z10 = this.f33138b;
        this.f33138b = false;
        return z10;
    }

    public synchronized boolean d() {
        return this.f33138b;
    }

    public synchronized boolean e() {
        if (this.f33138b) {
            return false;
        }
        this.f33138b = true;
        notifyAll();
        return true;
    }

    public C2246g(InterfaceC2243d interfaceC2243d) {
        this.f33137a = interfaceC2243d;
    }
}
