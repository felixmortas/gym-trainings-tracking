package com.onesignal.otel;

import java.util.Map;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {
    public static final p067ea.d a(p067ea.d dVar, Map attributes) {
        q.g(dVar, "<this>");
        q.g(attributes, "attributes");
        for (Map.Entry entry : attributes.entrySet()) {
            dVar.d((String) entry.getKey(), (String) entry.getValue());
        }
        return dVar;
    }
}
