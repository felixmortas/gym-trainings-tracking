package F4;

/* JADX INFO: renamed from: F4.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC0766u {
    NATIVE_WITH_FALLBACK(true, true, true, false, true, true, true),
    NATIVE_ONLY(true, true, false, false, false, true, true),
    KATANA_ONLY(false, true, false, false, false, false, false),
    WEB_ONLY(false, false, true, false, true, false, false),
    DIALOG_ONLY(false, true, true, false, true, true, true),
    DEVICE_AUTH(false, false, false, true, false, false, false);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f2539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f2540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f2541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f2542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f2543e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f2544f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f2545g;

    EnumC0766u(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        this.f2539a = z10;
        this.f2540b = z11;
        this.f2541c = z12;
        this.f2542d = z13;
        this.f2543e = z14;
        this.f2544f = z15;
        this.f2545g = z16;
    }

    public final boolean b() {
        return this.f2543e;
    }

    public final boolean c() {
        return this.f2542d;
    }

    public final boolean e() {
        return this.f2539a;
    }

    public final boolean f() {
        return this.f2545g;
    }

    public final boolean g() {
        return this.f2540b;
    }

    public final boolean h() {
        return this.f2541c;
    }
}
