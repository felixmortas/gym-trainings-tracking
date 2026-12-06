package com.revenuecat.purchases;

import com.revenuecat.purchases.models.GoogleReplacementMode;
import kotlin.jvm.internal.K;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class ReplacementModeSerializer implements p069ec.b {
    public static final ReplacementModeSerializer INSTANCE = new ReplacementModeSerializer();
    private static final p097gc.e descriptor = p097gc.h.b("ReplacementMode", new p097gc.e[0], ReplacementModeSerializer$descriptor$1.INSTANCE);

    private ReplacementModeSerializer() {
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.a
    public ReplacementMode deserialize(p111hc.e decoder) {
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        p111hc.c cVarB = decoder.b(descriptor2);
        String strP = "";
        String strP2 = "";
        while (true) {
            ReplacementModeSerializer replacementModeSerializer = INSTANCE;
            int iQ = cVarB.q(replacementModeSerializer.getDescriptor());
            if (iQ == -1) {
                if (!q.b(strP, "GoogleReplacementMode")) {
                    throw new p069ec.g("Unknown ReplacementMode type: " + strP);
                }
                try {
                    GoogleReplacementMode googleReplacementModeValueOf = GoogleReplacementMode.valueOf(strP2);
                    cVarB.c(descriptor2);
                    return googleReplacementModeValueOf;
                } catch (IllegalArgumentException e10) {
                    throw new p069ec.g("Invalid GoogleReplacementMode name: " + strP2, e10);
                }
            }
            if (iQ == 0) {
                strP = cVarB.p(replacementModeSerializer.getDescriptor(), 0);
            } else {
                if (iQ != 1) {
                    throw new p069ec.g("Unexpected index: " + iQ);
                }
                strP2 = cVarB.p(replacementModeSerializer.getDescriptor(), 1);
            }
        }
    }

    @Override // p069ec.h
    public void serialize(p111hc.f encoder, ReplacementMode value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        p111hc.d dVarB = encoder.b(descriptor2);
        if (!(value instanceof GoogleReplacementMode)) {
            throw new p069ec.g("Unknown ReplacementMode type: " + K.b(value.getClass()).d());
        }
        ReplacementModeSerializer replacementModeSerializer = INSTANCE;
        dVarB.j(replacementModeSerializer.getDescriptor(), 0, "GoogleReplacementMode");
        dVarB.j(replacementModeSerializer.getDescriptor(), 1, value.getName());
        dVarB.c(descriptor2);
    }
}
