package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.uimanager.ViewProps;
import java.util.Map;

/* JADX INFO: renamed from: androidx.transition.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1254b extends AbstractC1263k {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private static final String[] f16103X = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private static final Property f16104Y = new a(PointF.class, "topLeft");

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private static final Property f16105Z = new C0282b(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final Property f16106a0 = new c(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final Property f16107b0 = new d(PointF.class, "topLeft");

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final Property f16108c0 = new e(PointF.class, ViewProps.POSITION);

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final C1261i f16109d0 = new C1261i();

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f16110W = false;

    /* JADX INFO: renamed from: androidx.transition.b$a */
    class a extends Property {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(i iVar, PointF pointF) {
            iVar.c(pointF);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$b, reason: collision with other inner class name */
    class C0282b extends Property {
        C0282b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(i iVar, PointF pointF) {
            iVar.a(pointF);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$c */
    class c extends Property {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            C.d(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$d */
    class d extends Property {
        d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            C.d(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$e */
    class e extends Property {
        e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            int iRound = Math.round(pointF.x);
            int iRound2 = Math.round(pointF.y);
            C.d(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$f */
    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f16111a;
        private final i mViewBounds;

        f(i iVar) {
            this.f16111a = iVar;
            this.mViewBounds = iVar;
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$g */
    private static class g extends AnimatorListenerAdapter implements AbstractC1263k.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f16113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rect f16114b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f16115c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Rect f16116d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f16117e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f16118f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f16119g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f16120h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f16121i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final int f16122j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f16123k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f16124l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final int f16125m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f16126n;

        g(View view, Rect rect, boolean z10, Rect rect2, boolean z11, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.f16113a = view;
            this.f16114b = rect;
            this.f16115c = z10;
            this.f16116d = rect2;
            this.f16117e = z11;
            this.f16118f = i10;
            this.f16119g = i11;
            this.f16120h = i12;
            this.f16121i = i13;
            this.f16122j = i14;
            this.f16123k = i15;
            this.f16124l = i16;
            this.f16125m = i17;
        }

        @Override // androidx.transition.AbstractC1263k.h
        public void d(AbstractC1263k abstractC1263k) {
            Rect rect = (Rect) this.f16113a.getTag(AbstractC1260h.f16158b);
            this.f16113a.setTag(AbstractC1260h.f16158b, null);
            this.f16113a.setClipBounds(rect);
        }

        @Override // androidx.transition.AbstractC1263k.h
        public void f(AbstractC1263k abstractC1263k) {
        }

        @Override // androidx.transition.AbstractC1263k.h
        public void g(AbstractC1263k abstractC1263k) {
            this.f16113a.setTag(AbstractC1260h.f16158b, this.f16113a.getClipBounds());
            this.f16113a.setClipBounds(this.f16117e ? null : this.f16116d);
        }

        @Override // androidx.transition.AbstractC1263k.h
        public void j(AbstractC1263k abstractC1263k) {
        }

        @Override // androidx.transition.AbstractC1263k.h
        public void l(AbstractC1263k abstractC1263k) {
            this.f16126n = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            onAnimationStart(animator, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (this.f16126n) {
                return;
            }
            Rect rect = null;
            if (z10) {
                if (!this.f16115c) {
                    rect = this.f16114b;
                }
            } else if (!this.f16117e) {
                rect = this.f16116d;
            }
            this.f16113a.setClipBounds(rect);
            if (z10) {
                C.d(this.f16113a, this.f16118f, this.f16119g, this.f16120h, this.f16121i);
            } else {
                C.d(this.f16113a, this.f16122j, this.f16123k, this.f16124l, this.f16125m);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            int iMax = Math.max(this.f16120h - this.f16118f, this.f16124l - this.f16122j);
            int iMax2 = Math.max(this.f16121i - this.f16119g, this.f16125m - this.f16123k);
            int i10 = z10 ? this.f16122j : this.f16118f;
            int i11 = z10 ? this.f16123k : this.f16119g;
            C.d(this.f16113a, i10, i11, iMax + i10, iMax2 + i11);
            this.f16113a.setClipBounds(z10 ? this.f16116d : this.f16114b);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$h */
    private static class h extends s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f16127a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ViewGroup f16128b;

        h(ViewGroup viewGroup) {
            this.f16128b = viewGroup;
        }

        @Override // androidx.transition.s, androidx.transition.AbstractC1263k.h
        public void d(AbstractC1263k abstractC1263k) {
            B.b(this.f16128b, true);
        }

        @Override // androidx.transition.s, androidx.transition.AbstractC1263k.h
        public void g(AbstractC1263k abstractC1263k) {
            B.b(this.f16128b, false);
        }

        @Override // androidx.transition.s, androidx.transition.AbstractC1263k.h
        public void j(AbstractC1263k abstractC1263k) {
            if (!this.f16127a) {
                B.b(this.f16128b, false);
            }
            abstractC1263k.d0(this);
        }

        @Override // androidx.transition.s, androidx.transition.AbstractC1263k.h
        public void l(AbstractC1263k abstractC1263k) {
            B.b(this.f16128b, false);
            this.f16127a = true;
        }
    }

    /* JADX INFO: renamed from: androidx.transition.b$i */
    private static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f16129a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f16130b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f16131c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f16132d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final View f16133e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f16134f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f16135g;

        i(View view) {
            this.f16133e = view;
        }

        private void b() {
            C.d(this.f16133e, this.f16129a, this.f16130b, this.f16131c, this.f16132d);
            this.f16134f = 0;
            this.f16135g = 0;
        }

        void a(PointF pointF) {
            this.f16131c = Math.round(pointF.x);
            this.f16132d = Math.round(pointF.y);
            int i10 = this.f16135g + 1;
            this.f16135g = i10;
            if (this.f16134f == i10) {
                b();
            }
        }

        void c(PointF pointF) {
            this.f16129a = Math.round(pointF.x);
            this.f16130b = Math.round(pointF.y);
            int i10 = this.f16134f + 1;
            this.f16134f = i10;
            if (i10 == this.f16135g) {
                b();
            }
        }
    }

    private void s0(y yVar) {
        View view = yVar.f16246b;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        yVar.f16245a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        yVar.f16245a.put("android:changeBounds:parent", yVar.f16246b.getParent());
        if (this.f16110W) {
            yVar.f16245a.put("android:changeBounds:clip", view.getClipBounds());
        }
    }

    @Override // androidx.transition.AbstractC1263k
    public String[] J() {
        return f16103X;
    }

    @Override // androidx.transition.AbstractC1263k
    public boolean M() {
        return true;
    }

    @Override // androidx.transition.AbstractC1263k
    public void j(y yVar) {
        s0(yVar);
    }

    @Override // androidx.transition.AbstractC1263k
    public void m(y yVar) {
        Rect rect;
        s0(yVar);
        if (!this.f16110W || (rect = (Rect) yVar.f16246b.getTag(AbstractC1260h.f16158b)) == null) {
            return;
        }
        yVar.f16245a.put("android:changeBounds:clip", rect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.transition.AbstractC1263k
    public Animator q(ViewGroup viewGroup, y yVar, y yVar2) {
        int i10;
        int i11;
        Rect rect;
        ObjectAnimator objectAnimatorOfObject;
        Animator animatorC;
        if (yVar == null || yVar2 == null) {
            return null;
        }
        Map map = yVar.f16245a;
        Map map2 = yVar2.f16245a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = yVar2.f16246b;
        Rect rect2 = (Rect) yVar.f16245a.get("android:changeBounds:bounds");
        Rect rect3 = (Rect) yVar2.f16245a.get("android:changeBounds:bounds");
        int i12 = rect2.left;
        int i13 = rect3.left;
        int i14 = rect2.top;
        int i15 = rect3.top;
        int i16 = rect2.right;
        int i17 = rect3.right;
        int i18 = rect2.bottom;
        int i19 = rect3.bottom;
        int i20 = i16 - i12;
        int i21 = i18 - i14;
        int i22 = i17 - i13;
        int i23 = i19 - i15;
        Rect rect4 = (Rect) yVar.f16245a.get("android:changeBounds:clip");
        Rect rect5 = (Rect) yVar2.f16245a.get("android:changeBounds:clip");
        if ((i20 == 0 || i21 == 0) && (i22 == 0 || i23 == 0)) {
            i10 = 0;
        } else {
            i10 = (i12 == i13 && i14 == i15) ? 0 : 1;
            if (i16 != i17 || i18 != i19) {
                i10++;
            }
        }
        if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
            i10++;
        }
        if (i10 <= 0) {
            return null;
        }
        if (this.f16110W) {
            C.d(view, i12, i14, Math.max(i20, i22) + i12, i14 + Math.max(i21, i23));
            ObjectAnimator objectAnimatorA = (i12 == i13 && i14 == i15) ? null : AbstractC1258f.a(view, f16108c0, z().a(i12, i14, i13, i15));
            boolean z10 = rect4 == null;
            if (z10) {
                i11 = 0;
                rect = new Rect(0, 0, i20, i21);
            } else {
                i11 = 0;
                rect = rect4;
            }
            boolean z11 = rect5 == null ? 1 : i11;
            Rect rect6 = z11 != 0 ? new Rect(i11, i11, i22, i23) : rect5;
            if (rect.equals(rect6)) {
                objectAnimatorOfObject = null;
            } else {
                view.setClipBounds(rect);
                objectAnimatorOfObject = ObjectAnimator.ofObject(view, "clipBounds", f16109d0, rect, rect6);
                g gVar = new g(view, rect, z10, rect6, z11, i12, i14, i16, i18, i13, i15, i17, i19);
                objectAnimatorOfObject.addListener(gVar);
                c(gVar);
            }
            animatorC = x.c(objectAnimatorA, objectAnimatorOfObject);
        } else {
            C.d(view, i12, i14, i16, i18);
            if (i10 != 2) {
                animatorC = (i12 == i13 && i14 == i15) ? AbstractC1258f.a(view, f16106a0, z().a(i16, i18, i17, i19)) : AbstractC1258f.a(view, f16107b0, z().a(i12, i14, i13, i15));
            } else if (i20 == i22 && i21 == i23) {
                animatorC = AbstractC1258f.a(view, f16108c0, z().a(i12, i14, i13, i15));
            } else {
                i iVar = new i(view);
                ObjectAnimator objectAnimatorA2 = AbstractC1258f.a(iVar, f16104Y, z().a(i12, i14, i13, i15));
                ObjectAnimator objectAnimatorA3 = AbstractC1258f.a(iVar, f16105Z, z().a(i16, i18, i17, i19));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorA2, objectAnimatorA3);
                animatorSet.addListener(new f(iVar));
                animatorC = animatorSet;
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            B.b(viewGroup4, true);
            B().c(new h(viewGroup4));
        }
        return animatorC;
    }
}
