package p248s5;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class b extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f35597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f35598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f35599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f35600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f35601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f35602f;

    /* JADX INFO: renamed from: s5.b$b, reason: collision with other inner class name */
    static final class C0629b extends i.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f35603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f35604b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private h f35605c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f35606d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f35607e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Map f35608f;

        C0629b() {
        }

        @Override // s5.i.a
        public i d() {
            String str = "";
            if (this.f35603a == null) {
                str = " transportName";
            }
            if (this.f35605c == null) {
                str = str + " encodedPayload";
            }
            if (this.f35606d == null) {
                str = str + " eventMillis";
            }
            if (this.f35607e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f35608f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new b(this.f35603a, this.f35604b, this.f35605c, this.f35606d.longValue(), this.f35607e.longValue(), this.f35608f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // s5.i.a
        protected Map e() {
            Map map = this.f35608f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // s5.i.a
        protected i.a f(Map map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.f35608f = map;
            return this;
        }

        @Override // s5.i.a
        public i.a g(Integer num) {
            this.f35604b = num;
            return this;
        }

        @Override // s5.i.a
        public i.a h(h hVar) {
            if (hVar == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.f35605c = hVar;
            return this;
        }

        @Override // s5.i.a
        public i.a i(long j10) {
            this.f35606d = Long.valueOf(j10);
            return this;
        }

        @Override // s5.i.a
        public i.a j(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f35603a = str;
            return this;
        }

        @Override // s5.i.a
        public i.a k(long j10) {
            this.f35607e = Long.valueOf(j10);
            return this;
        }
    }

    @Override // p248s5.i
    protected Map c() {
        return this.f35602f;
    }

    @Override // p248s5.i
    public Integer d() {
        return this.f35598b;
    }

    @Override // p248s5.i
    public h e() {
        return this.f35599c;
    }

    public boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f35597a.equals(iVar.j()) && ((num = this.f35598b) != null ? num.equals(iVar.d()) : iVar.d() == null) && this.f35599c.equals(iVar.e()) && this.f35600d == iVar.f() && this.f35601e == iVar.k() && this.f35602f.equals(iVar.c())) {
                return true;
            }
        }
        return false;
    }

    @Override // p248s5.i
    public long f() {
        return this.f35600d;
    }

    public int hashCode() {
        int iHashCode = (this.f35597a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f35598b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f35599c.hashCode()) * 1000003;
        long j10 = this.f35600d;
        int i10 = (iHashCode2 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f35601e;
        return ((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f35602f.hashCode();
    }

    @Override // p248s5.i
    public String j() {
        return this.f35597a;
    }

    @Override // p248s5.i
    public long k() {
        return this.f35601e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f35597a + ", code=" + this.f35598b + ", encodedPayload=" + this.f35599c + ", eventMillis=" + this.f35600d + ", uptimeMillis=" + this.f35601e + ", autoMetadata=" + this.f35602f + "}";
    }

    private b(String str, Integer num, h hVar, long j10, long j11, Map map) {
        this.f35597a = str;
        this.f35598b = num;
        this.f35599c = hVar;
        this.f35600d = j10;
        this.f35601e = j11;
        this.f35602f = map;
    }
}
