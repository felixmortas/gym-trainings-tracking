package P2;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends P2.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f5656f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f5657g = com.bumptech.glide.i.f18998a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final View f5658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f5659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnAttachStateChangeListener f5660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f5661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f5662e;

    static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static Integer f5663e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f5664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f5665b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f5666c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ViewTreeObserverOnPreDrawListenerC0120a f5667d;

        /* JADX INFO: renamed from: P2.k$a$a, reason: collision with other inner class name */
        private static final class ViewTreeObserverOnPreDrawListenerC0120a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final WeakReference f5668a;

            ViewTreeObserverOnPreDrawListenerC0120a(a aVar) {
                this.f5668a = new WeakReference(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = (a) this.f5668a.get();
                if (aVar == null) {
                    return true;
                }
                aVar.a();
                return true;
            }
        }

        a(View view) {
            this.f5664a = view;
        }

        private static int c(Context context) {
            if (f5663e == null) {
                Display defaultDisplay = ((WindowManager) S2.k.d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f5663e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f5663e.intValue();
        }

        private int e(int i10, int i11, int i12) {
            int i13 = i11 - i12;
            if (i13 > 0) {
                return i13;
            }
            if (this.f5666c && this.f5664a.isLayoutRequested()) {
                return 0;
            }
            int i14 = i10 - i12;
            if (i14 > 0) {
                return i14;
            }
            if (this.f5664a.isLayoutRequested() || i11 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return c(this.f5664a.getContext());
        }

        private int f() {
            int paddingTop = this.f5664a.getPaddingTop() + this.f5664a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f5664a.getLayoutParams();
            return e(this.f5664a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        private int g() {
            int paddingLeft = this.f5664a.getPaddingLeft() + this.f5664a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f5664a.getLayoutParams();
            return e(this.f5664a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        private boolean h(int i10) {
            return i10 > 0 || i10 == Integer.MIN_VALUE;
        }

        private boolean i(int i10, int i11) {
            return h(i10) && h(i11);
        }

        private void j(int i10, int i11) {
            Iterator it = new ArrayList(this.f5665b).iterator();
            while (it.hasNext()) {
                ((i) it.next()).d(i10, i11);
            }
        }

        void a() {
            if (this.f5665b.isEmpty()) {
                return;
            }
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                j(iG, iF);
                b();
            }
        }

        void b() {
            ViewTreeObserver viewTreeObserver = this.f5664a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f5667d);
            }
            this.f5667d = null;
            this.f5665b.clear();
        }

        void d(i iVar) {
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                iVar.d(iG, iF);
                return;
            }
            if (!this.f5665b.contains(iVar)) {
                this.f5665b.add(iVar);
            }
            if (this.f5667d == null) {
                ViewTreeObserver viewTreeObserver = this.f5664a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC0120a viewTreeObserverOnPreDrawListenerC0120a = new ViewTreeObserverOnPreDrawListenerC0120a(this);
                this.f5667d = viewTreeObserverOnPreDrawListenerC0120a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0120a);
            }
        }

        void k(i iVar) {
            this.f5665b.remove(iVar);
        }
    }

    public k(View view) {
        this.f5658a = (View) S2.k.d(view);
        this.f5659b = new a(view);
    }

    private Object i() {
        return this.f5658a.getTag(f5657g);
    }

    private void k() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f5660c;
        if (onAttachStateChangeListener == null || this.f5662e) {
            return;
        }
        this.f5658a.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f5662e = true;
    }

    private void l() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f5660c;
        if (onAttachStateChangeListener == null || !this.f5662e) {
            return;
        }
        this.f5658a.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f5662e = false;
    }

    private void m(Object obj) {
        f5656f = true;
        this.f5658a.setTag(f5657g, obj);
    }

    @Override // P2.j
    public void a(i iVar) {
        this.f5659b.k(iVar);
    }

    @Override // P2.a, P2.j
    public void c(Drawable drawable) {
        super.c(drawable);
        k();
    }

    @Override // P2.a, P2.j
    public void d(Drawable drawable) {
        super.d(drawable);
        this.f5659b.b();
        if (this.f5661d) {
            return;
        }
        l();
    }

    @Override // P2.j
    public void e(i iVar) {
        this.f5659b.d(iVar);
    }

    @Override // P2.j
    public void f(com.bumptech.glide.request.d dVar) {
        m(dVar);
    }

    @Override // P2.j
    public com.bumptech.glide.request.d getRequest() {
        Object objI = i();
        if (objI == null) {
            return null;
        }
        if (objI instanceof com.bumptech.glide.request.d) {
            return (com.bumptech.glide.request.d) objI;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    public View j() {
        return this.f5658a;
    }

    public String toString() {
        return "Target for: " + this.f5658a;
    }
}
