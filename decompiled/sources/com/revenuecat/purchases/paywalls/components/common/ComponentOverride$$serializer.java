package com.revenuecat.purchases.paywalls.components.common;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.revenuecat.purchases.paywalls.components.PartialComponent;
import ic.C;
import ic.C2038b0;
import ic.k0;
import java.util.List;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class ComponentOverride$$serializer<T> implements C {
    private final /* synthetic */ C2038b0 descriptor;
    private final /* synthetic */ b typeSerial0;

    private ComponentOverride$$serializer() {
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.common.ComponentOverride", this, 2);
        c2038b0.l("conditions", false);
        c2038b0.l(DiagnosticsEntry.PROPERTIES_KEY, false);
        this.descriptor = c2038b0;
    }

    private final b getTypeSerial0() {
        return this.typeSerial0;
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{ComponentOverride.$childSerializers[0], this.typeSerial0};
    }

    @Override // p069ec.a
    public ComponentOverride<T> deserialize(e decoder) {
        List list;
        PartialComponent partialComponent;
        int i10;
        q.g(decoder, "decoder");
        p097gc.e descriptor = getDescriptor();
        c cVarB = decoder.b(descriptor);
        b[] bVarArr = ComponentOverride.$childSerializers;
        k0 k0Var = null;
        if (cVarB.o()) {
            list = (List) cVarB.C(descriptor, 0, bVarArr[0], null);
            partialComponent = (PartialComponent) cVarB.C(descriptor, 1, this.typeSerial0, null);
            i10 = 3;
        } else {
            boolean z10 = true;
            int i11 = 0;
            List list2 = null;
            PartialComponent partialComponent2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    list2 = (List) cVarB.C(descriptor, 0, bVarArr[0], list2);
                    i11 |= 1;
                } else {
                    if (iQ != 1) {
                        throw new j(iQ);
                    }
                    partialComponent2 = (PartialComponent) cVarB.C(descriptor, 1, this.typeSerial0, partialComponent2);
                    i11 |= 2;
                }
            }
            list = list2;
            partialComponent = partialComponent2;
            i10 = i11;
        }
        cVarB.c(descriptor);
        return new ComponentOverride<>(i10, list, partialComponent, k0Var);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return this.descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, ComponentOverride<T> value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor = getDescriptor();
        d dVarB = encoder.b(descriptor);
        ComponentOverride.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor, this.typeSerial0);
        dVarB.c(descriptor);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return new b[]{this.typeSerial0};
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ComponentOverride$$serializer(b typeSerial0) {
        this();
        q.g(typeSerial0, "typeSerial0");
        this.typeSerial0 = typeSerial0;
    }
}
