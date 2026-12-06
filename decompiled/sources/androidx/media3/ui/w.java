package androidx.media3.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class w {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f15394A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f15395B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1242d f15397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f15398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ViewGroup f15399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ViewGroup f15400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ViewGroup f15401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ViewGroup f15402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ViewGroup f15403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ViewGroup f15404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ViewGroup f15405i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final View f15406j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View f15407k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final AnimatorSet f15408l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final AnimatorSet f15409m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final AnimatorSet f15410n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final AnimatorSet f15411o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final AnimatorSet f15412p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ValueAnimator f15413q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ValueAnimator f15414r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Runnable f15415s = new Runnable() { // from class: androidx.media3.ui.j
        @Override // java.lang.Runnable
        public final void run() {
            this.f15381a.Y();
        }
    };

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Runnable f15416t = new Runnable() { // from class: androidx.media3.ui.p
        @Override // java.lang.Runnable
        public final void run() {
            this.f15387a.D();
        }
    };

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Runnable f15417u = new Runnable() { // from class: androidx.media3.ui.q
        @Override // java.lang.Runnable
        public final void run() {
            this.f15388a.H();
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Runnable f15418v = new Runnable() { // from class: androidx.media3.ui.r
        @Override // java.lang.Runnable
        public final void run() {
            this.f15389a.G();
        }
    };

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f15419w = new Runnable() { // from class: androidx.media3.ui.s
        @Override // java.lang.Runnable
        public final void run() {
            this.f15390a.E();
        }
    };

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final View.OnLayoutChangeListener f15420x = new View.OnLayoutChangeListener() { // from class: androidx.media3.ui.t
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.f15391a.N(view, i10, i11, i12, i13, i14, i15, i16, i17);
        }
    };

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f15396C = true;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f15422z = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final List f15421y = new ArrayList();

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (w.this.f15398b != null) {
                w.this.f15398b.setVisibility(4);
            }
            if (w.this.f15399c != null) {
                w.this.f15399c.setVisibility(4);
            }
            if (w.this.f15401e != null) {
                w.this.f15401e.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (!(w.this.f15406j instanceof DefaultTimeBar) || w.this.f15394A) {
                return;
            }
            ((DefaultTimeBar) w.this.f15406j).h(250L);
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (w.this.f15398b != null) {
                w.this.f15398b.setVisibility(0);
            }
            if (w.this.f15399c != null) {
                w.this.f15399c.setVisibility(0);
            }
            if (w.this.f15401e != null) {
                w.this.f15401e.setVisibility(w.this.f15394A ? 0 : 4);
            }
            if (!(w.this.f15406j instanceof DefaultTimeBar) || w.this.f15394A) {
                return;
            }
            ((DefaultTimeBar) w.this.f15406j).s(250L);
        }
    }

    class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1242d f15425a;

        c(C1242d c1242d) {
            this.f15425a = c1242d;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            w.this.V(1);
            if (w.this.f15395B) {
                this.f15425a.post(w.this.f15415s);
                w.this.f15395B = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            w.this.V(3);
        }
    }

    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1242d f15427a;

        d(C1242d c1242d) {
            this.f15427a = c1242d;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            w.this.V(2);
            if (w.this.f15395B) {
                this.f15427a.post(w.this.f15415s);
                w.this.f15395B = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            w.this.V(3);
        }
    }

    class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1242d f15429a;

        e(C1242d c1242d) {
            this.f15429a = c1242d;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            w.this.V(2);
            if (w.this.f15395B) {
                this.f15429a.post(w.this.f15415s);
                w.this.f15395B = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            w.this.V(3);
        }
    }

    class f extends AnimatorListenerAdapter {
        f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            w.this.V(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            w.this.V(4);
        }
    }

    class g extends AnimatorListenerAdapter {
        g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            w.this.V(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            w.this.V(4);
        }
    }

    class h extends AnimatorListenerAdapter {
        h() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (w.this.f15402f != null) {
                w.this.f15402f.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (w.this.f15404h != null) {
                w.this.f15404h.setVisibility(0);
                w.this.f15404h.setTranslationX(w.this.f15404h.getWidth());
                w.this.f15404h.scrollTo(w.this.f15404h.getWidth(), 0);
            }
        }
    }

    class i extends AnimatorListenerAdapter {
        i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (w.this.f15404h != null) {
                w.this.f15404h.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (w.this.f15402f != null) {
                w.this.f15402f.setVisibility(0);
            }
        }
    }

    public w(C1242d c1242d) {
        this.f15397a = c1242d;
        this.f15398b = c1242d.findViewById(C1.x.f1268l);
        this.f15399c = (ViewGroup) c1242d.findViewById(C1.x.f1263g);
        this.f15401e = (ViewGroup) c1242d.findViewById(C1.x.f1279w);
        ViewGroup viewGroup = (ViewGroup) c1242d.findViewById(C1.x.f1261e);
        this.f15400d = viewGroup;
        this.f15405i = (ViewGroup) c1242d.findViewById(C1.x.f1255S);
        View viewFindViewById = c1242d.findViewById(C1.x.f1243G);
        this.f15406j = viewFindViewById;
        this.f15402f = (ViewGroup) c1242d.findViewById(C1.x.f1260d);
        this.f15403g = (ViewGroup) c1242d.findViewById(C1.x.f1271o);
        this.f15404h = (ViewGroup) c1242d.findViewById(C1.x.f1272p);
        View viewFindViewById2 = c1242d.findViewById(C1.x.f1237A);
        this.f15407k = viewFindViewById2;
        View viewFindViewById3 = c1242d.findViewById(C1.x.f1282z);
        if (viewFindViewById2 != null && viewFindViewById3 != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f15392a.P(view);
                }
            });
            viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f15392a.P(view);
                }
            });
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.v
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                w.d(this.f15393a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new a());
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.k
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                w.f(this.f15382a, valueAnimator);
            }
        });
        valueAnimatorOfFloat2.addListener(new b());
        Resources resources = c1242d.getResources();
        float dimension = resources.getDimension(C1.u.f1212b) - resources.getDimension(C1.u.f1213c);
        float dimension2 = resources.getDimension(C1.u.f1212b);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f15408l = animatorSet;
        animatorSet.setDuration(250L);
        animatorSet.addListener(new c(c1242d));
        animatorSet.play(valueAnimatorOfFloat).with(J(0.0f, dimension, viewFindViewById)).with(J(0.0f, dimension, viewGroup));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f15409m = animatorSet2;
        animatorSet2.setDuration(250L);
        animatorSet2.addListener(new d(c1242d));
        animatorSet2.play(J(dimension, dimension2, viewFindViewById)).with(J(dimension, dimension2, viewGroup));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.f15410n = animatorSet3;
        animatorSet3.setDuration(250L);
        animatorSet3.addListener(new e(c1242d));
        animatorSet3.play(valueAnimatorOfFloat).with(J(0.0f, dimension2, viewFindViewById)).with(J(0.0f, dimension2, viewGroup));
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.f15411o = animatorSet4;
        animatorSet4.setDuration(250L);
        animatorSet4.addListener(new f());
        animatorSet4.play(valueAnimatorOfFloat2).with(J(dimension, 0.0f, viewFindViewById)).with(J(dimension, 0.0f, viewGroup));
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.f15412p = animatorSet5;
        animatorSet5.setDuration(250L);
        animatorSet5.addListener(new g());
        animatorSet5.play(valueAnimatorOfFloat2).with(J(dimension2, 0.0f, viewFindViewById)).with(J(dimension2, 0.0f, viewGroup));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f15413q = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.setDuration(250L);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.n
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                w.a(this.f15385a, valueAnimator);
            }
        });
        valueAnimatorOfFloat3.addListener(new h());
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f15414r = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.setDuration(250L);
        valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.o
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                w.l(this.f15386a, valueAnimator);
            }
        });
        valueAnimatorOfFloat4.addListener(new i());
    }

    private static int B(View view) {
        if (view == null) {
            return 0;
        }
        int width = view.getWidth();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return width;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return width + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        this.f15410n.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        V(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        this.f15408l.start();
        Q(this.f15417u, HTTPTimeoutManager.REDUCED_TIMEOUT_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        this.f15409m.start();
    }

    private static ObjectAnimator J(float f10, float f11, View view) {
        return ObjectAnimator.ofFloat(view, "translationY", f10, f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        boolean zA0 = a0();
        if (this.f15394A != zA0) {
            this.f15394A = zA0;
            view.post(new Runnable() { // from class: androidx.media3.ui.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.f15383a.Z();
                }
            });
        }
        boolean z10 = i12 - i10 != i16 - i14;
        if (this.f15394A || !z10) {
            return;
        }
        view.post(new Runnable() { // from class: androidx.media3.ui.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f15384a.O();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        int i10;
        if (this.f15402f == null || this.f15403g == null) {
            return;
        }
        int width = (this.f15397a.getWidth() - this.f15397a.getPaddingLeft()) - this.f15397a.getPaddingRight();
        while (true) {
            if (this.f15403g.getChildCount() <= 1) {
                break;
            }
            int childCount = this.f15403g.getChildCount() - 2;
            View childAt = this.f15403g.getChildAt(childCount);
            this.f15403g.removeViewAt(childCount);
            this.f15402f.addView(childAt, 0);
        }
        View view = this.f15407k;
        if (view != null) {
            view.setVisibility(8);
        }
        int iB = B(this.f15405i);
        int childCount2 = this.f15402f.getChildCount() - 1;
        for (int i11 = 0; i11 < childCount2; i11++) {
            iB += B(this.f15402f.getChildAt(i11));
        }
        if (iB <= width) {
            ViewGroup viewGroup = this.f15404h;
            if (viewGroup == null || viewGroup.getVisibility() != 0 || this.f15414r.isStarted()) {
                return;
            }
            this.f15413q.cancel();
            this.f15414r.start();
            return;
        }
        View view2 = this.f15407k;
        if (view2 != null) {
            view2.setVisibility(0);
            iB += B(this.f15407k);
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = this.f15402f.getChildAt(i12);
            iB -= B(childAt2);
            arrayList.add(childAt2);
            if (iB <= width) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.f15402f.removeViews(0, arrayList.size());
        for (i10 = 0; i10 < arrayList.size(); i10++) {
            this.f15403g.addView((View) arrayList.get(i10), this.f15403g.getChildCount() - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(View view) {
        S();
        if (view.getId() == C1.x.f1237A) {
            this.f15413q.start();
        } else if (view.getId() == C1.x.f1282z) {
            this.f15414r.start();
        }
    }

    private void Q(Runnable runnable, long j10) {
        if (j10 >= 0) {
            this.f15397a.postDelayed(runnable, j10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(int i10) {
        int i11 = this.f15422z;
        this.f15422z = i10;
        if (i10 == 2) {
            this.f15397a.setVisibility(8);
        } else if (i11 == 2) {
            this.f15397a.setVisibility(0);
        }
        if (i11 != i10) {
            this.f15397a.f0();
        }
    }

    private boolean W(View view) {
        int id = view.getId();
        return id == C1.x.f1261e || id == C1.x.f1242F || id == C1.x.f1281y || id == C1.x.f1246J || id == C1.x.f1247K || id == C1.x.f1273q || id == C1.x.f1274r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y() {
        if (!this.f15396C) {
            V(0);
            S();
            return;
        }
        int i10 = this.f15422z;
        if (i10 == 1) {
            this.f15411o.start();
        } else if (i10 == 2) {
            this.f15412p.start();
        } else if (i10 == 3) {
            this.f15395B = true;
        } else if (i10 == 4) {
            return;
        }
        S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z() {
        ViewGroup viewGroup = this.f15401e;
        if (viewGroup != null) {
            viewGroup.setVisibility(this.f15394A ? 0 : 4);
        }
        if (this.f15406j != null) {
            int dimensionPixelSize = this.f15397a.getResources().getDimensionPixelSize(C1.u.f1214d);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f15406j.getLayoutParams();
            if (marginLayoutParams != null) {
                if (this.f15394A) {
                    dimensionPixelSize = 0;
                }
                marginLayoutParams.bottomMargin = dimensionPixelSize;
                this.f15406j.setLayoutParams(marginLayoutParams);
            }
            View view = this.f15406j;
            if (view instanceof DefaultTimeBar) {
                DefaultTimeBar defaultTimeBar = (DefaultTimeBar) view;
                if (this.f15394A) {
                    defaultTimeBar.i(true);
                } else {
                    int i10 = this.f15422z;
                    if (i10 == 1) {
                        defaultTimeBar.i(false);
                    } else if (i10 != 3) {
                        defaultTimeBar.r();
                    }
                }
            }
        }
        for (View view2 : this.f15421y) {
            view2.setVisibility((this.f15394A && W(view2)) ? 4 : 0);
        }
    }

    public static /* synthetic */ void a(w wVar, ValueAnimator valueAnimator) {
        wVar.getClass();
        wVar.y(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    private boolean a0() {
        int width = (this.f15397a.getWidth() - this.f15397a.getPaddingLeft()) - this.f15397a.getPaddingRight();
        int height = (this.f15397a.getHeight() - this.f15397a.getPaddingBottom()) - this.f15397a.getPaddingTop();
        int iB = B(this.f15399c);
        ViewGroup viewGroup = this.f15399c;
        int paddingLeft = iB - (viewGroup != null ? viewGroup.getPaddingLeft() + this.f15399c.getPaddingRight() : 0);
        int iZ = z(this.f15399c);
        ViewGroup viewGroup2 = this.f15399c;
        return width <= Math.max(paddingLeft, B(this.f15405i) + B(this.f15407k)) || height <= (iZ - (viewGroup2 != null ? viewGroup2.getPaddingTop() + this.f15399c.getPaddingBottom() : 0)) + (z(this.f15400d) * 2);
    }

    public static /* synthetic */ void d(w wVar, ValueAnimator valueAnimator) {
        wVar.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = wVar.f15398b;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = wVar.f15399c;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = wVar.f15401e;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
    }

    public static /* synthetic */ void f(w wVar, ValueAnimator valueAnimator) {
        wVar.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = wVar.f15398b;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = wVar.f15399c;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = wVar.f15401e;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
    }

    public static /* synthetic */ void l(w wVar, ValueAnimator valueAnimator) {
        wVar.getClass();
        wVar.y(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    private void y(float f10) {
        ViewGroup viewGroup = this.f15404h;
        if (viewGroup != null) {
            this.f15404h.setTranslationX((int) (viewGroup.getWidth() * (1.0f - f10)));
        }
        ViewGroup viewGroup2 = this.f15405i;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(1.0f - f10);
        }
        ViewGroup viewGroup3 = this.f15402f;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(1.0f - f10);
        }
    }

    private static int z(View view) {
        if (view == null) {
            return 0;
        }
        int height = view.getHeight();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return height;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return height + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public boolean A(View view) {
        return view != null && this.f15421y.contains(view);
    }

    public void C() {
        int i10 = this.f15422z;
        if (i10 == 3 || i10 == 2) {
            return;
        }
        R();
        if (!this.f15396C) {
            E();
        } else if (this.f15422z == 1) {
            H();
        } else {
            D();
        }
    }

    public void F() {
        int i10 = this.f15422z;
        if (i10 == 3 || i10 == 2) {
            return;
        }
        R();
        E();
    }

    public boolean I() {
        return this.f15422z == 0 && this.f15397a.e0();
    }

    public void K() {
        this.f15397a.addOnLayoutChangeListener(this.f15420x);
    }

    public void L() {
        this.f15397a.removeOnLayoutChangeListener(this.f15420x);
    }

    public void M(boolean z10, int i10, int i11, int i12, int i13) {
        View view = this.f15398b;
        if (view != null) {
            view.layout(0, 0, i12 - i10, i13 - i11);
        }
    }

    public void R() {
        this.f15397a.removeCallbacks(this.f15419w);
        this.f15397a.removeCallbacks(this.f15416t);
        this.f15397a.removeCallbacks(this.f15418v);
        this.f15397a.removeCallbacks(this.f15417u);
    }

    public void S() {
        if (this.f15422z == 3) {
            return;
        }
        R();
        int showTimeoutMs = this.f15397a.getShowTimeoutMs();
        if (showTimeoutMs > 0) {
            if (!this.f15396C) {
                Q(this.f15419w, showTimeoutMs);
            } else if (this.f15422z == 1) {
                Q(this.f15417u, HTTPTimeoutManager.REDUCED_TIMEOUT_MS);
            } else {
                Q(this.f15418v, showTimeoutMs);
            }
        }
    }

    public void T(boolean z10) {
        this.f15396C = z10;
    }

    public void U(View view, boolean z10) {
        if (view == null) {
            return;
        }
        if (!z10) {
            view.setVisibility(8);
            this.f15421y.remove(view);
            return;
        }
        if (this.f15394A && W(view)) {
            view.setVisibility(4);
        } else {
            view.setVisibility(0);
        }
        this.f15421y.add(view);
    }

    public void X() {
        if (!this.f15397a.e0()) {
            this.f15397a.setVisibility(0);
            this.f15397a.o0();
            this.f15397a.k0();
        }
        Y();
    }
}
