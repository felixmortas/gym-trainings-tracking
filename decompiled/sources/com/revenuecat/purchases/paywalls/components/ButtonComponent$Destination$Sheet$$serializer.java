package com.revenuecat.purchases.paywalls.components;

import com.facebook.react.devsupport.StackTraceHelper;
import com.revenuecat.purchases.paywalls.components.properties.Size;
import com.revenuecat.purchases.paywalls.components.properties.Size$$serializer;
import ic.C;
import ic.C2038b0;
import ic.C2046h;
import ic.o0;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p083fc.a;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class ButtonComponent$Destination$Sheet$$serializer implements C {
    public static final ButtonComponent$Destination$Sheet$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        ButtonComponent$Destination$Sheet$$serializer buttonComponent$Destination$Sheet$$serializer = new ButtonComponent$Destination$Sheet$$serializer();
        INSTANCE = buttonComponent$Destination$Sheet$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.ButtonComponent.Destination.Sheet", buttonComponent$Destination$Sheet$$serializer, 5);
        c2038b0.l("id", false);
        c2038b0.l("name", false);
        c2038b0.l(StackTraceHelper.STACK_KEY, false);
        c2038b0.l("background_blur", false);
        c2038b0.l(RRWebVideoEvent.JsonKeys.SIZE, false);
        descriptor = c2038b0;
    }

    private ButtonComponent$Destination$Sheet$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        o0 o0Var = o0.f29743a;
        return new b[]{o0Var, a.p(o0Var), StackComponent$$serializer.INSTANCE, C2046h.f29720a, a.p(Size$$serializer.INSTANCE)};
    }

    @Override // p069ec.a
    public ButtonComponent.Destination.Sheet deserialize(e decoder) {
        boolean zI;
        int i10;
        String str;
        String str2;
        StackComponent stackComponent;
        Size size;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        if (cVarB.o()) {
            String strP = cVarB.p(descriptor2, 0);
            String str3 = (String) cVarB.j(descriptor2, 1, o0.f29743a, null);
            StackComponent stackComponent2 = (StackComponent) cVarB.C(descriptor2, 2, StackComponent$$serializer.INSTANCE, null);
            str = strP;
            zI = cVarB.i(descriptor2, 3);
            size = (Size) cVarB.j(descriptor2, 4, Size$$serializer.INSTANCE, null);
            stackComponent = stackComponent2;
            str2 = str3;
            i10 = 31;
        } else {
            boolean z10 = true;
            boolean zI2 = false;
            String strP2 = null;
            String str4 = null;
            StackComponent stackComponent3 = null;
            Size size2 = null;
            int i11 = 0;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    strP2 = cVarB.p(descriptor2, 0);
                    i11 |= 1;
                } else if (iQ == 1) {
                    str4 = (String) cVarB.j(descriptor2, 1, o0.f29743a, str4);
                    i11 |= 2;
                } else if (iQ == 2) {
                    stackComponent3 = (StackComponent) cVarB.C(descriptor2, 2, StackComponent$$serializer.INSTANCE, stackComponent3);
                    i11 |= 4;
                } else if (iQ == 3) {
                    zI2 = cVarB.i(descriptor2, 3);
                    i11 |= 8;
                } else {
                    if (iQ != 4) {
                        throw new j(iQ);
                    }
                    size2 = (Size) cVarB.j(descriptor2, 4, Size$$serializer.INSTANCE, size2);
                    i11 |= 16;
                }
            }
            zI = zI2;
            i10 = i11;
            str = strP2;
            str2 = str4;
            stackComponent = stackComponent3;
            size = size2;
        }
        cVarB.c(descriptor2);
        return new ButtonComponent.Destination.Sheet(i10, str, str2, stackComponent, zI, size, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, ButtonComponent.Destination.Sheet value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        ButtonComponent.Destination.Sheet.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
