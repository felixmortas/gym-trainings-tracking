package p179n1;

import S0.InterfaceC0885q;
import S0.J;
import S0.v;
import S0.w;
import S0.x;
import S0.y;
import java.util.Arrays;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
final class b extends i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private y f32408n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f32409o;

    private static final class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private y f32410a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private y.a f32411b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f32412c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f32413d = -1;

        public a(y yVar, y.a aVar) {
            this.f32410a = yVar;
            this.f32411b = aVar;
        }

        @Override // p179n1.g
        public long a(InterfaceC0885q interfaceC0885q) {
            long j10 = this.f32413d;
            if (j10 < 0) {
                return -1L;
            }
            long j11 = -(j10 + 2);
            this.f32413d = -1L;
            return j11;
        }

        @Override // p179n1.g
        public J b() {
            AbstractC2240a.g(this.f32412c != -1);
            return new x(this.f32410a, this.f32412c);
        }

        @Override // p179n1.g
        public void c(long j10) {
            long[] jArr = this.f32411b.f6788a;
            this.f32413d = jArr[N.h(jArr, j10, true, true)];
        }

        public void d(long j10) {
            this.f32412c = j10;
        }
    }

    b() {
    }

    private int n(B b10) {
        int i10 = (b10.e()[2] & 255) >> 4;
        if (i10 == 6 || i10 == 7) {
            b10.V(4);
            b10.O();
        }
        int iJ = v.j(b10, i10);
        b10.U(0);
        return iJ;
    }

    private static boolean o(byte[] bArr) {
        return bArr[0] == -1;
    }

    public static boolean p(B b10) {
        return b10.a() >= 5 && b10.H() == 127 && b10.J() == 1179402563;
    }

    @Override // p179n1.i
    protected long f(B b10) {
        if (o(b10.e())) {
            return n(b10);
        }
        return -1L;
    }

    @Override // p179n1.i
    protected boolean i(B b10, long j10, i.b bVar) {
        byte[] bArrE = b10.e();
        y yVar = this.f32408n;
        if (yVar == null) {
            y yVar2 = new y(bArrE, 17);
            this.f32408n = yVar2;
            bVar.f32450a = yVar2.g(Arrays.copyOfRange(bArrE, 9, b10.g()), null);
            return true;
        }
        if ((bArrE[0] & 127) == 3) {
            y.a aVarG = w.g(b10);
            y yVarB = yVar.b(aVarG);
            this.f32408n = yVarB;
            this.f32409o = new a(yVarB, aVarG);
            return true;
        }
        if (!o(bArrE)) {
            return true;
        }
        a aVar = this.f32409o;
        if (aVar != null) {
            aVar.d(j10);
            bVar.f32451b = this.f32409o;
        }
        AbstractC2240a.e(bVar.f32450a);
        return false;
    }

    @Override // p179n1.i
    protected void l(boolean z10) {
        super.l(z10);
        if (z10) {
            this.f32408n = null;
            this.f32409o = null;
        }
    }
}
