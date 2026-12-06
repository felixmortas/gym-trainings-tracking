package Ab;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes3.dex */
public interface g {

    public static final class a {

        /* JADX INFO: renamed from: Ab.g$a$a, reason: collision with other inner class name */
        static final class C0012a extends r implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0012a f579a = new C0012a();

            C0012a() {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final g invoke(g acc, b element) {
                q.g(acc, "acc");
                q.g(element, "element");
                g gVarN0 = acc.N0(element.getKey());
                h hVar = h.f580a;
                if (gVarN0 == hVar) {
                    return element;
                }
                e.b bVar = e.f577J;
                e eVar = (e) gVarN0.d(bVar);
                if (eVar == null) {
                    return new Ab.c(gVarN0, element);
                }
                g gVarN1 = gVarN0.N0(bVar);
                return gVarN1 == hVar ? new Ab.c(element, eVar) : new Ab.c(new Ab.c(gVarN1, element), eVar);
            }
        }

        public static g a(g gVar, g context) {
            q.g(context, "context");
            return context == h.f580a ? gVar : (g) context.g1(gVar, C0012a.f579a);
        }
    }

    public interface b extends g {

        public static final class a {
            public static Object a(b bVar, Object obj, Function2 operation) {
                q.g(operation, "operation");
                return operation.invoke(obj, bVar);
            }

            public static b b(b bVar, c key) {
                q.g(key, "key");
                if (!q.b(bVar.getKey(), key)) {
                    return null;
                }
                q.e(bVar, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return bVar;
            }

            public static g c(b bVar, c key) {
                q.g(key, "key");
                return q.b(bVar.getKey(), key) ? h.f580a : bVar;
            }

            public static g d(b bVar, g context) {
                q.g(context, "context");
                return a.a(bVar, context);
            }
        }

        @Override // Ab.g
        b d(c cVar);

        c getKey();
    }

    public interface c {
    }

    g N0(c cVar);

    b d(c cVar);

    Object g1(Object obj, Function2 function2);

    g i0(g gVar);
}
