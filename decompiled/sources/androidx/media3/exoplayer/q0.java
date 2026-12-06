package androidx.media3.exoplayer;

import android.os.SystemClock;
import com.google.common.collect.AbstractC1768x;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class q0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final J0.D.b f14978u = new J0.D.b(new Object());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p152l0.K f14979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J0.D.b f14980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f14981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f14982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f14983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1221h f14984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f14985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final J0.l0 f14986h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final N0.E f14987i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f14988j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final J0.D.b f14989k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f14990l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f14991m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f14992n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p152l0.E f14993o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f14994p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile long f14995q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile long f14996r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile long f14997s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile long f14998t;

    public q0(p152l0.K k10, J0.D.b bVar, long j10, long j11, int i10, C1221h c1221h, boolean z10, J0.l0 l0Var, N0.E e10, List list, J0.D.b bVar2, boolean z11, int i11, int i12, p152l0.E e11, long j12, long j13, long j14, long j15, boolean z12) {
        this.f14979a = k10;
        this.f14980b = bVar;
        this.f14981c = j10;
        this.f14982d = j11;
        this.f14983e = i10;
        this.f14984f = c1221h;
        this.f14985g = z10;
        this.f14986h = l0Var;
        this.f14987i = e10;
        this.f14988j = list;
        this.f14989k = bVar2;
        this.f14990l = z11;
        this.f14991m = i11;
        this.f14992n = i12;
        this.f14993o = e11;
        this.f14995q = j12;
        this.f14996r = j13;
        this.f14997s = j14;
        this.f14998t = j15;
        this.f14994p = z12;
    }

    public static q0 k(N0.E e10) {
        p152l0.K k10 = p152l0.K.f31072a;
        J0.D.b bVar = f14978u;
        return new q0(k10, bVar, -9223372036854775807L, 0L, 1, null, false, J0.l0.f4044d, e10, AbstractC1768x.w(), bVar, false, 1, 0, p152l0.E.f31037d, 0L, 0L, 0L, 0L, false);
    }

    public static J0.D.b l() {
        return f14978u;
    }

    public q0 a() {
        return new q0(this.f14979a, this.f14980b, this.f14981c, this.f14982d, this.f14983e, this.f14984f, this.f14985g, this.f14986h, this.f14987i, this.f14988j, this.f14989k, this.f14990l, this.f14991m, this.f14992n, this.f14993o, this.f14995q, this.f14996r, m(), SystemClock.elapsedRealtime(), this.f14994p);
    }

    public q0 b(boolean z10) {
        return new q0(this.f14979a, this.f14980b, this.f14981c, this.f14982d, this.f14983e, this.f14984f, z10, this.f14986h, this.f14987i, this.f14988j, this.f14989k, this.f14990l, this.f14991m, this.f14992n, this.f14993o, this.f14995q, this.f14996r, this.f14997s, this.f14998t, this.f14994p);
    }

    public q0 c(J0.D.b bVar) {
        return new q0(this.f14979a, this.f14980b, this.f14981c, this.f14982d, this.f14983e, this.f14984f, this.f14985g, this.f14986h, this.f14987i, this.f14988j, bVar, this.f14990l, this.f14991m, this.f14992n, this.f14993o, this.f14995q, this.f14996r, this.f14997s, this.f14998t, this.f14994p);
    }

    public q0 d(J0.D.b bVar, long j10, long j11, long j12, long j13, J0.l0 l0Var, N0.E e10, List list) {
        return new q0(this.f14979a, bVar, j11, j12, this.f14983e, this.f14984f, this.f14985g, l0Var, e10, list, this.f14989k, this.f14990l, this.f14991m, this.f14992n, this.f14993o, this.f14995q, j13, j10, SystemClock.elapsedRealtime(), this.f14994p);
    }

    public q0 e(boolean z10, int i10, int i11) {
        return new q0(this.f14979a, this.f14980b, this.f14981c, this.f14982d, this.f14983e, this.f14984f, this.f14985g, this.f14986h, this.f14987i, this.f14988j, this.f14989k, z10, i10, i11, this.f14993o, this.f14995q, this.f14996r, this.f14997s, this.f14998t, this.f14994p);
    }

    public q0 f(C1221h c1221h) {
        return new q0(this.f14979a, this.f14980b, this.f14981c, this.f14982d, this.f14983e, c1221h, this.f14985g, this.f14986h, this.f14987i, this.f14988j, this.f14989k, this.f14990l, this.f14991m, this.f14992n, this.f14993o, this.f14995q, this.f14996r, this.f14997s, this.f14998t, this.f14994p);
    }

    public q0 g(p152l0.E e10) {
        return new q0(this.f14979a, this.f14980b, this.f14981c, this.f14982d, this.f14983e, this.f14984f, this.f14985g, this.f14986h, this.f14987i, this.f14988j, this.f14989k, this.f14990l, this.f14991m, this.f14992n, e10, this.f14995q, this.f14996r, this.f14997s, this.f14998t, this.f14994p);
    }

    public q0 h(int i10) {
        return new q0(this.f14979a, this.f14980b, this.f14981c, this.f14982d, i10, this.f14984f, this.f14985g, this.f14986h, this.f14987i, this.f14988j, this.f14989k, this.f14990l, this.f14991m, this.f14992n, this.f14993o, this.f14995q, this.f14996r, this.f14997s, this.f14998t, this.f14994p);
    }

    public q0 i(boolean z10) {
        return new q0(this.f14979a, this.f14980b, this.f14981c, this.f14982d, this.f14983e, this.f14984f, this.f14985g, this.f14986h, this.f14987i, this.f14988j, this.f14989k, this.f14990l, this.f14991m, this.f14992n, this.f14993o, this.f14995q, this.f14996r, this.f14997s, this.f14998t, z10);
    }

    public q0 j(p152l0.K k10) {
        return new q0(k10, this.f14980b, this.f14981c, this.f14982d, this.f14983e, this.f14984f, this.f14985g, this.f14986h, this.f14987i, this.f14988j, this.f14989k, this.f14990l, this.f14991m, this.f14992n, this.f14993o, this.f14995q, this.f14996r, this.f14997s, this.f14998t, this.f14994p);
    }

    public long m() {
        long j10;
        long j11;
        if (!n()) {
            return this.f14997s;
        }
        do {
            j10 = this.f14998t;
            j11 = this.f14997s;
        } while (j10 != this.f14998t);
        return p191o0.N.U0(p191o0.N.A1(j11) + ((long) ((SystemClock.elapsedRealtime() - j10) * this.f14993o.f31040a)));
    }

    public boolean n() {
        return this.f14983e == 3 && this.f14990l && this.f14992n == 0;
    }

    public void o(long j10) {
        this.f14997s = j10;
        this.f14998t = SystemClock.elapsedRealtime();
    }
}
