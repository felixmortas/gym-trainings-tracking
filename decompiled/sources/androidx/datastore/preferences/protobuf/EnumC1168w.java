package androidx.datastore.preferences.protobuf;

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
/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1168w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC1168w f13494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC1168w f13495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC1168w f13496f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EnumC1168w f13497g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC1168w f13498h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final EnumC1168w f13499i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final EnumC1168w f13500j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final EnumC1168w f13501k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final EnumC1168w f13502l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final EnumC1168w f13503m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final /* synthetic */ EnumC1168w[] f13504n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f13505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f13506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f13507c;

    static {
        EnumC1168w enumC1168w = new EnumC1168w("VOID", 0, Void.class, Void.class, null);
        f13494d = enumC1168w;
        Class cls = Integer.TYPE;
        EnumC1168w enumC1168w2 = new EnumC1168w("INT", 1, cls, Integer.class, 0);
        f13495e = enumC1168w2;
        EnumC1168w enumC1168w3 = new EnumC1168w("LONG", 2, Long.TYPE, Long.class, 0L);
        f13496f = enumC1168w3;
        EnumC1168w enumC1168w4 = new EnumC1168w("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f13497g = enumC1168w4;
        EnumC1168w enumC1168w5 = new EnumC1168w("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f13498h = enumC1168w5;
        EnumC1168w enumC1168w6 = new EnumC1168w("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f13499i = enumC1168w6;
        EnumC1168w enumC1168w7 = new EnumC1168w("STRING", 6, String.class, String.class, "");
        f13500j = enumC1168w7;
        EnumC1168w enumC1168w8 = new EnumC1168w("BYTE_STRING", 7, AbstractC1152f.class, AbstractC1152f.class, AbstractC1152f.f13267b);
        f13501k = enumC1168w8;
        EnumC1168w enumC1168w9 = new EnumC1168w("ENUM", 8, cls, Integer.class, null);
        f13502l = enumC1168w9;
        EnumC1168w enumC1168w10 = new EnumC1168w("MESSAGE", 9, Object.class, Object.class, null);
        f13503m = enumC1168w10;
        f13504n = new EnumC1168w[]{enumC1168w, enumC1168w2, enumC1168w3, enumC1168w4, enumC1168w5, enumC1168w6, enumC1168w7, enumC1168w8, enumC1168w9, enumC1168w10};
    }

    private EnumC1168w(String str, int i10, Class cls, Class cls2, Object obj) {
        super(str, i10);
        this.f13505a = cls;
        this.f13506b = cls2;
        this.f13507c = obj;
    }

    public static EnumC1168w valueOf(String str) {
        return (EnumC1168w) Enum.valueOf(EnumC1168w.class, str);
    }

    public static EnumC1168w[] values() {
        return (EnumC1168w[]) f13504n.clone();
    }

    public Class a() {
        return this.f13506b;
    }
}
