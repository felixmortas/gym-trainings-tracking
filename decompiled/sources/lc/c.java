package lc;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.K;
import kotlin.jvm.internal.O;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f31933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f31934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f31935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f31936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f31937e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Map class2ContextualFactory, Map polyBase2Serializers, Map polyBase2DefaultSerializerProvider, Map polyBase2NamedSerializers, Map polyBase2DefaultDeserializerProvider) {
        super(null);
        q.g(class2ContextualFactory, "class2ContextualFactory");
        q.g(polyBase2Serializers, "polyBase2Serializers");
        q.g(polyBase2DefaultSerializerProvider, "polyBase2DefaultSerializerProvider");
        q.g(polyBase2NamedSerializers, "polyBase2NamedSerializers");
        q.g(polyBase2DefaultDeserializerProvider, "polyBase2DefaultDeserializerProvider");
        this.f31933a = class2ContextualFactory;
        this.f31934b = polyBase2Serializers;
        this.f31935c = polyBase2DefaultSerializerProvider;
        this.f31936d = polyBase2NamedSerializers;
        this.f31937e = polyBase2DefaultDeserializerProvider;
    }

    @Override // lc.e
    public void a(h collector) {
        q.g(collector, "collector");
        for (Map.Entry entry : this.f31933a.entrySet()) {
            Pb.c cVar = (Pb.c) entry.getKey();
            a aVar = (a) entry.getValue();
            if (aVar instanceof a.C0581a) {
                q.e(cVar, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                p069ec.b bVarB = ((a.C0581a) aVar).b();
                q.e(bVarB, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
                collector.e(cVar, bVarB);
            } else if (aVar instanceof a.b) {
                collector.a(cVar, ((a.b) aVar).b());
            }
        }
        for (Map.Entry entry2 : this.f31934b.entrySet()) {
            Pb.c cVar2 = (Pb.c) entry2.getKey();
            for (Map.Entry entry3 : ((Map) entry2.getValue()).entrySet()) {
                Pb.c cVar3 = (Pb.c) entry3.getKey();
                p069ec.b bVar = (p069ec.b) entry3.getValue();
                q.e(cVar2, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                q.e(cVar3, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                q.e(bVar, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                collector.b(cVar2, cVar3, bVar);
            }
        }
        for (Map.Entry entry4 : this.f31935c.entrySet()) {
            Pb.c cVar4 = (Pb.c) entry4.getKey();
            Function1 function1 = (Function1) entry4.getValue();
            q.e(cVar4, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            q.e(function1, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = 'value')] kotlin.Any, kotlinx.serialization.SerializationStrategy<kotlin.Any>?>{ kotlinx.serialization.modules.SerializersModuleKt.PolymorphicSerializerProvider<kotlin.Any> }");
            collector.c(cVar4, (Function1) O.e(function1, 1));
        }
        for (Map.Entry entry5 : this.f31937e.entrySet()) {
            Pb.c cVar5 = (Pb.c) entry5.getKey();
            Function1 function2 = (Function1) entry5.getValue();
            q.e(cVar5, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            q.e(function2, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = 'className')] kotlin.String?, kotlinx.serialization.DeserializationStrategy<out kotlin.Any>?>{ kotlinx.serialization.modules.SerializersModuleKt.PolymorphicDeserializerProvider<out kotlin.Any> }");
            collector.d(cVar5, (Function1) O.e(function2, 1));
        }
    }

    @Override // lc.e
    public p069ec.b b(Pb.c kClass, List typeArgumentsSerializers) {
        q.g(kClass, "kClass");
        q.g(typeArgumentsSerializers, "typeArgumentsSerializers");
        a aVar = (a) this.f31933a.get(kClass);
        p069ec.b bVarA = aVar != null ? aVar.a(typeArgumentsSerializers) : null;
        if (bVarA != null) {
            return bVarA;
        }
        return null;
    }

    @Override // lc.e
    public p069ec.a d(Pb.c baseClass, String str) {
        q.g(baseClass, "baseClass");
        Map map = (Map) this.f31936d.get(baseClass);
        p069ec.b bVar = map != null ? (p069ec.b) map.get(str) : null;
        if (bVar == null) {
            bVar = null;
        }
        if (bVar != null) {
            return bVar;
        }
        Object obj = this.f31937e.get(baseClass);
        Function1 function1 = O.k(obj, 1) ? (Function1) obj : null;
        if (function1 != null) {
            return (p069ec.a) function1.invoke(str);
        }
        return null;
    }

    @Override // lc.e
    public p069ec.h e(Pb.c baseClass, Object value) {
        q.g(baseClass, "baseClass");
        q.g(value, "value");
        if (!baseClass.a(value)) {
            return null;
        }
        Map map = (Map) this.f31934b.get(baseClass);
        p069ec.b bVar = map != null ? (p069ec.b) map.get(K.b(value.getClass())) : null;
        if (bVar == null) {
            bVar = null;
        }
        if (bVar != null) {
            return bVar;
        }
        Object obj = this.f31935c.get(baseClass);
        Function1 function1 = O.k(obj, 1) ? (Function1) obj : null;
        if (function1 != null) {
            return (p069ec.h) function1.invoke(value);
        }
        return null;
    }
}
