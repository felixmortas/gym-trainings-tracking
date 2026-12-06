package p308x0;

import android.media.AudioTimestamp;
import android.media.AudioTrack;

/* JADX INFO: renamed from: x0.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C2431z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f38028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f38029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f38030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f38031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f38032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f38033f;

    /* JADX INFO: renamed from: x0.z$a */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AudioTrack f38034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AudioTimestamp f38035b = new AudioTimestamp();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f38036c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f38037d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f38038e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f38039f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f38040g;

        public a(AudioTrack audioTrack) {
            this.f38034a = audioTrack;
        }

        public void a() {
            this.f38039f = true;
        }

        public long b() {
            return this.f38038e;
        }

        public long c() {
            return this.f38035b.nanoTime / 1000;
        }

        public boolean d() {
            boolean timestamp = this.f38034a.getTimestamp(this.f38035b);
            if (timestamp) {
                long j10 = this.f38035b.framePosition;
                long j11 = this.f38037d;
                if (j11 > j10) {
                    if (this.f38039f) {
                        this.f38040g += j11;
                        this.f38039f = false;
                    } else {
                        this.f38036c++;
                    }
                }
                this.f38037d = j10;
                this.f38038e = j10 + this.f38040g + (this.f38036c << 32);
            }
            return timestamp;
        }
    }

    public C2431z(AudioTrack audioTrack) {
        this.f38028a = new a(audioTrack);
        h();
    }

    private void i(int i10) {
        this.f38029b = i10;
        if (i10 == 0) {
            this.f38032e = 0L;
            this.f38033f = -1L;
            this.f38030c = System.nanoTime() / 1000;
            this.f38031d = 10000L;
            return;
        }
        if (i10 == 1) {
            this.f38031d = 10000L;
            return;
        }
        if (i10 == 2 || i10 == 3) {
            this.f38031d = 10000000L;
        } else {
            if (i10 != 4) {
                throw new IllegalStateException();
            }
            this.f38031d = 500000L;
        }
    }

    public void a() {
        if (this.f38029b == 4) {
            h();
        }
    }

    public void b() {
        a aVar = this.f38028a;
        if (aVar != null) {
            aVar.a();
        }
    }

    public long c() {
        a aVar = this.f38028a;
        if (aVar != null) {
            return aVar.b();
        }
        return -1L;
    }

    public long d() {
        a aVar = this.f38028a;
        if (aVar != null) {
            return aVar.c();
        }
        return -9223372036854775807L;
    }

    public boolean e() {
        return this.f38029b == 2;
    }

    public boolean f(long j10) {
        a aVar = this.f38028a;
        if (aVar == null || j10 - this.f38032e < this.f38031d) {
            return false;
        }
        this.f38032e = j10;
        boolean zD = aVar.d();
        int i10 = this.f38029b;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            throw new IllegalStateException();
                        }
                    } else if (zD) {
                        h();
                        return zD;
                    }
                } else if (!zD) {
                    h();
                    return zD;
                }
            } else {
                if (!zD) {
                    h();
                    return zD;
                }
                if (this.f38028a.b() > this.f38033f) {
                    i(2);
                    return zD;
                }
            }
        } else {
            if (zD) {
                if (this.f38028a.c() < this.f38030c) {
                    return false;
                }
                this.f38033f = this.f38028a.b();
                i(1);
                return zD;
            }
            if (j10 - this.f38030c > 500000) {
                i(3);
            }
        }
        return zD;
    }

    public void g() {
        i(4);
    }

    public void h() {
        if (this.f38028a != null) {
            i(0);
        }
    }
}
