package com.google.android.gms.internal.play_billing;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'c' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class S1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final S1 f21637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final S1 f21638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final S1 f21639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final S1 f21640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final S1 f21641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final S1 f21642g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final S1 f21643h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final S1 f21644i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final S1 f21645j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final S1 f21646k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ S1[] f21647l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f21648a;

    static {
        S1 s10 = new S1("VOID", 0, Void.class, Void.class, null);
        f21637b = s10;
        Class cls = Integer.TYPE;
        S1 s11 = new S1("INT", 1, cls, Integer.class, 0);
        f21638c = s11;
        S1 s12 = new S1("LONG", 2, Long.TYPE, Long.class, 0L);
        f21639d = s12;
        S1 s13 = new S1("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f21640e = s13;
        S1 s14 = new S1("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f21641f = s14;
        S1 s15 = new S1("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f21642g = s15;
        S1 s16 = new S1("STRING", 6, String.class, String.class, "");
        f21643h = s16;
        S1 s17 = new S1("BYTE_STRING", 7, AbstractC1681o1.class, AbstractC1681o1.class, AbstractC1681o1.f21763b);
        f21644i = s17;
        S1 s18 = new S1("ENUM", 8, cls, Integer.class, null);
        f21645j = s18;
        S1 s19 = new S1("MESSAGE", 9, Object.class, Object.class, null);
        f21646k = s19;
        f21647l = new S1[]{s10, s11, s12, s13, s14, s15, s16, s17, s18, s19};
    }

    private S1(String str, int i10, Class cls, Class cls2, Object obj) {
        super(str, i10);
        this.f21648a = cls2;
    }

    public static S1[] values() {
        return (S1[]) f21647l.clone();
    }

    public final Class a() {
        return this.f21648a;
    }
}
