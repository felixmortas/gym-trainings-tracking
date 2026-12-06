package O2;

import java.util.ArrayList;
import java.util.List;
import p323y2.l;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f5394a = new ArrayList();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f5395a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final l f5396b;

        a(Class cls, l lVar) {
            this.f5395a = cls;
            this.f5396b = lVar;
        }

        boolean a(Class cls) {
            return this.f5395a.isAssignableFrom(cls);
        }
    }

    public synchronized void a(Class cls, l lVar) {
        this.f5394a.add(new a(cls, lVar));
    }

    public synchronized l b(Class cls) {
        int size = this.f5394a.size();
        for (int i10 = 0; i10 < size; i10++) {
            a aVar = (a) this.f5394a.get(i10);
            if (aVar.a(cls)) {
                return aVar.f5396b;
            }
        }
        return null;
    }

    public synchronized void c(Class cls, l lVar) {
        this.f5394a.add(0, new a(cls, lVar));
    }
}
