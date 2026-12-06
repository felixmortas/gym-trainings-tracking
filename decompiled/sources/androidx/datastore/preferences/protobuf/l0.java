package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public abstract class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f13354a = c(1, 3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f13355b = c(1, 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f13356c = c(2, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f13357d = c(3, 2);

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'e' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f13358c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f13359d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final b f13360e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final b f13361f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final b f13362g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final b f13363h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final b f13364i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final b f13365j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final b f13366k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final b f13367l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final b f13368m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final b f13369n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final b f13370o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final b f13371p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f13372q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final b f13373r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final b f13374s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final b f13375t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ b[] f13376u;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f13377a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f13378b;

        final enum a extends b {
            a(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }
        }

        /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l0$b$b, reason: collision with other inner class name */
        final enum C0248b extends b {
            C0248b(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }
        }

        final enum c extends b {
            c(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }
        }

        final enum d extends b {
            d(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }
        }

        static {
            b bVar = new b("DOUBLE", 0, c.DOUBLE, 1);
            f13358c = bVar;
            b bVar2 = new b("FLOAT", 1, c.FLOAT, 5);
            f13359d = bVar2;
            c cVar = c.LONG;
            b bVar3 = new b("INT64", 2, cVar, 0);
            f13360e = bVar3;
            b bVar4 = new b("UINT64", 3, cVar, 0);
            f13361f = bVar4;
            c cVar2 = c.INT;
            b bVar5 = new b("INT32", 4, cVar2, 0);
            f13362g = bVar5;
            b bVar6 = new b("FIXED64", 5, cVar, 1);
            f13363h = bVar6;
            b bVar7 = new b("FIXED32", 6, cVar2, 5);
            f13364i = bVar7;
            b bVar8 = new b("BOOL", 7, c.BOOLEAN, 0);
            f13365j = bVar8;
            a aVar = new a("STRING", 8, c.STRING, 2);
            f13366k = aVar;
            c cVar3 = c.MESSAGE;
            C0248b c0248b = new C0248b("GROUP", 9, cVar3, 3);
            f13367l = c0248b;
            c cVar4 = new c("MESSAGE", 10, cVar3, 2);
            f13368m = cVar4;
            d dVar = new d("BYTES", 11, c.BYTE_STRING, 2);
            f13369n = dVar;
            b bVar9 = new b("UINT32", 12, cVar2, 0);
            f13370o = bVar9;
            b bVar10 = new b("ENUM", 13, c.ENUM, 0);
            f13371p = bVar10;
            b bVar11 = new b("SFIXED32", 14, cVar2, 5);
            f13372q = bVar11;
            b bVar12 = new b("SFIXED64", 15, cVar, 1);
            f13373r = bVar12;
            b bVar13 = new b("SINT32", 16, cVar2, 0);
            f13374s = bVar13;
            b bVar14 = new b("SINT64", 17, cVar, 0);
            f13375t = bVar14;
            f13376u = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, aVar, c0248b, cVar4, dVar, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f13376u.clone();
        }

        public c a() {
            return this.f13377a;
        }

        public int b() {
            return this.f13378b;
        }

        private b(String str, int i10, c cVar, int i11) {
            super(str, i10);
            this.f13377a = cVar;
            this.f13378b = i11;
        }
    }

    public enum c {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(0.0d)),
        BOOLEAN(Boolean.FALSE),
        STRING(""),
        BYTE_STRING(AbstractC1152f.f13267b),
        ENUM(null),
        MESSAGE(null);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f13389a;

        c(Object obj) {
            this.f13389a = obj;
        }
    }

    public static int a(int i10) {
        return i10 >>> 3;
    }

    public static int b(int i10) {
        return i10 & 7;
    }

    static int c(int i10, int i11) {
        return (i10 << 3) | i11;
    }
}
