package Q0;

import p152l0.T;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f6088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f6089b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private T f6094g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f6096i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q.a f6090c = new q.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p191o0.G f6091d = new p191o0.G();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p191o0.G f6092e = new p191o0.G();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p191o0.s f6093f = new p191o0.s();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private T f6095h = T.f31243e;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f6097j = -9223372036854775807L;

    interface a {
        void a(T t10);

        void b();

        void c(long j10, long j11, long j12, boolean z10);
    }

    public t(a aVar, q qVar) {
        this.f6088a = aVar;
        this.f6089b = qVar;
    }

    private void a() {
        AbstractC2240a.i(Long.valueOf(this.f6093f.d()));
        this.f6088a.b();
    }

    private static Object c(p191o0.G g10) {
        AbstractC2240a.a(g10.l() > 0);
        while (g10.l() > 1) {
            g10.i();
        }
        return AbstractC2240a.e(g10.i());
    }

    private boolean f(long j10) {
        Long l10 = (Long) this.f6092e.j(j10);
        if (l10 == null || l10.longValue() == this.f6096i) {
            return false;
        }
        this.f6096i = l10.longValue();
        return true;
    }

    private boolean g(long j10) {
        T t10 = (T) this.f6091d.j(j10);
        if (t10 == null || t10.equals(T.f31243e) || t10.equals(this.f6095h)) {
            return false;
        }
        this.f6095h = t10;
        return true;
    }

    private void i(boolean z10) {
        long jLongValue = ((Long) AbstractC2240a.i(Long.valueOf(this.f6093f.d()))).longValue();
        if (g(jLongValue)) {
            this.f6088a.a(this.f6095h);
        }
        this.f6088a.c(z10 ? -1L : this.f6090c.g(), jLongValue, this.f6096i, this.f6089b.i());
    }

    public void b() {
        this.f6093f.a();
        this.f6097j = -9223372036854775807L;
        if (this.f6092e.l() > 0) {
            Long l10 = (Long) c(this.f6092e);
            l10.longValue();
            this.f6092e.a(0L, l10);
        }
        if (this.f6094g != null) {
            this.f6091d.c();
        } else if (this.f6091d.l() > 0) {
            this.f6094g = (T) c(this.f6091d);
        }
    }

    public boolean d(long j10) {
        long j11 = this.f6097j;
        return j11 != -9223372036854775807L && j11 >= j10;
    }

    public boolean e() {
        return this.f6089b.d(true);
    }

    public void h(long j10, long j11) {
        while (!this.f6093f.c()) {
            long jB = this.f6093f.b();
            if (f(jB)) {
                this.f6089b.j();
            }
            int iC = this.f6089b.c(jB, j10, j11, this.f6096i, false, this.f6090c);
            if (iC == 0 || iC == 1) {
                this.f6097j = jB;
                i(iC == 0);
            } else if (iC != 2 && iC != 3 && iC != 4) {
                if (iC != 5) {
                    throw new IllegalStateException(String.valueOf(iC));
                }
                return;
            } else {
                this.f6097j = jB;
                a();
            }
        }
    }

    public void j(float f10) {
        AbstractC2240a.a(f10 > 0.0f);
        this.f6089b.r(f10);
    }
}
