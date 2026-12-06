package com.revenuecat.purchases.utils.serializers;

import Ob.k;
import java.lang.Enum;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p069ec.b;
import p097gc.d;
import p097gc.e;
import p097gc.h;
import p111hc.f;
import p293vb.p;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public abstract class EnumDeserializerWithDefault<T extends Enum<T>> implements b {
    private final T defaultValue;
    private final e descriptor;
    private final String enumName;
    private final Map<String, T> valuesByType;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.revenuecat.purchases.utils.serializers.EnumDeserializerWithDefault$1, reason: invalid class name */
    protected static final class AnonymousClass1 extends r implements Function1 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final String invoke(T value) {
            q.g(value, "value");
            String lowerCase = value.name().toLowerCase(Locale.ROOT);
            q.f(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EnumDeserializerWithDefault(Map<String, ? extends T> valuesByType, T defaultValue) {
        q.g(valuesByType, "valuesByType");
        q.g(defaultValue, "defaultValue");
        this.valuesByType = valuesByType;
        this.defaultValue = defaultValue;
        String enumName = defaultValue.getClass().getSimpleName();
        this.enumName = enumName;
        q.f(enumName, "enumName");
        this.descriptor = h.a(enumName, d.i.f28812a);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public e getDescriptor() {
        return this.descriptor;
    }

    @Override // p069ec.a
    public T deserialize(p111hc.e decoder) {
        q.g(decoder, "decoder");
        T t10 = this.valuesByType.get(decoder.y());
        return t10 == null ? this.defaultValue : t10;
    }

    @Override // p069ec.h
    public void serialize(f encoder, T value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        throw new p("Serialization is not implemented because it is not needed.");
    }

    public /* synthetic */ EnumDeserializerWithDefault(Enum r10, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(r10, (i10 & 2) != 0 ? AnonymousClass1.INSTANCE : function1);
    }

    public EnumDeserializerWithDefault(T defaultValue, Function1 typeForValue) {
        q.g(defaultValue, "defaultValue");
        q.g(typeForValue, "typeForValue");
        Object[] enumConstants = defaultValue.getClass().getEnumConstants();
        q.f(enumConstants, "defaultValue::class.java.enumConstants");
        LinkedHashMap linkedHashMap = new LinkedHashMap(k.d(L.e(enumConstants.length), 16));
        for (Object obj : enumConstants) {
            linkedHashMap.put(typeForValue.invoke(obj), obj);
        }
        this(linkedHashMap, defaultValue);
    }
}
