package androidx.media3.exoplayer;

import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f14416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f14417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f14418c;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f14419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f14420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f14421c;

        public W d() {
            return new W(this);
        }

        public b e(long j10) {
            AbstractC2240a.a(j10 >= 0 || j10 == -9223372036854775807L);
            this.f14421c = j10;
            return this;
        }

        public b f(long j10) {
            this.f14419a = j10;
            return this;
        }

        public b g(float f10) {
            AbstractC2240a.a(f10 > 0.0f || f10 == -3.4028235E38f);
            this.f14420b = f10;
            return this;
        }

        public b() {
            this.f14419a = -9223372036854775807L;
            this.f14420b = -3.4028235E38f;
            this.f14421c = -9223372036854775807L;
        }

        private b(W w10) {
            this.f14419a = w10.f14416a;
            this.f14420b = w10.f14417b;
            this.f14421c = w10.f14418c;
        }
    }

    public b a() {
        return new b();
    }

    public boolean b(long j10) {
        long j11 = this.f14418c;
        return (j11 == -9223372036854775807L || j10 == -9223372036854775807L || j11 < j10) ? false : true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W)) {
            return false;
        }
        W w10 = (W) obj;
        return this.f14416a == w10.f14416a && this.f14417b == w10.f14417b && this.f14418c == w10.f14418c;
    }

    public int hashCode() {
        return K6.j.b(Long.valueOf(this.f14416a), Float.valueOf(this.f14417b), Long.valueOf(this.f14418c));
    }

    private W(b bVar) {
        this.f14416a = bVar.f14419a;
        this.f14417b = bVar.f14420b;
        this.f14418c = bVar.f14421c;
    }
}
