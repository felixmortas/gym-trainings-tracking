package p155l3;

import Z2.d;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p102h3.h;

/* JADX INFO: loaded from: classes.dex */
public final class g implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f31797d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f31798e = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f31799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f31800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f31801c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(Activity activity) {
            q.g(activity, "activity");
            int iHashCode = activity.hashCode();
            Map mapB = g.b();
            Integer numValueOf = Integer.valueOf(iHashCode);
            Object gVar = mapB.get(numValueOf);
            if (gVar == null) {
                gVar = new g(activity, null);
                mapB.put(numValueOf, gVar);
            }
            g.c((g) gVar);
        }

        public final void b(Activity activity) {
            q.g(activity, "activity");
            g gVar = (g) g.b().remove(Integer.valueOf(activity.hashCode()));
            if (gVar != null) {
                g.d(gVar);
            }
        }

        private a() {
        }
    }

    public /* synthetic */ g(Activity activity, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity);
    }

    public static final /* synthetic */ Map b() {
        if (A4.a.c(g.class)) {
            return null;
        }
        try {
            return f31798e;
        } catch (Throwable th) {
            A4.a.b(th, g.class);
            return null;
        }
    }

    public static final /* synthetic */ void c(g gVar) {
        if (A4.a.c(g.class)) {
            return;
        }
        try {
            gVar.g();
        } catch (Throwable th) {
            A4.a.b(th, g.class);
        }
    }

    public static final /* synthetic */ void d(g gVar) {
        if (A4.a.c(g.class)) {
            return;
        }
        try {
            gVar.h();
        } catch (Throwable th) {
            A4.a.b(th, g.class);
        }
    }

    private final void e() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            Runnable runnable = new Runnable() { // from class: l3.f
                @Override // java.lang.Runnable
                public final void run() {
                    g.f(this.f31796a);
                }
            };
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                runnable.run();
            } else {
                this.f31800b.post(runnable);
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(g this$0) {
        if (A4.a.c(g.class)) {
            return;
        }
        try {
            q.g(this$0, "this$0");
            try {
                View viewD = h.d((Activity) this$0.f31799a.get());
                Activity activity = (Activity) this$0.f31799a.get();
                if (viewD != null && activity != null) {
                    for (View view : c.a(viewD)) {
                        if (!d.g(view)) {
                            String strD = c.d(view);
                            if (strD.length() > 0 && strD.length() <= 300) {
                                j.a aVar = j.f31808e;
                                String localClassName = activity.getLocalClassName();
                                q.f(localClassName, "activity.localClassName");
                                aVar.d(view, viewD, localClassName);
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            A4.a.b(th, g.class);
        }
    }

    private final void g() {
        View viewD;
        if (A4.a.c(this)) {
            return;
        }
        try {
            if (!this.f31801c.getAndSet(true) && (viewD = h.d((Activity) this.f31799a.get())) != null) {
                ViewTreeObserver viewTreeObserver = viewD.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.addOnGlobalLayoutListener(this);
                    e();
                }
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    private final void h() {
        View viewD;
        if (A4.a.c(this)) {
            return;
        }
        try {
            if (this.f31801c.getAndSet(false) && (viewD = h.d((Activity) this.f31799a.get())) != null) {
                ViewTreeObserver viewTreeObserver = viewD.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            e();
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    private g(Activity activity) {
        this.f31799a = new WeakReference(activity);
        this.f31800b = new Handler(Looper.getMainLooper());
        this.f31801c = new AtomicBoolean(false);
    }
}
