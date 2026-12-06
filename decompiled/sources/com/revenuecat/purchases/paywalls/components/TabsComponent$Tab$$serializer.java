package com.revenuecat.purchases.paywalls.components;

import com.facebook.react.devsupport.StackTraceHelper;
import ic.C;
import ic.C2038b0;
import ic.o0;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class TabsComponent$Tab$$serializer implements C {
    public static final TabsComponent$Tab$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        TabsComponent$Tab$$serializer tabsComponent$Tab$$serializer = new TabsComponent$Tab$$serializer();
        INSTANCE = tabsComponent$Tab$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.TabsComponent.Tab", tabsComponent$Tab$$serializer, 2);
        c2038b0.l("id", false);
        c2038b0.l(StackTraceHelper.STACK_KEY, false);
        descriptor = c2038b0;
    }

    private TabsComponent$Tab$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{o0.f29743a, StackComponent$$serializer.INSTANCE};
    }

    @Override // p069ec.a
    public TabsComponent.Tab deserialize(e decoder) {
        String strP;
        StackComponent stackComponent;
        int i10;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        if (cVarB.o()) {
            strP = cVarB.p(descriptor2, 0);
            stackComponent = (StackComponent) cVarB.C(descriptor2, 1, StackComponent$$serializer.INSTANCE, null);
            i10 = 3;
        } else {
            boolean z10 = true;
            int i11 = 0;
            strP = null;
            StackComponent stackComponent2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    strP = cVarB.p(descriptor2, 0);
                    i11 |= 1;
                } else {
                    if (iQ != 1) {
                        throw new j(iQ);
                    }
                    stackComponent2 = (StackComponent) cVarB.C(descriptor2, 1, StackComponent$$serializer.INSTANCE, stackComponent2);
                    i11 |= 2;
                }
            }
            stackComponent = stackComponent2;
            i10 = i11;
        }
        cVarB.c(descriptor2);
        return new TabsComponent.Tab(i10, strP, stackComponent, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, TabsComponent.Tab value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        TabsComponent.Tab.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
