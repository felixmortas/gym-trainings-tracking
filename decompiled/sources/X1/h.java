package X1;

import android.content.Context;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.q;
import p293vb.H;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p003a2.b f9310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f9311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f9312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LinkedHashSet f9313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f9314e;

    protected h(Context context, p003a2.b taskExecutor) {
        q.g(context, "context");
        q.g(taskExecutor, "taskExecutor");
        this.f9310a = taskExecutor;
        Context applicationContext = context.getApplicationContext();
        q.f(applicationContext, "context.applicationContext");
        this.f9311b = applicationContext;
        this.f9312c = new Object();
        this.f9313d = new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(List listenersList, h this$0) {
        q.g(listenersList, "$listenersList");
        q.g(this$0, "this$0");
        Iterator it = listenersList.iterator();
        while (it.hasNext()) {
            ((V1.a) it.next()).a(this$0.f9314e);
        }
    }

    public final void c(V1.a listener) {
        q.g(listener, "listener");
        synchronized (this.f9312c) {
            try {
                if (this.f9313d.add(listener)) {
                    if (this.f9313d.size() == 1) {
                        this.f9314e = e();
                        T1.k.e().a(i.f9315a, getClass().getSimpleName() + ": initial state = " + this.f9314e);
                        h();
                    }
                    listener.a(this.f9314e);
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final Context d() {
        return this.f9311b;
    }

    public abstract Object e();

    public final void f(V1.a listener) {
        q.g(listener, "listener");
        synchronized (this.f9312c) {
            try {
                if (this.f9313d.remove(listener) && this.f9313d.isEmpty()) {
                    i();
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(Object obj) {
        synchronized (this.f9312c) {
            Object obj2 = this.f9314e;
            if (obj2 == null || !q.b(obj2, obj)) {
                this.f9314e = obj;
                final List listF0 = AbstractC2399p.F0(this.f9313d);
                this.f9310a.a().execute(new Runnable() { // from class: X1.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        h.b(listF0, this);
                    }
                });
                H h10 = H.f36859a;
            }
        }
    }

    public abstract void h();

    public abstract void i();
}
