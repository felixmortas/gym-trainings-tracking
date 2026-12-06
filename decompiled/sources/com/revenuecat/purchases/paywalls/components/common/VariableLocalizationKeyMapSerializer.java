package com.revenuecat.purchases.paywalls.components.common;

import com.revenuecat.purchases.InternalRevenueCatAPI;
import com.revenuecat.purchases.utils.MapExtensionsKt;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p069ec.b;
import p083fc.a;
import p097gc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
@InternalRevenueCatAPI
public final class VariableLocalizationKeyMapSerializer implements b {
    public static final VariableLocalizationKeyMapSerializer INSTANCE = new VariableLocalizationKeyMapSerializer();
    private static final b delegate;
    private static final e descriptor;

    /* JADX INFO: renamed from: com.revenuecat.purchases.paywalls.components.common.VariableLocalizationKeyMapSerializer$deserialize$1, reason: invalid class name */
    static final class AnonymousClass1 extends r implements Function1 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final VariableLocalizationKey invoke(Map.Entry<String, String> entry) {
            q.g(entry, "<name for destructuring parameter 0>");
            try {
                String upperCase = entry.getKey().toUpperCase(Locale.ROOT);
                q.f(upperCase, "toUpperCase(...)");
                return VariableLocalizationKey.valueOf(upperCase);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
    }

    static {
        N n10 = N.f30998a;
        b bVarI = a.i(a.z(n10), a.z(n10));
        delegate = bVarI;
        descriptor = bVarI.getDescriptor();
    }

    private VariableLocalizationKeyMapSerializer() {
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, Map<VariableLocalizationKey, String> value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
    }

    @Override // p069ec.a
    public Map<VariableLocalizationKey, String> deserialize(p111hc.e decoder) {
        q.g(decoder, "decoder");
        return MapExtensionsKt.mapNotNullKeys((Map) decoder.G(delegate), AnonymousClass1.INSTANCE);
    }
}
