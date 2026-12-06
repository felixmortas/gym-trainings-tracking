package p322y1;

import S0.r;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import p191o0.B;
import p191o0.H;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class E implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D f38460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f38461b = new B(32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f38462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f38463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f38464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f38465f;

    public E(D d10) {
        this.f38460a = d10;
    }

    @Override // p322y1.K
    public void a(H h10, r rVar, K.d dVar) {
        this.f38460a.a(h10, rVar, dVar);
        this.f38465f = true;
    }

    @Override // p322y1.K
    public void b(B b10, int i10) {
        int iF;
        boolean z10 = (i10 & 1) != 0;
        if (z10) {
            iF = b10.f() + b10.H();
        } else {
            iF = -1;
        }
        if (this.f38465f) {
            if (!z10) {
                return;
            }
            this.f38465f = false;
            b10.U(iF);
            this.f38463d = 0;
        }
        while (b10.a() > 0) {
            int i11 = this.f38463d;
            if (i11 < 3) {
                if (i11 == 0) {
                    int iH = b10.H();
                    b10.U(b10.f() - 1);
                    if (iH == 255) {
                        this.f38465f = true;
                        return;
                    }
                }
                int iMin = Math.min(b10.a(), 3 - this.f38463d);
                b10.l(this.f38461b.e(), this.f38463d, iMin);
                int i12 = this.f38463d + iMin;
                this.f38463d = i12;
                if (i12 == 3) {
                    this.f38461b.U(0);
                    this.f38461b.T(3);
                    this.f38461b.V(1);
                    int iH2 = this.f38461b.H();
                    int iH3 = this.f38461b.H();
                    this.f38464e = (iH2 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0;
                    this.f38462c = (((iH2 & 15) << 8) | iH3) + 3;
                    int iB = this.f38461b.b();
                    int i13 = this.f38462c;
                    if (iB < i13) {
                        this.f38461b.c(Math.min(4098, Math.max(i13, this.f38461b.b() * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(b10.a(), this.f38462c - this.f38463d);
                b10.l(this.f38461b.e(), this.f38463d, iMin2);
                int i14 = this.f38463d + iMin2;
                this.f38463d = i14;
                int i15 = this.f38462c;
                if (i14 != i15) {
                    continue;
                } else {
                    if (!this.f38464e) {
                        this.f38461b.T(i15);
                    } else {
                        if (N.x(this.f38461b.e(), 0, this.f38462c, -1) != 0) {
                            this.f38465f = true;
                            return;
                        }
                        this.f38461b.T(this.f38462c - 4);
                    }
                    this.f38461b.U(0);
                    this.f38460a.b(this.f38461b);
                    this.f38463d = 0;
                }
            }
        }
    }

    @Override // p322y1.K
    public void c() {
        this.f38465f = true;
    }
}
