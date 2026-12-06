package com.onesignal.debug.internal.crash;

/* JADX INFO: loaded from: classes2.dex */
public interface d {

    public static final class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f24169a;

        public a(long j10) {
            this.f24169a = j10;
        }

        public final long a() {
            return this.f24169a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.f24169a == ((a) obj).f24169a;
        }

        public int hashCode() {
            return Long.hashCode(this.f24169a);
        }

        public String toString() {
            return "BackgroundWarning(durationMs=" + this.f24169a + ')';
        }
    }

    public static final class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f24170a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f24171b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f24172c;

        public b(long j10, long j11, boolean z10) {
            this.f24170a = j10;
            this.f24171b = j11;
            this.f24172c = z10;
        }

        public final long a() {
            return this.f24170a;
        }

        public final long b() {
            return this.f24171b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f24170a == bVar.f24170a && this.f24171b == bVar.f24171b && this.f24172c == bVar.f24172c;
        }

        public int hashCode() {
            return (((Long.hashCode(this.f24170a) * 31) + Long.hashCode(this.f24171b)) * 31) + Boolean.hashCode(this.f24172c);
        }

        public String toString() {
            return "Deduped(durationMs=" + this.f24170a + ", sinceLastReportMs=" + this.f24171b + ", inForeground=" + this.f24172c + ')';
        }
    }

    public static final class c implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f24173a;

        public c(long j10) {
            this.f24173a = j10;
        }

        public final long a() {
            return this.f24173a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && this.f24173a == ((c) obj).f24173a;
        }

        public int hashCode() {
            return Long.hashCode(this.f24173a);
        }

        public String toString() {
            return "ForegroundAnr(durationMs=" + this.f24173a + ')';
        }
    }

    /* JADX INFO: renamed from: com.onesignal.debug.internal.crash.d$d, reason: collision with other inner class name */
    public static final class C0416d implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f24174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f24175b;

        public C0416d(long j10, long j11) {
            this.f24174a = j10;
            this.f24175b = j11;
        }

        public final long a() {
            return this.f24174a;
        }

        public final long b() {
            return this.f24175b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0416d)) {
                return false;
            }
            C0416d c0416d = (C0416d) obj;
            return this.f24174a == c0416d.f24174a && this.f24175b == c0416d.f24175b;
        }

        public int hashCode() {
            return (Long.hashCode(this.f24174a) * 31) + Long.hashCode(this.f24175b);
        }

        public String toString() {
            return "FrozenProcess(actualSleepMs=" + this.f24174a + ", expectedSleepMs=" + this.f24175b + ')';
        }
    }

    public static final class e implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f24176a = new e();

        private e() {
        }
    }
}
