package com.revenuecat.purchases;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
@InternalRevenueCatAPI
public final class DebugEvent {
    private final DebugEventName name;
    private final Map<String, String> properties;

    public DebugEvent(DebugEventName name, Map<String, String> properties) {
        q.g(name, "name");
        q.g(properties, "properties");
        this.name = name;
        this.properties = properties;
    }

    public final DebugEventName getName() {
        return this.name;
    }

    public final Map<String, String> getProperties() {
        return this.properties;
    }

    public /* synthetic */ DebugEvent(DebugEventName debugEventName, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(debugEventName, (i10 & 2) != 0 ? L.h() : map);
    }
}
