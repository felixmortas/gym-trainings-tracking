package p179n1;

import S0.H;
import S0.S;
import com.google.common.collect.AbstractC1768x;
import java.util.Arrays;
import java.util.List;
import p152l0.A;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.B;

/* JADX INFO: loaded from: classes.dex */
final class h extends i {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final byte[] f32434o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final byte[] f32435p = {79, 112, 117, 115, 84, 97, 103, 115};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f32436n;

    h() {
    }

    private static boolean n(B b10, byte[] bArr) {
        if (b10.a() < bArr.length) {
            return false;
        }
        int iF = b10.f();
        byte[] bArr2 = new byte[bArr.length];
        b10.l(bArr2, 0, bArr.length);
        b10.U(iF);
        return Arrays.equals(bArr2, bArr);
    }

    public static boolean o(B b10) {
        return n(b10, f32434o);
    }

    @Override // p179n1.i
    protected long f(B b10) {
        return c(H.e(b10.e()));
    }

    @Override // p179n1.i
    protected boolean i(B b10, long j10, i.b bVar) {
        if (n(b10, f32434o)) {
            byte[] bArrCopyOf = Arrays.copyOf(b10.e(), b10.g());
            int iC = H.c(bArrCopyOf);
            List listA = H.a(bArrCopyOf);
            if (bVar.f32450a != null) {
                return true;
            }
            bVar.f32450a = new C2212t.b().o0("audio/opus").N(iC).p0(48000).b0(listA).K();
            return true;
        }
        byte[] bArr = f32435p;
        if (!n(b10, bArr)) {
            AbstractC2240a.i(bVar.f32450a);
            return false;
        }
        AbstractC2240a.i(bVar.f32450a);
        if (this.f32436n) {
            return true;
        }
        this.f32436n = true;
        b10.V(bArr.length);
        A aD = S.d(AbstractC1768x.s(S.k(b10, false, false).f6634b));
        if (aD == null) {
            return true;
        }
        bVar.f32450a = bVar.f32450a.a().h0(aD.j(bVar.f32450a.f31417k)).K();
        return true;
    }

    @Override // p179n1.i
    protected void l(boolean z10) {
        super.l(z10);
        if (z10) {
            this.f32436n = false;
        }
    }
}
