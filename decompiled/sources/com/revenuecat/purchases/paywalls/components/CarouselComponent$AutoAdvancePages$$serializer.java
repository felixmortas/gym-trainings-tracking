package com.revenuecat.purchases.paywalls.components;

import ic.C;
import ic.C2038b0;
import ic.H;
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
public final class CarouselComponent$AutoAdvancePages$$serializer implements C {
    public static final CarouselComponent$AutoAdvancePages$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        CarouselComponent$AutoAdvancePages$$serializer carouselComponent$AutoAdvancePages$$serializer = new CarouselComponent$AutoAdvancePages$$serializer();
        INSTANCE = carouselComponent$AutoAdvancePages$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.CarouselComponent.AutoAdvancePages", carouselComponent$AutoAdvancePages$$serializer, 3);
        c2038b0.l("ms_time_per_page", false);
        c2038b0.l("ms_transition_time", false);
        c2038b0.l("transition_type", true);
        descriptor = c2038b0;
    }

    private CarouselComponent$AutoAdvancePages$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b bVarP = a.p(CarouselTransitionTypeDeserializer.INSTANCE);
        H h10 = H.f29665a;
        return new b[]{h10, h10, bVarP};
    }

    @Override // p069ec.a
    public CarouselComponent.AutoAdvancePages deserialize(e decoder) {
        int iF;
        int i10;
        int i11;
        CarouselComponent.AutoAdvancePages.TransitionType transitionType;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        if (cVarB.o()) {
            iF = cVarB.F(descriptor2, 0);
            int iF2 = cVarB.F(descriptor2, 1);
            transitionType = (CarouselComponent.AutoAdvancePages.TransitionType) cVarB.j(descriptor2, 2, CarouselTransitionTypeDeserializer.INSTANCE, null);
            i10 = iF2;
            i11 = 7;
        } else {
            boolean z10 = true;
            iF = 0;
            int i12 = 0;
            CarouselComponent.AutoAdvancePages.TransitionType transitionType2 = null;
            int iF3 = 0;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    iF = cVarB.F(descriptor2, 0);
                    i12 |= 1;
                } else if (iQ == 1) {
                    iF3 = cVarB.F(descriptor2, 1);
                    i12 |= 2;
                } else {
                    if (iQ != 2) {
                        throw new j(iQ);
                    }
                    transitionType2 = (CarouselComponent.AutoAdvancePages.TransitionType) cVarB.j(descriptor2, 2, CarouselTransitionTypeDeserializer.INSTANCE, transitionType2);
                    i12 |= 4;
                }
            }
            i10 = iF3;
            i11 = i12;
            transitionType = transitionType2;
        }
        int i13 = iF;
        cVarB.c(descriptor2);
        return new CarouselComponent.AutoAdvancePages(i11, i13, i10, transitionType, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, CarouselComponent.AutoAdvancePages value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        CarouselComponent.AutoAdvancePages.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
