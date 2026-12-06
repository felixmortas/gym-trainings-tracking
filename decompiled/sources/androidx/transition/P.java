package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class P extends AbstractC1263k {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private static final String[] f16084X = {"android:visibility:visibility", "android:visibility:parent"};

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f16085W = 3;

    private static class a extends AnimatorListenerAdapter implements AbstractC1263k.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f16086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f16087b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ViewGroup f16088c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f16089d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f16090e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f16091f = false;

        a(View view, int i10, boolean z10) {
            this.f16086a = view;
            this.f16087b = i10;
            this.f16088c = (ViewGroup) view.getParent();
            this.f16089d = z10;
            b(true);
        }

        private void a() {
            if (!this.f16091f) {
                C.f(this.f16086a, this.f16087b);
                ViewGroup viewGroup = this.f16088c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            b(false);
        }

        private void b(boolean z10) {
            ViewGroup viewGroup;
            if (!this.f16089d || this.f16090e == z10 || (viewGroup = this.f16088c) == null) {
                return;
            }
            this.f16090e = z10;
            B.b(viewGroup, z10);
        }

        @Override // androidx.transition.AbstractC1263k.h
        public void d(AbstractC1263k abstractC1263k) {
            b(true);
            if (this.f16091f) {
                return;
            }
            C.f(this.f16086a, 0);
        }

        @Override // androidx.transition.AbstractC1263k.h
        public void f(AbstractC1263k abstractC1263k) {
        }

        @Override // androidx.transition.AbstractC1263k.h
        public void g(AbstractC1263k abstractC1263k) {
            b(false);
            if (this.f16091f) {
                return;
            }
            C.f(this.f16086a, this.f16087b);
        }

        @Override // androidx.transition.AbstractC1263k.h
        public void j(AbstractC1263k abstractC1263k) {
            abstractC1263k.d0(this);
        }

        @Override // androidx.transition.AbstractC1263k.h
        public void l(AbstractC1263k abstractC1263k) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f16091f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (z10) {
                return;
            }
            a();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            if (z10) {
                C.f(this.f16086a, 0);
                ViewGroup viewGroup = this.f16088c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        }
    }

    private class b extends AnimatorListenerAdapter implements AbstractC1263k.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ViewGroup f16092a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f16093b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final View f16094c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f16095d = true;

        b(ViewGroup viewGroup, View view, View view2) {
            this.f16092a = viewGroup;
            this.f16093b = view;
            this.f16094c = view2;
        }

        private void a() {
            this.f16094c.setTag(AbstractC1260h.f16157a, null);
            this.f16092a.getOverlay().remove(this.f16093b);
            this.f16095d = false;
        }

        @Override // androidx.transition.AbstractC1263k.h
        public void d(AbstractC1263k abstractC1263k) {
        }

        @Override // androidx.transition.AbstractC1263k.h
        public void f(AbstractC1263k abstractC1263k) {
        }

        @Override // androidx.transition.AbstractC1263k.h
        public void g(AbstractC1263k abstractC1263k) {
        }

        @Override // androidx.transition.AbstractC1263k.h
        public void j(AbstractC1263k abstractC1263k) {
            abstractC1263k.d0(this);
        }

        @Override // androidx.transition.AbstractC1263k.h
        public void l(AbstractC1263k abstractC1263k) {
            if (this.f16095d) {
                a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f16092a.getOverlay().remove(this.f16093b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.f16093b.getParent() == null) {
                this.f16092a.getOverlay().add(this.f16093b);
            } else {
                P.this.cancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            if (z10) {
                this.f16094c.setTag(AbstractC1260h.f16157a, this.f16093b);
                this.f16092a.getOverlay().add(this.f16093b);
                this.f16095d = true;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (z10) {
                return;
            }
            a();
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f16097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f16098b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f16099c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f16100d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ViewGroup f16101e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        ViewGroup f16102f;

        c() {
        }
    }

    private void s0(y yVar) {
        yVar.f16245a.put("android:visibility:visibility", Integer.valueOf(yVar.f16246b.getVisibility()));
        yVar.f16245a.put("android:visibility:parent", yVar.f16246b.getParent());
        int[] iArr = new int[2];
        yVar.f16246b.getLocationOnScreen(iArr);
        yVar.f16245a.put("android:visibility:screenLocation", iArr);
    }

    private c t0(y yVar, y yVar2) {
        c cVar = new c();
        cVar.f16097a = false;
        cVar.f16098b = false;
        if (yVar == null || !yVar.f16245a.containsKey("android:visibility:visibility")) {
            cVar.f16099c = -1;
            cVar.f16101e = null;
        } else {
            cVar.f16099c = ((Integer) yVar.f16245a.get("android:visibility:visibility")).intValue();
            cVar.f16101e = (ViewGroup) yVar.f16245a.get("android:visibility:parent");
        }
        if (yVar2 == null || !yVar2.f16245a.containsKey("android:visibility:visibility")) {
            cVar.f16100d = -1;
            cVar.f16102f = null;
        } else {
            cVar.f16100d = ((Integer) yVar2.f16245a.get("android:visibility:visibility")).intValue();
            cVar.f16102f = (ViewGroup) yVar2.f16245a.get("android:visibility:parent");
        }
        if (yVar != null && yVar2 != null) {
            int i10 = cVar.f16099c;
            int i11 = cVar.f16100d;
            if (i10 != i11 || cVar.f16101e != cVar.f16102f) {
                if (i10 != i11) {
                    if (i10 == 0) {
                        cVar.f16098b = false;
                        cVar.f16097a = true;
                        return cVar;
                    }
                    if (i11 == 0) {
                        cVar.f16098b = true;
                        cVar.f16097a = true;
                        return cVar;
                    }
                } else {
                    if (cVar.f16102f == null) {
                        cVar.f16098b = false;
                        cVar.f16097a = true;
                        return cVar;
                    }
                    if (cVar.f16101e == null) {
                        cVar.f16098b = true;
                        cVar.f16097a = true;
                        return cVar;
                    }
                }
            }
        } else {
            if (yVar == null && cVar.f16100d == 0) {
                cVar.f16098b = true;
                cVar.f16097a = true;
                return cVar;
            }
            if (yVar2 == null && cVar.f16099c == 0) {
                cVar.f16098b = false;
                cVar.f16097a = true;
            }
        }
        return cVar;
    }

    @Override // androidx.transition.AbstractC1263k
    public String[] J() {
        return f16084X;
    }

    @Override // androidx.transition.AbstractC1263k
    public boolean N(y yVar, y yVar2) {
        if (yVar == null && yVar2 == null) {
            return false;
        }
        if (yVar != null && yVar2 != null && yVar2.f16245a.containsKey("android:visibility:visibility") != yVar.f16245a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c cVarT0 = t0(yVar, yVar2);
        return cVarT0.f16097a && (cVarT0.f16099c == 0 || cVarT0.f16100d == 0);
    }

    @Override // androidx.transition.AbstractC1263k
    public void j(y yVar) {
        s0(yVar);
    }

    @Override // androidx.transition.AbstractC1263k
    public void m(y yVar) {
        s0(yVar);
    }

    @Override // androidx.transition.AbstractC1263k
    public Animator q(ViewGroup viewGroup, y yVar, y yVar2) {
        c cVarT0 = t0(yVar, yVar2);
        if (!cVarT0.f16097a) {
            return null;
        }
        if (cVarT0.f16101e == null && cVarT0.f16102f == null) {
            return null;
        }
        return cVarT0.f16098b ? v0(viewGroup, yVar, cVarT0.f16099c, yVar2, cVarT0.f16100d) : x0(viewGroup, yVar, cVarT0.f16099c, yVar2, cVarT0.f16100d);
    }

    public abstract Animator u0(ViewGroup viewGroup, View view, y yVar, y yVar2);

    public Animator v0(ViewGroup viewGroup, y yVar, int i10, y yVar2, int i11) {
        if ((this.f16085W & 1) != 1 || yVar2 == null) {
            return null;
        }
        if (yVar == null) {
            View view = (View) yVar2.f16246b.getParent();
            if (t0(x(view, false), K(view, false)).f16097a) {
                return null;
            }
        }
        return u0(viewGroup, yVar2.f16246b, yVar, yVar2);
    }

    public abstract Animator w0(ViewGroup viewGroup, View view, y yVar, y yVar2);

    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    public Animator x0(ViewGroup viewGroup, y yVar, int i10, y yVar2, int i11) {
        View view;
        boolean z10;
        View view2;
        boolean z11;
        if ((this.f16085W & 2) != 2 || yVar == null) {
            return null;
        }
        View view3 = yVar.f16246b;
        View viewA = yVar2 != null ? yVar2.f16246b : null;
        View view4 = (View) view3.getTag(AbstractC1260h.f16157a);
        if (view4 != null) {
            view2 = null;
            z11 = true;
        } else {
            if (viewA == null || viewA.getParent() == null) {
                if (viewA != null) {
                    view = null;
                    z10 = false;
                } else {
                    viewA = null;
                    view = null;
                    z10 = true;
                }
            } else if (i11 == 4 || view3 == viewA) {
                view = viewA;
                z10 = false;
                viewA = null;
            } else {
                viewA = null;
                view = null;
                z10 = true;
            }
            if (z10) {
                if (view3.getParent() != null) {
                    if (view3.getParent() instanceof View) {
                        View view5 = (View) view3.getParent();
                        if (t0(K(view5, true), x(view5, true)).f16097a) {
                            int id = view5.getId();
                            if (view5.getParent() != null || id == -1 || viewGroup.findViewById(id) == null || !this.f16199w) {
                            }
                        } else {
                            viewA = x.a(viewGroup, view3, view5);
                        }
                    }
                    View view6 = view;
                    view4 = viewA;
                    view2 = view6;
                    z11 = false;
                }
                view2 = view;
                z11 = false;
                view4 = view3;
            } else {
                View view7 = view;
                view4 = viewA;
                view2 = view7;
                z11 = false;
            }
        }
        if (view4 == null) {
            if (view2 == null) {
                return null;
            }
            int visibility = view2.getVisibility();
            C.f(view2, 0);
            Animator animatorW0 = w0(viewGroup, view2, yVar, yVar2);
            if (animatorW0 == null) {
                C.f(view2, visibility);
                return animatorW0;
            }
            a aVar = new a(view2, i11, true);
            animatorW0.addListener(aVar);
            B().c(aVar);
            return animatorW0;
        }
        if (!z11) {
            int[] iArr = (int[]) yVar.f16245a.get("android:visibility:screenLocation");
            int i12 = iArr[0];
            int i13 = iArr[1];
            int[] iArr2 = new int[2];
            viewGroup.getLocationOnScreen(iArr2);
            view4.offsetLeftAndRight((i12 - iArr2[0]) - view4.getLeft());
            view4.offsetTopAndBottom((i13 - iArr2[1]) - view4.getTop());
            viewGroup.getOverlay().add(view4);
        }
        Animator animatorW1 = w0(viewGroup, view4, yVar, yVar2);
        if (!z11) {
            if (animatorW1 == null) {
                viewGroup.getOverlay().remove(view4);
                return animatorW1;
            }
            view3.setTag(AbstractC1260h.f16157a, view4);
            b bVar = new b(viewGroup, view4, view3);
            animatorW1.addListener(bVar);
            animatorW1.addPauseListener(bVar);
            B().c(bVar);
        }
        return animatorW1;
    }

    public void y0(int i10) {
        if ((i10 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.f16085W = i10;
    }
}
