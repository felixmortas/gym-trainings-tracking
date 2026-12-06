package p244s1;

import android.graphics.Bitmap;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.zip.Inflater;
import p191o0.B;
import p191o0.InterfaceC2247h;
import p191o0.N;
import p205p1.e;
import p205p1.s;

/* JADX INFO: loaded from: classes.dex */
public final class a implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f35552a = new B();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f35553b = new B();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0626a f35554c = new C0626a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Inflater f35555d;

    /* JADX INFO: renamed from: s1.a$a, reason: collision with other inner class name */
    private static final class C0626a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final B f35556a = new B();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f35557b = new int[256];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f35558c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f35559d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f35560e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f35561f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f35562g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f35563h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f35564i;

        /* JADX INFO: Access modifiers changed from: private */
        public void e(B b10, int i10) {
            int iK;
            if (i10 < 4) {
                return;
            }
            b10.V(3);
            int i11 = i10 - 4;
            if ((b10.H() & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0) {
                if (i11 < 7 || (iK = b10.K()) < 4) {
                    return;
                }
                this.f35563h = b10.N();
                this.f35564i = b10.N();
                this.f35556a.Q(iK - 4);
                i11 = i10 - 11;
            }
            int iF = this.f35556a.f();
            int iG = this.f35556a.g();
            if (iF >= iG || i11 <= 0) {
                return;
            }
            int iMin = Math.min(i11, iG - iF);
            b10.l(this.f35556a.e(), iF, iMin);
            this.f35556a.U(iF + iMin);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(B b10, int i10) {
            if (i10 < 19) {
                return;
            }
            this.f35559d = b10.N();
            this.f35560e = b10.N();
            b10.V(11);
            this.f35561f = b10.N();
            this.f35562g = b10.N();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(B b10, int i10) {
            if (i10 % 5 != 2) {
                return;
            }
            b10.V(2);
            Arrays.fill(this.f35557b, 0);
            int i11 = i10 / 5;
            for (int i12 = 0; i12 < i11; i12++) {
                int iH = b10.H();
                int iH2 = b10.H();
                int iH3 = b10.H();
                int iH4 = b10.H();
                double d10 = iH2;
                double d11 = iH3 - 128;
                double d12 = iH4 - 128;
                this.f35557b[iH] = (N.p((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 0, SetSpanOperation.SPAN_MAX_PRIORITY) << 8) | (b10.H() << 24) | (N.p((int) ((1.402d * d11) + d10), 0, SetSpanOperation.SPAN_MAX_PRIORITY) << 16) | N.p((int) (d10 + (d12 * 1.772d)), 0, SetSpanOperation.SPAN_MAX_PRIORITY);
            }
            this.f35558c = true;
        }

        public p178n0.a d() {
            int iH;
            if (this.f35559d == 0 || this.f35560e == 0 || this.f35563h == 0 || this.f35564i == 0 || this.f35556a.g() == 0 || this.f35556a.f() != this.f35556a.g() || !this.f35558c) {
                return null;
            }
            this.f35556a.U(0);
            int i10 = this.f35563h * this.f35564i;
            int[] iArr = new int[i10];
            int i11 = 0;
            while (i11 < i10) {
                int iH2 = this.f35556a.H();
                if (iH2 != 0) {
                    iH = i11 + 1;
                    iArr[i11] = this.f35557b[iH2];
                } else {
                    int iH3 = this.f35556a.H();
                    if (iH3 != 0) {
                        iH = ((iH3 & 64) == 0 ? iH3 & 63 : ((iH3 & 63) << 8) | this.f35556a.H()) + i11;
                        Arrays.fill(iArr, i11, iH, (iH3 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) == 0 ? this.f35557b[0] : this.f35557b[this.f35556a.H()]);
                    }
                }
                i11 = iH;
            }
            return new n0.a.b().f(Bitmap.createBitmap(iArr, this.f35563h, this.f35564i, Bitmap.Config.ARGB_8888)).k(this.f35561f / this.f35559d).l(0).h(this.f35562g / this.f35560e, 0).i(0).n(this.f35563h / this.f35559d).g(this.f35564i / this.f35560e).a();
        }

        public void h() {
            this.f35559d = 0;
            this.f35560e = 0;
            this.f35561f = 0;
            this.f35562g = 0;
            this.f35563h = 0;
            this.f35564i = 0;
            this.f35556a.Q(0);
            this.f35558c = false;
        }
    }

    private void d(B b10) {
        if (b10.a() <= 0 || b10.j() != 120) {
            return;
        }
        if (this.f35555d == null) {
            this.f35555d = new Inflater();
        }
        if (N.H0(b10, this.f35553b, this.f35555d)) {
            b10.S(this.f35553b.e(), this.f35553b.g());
        }
    }

    private static p178n0.a e(B b10, C0626a c0626a) {
        int iG = b10.g();
        int iH = b10.H();
        int iN = b10.N();
        int iF = b10.f() + iN;
        p178n0.a aVarD = null;
        if (iF > iG) {
            b10.U(iG);
            return null;
        }
        if (iH != 128) {
            switch (iH) {
                case 20:
                    c0626a.g(b10, iN);
                    break;
                case 21:
                    c0626a.e(b10, iN);
                    break;
                case 22:
                    c0626a.f(b10, iN);
                    break;
            }
        } else {
            aVarD = c0626a.d();
            c0626a.h();
        }
        b10.U(iF);
        return aVarD;
    }

    @Override // p205p1.s
    public void a(byte[] bArr, int i10, int i11, s.b bVar, InterfaceC2247h interfaceC2247h) {
        this.f35552a.S(bArr, i11 + i10);
        this.f35552a.U(i10);
        d(this.f35552a);
        this.f35554c.h();
        ArrayList arrayList = new ArrayList();
        while (this.f35552a.a() >= 3) {
            p178n0.a aVarE = e(this.f35552a, this.f35554c);
            if (aVarE != null) {
                arrayList.add(aVarE);
            }
        }
        interfaceC2247h.accept(new e(arrayList, -9223372036854775807L, -9223372036854775807L));
    }

    @Override // p205p1.s
    public int c() {
        return 2;
    }
}
