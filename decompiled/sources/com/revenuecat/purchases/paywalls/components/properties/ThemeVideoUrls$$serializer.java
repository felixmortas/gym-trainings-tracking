package com.revenuecat.purchases.paywalls.components.properties;

import ic.C;
import ic.C2038b0;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p083fc.a;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class ThemeVideoUrls$$serializer implements C {
    public static final ThemeVideoUrls$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        ThemeVideoUrls$$serializer themeVideoUrls$$serializer = new ThemeVideoUrls$$serializer();
        INSTANCE = themeVideoUrls$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.properties.ThemeVideoUrls", themeVideoUrls$$serializer, 2);
        c2038b0.l("light", false);
        c2038b0.l("dark", false);
        descriptor = c2038b0;
    }

    private ThemeVideoUrls$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        VideoUrls$$serializer videoUrls$$serializer = VideoUrls$$serializer.INSTANCE;
        return new b[]{videoUrls$$serializer, a.p(videoUrls$$serializer)};
    }

    @Override // p069ec.a
    public ThemeVideoUrls deserialize(e decoder) {
        VideoUrls videoUrls;
        int i10;
        VideoUrls videoUrls2;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        if (cVarB.o()) {
            VideoUrls$$serializer videoUrls$$serializer = VideoUrls$$serializer.INSTANCE;
            videoUrls2 = (VideoUrls) cVarB.C(descriptor2, 0, videoUrls$$serializer, null);
            videoUrls = (VideoUrls) cVarB.j(descriptor2, 1, videoUrls$$serializer, null);
            i10 = 3;
        } else {
            boolean z10 = true;
            int i11 = 0;
            videoUrls = null;
            VideoUrls videoUrls3 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    videoUrls3 = (VideoUrls) cVarB.C(descriptor2, 0, VideoUrls$$serializer.INSTANCE, videoUrls3);
                    i11 |= 1;
                } else {
                    if (iQ != 1) {
                        throw new j(iQ);
                    }
                    videoUrls = (VideoUrls) cVarB.j(descriptor2, 1, VideoUrls$$serializer.INSTANCE, videoUrls);
                    i11 |= 2;
                }
            }
            i10 = i11;
            videoUrls2 = videoUrls3;
        }
        cVarB.c(descriptor2);
        return new ThemeVideoUrls(i10, videoUrls2, videoUrls, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, ThemeVideoUrls value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        ThemeVideoUrls.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
