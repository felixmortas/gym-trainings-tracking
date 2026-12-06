package p235r5;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class g extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f35209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f35210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f35211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f35212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f35213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f35214f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p f35215g;

    static final class b extends m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f35216a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f35217b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private k f35218c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f35219d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f35220e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List f35221f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private p f35222g;

        b() {
        }

        @Override // r5.m.a
        public m a() {
            String str = "";
            if (this.f35216a == null) {
                str = " requestTimeMs";
            }
            if (this.f35217b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new g(this.f35216a.longValue(), this.f35217b.longValue(), this.f35218c, this.f35219d, this.f35220e, this.f35221f, this.f35222g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // r5.m.a
        public m.a b(k kVar) {
            this.f35218c = kVar;
            return this;
        }

        @Override // r5.m.a
        public m.a c(List list) {
            this.f35221f = list;
            return this;
        }

        @Override // r5.m.a
        m.a d(Integer num) {
            this.f35219d = num;
            return this;
        }

        @Override // r5.m.a
        m.a e(String str) {
            this.f35220e = str;
            return this;
        }

        @Override // r5.m.a
        public m.a f(p pVar) {
            this.f35222g = pVar;
            return this;
        }

        @Override // r5.m.a
        public m.a g(long j10) {
            this.f35216a = Long.valueOf(j10);
            return this;
        }

        @Override // r5.m.a
        public m.a h(long j10) {
            this.f35217b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // p235r5.m
    public k b() {
        return this.f35211c;
    }

    @Override // p235r5.m
    public List c() {
        return this.f35214f;
    }

    @Override // p235r5.m
    public Integer d() {
        return this.f35212d;
    }

    @Override // p235r5.m
    public String e() {
        return this.f35213e;
    }

    public boolean equals(Object obj) {
        k kVar;
        Integer num;
        String str;
        List list;
        p pVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (this.f35209a == mVar.g() && this.f35210b == mVar.h() && ((kVar = this.f35211c) != null ? kVar.equals(mVar.b()) : mVar.b() == null) && ((num = this.f35212d) != null ? num.equals(mVar.d()) : mVar.d() == null) && ((str = this.f35213e) != null ? str.equals(mVar.e()) : mVar.e() == null) && ((list = this.f35214f) != null ? list.equals(mVar.c()) : mVar.c() == null) && ((pVar = this.f35215g) != null ? pVar.equals(mVar.f()) : mVar.f() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // p235r5.m
    public p f() {
        return this.f35215g;
    }

    @Override // p235r5.m
    public long g() {
        return this.f35209a;
    }

    @Override // p235r5.m
    public long h() {
        return this.f35210b;
    }

    public int hashCode() {
        long j10 = this.f35209a;
        long j11 = this.f35210b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003;
        k kVar = this.f35211c;
        int iHashCode = (i10 ^ (kVar == null ? 0 : kVar.hashCode())) * 1000003;
        Integer num = this.f35212d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f35213e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f35214f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        p pVar = this.f35215g;
        return iHashCode4 ^ (pVar != null ? pVar.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f35209a + ", requestUptimeMs=" + this.f35210b + ", clientInfo=" + this.f35211c + ", logSource=" + this.f35212d + ", logSourceName=" + this.f35213e + ", logEvents=" + this.f35214f + ", qosTier=" + this.f35215g + "}";
    }

    private g(long j10, long j11, k kVar, Integer num, String str, List list, p pVar) {
        this.f35209a = j10;
        this.f35210b = j11;
        this.f35211c = kVar;
        this.f35212d = num;
        this.f35213e = str;
        this.f35214f = list;
        this.f35215g = pVar;
    }
}
