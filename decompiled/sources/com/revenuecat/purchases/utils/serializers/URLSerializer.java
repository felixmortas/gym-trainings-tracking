package com.revenuecat.purchases.utils.serializers;

import java.net.URL;
import kotlin.jvm.internal.q;
import p069ec.b;
import p097gc.d;
import p097gc.e;
import p097gc.h;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class URLSerializer implements b {
    public static final URLSerializer INSTANCE = new URLSerializer();
    private static final e descriptor = h.a("URL", d.i.f28812a);

    private URLSerializer() {
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.a
    public URL deserialize(p111hc.e decoder) {
        q.g(decoder, "decoder");
        return new URL(decoder.y());
    }

    @Override // p069ec.h
    public void serialize(f encoder, URL value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        String string = value.toString();
        q.f(string, "value.toString()");
        encoder.F(string);
    }
}
