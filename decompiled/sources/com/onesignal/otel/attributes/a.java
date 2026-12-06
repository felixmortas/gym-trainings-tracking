package com.onesignal.otel.attributes;

import com.amazon.a.a.o.b.f;
import com.onesignal.otel.g;
import io.sentry.SpanDataConvention;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f25682a;

    public a(g platformProvider) {
        q.g(platformProvider, "platformProvider");
        this.f25682a = platformProvider;
    }

    private final UUID b() {
        UUID uuidRandomUUID = UUID.randomUUID();
        q.f(uuidRandomUUID, "randomUUID(...)");
        return uuidRandomUUID;
    }

    public final Map a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String string = b().toString();
        q.f(string, "toString(...)");
        linkedHashMap.put("log.record.uid", string);
        c.a(c.a(c.a(linkedHashMap, "ossdk.app_id", this.f25682a.x()), "ossdk.onesignal_id", this.f25682a.a()), "ossdk.push_subscription_id", this.f25682a.e());
        linkedHashMap.put("app.state", this.f25682a.w());
        linkedHashMap.put("process.uptime", String.valueOf(this.f25682a.m()));
        linkedHashMap.put(SpanDataConvention.THREAD_NAME, this.f25682a.getCurrentThreadName());
        List listJ = this.f25682a.j();
        if (!listJ.isEmpty()) {
            linkedHashMap.put("ossdk.feature_flags", AbstractC2399p.k0(AbstractC2399p.x0(listJ), f.f17904a, null, null, 0, null, null, 62, null));
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        q.f(mapUnmodifiableMap, "unmodifiableMap(...)");
        return mapUnmodifiableMap;
    }
}
