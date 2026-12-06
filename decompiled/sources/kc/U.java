package kc;

import ic.AbstractC2037b;
import java.lang.annotation.Annotation;
import jc.EnumC2153a;

/* JADX INFO: loaded from: classes3.dex */
public abstract class U {

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30916a;

        static {
            int[] iArr = new int[EnumC2153a.values().length];
            try {
                iArr[EnumC2153a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2153a.POLYMORPHIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2153a.ALL_JSON_OBJECTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f30916a = iArr;
        }
    }

    public static final void b(p097gc.i kind) {
        kotlin.jvm.internal.q.g(kind, "kind");
        if (kind instanceof gc.i.b) {
            throw new IllegalStateException("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        }
        if (kind instanceof p097gc.d) {
            throw new IllegalStateException("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        }
        if (kind instanceof p097gc.c) {
            throw new IllegalStateException("Actual serializer for polymorphic cannot be polymorphic itself");
        }
    }

    public static final String c(p097gc.e eVar, jc.b json) {
        kotlin.jvm.internal.q.g(eVar, "<this>");
        kotlin.jvm.internal.q.g(json, "json");
        for (Annotation annotation : eVar.getAnnotations()) {
            if (annotation instanceof jc.f) {
                return ((jc.f) annotation).discriminator();
            }
        }
        return json.f().d();
    }

    public static final Object d(jc.h hVar, p069ec.a deserializer) {
        jc.y yVarO;
        kotlin.jvm.internal.q.g(hVar, "<this>");
        kotlin.jvm.internal.q.g(deserializer, "deserializer");
        if (!(deserializer instanceof AbstractC2037b) || hVar.d().f().o()) {
            return deserializer.deserialize(hVar);
        }
        String strC = c(deserializer.getDescriptor(), hVar.d());
        jc.i iVarG = hVar.g();
        p097gc.e descriptor = deserializer.getDescriptor();
        if (!(iVarG instanceof jc.v)) {
            throw F.e(-1, "Expected " + kotlin.jvm.internal.K.b(jc.v.class) + " as the serialized body of " + descriptor.i() + ", but had " + kotlin.jvm.internal.K.b(iVarG.getClass()));
        }
        jc.v vVar = (jc.v) iVarG;
        jc.i iVar = (jc.i) vVar.get(strC);
        try {
            p069ec.a aVarA = p069ec.d.a((AbstractC2037b) deserializer, hVar, (iVar == null || (yVarO = jc.j.o(iVar)) == null) ? null : jc.j.f(yVarO));
            kotlin.jvm.internal.q.e(aVarA, "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.decodeSerializableValuePolymorphic>");
            return b0.b(hVar.d(), strC, vVar, aVarA);
        } catch (p069ec.g e10) {
            String message = e10.getMessage();
            kotlin.jvm.internal.q.d(message);
            throw F.f(-1, message, vVar.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(p069ec.h hVar, p069ec.h hVar2, String str) {
        if ((hVar instanceof p069ec.e) && ic.I.a(hVar2.getDescriptor()).contains(str)) {
            String strI = hVar.getDescriptor().i();
            throw new IllegalStateException(("Sealed class '" + hVar2.getDescriptor().i() + "' cannot be serialized as base class '" + strI + "' because it has property name that conflicts with JSON class discriminator '" + str + "'. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism").toString());
        }
    }
}
