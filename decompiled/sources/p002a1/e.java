package p002a1;

import S0.A;
import S0.J;
import S0.K;
import S0.O;
import S0.r;

/* JADX INFO: loaded from: classes.dex */
public final class e implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f10214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f10215b;

    class a extends A {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ J f10216b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(J j10, J j11) {
            super(j10);
            this.f10216b = j11;
        }

        @Override // S0.A, S0.J
        public J.a e(long j10) {
            J.a aVarE = this.f10216b.e(j10);
            K k10 = aVarE.f6602a;
            K k11 = new K(k10.f6607a, k10.f6608b + e.this.f10214a);
            K k12 = aVarE.f6603b;
            return new J.a(k11, new K(k12.f6607a, k12.f6608b + e.this.f10214a));
        }
    }

    public e(long j10, r rVar) {
        this.f10214a = j10;
        this.f10215b = rVar;
    }

    @Override // S0.r
    public O b(int i10, int i11) {
        return this.f10215b.b(i10, i11);
    }

    @Override // S0.r
    public void j(J j10) {
        this.f10215b.j(new a(j10, j10));
    }

    @Override // S0.r
    public void r() {
        this.f10215b.r();
    }
}
