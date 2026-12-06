package p282v0;

import p152l0.E;
import p191o0.InterfaceC2243d;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class G implements C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2243d f36304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f36305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f36306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f36307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private E f36308e = E.f31037d;

    public G(InterfaceC2243d interfaceC2243d) {
        this.f36304a = interfaceC2243d;
    }

    @Override // p282v0.C
    public long H() {
        long j10 = this.f36306c;
        if (!this.f36305b) {
            return j10;
        }
        long jC = this.f36304a.c() - this.f36307d;
        E e10 = this.f36308e;
        return j10 + (e10.f31040a == 1.0f ? N.U0(jC) : e10.a(jC));
    }

    public void a(long j10) {
        this.f36306c = j10;
        if (this.f36305b) {
            this.f36307d = this.f36304a.c();
        }
    }

    public void b() {
        if (this.f36305b) {
            return;
        }
        this.f36307d = this.f36304a.c();
        this.f36305b = true;
    }

    public void c() {
        if (this.f36305b) {
            a(H());
            this.f36305b = false;
        }
    }

    @Override // p282v0.C
    public void d(E e10) {
        if (this.f36305b) {
            a(H());
        }
        this.f36308e = e10;
    }

    @Override // p282v0.C
    public E e() {
        return this.f36308e;
    }
}
