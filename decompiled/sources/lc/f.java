package lc;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import p306wb.L;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f31938a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f31939b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f31940c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f31941d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f31942e = new HashMap();

    public static /* synthetic */ void j(f fVar, Pb.c cVar, Pb.c cVar2, p069ec.b bVar, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        fVar.i(cVar, cVar2, bVar, z10);
    }

    public static /* synthetic */ void l(f fVar, Pb.c cVar, a aVar, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        fVar.k(cVar, aVar, z10);
    }

    @Override // lc.h
    public void a(Pb.c kClass, Function1 provider) {
        q.g(kClass, "kClass");
        q.g(provider, "provider");
        l(this, kClass, new a.b(provider), false, 4, null);
    }

    @Override // lc.h
    public void b(Pb.c baseClass, Pb.c actualClass, p069ec.b actualSerializer) {
        q.g(baseClass, "baseClass");
        q.g(actualClass, "actualClass");
        q.g(actualSerializer, "actualSerializer");
        j(this, baseClass, actualClass, actualSerializer, false, 8, null);
    }

    @Override // lc.h
    public void c(Pb.c baseClass, Function1 defaultSerializerProvider) {
        q.g(baseClass, "baseClass");
        q.g(defaultSerializerProvider, "defaultSerializerProvider");
        h(baseClass, defaultSerializerProvider, false);
    }

    @Override // lc.h
    public void d(Pb.c baseClass, Function1 defaultDeserializerProvider) {
        q.g(baseClass, "baseClass");
        q.g(defaultDeserializerProvider, "defaultDeserializerProvider");
        g(baseClass, defaultDeserializerProvider, false);
    }

    @Override // lc.h
    public void e(Pb.c kClass, p069ec.b serializer) {
        q.g(kClass, "kClass");
        q.g(serializer, "serializer");
        l(this, kClass, new a.C0581a(serializer), false, 4, null);
    }

    public final e f() {
        return new c(this.f31938a, this.f31939b, this.f31940c, this.f31941d, this.f31942e);
    }

    public final void g(Pb.c baseClass, Function1 defaultDeserializerProvider, boolean z10) {
        q.g(baseClass, "baseClass");
        q.g(defaultDeserializerProvider, "defaultDeserializerProvider");
        Function1 function1 = (Function1) this.f31942e.get(baseClass);
        if (function1 == null || q.b(function1, defaultDeserializerProvider) || z10) {
            this.f31942e.put(baseClass, defaultDeserializerProvider);
            return;
        }
        throw new IllegalArgumentException("Default deserializers provider for " + baseClass + " is already registered: " + function1);
    }

    public final void h(Pb.c baseClass, Function1 defaultSerializerProvider, boolean z10) {
        q.g(baseClass, "baseClass");
        q.g(defaultSerializerProvider, "defaultSerializerProvider");
        Function1 function1 = (Function1) this.f31940c.get(baseClass);
        if (function1 == null || q.b(function1, defaultSerializerProvider) || z10) {
            this.f31940c.put(baseClass, defaultSerializerProvider);
            return;
        }
        throw new IllegalArgumentException("Default serializers provider for " + baseClass + " is already registered: " + function1);
    }

    public final void i(Pb.c baseClass, Pb.c concreteClass, p069ec.b concreteSerializer, boolean z10) {
        q.g(baseClass, "baseClass");
        q.g(concreteClass, "concreteClass");
        q.g(concreteSerializer, "concreteSerializer");
        String strI = concreteSerializer.getDescriptor().i();
        Map map = this.f31939b;
        Object map2 = map.get(baseClass);
        if (map2 == null) {
            map2 = new HashMap();
            map.put(baseClass, map2);
        }
        Map map3 = (Map) map2;
        p069ec.b bVar = (p069ec.b) map3.get(concreteClass);
        Map map4 = this.f31941d;
        Object map5 = map4.get(baseClass);
        if (map5 == null) {
            map5 = new HashMap();
            map4.put(baseClass, map5);
        }
        Map map6 = (Map) map5;
        if (z10) {
            if (bVar != null) {
                map6.remove(bVar.getDescriptor().i());
            }
            map3.put(concreteClass, concreteSerializer);
            map6.put(strI, concreteSerializer);
            return;
        }
        if (bVar != null) {
            if (!q.b(bVar, concreteSerializer)) {
                throw new d(baseClass, concreteClass);
            }
            map6.remove(bVar.getDescriptor().i());
        }
        p069ec.b bVar2 = (p069ec.b) map6.get(strI);
        if (bVar2 == null) {
            map3.put(concreteClass, concreteSerializer);
            map6.put(strI, concreteSerializer);
            return;
        }
        Object obj = this.f31939b.get(baseClass);
        q.d(obj);
        for (Object obj2 : L.A((Map) obj)) {
            if (((Map.Entry) obj2).getValue() == bVar2) {
                throw new IllegalArgumentException("Multiple polymorphic serializers for base class '" + baseClass + "' have the same serial name '" + strI + "': '" + concreteClass + "' and '" + ((Map.Entry) obj2) + '\'');
            }
        }
        obj2 = null;
        throw new IllegalArgumentException("Multiple polymorphic serializers for base class '" + baseClass + "' have the same serial name '" + strI + "': '" + concreteClass + "' and '" + ((Map.Entry) obj2) + '\'');
    }

    public final void k(Pb.c forClass, a provider, boolean z10) {
        a aVar;
        q.g(forClass, "forClass");
        q.g(provider, "provider");
        if (z10 || (aVar = (a) this.f31938a.get(forClass)) == null || q.b(aVar, provider)) {
            this.f31938a.put(forClass, provider);
            return;
        }
        throw new d("Contextual serializer or serializer provider for " + forClass + " already registered in this module");
    }
}
