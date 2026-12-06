package com.revenuecat.purchases.paywalls.components.properties;

import com.revenuecat.purchases.models.Checksum;
import com.revenuecat.purchases.models.Checksum$$serializer;
import com.revenuecat.purchases.utils.serializers.URLSerializer;
import ic.C;
import ic.C2038b0;
import ic.w0;
import java.net.URL;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p083fc.a;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;
import p293vb.z;

/* JADX INFO: loaded from: classes2.dex */
public final class VideoUrls$$serializer implements C {
    public static final VideoUrls$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        VideoUrls$$serializer videoUrls$$serializer = new VideoUrls$$serializer();
        INSTANCE = videoUrls$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.properties.VideoUrls", videoUrls$$serializer, 6);
        c2038b0.l("width", false);
        c2038b0.l("height", false);
        c2038b0.l("url", false);
        c2038b0.l("checksum", true);
        c2038b0.l("url_low_res", true);
        c2038b0.l("checksum_low_res", true);
        descriptor = c2038b0;
    }

    private VideoUrls$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        URLSerializer uRLSerializer = URLSerializer.INSTANCE;
        Checksum$$serializer checksum$$serializer = Checksum$$serializer.INSTANCE;
        b bVarP = a.p(checksum$$serializer);
        b bVarP2 = a.p(uRLSerializer);
        b bVarP3 = a.p(checksum$$serializer);
        w0 w0Var = w0.f29781a;
        return new b[]{w0Var, w0Var, uRLSerializer, bVarP, bVarP2, bVarP3};
    }

    @Override // p069ec.a
    public VideoUrls deserialize(e decoder) {
        int i10;
        z zVar;
        z zVar2;
        URL url;
        Checksum checksum;
        URL url2;
        Checksum checksum2;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        int i11 = 5;
        z zVar3 = null;
        if (cVarB.o()) {
            w0 w0Var = w0.f29781a;
            z zVar4 = (z) cVarB.C(descriptor2, 0, w0Var, null);
            z zVar5 = (z) cVarB.C(descriptor2, 1, w0Var, null);
            URLSerializer uRLSerializer = URLSerializer.INSTANCE;
            URL url3 = (URL) cVarB.C(descriptor2, 2, uRLSerializer, null);
            Checksum$$serializer checksum$$serializer = Checksum$$serializer.INSTANCE;
            Checksum checksum3 = (Checksum) cVarB.j(descriptor2, 3, checksum$$serializer, null);
            URL url4 = (URL) cVarB.j(descriptor2, 4, uRLSerializer, null);
            zVar2 = zVar5;
            checksum2 = (Checksum) cVarB.j(descriptor2, 5, checksum$$serializer, null);
            checksum = checksum3;
            url2 = url4;
            url = url3;
            i10 = 63;
            zVar = zVar4;
        } else {
            boolean z10 = true;
            int i12 = 0;
            z zVar6 = null;
            URL url5 = null;
            Checksum checksum4 = null;
            URL url6 = null;
            Checksum checksum5 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        z10 = false;
                        i11 = 5;
                        break;
                    case 0:
                        zVar3 = (z) cVarB.C(descriptor2, 0, w0.f29781a, zVar3);
                        i12 |= 1;
                        i11 = 5;
                        break;
                    case 1:
                        zVar6 = (z) cVarB.C(descriptor2, 1, w0.f29781a, zVar6);
                        i12 |= 2;
                        break;
                    case 2:
                        url5 = (URL) cVarB.C(descriptor2, 2, URLSerializer.INSTANCE, url5);
                        i12 |= 4;
                        break;
                    case 3:
                        checksum4 = (Checksum) cVarB.j(descriptor2, 3, Checksum$$serializer.INSTANCE, checksum4);
                        i12 |= 8;
                        break;
                    case 4:
                        url6 = (URL) cVarB.j(descriptor2, 4, URLSerializer.INSTANCE, url6);
                        i12 |= 16;
                        break;
                    case 5:
                        checksum5 = (Checksum) cVarB.j(descriptor2, i11, Checksum$$serializer.INSTANCE, checksum5);
                        i12 |= 32;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            i10 = i12;
            zVar = zVar3;
            zVar2 = zVar6;
            url = url5;
            checksum = checksum4;
            url2 = url6;
            checksum2 = checksum5;
        }
        cVarB.c(descriptor2);
        return new VideoUrls(i10, zVar, zVar2, url, checksum, url2, checksum2, null, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, VideoUrls value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        VideoUrls.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
