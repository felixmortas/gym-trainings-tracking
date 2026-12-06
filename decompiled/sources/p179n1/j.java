package p179n1;

import S0.S;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.google.common.collect.AbstractC1768x;
import java.util.ArrayList;
import java.util.Arrays;
import p152l0.C;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.B;

/* JADX INFO: loaded from: classes.dex */
final class j extends i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private a f32452n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f32453o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f32454p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private S.c f32455q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private S.a f32456r;

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final S.c f32457a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final S.a f32458b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f32459c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final S.b[] f32460d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f32461e;

        public a(S.c cVar, S.a aVar, byte[] bArr, S.b[] bVarArr, int i10) {
            this.f32457a = cVar;
            this.f32458b = aVar;
            this.f32459c = bArr;
            this.f32460d = bVarArr;
            this.f32461e = i10;
        }
    }

    j() {
    }

    static void n(B b10, long j10) {
        if (b10.b() < b10.g() + 4) {
            b10.R(Arrays.copyOf(b10.e(), b10.g() + 4));
        } else {
            b10.T(b10.g() + 4);
        }
        byte[] bArrE = b10.e();
        bArrE[b10.g() - 4] = (byte) (j10 & 255);
        bArrE[b10.g() - 3] = (byte) ((j10 >>> 8) & 255);
        bArrE[b10.g() - 2] = (byte) ((j10 >>> 16) & 255);
        bArrE[b10.g() - 1] = (byte) ((j10 >>> 24) & 255);
    }

    private static int o(byte b10, a aVar) {
        return !aVar.f32460d[p(b10, aVar.f32461e, 1)].f6636a ? aVar.f32457a.f6646g : aVar.f32457a.f6647h;
    }

    static int p(byte b10, int i10, int i11) {
        return (b10 >> i11) & (SetSpanOperation.SPAN_MAX_PRIORITY >>> (8 - i10));
    }

    public static boolean r(B b10) {
        try {
            return S.o(1, b10, true);
        } catch (C unused) {
            return false;
        }
    }

    @Override // p179n1.i
    protected void e(long j10) {
        super.e(j10);
        this.f32454p = j10 != 0;
        S.c cVar = this.f32455q;
        this.f32453o = cVar != null ? cVar.f6646g : 0;
    }

    @Override // p179n1.i
    protected long f(B b10) {
        if ((b10.e()[0] & 1) == 1) {
            return -1L;
        }
        int iO = o(b10.e()[0], (a) AbstractC2240a.i(this.f32452n));
        long j10 = this.f32454p ? (this.f32453o + iO) / 4 : 0;
        n(b10, j10);
        this.f32454p = true;
        this.f32453o = iO;
        return j10;
    }

    @Override // p179n1.i
    protected boolean i(B b10, long j10, i.b bVar) throws C {
        if (this.f32452n != null) {
            AbstractC2240a.e(bVar.f32450a);
            return false;
        }
        a aVarQ = q(b10);
        this.f32452n = aVarQ;
        if (aVarQ == null) {
            return true;
        }
        S.c cVar = aVarQ.f32457a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(cVar.f6649j);
        arrayList.add(aVarQ.f32459c);
        bVar.f32450a = new C2212t.b().o0("audio/vorbis").M(cVar.f6644e).j0(cVar.f6643d).N(cVar.f6641b).p0(cVar.f6642c).b0(arrayList).h0(S.d(AbstractC1768x.s(aVarQ.f32458b.f6634b))).K();
        return true;
    }

    @Override // p179n1.i
    protected void l(boolean z10) {
        super.l(z10);
        if (z10) {
            this.f32452n = null;
            this.f32455q = null;
            this.f32456r = null;
        }
        this.f32453o = 0;
        this.f32454p = false;
    }

    a q(B b10) throws C {
        S.c cVar = this.f32455q;
        if (cVar == null) {
            this.f32455q = S.l(b10);
            return null;
        }
        S.a aVar = this.f32456r;
        if (aVar == null) {
            this.f32456r = S.j(b10);
            return null;
        }
        byte[] bArr = new byte[b10.g()];
        System.arraycopy(b10.e(), 0, bArr, 0, b10.g());
        S.b[] bVarArrM = S.m(b10, cVar.f6641b);
        return new a(cVar, aVar, bArr, bVarArrM, S.b(bVarArrM.length - 1));
    }
}
