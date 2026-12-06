package androidx.transition;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.U;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: androidx.transition.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1257e extends U {

    /* JADX INFO: renamed from: androidx.transition.e$a */
    class a extends AbstractC1263k.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f16141a;

        a(Rect rect) {
            this.f16141a = rect;
        }
    }

    /* JADX INFO: renamed from: androidx.transition.e$b */
    class b implements AbstractC1263k.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f16143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f16144b;

        b(View view, ArrayList arrayList) {
            this.f16143a = view;
            this.f16144b = arrayList;
        }

        @Override // androidx.transition.AbstractC1263k.h
        public void d(AbstractC1263k abstractC1263k) {
        }

        @Override // androidx.transition.AbstractC1263k.h
        public void f(AbstractC1263k abstractC1263k) {
            abstractC1263k.d0(this);
            abstractC1263k.c(this);
        }

        @Override // androidx.transition.AbstractC1263k.h
        public void g(AbstractC1263k abstractC1263k) {
        }

        @Override // androidx.transition.AbstractC1263k.h
        public void j(AbstractC1263k abstractC1263k) {
            abstractC1263k.d0(this);
            this.f16143a.setVisibility(8);
            int size = this.f16144b.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((View) this.f16144b.get(i10)).setVisibility(0);
            }
        }

        @Override // androidx.transition.AbstractC1263k.h
        public void l(AbstractC1263k abstractC1263k) {
        }
    }

    /* JADX INFO: renamed from: androidx.transition.e$c */
    class c extends s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f16146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f16147b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f16148c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ArrayList f16149d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Object f16150e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ArrayList f16151f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f16146a = obj;
            this.f16147b = arrayList;
            this.f16148c = obj2;
            this.f16149d = arrayList2;
            this.f16150e = obj3;
            this.f16151f = arrayList3;
        }

        @Override // androidx.transition.s, androidx.transition.AbstractC1263k.h
        public void f(AbstractC1263k abstractC1263k) {
            Object obj = this.f16146a;
            if (obj != null) {
                C1257e.this.E(obj, this.f16147b, null);
            }
            Object obj2 = this.f16148c;
            if (obj2 != null) {
                C1257e.this.E(obj2, this.f16149d, null);
            }
            Object obj3 = this.f16150e;
            if (obj3 != null) {
                C1257e.this.E(obj3, this.f16151f, null);
            }
        }

        @Override // androidx.transition.s, androidx.transition.AbstractC1263k.h
        public void j(AbstractC1263k abstractC1263k) {
            abstractC1263k.d0(this);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.e$d */
    class d implements AbstractC1263k.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f16153a;

        d(Runnable runnable) {
            this.f16153a = runnable;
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
            this.f16153a.run();
        }

        @Override // androidx.transition.AbstractC1263k.h
        public void l(AbstractC1263k abstractC1263k) {
        }
    }

    /* JADX INFO: renamed from: androidx.transition.e$e, reason: collision with other inner class name */
    class C0283e extends AbstractC1263k.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f16155a;

        C0283e(Rect rect) {
            this.f16155a = rect;
        }
    }

    public static /* synthetic */ void C(Runnable runnable, AbstractC1263k abstractC1263k, Runnable runnable2) {
        if (runnable != null) {
            runnable.run();
        } else {
            abstractC1263k.cancel();
            runnable2.run();
        }
    }

    private static boolean D(AbstractC1263k abstractC1263k) {
        return (U.l(abstractC1263k.E()) && U.l(abstractC1263k.F()) && U.l(abstractC1263k.G())) ? false : true;
    }

    @Override // androidx.fragment.app.U
    public void A(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        w wVar = (w) obj;
        if (wVar != null) {
            wVar.H().clear();
            wVar.H().addAll(arrayList2);
            E(wVar, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.U
    public Object B(Object obj) {
        if (obj == null) {
            return null;
        }
        w wVar = new w();
        wVar.u0((AbstractC1263k) obj);
        return wVar;
    }

    public void E(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        AbstractC1263k abstractC1263k = (AbstractC1263k) obj;
        int i10 = 0;
        if (abstractC1263k instanceof w) {
            w wVar = (w) abstractC1263k;
            int iX0 = wVar.x0();
            while (i10 < iX0) {
                E(wVar.w0(i10), arrayList, arrayList2);
                i10++;
            }
            return;
        }
        if (D(abstractC1263k)) {
            return;
        }
        List listH = abstractC1263k.H();
        if (listH.size() == arrayList.size() && listH.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i10 < size) {
                abstractC1263k.e((View) arrayList2.get(i10));
                i10++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                abstractC1263k.e0((View) arrayList.get(size2));
            }
        }
    }

    @Override // androidx.fragment.app.U
    public void a(Object obj, View view) {
        if (obj != null) {
            ((AbstractC1263k) obj).e(view);
        }
    }

    @Override // androidx.fragment.app.U
    public void b(Object obj, ArrayList arrayList) {
        AbstractC1263k abstractC1263k = (AbstractC1263k) obj;
        if (abstractC1263k == null) {
            return;
        }
        int i10 = 0;
        if (abstractC1263k instanceof w) {
            w wVar = (w) abstractC1263k;
            int iX0 = wVar.x0();
            while (i10 < iX0) {
                b(wVar.w0(i10), arrayList);
                i10++;
            }
            return;
        }
        if (D(abstractC1263k) || !U.l(abstractC1263k.H())) {
            return;
        }
        int size = arrayList.size();
        while (i10 < size) {
            abstractC1263k.e((View) arrayList.get(i10));
            i10++;
        }
    }

    @Override // androidx.fragment.app.U
    public void c(Object obj) {
        ((v) obj).c();
    }

    @Override // androidx.fragment.app.U
    public void d(Object obj, Runnable runnable) {
        ((v) obj).k(runnable);
    }

    @Override // androidx.fragment.app.U
    public void e(ViewGroup viewGroup, Object obj) {
        t.a(viewGroup, (AbstractC1263k) obj);
    }

    @Override // androidx.fragment.app.U
    public boolean g(Object obj) {
        return obj instanceof AbstractC1263k;
    }

    @Override // androidx.fragment.app.U
    public Object h(Object obj) {
        if (obj != null) {
            return ((AbstractC1263k) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.U
    public Object j(ViewGroup viewGroup, Object obj) {
        return t.b(viewGroup, (AbstractC1263k) obj);
    }

    @Override // androidx.fragment.app.U
    public boolean m() {
        return true;
    }

    @Override // androidx.fragment.app.U
    public boolean n(Object obj) {
        boolean zM = ((AbstractC1263k) obj).M();
        if (!zM) {
            Log.v("FragmentManager", "Predictive back not available for AndroidX Transition " + obj + ". Please enable seeking support for the designated transition by overriding isSeekingSupported().");
        }
        return zM;
    }

    @Override // androidx.fragment.app.U
    public Object o(Object obj, Object obj2, Object obj3) {
        AbstractC1263k abstractC1263kD0 = (AbstractC1263k) obj;
        AbstractC1263k abstractC1263k = (AbstractC1263k) obj2;
        AbstractC1263k abstractC1263k2 = (AbstractC1263k) obj3;
        if (abstractC1263kD0 != null && abstractC1263k != null) {
            abstractC1263kD0 = new w().u0(abstractC1263kD0).u0(abstractC1263k).D0(1);
        } else if (abstractC1263kD0 == null) {
            abstractC1263kD0 = abstractC1263k != null ? abstractC1263k : null;
        }
        if (abstractC1263k2 == null) {
            return abstractC1263kD0;
        }
        w wVar = new w();
        if (abstractC1263kD0 != null) {
            wVar.u0(abstractC1263kD0);
        }
        wVar.u0(abstractC1263k2);
        return wVar;
    }

    @Override // androidx.fragment.app.U
    public Object p(Object obj, Object obj2, Object obj3) {
        w wVar = new w();
        if (obj != null) {
            wVar.u0((AbstractC1263k) obj);
        }
        if (obj2 != null) {
            wVar.u0((AbstractC1263k) obj2);
        }
        if (obj3 != null) {
            wVar.u0((AbstractC1263k) obj3);
        }
        return wVar;
    }

    @Override // androidx.fragment.app.U
    public void r(Object obj, View view, ArrayList arrayList) {
        ((AbstractC1263k) obj).c(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.U
    public void s(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3) {
        ((AbstractC1263k) obj).c(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.U
    public void t(Object obj, float f10) {
        v vVar = (v) obj;
        if (vVar.b()) {
            long jE = (long) (f10 * vVar.e());
            if (jE == 0) {
                jE = 1;
            }
            if (jE == vVar.e()) {
                jE = vVar.e() - 1;
            }
            vVar.h(jE);
        }
    }

    @Override // androidx.fragment.app.U
    public void u(Object obj, Rect rect) {
        if (obj != null) {
            ((AbstractC1263k) obj).l0(new C0283e(rect));
        }
    }

    @Override // androidx.fragment.app.U
    public void v(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            k(view, rect);
            ((AbstractC1263k) obj).l0(new a(rect));
        }
    }

    @Override // androidx.fragment.app.U
    public void w(Fragment fragment, Object obj, I.e eVar, Runnable runnable) {
        x(fragment, obj, eVar, null, runnable);
    }

    @Override // androidx.fragment.app.U
    public void x(Fragment fragment, Object obj, I.e eVar, final Runnable runnable, final Runnable runnable2) {
        final AbstractC1263k abstractC1263k = (AbstractC1263k) obj;
        eVar.c(new I.e.a() { // from class: androidx.transition.d
            @Override // I.e.a
            public final void a() {
                C1257e.C(runnable, abstractC1263k, runnable2);
            }
        });
        abstractC1263k.c(new d(runnable2));
    }

    @Override // androidx.fragment.app.U
    public void z(Object obj, View view, ArrayList arrayList) {
        w wVar = (w) obj;
        List listH = wVar.H();
        listH.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            U.f(listH, (View) arrayList.get(i10));
        }
        listH.add(view);
        arrayList.add(view);
        b(wVar, arrayList);
    }
}
