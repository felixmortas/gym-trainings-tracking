package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.view.AbstractC1099b0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c extends m {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static TimeInterpolator f15849s;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList f15850h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList f15851i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList f15852j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ArrayList f15853k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    ArrayList f15854l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    ArrayList f15855m = new ArrayList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    ArrayList f15856n = new ArrayList();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ArrayList f15857o = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ArrayList f15858p = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ArrayList f15859q = new ArrayList();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    ArrayList f15860r = new ArrayList();

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f15861a;

        a(ArrayList arrayList) {
            this.f15861a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (j jVar : this.f15861a) {
                c.this.S(jVar.f15895a, jVar.f15896b, jVar.f15897c, jVar.f15898d, jVar.f15899e);
            }
            this.f15861a.clear();
            c.this.f15855m.remove(this.f15861a);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f15863a;

        b(ArrayList arrayList) {
            this.f15863a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f15863a.iterator();
            while (it.hasNext()) {
                c.this.R((i) it.next());
            }
            this.f15863a.clear();
            c.this.f15856n.remove(this.f15863a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.c$c, reason: collision with other inner class name */
    class RunnableC0276c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f15865a;

        RunnableC0276c(ArrayList arrayList) {
            this.f15865a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f15865a.iterator();
            while (it.hasNext()) {
                c.this.Q((RecyclerView.F) it.next());
            }
            this.f15865a.clear();
            c.this.f15854l.remove(this.f15865a);
        }
    }

    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.F f15867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f15868b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f15869c;

        d(RecyclerView.F f10, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f15867a = f10;
            this.f15868b = viewPropertyAnimator;
            this.f15869c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f15868b.setListener(null);
            this.f15869c.setAlpha(1.0f);
            c.this.G(this.f15867a);
            c.this.f15859q.remove(this.f15867a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.H(this.f15867a);
        }
    }

    class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.F f15871a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f15872b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f15873c;

        e(RecyclerView.F f10, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f15871a = f10;
            this.f15872b = view;
            this.f15873c = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f15872b.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f15873c.setListener(null);
            c.this.A(this.f15871a);
            c.this.f15857o.remove(this.f15871a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.B(this.f15871a);
        }
    }

    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.F f15875a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f15876b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f15877c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f15878d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f15879e;

        f(RecyclerView.F f10, int i10, View view, int i11, ViewPropertyAnimator viewPropertyAnimator) {
            this.f15875a = f10;
            this.f15876b = i10;
            this.f15877c = view;
            this.f15878d = i11;
            this.f15879e = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f15876b != 0) {
                this.f15877c.setTranslationX(0.0f);
            }
            if (this.f15878d != 0) {
                this.f15877c.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f15879e.setListener(null);
            c.this.E(this.f15875a);
            c.this.f15858p.remove(this.f15875a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.F(this.f15875a);
        }
    }

    class g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f15881a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f15882b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f15883c;

        g(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f15881a = iVar;
            this.f15882b = viewPropertyAnimator;
            this.f15883c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f15882b.setListener(null);
            this.f15883c.setAlpha(1.0f);
            this.f15883c.setTranslationX(0.0f);
            this.f15883c.setTranslationY(0.0f);
            c.this.C(this.f15881a.f15889a, true);
            c.this.f15860r.remove(this.f15881a.f15889a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.D(this.f15881a.f15889a, true);
        }
    }

    class h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f15885a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f15886b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f15887c;

        h(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f15885a = iVar;
            this.f15886b = viewPropertyAnimator;
            this.f15887c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f15886b.setListener(null);
            this.f15887c.setAlpha(1.0f);
            this.f15887c.setTranslationX(0.0f);
            this.f15887c.setTranslationY(0.0f);
            c.this.C(this.f15885a.f15890b, false);
            c.this.f15860r.remove(this.f15885a.f15890b);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.D(this.f15885a.f15890b, false);
        }
    }

    private static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.F f15895a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15896b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15897c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f15898d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f15899e;

        j(RecyclerView.F f10, int i10, int i11, int i12, int i13) {
            this.f15895a = f10;
            this.f15896b = i10;
            this.f15897c = i11;
            this.f15898d = i12;
            this.f15899e = i13;
        }
    }

    private void T(RecyclerView.F f10) {
        View view = f10.f15688a;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f15859q.add(f10);
        viewPropertyAnimatorAnimate.setDuration(o()).alpha(0.0f).setListener(new d(f10, viewPropertyAnimatorAnimate, view)).start();
    }

    private void W(List list, RecyclerView.F f10) {
        for (int size = list.size() - 1; size >= 0; size--) {
            i iVar = (i) list.get(size);
            if (Y(iVar, f10) && iVar.f15889a == null && iVar.f15890b == null) {
                list.remove(iVar);
            }
        }
    }

    private void X(i iVar) {
        RecyclerView.F f10 = iVar.f15889a;
        if (f10 != null) {
            Y(iVar, f10);
        }
        RecyclerView.F f11 = iVar.f15890b;
        if (f11 != null) {
            Y(iVar, f11);
        }
    }

    private boolean Y(i iVar, RecyclerView.F f10) {
        boolean z10 = false;
        if (iVar.f15890b == f10) {
            iVar.f15890b = null;
        } else {
            if (iVar.f15889a != f10) {
                return false;
            }
            iVar.f15889a = null;
            z10 = true;
        }
        f10.f15688a.setAlpha(1.0f);
        f10.f15688a.setTranslationX(0.0f);
        f10.f15688a.setTranslationY(0.0f);
        C(f10, z10);
        return true;
    }

    private void Z(RecyclerView.F f10) {
        if (f15849s == null) {
            f15849s = new ValueAnimator().getInterpolator();
        }
        f10.f15688a.animate().setInterpolator(f15849s);
        j(f10);
    }

    void Q(RecyclerView.F f10) {
        View view = f10.f15688a;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f15857o.add(f10);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(l()).setListener(new e(f10, view, viewPropertyAnimatorAnimate)).start();
    }

    void R(i iVar) {
        RecyclerView.F f10 = iVar.f15889a;
        View view = f10 == null ? null : f10.f15688a;
        RecyclerView.F f11 = iVar.f15890b;
        View view2 = f11 != null ? f11.f15688a : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(m());
            this.f15860r.add(iVar.f15889a);
            duration.translationX(iVar.f15893e - iVar.f15891c);
            duration.translationY(iVar.f15894f - iVar.f15892d);
            duration.alpha(0.0f).setListener(new g(iVar, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.f15860r.add(iVar.f15890b);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(m()).alpha(1.0f).setListener(new h(iVar, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    void S(RecyclerView.F f10, int i10, int i11, int i12, int i13) {
        View view = f10.f15688a;
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        if (i14 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i15 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f15858p.add(f10);
        viewPropertyAnimatorAnimate.setDuration(n()).setListener(new f(f10, i14, view, i15, viewPropertyAnimatorAnimate)).start();
    }

    void U(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ((RecyclerView.F) list.get(size)).f15688a.animate().cancel();
        }
    }

    void V() {
        if (p()) {
            return;
        }
        i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean g(RecyclerView.F f10, List list) {
        return !list.isEmpty() || super.g(f10, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void j(RecyclerView.F f10) {
        View view = f10.f15688a;
        view.animate().cancel();
        int size = this.f15852j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((j) this.f15852j.get(size)).f15895a == f10) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                E(f10);
                this.f15852j.remove(size);
            }
        }
        W(this.f15853k, f10);
        if (this.f15850h.remove(f10)) {
            view.setAlpha(1.0f);
            G(f10);
        }
        if (this.f15851i.remove(f10)) {
            view.setAlpha(1.0f);
            A(f10);
        }
        for (int size2 = this.f15856n.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList = (ArrayList) this.f15856n.get(size2);
            W(arrayList, f10);
            if (arrayList.isEmpty()) {
                this.f15856n.remove(size2);
            }
        }
        for (int size3 = this.f15855m.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList2 = (ArrayList) this.f15855m.get(size3);
            for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
                if (((j) arrayList2.get(size4)).f15895a == f10) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    E(f10);
                    arrayList2.remove(size4);
                    if (!arrayList2.isEmpty()) {
                        break;
                    }
                    this.f15855m.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = this.f15854l.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList3 = (ArrayList) this.f15854l.get(size5);
            if (arrayList3.remove(f10)) {
                view.setAlpha(1.0f);
                A(f10);
                if (arrayList3.isEmpty()) {
                    this.f15854l.remove(size5);
                }
            }
        }
        this.f15859q.remove(f10);
        this.f15857o.remove(f10);
        this.f15860r.remove(f10);
        this.f15858p.remove(f10);
        V();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void k() {
        int size = this.f15852j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = (j) this.f15852j.get(size);
            View view = jVar.f15895a.f15688a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            E(jVar.f15895a);
            this.f15852j.remove(size);
        }
        for (int size2 = this.f15850h.size() - 1; size2 >= 0; size2--) {
            G((RecyclerView.F) this.f15850h.get(size2));
            this.f15850h.remove(size2);
        }
        int size3 = this.f15851i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.F f10 = (RecyclerView.F) this.f15851i.get(size3);
            f10.f15688a.setAlpha(1.0f);
            A(f10);
            this.f15851i.remove(size3);
        }
        for (int size4 = this.f15853k.size() - 1; size4 >= 0; size4--) {
            X((i) this.f15853k.get(size4));
        }
        this.f15853k.clear();
        if (p()) {
            for (int size5 = this.f15855m.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList = (ArrayList) this.f15855m.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    j jVar2 = (j) arrayList.get(size6);
                    View view2 = jVar2.f15895a.f15688a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    E(jVar2.f15895a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f15855m.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f15854l.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList2 = (ArrayList) this.f15854l.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.F f11 = (RecyclerView.F) arrayList2.get(size8);
                    f11.f15688a.setAlpha(1.0f);
                    A(f11);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f15854l.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f15856n.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList3 = (ArrayList) this.f15856n.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    X((i) arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f15856n.remove(arrayList3);
                    }
                }
            }
            U(this.f15859q);
            U(this.f15858p);
            U(this.f15857o);
            U(this.f15860r);
            i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean p() {
        return (this.f15851i.isEmpty() && this.f15853k.isEmpty() && this.f15852j.isEmpty() && this.f15850h.isEmpty() && this.f15858p.isEmpty() && this.f15859q.isEmpty() && this.f15857o.isEmpty() && this.f15860r.isEmpty() && this.f15855m.isEmpty() && this.f15854l.isEmpty() && this.f15856n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void u() {
        boolean zIsEmpty = this.f15850h.isEmpty();
        boolean zIsEmpty2 = this.f15852j.isEmpty();
        boolean zIsEmpty3 = this.f15853k.isEmpty();
        boolean zIsEmpty4 = this.f15851i.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        Iterator it = this.f15850h.iterator();
        while (it.hasNext()) {
            T((RecyclerView.F) it.next());
        }
        this.f15850h.clear();
        if (!zIsEmpty2) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.f15852j);
            this.f15855m.add(arrayList);
            this.f15852j.clear();
            a aVar = new a(arrayList);
            if (zIsEmpty) {
                aVar.run();
            } else {
                AbstractC1099b0.g0(((j) arrayList.get(0)).f15895a.f15688a, aVar, o());
            }
        }
        if (!zIsEmpty3) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(this.f15853k);
            this.f15856n.add(arrayList2);
            this.f15853k.clear();
            b bVar = new b(arrayList2);
            if (zIsEmpty) {
                bVar.run();
            } else {
                AbstractC1099b0.g0(((i) arrayList2.get(0)).f15889a.f15688a, bVar, o());
            }
        }
        if (zIsEmpty4) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(this.f15851i);
        this.f15854l.add(arrayList3);
        this.f15851i.clear();
        RunnableC0276c runnableC0276c = new RunnableC0276c(arrayList3);
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            runnableC0276c.run();
        } else {
            AbstractC1099b0.g0(((RecyclerView.F) arrayList3.get(0)).f15688a, runnableC0276c, (!zIsEmpty ? o() : 0L) + Math.max(!zIsEmpty2 ? n() : 0L, zIsEmpty3 ? 0L : m()));
        }
    }

    @Override // androidx.recyclerview.widget.m
    public boolean w(RecyclerView.F f10) {
        Z(f10);
        f10.f15688a.setAlpha(0.0f);
        this.f15851i.add(f10);
        return true;
    }

    @Override // androidx.recyclerview.widget.m
    public boolean x(RecyclerView.F f10, RecyclerView.F f11, int i10, int i11, int i12, int i13) {
        if (f10 == f11) {
            return y(f10, i10, i11, i12, i13);
        }
        float translationX = f10.f15688a.getTranslationX();
        float translationY = f10.f15688a.getTranslationY();
        float alpha = f10.f15688a.getAlpha();
        Z(f10);
        int i14 = (int) ((i12 - i10) - translationX);
        int i15 = (int) ((i13 - i11) - translationY);
        f10.f15688a.setTranslationX(translationX);
        f10.f15688a.setTranslationY(translationY);
        f10.f15688a.setAlpha(alpha);
        if (f11 != null) {
            Z(f11);
            f11.f15688a.setTranslationX(-i14);
            f11.f15688a.setTranslationY(-i15);
            f11.f15688a.setAlpha(0.0f);
        }
        this.f15853k.add(new i(f10, f11, i10, i11, i12, i13));
        return true;
    }

    @Override // androidx.recyclerview.widget.m
    public boolean y(RecyclerView.F f10, int i10, int i11, int i12, int i13) {
        View view = f10.f15688a;
        int translationX = i10 + ((int) view.getTranslationX());
        int translationY = i11 + ((int) f10.f15688a.getTranslationY());
        Z(f10);
        int i14 = i12 - translationX;
        int i15 = i13 - translationY;
        if (i14 == 0 && i15 == 0) {
            E(f10);
            return false;
        }
        if (i14 != 0) {
            view.setTranslationX(-i14);
        }
        if (i15 != 0) {
            view.setTranslationY(-i15);
        }
        this.f15852j.add(new j(f10, translationX, translationY, i12, i13));
        return true;
    }

    @Override // androidx.recyclerview.widget.m
    public boolean z(RecyclerView.F f10) {
        Z(f10);
        this.f15850h.add(f10);
        return true;
    }

    private static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.F f15889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView.F f15890b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15891c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f15892d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f15893e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f15894f;

        private i(RecyclerView.F f10, RecyclerView.F f11) {
            this.f15889a = f10;
            this.f15890b = f11;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f15889a + ", newHolder=" + this.f15890b + ", fromX=" + this.f15891c + ", fromY=" + this.f15892d + ", toX=" + this.f15893e + ", toY=" + this.f15894f + '}';
        }

        i(RecyclerView.F f10, RecyclerView.F f11, int i10, int i11, int i12, int i13) {
            this(f10, f11);
            this.f15891c = i10;
            this.f15892d = i11;
            this.f15893e = i12;
            this.f15894f = i13;
        }
    }
}
