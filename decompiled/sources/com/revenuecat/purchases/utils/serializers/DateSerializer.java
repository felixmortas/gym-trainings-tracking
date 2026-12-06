package com.revenuecat.purchases.utils.serializers;

import java.util.Date;
import kotlin.jvm.internal.q;
import p069ec.b;
import p097gc.d;
import p097gc.e;
import p097gc.h;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class DateSerializer implements b {
    public static final DateSerializer INSTANCE = new DateSerializer();

    private DateSerializer() {
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public e getDescriptor() {
        return h.a("Date", d.g.f28810a);
    }

    @Override // p069ec.a
    public Date deserialize(p111hc.e decoder) {
        q.g(decoder, "decoder");
        return new Date(decoder.m());
    }

    @Override // p069ec.h
    public void serialize(f encoder, Date value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        encoder.p(value.getTime());
    }
}
