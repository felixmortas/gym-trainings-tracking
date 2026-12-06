package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public abstract class Q implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f11405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final View f11408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Runnable f11409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Runnable f11410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f11411g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f11412h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int[] f11413i = new int[2];

    private class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = Q.this.f11408d.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Q.this.e();
        }
    }

    public Q(View view) {
        this.f11408d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f11405a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f11406b = tapTimeout;
        this.f11407c = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    private void a() {
        Runnable runnable = this.f11410f;
        if (runnable != null) {
            this.f11408d.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f11409e;
        if (runnable2 != null) {
            this.f11408d.removeCallbacks(runnable2);
        }
    }

    private boolean f(MotionEvent motionEvent) {
        O o10;
        View view = this.f11408d;
        androidx.appcompat.view.menu.p pVarB = b();
        if (pVarB != null && pVarB.isShowing() && (o10 = (O) pVarB.m()) != null && o10.isShown()) {
            MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
            i(view, motionEventObtainNoHistory);
            j(o10, motionEventObtainNoHistory);
            boolean zE = o10.e(motionEventObtainNoHistory, this.f11412h);
            motionEventObtainNoHistory.recycle();
            int actionMasked = motionEvent.getActionMasked();
            boolean z10 = (actionMasked == 1 || actionMasked == 3) ? false : true;
            if (zE && z10) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    private boolean g(MotionEvent motionEvent) {
        View view = this.f11408d;
        if (!view.isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f11412h = motionEvent.getPointerId(0);
            if (this.f11409e == null) {
                this.f11409e = new a();
            }
            view.postDelayed(this.f11409e, this.f11406b);
            if (this.f11410f == null) {
                this.f11410f = new b();
            }
            view.postDelayed(this.f11410f, this.f11407c);
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f11412h);
            if (iFindPointerIndex >= 0 && !h(view, motionEvent.getX(iFindPointerIndex), motionEvent.getY(iFindPointerIndex), this.f11405a)) {
                a();
                view.getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
        } else if (actionMasked == 3) {
            a();
        }
        return false;
    }

    private static boolean h(View view, float f10, float f11, float f12) {
        float f13 = -f12;
        return f10 >= f13 && f11 >= f13 && f10 < ((float) (view.getRight() - view.getLeft())) + f12 && f11 < ((float) (view.getBottom() - view.getTop())) + f12;
    }

    private boolean i(View view, MotionEvent motionEvent) {
        int[] iArr = this.f11413i;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return true;
    }

    private boolean j(View view, MotionEvent motionEvent) {
        int[] iArr = this.f11413i;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(-iArr[0], -iArr[1]);
        return true;
    }

    public abstract androidx.appcompat.view.menu.p b();

    protected abstract boolean c();

    protected boolean d() {
        androidx.appcompat.view.menu.p pVarB = b();
        if (pVarB == null || !pVarB.isShowing()) {
            return true;
        }
        pVarB.dismiss();
        return true;
    }

    void e() {
        a();
        View view = this.f11408d;
        if (view.isEnabled() && !view.isLongClickable() && c()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.f11411g = true;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        boolean z11 = this.f11411g;
        if (z11) {
            z10 = f(motionEvent) || !d();
        } else {
            z10 = g(motionEvent) && c();
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f11408d.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f11411g = z10;
        return z10 || z11;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f11411g = false;
        this.f11412h = -1;
        Runnable runnable = this.f11409e;
        if (runnable != null) {
            this.f11408d.removeCallbacks(runnable);
        }
    }
}
