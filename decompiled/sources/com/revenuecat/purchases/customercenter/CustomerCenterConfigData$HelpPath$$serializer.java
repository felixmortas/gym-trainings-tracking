package com.revenuecat.purchases.customercenter;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import ic.C;
import ic.C2038b0;
import ic.k0;
import ic.o0;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p083fc.a;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class CustomerCenterConfigData$HelpPath$$serializer implements C {
    public static final CustomerCenterConfigData$HelpPath$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        CustomerCenterConfigData$HelpPath$$serializer customerCenterConfigData$HelpPath$$serializer = new CustomerCenterConfigData$HelpPath$$serializer();
        INSTANCE = customerCenterConfigData$HelpPath$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.HelpPath", customerCenterConfigData$HelpPath$$serializer, 8);
        c2038b0.l("id", false);
        c2038b0.l("title", false);
        c2038b0.l("type", false);
        c2038b0.l("promotional_offer", true);
        c2038b0.l("feedback_survey", true);
        c2038b0.l("url", true);
        c2038b0.l("open_method", true);
        c2038b0.l("action_identifier", true);
        descriptor = c2038b0;
    }

    private CustomerCenterConfigData$HelpPath$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b[] bVarArr = CustomerCenterConfigData.HelpPath.$childSerializers;
        o0 o0Var = o0.f29743a;
        return new b[]{o0Var, o0Var, bVarArr[2], a.p(CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.INSTANCE), a.p(CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer.INSTANCE), a.p(o0Var), a.p(bVarArr[6]), a.p(o0Var)};
    }

    @Override // p069ec.a
    public CustomerCenterConfigData.HelpPath deserialize(e decoder) {
        int i10;
        String str;
        CustomerCenterConfigData.HelpPath.OpenMethod openMethod;
        String str2;
        CustomerCenterConfigData.HelpPath.PathDetail.FeedbackSurvey feedbackSurvey;
        String str3;
        String str4;
        CustomerCenterConfigData.HelpPath.PathType pathType;
        CustomerCenterConfigData.HelpPath.PathDetail.PromotionalOffer promotionalOffer;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = CustomerCenterConfigData.HelpPath.$childSerializers;
        int i11 = 7;
        String strP = null;
        if (cVarB.o()) {
            String strP2 = cVarB.p(descriptor2, 0);
            String strP3 = cVarB.p(descriptor2, 1);
            CustomerCenterConfigData.HelpPath.PathType pathType2 = (CustomerCenterConfigData.HelpPath.PathType) cVarB.C(descriptor2, 2, bVarArr[2], null);
            CustomerCenterConfigData.HelpPath.PathDetail.PromotionalOffer promotionalOffer2 = (CustomerCenterConfigData.HelpPath.PathDetail.PromotionalOffer) cVarB.j(descriptor2, 3, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.INSTANCE, null);
            CustomerCenterConfigData.HelpPath.PathDetail.FeedbackSurvey feedbackSurvey2 = (CustomerCenterConfigData.HelpPath.PathDetail.FeedbackSurvey) cVarB.j(descriptor2, 4, CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer.INSTANCE, null);
            o0 o0Var = o0.f29743a;
            String str5 = (String) cVarB.j(descriptor2, 5, o0Var, null);
            openMethod = (CustomerCenterConfigData.HelpPath.OpenMethod) cVarB.j(descriptor2, 6, bVarArr[6], null);
            str3 = strP2;
            str = (String) cVarB.j(descriptor2, 7, o0Var, null);
            str2 = str5;
            promotionalOffer = promotionalOffer2;
            feedbackSurvey = feedbackSurvey2;
            i10 = 255;
            pathType = pathType2;
            str4 = strP3;
        } else {
            boolean z10 = true;
            int i12 = 0;
            String str6 = null;
            CustomerCenterConfigData.HelpPath.OpenMethod openMethod2 = null;
            String str7 = null;
            CustomerCenterConfigData.HelpPath.PathDetail.FeedbackSurvey feedbackSurvey3 = null;
            String strP4 = null;
            CustomerCenterConfigData.HelpPath.PathType pathType3 = null;
            CustomerCenterConfigData.HelpPath.PathDetail.PromotionalOffer promotionalOffer3 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        z10 = false;
                        break;
                    case 0:
                        i12 |= 1;
                        strP = cVarB.p(descriptor2, 0);
                        i11 = 7;
                        break;
                    case 1:
                        strP4 = cVarB.p(descriptor2, 1);
                        i12 |= 2;
                        i11 = 7;
                        break;
                    case 2:
                        pathType3 = (CustomerCenterConfigData.HelpPath.PathType) cVarB.C(descriptor2, 2, bVarArr[2], pathType3);
                        i12 |= 4;
                        i11 = 7;
                        break;
                    case 3:
                        promotionalOffer3 = (CustomerCenterConfigData.HelpPath.PathDetail.PromotionalOffer) cVarB.j(descriptor2, 3, CustomerCenterConfigData$HelpPath$PathDetail$PromotionalOffer$$serializer.INSTANCE, promotionalOffer3);
                        i12 |= 8;
                        i11 = 7;
                        break;
                    case 4:
                        feedbackSurvey3 = (CustomerCenterConfigData.HelpPath.PathDetail.FeedbackSurvey) cVarB.j(descriptor2, 4, CustomerCenterConfigData$HelpPath$PathDetail$FeedbackSurvey$$serializer.INSTANCE, feedbackSurvey3);
                        i12 |= 16;
                        i11 = 7;
                        break;
                    case 5:
                        str7 = (String) cVarB.j(descriptor2, 5, o0.f29743a, str7);
                        i12 |= 32;
                        break;
                    case 6:
                        openMethod2 = (CustomerCenterConfigData.HelpPath.OpenMethod) cVarB.j(descriptor2, 6, bVarArr[6], openMethod2);
                        i12 |= 64;
                        break;
                    case 7:
                        str6 = (String) cVarB.j(descriptor2, i11, o0.f29743a, str6);
                        i12 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            i10 = i12;
            str = str6;
            openMethod = openMethod2;
            str2 = str7;
            feedbackSurvey = feedbackSurvey3;
            str3 = strP;
            str4 = strP4;
            pathType = pathType3;
            promotionalOffer = promotionalOffer3;
        }
        cVarB.c(descriptor2);
        return new CustomerCenterConfigData.HelpPath(i10, str3, str4, pathType, promotionalOffer, feedbackSurvey, str2, openMethod, str, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, CustomerCenterConfigData.HelpPath value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        CustomerCenterConfigData.HelpPath.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
