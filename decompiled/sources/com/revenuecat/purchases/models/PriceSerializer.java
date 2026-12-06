package com.revenuecat.purchases.models;

import kotlin.jvm.internal.q;
import p069ec.b;
import p097gc.e;
import p097gc.h;
import p111hc.c;
import p111hc.d;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class PriceSerializer implements b {
    private static final int AMOUNT_MICROS_INDEX = 1;
    private static final int CURRENCY_CODE_INDEX = 2;
    private static final int FORMATTED_INDEX = 0;
    public static final PriceSerializer INSTANCE = new PriceSerializer();
    private static final e descriptor = h.b("Price", new e[0], PriceSerializer$descriptor$1.INSTANCE);

    private PriceSerializer() {
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.a
    public Price deserialize(p111hc.e decoder) {
        q.g(decoder, "decoder");
        e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        String strP = "";
        long jX = 0;
        String strP2 = "";
        while (true) {
            PriceSerializer priceSerializer = INSTANCE;
            int iQ = cVarB.q(priceSerializer.getDescriptor());
            if (iQ == -1) {
                Price price = new Price(strP, jX, strP2);
                cVarB.c(descriptor2);
                return price;
            }
            if (iQ == 0) {
                strP = cVarB.p(priceSerializer.getDescriptor(), 0);
            } else if (iQ == 1) {
                jX = cVarB.x(priceSerializer.getDescriptor(), 1);
            } else {
                if (iQ != 2) {
                    throw new IllegalStateException(("Unexpected index: " + iQ).toString());
                }
                strP2 = cVarB.p(priceSerializer.getDescriptor(), 2);
            }
        }
    }

    @Override // p069ec.h
    public void serialize(f encoder, Price value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PriceSerializer priceSerializer = INSTANCE;
        dVarB.j(priceSerializer.getDescriptor(), 0, value.getFormatted());
        dVarB.A(priceSerializer.getDescriptor(), 1, value.getAmountMicros());
        dVarB.j(priceSerializer.getDescriptor(), 2, value.getCurrencyCode());
        dVarB.c(descriptor2);
    }
}
