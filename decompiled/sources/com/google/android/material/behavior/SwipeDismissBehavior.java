package com.google.android.material.behavior;

import M.A;
import M.D;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AbstractC1099b0;

/* JADX INFO: loaded from: classes2.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    androidx.customview.widget.c f21944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f21945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f21946c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f21948e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f21947d = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f21949f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f21950g = 0.5f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f21951h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f21952i = 0.5f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final androidx.customview.widget.c.AbstractC0245c f21953j = new a();

    class a extends androidx.customview.widget.c.AbstractC0245c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f21954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f21955b = -1;

        a() {
        }

        private boolean n(View view, float f10) {
            if (f10 == 0.0f) {
                return Math.abs(view.getLeft() - this.f21954a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f21950g);
            }
            boolean z10 = AbstractC1099b0.z(view) == 1;
            int i10 = SwipeDismissBehavior.this.f21949f;
            if (i10 == 2) {
                return true;
            }
            if (i10 == 0) {
                if (z10) {
                    return f10 < 0.0f;
                }
                return f10 > 0.0f;
            }
            if (i10 == 1) {
                if (z10) {
                    return f10 > 0.0f;
                }
                if (f10 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.customview.widget.c.AbstractC0245c
        public int a(View view, int i10, int i11) {
            int width;
            int width2;
            int width3;
            boolean z10 = AbstractC1099b0.z(view) == 1;
            int i12 = SwipeDismissBehavior.this.f21949f;
            if (i12 == 0) {
                if (z10) {
                    width = this.f21954a - view.getWidth();
                    width2 = this.f21954a;
                } else {
                    width = this.f21954a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i12 != 1) {
                width = this.f21954a - view.getWidth();
                width2 = view.getWidth() + this.f21954a;
            } else if (z10) {
                width = this.f21954a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.f21954a - view.getWidth();
                width2 = this.f21954a;
            }
            return SwipeDismissBehavior.H(width, i10, width2);
        }

        @Override // androidx.customview.widget.c.AbstractC0245c
        public int b(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // androidx.customview.widget.c.AbstractC0245c
        public int d(View view) {
            return view.getWidth();
        }

        @Override // androidx.customview.widget.c.AbstractC0245c
        public void i(View view, int i10) {
            this.f21955b = i10;
            this.f21954a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior.this.f21946c = true;
                parent.requestDisallowInterceptTouchEvent(true);
                SwipeDismissBehavior.this.f21946c = false;
            }
        }

        @Override // androidx.customview.widget.c.AbstractC0245c
        public void j(int i10) {
            SwipeDismissBehavior.this.getClass();
        }

        @Override // androidx.customview.widget.c.AbstractC0245c
        public void k(View view, int i10, int i11, int i12, int i13) {
            float width = view.getWidth() * SwipeDismissBehavior.this.f21951h;
            float width2 = view.getWidth() * SwipeDismissBehavior.this.f21952i;
            float fAbs = Math.abs(i10 - this.f21954a);
            if (fAbs <= width) {
                view.setAlpha(1.0f);
            } else if (fAbs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.G(0.0f, 1.0f - SwipeDismissBehavior.J(width, width2, fAbs), 1.0f));
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001d  */
        @Override // androidx.customview.widget.c.AbstractC0245c
        public void l(View view, float f10, float f11) {
            int i10;
            boolean z10;
            this.f21955b = -1;
            int width = view.getWidth();
            if (n(view, f10)) {
                if (f10 >= 0.0f) {
                    int left = view.getLeft();
                    int i11 = this.f21954a;
                    if (left < i11) {
                        i10 = this.f21954a - width;
                    } else {
                        i10 = i11 + width;
                    }
                } else {
                    i10 = this.f21954a - width;
                }
                z10 = true;
            } else {
                i10 = this.f21954a;
                z10 = false;
            }
            if (SwipeDismissBehavior.this.f21944a.O(i10, view.getTop())) {
                AbstractC1099b0.f0(view, new c(view, z10));
            } else if (z10) {
                SwipeDismissBehavior.this.getClass();
            }
        }

        @Override // androidx.customview.widget.c.AbstractC0245c
        public boolean m(View view, int i10) {
            int i11 = this.f21955b;
            return (i11 == -1 || i11 == i10) && SwipeDismissBehavior.this.F(view);
        }
    }

    class b implements D {
        b() {
        }

        @Override // M.D
        public boolean a(View view, D.a aVar) {
            if (!SwipeDismissBehavior.this.F(view)) {
                return false;
            }
            boolean z10 = AbstractC1099b0.z(view) == 1;
            int i10 = SwipeDismissBehavior.this.f21949f;
            AbstractC1099b0.X(view, (!(i10 == 0 && z10) && (i10 != 1 || z10)) ? view.getWidth() : -view.getWidth());
            view.setAlpha(0.0f);
            SwipeDismissBehavior.this.getClass();
            return true;
        }
    }

    private class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f21958a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f21959b;

        c(View view, boolean z10) {
            this.f21958a = view;
            this.f21959b = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            androidx.customview.widget.c cVar = SwipeDismissBehavior.this.f21944a;
            if (cVar != null && cVar.m(true)) {
                AbstractC1099b0.f0(this.f21958a, this);
            } else if (this.f21959b) {
                SwipeDismissBehavior.this.getClass();
            }
        }
    }

    static float G(float f10, float f11, float f12) {
        return Math.min(Math.max(f10, f11), f12);
    }

    static int H(int i10, int i11, int i12) {
        return Math.min(Math.max(i10, i11), i12);
    }

    private void I(ViewGroup viewGroup) {
        if (this.f21944a == null) {
            this.f21944a = this.f21948e ? androidx.customview.widget.c.n(viewGroup, this.f21947d, this.f21953j) : androidx.customview.widget.c.o(viewGroup, this.f21953j);
        }
    }

    static float J(float f10, float f11, float f12) {
        return (f12 - f10) / (f11 - f10);
    }

    private void N(View view) {
        AbstractC1099b0.h0(view, 1048576);
        if (F(view)) {
            AbstractC1099b0.j0(view, A.a.f4638y, null, new b());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.f21944a == null) {
            return false;
        }
        if (this.f21946c && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f21944a.F(motionEvent);
        return true;
    }

    public boolean F(View view) {
        return true;
    }

    public void K(float f10) {
        this.f21952i = G(0.0f, f10, 1.0f);
    }

    public void L(float f10) {
        this.f21951h = G(0.0f, f10, 1.0f);
    }

    public void M(int i10) {
        this.f21949f = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zW = this.f21945b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zW = coordinatorLayout.w(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f21945b = zW;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f21945b = false;
        }
        if (zW) {
            I(coordinatorLayout);
            if (!this.f21946c && this.f21944a.P(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        boolean zL = super.l(coordinatorLayout, view, i10);
        if (AbstractC1099b0.x(view) == 0) {
            AbstractC1099b0.w0(view, 1);
            N(view);
        }
        return zL;
    }
}
