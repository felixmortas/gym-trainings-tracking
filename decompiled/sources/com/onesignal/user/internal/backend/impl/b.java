package com.onesignal.user.internal.backend.impl;

import W8.e;
import W8.f;
import W8.g;
import W8.h;
import W8.i;
import com.facebook.react.animated.InterpolationAnimatedNode;
import com.facebook.react.uimanager.ViewProps;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.revenuecat.purchases.common.responses.CustomerInfoResponseJsonKeys;
import io.sentry.ProfilingTraceData;
import io.sentry.protocol.App;
import io.sentry.protocol.OperatingSystem;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f25910a = new b();

    static final class a extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f25911a = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h invoke(JSONObject it) throws JSONException {
            q.g(it, "it");
            i.a aVar = i.Companion;
            String string = it.getString("type");
            q.f(string, "getString(...)");
            i iVarB = aVar.b(string);
            if (iVarB != null) {
                return new h(it.getString("id"), iVarB, com.onesignal.common.d.m(it, "token"), com.onesignal.common.d.h(it, ViewProps.ENABLED), com.onesignal.common.d.j(it, "notification_types"), com.onesignal.common.d.m(it, "sdk"), com.onesignal.common.d.m(it, ProfilingTraceData.JsonKeys.DEVICE_MODEL), com.onesignal.common.d.m(it, "device_os"), com.onesignal.common.d.h(it, OperatingSystem.JsonKeys.ROOTED), com.onesignal.common.d.j(it, "net_type"), com.onesignal.common.d.m(it, "carrier"), com.onesignal.common.d.m(it, App.JsonKeys.APP_VERSION));
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.user.internal.backend.impl.b$b, reason: collision with other inner class name */
    static final class C0472b extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0472b f25912a = new C0472b();

        C0472b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final JSONObject invoke(g it) {
            q.g(it, "it");
            return new JSONObject().put("sku", it.c()).put("iso", it.b()).put("amount", it.a().toString());
        }
    }

    private b() {
    }

    public final W8.a a(JSONObject jsonObject) throws JSONException {
        Map mapH;
        LinkedHashMap linkedHashMap;
        JSONObject jSONObjectK;
        Map mapO;
        Map mapO2;
        q.g(jsonObject, "jsonObject");
        JSONObject jSONObjectK2 = com.onesignal.common.d.k(jsonObject, InterpolationAnimatedNode.EXTRAPOLATE_TYPE_IDENTITY);
        if (jSONObjectK2 == null || (mapO2 = com.onesignal.common.d.o(jSONObjectK2)) == null) {
            mapH = L.h();
        } else {
            mapH = new LinkedHashMap(L.e(mapO2.size()));
            for (Map.Entry entry : mapO2.entrySet()) {
                mapH.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        JSONObject jSONObjectK3 = com.onesignal.common.d.k(jsonObject, DiagnosticsEntry.PROPERTIES_KEY);
        if (jSONObjectK3 == null || (jSONObjectK = com.onesignal.common.d.k(jSONObjectK3, "tags")) == null || (mapO = com.onesignal.common.d.o(jSONObjectK)) == null) {
            linkedHashMap = null;
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(L.e(mapO.size()));
            for (Map.Entry entry2 : mapO.entrySet()) {
                linkedHashMap2.put(entry2.getKey(), String.valueOf(entry2.getValue()));
            }
            linkedHashMap = linkedHashMap2;
        }
        f fVar = new f(linkedHashMap, jSONObjectK3 != null ? com.onesignal.common.d.m(jSONObjectK3, "language") : null, jSONObjectK3 != null ? com.onesignal.common.d.m(jSONObjectK3, "timezone_id") : null, jSONObjectK3 != null ? com.onesignal.common.d.m(jSONObjectK3, "country") : null, jSONObjectK3 != null ? com.onesignal.common.d.i(jSONObjectK3, "lat") : null, jSONObjectK3 != null ? com.onesignal.common.d.i(jSONObjectK3, "long") : null);
        List listA = com.onesignal.common.d.a(jsonObject, CustomerInfoResponseJsonKeys.SUBSCRIPTIONS, a.f25911a);
        String strM = com.onesignal.common.d.m(jsonObject, "ryw_token");
        return new W8.a(mapH, fVar, listA, strM != null ? new F7.b(strM, com.onesignal.common.d.l(jsonObject, "ryw_delay")) : null);
    }

    public final JSONArray b(List subscriptions) {
        q.g(subscriptions, "subscriptions");
        JSONArray jSONArray = new JSONArray();
        Iterator it = subscriptions.iterator();
        while (it.hasNext()) {
            jSONArray.put(e((h) it.next()));
        }
        return jSONArray;
    }

    public final JSONObject c(e propertiesDeltas) throws JSONException {
        q.g(propertiesDeltas, "propertiesDeltas");
        JSONObject jSONObjectG = com.onesignal.common.d.g(com.onesignal.common.d.g(new JSONObject(), "session_time", propertiesDeltas.e()), "session_count", propertiesDeltas.d());
        BigDecimal bigDecimalA = propertiesDeltas.a();
        return com.onesignal.common.d.c(com.onesignal.common.d.g(jSONObjectG, "amount_spent", bigDecimalA != null ? bigDecimalA.toString() : null), "purchases", propertiesDeltas.c(), C0472b.f25912a);
    }

    public final JSONObject d(f properties) {
        q.g(properties, "properties");
        return com.onesignal.common.d.g(com.onesignal.common.d.g(com.onesignal.common.d.g(com.onesignal.common.d.g(com.onesignal.common.d.g(com.onesignal.common.d.e(new JSONObject(), "tags", properties.f()), "language", properties.c()), "timezone_id", properties.g()), "lat", properties.d()), "long", properties.e()), "country", properties.a());
    }

    public final JSONObject e(h subscription) throws JSONException {
        q.g(subscription, "subscription");
        JSONObject jSONObjectG = com.onesignal.common.d.g(new JSONObject(), "id", subscription.f());
        i iVarL = subscription.l();
        return com.onesignal.common.d.g(com.onesignal.common.d.g(com.onesignal.common.d.g(com.onesignal.common.d.g(com.onesignal.common.d.g(com.onesignal.common.d.g(com.onesignal.common.d.g(com.onesignal.common.d.g(com.onesignal.common.d.g(com.onesignal.common.d.g(com.onesignal.common.d.g(jSONObjectG, "type", iVarL != null ? iVarL.b() : null), "token", subscription.k()), ViewProps.ENABLED, subscription.e()), "notification_types", subscription.h()), "sdk", subscription.j()), ProfilingTraceData.JsonKeys.DEVICE_MODEL, subscription.c()), "device_os", subscription.d()), OperatingSystem.JsonKeys.ROOTED, subscription.i()), "net_type", subscription.g()), "carrier", subscription.b()), App.JsonKeys.APP_VERSION, subscription.a());
    }
}
