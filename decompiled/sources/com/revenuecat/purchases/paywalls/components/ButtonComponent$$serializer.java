package com.revenuecat.purchases.paywalls.components;

import com.facebook.react.devsupport.StackTraceHelper;
import ic.C;
import ic.C2038b0;
import ic.k0;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p083fc.a;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class ButtonComponent$$serializer implements C {
    public static final ButtonComponent$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        ButtonComponent$$serializer buttonComponent$$serializer = new ButtonComponent$$serializer();
        INSTANCE = buttonComponent$$serializer;
        C2038b0 c2038b0 = new C2038b0("button", buttonComponent$$serializer, 3);
        c2038b0.l("action", false);
        c2038b0.l(StackTraceHelper.STACK_KEY, false);
        c2038b0.l("transition", true);
        descriptor = c2038b0;
    }

    private ButtonComponent$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{ActionSerializer.INSTANCE, StackComponent$$serializer.INSTANCE, a.p(PaywallTransition$$serializer.INSTANCE)};
    }

    @Override // p069ec.a
    public ButtonComponent deserialize(e decoder) {
        int i10;
        ButtonComponent.Action action;
        StackComponent stackComponent;
        PaywallTransition paywallTransition;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        ButtonComponent.Action action2 = null;
        if (cVarB.o()) {
            ButtonComponent.Action action3 = (ButtonComponent.Action) cVarB.C(descriptor2, 0, ActionSerializer.INSTANCE, null);
            StackComponent stackComponent2 = (StackComponent) cVarB.C(descriptor2, 1, StackComponent$$serializer.INSTANCE, null);
            action = action3;
            paywallTransition = (PaywallTransition) cVarB.j(descriptor2, 2, PaywallTransition$$serializer.INSTANCE, null);
            stackComponent = stackComponent2;
            i10 = 7;
        } else {
            boolean z10 = true;
            int i11 = 0;
            StackComponent stackComponent3 = null;
            PaywallTransition paywallTransition2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    action2 = (ButtonComponent.Action) cVarB.C(descriptor2, 0, ActionSerializer.INSTANCE, action2);
                    i11 |= 1;
                } else if (iQ == 1) {
                    stackComponent3 = (StackComponent) cVarB.C(descriptor2, 1, StackComponent$$serializer.INSTANCE, stackComponent3);
                    i11 |= 2;
                } else {
                    if (iQ != 2) {
                        throw new j(iQ);
                    }
                    paywallTransition2 = (PaywallTransition) cVarB.j(descriptor2, 2, PaywallTransition$$serializer.INSTANCE, paywallTransition2);
                    i11 |= 4;
                }
            }
            i10 = i11;
            action = action2;
            stackComponent = stackComponent3;
            paywallTransition = paywallTransition2;
        }
        cVarB.c(descriptor2);
        return new ButtonComponent(i10, action, stackComponent, paywallTransition, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, ButtonComponent value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        ButtonComponent.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
