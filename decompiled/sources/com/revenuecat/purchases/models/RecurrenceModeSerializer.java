package com.revenuecat.purchases.models;

import kotlin.jvm.internal.q;
import p069ec.b;
import p097gc.e;
import p097gc.h;
import p111hc.c;
import p111hc.d;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class RecurrenceModeSerializer implements b {
    public static final RecurrenceModeSerializer INSTANCE = new RecurrenceModeSerializer();
    private static final e descriptor = h.b("RecurrenceMode", new e[0], RecurrenceModeSerializer$descriptor$1.INSTANCE);

    private RecurrenceModeSerializer() {
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.a
    public RecurrenceMode deserialize(p111hc.e decoder) {
        q.g(decoder, "decoder");
        e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        String strP = "";
        while (true) {
            RecurrenceModeSerializer recurrenceModeSerializer = INSTANCE;
            int iQ = cVarB.q(recurrenceModeSerializer.getDescriptor());
            if (iQ == -1) {
                RecurrenceMode recurrenceModeValueOf = RecurrenceMode.valueOf(strP);
                cVarB.c(descriptor2);
                return recurrenceModeValueOf;
            }
            if (iQ != 0) {
                throw new IllegalStateException(("Unexpected index: " + iQ).toString());
            }
            strP = cVarB.p(recurrenceModeSerializer.getDescriptor(), 0);
        }
    }

    @Override // p069ec.h
    public void serialize(f encoder, RecurrenceMode value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        dVarB.j(INSTANCE.getDescriptor(), 0, value.name());
        dVarB.c(descriptor2);
    }
}
