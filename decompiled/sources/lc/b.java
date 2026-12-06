package lc;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import p293vb.w;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Pb.c f31928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p069ec.b f31929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f31930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Function1 f31931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Function1 f31932e;

    public b(Pb.c baseClass, p069ec.b bVar) {
        q.g(baseClass, "baseClass");
        this.f31928a = baseClass;
        this.f31929b = bVar;
        this.f31930c = new ArrayList();
    }

    public final void a(f builder) {
        q.g(builder, "builder");
        p069ec.b bVar = this.f31929b;
        if (bVar != null) {
            Pb.c cVar = this.f31928a;
            f.j(builder, cVar, cVar, bVar, false, 8, null);
        }
        for (p293vb.q qVar : this.f31930c) {
            Pb.c cVar2 = (Pb.c) qVar.a();
            p069ec.b bVar2 = (p069ec.b) qVar.b();
            Pb.c cVar3 = this.f31928a;
            q.e(cVar2, "null cannot be cast to non-null type kotlin.reflect.KClass<Base of kotlinx.serialization.modules.PolymorphicModuleBuilder.buildTo$lambda$1>");
            q.e(bVar2, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            f.j(builder, cVar3, cVar2, bVar2, false, 8, null);
        }
        Function1 function1 = this.f31931d;
        if (function1 != null) {
            builder.h(this.f31928a, function1, false);
        }
        Function1 function2 = this.f31932e;
        if (function2 != null) {
            builder.g(this.f31928a, function2, false);
        }
    }

    public final void b(Pb.c subclass, p069ec.b serializer) {
        q.g(subclass, "subclass");
        q.g(serializer, "serializer");
        this.f31930c.add(w.a(subclass, serializer));
    }
}
