package T2;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f7631a = new C0163a();

    class b implements d {
        b() {
        }

        @Override // T2.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List create() {
            return new ArrayList();
        }
    }

    class c implements g {
        c() {
        }

        @Override // T2.a.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            list.clear();
        }
    }

    public interface d {
        Object create();
    }

    private static final class e implements L.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f7632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g f7633b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final L.e f7634c;

        e(L.e eVar, d dVar, g gVar) {
            this.f7634c = eVar;
            this.f7632a = dVar;
            this.f7633b = gVar;
        }

        @Override // L.e
        public Object acquire() {
            Object objAcquire = this.f7634c.acquire();
            if (objAcquire == null) {
                objAcquire = this.f7632a.create();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + objAcquire.getClass());
                }
            }
            if (objAcquire instanceof f) {
                ((f) objAcquire).b().b(false);
            }
            return objAcquire;
        }

        @Override // L.e
        public boolean release(Object obj) {
            if (obj instanceof f) {
                ((f) obj).b().b(true);
            }
            this.f7633b.a(obj);
            return this.f7634c.release(obj);
        }
    }

    public interface f {
        T2.c b();
    }

    public interface g {
        void a(Object obj);
    }

    private static L.e a(L.e eVar, d dVar) {
        return b(eVar, dVar, c());
    }

    private static L.e b(L.e eVar, d dVar, g gVar) {
        return new e(eVar, dVar, gVar);
    }

    private static g c() {
        return f7631a;
    }

    public static L.e d(int i10, d dVar) {
        return a(new L.f(i10), dVar);
    }

    public static L.e e() {
        return f(20);
    }

    public static L.e f(int i10) {
        return b(new L.f(i10), new b(), new c());
    }

    /* JADX INFO: renamed from: T2.a$a, reason: collision with other inner class name */
    class C0163a implements g {
        C0163a() {
        }

        @Override // T2.a.g
        public void a(Object obj) {
        }
    }
}
