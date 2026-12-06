package S5;

/* JADX INFO: renamed from: S5.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0898j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7184b;

    public C0898j(String str) {
        this(str, null);
    }

    public C0898j(String str, String str2) {
        AbstractC0905q.m(str, "log tag cannot be null");
        AbstractC0905q.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.f7183a = str;
        this.f7184b = (str2 == null || str2.length() <= 0) ? null : str2;
    }
}
