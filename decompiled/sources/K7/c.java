package K7;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements K7.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f4319b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f4320c = "";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f4321a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public c(List<? extends d> registrations) {
        q.g(registrations, "registrations");
        this.f4321a = new LinkedHashMap();
        for (d dVar : registrations) {
            for (Class cls : dVar.a()) {
                if (this.f4321a.containsKey(cls)) {
                    Object obj = this.f4321a.get(cls);
                    q.d(obj);
                    ((List) obj).add(dVar);
                } else {
                    this.f4321a.put(cls, AbstractC2399p.p(dVar));
                }
            }
        }
    }

    public Object a(Class c10) {
        Object objC;
        d dVar;
        q.g(c10, "c");
        synchronized (this.f4321a) {
            List list = (List) this.f4321a.get(c10);
            objC = (list == null || (dVar = (d) AbstractC2399p.m0(list)) == null) ? null : dVar.c(this);
        }
        return objC;
    }

    @Override // K7.a
    public boolean d(Class c10) {
        boolean zContainsKey;
        q.g(c10, "c");
        synchronized (this.f4321a) {
            zContainsKey = this.f4321a.containsKey(c10);
        }
        return zContainsKey;
    }

    @Override // K7.a
    public List j(Class c10) {
        ArrayList arrayList;
        q.g(c10, "c");
        synchronized (this.f4321a) {
            try {
                arrayList = new ArrayList();
                if (this.f4321a.containsKey(c10)) {
                    Map map = this.f4321a;
                    q.d(map);
                    Object obj = map.get(c10);
                    q.d(obj);
                    for (d dVar : (List) obj) {
                        Object objC = dVar.c(this);
                        if (objC == null) {
                            throw new Exception("Could not instantiate service: " + dVar);
                        }
                        arrayList.add(objC);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    @Override // K7.a
    public Object l(Class c10) throws Exception {
        q.g(c10, "c");
        Object objA = a(c10);
        if (objA != null) {
            return objA;
        }
        throw new Exception("Service " + c10 + " could not be instantiated");
    }
}
