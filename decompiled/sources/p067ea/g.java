package p067ea;

import p053da.j;

/* JADX INFO: loaded from: classes2.dex */
public interface g {
    static g a() {
        return (g) j.a(b.c(), "io.opentelemetry.api.incubator.logs.ExtendedDefaultLoggerProvider");
    }

    default e b(String str) {
        return d(str).a();
    }

    f d(String str);
}
