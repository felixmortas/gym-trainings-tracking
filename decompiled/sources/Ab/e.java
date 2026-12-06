package Ab;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public interface e extends g.b {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final b f577J = b.f578a;

    public static final class a {
        public static g.b a(e eVar, g.c key) {
            g.b bVarB;
            q.g(key, "key");
            if (!(key instanceof Ab.b)) {
                if (e.f577J != key) {
                    return null;
                }
                q.e(eVar, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return eVar;
            }
            Ab.b bVar = (Ab.b) key;
            if (!bVar.a(eVar.getKey()) || (bVarB = bVar.b(eVar)) == null) {
                return null;
            }
            return bVarB;
        }

        public static g b(e eVar, g.c key) {
            q.g(key, "key");
            if (!(key instanceof Ab.b)) {
                return e.f577J == key ? h.f580a : eVar;
            }
            Ab.b bVar = (Ab.b) key;
            return (!bVar.a(eVar.getKey()) || bVar.b(eVar) == null) ? eVar : h.f580a;
        }
    }

    public static final class b implements g.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ b f578a = new b();

        private b() {
        }
    }

    d R0(d dVar);

    void Y(d dVar);
}
