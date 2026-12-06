package p012ab;

/* JADX INFO: loaded from: classes2.dex */
public class B extends d.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f10333d;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'c' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f10334c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f10335d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f10336e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f10337f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a f10338g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a f10339h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final a f10340i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final a f10341j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final a f10342k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f10343l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final a f10344m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final a f10345n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final /* synthetic */ a[] f10346o;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f10347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final A f10348b;

        static {
            A a10 = A.SPAN;
            f10334c = new a("OTLP_GRPC_SPAN_EXPORTER", 0, "otlp_grpc_span_exporter", a10);
            f10335d = new a("OTLP_HTTP_SPAN_EXPORTER", 1, "otlp_http_span_exporter", a10);
            f10336e = new a("OTLP_HTTP_JSON_SPAN_EXPORTER", 2, "otlp_http_json_span_exporter", a10);
            A a11 = A.LOG;
            f10337f = new a("OTLP_GRPC_LOG_EXPORTER", 3, "otlp_grpc_log_exporter", a11);
            f10338g = new a("OTLP_HTTP_LOG_EXPORTER", 4, "otlp_http_log_exporter", a11);
            f10339h = new a("OTLP_HTTP_JSON_LOG_EXPORTER", 5, "otlp_http_json_log_exporter", a11);
            A a12 = A.METRIC;
            f10340i = new a("OTLP_GRPC_METRIC_EXPORTER", 6, "otlp_grpc_metric_exporter", a12);
            f10341j = new a("OTLP_HTTP_METRIC_EXPORTER", 7, "otlp_http_metric_exporter", a12);
            f10342k = new a("OTLP_HTTP_JSON_METRIC_EXPORTER", 8, "otlp_http_json_metric_exporter", a12);
            f10343l = new a("ZIPKIN_HTTP_SPAN_EXPORTER", 9, "zipkin_http_span_exporter", a10);
            f10344m = new a("ZIPKIN_HTTP_JSON_SPAN_EXPORTER", 10, "zipkin_http_span_exporter", a10);
            f10345n = new a("OTLP_GRPC_PROFILES_EXPORTER", 11, "TBD", A.PROFILE);
            f10346o = a();
        }

        private a(String str, int i10, String str2, A a10) {
            super(str, i10);
            this.f10347a = str2;
            this.f10348b = a10;
        }

        private static /* synthetic */ a[] a() {
            return new a[]{f10334c, f10335d, f10336e, f10337f, f10338g, f10339h, f10340i, f10341j, f10342k, f10343l, f10344m, f10345n};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f10346o.clone();
        }

        public A b() {
            return this.f10348b;
        }
    }

    B(a aVar) {
        super(aVar.f10347a);
        this.f10333d = aVar;
    }

    @Override // ab.d.b, p012ab.d
    public /* bridge */ /* synthetic */ String b() {
        return super.b();
    }

    @Override // ab.d.b, p012ab.d
    public /* bridge */ /* synthetic */ String c() {
        return super.c();
    }

    public a e() {
        return this.f10333d;
    }
}
