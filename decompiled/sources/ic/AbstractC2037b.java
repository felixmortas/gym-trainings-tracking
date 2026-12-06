package ic;

/* JADX INFO: renamed from: ic.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2037b implements p069ec.b {
    /* JADX INFO: Access modifiers changed from: private */
    public final Object b(p111hc.c cVar) {
        return hc.c.a.c(cVar, getDescriptor(), 1, p069ec.d.a(this, cVar, cVar.p(getDescriptor(), 0)), null, 8, null);
    }

    public p069ec.a c(p111hc.c decoder, String str) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        return decoder.a().d(e(), str);
    }

    public p069ec.h d(p111hc.f encoder, Object value) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        kotlin.jvm.internal.q.g(value, "value");
        return encoder.a().e(e(), value);
    }

    @Override // p069ec.a
    public final Object deserialize(p111hc.e decoder) {
        Object objB;
        kotlin.jvm.internal.q.g(decoder, "decoder");
        p097gc.e descriptor = getDescriptor();
        p111hc.c cVarB = decoder.b(descriptor);
        kotlin.jvm.internal.J j10 = new kotlin.jvm.internal.J();
        if (cVarB.o()) {
            objB = b(cVarB);
        } else {
            Object objC = null;
            while (true) {
                int iQ = cVarB.q(getDescriptor());
                if (iQ == -1) {
                    if (objC != null) {
                        kotlin.jvm.internal.q.e(objC, "null cannot be cast to non-null type T of kotlinx.serialization.internal.AbstractPolymorphicSerializer.deserialize$lambda$3");
                        objB = objC;
                        break;
                    }
                    throw new IllegalArgumentException(("Polymorphic value has not been read for class " + ((String) j10.f30994a)).toString());
                }
                if (iQ == 0) {
                    j10.f30994a = cVarB.p(getDescriptor(), iQ);
                } else {
                    if (iQ != 1) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Invalid index in polymorphic deserialization of ");
                        String str = (String) j10.f30994a;
                        if (str == null) {
                            str = "unknown class";
                        }
                        sb2.append(str);
                        sb2.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                        sb2.append(iQ);
                        throw new p069ec.g(sb2.toString());
                    }
                    Object obj = j10.f30994a;
                    if (obj == null) {
                        throw new IllegalArgumentException("Cannot read polymorphic value before its type token");
                    }
                    j10.f30994a = obj;
                    objC = hc.c.a.c(cVarB, getDescriptor(), iQ, p069ec.d.a(this, cVarB, (String) obj), null, 8, null);
                }
            }
        }
        cVarB.c(descriptor);
        return objB;
    }

    public abstract Pb.c e();

    @Override // p069ec.h
    public final void serialize(p111hc.f encoder, Object value) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        kotlin.jvm.internal.q.g(value, "value");
        p069ec.h hVarB = p069ec.d.b(this, encoder, value);
        p097gc.e descriptor = getDescriptor();
        p111hc.d dVarB = encoder.b(descriptor);
        dVarB.j(getDescriptor(), 0, hVarB.getDescriptor().i());
        p097gc.e descriptor2 = getDescriptor();
        kotlin.jvm.internal.q.e(hVarB, "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        dVarB.e(descriptor2, 1, hVarB, value);
        dVarB.c(descriptor);
    }
}
