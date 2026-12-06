package Ya;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f9883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f9884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private X9.g f9885d;

    g(String str) {
        this.f9882a = str;
    }

    public f a() {
        String str = this.f9882a;
        String str2 = this.f9883b;
        String str3 = this.f9884c;
        X9.g gVarB = this.f9885d;
        if (gVarB == null) {
            gVarB = X9.g.b();
        }
        return f.c(str, str2, str3, gVarB);
    }

    public g b(X9.g gVar) {
        this.f9885d = gVar;
        return this;
    }

    public g c(String str) {
        this.f9884c = str;
        return this;
    }

    public g d(String str) {
        this.f9883b = str;
        return this;
    }
}
