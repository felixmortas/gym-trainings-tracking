package com.onesignal.otel.attributes;

import java.util.Map;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static final Map a(Map map, Object obj, Object obj2) {
        q.g(map, "<this>");
        if (obj2 != null) {
            map.put(obj, obj2);
        }
        return map;
    }
}
