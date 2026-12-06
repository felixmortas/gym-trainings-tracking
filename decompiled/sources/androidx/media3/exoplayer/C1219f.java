package androidx.media3.exoplayer;

import java.util.HashMap;
import java.util.Iterator;
import p191o0.AbstractC2240a;
import p295w0.x1;

/* JADX INFO: renamed from: androidx.media3.exoplayer.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1219f implements V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O0.g f14682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f14683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f14684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f14685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f14686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f14687f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f14688g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f14689h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f14690i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final HashMap f14691j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f14692k;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.f$b */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f14693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14694b;

        private b() {
        }
    }

    public C1219f() {
        this(new O0.g(true, 65536), 50000, 50000, 2500, 5000, -1, false, 0, false);
    }

    private static void j(int i10, int i11, String str, String str2) {
        AbstractC2240a.b(i10 >= i11, str + " cannot be less than " + str2);
    }

    private static int m(int i10) {
        switch (i10) {
            case -2:
                return 0;
            case -1:
            default:
                throw new IllegalArgumentException();
            case 0:
                return 144310272;
            case 1:
                return 13107200;
            case 2:
                return 131072000;
            case 3:
            case 4:
            case 5:
            case 6:
                return 131072;
        }
    }

    private void n(x1 x1Var) {
        if (this.f14691j.remove(x1Var) != null) {
            p();
        }
    }

    private void o(x1 x1Var) {
        b bVar = (b) AbstractC2240a.e((b) this.f14691j.get(x1Var));
        int i10 = this.f14687f;
        if (i10 == -1) {
            i10 = 13107200;
        }
        bVar.f14694b = i10;
        bVar.f14693a = false;
    }

    private void p() {
        if (this.f14691j.isEmpty()) {
            this.f14682a.g();
        } else {
            this.f14682a.h(l());
        }
    }

    @Override // androidx.media3.exoplayer.V
    public boolean a(V.a aVar) {
        long jO0 = p191o0.N.o0(aVar.f14411e, aVar.f14412f);
        long jMin = aVar.f14414h ? this.f14686e : this.f14685d;
        long j10 = aVar.f14415i;
        if (j10 != -9223372036854775807L) {
            jMin = Math.min(j10 / 2, jMin);
        }
        if (jMin <= 0 || jO0 >= jMin) {
            return true;
        }
        return !this.f14688g && this.f14682a.f() >= l();
    }

    @Override // androidx.media3.exoplayer.V
    public void b(x1 x1Var) {
        n(x1Var);
        if (this.f14691j.isEmpty()) {
            this.f14692k = -1L;
        }
    }

    @Override // androidx.media3.exoplayer.V
    public void c(x1 x1Var) {
        n(x1Var);
    }

    @Override // androidx.media3.exoplayer.V
    public O0.b d() {
        return this.f14682a;
    }

    @Override // androidx.media3.exoplayer.V
    public boolean e(x1 x1Var) {
        return this.f14690i;
    }

    @Override // androidx.media3.exoplayer.V
    public long f(x1 x1Var) {
        return this.f14689h;
    }

    @Override // androidx.media3.exoplayer.V
    public boolean g(V.a aVar) {
        b bVar = (b) AbstractC2240a.e((b) this.f14691j.get(aVar.f14407a));
        boolean z10 = true;
        boolean z11 = this.f14682a.f() >= l();
        long jMin = this.f14683b;
        float f10 = aVar.f14412f;
        if (f10 > 1.0f) {
            jMin = Math.min(p191o0.N.j0(jMin, f10), this.f14684c);
        }
        long jMax = Math.max(jMin, 500000L);
        long j10 = aVar.f14411e;
        if (j10 < jMax) {
            if (!this.f14688g && z11) {
                z10 = false;
            }
            bVar.f14693a = z10;
            if (!z10 && j10 < 500000) {
                p191o0.q.h("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j10 >= this.f14684c || z11) {
            bVar.f14693a = false;
        }
        return bVar.f14693a;
    }

    @Override // androidx.media3.exoplayer.V
    public void h(x1 x1Var, p152l0.K k10, J0.D.b bVar, t0[] t0VarArr, J0.l0 l0Var, N0.x[] xVarArr) {
        b bVar2 = (b) AbstractC2240a.e((b) this.f14691j.get(x1Var));
        int iK = this.f14687f;
        if (iK == -1) {
            iK = k(t0VarArr, xVarArr);
        }
        bVar2.f14694b = iK;
        p();
    }

    @Override // androidx.media3.exoplayer.V
    public void i(x1 x1Var) {
        long id = Thread.currentThread().getId();
        long j10 = this.f14692k;
        AbstractC2240a.h(j10 == -1 || j10 == id, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
        this.f14692k = id;
        if (!this.f14691j.containsKey(x1Var)) {
            this.f14691j.put(x1Var, new b());
        }
        o(x1Var);
    }

    protected int k(t0[] t0VarArr, N0.x[] xVarArr) {
        int iM = 0;
        for (int i10 = 0; i10 < t0VarArr.length; i10++) {
            if (xVarArr[i10] != null) {
                iM += m(t0VarArr[i10].g());
            }
        }
        return Math.max(13107200, iM);
    }

    int l() {
        Iterator it = this.f14691j.values().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            i10 += ((b) it.next()).f14694b;
        }
        return i10;
    }

    protected C1219f(O0.g gVar, int i10, int i11, int i12, int i13, int i14, boolean z10, int i15, boolean z11) {
        j(i12, 0, "bufferForPlaybackMs", "0");
        j(i13, 0, "bufferForPlaybackAfterRebufferMs", "0");
        j(i10, i12, "minBufferMs", "bufferForPlaybackMs");
        j(i10, i13, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        j(i11, i10, "maxBufferMs", "minBufferMs");
        j(i15, 0, "backBufferDurationMs", "0");
        this.f14682a = gVar;
        this.f14683b = p191o0.N.U0(i10);
        this.f14684c = p191o0.N.U0(i11);
        this.f14685d = p191o0.N.U0(i12);
        this.f14686e = p191o0.N.U0(i13);
        this.f14687f = i14;
        this.f14688g = z10;
        this.f14689h = p191o0.N.U0(i15);
        this.f14690i = z11;
        this.f14691j = new HashMap();
        this.f14692k = -1L;
    }
}
