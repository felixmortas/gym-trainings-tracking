package com.revenuecat.purchases.paywalls.components;

import kotlin.jvm.internal.q;
import p069ec.b;
import p097gc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
final class ActionSerializer implements b {
    public static final ActionSerializer INSTANCE = new ActionSerializer();
    private static final e descriptor = ActionSurrogate.Companion.serializer().getDescriptor();

    private ActionSerializer() {
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.a
    public ButtonComponent.Action deserialize(p111hc.e decoder) {
        q.g(decoder, "decoder");
        return ((ActionSurrogate) decoder.G(ActionSurrogate.Companion.serializer())).toAction();
    }

    @Override // p069ec.h
    public void serialize(f encoder, ButtonComponent.Action value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        encoder.r(ActionSurrogate.Companion.serializer(), new ActionSurrogate(value));
    }
}
