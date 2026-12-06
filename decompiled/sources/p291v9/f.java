package p291v9;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f36815a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static WeakReference f36816b;

    private f() {
    }

    public final d a() {
        WeakReference weakReference = f36816b;
        if (weakReference != null) {
            return (d) weakReference.get();
        }
        return null;
    }

    public final void b(d view) {
        q.g(view, "view");
        f36816b = new WeakReference(view);
    }
}
