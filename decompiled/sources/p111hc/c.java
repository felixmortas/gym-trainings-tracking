package p111hc;

import kotlin.jvm.internal.q;
import p097gc.e;

/* JADX INFO: loaded from: classes3.dex */
public interface c {

    public static final class a {
        public static int a(c cVar, e descriptor) {
            q.g(descriptor, "descriptor");
            return -1;
        }

        public static boolean b(c cVar) {
            return false;
        }

        public static /* synthetic */ Object c(c cVar, e eVar, int i10, p069ec.a aVar, Object obj, int i11, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeSerializableElement");
            }
            if ((i11 & 8) != 0) {
                obj = null;
            }
            return cVar.C(eVar, i10, aVar, obj);
        }
    }

    double A(e eVar, int i10);

    Object C(e eVar, int i10, p069ec.a aVar, Object obj);

    byte D(e eVar, int i10);

    int F(e eVar, int i10);

    lc.e a();

    void c(e eVar);

    int e(e eVar);

    float f(e eVar, int i10);

    boolean i(e eVar, int i10);

    Object j(e eVar, int i10, p069ec.a aVar, Object obj);

    char l(e eVar, int i10);

    e n(e eVar, int i10);

    boolean o();

    String p(e eVar, int i10);

    int q(e eVar);

    long x(e eVar, int i10);

    short z(e eVar, int i10);
}
