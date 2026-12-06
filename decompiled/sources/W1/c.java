package W1;

import Y1.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements V1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final X1.h f8878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f8879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f8880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f8881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f8882e;

    public interface a {
        void b(List list);

        void c(List list);
    }

    public c(X1.h tracker) {
        q.g(tracker, "tracker");
        this.f8878a = tracker;
        this.f8879b = new ArrayList();
        this.f8880c = new ArrayList();
    }

    private final void h(a aVar, Object obj) {
        if (this.f8879b.isEmpty() || aVar == null) {
            return;
        }
        if (obj == null || c(obj)) {
            aVar.c(this.f8879b);
        } else {
            aVar.b(this.f8879b);
        }
    }

    @Override // V1.a
    public void a(Object obj) {
        this.f8881d = obj;
        h(this.f8882e, obj);
    }

    public abstract boolean b(u uVar);

    public abstract boolean c(Object obj);

    public final boolean d(String workSpecId) {
        q.g(workSpecId, "workSpecId");
        Object obj = this.f8881d;
        return obj != null && c(obj) && this.f8880c.contains(workSpecId);
    }

    public final void e(Iterable workSpecs) {
        q.g(workSpecs, "workSpecs");
        this.f8879b.clear();
        this.f8880c.clear();
        List list = this.f8879b;
        for (Object obj : workSpecs) {
            if (b((u) obj)) {
                list.add(obj);
            }
        }
        List list2 = this.f8879b;
        List list3 = this.f8880c;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            list3.add(((u) it.next()).f9708a);
        }
        if (this.f8879b.isEmpty()) {
            this.f8878a.f(this);
        } else {
            this.f8878a.c(this);
        }
        h(this.f8882e, this.f8881d);
    }

    public final void f() {
        if (this.f8879b.isEmpty()) {
            return;
        }
        this.f8879b.clear();
        this.f8878a.f(this);
    }

    public final void g(a aVar) {
        if (this.f8882e != aVar) {
            this.f8882e = aVar;
            h(aVar, this.f8881d);
        }
    }
}
