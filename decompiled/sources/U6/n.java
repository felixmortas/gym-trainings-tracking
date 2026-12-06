package U6;

import android.util.Log;
import androidx.lifecycle.AbstractC1208l;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public class n implements InterfaceC0995d, X6.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final p078f7.b f8441i = new p078f7.b() { // from class: U6.j
        @Override // p078f7.b
        public final Object get() {
            return Collections.EMPTY_SET;
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f8442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f8443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f8444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f8445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Set f8446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final u f8447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicReference f8448g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final i f8449h;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f8450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f8451b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f8452c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private i f8453d = i.f8434a;

        b(Executor executor) {
            this.f8450a = executor;
        }

        public static /* synthetic */ ComponentRegistrar a(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }

        public b b(C0994c c0994c) {
            this.f8452c.add(c0994c);
            return this;
        }

        public b c(final ComponentRegistrar componentRegistrar) {
            this.f8451b.add(new p078f7.b() { // from class: U6.o
                @Override // p078f7.b
                public final Object get() {
                    return n.b.a(componentRegistrar);
                }
            });
            return this;
        }

        public b d(Collection collection) {
            this.f8451b.addAll(collection);
            return this;
        }

        public n e() {
            return new n(this.f8450a, this.f8451b, this.f8452c, this.f8453d);
        }

        public b f(i iVar) {
            this.f8453d = iVar;
            return this;
        }
    }

    public static /* synthetic */ Object h(n nVar, C0994c c0994c) {
        nVar.getClass();
        return c0994c.h().a(new E(c0994c, nVar));
    }

    public static b k(Executor executor) {
        return new b(executor);
    }

    private void l(List list) {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator it = this.f8445d.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((p078f7.b) it.next()).get();
                    if (componentRegistrar != null) {
                        list.addAll(this.f8449h.a(componentRegistrar));
                        it.remove();
                    }
                } catch (v e10) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e10);
                }
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                for (Object obj : ((C0994c) it2.next()).j().toArray()) {
                    if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                        if (this.f8446e.contains(obj.toString())) {
                            it2.remove();
                            break;
                        }
                        this.f8446e.add(obj.toString());
                    }
                }
            }
            if (this.f8442a.isEmpty()) {
                p.a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.f8442a.keySet());
                arrayList2.addAll(list);
                p.a(arrayList2);
            }
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                final C0994c c0994c = (C0994c) it3.next();
                this.f8442a.put(c0994c, new w(new p078f7.b() { // from class: U6.k
                    @Override // p078f7.b
                    public final Object get() {
                        return n.h(this.f8435a, c0994c);
                    }
                }));
            }
            arrayList.addAll(r(list));
            arrayList.addAll(s());
            q();
        }
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            ((Runnable) it4.next()).run();
        }
        p();
    }

    private void m(Map map, boolean z10) {
        for (Map.Entry entry : map.entrySet()) {
            C0994c c0994c = (C0994c) entry.getKey();
            p078f7.b bVar = (p078f7.b) entry.getValue();
            if (c0994c.n() || (c0994c.o() && z10)) {
                bVar.get();
            }
        }
        this.f8447f.c();
    }

    private static List o(Iterable iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    private void p() {
        Boolean bool = (Boolean) this.f8448g.get();
        if (bool != null) {
            m(this.f8442a, bool.booleanValue());
        }
    }

    private void q() {
        for (C0994c c0994c : this.f8442a.keySet()) {
            for (q qVar : c0994c.g()) {
                if (qVar.f() && !this.f8444c.containsKey(qVar.b())) {
                    this.f8444c.put(qVar.b(), x.b(Collections.EMPTY_SET));
                } else if (this.f8443b.containsKey(qVar.b())) {
                    continue;
                } else {
                    if (qVar.e()) {
                        throw new y(String.format("Unsatisfied dependency for component %s: %s", c0994c, qVar.b()));
                    }
                    if (!qVar.f()) {
                        this.f8443b.put(qVar.b(), B.c());
                    }
                }
            }
        }
    }

    private List r(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0994c c0994c = (C0994c) it.next();
            if (c0994c.p()) {
                final p078f7.b bVar = (p078f7.b) this.f8442a.get(c0994c);
                for (D d10 : c0994c.j()) {
                    if (this.f8443b.containsKey(d10)) {
                        final B b10 = (B) ((p078f7.b) this.f8443b.get(d10));
                        arrayList.add(new Runnable() { // from class: U6.l
                            @Override // java.lang.Runnable
                            public final void run() {
                                b10.d(bVar);
                            }
                        });
                    } else {
                        this.f8443b.put(d10, bVar);
                    }
                }
            }
        }
        return arrayList;
    }

    private List s() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f8442a.entrySet()) {
            C0994c c0994c = (C0994c) entry.getKey();
            if (!c0994c.p()) {
                p078f7.b bVar = (p078f7.b) entry.getValue();
                for (D d10 : c0994c.j()) {
                    if (!map.containsKey(d10)) {
                        map.put(d10, new HashSet());
                    }
                    ((Set) map.get(d10)).add(bVar);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (this.f8444c.containsKey(entry2.getKey())) {
                final x xVar = (x) this.f8444c.get(entry2.getKey());
                for (final p078f7.b bVar2 : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: U6.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            xVar.a(bVar2);
                        }
                    });
                }
            } else {
                this.f8444c.put((D) entry2.getKey(), x.b((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    @Override // U6.InterfaceC0995d
    public synchronized p078f7.b c(D d10) {
        C.c(d10, "Null interface requested.");
        return (p078f7.b) this.f8443b.get(d10);
    }

    @Override // U6.InterfaceC0995d
    public synchronized p078f7.b d(D d10) {
        x xVar = (x) this.f8444c.get(d10);
        if (xVar != null) {
            return xVar;
        }
        return f8441i;
    }

    public void n(boolean z10) {
        HashMap map;
        if (AbstractC1208l.a(this.f8448g, null, Boolean.valueOf(z10))) {
            synchronized (this) {
                map = new HashMap(this.f8442a);
            }
            m(map, z10);
        }
    }

    private n(Executor executor, Iterable iterable, Collection collection, i iVar) {
        this.f8442a = new HashMap();
        this.f8443b = new HashMap();
        this.f8444c = new HashMap();
        this.f8446e = new HashSet();
        this.f8448g = new AtomicReference();
        u uVar = new u(executor);
        this.f8447f = uVar;
        this.f8449h = iVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C0994c.q(uVar, u.class, p036c7.d.class, p036c7.c.class));
        arrayList.add(C0994c.q(this, X6.a.class, new Class[0]));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            C0994c c0994c = (C0994c) it.next();
            if (c0994c != null) {
                arrayList.add(c0994c);
            }
        }
        this.f8445d = o(iterable);
        l(arrayList);
    }
}
