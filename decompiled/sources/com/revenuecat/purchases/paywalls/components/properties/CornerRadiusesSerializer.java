package com.revenuecat.purchases.paywalls.components.properties;

import kotlin.jvm.internal.q;
import p069ec.b;
import p097gc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class CornerRadiusesSerializer implements b {
    public static final CornerRadiusesSerializer INSTANCE = new CornerRadiusesSerializer();
    private static final e descriptor;
    private static final b serializer;

    static {
        b bVarSerializer = CornerRadiuses.Dp.Companion.serializer();
        serializer = bVarSerializer;
        descriptor = bVarSerializer.getDescriptor();
    }

    private CornerRadiusesSerializer() {
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, CornerRadiuses value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
    }

    @Override // p069ec.a
    public CornerRadiuses deserialize(p111hc.e decoder) {
        q.g(decoder, "decoder");
        return (CornerRadiuses) decoder.G(serializer);
    }
}
