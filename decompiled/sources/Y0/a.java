package Y0;

import S0.AbstractC0869a;
import S0.O;
import java.util.Collections;
import p152l0.C2212t;
import p191o0.B;

/* JADX INFO: loaded from: classes.dex */
final class a extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f9630e = {5512, 11025, 22050, 44100};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f9631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9633d;

    public a(O o10) {
        super(o10);
    }

    @Override // Y0.e
    protected boolean b(B b10) throws e.a {
        if (this.f9631b) {
            b10.V(1);
        } else {
            int iH = b10.H();
            int i10 = (iH >> 4) & 15;
            this.f9633d = i10;
            if (i10 == 2) {
                this.f9654a.d(new C2212t.b().o0("audio/mpeg").N(1).p0(f9630e[(iH >> 2) & 3]).K());
                this.f9632c = true;
            } else if (i10 == 7 || i10 == 8) {
                this.f9654a.d(new C2212t.b().o0(i10 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw").N(1).p0(8000).K());
                this.f9632c = true;
            } else if (i10 != 10) {
                throw new e.a("Audio format not supported: " + this.f9633d);
            }
            this.f9631b = true;
        }
        return true;
    }

    @Override // Y0.e
    protected boolean c(B b10, long j10) {
        if (this.f9633d == 2) {
            int iA = b10.a();
            this.f9654a.c(b10, iA);
            this.f9654a.a(j10, 1, iA, 0, null);
            return true;
        }
        int iH = b10.H();
        if (iH != 0 || this.f9632c) {
            if (this.f9633d == 10 && iH != 1) {
                return false;
            }
            int iA2 = b10.a();
            this.f9654a.c(b10, iA2);
            this.f9654a.a(j10, 1, iA2, 0, null);
            return true;
        }
        int iA3 = b10.a();
        byte[] bArr = new byte[iA3];
        b10.l(bArr, 0, iA3);
        AbstractC0869a.b bVarF = AbstractC0869a.f(bArr);
        this.f9654a.d(new C2212t.b().o0("audio/mp4a-latm").O(bVarF.f6654c).N(bVarF.f6653b).p0(bVarF.f6652a).b0(Collections.singletonList(bArr)).K());
        this.f9632c = true;
        return false;
    }
}
