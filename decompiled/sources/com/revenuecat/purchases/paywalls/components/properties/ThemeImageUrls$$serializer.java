package com.revenuecat.purchases.paywalls.components.properties;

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
public final class ThemeImageUrls$$serializer implements C {
    public static final ThemeImageUrls$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        ThemeImageUrls$$serializer themeImageUrls$$serializer = new ThemeImageUrls$$serializer();
        INSTANCE = themeImageUrls$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.properties.ThemeImageUrls", themeImageUrls$$serializer, 2);
        c2038b0.l("light", false);
        c2038b0.l("dark", true);
        descriptor = c2038b0;
    }

    private ThemeImageUrls$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        ImageUrls$$serializer imageUrls$$serializer = ImageUrls$$serializer.INSTANCE;
        return new b[]{imageUrls$$serializer, a.p(imageUrls$$serializer)};
    }

    @Override // p069ec.a
    public ThemeImageUrls deserialize(e decoder) {
        ImageUrls imageUrls;
        int i10;
        ImageUrls imageUrls2;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        if (cVarB.o()) {
            ImageUrls$$serializer imageUrls$$serializer = ImageUrls$$serializer.INSTANCE;
            imageUrls2 = (ImageUrls) cVarB.C(descriptor2, 0, imageUrls$$serializer, null);
            imageUrls = (ImageUrls) cVarB.j(descriptor2, 1, imageUrls$$serializer, null);
            i10 = 3;
        } else {
            boolean z10 = true;
            int i11 = 0;
            imageUrls = null;
            ImageUrls imageUrls3 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    imageUrls3 = (ImageUrls) cVarB.C(descriptor2, 0, ImageUrls$$serializer.INSTANCE, imageUrls3);
                    i11 |= 1;
                } else {
                    if (iQ != 1) {
                        throw new j(iQ);
                    }
                    imageUrls = (ImageUrls) cVarB.j(descriptor2, 1, ImageUrls$$serializer.INSTANCE, imageUrls);
                    i11 |= 2;
                }
            }
            i10 = i11;
            imageUrls2 = imageUrls3;
        }
        cVarB.c(descriptor2);
        return new ThemeImageUrls(i10, imageUrls2, imageUrls, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, ThemeImageUrls value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        ThemeImageUrls.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
