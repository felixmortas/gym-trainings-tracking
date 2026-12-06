package com.revenuecat.purchases.utils.serializers;

import com.revenuecat.purchases.utils.Iso8601Utils;
import java.util.Date;
import kotlin.jvm.internal.q;
import p069ec.b;
import p097gc.d;
import p097gc.e;
import p097gc.h;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class ISO8601DateSerializer implements b {
    public static final ISO8601DateSerializer INSTANCE = new ISO8601DateSerializer();

    private ISO8601DateSerializer() {
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public e getDescriptor() {
        return h.a("ISO8601Date", d.i.f28812a);
    }

    @Override // p069ec.a
    public Date deserialize(p111hc.e decoder) {
        q.g(decoder, "decoder");
        Date date = Iso8601Utils.parse(decoder.y());
        q.f(date, "parse(isoDateString)");
        return date;
    }

    @Override // p069ec.h
    public void serialize(f encoder, Date value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        String isoDateString = Iso8601Utils.format(value);
        q.f(isoDateString, "isoDateString");
        encoder.F(isoDateString);
    }
}
