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
public abstract class d implements j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f5641f = com.bumptech.glide.i.f18998a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f5642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final View f5643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnAttachStateChangeListener f5644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f5645d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f5646e;

    static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static Integer f5647e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f5648a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f5649b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f5650c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ViewTreeObserverOnPreDrawListenerC0119a f5651d;

        /* JADX INFO: renamed from: P2.d$a$a, reason: collision with other inner class name */
        private static final class ViewTreeObserverOnPreDrawListenerC0119a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final WeakReference f5652a;

            ViewTreeObserverOnPreDrawListenerC0119a(a aVar) {
                this.f5652a = new WeakReference(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("CustomViewTarget", 2)) {
                    Log.v("CustomViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = (a) this.f5652a.get();
                if (aVar == null) {
                    return true;
                }
                aVar.a();
                return true;
            }
        }

        a(View view) {
            this.f5648a = view;
        }

        private static int c(Context context) {
            if (f5647e == null) {
                Display defaultDisplay = ((WindowManager) S2.k.d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f5647e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f5647e.intValue();
        }

        private int e(int i10, int i11, int i12) {
            int i13 = i11 - i12;
            if (i13 > 0) {
                return i13;
            }
            if (this.f5650c && this.f5648a.isLayoutRequested()) {
                return 0;
            }
            int i14 = i10 - i12;
            if (i14 > 0) {
                return i14;
            }
            if (this.f5648a.isLayoutRequested() || i11 != -2) {
                return 0;
            }
            if (Log.isLoggable("CustomViewTarget", 4)) {
                Log.i("CustomViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return c(this.f5648a.getContext());
        }

        private int f() {
            int paddingTop = this.f5648a.getPaddingTop() + this.f5648a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f5648a.getLayoutParams();
            return e(this.f5648a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        private int g() {
            int paddingLeft = this.f5648a.getPaddingLeft() + this.f5648a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f5648a.getLayoutParams();
            return e(this.f5648a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        private boolean h(int i10) {
            return i10 > 0 || i10 == Integer.MIN_VALUE;
        }

        private boolean i(int i10, int i11) {
            return h(i10) && h(i11);
        }

        private void j(int i10, int i11) {
            Iterator it = new ArrayList(this.f5649b).iterator();
            while (it.hasNext()) {
                ((i) it.next()).d(i10, i11);
            }
        }

        void a() {
            if (this.f5649b.isEmpty()) {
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
            ViewTreeObserver viewTreeObserver = this.f5648a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f5651d);
            }
            this.f5651d = null;
            this.f5649b.clear();
        }

        void d(i iVar) {
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                iVar.d(iG, iF);
                return;
            }
            if (!this.f5649b.contains(iVar)) {
                this.f5649b.add(iVar);
            }
            if (this.f5651d == null) {
                ViewTreeObserver viewTreeObserver = this.f5648a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC0119a viewTreeObserverOnPreDrawListenerC0119a = new ViewTreeObserverOnPreDrawListenerC0119a(this);
                this.f5651d = viewTreeObserverOnPreDrawListenerC0119a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0119a);
            }
        }

        void k(i iVar) {
            this.f5649b.remove(iVar);
        }
    }

    public d(View view) {
        this.f5643b = (View) S2.k.d(view);
        this.f5642a = new a(view);
    }

    private Object b() {
        return this.f5643b.getTag(f5641f);
    }

    private void i() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f5644c;
        if (onAttachStateChangeListener == null || this.f5646e) {
            return;
        }
        this.f5643b.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f5646e = true;
    }

    private void j() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f5644c;
        if (onAttachStateChangeListener == null || !this.f5646e) {
            return;
        }
        this.f5643b.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f5646e = false;
    }

    private void m(Object obj) {
        this.f5643b.setTag(f5641f, obj);
    }

    @Override // P2.j
    public final void a(i iVar) {
        this.f5642a.k(iVar);
    }

    @Override // P2.j
    public final void c(Drawable drawable) {
        i();
        l(drawable);
    }

    @Override // P2.j
    public final void d(Drawable drawable) {
        this.f5642a.b();
        k(drawable);
        if (this.f5645d) {
            return;
        }
        j();
    }

    @Override // P2.j
    public final void e(i iVar) {
        this.f5642a.d(iVar);
    }

    @Override // P2.j
    public final void f(com.bumptech.glide.request.d dVar) {
        m(dVar);
    }

    @Override // P2.j
    public final com.bumptech.glide.request.d getRequest() {
        Object objB = b();
        if (objB == null) {
            return null;
        }
        if (objB instanceof com.bumptech.glide.request.d) {
            return (com.bumptech.glide.request.d) objB;
        }
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }

    protected abstract void k(Drawable drawable);

    public String toString() {
        return "Target for: " + this.f5643b;
    }

    @Override // com.bumptech.glide.manager.k
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.k
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.k
    public void onStop() {
    }

    protected void l(Drawable drawable) {
    }
}
