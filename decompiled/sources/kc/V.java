package kc;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class V implements lc.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f30917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f30918b;

    public V(boolean z10, String discriminator) {
        kotlin.jvm.internal.q.g(discriminator, "discriminator");
        this.f30917a = z10;
        this.f30918b = discriminator;
    }

    private final void f(p097gc.e eVar, Pb.c cVar) {
        int iE = eVar.e();
        for (int i10 = 0; i10 < iE; i10++) {
            String strF = eVar.f(i10);
            if (kotlin.jvm.internal.q.b(strF, this.f30918b)) {
                throw new IllegalArgumentException("Polymorphic serializer for " + cVar + " has property '" + strF + "' that conflicts with JSON class discriminator. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
            }
        }
    }

    private final void g(p097gc.e eVar, Pb.c cVar) {
        p097gc.i iVarD = eVar.d();
        if ((iVarD instanceof p097gc.c) || kotlin.jvm.internal.q.b(iVarD, gc.i.a.f28834a)) {
            throw new IllegalArgumentException("Serializer for " + cVar.d() + " can't be registered as a subclass for polymorphic serialization because its kind " + iVarD + " is not concrete. To work with multiple hierarchies, register it as a base class.");
        }
        if (this.f30917a) {
            return;
        }
        if (kotlin.jvm.internal.q.b(iVarD, gc.j.b.f28837a) || kotlin.jvm.internal.q.b(iVarD, gc.j.c.f28838a) || (iVarD instanceof p097gc.d) || (iVarD instanceof gc.i.b)) {
            throw new IllegalArgumentException("Serializer for " + cVar.d() + " of kind " + iVarD + " cannot be serialized polymorphically with class discriminator.");
        }
    }

    @Override // lc.h
    public void a(Pb.c kClass, Function1 provider) {
        kotlin.jvm.internal.q.g(kClass, "kClass");
        kotlin.jvm.internal.q.g(provider, "provider");
    }

    @Override // lc.h
    public void b(Pb.c baseClass, Pb.c actualClass, p069ec.b actualSerializer) {
        kotlin.jvm.internal.q.g(baseClass, "baseClass");
        kotlin.jvm.internal.q.g(actualClass, "actualClass");
        kotlin.jvm.internal.q.g(actualSerializer, "actualSerializer");
        p097gc.e descriptor = actualSerializer.getDescriptor();
        g(descriptor, actualClass);
        if (this.f30917a) {
            return;
        }
        f(descriptor, actualClass);
    }

    @Override // lc.h
    public void c(Pb.c baseClass, Function1 defaultSerializerProvider) {
        kotlin.jvm.internal.q.g(baseClass, "baseClass");
        kotlin.jvm.internal.q.g(defaultSerializerProvider, "defaultSerializerProvider");
    }

    @Override // lc.h
    public void d(Pb.c baseClass, Function1 defaultDeserializerProvider) {
        kotlin.jvm.internal.q.g(baseClass, "baseClass");
        kotlin.jvm.internal.q.g(defaultDeserializerProvider, "defaultDeserializerProvider");
    }

    @Override // lc.h
    public void e(Pb.c cVar, p069ec.b bVar) {
        lc.h.a.a(this, cVar, bVar);
    }
}
