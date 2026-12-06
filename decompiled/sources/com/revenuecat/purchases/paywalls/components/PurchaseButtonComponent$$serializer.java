package com.revenuecat.purchases.paywalls.components;

import com.facebook.react.devsupport.StackTraceHelper;
import ic.C;
import ic.C2038b0;
import ic.k0;
import io.sentry.protocol.Request;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p083fc.a;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class PurchaseButtonComponent$$serializer implements C {
    public static final PurchaseButtonComponent$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PurchaseButtonComponent$$serializer purchaseButtonComponent$$serializer = new PurchaseButtonComponent$$serializer();
        INSTANCE = purchaseButtonComponent$$serializer;
        C2038b0 c2038b0 = new C2038b0("purchase_button", purchaseButtonComponent$$serializer, 3);
        c2038b0.l(StackTraceHelper.STACK_KEY, false);
        c2038b0.l("action", true);
        c2038b0.l(Request.JsonKeys.METHOD, true);
        descriptor = c2038b0;
    }

    private PurchaseButtonComponent$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{StackComponent$$serializer.INSTANCE, a.p(ActionDeserializer.INSTANCE), a.p(PurchaseButtonMethodDeserializer.INSTANCE)};
    }

    @Override // p069ec.a
    public PurchaseButtonComponent deserialize(e decoder) {
        int i10;
        StackComponent stackComponent;
        PurchaseButtonComponent.Action action;
        PurchaseButtonComponent.Method method;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        StackComponent stackComponent2 = null;
        if (cVarB.o()) {
            StackComponent stackComponent3 = (StackComponent) cVarB.C(descriptor2, 0, StackComponent$$serializer.INSTANCE, null);
            PurchaseButtonComponent.Action action2 = (PurchaseButtonComponent.Action) cVarB.j(descriptor2, 1, ActionDeserializer.INSTANCE, null);
            stackComponent = stackComponent3;
            method = (PurchaseButtonComponent.Method) cVarB.j(descriptor2, 2, PurchaseButtonMethodDeserializer.INSTANCE, null);
            action = action2;
            i10 = 7;
        } else {
            boolean z10 = true;
            int i11 = 0;
            PurchaseButtonComponent.Action action3 = null;
            PurchaseButtonComponent.Method method2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    stackComponent2 = (StackComponent) cVarB.C(descriptor2, 0, StackComponent$$serializer.INSTANCE, stackComponent2);
                    i11 |= 1;
                } else if (iQ == 1) {
                    action3 = (PurchaseButtonComponent.Action) cVarB.j(descriptor2, 1, ActionDeserializer.INSTANCE, action3);
                    i11 |= 2;
                } else {
                    if (iQ != 2) {
                        throw new j(iQ);
                    }
                    method2 = (PurchaseButtonComponent.Method) cVarB.j(descriptor2, 2, PurchaseButtonMethodDeserializer.INSTANCE, method2);
                    i11 |= 4;
                }
            }
            i10 = i11;
            stackComponent = stackComponent2;
            action = action3;
            method = method2;
        }
        cVarB.c(descriptor2);
        return new PurchaseButtonComponent(i10, stackComponent, action, method, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PurchaseButtonComponent value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PurchaseButtonComponent.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
