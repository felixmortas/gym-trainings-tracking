package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.os.Build;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import androidx.core.view.AbstractC1099b0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.transition.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1263k implements Cloneable {

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static final Animator[] f16162S = new Animator[0];

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private static final int[] f16163T = {2, 1, 3, 4};

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private static final AbstractC1259g f16164U = new a();

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private static ThreadLocal f16165V = new ThreadLocal();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private e f16171F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private p242s.a f16172G;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    long f16174I;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    g f16175Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    long f16176R;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ArrayList f16196t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ArrayList f16197u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private h[] f16198v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f16177a = getClass().getName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f16178b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f16179c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TimeInterpolator f16180d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList f16181e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ArrayList f16182f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList f16183g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList f16184h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList f16185i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList f16186j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ArrayList f16187k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ArrayList f16188l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ArrayList f16189m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ArrayList f16190n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ArrayList f16191o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private z f16192p = new z();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private z f16193q = new z();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    w f16194r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int[] f16195s = f16163T;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    boolean f16199w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    ArrayList f16200x = new ArrayList();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Animator[] f16201y = f16162S;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    int f16202z = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f16166A = false;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    boolean f16167B = false;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private AbstractC1263k f16168C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private ArrayList f16169D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    ArrayList f16170E = new ArrayList();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private AbstractC1259g f16173H = f16164U;

    /* JADX INFO: renamed from: androidx.transition.k$a */
    class a extends AbstractC1259g {
        a() {
        }

        @Override // androidx.transition.AbstractC1259g
        public Path a(float f10, float f11, float f12, float f13) {
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f12, f13);
            return path;
        }
    }

    /* JADX INFO: renamed from: androidx.transition.k$b */
    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p242s.a f16203a;

        b(p242s.a aVar) {
            this.f16203a = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f16203a.remove(animator);
            AbstractC1263k.this.f16200x.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            AbstractC1263k.this.f16200x.add(animator);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.k$c */
    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC1263k.this.t();
            animator.removeListener(this);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.k$d */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        View f16206a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f16207b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        y f16208c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        WindowId f16209d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        AbstractC1263k f16210e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Animator f16211f;

        d(View view, String str, AbstractC1263k abstractC1263k, WindowId windowId, y yVar, Animator animator) {
            this.f16206a = view;
            this.f16207b = str;
            this.f16208c = yVar;
            this.f16209d = windowId;
            this.f16210e = abstractC1263k;
            this.f16211f = animator;
        }
    }

    /* JADX INFO: renamed from: androidx.transition.k$e */
    public static abstract class e {
    }

    /* JADX INFO: renamed from: androidx.transition.k$f */
    private static class f {
        static long a(Animator animator) {
            return animator.getTotalDuration();
        }

        static void b(Animator animator, long j10) {
            ((AnimatorSet) animator).setCurrentPlayTime(j10);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.k$g */
    class g extends s implements v, a0.b.r {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f16215d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f16216e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private p001a0.f f16217f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Runnable f16220i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f16212a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ArrayList f16213b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ArrayList f16214c = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private L.a[] f16218g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final A f16219h = new A();

        g() {
        }

        public static /* synthetic */ void n(g gVar, p001a0.b bVar, boolean z10, float f10, float f11) {
            if (z10) {
                gVar.getClass();
                return;
            }
            if (f10 >= 1.0f) {
                AbstractC1263k.this.X(i.f16223b, false);
                return;
            }
            long jE = gVar.e();
            AbstractC1263k abstractC1263kW0 = ((w) AbstractC1263k.this).w0(0);
            AbstractC1263k abstractC1263k = abstractC1263kW0.f16168C;
            abstractC1263kW0.f16168C = null;
            AbstractC1263k.this.j0(-1L, gVar.f16212a);
            AbstractC1263k.this.j0(jE, -1L);
            gVar.f16212a = jE;
            Runnable runnable = gVar.f16220i;
            if (runnable != null) {
                runnable.run();
            }
            AbstractC1263k.this.f16170E.clear();
            if (abstractC1263k != null) {
                abstractC1263k.X(i.f16223b, true);
            }
        }

        private void o() {
            ArrayList arrayList = this.f16214c;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            int size = this.f16214c.size();
            if (this.f16218g == null) {
                this.f16218g = new L.a[size];
            }
            L.a[] aVarArr = (L.a[]) this.f16214c.toArray(this.f16218g);
            this.f16218g = null;
            for (int i10 = 0; i10 < size; i10++) {
                aVarArr[i10].accept(this);
                aVarArr[i10] = null;
            }
            this.f16218g = aVarArr;
        }

        private void p() {
            if (this.f16217f != null) {
                return;
            }
            this.f16219h.a(AnimationUtils.currentAnimationTimeMillis(), this.f16212a);
            this.f16217f = new p001a0.f(new p001a0.e());
            p001a0.g gVar = new p001a0.g();
            gVar.d(1.0f);
            gVar.f(200.0f);
            this.f16217f.x(gVar);
            this.f16217f.n(this.f16212a);
            this.f16217f.c(this);
            this.f16217f.o(this.f16219h.b());
            this.f16217f.j(e() + 1);
            this.f16217f.k(-1.0f);
            this.f16217f.l(4.0f);
            this.f16217f.b(new a0.b.q() { // from class: androidx.transition.m
                @Override // a0.b.q
                public final void a(p001a0.b bVar, boolean z10, float f10, float f11) {
                    AbstractC1263k.g.n(this.f16227a, bVar, z10, f10, f11);
                }
            });
        }

        @Override // a0.b.r
        public void a(p001a0.b bVar, float f10, float f11) {
            long jMax = Math.max(-1L, Math.min(e() + 1, Math.round(f10)));
            AbstractC1263k.this.j0(jMax, this.f16212a);
            this.f16212a = jMax;
            o();
        }

        @Override // androidx.transition.v
        public boolean b() {
            return this.f16215d;
        }

        @Override // androidx.transition.v
        public void c() {
            p();
            this.f16217f.t(e() + 1);
        }

        @Override // androidx.transition.v
        public long e() {
            return AbstractC1263k.this.I();
        }

        @Override // androidx.transition.v
        public void h(long j10) {
            if (this.f16217f != null) {
                throw new IllegalStateException("setCurrentPlayTimeMillis() called after animation has been started");
            }
            if (j10 == this.f16212a || !b()) {
                return;
            }
            if (!this.f16216e) {
                if (j10 != 0 || this.f16212a <= 0) {
                    long jE = e();
                    if (j10 == jE && this.f16212a < jE) {
                        j10 = 1 + jE;
                    }
                } else {
                    j10 = -1;
                }
                long j11 = this.f16212a;
                if (j10 != j11) {
                    AbstractC1263k.this.j0(j10, j11);
                    this.f16212a = j10;
                }
            }
            o();
            this.f16219h.a(AnimationUtils.currentAnimationTimeMillis(), j10);
        }

        @Override // androidx.transition.v
        public void k(Runnable runnable) {
            this.f16220i = runnable;
            p();
            this.f16217f.t(0.0f);
        }

        @Override // androidx.transition.s, androidx.transition.AbstractC1263k.h
        public void l(AbstractC1263k abstractC1263k) {
            this.f16216e = true;
        }

        void q() {
            long j10 = e() == 0 ? 1L : 0L;
            AbstractC1263k.this.j0(j10, this.f16212a);
            this.f16212a = j10;
        }

        public void r() {
            this.f16215d = true;
            ArrayList arrayList = this.f16213b;
            if (arrayList != null) {
                this.f16213b = null;
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    ((L.a) arrayList.get(i10)).accept(this);
                }
            }
            o();
        }
    }

    /* JADX INFO: renamed from: androidx.transition.k$h */
    public interface h {
        void d(AbstractC1263k abstractC1263k);

        void f(AbstractC1263k abstractC1263k);

        void g(AbstractC1263k abstractC1263k);

        default void i(AbstractC1263k abstractC1263k, boolean z10) {
            j(abstractC1263k);
        }

        void j(AbstractC1263k abstractC1263k);

        void l(AbstractC1263k abstractC1263k);

        default void m(AbstractC1263k abstractC1263k, boolean z10) {
            f(abstractC1263k);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.k$i */
    interface i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f16222a = new i() { // from class: androidx.transition.n
            @Override // androidx.transition.AbstractC1263k.i
            public final void b(AbstractC1263k.h hVar, AbstractC1263k abstractC1263k, boolean z10) {
                hVar.m(abstractC1263k, z10);
            }
        };

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final i f16223b = new i() { // from class: androidx.transition.o
            @Override // androidx.transition.AbstractC1263k.i
            public final void b(AbstractC1263k.h hVar, AbstractC1263k abstractC1263k, boolean z10) {
                hVar.i(abstractC1263k, z10);
            }
        };

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final i f16224c = new i() { // from class: androidx.transition.p
            @Override // androidx.transition.AbstractC1263k.i
            public final void b(AbstractC1263k.h hVar, AbstractC1263k abstractC1263k, boolean z10) {
                hVar.l(abstractC1263k);
            }
        };

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final i f16225d = new i() { // from class: androidx.transition.q
            @Override // androidx.transition.AbstractC1263k.i
            public final void b(AbstractC1263k.h hVar, AbstractC1263k abstractC1263k, boolean z10) {
                hVar.g(abstractC1263k);
            }
        };

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final i f16226e = new i() { // from class: androidx.transition.r
            @Override // androidx.transition.AbstractC1263k.i
            public final void b(AbstractC1263k.h hVar, AbstractC1263k abstractC1263k, boolean z10) {
                hVar.d(abstractC1263k);
            }
        };

        void b(h hVar, AbstractC1263k abstractC1263k, boolean z10);
    }

    private static p242s.a C() {
        p242s.a aVar = (p242s.a) f16165V.get();
        if (aVar != null) {
            return aVar;
        }
        p242s.a aVar2 = new p242s.a();
        f16165V.set(aVar2);
        return aVar2;
    }

    private static boolean P(y yVar, y yVar2, String str) {
        Object obj = yVar.f16245a.get(str);
        Object obj2 = yVar2.f16245a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    private void Q(p242s.a aVar, p242s.a aVar2, SparseArray sparseArray, SparseArray sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = (View) sparseArray.valueAt(i10);
            if (view2 != null && O(view2) && (view = (View) sparseArray2.get(sparseArray.keyAt(i10))) != null && O(view)) {
                y yVar = (y) aVar.get(view2);
                y yVar2 = (y) aVar2.get(view);
                if (yVar != null && yVar2 != null) {
                    this.f16196t.add(yVar);
                    this.f16197u.add(yVar2);
                    aVar.remove(view2);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void R(p242s.a aVar, p242s.a aVar2) {
        y yVar;
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View view = (View) aVar.f(size);
            if (view != null && O(view) && (yVar = (y) aVar2.remove(view)) != null && O(yVar.f16246b)) {
                this.f16196t.add((y) aVar.h(size));
                this.f16197u.add(yVar);
            }
        }
    }

    private void S(p242s.a aVar, p242s.a aVar2, p242s.h hVar, p242s.h hVar2) {
        View view;
        int iL = hVar.l();
        for (int i10 = 0; i10 < iL; i10++) {
            View view2 = (View) hVar.m(i10);
            if (view2 != null && O(view2) && (view = (View) hVar2.e(hVar.g(i10))) != null && O(view)) {
                y yVar = (y) aVar.get(view2);
                y yVar2 = (y) aVar2.get(view);
                if (yVar != null && yVar2 != null) {
                    this.f16196t.add(yVar);
                    this.f16197u.add(yVar2);
                    aVar.remove(view2);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void T(p242s.a aVar, p242s.a aVar2, p242s.a aVar3, p242s.a aVar4) {
        View view;
        int size = aVar3.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = (View) aVar3.j(i10);
            if (view2 != null && O(view2) && (view = (View) aVar4.get(aVar3.f(i10))) != null && O(view)) {
                y yVar = (y) aVar.get(view2);
                y yVar2 = (y) aVar2.get(view);
                if (yVar != null && yVar2 != null) {
                    this.f16196t.add(yVar);
                    this.f16197u.add(yVar2);
                    aVar.remove(view2);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void U(z zVar, z zVar2) {
        p242s.a aVar = new p242s.a(zVar.f16248a);
        p242s.a aVar2 = new p242s.a(zVar2.f16248a);
        int i10 = 0;
        while (true) {
            int[] iArr = this.f16195s;
            if (i10 >= iArr.length) {
                f(aVar, aVar2);
                return;
            }
            int i11 = iArr[i10];
            if (i11 == 1) {
                R(aVar, aVar2);
            } else if (i11 == 2) {
                T(aVar, aVar2, zVar.f16251d, zVar2.f16251d);
            } else if (i11 == 3) {
                Q(aVar, aVar2, zVar.f16249b, zVar2.f16249b);
            } else if (i11 == 4) {
                S(aVar, aVar2, zVar.f16250c, zVar2.f16250c);
            }
            i10++;
        }
    }

    private void W(AbstractC1263k abstractC1263k, i iVar, boolean z10) {
        AbstractC1263k abstractC1263k2 = this.f16168C;
        if (abstractC1263k2 != null) {
            abstractC1263k2.W(abstractC1263k, iVar, z10);
        }
        ArrayList arrayList = this.f16169D;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.f16169D.size();
        h[] hVarArr = this.f16198v;
        if (hVarArr == null) {
            hVarArr = new h[size];
        }
        this.f16198v = null;
        h[] hVarArr2 = (h[]) this.f16169D.toArray(hVarArr);
        for (int i10 = 0; i10 < size; i10++) {
            iVar.b(hVarArr2[i10], abstractC1263k, z10);
            hVarArr2[i10] = null;
        }
        this.f16198v = hVarArr2;
    }

    private void f(p242s.a aVar, p242s.a aVar2) {
        for (int i10 = 0; i10 < aVar.size(); i10++) {
            y yVar = (y) aVar.j(i10);
            if (O(yVar.f16246b)) {
                this.f16196t.add(yVar);
                this.f16197u.add(null);
            }
        }
        for (int i11 = 0; i11 < aVar2.size(); i11++) {
            y yVar2 = (y) aVar2.j(i11);
            if (O(yVar2.f16246b)) {
                this.f16197u.add(yVar2);
                this.f16196t.add(null);
            }
        }
    }

    private static void g(z zVar, View view, y yVar) {
        zVar.f16248a.put(view, yVar);
        int id = view.getId();
        if (id >= 0) {
            if (zVar.f16249b.indexOfKey(id) >= 0) {
                zVar.f16249b.put(id, null);
            } else {
                zVar.f16249b.put(id, view);
            }
        }
        String strI = AbstractC1099b0.I(view);
        if (strI != null) {
            if (zVar.f16251d.containsKey(strI)) {
                zVar.f16251d.put(strI, null);
            } else {
                zVar.f16251d.put(strI, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (zVar.f16250c.f(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    zVar.f16250c.h(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) zVar.f16250c.e(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    zVar.f16250c.h(itemIdAtPosition, null);
                }
            }
        }
    }

    private void h0(Animator animator, p242s.a aVar) {
        if (animator != null) {
            animator.addListener(new b(aVar));
            h(animator);
        }
    }

    private void k(View view, boolean z10) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList arrayList = this.f16185i;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList arrayList2 = this.f16186j;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList arrayList3 = this.f16187k;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (((Class) this.f16187k.get(i10)).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    y yVar = new y(view);
                    if (z10) {
                        m(yVar);
                    } else {
                        j(yVar);
                    }
                    yVar.f16247c.add(this);
                    l(yVar);
                    if (z10) {
                        g(this.f16192p, view, yVar);
                    } else {
                        g(this.f16193q, view, yVar);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList arrayList4 = this.f16189m;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList arrayList5 = this.f16190n;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList arrayList6 = this.f16191o;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i11 = 0; i11 < size2; i11++) {
                                    if (((Class) this.f16191o.get(i11)).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
                                k(viewGroup.getChildAt(i12), z10);
                            }
                        }
                    }
                }
            }
        }
    }

    public u A() {
        return null;
    }

    public final AbstractC1263k B() {
        w wVar = this.f16194r;
        return wVar != null ? wVar.B() : this;
    }

    public long D() {
        return this.f16178b;
    }

    public List E() {
        return this.f16181e;
    }

    public List F() {
        return this.f16183g;
    }

    public List G() {
        return this.f16184h;
    }

    public List H() {
        return this.f16182f;
    }

    final long I() {
        return this.f16174I;
    }

    public String[] J() {
        return null;
    }

    public y K(View view, boolean z10) {
        w wVar = this.f16194r;
        if (wVar != null) {
            return wVar.K(view, z10);
        }
        return (y) (z10 ? this.f16192p : this.f16193q).f16248a.get(view);
    }

    boolean L() {
        return !this.f16200x.isEmpty();
    }

    public abstract boolean M();

    public boolean N(y yVar, y yVar2) {
        if (yVar != null && yVar2 != null) {
            String[] strArrJ = J();
            if (strArrJ != null) {
                for (String str : strArrJ) {
                    if (P(yVar, yVar2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = yVar.f16245a.keySet().iterator();
                while (it.hasNext()) {
                    if (P(yVar, yVar2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    boolean O(View view) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int id = view.getId();
        ArrayList arrayList3 = this.f16185i;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList arrayList4 = this.f16186j;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList arrayList5 = this.f16187k;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((Class) this.f16187k.get(i10)).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.f16188l != null && AbstractC1099b0.I(view) != null && this.f16188l.contains(AbstractC1099b0.I(view))) {
            return false;
        }
        if ((this.f16181e.size() == 0 && this.f16182f.size() == 0 && (((arrayList = this.f16184h) == null || arrayList.isEmpty()) && ((arrayList2 = this.f16183g) == null || arrayList2.isEmpty()))) || this.f16181e.contains(Integer.valueOf(id)) || this.f16182f.contains(view)) {
            return true;
        }
        ArrayList arrayList6 = this.f16183g;
        if (arrayList6 != null && arrayList6.contains(AbstractC1099b0.I(view))) {
            return true;
        }
        if (this.f16184h != null) {
            for (int i11 = 0; i11 < this.f16184h.size(); i11++) {
                if (((Class) this.f16184h.get(i11)).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    void X(i iVar, boolean z10) {
        W(this, iVar, z10);
    }

    public void Z(View view) {
        if (this.f16167B) {
            return;
        }
        int size = this.f16200x.size();
        Animator[] animatorArr = (Animator[]) this.f16200x.toArray(this.f16201y);
        this.f16201y = f16162S;
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            animator.pause();
        }
        this.f16201y = animatorArr;
        X(i.f16225d, false);
        this.f16166A = true;
    }

    void b0(ViewGroup viewGroup) {
        d dVar;
        this.f16196t = new ArrayList();
        this.f16197u = new ArrayList();
        U(this.f16192p, this.f16193q);
        p242s.a aVarC = C();
        int size = aVarC.size();
        WindowId windowId = viewGroup.getWindowId();
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = (Animator) aVarC.f(i10);
            if (animator != null && (dVar = (d) aVarC.get(animator)) != null && dVar.f16206a != null && windowId.equals(dVar.f16209d)) {
                y yVar = dVar.f16208c;
                View view = dVar.f16206a;
                y yVarK = K(view, true);
                y yVarX = x(view, true);
                if (yVarK == null && yVarX == null) {
                    yVarX = (y) this.f16193q.f16248a.get(view);
                }
                if ((yVarK != null || yVarX != null) && dVar.f16210e.N(yVar, yVarX)) {
                    AbstractC1263k abstractC1263k = dVar.f16210e;
                    if (abstractC1263k.B().f16175Q != null) {
                        animator.cancel();
                        abstractC1263k.f16200x.remove(animator);
                        aVarC.remove(animator);
                        if (abstractC1263k.f16200x.size() == 0) {
                            abstractC1263k.X(i.f16224c, false);
                            if (!abstractC1263k.f16167B) {
                                abstractC1263k.f16167B = true;
                                abstractC1263k.X(i.f16223b, false);
                            }
                        }
                    } else if (animator.isRunning() || animator.isStarted()) {
                        animator.cancel();
                    } else {
                        aVarC.remove(animator);
                    }
                }
            }
        }
        r(viewGroup, this.f16192p, this.f16193q, this.f16196t, this.f16197u);
        if (this.f16175Q == null) {
            i0();
        } else if (Build.VERSION.SDK_INT >= 34) {
            c0();
            this.f16175Q.q();
            this.f16175Q.r();
        }
    }

    public AbstractC1263k c(h hVar) {
        if (this.f16169D == null) {
            this.f16169D = new ArrayList();
        }
        this.f16169D.add(hVar);
        return this;
    }

    void c0() {
        p242s.a aVarC = C();
        this.f16174I = 0L;
        for (int i10 = 0; i10 < this.f16170E.size(); i10++) {
            Animator animator = (Animator) this.f16170E.get(i10);
            d dVar = (d) aVarC.get(animator);
            if (animator != null && dVar != null) {
                if (u() >= 0) {
                    dVar.f16211f.setDuration(u());
                }
                if (D() >= 0) {
                    dVar.f16211f.setStartDelay(D() + dVar.f16211f.getStartDelay());
                }
                if (w() != null) {
                    dVar.f16211f.setInterpolator(w());
                }
                this.f16200x.add(animator);
                this.f16174I = Math.max(this.f16174I, f.a(animator));
            }
        }
        this.f16170E.clear();
    }

    protected void cancel() {
        int size = this.f16200x.size();
        Animator[] animatorArr = (Animator[]) this.f16200x.toArray(this.f16201y);
        this.f16201y = f16162S;
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            animator.cancel();
        }
        this.f16201y = animatorArr;
        X(i.f16224c, false);
    }

    public AbstractC1263k d0(h hVar) {
        AbstractC1263k abstractC1263k;
        ArrayList arrayList = this.f16169D;
        if (arrayList != null) {
            if (!arrayList.remove(hVar) && (abstractC1263k = this.f16168C) != null) {
                abstractC1263k.d0(hVar);
            }
            if (this.f16169D.size() == 0) {
                this.f16169D = null;
            }
        }
        return this;
    }

    public AbstractC1263k e(View view) {
        this.f16182f.add(view);
        return this;
    }

    public AbstractC1263k e0(View view) {
        this.f16182f.remove(view);
        return this;
    }

    public void g0(View view) {
        if (this.f16166A) {
            if (!this.f16167B) {
                int size = this.f16200x.size();
                Animator[] animatorArr = (Animator[]) this.f16200x.toArray(this.f16201y);
                this.f16201y = f16162S;
                for (int i10 = size - 1; i10 >= 0; i10--) {
                    Animator animator = animatorArr[i10];
                    animatorArr[i10] = null;
                    animator.resume();
                }
                this.f16201y = animatorArr;
                X(i.f16226e, false);
            }
            this.f16166A = false;
        }
    }

    protected void h(Animator animator) {
        if (animator == null) {
            t();
            return;
        }
        if (u() >= 0) {
            animator.setDuration(u());
        }
        if (D() >= 0) {
            animator.setStartDelay(D() + animator.getStartDelay());
        }
        if (w() != null) {
            animator.setInterpolator(w());
        }
        animator.addListener(new c());
        animator.start();
    }

    protected void i0() {
        q0();
        p242s.a aVarC = C();
        for (Animator animator : this.f16170E) {
            if (aVarC.containsKey(animator)) {
                q0();
                h0(animator, aVarC);
            }
        }
        this.f16170E.clear();
        t();
    }

    public abstract void j(y yVar);

    void j0(long j10, long j11) {
        long jI = I();
        int i10 = 0;
        boolean z10 = j10 < j11;
        if ((j11 < 0 && j10 >= 0) || (j11 > jI && j10 <= jI)) {
            this.f16167B = false;
            X(i.f16222a, z10);
        }
        int size = this.f16200x.size();
        Animator[] animatorArr = (Animator[]) this.f16200x.toArray(this.f16201y);
        this.f16201y = f16162S;
        while (i10 < size) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            f.b(animator, Math.min(Math.max(0L, j10), f.a(animator)));
            i10++;
            jI = jI;
        }
        long j12 = jI;
        this.f16201y = animatorArr;
        if ((j10 <= j12 || j11 > j12) && (j10 >= 0 || j11 < 0)) {
            return;
        }
        if (j10 > j12) {
            this.f16167B = true;
        }
        X(i.f16223b, z10);
    }

    public AbstractC1263k k0(long j10) {
        this.f16179c = j10;
        return this;
    }

    void l(y yVar) {
    }

    public void l0(e eVar) {
        this.f16171F = eVar;
    }

    public abstract void m(y yVar);

    public AbstractC1263k m0(TimeInterpolator timeInterpolator) {
        this.f16180d = timeInterpolator;
        return this;
    }

    void n(ViewGroup viewGroup, boolean z10) {
        ArrayList arrayList;
        ArrayList arrayList2;
        p242s.a aVar;
        o(z10);
        if ((this.f16181e.size() > 0 || this.f16182f.size() > 0) && (((arrayList = this.f16183g) == null || arrayList.isEmpty()) && ((arrayList2 = this.f16184h) == null || arrayList2.isEmpty()))) {
            for (int i10 = 0; i10 < this.f16181e.size(); i10++) {
                View viewFindViewById = viewGroup.findViewById(((Integer) this.f16181e.get(i10)).intValue());
                if (viewFindViewById != null) {
                    y yVar = new y(viewFindViewById);
                    if (z10) {
                        m(yVar);
                    } else {
                        j(yVar);
                    }
                    yVar.f16247c.add(this);
                    l(yVar);
                    if (z10) {
                        g(this.f16192p, viewFindViewById, yVar);
                    } else {
                        g(this.f16193q, viewFindViewById, yVar);
                    }
                }
            }
            for (int i11 = 0; i11 < this.f16182f.size(); i11++) {
                View view = (View) this.f16182f.get(i11);
                y yVar2 = new y(view);
                if (z10) {
                    m(yVar2);
                } else {
                    j(yVar2);
                }
                yVar2.f16247c.add(this);
                l(yVar2);
                if (z10) {
                    g(this.f16192p, view, yVar2);
                } else {
                    g(this.f16193q, view, yVar2);
                }
            }
        } else {
            k(viewGroup, z10);
        }
        if (z10 || (aVar = this.f16172G) == null) {
            return;
        }
        int size = aVar.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i12 = 0; i12 < size; i12++) {
            arrayList3.add((View) this.f16192p.f16251d.remove((String) this.f16172G.f(i12)));
        }
        for (int i13 = 0; i13 < size; i13++) {
            View view2 = (View) arrayList3.get(i13);
            if (view2 != null) {
                this.f16192p.f16251d.put((String) this.f16172G.j(i13), view2);
            }
        }
    }

    public void n0(AbstractC1259g abstractC1259g) {
        if (abstractC1259g == null) {
            this.f16173H = f16164U;
        } else {
            this.f16173H = abstractC1259g;
        }
    }

    void o(boolean z10) {
        if (z10) {
            this.f16192p.f16248a.clear();
            this.f16192p.f16249b.clear();
            this.f16192p.f16250c.a();
        } else {
            this.f16193q.f16248a.clear();
            this.f16193q.f16249b.clear();
            this.f16193q.f16250c.a();
        }
    }

    public void o0(u uVar) {
    }

    @Override // 
    /* JADX INFO: renamed from: p */
    public AbstractC1263k clone() {
        try {
            AbstractC1263k abstractC1263k = (AbstractC1263k) super.clone();
            abstractC1263k.f16170E = new ArrayList();
            abstractC1263k.f16192p = new z();
            abstractC1263k.f16193q = new z();
            abstractC1263k.f16196t = null;
            abstractC1263k.f16197u = null;
            abstractC1263k.f16175Q = null;
            abstractC1263k.f16168C = this;
            abstractC1263k.f16169D = null;
            return abstractC1263k;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public AbstractC1263k p0(long j10) {
        this.f16178b = j10;
        return this;
    }

    public Animator q(ViewGroup viewGroup, y yVar, y yVar2) {
        return null;
    }

    protected void q0() {
        if (this.f16202z == 0) {
            X(i.f16222a, false);
            this.f16167B = false;
        }
        this.f16202z++;
    }

    void r(ViewGroup viewGroup, z zVar, z zVar2, ArrayList arrayList, ArrayList arrayList2) {
        View view;
        y yVar;
        Object obj;
        Animator animator;
        AbstractC1263k abstractC1263k = this;
        p242s.a aVarC = C();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        boolean z10 = abstractC1263k.B().f16175Q != null;
        for (int i10 = 0; i10 < size; i10++) {
            y yVar2 = (y) arrayList.get(i10);
            y yVar3 = (y) arrayList2.get(i10);
            if (yVar2 != null && !yVar2.f16247c.contains(abstractC1263k)) {
                yVar2 = null;
            }
            if (yVar3 != null && !yVar3.f16247c.contains(abstractC1263k)) {
                yVar3 = null;
            }
            if ((yVar2 != null || yVar3 != null) && (yVar2 == null || yVar3 == null || abstractC1263k.N(yVar2, yVar3))) {
                Animator animatorQ = abstractC1263k.q(viewGroup, yVar2, yVar3);
                if (animatorQ != null) {
                    if (yVar3 != null) {
                        view = yVar3.f16246b;
                        String[] strArrJ = abstractC1263k.J();
                        if (strArrJ != null && strArrJ.length > 0) {
                            yVar = new y(view);
                            y yVar4 = (y) zVar2.f16248a.get(view);
                            if (yVar4 != null) {
                                int i11 = 0;
                                while (i11 < strArrJ.length) {
                                    Map map = yVar.f16245a;
                                    String[] strArr = strArrJ;
                                    String str = strArr[i11];
                                    map.put(str, yVar4.f16245a.get(str));
                                    i11++;
                                    strArrJ = strArr;
                                    animatorQ = animatorQ;
                                }
                            }
                            Animator animator2 = animatorQ;
                            int size2 = aVarC.size();
                            int i12 = 0;
                            while (true) {
                                if (i12 >= size2) {
                                    animator = animator2;
                                    break;
                                }
                                d dVar = (d) aVarC.get((Animator) aVarC.f(i12));
                                if (dVar.f16208c != null && dVar.f16206a == view && dVar.f16207b.equals(y()) && dVar.f16208c.equals(yVar)) {
                                    animator = null;
                                    break;
                                }
                                i12++;
                            }
                        } else {
                            animator = animatorQ;
                            yVar = null;
                        }
                        animatorQ = animator;
                    } else {
                        view = yVar2.f16246b;
                        yVar = null;
                    }
                    View view2 = view;
                    if (animatorQ != null) {
                        Animator animator3 = animatorQ;
                        abstractC1263k = this;
                        d dVar2 = new d(view2, y(), abstractC1263k, viewGroup.getWindowId(), yVar, animator3);
                        if (z10) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.play(animator3);
                            obj = animatorSet;
                        } else {
                            obj = animator3;
                        }
                        aVarC.put(obj, dVar2);
                        abstractC1263k.f16170E.add(obj);
                    } else {
                        abstractC1263k = this;
                    }
                }
            }
        }
        if (sparseIntArray.size() != 0) {
            for (int i13 = 0; i13 < sparseIntArray.size(); i13++) {
                d dVar3 = (d) aVarC.get((Animator) abstractC1263k.f16170E.get(sparseIntArray.keyAt(i13)));
                dVar3.f16211f.setStartDelay((((long) sparseIntArray.valueAt(i13)) - Long.MAX_VALUE) + dVar3.f16211f.getStartDelay());
            }
        }
    }

    String r0(String str) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(getClass().getSimpleName());
        sb2.append("@");
        sb2.append(Integer.toHexString(hashCode()));
        sb2.append(": ");
        if (this.f16179c != -1) {
            sb2.append("dur(");
            sb2.append(this.f16179c);
            sb2.append(") ");
        }
        if (this.f16178b != -1) {
            sb2.append("dly(");
            sb2.append(this.f16178b);
            sb2.append(") ");
        }
        if (this.f16180d != null) {
            sb2.append("interp(");
            sb2.append(this.f16180d);
            sb2.append(") ");
        }
        if (this.f16181e.size() > 0 || this.f16182f.size() > 0) {
            sb2.append("tgts(");
            if (this.f16181e.size() > 0) {
                for (int i10 = 0; i10 < this.f16181e.size(); i10++) {
                    if (i10 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(this.f16181e.get(i10));
                }
            }
            if (this.f16182f.size() > 0) {
                for (int i11 = 0; i11 < this.f16182f.size(); i11++) {
                    if (i11 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(this.f16182f.get(i11));
                }
            }
            sb2.append(")");
        }
        return sb2.toString();
    }

    v s() {
        g gVar = new g();
        this.f16175Q = gVar;
        c(gVar);
        return this.f16175Q;
    }

    protected void t() {
        int i10 = this.f16202z - 1;
        this.f16202z = i10;
        if (i10 == 0) {
            X(i.f16223b, false);
            for (int i11 = 0; i11 < this.f16192p.f16250c.l(); i11++) {
                View view = (View) this.f16192p.f16250c.m(i11);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i12 = 0; i12 < this.f16193q.f16250c.l(); i12++) {
                View view2 = (View) this.f16193q.f16250c.m(i12);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.f16167B = true;
        }
    }

    public String toString() {
        return r0("");
    }

    public long u() {
        return this.f16179c;
    }

    public e v() {
        return this.f16171F;
    }

    public TimeInterpolator w() {
        return this.f16180d;
    }

    y x(View view, boolean z10) {
        w wVar = this.f16194r;
        if (wVar != null) {
            return wVar.x(view, z10);
        }
        ArrayList arrayList = z10 ? this.f16196t : this.f16197u;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            }
            y yVar = (y) arrayList.get(i10);
            if (yVar == null) {
                return null;
            }
            if (yVar.f16246b == view) {
                break;
            }
            i10++;
        }
        if (i10 >= 0) {
            return (y) (z10 ? this.f16197u : this.f16196t).get(i10);
        }
        return null;
    }

    public String y() {
        return this.f16177a;
    }

    public AbstractC1259g z() {
        return this.f16173H;
    }
}
