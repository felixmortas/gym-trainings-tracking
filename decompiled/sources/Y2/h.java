package Y2;

import android.view.MotionEvent;
import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f9800a = new h();

    public static final class a implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Z2.a f9801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final WeakReference f9802b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final WeakReference f9803c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final View.OnTouchListener f9804d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f9805e;

        public a(Z2.a mapping, View rootView, View hostView) {
            q.g(mapping, "mapping");
            q.g(rootView, "rootView");
            q.g(hostView, "hostView");
            this.f9801a = mapping;
            this.f9802b = new WeakReference(hostView);
            this.f9803c = new WeakReference(rootView);
            this.f9804d = Z2.f.h(hostView);
            this.f9805e = true;
        }

        public final boolean a() {
            return this.f9805e;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            q.g(view, "view");
            q.g(motionEvent, "motionEvent");
            View view2 = (View) this.f9803c.get();
            View view3 = (View) this.f9802b.get();
            if (view2 != null && view3 != null && motionEvent.getAction() == 1) {
                b.d(this.f9801a, view2, view3);
            }
            View.OnTouchListener onTouchListener = this.f9804d;
            return onTouchListener != null && onTouchListener.onTouch(view, motionEvent);
        }
    }

    private h() {
    }

    public static final a a(Z2.a mapping, View rootView, View hostView) {
        if (A4.a.c(h.class)) {
            return null;
        }
        try {
            q.g(mapping, "mapping");
            q.g(rootView, "rootView");
            q.g(hostView, "hostView");
            return new a(mapping, rootView, hostView);
        } catch (Throwable th) {
            A4.a.b(th, h.class);
            return null;
        }
    }
}
