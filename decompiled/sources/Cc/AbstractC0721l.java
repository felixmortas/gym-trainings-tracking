package Cc;

import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: Cc.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0721l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f1478a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AbstractC0721l f1479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final N f1480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AbstractC0721l f1481d;

    /* JADX INFO: renamed from: Cc.l$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        AbstractC0721l c0728t;
        try {
            Class.forName("java.nio.file.Files");
            c0728t = new G();
        } catch (ClassNotFoundException unused) {
            c0728t = new C0728t();
        }
        f1479b = c0728t;
        N.a aVar = N.f1380b;
        String property = System.getProperty("java.io.tmpdir");
        kotlin.jvm.internal.q.f(property, "getProperty(...)");
        f1480c = N.a.e(aVar, property, false, 1, null);
        ClassLoader classLoader = Dc.h.class.getClassLoader();
        kotlin.jvm.internal.q.f(classLoader, "getClassLoader(...)");
        f1481d = new Dc.h(classLoader, false, null, 4, null);
    }

    public abstract void a(N n10, N n11);

    public final void b(N dir, boolean z10) throws IOException {
        kotlin.jvm.internal.q.g(dir, "dir");
        Dc.c.a(this, dir, z10);
    }

    public final void c(N dir) {
        kotlin.jvm.internal.q.g(dir, "dir");
        d(dir, false);
    }

    public abstract void d(N n10, boolean z10);

    public final void e(N path) {
        kotlin.jvm.internal.q.g(path, "path");
        f(path, false);
    }

    public abstract void f(N n10, boolean z10);

    public final boolean g(N path) {
        kotlin.jvm.internal.q.g(path, "path");
        return Dc.c.b(this, path);
    }

    public abstract C0720k h(N n10);

    public abstract AbstractC0719j i(N n10);

    public final AbstractC0719j j(N file) {
        kotlin.jvm.internal.q.g(file, "file");
        return k(file, false, false);
    }

    public abstract AbstractC0719j k(N n10, boolean z10, boolean z11);

    public abstract X l(N n10);
}
