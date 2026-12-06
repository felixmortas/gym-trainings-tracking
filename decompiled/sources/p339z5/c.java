package p339z5;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class c extends f.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f39136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f39137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f39138c;

    static final class b extends f.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f39139a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f39140b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set f39141c;

        b() {
        }

        @Override // z5.f.b.a
        public f.b a() {
            String str = "";
            if (this.f39139a == null) {
                str = " delta";
            }
            if (this.f39140b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f39141c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new c(this.f39139a.longValue(), this.f39140b.longValue(), this.f39141c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // z5.f.b.a
        public f.b.a b(long j10) {
            this.f39139a = Long.valueOf(j10);
            return this;
        }

        @Override // z5.f.b.a
        public f.b.a c(Set set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.f39141c = set;
            return this;
        }

        @Override // z5.f.b.a
        public f.b.a d(long j10) {
            this.f39140b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // z5.f.b
    long b() {
        return this.f39136a;
    }

    @Override // z5.f.b
    Set c() {
        return this.f39138c;
    }

    @Override // z5.f.b
    long d() {
        return this.f39137b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f.b) {
            f.b bVar = (f.b) obj;
            if (this.f39136a == bVar.b() && this.f39137b == bVar.d() && this.f39138c.equals(bVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f39136a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        long j11 = this.f39137b;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f39138c.hashCode();
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f39136a + ", maxAllowedDelay=" + this.f39137b + ", flags=" + this.f39138c + "}";
    }

    private c(long j10, long j11, Set set) {
        this.f39136a = j10;
        this.f39137b = j11;
        this.f39138c = set;
    }
}
