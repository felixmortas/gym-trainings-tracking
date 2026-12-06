package com.revenuecat.purchases.hybridcommon.mappers;

import com.revenuecat.purchases.DebugEvent;
import java.util.Map;
import kotlin.jvm.internal.q;
import p293vb.w;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class DebugEventMapperKt {
    public static final Map<String, Object> toMap(DebugEvent debugEvent) {
        q.g(debugEvent, "<this>");
        return L.o(L.f(w.a("type", debugEvent.getName().name())), debugEvent.getProperties());
    }
}
