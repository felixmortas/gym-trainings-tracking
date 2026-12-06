package com.revenuecat.purchases.paywalls.components;

import com.facebook.react.devsupport.StackTraceHelper;
import ic.C;
import ic.C2038b0;
import ic.H;
import ic.o0;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class TabControlButtonComponent$$serializer implements C {
    public static final TabControlButtonComponent$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        TabControlButtonComponent$$serializer tabControlButtonComponent$$serializer = new TabControlButtonComponent$$serializer();
        INSTANCE = tabControlButtonComponent$$serializer;
        C2038b0 c2038b0 = new C2038b0("tab_control_button", tabControlButtonComponent$$serializer, 3);
        c2038b0.l("tab_index", false);
        c2038b0.l("tab_id", false);
        c2038b0.l(StackTraceHelper.STACK_KEY, false);
        descriptor = c2038b0;
    }

    private TabControlButtonComponent$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{H.f29665a, o0.f29743a, StackComponent$$serializer.INSTANCE};
    }

    @Override // p069ec.a
    public TabControlButtonComponent deserialize(e decoder) {
        int iF;
        int i10;
        String str;
        StackComponent stackComponent;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        if (cVarB.o()) {
            iF = cVarB.F(descriptor2, 0);
            String strP = cVarB.p(descriptor2, 1);
            stackComponent = (StackComponent) cVarB.C(descriptor2, 2, StackComponent$$serializer.INSTANCE, null);
            str = strP;
            i10 = 7;
        } else {
            boolean z10 = true;
            iF = 0;
            String strP2 = null;
            StackComponent stackComponent2 = null;
            int i11 = 0;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    iF = cVarB.F(descriptor2, 0);
                    i11 |= 1;
                } else if (iQ == 1) {
                    strP2 = cVarB.p(descriptor2, 1);
                    i11 |= 2;
                } else {
                    if (iQ != 2) {
                        throw new j(iQ);
                    }
                    stackComponent2 = (StackComponent) cVarB.C(descriptor2, 2, StackComponent$$serializer.INSTANCE, stackComponent2);
                    i11 |= 4;
                }
            }
            i10 = i11;
            str = strP2;
            stackComponent = stackComponent2;
        }
        int i12 = iF;
        cVarB.c(descriptor2);
        return new TabControlButtonComponent(i10, i12, str, stackComponent, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, TabControlButtonComponent value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        TabControlButtonComponent.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
