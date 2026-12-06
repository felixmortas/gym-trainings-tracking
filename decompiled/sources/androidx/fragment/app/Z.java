package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.activity.C1057b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public abstract class Z {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f13858g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewGroup f13859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f13860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f13861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f13862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f13863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f13864f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Z a(ViewGroup container, I fragmentManager) {
            kotlin.jvm.internal.q.g(container, "container");
            kotlin.jvm.internal.q.g(fragmentManager, "fragmentManager");
            a0 a0VarF0 = fragmentManager.F0();
            kotlin.jvm.internal.q.f(a0VarF0, "fragmentManager.specialEffectsControllerFactory");
            return b(container, a0VarF0);
        }

        public final Z b(ViewGroup container, a0 factory) {
            kotlin.jvm.internal.q.g(container, "container");
            kotlin.jvm.internal.q.g(factory, "factory");
            Object tag = container.getTag(p057e0.b.f27543b);
            if (tag instanceof Z) {
                return (Z) tag;
            }
            Z zA = factory.a(container);
            kotlin.jvm.internal.q.f(zA, "factory.createController(container)");
            container.setTag(p057e0.b.f27543b, zA);
            return zA;
        }

        private a() {
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f13865a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f13866b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f13867c;

        public final void a(ViewGroup container) {
            kotlin.jvm.internal.q.g(container, "container");
            if (!this.f13867c) {
                c(container);
            }
            this.f13867c = true;
        }

        public boolean b() {
            return this.f13865a;
        }

        public abstract void c(ViewGroup viewGroup);

        public abstract void d(ViewGroup viewGroup);

        public void e(C1057b backEvent, ViewGroup container) {
            kotlin.jvm.internal.q.g(backEvent, "backEvent");
            kotlin.jvm.internal.q.g(container, "container");
        }

        public void f(ViewGroup container) {
            kotlin.jvm.internal.q.g(container, "container");
        }

        public final void g(ViewGroup container) {
            kotlin.jvm.internal.q.g(container, "container");
            if (!this.f13866b) {
                f(container);
            }
            this.f13866b = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c extends d {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final O f13868l;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(d.b finalState, d.a lifecycleImpact, O fragmentStateManager) {
            kotlin.jvm.internal.q.g(finalState, "finalState");
            kotlin.jvm.internal.q.g(lifecycleImpact, "lifecycleImpact");
            kotlin.jvm.internal.q.g(fragmentStateManager, "fragmentStateManager");
            Fragment fragmentK = fragmentStateManager.k();
            kotlin.jvm.internal.q.f(fragmentK, "fragmentStateManager.fragment");
            super(finalState, lifecycleImpact, fragmentK);
            this.f13868l = fragmentStateManager;
        }

        @Override // androidx.fragment.app.Z.d
        public void d() {
            super.d();
            h().mTransitioning = false;
            this.f13868l.m();
        }

        @Override // androidx.fragment.app.Z.d
        public void p() {
            if (n()) {
                return;
            }
            super.p();
            if (i() != d.a.ADDING) {
                if (i() == d.a.REMOVING) {
                    Fragment fragmentK = this.f13868l.k();
                    kotlin.jvm.internal.q.f(fragmentK, "fragmentStateManager.fragment");
                    View viewRequireView = fragmentK.requireView();
                    kotlin.jvm.internal.q.f(viewRequireView, "fragment.requireView()");
                    if (I.N0(2)) {
                        Log.v("FragmentManager", "Clearing focus " + viewRequireView.findFocus() + " on view " + viewRequireView + " for Fragment " + fragmentK);
                    }
                    viewRequireView.clearFocus();
                    return;
                }
                return;
            }
            Fragment fragmentK2 = this.f13868l.k();
            kotlin.jvm.internal.q.f(fragmentK2, "fragmentStateManager.fragment");
            View viewFindFocus = fragmentK2.mView.findFocus();
            if (viewFindFocus != null) {
                fragmentK2.setFocusedView(viewFindFocus);
                if (I.N0(2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + fragmentK2);
                }
            }
            View viewRequireView2 = h().requireView();
            kotlin.jvm.internal.q.f(viewRequireView2, "this.fragment.requireView()");
            if (viewRequireView2.getParent() == null) {
                this.f13868l.b();
                viewRequireView2.setAlpha(0.0f);
            }
            if (viewRequireView2.getAlpha() == 0.0f && viewRequireView2.getVisibility() == 0) {
                viewRequireView2.setVisibility(4);
            }
            viewRequireView2.setAlpha(fragmentK2.getPostOnViewCreatedAlpha());
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private b f13869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private a f13870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Fragment f13871c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f13872d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f13873e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f13874f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f13875g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f13876h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f13877i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final List f13878j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final List f13879k;

        public enum a {
            NONE,
            ADDING,
            REMOVING
        }

        public enum b {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;


            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f13884a = new a(null);

            public static final class a {
                public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final b a(View view) {
                    kotlin.jvm.internal.q.g(view, "<this>");
                    return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? b.INVISIBLE : b(view.getVisibility());
                }

                public final b b(int i10) {
                    if (i10 == 0) {
                        return b.VISIBLE;
                    }
                    if (i10 == 4) {
                        return b.INVISIBLE;
                    }
                    if (i10 == 8) {
                        return b.GONE;
                    }
                    throw new IllegalArgumentException("Unknown visibility " + i10);
                }

                private a() {
                }
            }

            /* JADX INFO: renamed from: androidx.fragment.app.Z$d$b$b, reason: collision with other inner class name */
            public /* synthetic */ class C0255b {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f13890a;

                static {
                    int[] iArr = new int[b.values().length];
                    try {
                        iArr[b.REMOVED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[b.VISIBLE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[b.GONE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[b.INVISIBLE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f13890a = iArr;
                }
            }

            public static final b c(int i10) {
                return f13884a.b(i10);
            }

            public final void b(View view, ViewGroup container) {
                kotlin.jvm.internal.q.g(view, "view");
                kotlin.jvm.internal.q.g(container, "container");
                int i10 = C0255b.f13890a[ordinal()];
                if (i10 == 1) {
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        if (I.N0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i10 == 2) {
                    if (I.N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    ViewParent parent2 = view.getParent();
                    if ((parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null) == null) {
                        if (I.N0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Adding view " + view + " to Container " + container);
                        }
                        container.addView(view);
                    }
                    view.setVisibility(0);
                    return;
                }
                if (i10 == 3) {
                    if (I.N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    view.setVisibility(8);
                    return;
                }
                if (i10 != 4) {
                    return;
                }
                if (I.N0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                }
                view.setVisibility(4);
            }
        }

        public /* synthetic */ class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f13891a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.ADDING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.REMOVING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f13891a = iArr;
            }
        }

        public d(b finalState, a lifecycleImpact, Fragment fragment) {
            kotlin.jvm.internal.q.g(finalState, "finalState");
            kotlin.jvm.internal.q.g(lifecycleImpact, "lifecycleImpact");
            kotlin.jvm.internal.q.g(fragment, "fragment");
            this.f13869a = finalState;
            this.f13870b = lifecycleImpact;
            this.f13871c = fragment;
            this.f13872d = new ArrayList();
            this.f13877i = true;
            ArrayList arrayList = new ArrayList();
            this.f13878j = arrayList;
            this.f13879k = arrayList;
        }

        public final void a(Runnable listener) {
            kotlin.jvm.internal.q.g(listener, "listener");
            this.f13872d.add(listener);
        }

        public final void b(b effect) {
            kotlin.jvm.internal.q.g(effect, "effect");
            this.f13878j.add(effect);
        }

        public final void c(ViewGroup container) {
            kotlin.jvm.internal.q.g(container, "container");
            this.f13876h = false;
            if (this.f13873e) {
                return;
            }
            this.f13873e = true;
            if (this.f13878j.isEmpty()) {
                d();
                return;
            }
            Iterator it = AbstractC2399p.F0(this.f13879k).iterator();
            while (it.hasNext()) {
                ((b) it.next()).a(container);
            }
        }

        public void d() {
            this.f13876h = false;
            if (this.f13874f) {
                return;
            }
            if (I.N0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f13874f = true;
            Iterator it = this.f13872d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        public final void e(b effect) {
            kotlin.jvm.internal.q.g(effect, "effect");
            if (this.f13878j.remove(effect) && this.f13878j.isEmpty()) {
                d();
            }
        }

        public final List f() {
            return this.f13879k;
        }

        public final b g() {
            return this.f13869a;
        }

        public final Fragment h() {
            return this.f13871c;
        }

        public final a i() {
            return this.f13870b;
        }

        public final boolean j() {
            return this.f13877i;
        }

        public final boolean k() {
            return this.f13873e;
        }

        public final boolean l() {
            return this.f13874f;
        }

        public final boolean m() {
            return this.f13875g;
        }

        public final boolean n() {
            return this.f13876h;
        }

        public final void o(b finalState, a lifecycleImpact) {
            kotlin.jvm.internal.q.g(finalState, "finalState");
            kotlin.jvm.internal.q.g(lifecycleImpact, "lifecycleImpact");
            int i10 = c.f13891a[lifecycleImpact.ordinal()];
            if (i10 == 1) {
                if (this.f13869a == b.REMOVED) {
                    if (I.N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f13871c + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f13870b + " to ADDING.");
                    }
                    this.f13869a = b.VISIBLE;
                    this.f13870b = a.ADDING;
                    this.f13877i = true;
                    return;
                }
                return;
            }
            if (i10 == 2) {
                if (I.N0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f13871c + " mFinalState = " + this.f13869a + " -> REMOVED. mLifecycleImpact  = " + this.f13870b + " to REMOVING.");
                }
                this.f13869a = b.REMOVED;
                this.f13870b = a.REMOVING;
                this.f13877i = true;
                return;
            }
            if (i10 == 3 && this.f13869a != b.REMOVED) {
                if (I.N0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f13871c + " mFinalState = " + this.f13869a + " -> " + finalState + com.amazon.a.a.o.c.a.b.f17916a);
                }
                this.f13869a = finalState;
            }
        }

        public void p() {
            this.f13876h = true;
        }

        public final void q(boolean z10) {
            this.f13877i = z10;
        }

        public final void r(boolean z10) {
            this.f13875g = z10;
        }

        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {finalState = " + this.f13869a + " lifecycleImpact = " + this.f13870b + " fragment = " + this.f13871c + '}';
        }
    }

    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13892a;

        static {
            int[] iArr = new int[d.a.values().length];
            try {
                iArr[d.a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f13892a = iArr;
        }
    }

    public Z(ViewGroup container) {
        kotlin.jvm.internal.q.g(container, "container");
        this.f13859a = container;
        this.f13860b = new ArrayList();
        this.f13861c = new ArrayList();
    }

    private final void B(List list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((d) list.get(i10)).p();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC2399p.y(arrayList, ((d) it.next()).f());
        }
        List listF0 = AbstractC2399p.F0(AbstractC2399p.J0(arrayList));
        int size2 = listF0.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ((b) listF0.get(i11)).g(this.f13859a);
        }
    }

    private final void C() {
        for (d dVar : this.f13860b) {
            if (dVar.i() == d.a.ADDING) {
                View viewRequireView = dVar.h().requireView();
                kotlin.jvm.internal.q.f(viewRequireView, "fragment.requireView()");
                dVar.o(d.b.f13884a.b(viewRequireView.getVisibility()), d.a.NONE);
            }
        }
    }

    private final void g(d.b bVar, d.a aVar, O o10) {
        synchronized (this.f13860b) {
            try {
                Fragment fragmentK = o10.k();
                kotlin.jvm.internal.q.f(fragmentK, "fragmentStateManager.fragment");
                d dVarO = o(fragmentK);
                if (dVarO == null) {
                    if (o10.k().mTransitioning) {
                        Fragment fragmentK2 = o10.k();
                        kotlin.jvm.internal.q.f(fragmentK2, "fragmentStateManager.fragment");
                        dVarO = p(fragmentK2);
                    } else {
                        dVarO = null;
                    }
                }
                if (dVarO != null) {
                    dVarO.o(bVar, aVar);
                    return;
                }
                final c cVar = new c(bVar, aVar, o10);
                this.f13860b.add(cVar);
                cVar.a(new Runnable() { // from class: androidx.fragment.app.X
                    @Override // java.lang.Runnable
                    public final void run() {
                        Z.h(this.f13854a, cVar);
                    }
                });
                cVar.a(new Runnable() { // from class: androidx.fragment.app.Y
                    @Override // java.lang.Runnable
                    public final void run() {
                        Z.i(this.f13856a, cVar);
                    }
                });
                p293vb.H h10 = p293vb.H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(Z this$0, c operation) {
        kotlin.jvm.internal.q.g(this$0, "this$0");
        kotlin.jvm.internal.q.g(operation, "$operation");
        if (this$0.f13860b.contains(operation)) {
            d.b bVarG = operation.g();
            View view = operation.h().mView;
            kotlin.jvm.internal.q.f(view, "operation.fragment.mView");
            bVarG.b(view, this$0.f13859a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(Z this$0, c operation) {
        kotlin.jvm.internal.q.g(this$0, "this$0");
        kotlin.jvm.internal.q.g(operation, "$operation");
        this$0.f13860b.remove(operation);
        this$0.f13861c.remove(operation);
    }

    private final d o(Fragment fragment) {
        Object next;
        Iterator it = this.f13860b.iterator();
        while (it.hasNext()) {
            next = it.next();
            d dVar = (d) next;
            if (kotlin.jvm.internal.q.b(dVar.h(), fragment) && !dVar.k()) {
                return (d) next;
            }
        }
        next = null;
        return (d) next;
    }

    private final d p(Fragment fragment) {
        Object next;
        Iterator it = this.f13861c.iterator();
        while (it.hasNext()) {
            next = it.next();
            d dVar = (d) next;
            if (kotlin.jvm.internal.q.b(dVar.h(), fragment) && !dVar.k()) {
                return (d) next;
            }
        }
        next = null;
        return (d) next;
    }

    public static final Z u(ViewGroup viewGroup, I i10) {
        return f13858g.a(viewGroup, i10);
    }

    public static final Z v(ViewGroup viewGroup, a0 a0Var) {
        return f13858g.b(viewGroup, a0Var);
    }

    private final boolean w(List list) {
        boolean z10;
        Iterator it = list.iterator();
        loop0: while (true) {
            z10 = true;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                d dVar = (d) it.next();
                if (!dVar.f().isEmpty()) {
                    List listF = dVar.f();
                    if (listF != null && listF.isEmpty()) {
                        break;
                    }
                    Iterator it2 = listF.iterator();
                    do {
                        if (!it2.hasNext()) {
                            break;
                        }
                    } while (((b) it2.next()).b());
                }
                z10 = false;
            }
        }
        if (z10) {
            ArrayList arrayList = new ArrayList();
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                AbstractC2399p.y(arrayList, ((d) it3.next()).f());
            }
            if (!arrayList.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    private final boolean x(List list) {
        Iterator it = list.iterator();
        boolean z10 = true;
        while (it.hasNext()) {
            if (!((d) it.next()).h().mTransitioning) {
                z10 = false;
            }
        }
        return z10;
    }

    public final void A(C1057b backEvent) {
        kotlin.jvm.internal.q.g(backEvent, "backEvent");
        if (I.N0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + backEvent.a());
        }
        List list = this.f13861c;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC2399p.y(arrayList, ((d) it.next()).f());
        }
        List listF0 = AbstractC2399p.F0(AbstractC2399p.J0(arrayList));
        int size = listF0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((b) listF0.get(i10)).e(backEvent, this.f13859a);
        }
    }

    public final void D(boolean z10) {
        this.f13863e = z10;
    }

    public final void c(d operation) {
        kotlin.jvm.internal.q.g(operation, "operation");
        if (operation.j()) {
            d.b bVarG = operation.g();
            View viewRequireView = operation.h().requireView();
            kotlin.jvm.internal.q.f(viewRequireView, "operation.fragment.requireView()");
            bVarG.b(viewRequireView, this.f13859a);
            operation.q(false);
        }
    }

    public abstract void d(List list, boolean z10);

    public void e(List operations) {
        kotlin.jvm.internal.q.g(operations, "operations");
        ArrayList arrayList = new ArrayList();
        Iterator it = operations.iterator();
        while (it.hasNext()) {
            AbstractC2399p.y(arrayList, ((d) it.next()).f());
        }
        List listF0 = AbstractC2399p.F0(AbstractC2399p.J0(arrayList));
        int size = listF0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((b) listF0.get(i10)).d(this.f13859a);
        }
        int size2 = operations.size();
        for (int i11 = 0; i11 < size2; i11++) {
            c((d) operations.get(i11));
        }
        List listF1 = AbstractC2399p.F0(operations);
        int size3 = listF1.size();
        for (int i12 = 0; i12 < size3; i12++) {
            d dVar = (d) listF1.get(i12);
            if (dVar.f().isEmpty()) {
                dVar.d();
            }
        }
    }

    public final void f() {
        if (I.N0(3)) {
            Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
        }
        B(this.f13861c);
        e(this.f13861c);
    }

    public final void j(d.b finalState, O fragmentStateManager) {
        kotlin.jvm.internal.q.g(finalState, "finalState");
        kotlin.jvm.internal.q.g(fragmentStateManager, "fragmentStateManager");
        if (I.N0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + fragmentStateManager.k());
        }
        g(finalState, d.a.ADDING, fragmentStateManager);
    }

    public final void k(O fragmentStateManager) {
        kotlin.jvm.internal.q.g(fragmentStateManager, "fragmentStateManager");
        if (I.N0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + fragmentStateManager.k());
        }
        g(d.b.GONE, d.a.NONE, fragmentStateManager);
    }

    public final void l(O fragmentStateManager) {
        kotlin.jvm.internal.q.g(fragmentStateManager, "fragmentStateManager");
        if (I.N0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + fragmentStateManager.k());
        }
        g(d.b.REMOVED, d.a.REMOVING, fragmentStateManager);
    }

    public final void m(O fragmentStateManager) {
        kotlin.jvm.internal.q.g(fragmentStateManager, "fragmentStateManager");
        if (I.N0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + fragmentStateManager.k());
        }
        g(d.b.VISIBLE, d.a.NONE, fragmentStateManager);
    }

    public final void n() {
        if (this.f13864f) {
            return;
        }
        if (!this.f13859a.isAttachedToWindow()) {
            q();
            this.f13863e = false;
            return;
        }
        synchronized (this.f13860b) {
            try {
                List<d> listH0 = AbstractC2399p.H0(this.f13861c);
                this.f13861c.clear();
                for (d dVar : listH0) {
                    dVar.r(!this.f13860b.isEmpty() && dVar.h().mTransitioning);
                }
                for (d dVar2 : listH0) {
                    if (this.f13862d) {
                        if (I.N0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Completing non-seekable operation " + dVar2);
                        }
                        dVar2.d();
                    } else {
                        if (I.N0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + dVar2);
                        }
                        dVar2.c(this.f13859a);
                    }
                    this.f13862d = false;
                    if (!dVar2.l()) {
                        this.f13861c.add(dVar2);
                    }
                }
                if (!this.f13860b.isEmpty()) {
                    C();
                    List listH1 = AbstractC2399p.H0(this.f13860b);
                    if (listH1.isEmpty()) {
                        return;
                    }
                    this.f13860b.clear();
                    this.f13861c.addAll(listH1);
                    if (I.N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    d(listH1, this.f13863e);
                    boolean zW = w(listH1);
                    boolean zX = x(listH1);
                    this.f13862d = zX && !zW;
                    if (I.N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Operation seekable = " + zW + " \ntransition = " + zX);
                    }
                    if (!zX) {
                        B(listH1);
                        e(listH1);
                    } else if (zW) {
                        B(listH1);
                        int size = listH1.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            c((d) listH1.get(i10));
                        }
                    }
                    this.f13863e = false;
                    if (I.N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
                p293vb.H h10 = p293vb.H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void q() {
        if (I.N0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean zIsAttachedToWindow = this.f13859a.isAttachedToWindow();
        synchronized (this.f13860b) {
            try {
                C();
                B(this.f13860b);
                List<d> listH0 = AbstractC2399p.H0(this.f13861c);
                Iterator it = listH0.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).r(false);
                }
                for (d dVar : listH0) {
                    if (I.N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.f13859a + " is not attached to window. ") + "Cancelling running operation " + dVar);
                    }
                    dVar.c(this.f13859a);
                }
                List<d> listH1 = AbstractC2399p.H0(this.f13860b);
                Iterator it2 = listH1.iterator();
                while (it2.hasNext()) {
                    ((d) it2.next()).r(false);
                }
                for (d dVar2 : listH1) {
                    if (I.N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.f13859a + " is not attached to window. ") + "Cancelling pending operation " + dVar2);
                    }
                    dVar2.c(this.f13859a);
                }
                p293vb.H h10 = p293vb.H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void r() {
        if (this.f13864f) {
            if (I.N0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
            }
            this.f13864f = false;
            n();
        }
    }

    public final d.a s(O fragmentStateManager) {
        kotlin.jvm.internal.q.g(fragmentStateManager, "fragmentStateManager");
        Fragment fragmentK = fragmentStateManager.k();
        kotlin.jvm.internal.q.f(fragmentK, "fragmentStateManager.fragment");
        d dVarO = o(fragmentK);
        d.a aVarI = dVarO != null ? dVarO.i() : null;
        d dVarP = p(fragmentK);
        d.a aVarI2 = dVarP != null ? dVarP.i() : null;
        int i10 = aVarI == null ? -1 : e.f13892a[aVarI.ordinal()];
        return (i10 == -1 || i10 == 1) ? aVarI2 : aVarI;
    }

    public final ViewGroup t() {
        return this.f13859a;
    }

    public final boolean y() {
        return !this.f13860b.isEmpty();
    }

    public final void z() {
        Object objPrevious;
        synchronized (this.f13860b) {
            try {
                C();
                List list = this.f13860b;
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    d dVar = (d) objPrevious;
                    d.b.a aVar = d.b.f13884a;
                    View view = dVar.h().mView;
                    kotlin.jvm.internal.q.f(view, "operation.fragment.mView");
                    d.b bVarA = aVar.a(view);
                    d.b bVarG = dVar.g();
                    d.b bVar = d.b.VISIBLE;
                    if (bVarG == bVar && bVarA != bVar) {
                        break;
                    }
                }
                d dVar2 = (d) objPrevious;
                Fragment fragmentH = dVar2 != null ? dVar2.h() : null;
                this.f13864f = fragmentH != null ? fragmentH.isPostponed() : false;
                p293vb.H h10 = p293vb.H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
