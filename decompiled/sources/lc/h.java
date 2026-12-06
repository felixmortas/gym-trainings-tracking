package lc;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes3.dex */
public interface h {

    public static final class a {

        /* JADX INFO: renamed from: lc.h$a$a, reason: collision with other inner class name */
        static final class C0582a extends r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ p069ec.b f31943a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0582a(p069ec.b bVar) {
                super(1);
                this.f31943a = bVar;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final p069ec.b invoke(List it) {
                q.g(it, "it");
                return this.f31943a;
            }
        }

        public static void a(h hVar, Pb.c kClass, p069ec.b serializer) {
            q.g(kClass, "kClass");
            q.g(serializer, "serializer");
            hVar.a(kClass, new C0582a(serializer));
        }
    }

    void a(Pb.c cVar, Function1 function1);

    void b(Pb.c cVar, Pb.c cVar2, p069ec.b bVar);

    void c(Pb.c cVar, Function1 function1);

    void d(Pb.c cVar, Function1 function1);

    void e(Pb.c cVar, p069ec.b bVar);
}
