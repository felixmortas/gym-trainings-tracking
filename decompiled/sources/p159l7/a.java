package p159l7;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final a f31833p = new C0577a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f31834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f31835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f31836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f31837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f31838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f31839f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f31840g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f31841h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f31842i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f31843j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f31844k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b f31845l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f31846m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f31847n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f31848o;

    /* JADX INFO: renamed from: l7.a$a, reason: collision with other inner class name */
    public static final class C0577a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f31849a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f31850b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f31851c = "";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f31852d = c.UNKNOWN;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d f31853e = d.UNKNOWN_OS;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f31854f = "";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f31855g = "";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f31856h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f31857i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f31858j = "";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f31859k = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private b f31860l = b.UNKNOWN_EVENT;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f31861m = "";

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private long f31862n = 0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private String f31863o = "";

        C0577a() {
        }

        public a a() {
            return new a(this.f31849a, this.f31850b, this.f31851c, this.f31852d, this.f31853e, this.f31854f, this.f31855g, this.f31856h, this.f31857i, this.f31858j, this.f31859k, this.f31860l, this.f31861m, this.f31862n, this.f31863o);
        }

        public C0577a b(String str) {
            this.f31861m = str;
            return this;
        }

        public C0577a c(String str) {
            this.f31855g = str;
            return this;
        }

        public C0577a d(String str) {
            this.f31863o = str;
            return this;
        }

        public C0577a e(b bVar) {
            this.f31860l = bVar;
            return this;
        }

        public C0577a f(String str) {
            this.f31851c = str;
            return this;
        }

        public C0577a g(String str) {
            this.f31850b = str;
            return this;
        }

        public C0577a h(c cVar) {
            this.f31852d = cVar;
            return this;
        }

        public C0577a i(String str) {
            this.f31854f = str;
            return this;
        }

        public C0577a j(long j10) {
            this.f31849a = j10;
            return this;
        }

        public C0577a k(d dVar) {
            this.f31853e = dVar;
            return this;
        }

        public C0577a l(String str) {
            this.f31858j = str;
            return this;
        }

        public C0577a m(int i10) {
            this.f31857i = i10;
            return this;
        }
    }

    public enum b implements p022b7.c {
        UNKNOWN_EVENT(0),
        MESSAGE_DELIVERED(1),
        MESSAGE_OPEN(2);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f31868a;

        b(int i10) {
            this.f31868a = i10;
        }

        @Override // p022b7.c
        public int d() {
            return this.f31868a;
        }
    }

    public enum c implements p022b7.c {
        UNKNOWN(0),
        DATA_MESSAGE(1),
        TOPIC(2),
        DISPLAY_NOTIFICATION(3);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f31874a;

        c(int i10) {
            this.f31874a = i10;
        }

        @Override // p022b7.c
        public int d() {
            return this.f31874a;
        }
    }

    public enum d implements p022b7.c {
        UNKNOWN_OS(0),
        ANDROID(1),
        IOS(2),
        WEB(3);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f31880a;

        d(int i10) {
            this.f31880a = i10;
        }

        @Override // p022b7.c
        public int d() {
            return this.f31880a;
        }
    }

    a(long j10, String str, String str2, c cVar, d dVar, String str3, String str4, int i10, int i11, String str5, long j11, b bVar, String str6, long j12, String str7) {
        this.f31834a = j10;
        this.f31835b = str;
        this.f31836c = str2;
        this.f31837d = cVar;
        this.f31838e = dVar;
        this.f31839f = str3;
        this.f31840g = str4;
        this.f31841h = i10;
        this.f31842i = i11;
        this.f31843j = str5;
        this.f31844k = j11;
        this.f31845l = bVar;
        this.f31846m = str6;
        this.f31847n = j12;
        this.f31848o = str7;
    }

    public static C0577a p() {
        return new C0577a();
    }

    public String a() {
        return this.f31846m;
    }

    public long b() {
        return this.f31844k;
    }

    public long c() {
        return this.f31847n;
    }

    public String d() {
        return this.f31840g;
    }

    public String e() {
        return this.f31848o;
    }

    public b f() {
        return this.f31845l;
    }

    public String g() {
        return this.f31836c;
    }

    public String h() {
        return this.f31835b;
    }

    public c i() {
        return this.f31837d;
    }

    public String j() {
        return this.f31839f;
    }

    public int k() {
        return this.f31841h;
    }

    public long l() {
        return this.f31834a;
    }

    public d m() {
        return this.f31838e;
    }

    public String n() {
        return this.f31843j;
    }

    public int o() {
        return this.f31842i;
    }
}
