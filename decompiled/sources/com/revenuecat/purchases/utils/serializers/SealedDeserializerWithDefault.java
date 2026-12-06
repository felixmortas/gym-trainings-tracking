package com.revenuecat.purchases.utils.serializers;

import java.util.Map;
import jc.i;
import jc.v;
import jc.y;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.K;
import kotlin.jvm.internal.q;
import p069ec.a;
import p069ec.b;
import p069ec.g;
import p097gc.e;
import p097gc.h;
import p111hc.f;
import p293vb.p;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SealedDeserializerWithDefault<T> implements b {
    private final Function1 defaultValue;
    private final e descriptor;
    private final String serialName;
    private final Map<String, Function0> serializerByType;
    private final String typeDiscriminator;

    /* JADX WARN: Multi-variable type inference failed */
    public SealedDeserializerWithDefault(String serialName, Map<String, ? extends Function0> serializerByType, Function1 defaultValue, String typeDiscriminator) {
        q.g(serialName, "serialName");
        q.g(serializerByType, "serializerByType");
        q.g(defaultValue, "defaultValue");
        q.g(typeDiscriminator, "typeDiscriminator");
        this.serialName = serialName;
        this.serializerByType = serializerByType;
        this.defaultValue = defaultValue;
        this.typeDiscriminator = typeDiscriminator;
        this.descriptor = h.b(serialName, new e[0], new SealedDeserializerWithDefault$descriptor$1(this));
    }

    @Override // p069ec.a
    public T deserialize(p111hc.e decoder) {
        Function0 function0;
        q.g(decoder, "decoder");
        jc.h hVar = decoder instanceof jc.h ? (jc.h) decoder : null;
        if (hVar == null) {
            throw new g("Can only deserialize " + this.serialName + " from JSON, got: " + K.b(decoder.getClass()));
        }
        i iVarG = hVar.g();
        v vVar = iVarG instanceof v ? (v) iVarG : null;
        if (vVar == null) {
            return (T) this.defaultValue.invoke("null");
        }
        Object obj = vVar.get(this.typeDiscriminator);
        y yVar = obj instanceof y ? (y) obj : null;
        String strB = yVar != null ? yVar.b() : null;
        if (strB == null || (function0 = this.serializerByType.get(strB)) == null) {
            return (T) this.defaultValue.invoke(strB != null ? strB : "null");
        }
        try {
            return (T) hVar.d().c((a) function0.invoke(), vVar);
        } catch (Exception unused) {
            return (T) this.defaultValue.invoke(strB);
        }
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public e getDescriptor() {
        return this.descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, T value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        throw new p("Serialization is not implemented because it is not needed.");
    }

    public /* synthetic */ SealedDeserializerWithDefault(String str, Map map, Function1 function1, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, map, function1, (i10 & 8) != 0 ? "type" : str2);
    }
}
