package com.revenuecat.purchases.paywalls.components.properties;

import com.revenuecat.purchases.utils.serializers.URLSerializer;
import ic.C;
import ic.C2038b0;
import ic.w0;
import java.net.URL;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;
import p293vb.z;

/* JADX INFO: loaded from: classes2.dex */
public final class ImageUrls$$serializer implements C {
    public static final ImageUrls$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        ImageUrls$$serializer imageUrls$$serializer = new ImageUrls$$serializer();
        INSTANCE = imageUrls$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.properties.ImageUrls", imageUrls$$serializer, 5);
        c2038b0.l("original", false);
        c2038b0.l("webp", false);
        c2038b0.l("webp_low_res", false);
        c2038b0.l("width", false);
        c2038b0.l("height", false);
        descriptor = c2038b0;
    }

    private ImageUrls$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        URLSerializer uRLSerializer = URLSerializer.INSTANCE;
        w0 w0Var = w0.f29781a;
        return new b[]{uRLSerializer, uRLSerializer, uRLSerializer, w0Var, w0Var};
    }

    @Override // p069ec.a
    public ImageUrls deserialize(e decoder) {
        int i10;
        URL url;
        URL url2;
        URL url3;
        z zVar;
        z zVar2;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        URL url4 = null;
        if (cVarB.o()) {
            URLSerializer uRLSerializer = URLSerializer.INSTANCE;
            URL url5 = (URL) cVarB.C(descriptor2, 0, uRLSerializer, null);
            URL url6 = (URL) cVarB.C(descriptor2, 1, uRLSerializer, null);
            URL url7 = (URL) cVarB.C(descriptor2, 2, uRLSerializer, null);
            w0 w0Var = w0.f29781a;
            url3 = url7;
            zVar = (z) cVarB.C(descriptor2, 3, w0Var, null);
            zVar2 = (z) cVarB.C(descriptor2, 4, w0Var, null);
            i10 = 31;
            url2 = url6;
            url = url5;
        } else {
            boolean z10 = true;
            int i11 = 0;
            URL url8 = null;
            URL url9 = null;
            z zVar3 = null;
            z zVar4 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    url4 = (URL) cVarB.C(descriptor2, 0, URLSerializer.INSTANCE, url4);
                    i11 |= 1;
                } else if (iQ == 1) {
                    url8 = (URL) cVarB.C(descriptor2, 1, URLSerializer.INSTANCE, url8);
                    i11 |= 2;
                } else if (iQ == 2) {
                    url9 = (URL) cVarB.C(descriptor2, 2, URLSerializer.INSTANCE, url9);
                    i11 |= 4;
                } else if (iQ == 3) {
                    zVar3 = (z) cVarB.C(descriptor2, 3, w0.f29781a, zVar3);
                    i11 |= 8;
                } else {
                    if (iQ != 4) {
                        throw new j(iQ);
                    }
                    zVar4 = (z) cVarB.C(descriptor2, 4, w0.f29781a, zVar4);
                    i11 |= 16;
                }
            }
            i10 = i11;
            url = url4;
            url2 = url8;
            url3 = url9;
            zVar = zVar3;
            zVar2 = zVar4;
        }
        cVarB.c(descriptor2);
        return new ImageUrls(i10, url, url2, url3, zVar, zVar2, null, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, ImageUrls value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        ImageUrls.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
