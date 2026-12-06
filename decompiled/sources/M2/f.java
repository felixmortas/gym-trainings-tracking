package M2;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f4687a = new ArrayList();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class f4688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class f4689b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final e f4690c;

        a(Class cls, Class cls2, e eVar) {
            this.f4688a = cls;
            this.f4689b = cls2;
            this.f4690c = eVar;
        }

        public boolean a(Class cls, Class cls2) {
            return this.f4688a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f4689b);
        }
    }

    public synchronized e a(Class cls, Class cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return g.b();
        }
        for (a aVar : this.f4687a) {
            if (aVar.a(cls, cls2)) {
                return aVar.f4690c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    public synchronized List b(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (a aVar : this.f4687a) {
            if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f4689b)) {
                arrayList.add(aVar.f4689b);
            }
        }
        return arrayList;
    }

    public synchronized void c(Class cls, Class cls2, e eVar) {
        this.f4687a.add(new a(cls, cls2, eVar));
    }
}
