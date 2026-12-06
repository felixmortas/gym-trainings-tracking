package F1;

import java.io.File;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class z implements J1.h.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f2239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Callable f2240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final J1.h.c f2241d;

    public z(String str, File file, Callable callable, J1.h.c mDelegate) {
        kotlin.jvm.internal.q.g(mDelegate, "mDelegate");
        this.f2238a = str;
        this.f2239b = file;
        this.f2240c = callable;
        this.f2241d = mDelegate;
    }

    @Override // J1.h.c
    public J1.h a(J1.h.b configuration) {
        kotlin.jvm.internal.q.g(configuration, "configuration");
        return new y(configuration.f4131a, this.f2238a, this.f2239b, this.f2240c, configuration.f4133c.f4129a, this.f2241d.a(configuration));
    }
}
