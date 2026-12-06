package W2;

import Rb.j;
import Rb.m;
import V2.P;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p102h3.h;

/* JADX INFO: loaded from: classes.dex */
public final class f implements ViewTreeObserver.OnGlobalFocusChangeListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f8898e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map f8899f = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f8900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f8901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WeakReference f8902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f8903d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String c(String str, String str2) {
            return q.b("r2", str) ? new j("[^\\d.]").e(str2, "") : str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:17:0x0043  */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final void d(Map map, String str, String str2) {
            switch (str.hashCode()) {
                case 3585:
                    if (str.equals("r3")) {
                        str2 = (!m.I(str2, "m", false, 2, null) && !m.I(str2, "b", false, 2, null) && !m.I(str2, "ge", false, 2, null)) ? "f" : "m";
                    }
                    break;
                case 3586:
                    if (str.equals("r4")) {
                        str2 = new j("[^a-z]+").e(str2, "");
                    }
                    break;
                case 3587:
                    if (str.equals("r5")) {
                        str2 = new j("[^a-z]+").e(str2, "");
                    }
                    break;
                case 3588:
                    if (str.equals("r6") && m.N(str2, "-", false, 2, null)) {
                        str2 = ((String[]) new j("-").h(str2, 0).toArray(new String[0]))[0];
                    }
                    break;
            }
            map.put(str, str2);
        }

        public final void e(Activity activity) {
            q.g(activity, "activity");
            int iHashCode = activity.hashCode();
            Map mapB = f.b();
            Integer numValueOf = Integer.valueOf(iHashCode);
            Object fVar = mapB.get(numValueOf);
            if (fVar == null) {
                fVar = new f(activity, null);
                mapB.put(numValueOf, fVar);
            }
            f.c((f) fVar);
        }

        private a() {
        }
    }

    public /* synthetic */ f(Activity activity, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity);
    }

    public static final /* synthetic */ Map b() {
        if (A4.a.c(f.class)) {
            return null;
        }
        try {
            return f8899f;
        } catch (Throwable th) {
            A4.a.b(th, f.class);
            return null;
        }
    }

    public static final /* synthetic */ void c(f fVar) {
        if (A4.a.c(f.class)) {
            return;
        }
        try {
            fVar.h();
        } catch (Throwable th) {
            A4.a.b(th, f.class);
        }
    }

    private final void d(final View view) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            g(new Runnable() { // from class: W2.e
                @Override // java.lang.Runnable
                public final void run() {
                    f.e(view, this);
                }
            });
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(View view, f this$0) {
        if (A4.a.c(f.class)) {
            return;
        }
        try {
            q.g(view, "$view");
            q.g(this$0, "this$0");
            if (view instanceof EditText) {
                this$0.f(view);
            }
        } catch (Throwable th) {
            A4.a.b(th, f.class);
        }
    }

    private final void f(View view) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            q.e(view, "null cannot be cast to non-null type android.widget.EditText");
            String lowerCase = m.U0(((EditText) view).getText().toString()).toString().toLowerCase();
            q.f(lowerCase, "this as java.lang.String).toLowerCase()");
            if (lowerCase.length() != 0 && !this.f8900a.contains(lowerCase) && lowerCase.length() <= 100) {
                this.f8900a.add(lowerCase);
                HashMap map = new HashMap();
                List listB = c.b(view);
                List listA = null;
                for (d dVar : d.f8891d.c()) {
                    a aVar = f8898e;
                    String strC = aVar.c(dVar.c(), lowerCase);
                    if (dVar.d().length() <= 0 || c.f(strC, dVar.d())) {
                        if (c.e(listB, dVar.b())) {
                            aVar.d(map, dVar.c(), strC);
                        } else {
                            if (listA == null) {
                                listA = c.a(view);
                            }
                            if (c.e(listA, dVar.b())) {
                                aVar.d(map, dVar.c(), strC);
                            }
                        }
                    }
                }
                P.f8611b.f(map);
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    private final void g(Runnable runnable) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                runnable.run();
            } else {
                this.f8901b.post(runnable);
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
            if (!this.f8903d.getAndSet(true) && (viewD = h.d((Activity) this.f8902c.get())) != null) {
                ViewTreeObserver viewTreeObserver = viewD.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.addOnGlobalFocusChangeListener(this);
                }
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public void onGlobalFocusChanged(View view, View view2) {
        if (A4.a.c(this)) {
            return;
        }
        if (view != null) {
            try {
                d(view);
            } catch (Throwable th) {
                A4.a.b(th, this);
                return;
            }
        }
        if (view2 != null) {
            d(view2);
        }
    }

    private f(Activity activity) {
        this.f8900a = new LinkedHashSet();
        this.f8901b = new Handler(Looper.getMainLooper());
        this.f8902c = new WeakReference(activity);
        this.f8903d = new AtomicBoolean(false);
    }
}
