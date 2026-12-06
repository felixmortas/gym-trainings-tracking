package fit.epilog.app;

import com.facebook.react.bridge.UiThreadUtil;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f28158a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile String f28159b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile boolean f28160c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set f28161d = Collections.newSetFromMap(new WeakHashMap());

    private p() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c() {
        Set views = f28161d;
        kotlin.jvm.internal.q.f(views, "views");
        Iterator it = AbstractC2399p.F0(views).iterator();
        while (it.hasNext()) {
            ((q) it.next()).a();
        }
    }

    public final void b() {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: fit.epilog.app.o
            @Override // java.lang.Runnable
            public final void run() {
                p.c();
            }
        });
    }

    public final boolean d() {
        return f28160c;
    }

    public final String e() {
        return f28159b;
    }

    public final void f(q view) {
        kotlin.jvm.internal.q.g(view, "view");
        f28161d.add(view);
    }

    public final void g(boolean z10) {
        f28160c = z10;
    }

    public final void h(String str) {
        kotlin.jvm.internal.q.g(str, "<set-?>");
        f28159b = str;
    }
}
