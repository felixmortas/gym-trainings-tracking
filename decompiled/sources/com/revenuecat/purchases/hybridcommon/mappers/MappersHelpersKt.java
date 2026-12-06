package com.revenuecat.purchases.hybridcommon.mappers;

import Qb.g;
import Qb.j;
import Tb.G;
import Tb.J;
import Tb.K;
import com.revenuecat.purchases.utils.Iso8601Utils;
import java.text.NumberFormat;
import java.util.Currency;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p293vb.k;
import p293vb.w;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes2.dex */
public final class MappersHelpersKt {
    private static G overrideMapperDispatcher;
    private static final Lazy mapperDispatcher$delegate = k.a(MappersHelpersKt$mapperDispatcher$2.INSTANCE);
    private static final J mainScope = K.b();

    public static final JSONObject convertToJson(Map<String, ?> map) throws JSONException {
        q.g(map, "<this>");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value == null) {
                jSONObject.put(key, JSONObject.NULL);
            } else if (value instanceof Map) {
                q.e(value, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
                jSONObject.put(key, convertToJson((Map) value));
            } else if (value instanceof List) {
                jSONObject.put(key, convertToJsonArray((List) value));
            } else if (value instanceof Object[]) {
                jSONObject.put(key, convertToJsonArray(AbstractC2392i.f0((Object[]) value)));
            } else {
                jSONObject.put(key, value);
            }
        }
        return jSONObject;
    }

    public static final JSONArray convertToJsonArray(List<?> list) {
        q.g(list, "<this>");
        JSONArray jSONArray = new JSONArray();
        for (Object obj : list) {
            if (obj == null) {
                jSONArray.put(JSONObject.NULL);
            } else if (obj instanceof Map) {
                q.e(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
                jSONArray.put(convertToJson((Map) obj));
            } else if (obj instanceof Object[]) {
                jSONArray.put(convertToJsonArray(AbstractC2392i.d((Object[]) obj)));
            } else if (obj instanceof List) {
                jSONArray.put(convertToJsonArray((List) obj));
            } else {
                jSONArray.put(obj);
            }
        }
        return jSONArray;
    }

    public static final Map<String, String> convertToMap(JSONObject jSONObject) {
        q.g(jSONObject, "<this>");
        Iterator<String> itKeys = jSONObject.keys();
        q.f(itKeys, "this.keys()");
        g<String> gVarC = j.c(itKeys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : gVarC) {
            p293vb.q qVarA = jSONObject.isNull(str) ? w.a(str, null) : w.a(str, jSONObject.getString(str));
            linkedHashMap.put(qVarA.c(), qVarA.d());
        }
        return linkedHashMap;
    }

    public static final String formatUsingDeviceLocale(String priceCurrencyCode, long j10) {
        q.g(priceCurrencyCode, "priceCurrencyCode");
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance();
        currencyInstance.setCurrency(Currency.getInstance(priceCurrencyCode));
        String str = currencyInstance.format(j10);
        q.f(str, "getCurrencyInstance().ap…ode)\n    }.format(number)");
        return str;
    }

    public static final J getMainScope() {
        return mainScope;
    }

    public static final G getMapperDispatcher() {
        return (G) mapperDispatcher$delegate.getValue();
    }

    public static final G getOverrideMapperDispatcher() {
        return overrideMapperDispatcher;
    }

    public static final void setOverrideMapperDispatcher(G g10) {
        overrideMapperDispatcher = g10;
    }

    public static final String toIso8601(Date date) {
        q.g(date, "<this>");
        String str = Iso8601Utils.format(date);
        q.f(str, "format(this)");
        return str;
    }

    public static final long toMillis(Date date) {
        q.g(date, "<this>");
        return date.getTime();
    }
}
