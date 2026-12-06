package Fc;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List f2981d = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f2982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    q f2983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    j f2984c;

    private j(Object obj, q qVar) {
        this.f2982a = obj;
        this.f2983b = qVar;
    }

    static j a(q qVar, Object obj) {
        List list = f2981d;
        synchronized (list) {
            try {
                int size = list.size();
                if (size <= 0) {
                    return new j(obj, qVar);
                }
                j jVar = (j) list.remove(size - 1);
                jVar.f2982a = obj;
                jVar.f2983b = qVar;
                jVar.f2984c = null;
                return jVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void b(j jVar) {
        jVar.f2982a = null;
        jVar.f2983b = null;
        jVar.f2984c = null;
        List list = f2981d;
        synchronized (list) {
            try {
                if (list.size() < 10000) {
                    list.add(jVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
