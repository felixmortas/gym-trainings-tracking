package p205p1;

import S0.O;
import java.io.EOFException;
import p152l0.C2212t;
import p152l0.InterfaceC2204k;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.InterfaceC2247h;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
final class w implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O f33622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s.a f33623b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private s f33629h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private C2212t f33630i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f33624c = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f33626e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f33627f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f33628g = N.f33114f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final B f33625d = new B();

    public w(O o10, s.a aVar) {
        this.f33622a = o10;
        this.f33623b = aVar;
    }

    private void h(int i10) {
        int length = this.f33628g.length;
        int i11 = this.f33627f;
        if (length - i11 >= i10) {
            return;
        }
        int i12 = i11 - this.f33626e;
        int iMax = Math.max(i12 * 2, i10 + i12);
        byte[] bArr = this.f33628g;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.f33626e, bArr2, 0, i12);
        this.f33626e = 0;
        this.f33627f = i12;
        this.f33628g = bArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(e eVar, long j10, int i10) {
        AbstractC2240a.i(this.f33630i);
        byte[] bArrA = this.f33624c.a(eVar.f33582a, eVar.f33584c);
        this.f33625d.R(bArrA);
        this.f33622a.c(this.f33625d, bArrA.length);
        long j11 = eVar.f33583b;
        if (j11 == -9223372036854775807L) {
            AbstractC2240a.g(this.f33630i.f31425s == Long.MAX_VALUE);
        } else {
            long j12 = this.f33630i.f31425s;
            j10 = j12 == Long.MAX_VALUE ? j10 + j11 : j11 + j12;
        }
        this.f33622a.a(j10, i10, bArrA.length, 0, null);
    }

    @Override // S0.O
    public void a(final long j10, final int i10, int i11, int i12, O.a aVar) {
        if (this.f33629h == null) {
            this.f33622a.a(j10, i10, i11, i12, aVar);
            return;
        }
        AbstractC2240a.b(aVar == null, "DRM on subtitles is not supported");
        int i13 = (this.f33627f - i12) - i11;
        this.f33629h.a(this.f33628g, i13, i11, s.b.b(), new InterfaceC2247h() { // from class: p1.v
            @Override // p191o0.InterfaceC2247h
            public final void accept(Object obj) {
                this.f33619a.i((e) obj, j10, i10);
            }
        });
        int i14 = i13 + i11;
        this.f33626e = i14;
        if (i14 == this.f33627f) {
            this.f33626e = 0;
            this.f33627f = 0;
        }
    }

    @Override // S0.O
    public int b(InterfaceC2204k interfaceC2204k, int i10, boolean z10, int i11) throws EOFException {
        if (this.f33629h == null) {
            return this.f33622a.b(interfaceC2204k, i10, z10, i11);
        }
        h(i10);
        int i12 = interfaceC2204k.read(this.f33628g, this.f33627f, i10);
        if (i12 != -1) {
            this.f33627f += i12;
            return i12;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // S0.O
    public void d(C2212t c2212t) {
        AbstractC2240a.e(c2212t.f31420n);
        AbstractC2240a.a(p152l0.B.k(c2212t.f31420n) == 3);
        if (!c2212t.equals(this.f33630i)) {
            this.f33630i = c2212t;
            this.f33629h = this.f33623b.a(c2212t) ? this.f33623b.c(c2212t) : null;
        }
        if (this.f33629h == null) {
            this.f33622a.d(c2212t);
        } else {
            this.f33622a.d(c2212t.a().o0("application/x-media3-cues").O(c2212t.f31420n).s0(Long.MAX_VALUE).S(this.f33623b.b(c2212t)).K());
        }
    }

    @Override // S0.O
    public void e(B b10, int i10, int i11) {
        if (this.f33629h == null) {
            this.f33622a.e(b10, i10, i11);
            return;
        }
        h(i10);
        b10.l(this.f33628g, this.f33627f, i10);
        this.f33627f += i10;
    }

    public void j() {
        s sVar = this.f33629h;
        if (sVar != null) {
            sVar.reset();
        }
    }
}
