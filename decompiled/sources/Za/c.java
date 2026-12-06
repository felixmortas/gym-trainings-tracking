package Za;

import java.time.Duration;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes2.dex */
final class c extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Duration f10122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Duration f10123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f10124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Predicate f10125f;

    static final class b extends f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f10126a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Duration f10127b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Duration f10128c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private double f10129d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Predicate f10130e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte f10131f;

        b() {
        }

        @Override // Za.f.a
        f a() {
            if (this.f10131f == 3 && this.f10127b != null && this.f10128c != null) {
                return new c(this.f10126a, this.f10127b, this.f10128c, this.f10129d, this.f10130e);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f10131f & 1) == 0) {
                sb2.append(" maxAttempts");
            }
            if (this.f10127b == null) {
                sb2.append(" initialBackoff");
            }
            if (this.f10128c == null) {
                sb2.append(" maxBackoff");
            }
            if ((this.f10131f & 2) == 0) {
                sb2.append(" backoffMultiplier");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // Za.f.a
        public f.a c(double d10) {
            this.f10129d = d10;
            this.f10131f = (byte) (this.f10131f | 2);
            return this;
        }

        @Override // Za.f.a
        public f.a d(Duration duration) {
            if (duration == null) {
                throw new NullPointerException("Null initialBackoff");
            }
            this.f10127b = duration;
            return this;
        }

        @Override // Za.f.a
        public f.a e(Duration duration) {
            if (duration == null) {
                throw new NullPointerException("Null maxBackoff");
            }
            this.f10128c = duration;
            return this;
        }

        public f.a f(int i10) {
            this.f10126a = i10;
            this.f10131f = (byte) (this.f10131f | 1);
            return this;
        }
    }

    @Override // Za.f
    public double b() {
        return this.f10124e;
    }

    @Override // Za.f
    public Duration d() {
        return this.f10122c;
    }

    @Override // Za.f
    public int e() {
        return this.f10121b;
    }

    public boolean equals(Object obj) {
        Predicate predicate;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f10121b == fVar.e() && this.f10122c.equals(fVar.d()) && this.f10123d.equals(fVar.f()) && Double.doubleToLongBits(this.f10124e) == Double.doubleToLongBits(fVar.b()) && ((predicate = this.f10125f) != null ? predicate.equals(fVar.g()) : fVar.g() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // Za.f
    public Duration f() {
        return this.f10123d;
    }

    @Override // Za.f
    public Predicate g() {
        return this.f10125f;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f10121b ^ 1000003) * 1000003) ^ this.f10122c.hashCode()) * 1000003) ^ this.f10123d.hashCode()) * 1000003) ^ ((int) ((Double.doubleToLongBits(this.f10124e) >>> 32) ^ Double.doubleToLongBits(this.f10124e)))) * 1000003;
        Predicate predicate = this.f10125f;
        return iHashCode ^ (predicate == null ? 0 : predicate.hashCode());
    }

    public String toString() {
        return "RetryPolicy{maxAttempts=" + this.f10121b + ", initialBackoff=" + this.f10122c + ", maxBackoff=" + this.f10123d + ", backoffMultiplier=" + this.f10124e + ", retryExceptionPredicate=" + this.f10125f + "}";
    }

    private c(int i10, Duration duration, Duration duration2, double d10, Predicate predicate) {
        this.f10121b = i10;
        this.f10122c = duration;
        this.f10123d = duration2;
        this.f10124e = d10;
        this.f10125f = predicate;
    }
}
