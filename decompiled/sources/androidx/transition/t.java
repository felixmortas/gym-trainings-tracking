package androidx.transition;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AbstractC1263k f16228a = new C1253a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ThreadLocal f16229b = new ThreadLocal();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static ArrayList f16230c = new ArrayList();

    private static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        AbstractC1263k f16231a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ViewGroup f16232b;

        /* JADX INFO: renamed from: androidx.transition.t$a$a, reason: collision with other inner class name */
        class C0284a extends s {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ p242s.a f16233a;

            C0284a(p242s.a aVar) {
                this.f16233a = aVar;
            }

            @Override // androidx.transition.s, androidx.transition.AbstractC1263k.h
            public void j(AbstractC1263k abstractC1263k) {
                ((ArrayList) this.f16233a.get(a.this.f16232b)).remove(abstractC1263k);
                abstractC1263k.d0(this);
            }
        }

        a(AbstractC1263k abstractC1263k, ViewGroup viewGroup) {
            this.f16231a = abstractC1263k;
            this.f16232b = viewGroup;
        }

        private void a() {
            this.f16232b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f16232b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a();
            if (!t.f16230c.remove(this.f16232b)) {
                return true;
            }
            p242s.a aVarC = t.c();
            ArrayList arrayList = (ArrayList) aVarC.get(this.f16232b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList();
                aVarC.put(this.f16232b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f16231a);
            this.f16231a.c(new C0284a(aVarC));
            this.f16231a.n(this.f16232b, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((AbstractC1263k) it.next()).g0(this.f16232b);
                }
            }
            this.f16231a.b0(this.f16232b);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a();
            t.f16230c.remove(this.f16232b);
            ArrayList arrayList = (ArrayList) t.c().get(this.f16232b);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((AbstractC1263k) it.next()).g0(this.f16232b);
                }
            }
            this.f16231a.o(true);
        }
    }

    public static void a(ViewGroup viewGroup, AbstractC1263k abstractC1263k) {
        if (f16230c.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        f16230c.add(viewGroup);
        if (abstractC1263k == null) {
            abstractC1263k = f16228a;
        }
        AbstractC1263k abstractC1263kClone = abstractC1263k.clone();
        e(viewGroup, abstractC1263kClone);
        AbstractC1262j.b(viewGroup, null);
        d(viewGroup, abstractC1263kClone);
    }

    public static v b(ViewGroup viewGroup, AbstractC1263k abstractC1263k) {
        if (f16230c.contains(viewGroup) || !viewGroup.isLaidOut() || Build.VERSION.SDK_INT < 34) {
            return null;
        }
        if (!abstractC1263k.M()) {
            throw new IllegalArgumentException("The Transition must support seeking.");
        }
        f16230c.add(viewGroup);
        AbstractC1263k abstractC1263kClone = abstractC1263k.clone();
        w wVar = new w();
        wVar.u0(abstractC1263kClone);
        e(viewGroup, wVar);
        AbstractC1262j.b(viewGroup, null);
        d(viewGroup, wVar);
        viewGroup.invalidate();
        return wVar.s();
    }

    static p242s.a c() {
        p242s.a aVar;
        WeakReference weakReference = (WeakReference) f16229b.get();
        if (weakReference != null && (aVar = (p242s.a) weakReference.get()) != null) {
            return aVar;
        }
        p242s.a aVar2 = new p242s.a();
        f16229b.set(new WeakReference(aVar2));
        return aVar2;
    }

    private static void d(ViewGroup viewGroup, AbstractC1263k abstractC1263k) {
        if (abstractC1263k == null || viewGroup == null) {
            return;
        }
        a aVar = new a(abstractC1263k, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    private static void e(ViewGroup viewGroup, AbstractC1263k abstractC1263k) {
        ArrayList arrayList = (ArrayList) c().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((AbstractC1263k) it.next()).Z(viewGroup);
            }
        }
        if (abstractC1263k != null) {
            abstractC1263k.n(viewGroup, true);
        }
        AbstractC1262j.a(viewGroup);
    }
}
