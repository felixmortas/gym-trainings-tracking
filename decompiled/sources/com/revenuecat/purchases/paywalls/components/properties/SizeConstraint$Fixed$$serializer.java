package com.revenuecat.purchases.paywalls.components.properties;

import ic.C;
import ic.C2038b0;
import ic.w0;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;
import p293vb.z;

/* JADX INFO: loaded from: classes2.dex */
public final class SizeConstraint$Fixed$$serializer implements C {
    public static final SizeConstraint$Fixed$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        SizeConstraint$Fixed$$serializer sizeConstraint$Fixed$$serializer = new SizeConstraint$Fixed$$serializer();
        INSTANCE = sizeConstraint$Fixed$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.properties.SizeConstraint.Fixed", sizeConstraint$Fixed$$serializer, 1);
        c2038b0.l("value", false);
        descriptor = c2038b0;
    }

    private SizeConstraint$Fixed$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{w0.f29781a};
    }

    @Override // p069ec.a
    public SizeConstraint.Fixed deserialize(e decoder) {
        z zVar;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        int i10 = 1;
        if (cVarB.o()) {
            zVar = (z) cVarB.C(descriptor2, 0, w0.f29781a, null);
        } else {
            boolean z10 = true;
            int i11 = 0;
            zVar = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else {
                    if (iQ != 0) {
                        throw new j(iQ);
                    }
                    zVar = (z) cVarB.C(descriptor2, 0, w0.f29781a, zVar);
                    i11 = 1;
                }
            }
            i10 = i11;
        }
        cVarB.c(descriptor2);
        return new SizeConstraint.Fixed(i10, zVar, null, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, SizeConstraint.Fixed value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        dVarB.e(descriptor2, 0, w0.f29781a, z.a(value.value));
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
