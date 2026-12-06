package com.revenuecat.purchases.utils.serializers;

import java.util.UUID;
import kotlin.jvm.internal.q;
import p069ec.b;
import p097gc.d;
import p097gc.e;
import p097gc.h;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class UUIDSerializer implements b {
    public static final UUIDSerializer INSTANCE = new UUIDSerializer();
    private static final e descriptor = h.a("UUID", d.i.f28812a);

    private UUIDSerializer() {
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.a
    public UUID deserialize(p111hc.e decoder) {
        q.g(decoder, "decoder");
        UUID uuidFromString = UUID.fromString(decoder.y());
        q.f(uuidFromString, "fromString(decoder.decodeString())");
        return uuidFromString;
    }

    @Override // p069ec.h
    public void serialize(f encoder, UUID value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        String string = value.toString();
        q.f(string, "value.toString()");
        encoder.F(string);
    }
}
