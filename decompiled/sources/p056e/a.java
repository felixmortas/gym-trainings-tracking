package p056e;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f27534a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Context f27535b;

    public final void a(b listener) {
        q.g(listener, "listener");
        Context context = this.f27535b;
        if (context != null) {
            listener.a(context);
        }
        this.f27534a.add(listener);
    }

    public final void b() {
        this.f27535b = null;
    }

    public final void c(Context context) {
        q.g(context, "context");
        this.f27535b = context;
        Iterator it = this.f27534a.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(context);
        }
    }

    public final Context d() {
        return this.f27535b;
    }

    public final void e(b listener) {
        q.g(listener, "listener");
        this.f27534a.remove(listener);
    }
}
