package p026bb;

import Ya.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import p123ia.c;

/* JADX INFO: loaded from: classes2.dex */
final class m implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f17020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f17021b = new AtomicBoolean(false);

    private m(List list) {
        this.f17020a = list;
    }

    static k a(List list) {
        Objects.requireNonNull(list, "logRecordProcessorsList");
        return new m(new ArrayList(list));
    }

    @Override // p026bb.k
    public void V0(c cVar, o oVar) {
        Iterator it = this.f17020a.iterator();
        while (it.hasNext()) {
            ((k) it.next()).V0(cVar, oVar);
        }
    }

    @Override // p026bb.k
    public e h() {
        ArrayList arrayList = new ArrayList(this.f17020a.size());
        Iterator it = this.f17020a.iterator();
        while (it.hasNext()) {
            arrayList.add(((k) it.next()).h());
        }
        return e.i(arrayList);
    }

    @Override // p026bb.k
    public e shutdown() {
        if (this.f17021b.getAndSet(true)) {
            return e.l();
        }
        ArrayList arrayList = new ArrayList(this.f17020a.size());
        Iterator it = this.f17020a.iterator();
        while (it.hasNext()) {
            arrayList.add(((k) it.next()).shutdown());
        }
        return e.i(arrayList);
    }
}
