package p241rb;

import Ya.e;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public interface p extends Closeable {
    static p m(Iterable iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add((p) it.next());
        }
        if (arrayList.isEmpty()) {
            return f.a();
        }
        return arrayList.size() == 1 ? (p) arrayList.get(0) : e.a(arrayList);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    default void close() {
        shutdown().h(10L, TimeUnit.SECONDS);
    }

    default e h() {
        return e.l();
    }

    boolean h1();

    default e shutdown() {
        return h();
    }

    boolean w();
}
