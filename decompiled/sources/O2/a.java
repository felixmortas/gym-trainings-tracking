package O2;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f5380a = new ArrayList();

    /* JADX INFO: renamed from: O2.a$a, reason: collision with other inner class name */
    private static final class C0110a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f5381a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final p323y2.d f5382b;

        C0110a(Class cls, p323y2.d dVar) {
            this.f5381a = cls;
            this.f5382b = dVar;
        }

        boolean a(Class cls) {
            return this.f5381a.isAssignableFrom(cls);
        }
    }

    public synchronized void a(Class cls, p323y2.d dVar) {
        this.f5380a.add(new C0110a(cls, dVar));
    }

    public synchronized p323y2.d b(Class cls) {
        for (C0110a c0110a : this.f5380a) {
            if (c0110a.a(cls)) {
                return c0110a.f5382b;
            }
        }
        return null;
    }
}
