package androidx.lifecycle;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: androidx.lifecycle.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1213q extends AbstractC1203g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f14147j = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f14148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p177n.a f14149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AbstractC1203g.b f14150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final WeakReference f14151e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f14152f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f14153g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f14154h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList f14155i;

    /* JADX INFO: renamed from: androidx.lifecycle.q$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AbstractC1203g.b a(AbstractC1203g.b state1, AbstractC1203g.b bVar) {
            kotlin.jvm.internal.q.g(state1, "state1");
            return (bVar == null || bVar.compareTo(state1) >= 0) ? state1 : bVar;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.q$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AbstractC1203g.b f14156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private InterfaceC1207k f14157b;

        public b(InterfaceC1210n interfaceC1210n, AbstractC1203g.b initialState) {
            kotlin.jvm.internal.q.g(initialState, "initialState");
            kotlin.jvm.internal.q.d(interfaceC1210n);
            this.f14157b = s.f(interfaceC1210n);
            this.f14156a = initialState;
        }

        public final void a(InterfaceC1211o interfaceC1211o, AbstractC1203g.a event) {
            kotlin.jvm.internal.q.g(event, "event");
            AbstractC1203g.b bVarC = event.c();
            this.f14156a = C1213q.f14147j.a(this.f14156a, bVarC);
            InterfaceC1207k interfaceC1207k = this.f14157b;
            kotlin.jvm.internal.q.d(interfaceC1211o);
            interfaceC1207k.a(interfaceC1211o, event);
            this.f14156a = bVarC;
        }

        public final AbstractC1203g.b b() {
            return this.f14156a;
        }
    }

    private C1213q(InterfaceC1211o interfaceC1211o, boolean z10) {
        this.f14148b = z10;
        this.f14149c = new p177n.a();
        this.f14150d = AbstractC1203g.b.INITIALIZED;
        this.f14155i = new ArrayList();
        this.f14151e = new WeakReference(interfaceC1211o);
    }

    private final void e(InterfaceC1211o interfaceC1211o) {
        Iterator itDescendingIterator = this.f14149c.descendingIterator();
        kotlin.jvm.internal.q.f(itDescendingIterator, "observerMap.descendingIterator()");
        while (itDescendingIterator.hasNext() && !this.f14154h) {
            Map.Entry entry = (Map.Entry) itDescendingIterator.next();
            kotlin.jvm.internal.q.f(entry, "next()");
            InterfaceC1210n interfaceC1210n = (InterfaceC1210n) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.f14150d) > 0 && !this.f14154h && this.f14149c.contains(interfaceC1210n)) {
                AbstractC1203g.a aVarA = AbstractC1203g.a.Companion.a(bVar.b());
                if (aVarA == null) {
                    throw new IllegalStateException("no event down from " + bVar.b());
                }
                m(aVarA.c());
                bVar.a(interfaceC1211o, aVarA);
                l();
            }
        }
    }

    private final AbstractC1203g.b f(InterfaceC1210n interfaceC1210n) {
        b bVar;
        Map.Entry entryL = this.f14149c.l(interfaceC1210n);
        AbstractC1203g.b bVar2 = null;
        AbstractC1203g.b bVarB = (entryL == null || (bVar = (b) entryL.getValue()) == null) ? null : bVar.b();
        if (!this.f14155i.isEmpty()) {
            ArrayList arrayList = this.f14155i;
            bVar2 = (AbstractC1203g.b) arrayList.get(arrayList.size() - 1);
        }
        a aVar = f14147j;
        return aVar.a(aVar.a(this.f14150d, bVarB), bVar2);
    }

    private final void g(String str) {
        if (!this.f14148b || p164m.c.g().b()) {
            return;
        }
        throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
    }

    private final void h(InterfaceC1211o interfaceC1211o) {
        n.b.d dVarE = this.f14149c.e();
        kotlin.jvm.internal.q.f(dVarE, "observerMap.iteratorWithAdditions()");
        while (dVarE.hasNext() && !this.f14154h) {
            Map.Entry entry = (Map.Entry) dVarE.next();
            InterfaceC1210n interfaceC1210n = (InterfaceC1210n) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.f14150d) < 0 && !this.f14154h && this.f14149c.contains(interfaceC1210n)) {
                m(bVar.b());
                AbstractC1203g.a aVarB = AbstractC1203g.a.Companion.b(bVar.b());
                if (aVarB == null) {
                    throw new IllegalStateException("no event up from " + bVar.b());
                }
                bVar.a(interfaceC1211o, aVarB);
                l();
            }
        }
    }

    private final boolean j() {
        if (this.f14149c.size() == 0) {
            return true;
        }
        Map.Entry entryB = this.f14149c.b();
        kotlin.jvm.internal.q.d(entryB);
        AbstractC1203g.b bVarB = ((b) entryB.getValue()).b();
        Map.Entry entryF = this.f14149c.f();
        kotlin.jvm.internal.q.d(entryF);
        AbstractC1203g.b bVarB2 = ((b) entryF.getValue()).b();
        return bVarB == bVarB2 && this.f14150d == bVarB2;
    }

    private final void k(AbstractC1203g.b bVar) {
        AbstractC1203g.b bVar2 = this.f14150d;
        if (bVar2 == bVar) {
            return;
        }
        if (bVar2 == AbstractC1203g.b.INITIALIZED && bVar == AbstractC1203g.b.DESTROYED) {
            throw new IllegalStateException(("no event down from " + this.f14150d + " in component " + this.f14151e.get()).toString());
        }
        this.f14150d = bVar;
        if (this.f14153g || this.f14152f != 0) {
            this.f14154h = true;
            return;
        }
        this.f14153g = true;
        o();
        this.f14153g = false;
        if (this.f14150d == AbstractC1203g.b.DESTROYED) {
            this.f14149c = new p177n.a();
        }
    }

    private final void l() {
        ArrayList arrayList = this.f14155i;
        arrayList.remove(arrayList.size() - 1);
    }

    private final void m(AbstractC1203g.b bVar) {
        this.f14155i.add(bVar);
    }

    private final void o() {
        InterfaceC1211o interfaceC1211o = (InterfaceC1211o) this.f14151e.get();
        if (interfaceC1211o == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (!j()) {
            this.f14154h = false;
            AbstractC1203g.b bVar = this.f14150d;
            Map.Entry entryB = this.f14149c.b();
            kotlin.jvm.internal.q.d(entryB);
            if (bVar.compareTo(((b) entryB.getValue()).b()) < 0) {
                e(interfaceC1211o);
            }
            Map.Entry entryF = this.f14149c.f();
            if (!this.f14154h && entryF != null && this.f14150d.compareTo(((b) entryF.getValue()).b()) > 0) {
                h(interfaceC1211o);
            }
        }
        this.f14154h = false;
    }

    @Override // androidx.lifecycle.AbstractC1203g
    public void a(InterfaceC1210n observer) {
        InterfaceC1211o interfaceC1211o;
        kotlin.jvm.internal.q.g(observer, "observer");
        g("addObserver");
        AbstractC1203g.b bVar = this.f14150d;
        AbstractC1203g.b bVar2 = AbstractC1203g.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = AbstractC1203g.b.INITIALIZED;
        }
        b bVar3 = new b(observer, bVar2);
        if (((b) this.f14149c.h(observer, bVar3)) == null && (interfaceC1211o = (InterfaceC1211o) this.f14151e.get()) != null) {
            boolean z10 = this.f14152f != 0 || this.f14153g;
            AbstractC1203g.b bVarF = f(observer);
            this.f14152f++;
            while (bVar3.b().compareTo(bVarF) < 0 && this.f14149c.contains(observer)) {
                m(bVar3.b());
                AbstractC1203g.a aVarB = AbstractC1203g.a.Companion.b(bVar3.b());
                if (aVarB == null) {
                    throw new IllegalStateException("no event up from " + bVar3.b());
                }
                bVar3.a(interfaceC1211o, aVarB);
                l();
                bVarF = f(observer);
            }
            if (!z10) {
                o();
            }
            this.f14152f--;
        }
    }

    @Override // androidx.lifecycle.AbstractC1203g
    public AbstractC1203g.b b() {
        return this.f14150d;
    }

    @Override // androidx.lifecycle.AbstractC1203g
    public void d(InterfaceC1210n observer) {
        kotlin.jvm.internal.q.g(observer, "observer");
        g("removeObserver");
        this.f14149c.i(observer);
    }

    public void i(AbstractC1203g.a event) {
        kotlin.jvm.internal.q.g(event, "event");
        g("handleLifecycleEvent");
        k(event.c());
    }

    public void n(AbstractC1203g.b state) {
        kotlin.jvm.internal.q.g(state, "state");
        g("setCurrentState");
        k(state);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1213q(InterfaceC1211o provider) {
        this(provider, true);
        kotlin.jvm.internal.q.g(provider, "provider");
    }
}
