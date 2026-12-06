package com.revenuecat.purchases.paywalls.events;

import com.revenuecat.purchases.PresentedOfferingContext;
import com.revenuecat.purchases.PresentedOfferingContextSerializer;
import com.revenuecat.purchases.utils.serializers.UUIDSerializer;
import java.util.UUID;
import jc.i;
import jc.j;
import jc.v;
import kotlin.jvm.internal.C2181c;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.g;
import p083fc.a;
import p097gc.e;
import p097gc.h;
import p111hc.d;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class PaywallEventDataSerializer implements b {
    private static final int DARK_MODE_INDEX = 6;
    private static final int DISPLAY_MODE_INDEX = 4;
    private static final int ERROR_CODE_INDEX = 11;
    private static final int ERROR_MESSAGE_INDEX = 12;
    private static final int EXIT_OFFERING_IDENTIFIER_INDEX = 8;
    private static final int EXIT_OFFER_TYPE_INDEX = 7;
    private static final int LOCALE_IDENTIFIER_INDEX = 5;
    private static final int PACKAGE_IDENTIFIER_INDEX = 9;
    private static final int PAYWALL_IDENTIFIER_INDEX = 0;
    private static final int PAYWALL_REVISION_INDEX = 2;
    private static final int PRESENTED_OFFERING_CONTEXT_INDEX = 1;
    private static final int PRODUCT_IDENTIFIER_INDEX = 10;
    private static final int SESSION_IDENTIFIER_INDEX = 3;
    public static final PaywallEventDataSerializer INSTANCE = new PaywallEventDataSerializer();
    private static final b nullableStringSerializer = a.p(a.z(N.f30998a));
    private static final b nullableIntSerializer = a.p(a.w(p.f31015a));
    private static final b nullableExitOfferTypeSerializer = a.p(ExitOfferType.Companion.serializer());
    private static final e descriptor = h.b("PaywallEvent.Data", new e[0], PaywallEventDataSerializer$descriptor$1.INSTANCE);

    private PaywallEventDataSerializer() {
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.a
    public PaywallEvent.Data deserialize(p111hc.e decoder) {
        PresentedOfferingContext presentedOfferingContext;
        q.g(decoder, "decoder");
        if (!(decoder instanceof jc.h)) {
            throw new g("PaywallEvent.Data only supports JSON deserialization");
        }
        jc.h hVar = (jc.h) decoder;
        v vVarN = j.n(hVar.g());
        if (vVarN.containsKey("presentedOfferingContext")) {
            jc.b bVarD = hVar.d();
            PresentedOfferingContextSerializer presentedOfferingContextSerializer = PresentedOfferingContextSerializer.INSTANCE;
            Object obj = vVarN.get("presentedOfferingContext");
            q.d(obj);
            presentedOfferingContext = (PresentedOfferingContext) bVarD.c(presentedOfferingContextSerializer, (i) obj);
        } else {
            if (!vVarN.containsKey("offeringIdentifier")) {
                throw new g("Missing offering context information");
            }
            Object obj2 = vVarN.get("offeringIdentifier");
            q.d(obj2);
            presentedOfferingContext = new PresentedOfferingContext(j.o((i) obj2).b());
        }
        i iVar = (i) vVarN.get("paywallIdentifier");
        String str = iVar != null ? (String) hVar.d().c(a.z(N.f30998a), iVar) : null;
        jc.b bVarD2 = hVar.d();
        p pVar = p.f31015a;
        b bVarW = a.w(pVar);
        Object obj3 = vVarN.get("paywallRevision");
        q.d(obj3);
        int iIntValue = ((Number) bVarD2.c(bVarW, (i) obj3)).intValue();
        jc.b bVarD3 = hVar.d();
        UUIDSerializer uUIDSerializer = UUIDSerializer.INSTANCE;
        Object obj4 = vVarN.get("sessionIdentifier");
        q.d(obj4);
        UUID uuid = (UUID) bVarD3.c(uUIDSerializer, (i) obj4);
        jc.b bVarD4 = hVar.d();
        N n10 = N.f30998a;
        b bVarZ = a.z(n10);
        Object obj5 = vVarN.get("displayMode");
        q.d(obj5);
        String str2 = (String) bVarD4.c(bVarZ, (i) obj5);
        jc.b bVarD5 = hVar.d();
        b bVarZ2 = a.z(n10);
        Object obj6 = vVarN.get("localeIdentifier");
        q.d(obj6);
        String str3 = (String) bVarD5.c(bVarZ2, (i) obj6);
        jc.b bVarD6 = hVar.d();
        b bVarR = a.r(C2181c.f31001a);
        Object obj7 = vVarN.get("darkMode");
        q.d(obj7);
        boolean zBooleanValue = ((Boolean) bVarD6.c(bVarR, (i) obj7)).booleanValue();
        i iVar2 = (i) vVarN.get("exitOfferType");
        ExitOfferType exitOfferType = iVar2 != null ? (ExitOfferType) hVar.d().c(ExitOfferType.Companion.serializer(), iVar2) : null;
        i iVar3 = (i) vVarN.get("exitOfferingIdentifier");
        String str4 = iVar3 != null ? (String) hVar.d().c(a.z(n10), iVar3) : null;
        i iVar4 = (i) vVarN.get("packageIdentifier");
        String str5 = iVar4 != null ? (String) hVar.d().c(a.z(n10), iVar4) : null;
        i iVar5 = (i) vVarN.get("productIdentifier");
        String str6 = iVar5 != null ? (String) hVar.d().c(a.z(n10), iVar5) : null;
        i iVar6 = (i) vVarN.get("errorCode");
        Integer numValueOf = iVar6 != null ? Integer.valueOf(((Number) hVar.d().c(a.w(pVar), iVar6)).intValue()) : null;
        i iVar7 = (i) vVarN.get(com.amazon.a.a.o.b.f17858f);
        return new PaywallEvent.Data(str, presentedOfferingContext, iIntValue, uuid, str2, str3, zBooleanValue, exitOfferType, str4, str5, str6, numValueOf, iVar7 != null ? (String) hVar.d().c(a.z(n10), iVar7) : null);
    }

    @Override // p069ec.h
    public void serialize(f encoder, PaywallEvent.Data value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        String paywallIdentifier = value.getPaywallIdentifier();
        if (paywallIdentifier != null) {
            dVarB.j(INSTANCE.getDescriptor(), 0, paywallIdentifier);
        }
        PaywallEventDataSerializer paywallEventDataSerializer = INSTANCE;
        dVarB.e(paywallEventDataSerializer.getDescriptor(), 1, PresentedOfferingContextSerializer.INSTANCE, value.getPresentedOfferingContext());
        dVarB.C(paywallEventDataSerializer.getDescriptor(), 2, value.getPaywallRevision());
        dVarB.e(paywallEventDataSerializer.getDescriptor(), 3, UUIDSerializer.INSTANCE, value.getSessionIdentifier());
        dVarB.j(paywallEventDataSerializer.getDescriptor(), 4, value.getDisplayMode());
        dVarB.j(paywallEventDataSerializer.getDescriptor(), 5, value.getLocaleIdentifier());
        dVarB.o(paywallEventDataSerializer.getDescriptor(), 6, value.getDarkMode());
        ExitOfferType exitOfferType = value.getExitOfferType();
        if (exitOfferType != null) {
            dVarB.e(paywallEventDataSerializer.getDescriptor(), 7, ExitOfferType.Companion.serializer(), exitOfferType);
        }
        String exitOfferingIdentifier = value.getExitOfferingIdentifier();
        if (exitOfferingIdentifier != null) {
            dVarB.j(paywallEventDataSerializer.getDescriptor(), 8, exitOfferingIdentifier);
        }
        String packageIdentifier = value.getPackageIdentifier();
        if (packageIdentifier != null) {
            dVarB.j(paywallEventDataSerializer.getDescriptor(), 9, packageIdentifier);
        }
        String productIdentifier = value.getProductIdentifier();
        if (productIdentifier != null) {
            dVarB.j(paywallEventDataSerializer.getDescriptor(), 10, productIdentifier);
        }
        Integer errorCode = value.getErrorCode();
        if (errorCode != null) {
            dVarB.C(paywallEventDataSerializer.getDescriptor(), 11, errorCode.intValue());
        }
        String errorMessage = value.getErrorMessage();
        if (errorMessage != null) {
            dVarB.j(paywallEventDataSerializer.getDescriptor(), 12, errorMessage);
        }
        dVarB.c(descriptor2);
    }
}
