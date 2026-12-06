package B0;

import S0.I;
import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import S0.r;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.H;
import p205p1.s;
import p322y1.C2433b;
import p322y1.C2436e;
import p322y1.C2439h;
import p322y1.J;

/* JADX INFO: loaded from: classes.dex */
public final class a implements f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final I f646f = new I();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final InterfaceC0884p f647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2212t f648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final H f649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s.a f650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f651e;

    a(InterfaceC0884p interfaceC0884p, C2212t c2212t, H h10, s.a aVar, boolean z10) {
        this.f647a = interfaceC0884p;
        this.f648b = c2212t;
        this.f649c = h10;
        this.f650d = aVar;
        this.f651e = z10;
    }

    @Override // B0.f
    public boolean a(InterfaceC0885q interfaceC0885q) {
        return this.f647a.d(interfaceC0885q, f646f) == 0;
    }

    @Override // B0.f
    public void b(r rVar) {
        this.f647a.b(rVar);
    }

    @Override // B0.f
    public void c() {
        this.f647a.a(0L, 0L);
    }

    @Override // B0.f
    public boolean d() {
        InterfaceC0884p interfaceC0884pF = this.f647a.f();
        return (interfaceC0884pF instanceof J) || (interfaceC0884pF instanceof p166m1.h);
    }

    @Override // B0.f
    public boolean e() {
        InterfaceC0884p interfaceC0884pF = this.f647a.f();
        return (interfaceC0884pF instanceof C2439h) || (interfaceC0884pF instanceof C2433b) || (interfaceC0884pF instanceof C2436e) || (interfaceC0884pF instanceof p153l1.f);
    }

    @Override // B0.f
    public f f() {
        InterfaceC0884p fVar;
        AbstractC2240a.g(!d());
        AbstractC2240a.h(this.f647a.f() == this.f647a, "Can't recreate wrapped extractors. Outer type: " + this.f647a.getClass());
        InterfaceC0884p interfaceC0884p = this.f647a;
        if (interfaceC0884p instanceof k) {
            fVar = new k(this.f648b.f31410d, this.f649c, this.f650d, this.f651e);
        } else if (interfaceC0884p instanceof C2439h) {
            fVar = new C2439h();
        } else if (interfaceC0884p instanceof C2433b) {
            fVar = new C2433b();
        } else if (interfaceC0884p instanceof C2436e) {
            fVar = new C2436e();
        } else {
            if (!(interfaceC0884p instanceof p153l1.f)) {
                throw new IllegalStateException("Unexpected extractor type for recreation: " + this.f647a.getClass().getSimpleName());
            }
            fVar = new p153l1.f();
        }
        return new a(fVar, this.f648b, this.f649c, this.f650d, this.f651e);
    }
}
