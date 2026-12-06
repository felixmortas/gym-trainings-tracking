package com.revenuecat.purchases.paywalls.components.properties;

import com.revenuecat.purchases.paywalls.ColorUtilsKt;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.q;
import p069ec.b;
import p083fc.a;
import p097gc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
final class RgbaStringArgbColorIntDeserializer implements b {
    public static final RgbaStringArgbColorIntDeserializer INSTANCE = new RgbaStringArgbColorIntDeserializer();
    private static final e descriptor = a.w(p.f31015a).getDescriptor();

    private RgbaStringArgbColorIntDeserializer() {
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public /* bridge */ /* synthetic */ void serialize(f fVar, Object obj) {
        serialize(fVar, ((Number) obj).intValue());
    }

    @Override // p069ec.a
    public Integer deserialize(p111hc.e decoder) {
        q.g(decoder, "decoder");
        return Integer.valueOf(ColorUtilsKt.parseRGBAColor(decoder.y()));
    }

    public void serialize(f encoder, int i10) {
        q.g(encoder, "encoder");
        throw new IllegalStateException("Serialization is not implemented as it is not (yet) needed.");
    }
}
