package p026bb;

import Ya.e;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import p123ia.c;

/* JADX INFO: loaded from: classes2.dex */
public interface k extends Closeable {
    static k m(Iterable iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add((k) it.next());
        }
        if (arrayList.isEmpty()) {
            return n.a();
        }
        return arrayList.size() == 1 ? (k) arrayList.get(0) : m.a(arrayList);
    }

    void V0(c cVar, o oVar);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    default void close() {
        shutdown().h(10L, TimeUnit.SECONDS);
    }

    default e h() {
        return e.l();
    }

    default e shutdown() {
        return h();
    }
}
