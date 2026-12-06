package Ya;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f f9881a = b("");

    f() {
    }

    public static g a(String str) {
        return new g(str);
    }

    public static f b(String str) {
        return c(str, null, null, X9.g.b());
    }

    static f c(String str, String str2, String str3, X9.g gVar) {
        Objects.requireNonNull(str, "name");
        Objects.requireNonNull(gVar, "attributes");
        return new a(str, str2, str3, gVar);
    }

    public abstract X9.g d();

    public abstract String e();

    public abstract String f();

    public abstract String g();
}
