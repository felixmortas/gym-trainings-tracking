package com.revenuecat.purchases;

import jc.v;
import jc.y;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
@InternalRevenueCatAPI
public final class CustomVariableDefinitionSerializer implements p069ec.b {
    public static final CustomVariableDefinitionSerializer INSTANCE = new CustomVariableDefinitionSerializer();
    private static final p097gc.e descriptor = p097gc.h.b("CustomVariableDefinition", new p097gc.e[0], CustomVariableDefinitionSerializer$descriptor$1.INSTANCE);

    private CustomVariableDefinitionSerializer() {
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0089  */
    @Override // p069ec.a
    public UiConfig.CustomVariableDefinition deserialize(p111hc.e decoder) {
        String strB;
        Object objH;
        y yVarO;
        q.g(decoder, "decoder");
        if (!(decoder instanceof jc.h)) {
            throw new IllegalArgumentException("CustomVariableDefinition can only be deserialized from JSON");
        }
        v vVarN = jc.j.n(((jc.h) decoder).g());
        jc.i iVar = (jc.i) vVarN.get("type");
        if (iVar == null || (yVarO = jc.j.o(iVar)) == null || (strB = yVarO.b()) == null) {
            strB = "string";
        }
        Object obj = vVarN.get("default_value");
        y yVar = obj instanceof y ? (y) obj : null;
        if (yVar == null) {
            return new UiConfig.CustomVariableDefinition(strB, "");
        }
        int iHashCode = strB.hashCode();
        if (iHashCode != -1034364087) {
            if (iHashCode != -891985903) {
                if (iHashCode == 64711720 && strB.equals("boolean")) {
                    objH = jc.j.e(yVar);
                    if (objH == null && (objH = Rb.m.T0(yVar.b())) == null) {
                        objH = yVar.b();
                    }
                } else {
                    objH = yVar.b();
                }
            } else if (strB.equals("string")) {
                objH = yVar.b();
            } else {
                objH = yVar.b();
            }
        } else if (strB.equals("number")) {
            objH = jc.j.h(yVar);
            if (objH == null && (objH = Rb.m.i(yVar.b())) == null) {
                objH = yVar.b();
            }
        } else {
            objH = yVar.b();
        }
        return new UiConfig.CustomVariableDefinition(strB, objH);
    }

    @Override // p069ec.h
    public void serialize(p111hc.f encoder, UiConfig.CustomVariableDefinition value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        throw new IllegalStateException("Serialization of CustomVariableDefinition is not implemented as it is not needed.");
    }
}
