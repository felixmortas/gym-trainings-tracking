package com.revenuecat.purchases.paywalls.components;

import ic.C;
import ic.C2038b0;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class ButtonComponent$Action$NavigateTo$$serializer implements C {
    public static final ButtonComponent$Action$NavigateTo$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        ButtonComponent$Action$NavigateTo$$serializer buttonComponent$Action$NavigateTo$$serializer = new ButtonComponent$Action$NavigateTo$$serializer();
        INSTANCE = buttonComponent$Action$NavigateTo$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.ButtonComponent.Action.NavigateTo", buttonComponent$Action$NavigateTo$$serializer, 1);
        c2038b0.l("destination", false);
        descriptor = c2038b0;
    }

    private ButtonComponent$Action$NavigateTo$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{ButtonComponent.Action.NavigateTo.$childSerializers[0]};
    }

    @Override // p069ec.a
    public ButtonComponent.Action.NavigateTo deserialize(e decoder) {
        ButtonComponent.Destination destination;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = ButtonComponent.Action.NavigateTo.$childSerializers;
        int i10 = 1;
        if (cVarB.o()) {
            destination = (ButtonComponent.Destination) cVarB.C(descriptor2, 0, bVarArr[0], null);
        } else {
            boolean z10 = true;
            int i11 = 0;
            ButtonComponent.Destination destination2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else {
                    if (iQ != 0) {
                        throw new j(iQ);
                    }
                    destination2 = (ButtonComponent.Destination) cVarB.C(descriptor2, 0, bVarArr[0], destination2);
                    i11 = 1;
                }
            }
            destination = destination2;
            i10 = i11;
        }
        cVarB.c(descriptor2);
        return new ButtonComponent.Action.NavigateTo(i10, destination, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, ButtonComponent.Action.NavigateTo value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        dVarB.e(descriptor2, 0, ButtonComponent.Action.NavigateTo.$childSerializers[0], value.destination);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
