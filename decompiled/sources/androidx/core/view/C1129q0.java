package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: androidx.core.view.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1129q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f13029a;

    /* JADX INFO: renamed from: androidx.core.view.q0$b */
    public static abstract class b {
        public static final int DISPATCH_MODE_CONTINUE_ON_SUBTREE = 1;
        public static final int DISPATCH_MODE_STOP = 0;
        L0 mDispachedInsets;
        private final int mDispatchMode;

        public b(int i10) {
            this.mDispatchMode = i10;
        }

        public final int getDispatchMode() {
            return this.mDispatchMode;
        }

        public void onEnd(C1129q0 c1129q0) {
        }

        public void onPrepare(C1129q0 c1129q0) {
        }

        public abstract L0 onProgress(L0 l10, List list);

        public a onStart(C1129q0 c1129q0, a aVar) {
            return aVar;
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.q0$c */
    private static class c extends e {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Interpolator f13032f = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final Interpolator f13033g = new p085g0.a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final Interpolator f13034h = new DecelerateInterpolator(1.5f);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final Interpolator f13035i = new AccelerateInterpolator(1.5f);

        /* JADX INFO: renamed from: androidx.core.view.q0$c$a */
        private static class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final b f13036a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private L0 f13037b;

            /* JADX INFO: renamed from: androidx.core.view.q0$c$a$a, reason: collision with other inner class name */
            class C0240a implements ValueAnimator.AnimatorUpdateListener {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ C1129q0 f13038a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ L0 f13039b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ L0 f13040c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ int f13041d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ View f13042e;

                C0240a(C1129q0 c1129q0, L0 l10, L0 l11, int i10, View view) {
                    this.f13038a = c1129q0;
                    this.f13039b = l10;
                    this.f13040c = l11;
                    this.f13041d = i10;
                    this.f13042e = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f13038a.e(valueAnimator.getAnimatedFraction());
                    c.k(this.f13042e, c.o(this.f13039b, this.f13040c, this.f13038a.b(), this.f13041d), Collections.singletonList(this.f13038a));
                }
            }

            /* JADX INFO: renamed from: androidx.core.view.q0$c$a$b */
            class b extends AnimatorListenerAdapter {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ C1129q0 f13044a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ View f13045b;

                b(C1129q0 c1129q0, View view) {
                    this.f13044a = c1129q0;
                    this.f13045b = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    this.f13044a.e(1.0f);
                    c.i(this.f13045b, this.f13044a);
                }
            }

            /* JADX INFO: renamed from: androidx.core.view.q0$c$a$c, reason: collision with other inner class name */
            class RunnableC0241c implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ View f13047a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ C1129q0 f13048b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ a f13049c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ ValueAnimator f13050d;

                RunnableC0241c(View view, C1129q0 c1129q0, a aVar, ValueAnimator valueAnimator) {
                    this.f13047a = view;
                    this.f13048b = c1129q0;
                    this.f13049c = aVar;
                    this.f13050d = valueAnimator;
                }

                @Override // java.lang.Runnable
                public void run() {
                    c.l(this.f13047a, this.f13048b, this.f13049c);
                    this.f13050d.start();
                }
            }

            a(View view, b bVar) {
                this.f13036a = bVar;
                L0 l0G = AbstractC1099b0.G(view);
                this.f13037b = l0G != null ? new L0.a(l0G).a() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                if (!view.isLaidOut()) {
                    this.f13037b = L0.y(windowInsets, view);
                    return c.m(view, windowInsets);
                }
                L0 l0Y = L0.y(windowInsets, view);
                if (this.f13037b == null) {
                    this.f13037b = AbstractC1099b0.G(view);
                }
                if (this.f13037b == null) {
                    this.f13037b = l0Y;
                    return c.m(view, windowInsets);
                }
                b bVarN = c.n(view);
                if (bVarN != null && Objects.equals(bVarN.mDispachedInsets, l0Y)) {
                    return c.m(view, windowInsets);
                }
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                c.e(l0Y, this.f13037b, iArr, iArr2);
                int i10 = iArr[0];
                int i11 = iArr2[0];
                int i12 = i10 | i11;
                if (i12 == 0) {
                    this.f13037b = l0Y;
                    return c.m(view, windowInsets);
                }
                L0 l10 = this.f13037b;
                C1129q0 c1129q0 = new C1129q0(i12, c.g(i10, i11), (L0.n.b() & i12) != 0 ? 160L : 250L);
                c1129q0.e(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(c1129q0.a());
                a aVarF = c.f(l0Y, l10, i12);
                c.j(view, c1129q0, l0Y, false);
                duration.addUpdateListener(new C0240a(c1129q0, l0Y, l10, i12, view));
                duration.addListener(new b(c1129q0, view));
                L.a(view, new RunnableC0241c(view, c1129q0, aVarF, duration));
                this.f13037b = l0Y;
                return c.m(view, windowInsets);
            }
        }

        c(int i10, Interpolator interpolator, long j10) {
            super(i10, interpolator, j10);
        }

        static void e(L0 l10, L0 l11, int[] iArr, int[] iArr2) {
            for (int i10 = 1; i10 <= 512; i10 <<= 1) {
                C.d dVarF = l10.f(i10);
                C.d dVarF2 = l11.f(i10);
                int i11 = dVarF.f900a;
                int i12 = dVarF2.f900a;
                boolean z10 = i11 > i12 || dVarF.f901b > dVarF2.f901b || dVarF.f902c > dVarF2.f902c || dVarF.f903d > dVarF2.f903d;
                if (z10 != (i11 < i12 || dVarF.f901b < dVarF2.f901b || dVarF.f902c < dVarF2.f902c || dVarF.f903d < dVarF2.f903d)) {
                    if (z10) {
                        iArr[0] = iArr[0] | i10;
                    } else {
                        iArr2[0] = iArr2[0] | i10;
                    }
                }
            }
        }

        static a f(L0 l10, L0 l11, int i10) {
            C.d dVarF = l10.f(i10);
            C.d dVarF2 = l11.f(i10);
            return new a(C.d.b(Math.min(dVarF.f900a, dVarF2.f900a), Math.min(dVarF.f901b, dVarF2.f901b), Math.min(dVarF.f902c, dVarF2.f902c), Math.min(dVarF.f903d, dVarF2.f903d)), C.d.b(Math.max(dVarF.f900a, dVarF2.f900a), Math.max(dVarF.f901b, dVarF2.f901b), Math.max(dVarF.f902c, dVarF2.f902c), Math.max(dVarF.f903d, dVarF2.f903d)));
        }

        static Interpolator g(int i10, int i11) {
            if ((L0.n.b() & i10) != 0) {
                return f13032f;
            }
            if ((L0.n.b() & i11) != 0) {
                return f13033g;
            }
            if ((i10 & L0.n.g()) != 0) {
                return f13034h;
            }
            if ((L0.n.g() & i11) != 0) {
                return f13035i;
            }
            return null;
        }

        private static View.OnApplyWindowInsetsListener h(View view, b bVar) {
            return new a(view, bVar);
        }

        static void i(View view, C1129q0 c1129q0) {
            b bVarN = n(view);
            if (bVarN != null) {
                bVarN.onEnd(c1129q0);
                if (bVarN.getDispatchMode() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    i(viewGroup.getChildAt(i10), c1129q0);
                }
            }
        }

        static void j(View view, C1129q0 c1129q0, L0 l10, boolean z10) {
            b bVarN = n(view);
            if (bVarN != null) {
                bVarN.mDispachedInsets = l10;
                if (!z10) {
                    bVarN.onPrepare(c1129q0);
                    z10 = bVarN.getDispatchMode() == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    j(viewGroup.getChildAt(i10), c1129q0, l10, z10);
                }
            }
        }

        static void k(View view, L0 l10, List list) {
            b bVarN = n(view);
            if (bVarN != null) {
                l10 = bVarN.onProgress(l10, list);
                if (bVarN.getDispatchMode() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    k(viewGroup.getChildAt(i10), l10, list);
                }
            }
        }

        static void l(View view, C1129q0 c1129q0, a aVar) {
            b bVarN = n(view);
            if (bVarN != null) {
                bVarN.onStart(c1129q0, aVar);
                if (bVarN.getDispatchMode() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    l(viewGroup.getChildAt(i10), c1129q0, aVar);
                }
            }
        }

        static WindowInsets m(View view, WindowInsets windowInsets) {
            return view.getTag(A.c.f21M) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        static b n(View view) {
            Object tag = view.getTag(A.c.f28T);
            if (tag instanceof a) {
                return ((a) tag).f13036a;
            }
            return null;
        }

        static L0 o(L0 l10, L0 l11, float f10, int i10) {
            L0.a aVar = new L0.a(l10);
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) == 0) {
                    aVar.b(i11, l10.f(i11));
                } else {
                    C.d dVarF = l10.f(i11);
                    C.d dVarF2 = l11.f(i11);
                    float f11 = 1.0f - f10;
                    aVar.b(i11, L0.n(dVarF, (int) (((double) ((dVarF.f900a - dVarF2.f900a) * f11)) + 0.5d), (int) (((double) ((dVarF.f901b - dVarF2.f901b) * f11)) + 0.5d), (int) (((double) ((dVarF.f902c - dVarF2.f902c) * f11)) + 0.5d), (int) (((double) ((dVarF.f903d - dVarF2.f903d) * f11)) + 0.5d)));
                }
            }
            return aVar.a();
        }

        static void p(View view, b bVar) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListenerH = bVar != null ? h(view, bVar) : null;
            view.setTag(A.c.f28T, onApplyWindowInsetsListenerH);
            if (view.getTag(A.c.f20L) == null && view.getTag(A.c.f21M) == null) {
                view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListenerH);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.q0$e */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f13057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f13058b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Interpolator f13059c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f13060d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f13061e = 1.0f;

        e(int i10, Interpolator interpolator, long j10) {
            this.f13057a = i10;
            this.f13059c = interpolator;
            this.f13060d = j10;
        }

        public long a() {
            return this.f13060d;
        }

        public float b() {
            Interpolator interpolator = this.f13059c;
            return interpolator != null ? interpolator.getInterpolation(this.f13058b) : this.f13058b;
        }

        public int c() {
            return this.f13057a;
        }

        public void d(float f10) {
            this.f13058b = f10;
        }
    }

    public C1129q0(int i10, Interpolator interpolator, long j10) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f13029a = new d(i10, interpolator, j10);
        } else {
            this.f13029a = new c(i10, interpolator, j10);
        }
    }

    static void d(View view, b bVar) {
        if (Build.VERSION.SDK_INT >= 30) {
            d.h(view, bVar);
        } else {
            c.p(view, bVar);
        }
    }

    static C1129q0 f(WindowInsetsAnimation windowInsetsAnimation) {
        return new C1129q0(windowInsetsAnimation);
    }

    public long a() {
        return this.f13029a.a();
    }

    public float b() {
        return this.f13029a.b();
    }

    public int c() {
        return this.f13029a.c();
    }

    public void e(float f10) {
        this.f13029a.d(f10);
    }

    /* JADX INFO: renamed from: androidx.core.view.q0$d */
    private static class d extends e {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final WindowInsetsAnimation f13052f;

        /* JADX INFO: renamed from: androidx.core.view.q0$d$a */
        private static class a extends WindowInsetsAnimation$Callback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final b f13053a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private List f13054b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private ArrayList f13055c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final HashMap f13056d;

            a(b bVar) {
                super(bVar.getDispatchMode());
                this.f13056d = new HashMap();
                this.f13053a = bVar;
            }

            private C1129q0 a(WindowInsetsAnimation windowInsetsAnimation) {
                C1129q0 c1129q0 = (C1129q0) this.f13056d.get(windowInsetsAnimation);
                if (c1129q0 != null) {
                    return c1129q0;
                }
                C1129q0 c1129q0F = C1129q0.f(windowInsetsAnimation);
                this.f13056d.put(windowInsetsAnimation, c1129q0F);
                return c1129q0F;
            }

            public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.f13053a.onEnd(a(windowInsetsAnimation));
                this.f13056d.remove(windowInsetsAnimation);
            }

            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                this.f13053a.onPrepare(a(windowInsetsAnimation));
            }

            public WindowInsets onProgress(WindowInsets windowInsets, List list) {
                ArrayList arrayList = this.f13055c;
                if (arrayList == null) {
                    ArrayList arrayList2 = new ArrayList(list.size());
                    this.f13055c = arrayList2;
                    this.f13054b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimationA = B0.a(list.get(size));
                    C1129q0 c1129q0A = a(windowInsetsAnimationA);
                    c1129q0A.e(windowInsetsAnimationA.getFraction());
                    this.f13055c.add(c1129q0A);
                }
                return this.f13053a.onProgress(L0.x(windowInsets), this.f13054b).w();
            }

            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                return this.f13053a.onStart(a(windowInsetsAnimation), a.d(bounds)).c();
            }
        }

        d(WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.f13052f = windowInsetsAnimation;
        }

        public static WindowInsetsAnimation.Bounds e(a aVar) {
            AbstractC1144y0.a();
            return AbstractC1142x0.a(aVar.a().f(), aVar.b().f());
        }

        public static C.d f(WindowInsetsAnimation.Bounds bounds) {
            return C.d.e(bounds.getUpperBound());
        }

        public static C.d g(WindowInsetsAnimation.Bounds bounds) {
            return C.d.e(bounds.getLowerBound());
        }

        public static void h(View view, b bVar) {
            view.setWindowInsetsAnimationCallback(bVar != null ? new a(bVar) : null);
        }

        @Override // androidx.core.view.C1129q0.e
        public long a() {
            return this.f13052f.getDurationMillis();
        }

        @Override // androidx.core.view.C1129q0.e
        public float b() {
            return this.f13052f.getInterpolatedFraction();
        }

        @Override // androidx.core.view.C1129q0.e
        public int c() {
            return this.f13052f.getTypeMask();
        }

        @Override // androidx.core.view.C1129q0.e
        public void d(float f10) {
            this.f13052f.setFraction(f10);
        }

        d(int i10, Interpolator interpolator, long j10) {
            this(AbstractC1140w0.a(i10, interpolator, j10));
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.q0$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C.d f13030a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C.d f13031b;

        public a(C.d dVar, C.d dVar2) {
            this.f13030a = dVar;
            this.f13031b = dVar2;
        }

        public static a d(WindowInsetsAnimation.Bounds bounds) {
            return new a(bounds);
        }

        public C.d a() {
            return this.f13030a;
        }

        public C.d b() {
            return this.f13031b;
        }

        public WindowInsetsAnimation.Bounds c() {
            return d.e(this);
        }

        public String toString() {
            return "Bounds{lower=" + this.f13030a + " upper=" + this.f13031b + "}";
        }

        private a(WindowInsetsAnimation.Bounds bounds) {
            this.f13030a = d.g(bounds);
            this.f13031b = d.f(bounds);
        }
    }

    private C1129q0(WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.f13029a = new d(windowInsetsAnimation);
        }
    }
}
