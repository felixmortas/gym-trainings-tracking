package com.revenuecat.purchases.paywalls.components.common;

import com.revenuecat.purchases.InternalRevenueCatAPI;
import java.util.Map;
import kotlin.jvm.internal.q;
import p069ec.b;
import p083fc.a;
import p097gc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
@InternalRevenueCatAPI
public final class LocalizedVariableLocalizationKeyMapSerializer implements b {
    public static final LocalizedVariableLocalizationKeyMapSerializer INSTANCE = new LocalizedVariableLocalizationKeyMapSerializer();
    private static final b delegate;
    private static final e descriptor;

    static {
        b bVarI = a.i(LocaleId.Companion.serializer(), VariableLocalizationKeyMapSerializer.INSTANCE);
        delegate = bVarI;
        descriptor = bVarI.getDescriptor();
    }

    private LocalizedVariableLocalizationKeyMapSerializer() {
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, Map<LocaleId, ? extends Map<VariableLocalizationKey, String>> value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
    }

    @Override // p069ec.a
    public Map<LocaleId, Map<VariableLocalizationKey, String>> deserialize(p111hc.e decoder) {
        q.g(decoder, "decoder");
        return (Map) delegate.deserialize(decoder);
    }
}
