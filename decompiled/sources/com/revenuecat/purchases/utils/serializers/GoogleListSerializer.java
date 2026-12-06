package com.revenuecat.purchases.utils.serializers;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jc.c;
import jc.i;
import jc.j;
import kotlin.jvm.internal.q;
import p069ec.b;
import p097gc.d;
import p097gc.e;
import p097gc.h;
import p111hc.f;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class GoogleListSerializer implements b {
    public static final GoogleListSerializer INSTANCE = new GoogleListSerializer();
    private static final e descriptor = h.a("GoogleList", d.i.f28812a);

    private GoogleListSerializer() {
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.a
    public List<String> deserialize(p111hc.e decoder) {
        q.g(decoder, "decoder");
        jc.h hVar = decoder instanceof jc.h ? (jc.h) decoder : null;
        if (hVar == null) {
            throw new IllegalStateException("This serializer can be used only with JSON format");
        }
        i iVar = (i) j.n(hVar.g()).get("google");
        c cVarM = iVar != null ? j.m(iVar) : null;
        if (cVarM == null) {
            return AbstractC2399p.k();
        }
        ArrayList arrayList = new ArrayList(AbstractC2399p.u(cVarM, 10));
        Iterator<i> it = cVarM.iterator();
        while (it.hasNext()) {
            arrayList.add(j.o(it.next()).b());
        }
        return arrayList;
    }

    @Override // p069ec.h
    public void serialize(f encoder, List<String> value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        throw new UnsupportedOperationException("Serialization is not supported");
    }
}
