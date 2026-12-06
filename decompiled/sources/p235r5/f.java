package p235r5;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class f extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f35195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f35196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f35197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f35198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f35199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f35200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final o f35201g;

    static final class b extends l.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f35202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f35203b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f35204c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f35205d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f35206e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Long f35207f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private o f35208g;

        b() {
        }

        @Override // r5.l.a
        public l a() {
            String str = "";
            if (this.f35202a == null) {
                str = " eventTimeMs";
            }
            if (this.f35204c == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f35207f == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new f(this.f35202a.longValue(), this.f35203b, this.f35204c.longValue(), this.f35205d, this.f35206e, this.f35207f.longValue(), this.f35208g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // r5.l.a
        public l.a b(Integer num) {
            this.f35203b = num;
            return this;
        }

        @Override // r5.l.a
        public l.a c(long j10) {
            this.f35202a = Long.valueOf(j10);
            return this;
        }

        @Override // r5.l.a
        public l.a d(long j10) {
            this.f35204c = Long.valueOf(j10);
            return this;
        }

        @Override // r5.l.a
        public l.a e(o oVar) {
            this.f35208g = oVar;
            return this;
        }

        @Override // r5.l.a
        l.a f(byte[] bArr) {
            this.f35205d = bArr;
            return this;
        }

        @Override // r5.l.a
        l.a g(String str) {
            this.f35206e = str;
            return this;
        }

        @Override // r5.l.a
        public l.a h(long j10) {
            this.f35207f = Long.valueOf(j10);
            return this;
        }
    }

    @Override // p235r5.l
    public Integer b() {
        return this.f35196b;
    }

    @Override // p235r5.l
    public long c() {
        return this.f35195a;
    }

    @Override // p235r5.l
    public long d() {
        return this.f35197c;
    }

    @Override // p235r5.l
    public o e() {
        return this.f35201g;
    }

    public boolean equals(Object obj) {
        Integer num;
        String str;
        o oVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.f35195a == lVar.c() && ((num = this.f35196b) != null ? num.equals(lVar.b()) : lVar.b() == null) && this.f35197c == lVar.d()) {
                if (Arrays.equals(this.f35198d, lVar instanceof f ? ((f) lVar).f35198d : lVar.f()) && ((str = this.f35199e) != null ? str.equals(lVar.g()) : lVar.g() == null) && this.f35200f == lVar.h() && ((oVar = this.f35201g) != null ? oVar.equals(lVar.e()) : lVar.e() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p235r5.l
    public byte[] f() {
        return this.f35198d;
    }

    @Override // p235r5.l
    public String g() {
        return this.f35199e;
    }

    @Override // p235r5.l
    public long h() {
        return this.f35200f;
    }

    public int hashCode() {
        long j10 = this.f35195a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f35196b;
        int iHashCode = num == null ? 0 : num.hashCode();
        long j11 = this.f35197c;
        int iHashCode2 = (((((i10 ^ iHashCode) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f35198d)) * 1000003;
        String str = this.f35199e;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        long j12 = this.f35200f;
        int i11 = (((iHashCode2 ^ iHashCode3) * 1000003) ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003;
        o oVar = this.f35201g;
        return i11 ^ (oVar != null ? oVar.hashCode() : 0);
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f35195a + ", eventCode=" + this.f35196b + ", eventUptimeMs=" + this.f35197c + ", sourceExtension=" + Arrays.toString(this.f35198d) + ", sourceExtensionJsonProto3=" + this.f35199e + ", timezoneOffsetSeconds=" + this.f35200f + ", networkConnectionInfo=" + this.f35201g + "}";
    }

    private f(long j10, Integer num, long j11, byte[] bArr, String str, long j12, o oVar) {
        this.f35195a = j10;
        this.f35196b = num;
        this.f35197c = j11;
        this.f35198d = bArr;
        this.f35199e = str;
        this.f35200f = j12;
        this.f35201g = oVar;
    }
}
