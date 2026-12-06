package S0;

import java.util.Collections;
import java.util.List;
import p152l0.C2212t;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f6781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f6782g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f6783h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f6784i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f6785j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f6786k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p152l0.A f6787l;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f6788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f6789b;

        public a(long[] jArr, long[] jArr2) {
            this.f6788a = jArr;
            this.f6789b = jArr2;
        }
    }

    public y(byte[] bArr, int i10) {
        p191o0.A a10 = new p191o0.A(bArr);
        a10.p(i10 * 8);
        this.f6776a = a10.h(16);
        this.f6777b = a10.h(16);
        this.f6778c = a10.h(24);
        this.f6779d = a10.h(24);
        int iH = a10.h(20);
        this.f6780e = iH;
        this.f6781f = j(iH);
        this.f6782g = a10.h(3) + 1;
        int iH2 = a10.h(5) + 1;
        this.f6783h = iH2;
        this.f6784i = e(iH2);
        this.f6785j = a10.j(36);
        this.f6786k = null;
        this.f6787l = null;
    }

    private static int e(int i10) {
        if (i10 == 8) {
            return 1;
        }
        if (i10 == 12) {
            return 2;
        }
        if (i10 == 16) {
            return 4;
        }
        if (i10 != 20) {
            return i10 != 24 ? -1 : 6;
        }
        return 5;
    }

    private static int j(int i10) {
        switch (i10) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public y a(List list) {
        return new y(this.f6776a, this.f6777b, this.f6778c, this.f6779d, this.f6780e, this.f6782g, this.f6783h, this.f6785j, this.f6786k, h(new p152l0.A(list)));
    }

    public y b(a aVar) {
        return new y(this.f6776a, this.f6777b, this.f6778c, this.f6779d, this.f6780e, this.f6782g, this.f6783h, this.f6785j, aVar, this.f6787l);
    }

    public y c(List list) {
        return new y(this.f6776a, this.f6777b, this.f6778c, this.f6779d, this.f6780e, this.f6782g, this.f6783h, this.f6785j, this.f6786k, h(S.d(list)));
    }

    public long d() {
        long j10;
        long j11;
        int i10 = this.f6779d;
        if (i10 > 0) {
            j10 = (((long) i10) + ((long) this.f6778c)) / 2;
            j11 = 1;
        } else {
            int i11 = this.f6776a;
            j10 = ((((i11 != this.f6777b || i11 <= 0) ? 4096L : i11) * ((long) this.f6782g)) * ((long) this.f6783h)) / 8;
            j11 = 64;
        }
        return j10 + j11;
    }

    public long f() {
        long j10 = this.f6785j;
        if (j10 == 0) {
            return -9223372036854775807L;
        }
        return (j10 * 1000000) / ((long) this.f6780e);
    }

    public C2212t g(byte[] bArr, p152l0.A a10) {
        bArr[4] = -128;
        int i10 = this.f6779d;
        if (i10 <= 0) {
            i10 = -1;
        }
        return new C2212t.b().o0("audio/flac").f0(i10).N(this.f6782g).p0(this.f6780e).i0(p191o0.N.l0(this.f6783h)).b0(Collections.singletonList(bArr)).h0(h(a10)).K();
    }

    public p152l0.A h(p152l0.A a10) {
        p152l0.A a11 = this.f6787l;
        return a11 == null ? a10 : a11.j(a10);
    }

    public long i(long j10) {
        return p191o0.N.q((j10 * ((long) this.f6780e)) / 1000000, 0L, this.f6785j - 1);
    }

    private y(int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, a aVar, p152l0.A a10) {
        this.f6776a = i10;
        this.f6777b = i11;
        this.f6778c = i12;
        this.f6779d = i13;
        this.f6780e = i14;
        this.f6781f = j(i14);
        this.f6782g = i15;
        this.f6783h = i16;
        this.f6784i = e(i16);
        this.f6785j = j10;
        this.f6786k = aVar;
        this.f6787l = a10;
    }
}
