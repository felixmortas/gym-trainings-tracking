package com.onesignal.rnonesignalandroid;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import io.sentry.SentryLogEvent;
import io.sentry.protocol.FeatureFlag;
import io.sentry.protocol.SentryThread;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p023b8.d;
import p023b8.e;
import p023b8.f;
import p023b8.h;
import p023b8.i;
import p080f9.g;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    public static WritableMap a(HashMap map) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                writableMapCreateMap.putString(str, (String) value);
            } else if (value instanceof Boolean) {
                writableMapCreateMap.putBoolean(str, ((Boolean) value).booleanValue());
            } else if (value instanceof Integer) {
                writableMapCreateMap.putInt(str, ((Integer) value).intValue());
            } else if (value instanceof Double) {
                writableMapCreateMap.putDouble(str, ((Double) value).doubleValue());
            } else if (value instanceof Float) {
                writableMapCreateMap.putDouble(str, ((Float) value).doubleValue());
            } else if (value instanceof Long) {
                writableMapCreateMap.putDouble(str, ((Long) value).doubleValue());
            } else if (value instanceof HashMap) {
                writableMapCreateMap.putMap(str, a((HashMap) value));
            } else if (value instanceof List) {
                writableMapCreateMap.putArray(str, j((List) value));
            } else {
                writableMapCreateMap.putNull(str);
            }
        }
        return writableMapCreateMap;
    }

    public static HashMap b(p023b8.b bVar) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        d result = bVar.getResult();
        map.put("actionId", result.a());
        map.put("urlTarget", result.b());
        map.put("url", result.getUrl());
        map.put("closingMessage", Boolean.valueOf(result.c()));
        map2.put(FeatureFlag.JsonKeys.RESULT, map);
        map2.put("message", e(bVar.getMessage()));
        return map2;
    }

    public static HashMap c(e eVar) {
        HashMap map = new HashMap();
        map.put("message", e(eVar.getMessage()));
        return map;
    }

    public static HashMap d(f fVar) {
        HashMap map = new HashMap();
        map.put("message", e(fVar.getMessage()));
        return map;
    }

    private static HashMap e(p023b8.a aVar) {
        HashMap map = new HashMap();
        map.put("messageId", aVar.a());
        return map;
    }

    public static HashMap f(h hVar) {
        HashMap map = new HashMap();
        map.put("message", e(hVar.getMessage()));
        return map;
    }

    public static HashMap g(i iVar) {
        HashMap map = new HashMap();
        map.put("message", e(iVar.getMessage()));
        return map;
    }

    private static List h(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            Object objI = jSONArray.get(i10);
            if (objI instanceof JSONArray) {
                objI = h((JSONArray) objI);
            } else if (objI instanceof JSONObject) {
                objI = i((JSONObject) objI);
            }
            arrayList.add(objI);
        }
        return arrayList;
    }

    public static HashMap i(JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        if (jSONObject != null && jSONObject != JSONObject.NULL) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!jSONObject.isNull(next)) {
                    Object objI = jSONObject.get(next);
                    if (objI instanceof JSONArray) {
                        objI = h((JSONArray) objI);
                    } else if (objI instanceof JSONObject) {
                        objI = i((JSONObject) objI);
                    }
                    map.put(next, objI);
                }
            }
        }
        return map;
    }

    private static WritableArray j(List list) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        for (Object obj : list) {
            if (obj instanceof String) {
                writableArrayCreateArray.pushString((String) obj);
            } else if (obj instanceof Boolean) {
                writableArrayCreateArray.pushBoolean(((Boolean) obj).booleanValue());
            } else if (obj instanceof Integer) {
                writableArrayCreateArray.pushInt(((Integer) obj).intValue());
            } else if (obj instanceof Double) {
                writableArrayCreateArray.pushDouble(((Double) obj).doubleValue());
            } else if (obj instanceof Float) {
                writableArrayCreateArray.pushDouble(((Float) obj).doubleValue());
            } else if (obj instanceof Long) {
                writableArrayCreateArray.pushDouble(((Long) obj).doubleValue());
            } else if (obj instanceof HashMap) {
                writableArrayCreateArray.pushMap(a((HashMap) obj));
            } else if (obj instanceof List) {
                writableArrayCreateArray.pushArray(j((List) obj));
            } else {
                writableArrayCreateArray.pushNull();
            }
        }
        return writableArrayCreateArray;
    }

    public static HashMap k(com.onesignal.notifications.d dVar) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap mapL = l(dVar.a());
        com.onesignal.notifications.f result = dVar.getResult();
        map.put("actionId", result.a());
        map.put("url", result.getUrl());
        map2.put("notification", mapL);
        map2.put(FeatureFlag.JsonKeys.RESULT, map);
        return map2;
    }

    public static HashMap l(com.onesignal.notifications.c cVar) {
        HashMap map = new HashMap();
        map.put("androidNotificationId", Integer.valueOf(cVar.f()));
        if (cVar.t() != null) {
            map.put("groupKey", cVar.c());
            map.put("groupMessage", cVar.r());
            map.put("groupedNotifications", cVar.t());
        }
        map.put("notificationId", cVar.m());
        map.put("title", cVar.getTitle());
        if (cVar.v() != null) {
            map.put(SentryLogEvent.JsonKeys.BODY, cVar.v());
        }
        if (cVar.s() != null) {
            map.put("smallIcon", cVar.s());
        }
        if (cVar.g() != null) {
            map.put("largeIcon", cVar.g());
        }
        if (cVar.i() != null) {
            map.put("bigPicture", cVar.i());
        }
        if (cVar.e() != null) {
            map.put("smallIconAccentColor", cVar.e());
        }
        if (cVar.d() != null) {
            map.put("launchURL", cVar.d());
        }
        if (cVar.q() != null) {
            map.put("sound", cVar.q());
        }
        if (cVar.k() != null) {
            map.put("ledColor", cVar.k());
        }
        map.put("lockScreenVisibility", Integer.valueOf(cVar.b()));
        if (cVar.c() != null) {
            map.put("groupKey", cVar.c());
        }
        if (cVar.r() != null) {
            map.put("groupMessage", cVar.r());
        }
        if (cVar.h() != null) {
            map.put("fromProjectNumber", cVar.h());
        }
        if (cVar.j() != null) {
            map.put("collapseId", cVar.j());
        }
        map.put("priority", Integer.valueOf(cVar.a()));
        if (cVar.n() != null && cVar.n().length() > 0) {
            map.put("additionalData", i(cVar.n()));
        }
        if (cVar.u() != null) {
            map.put("actionButtons", cVar.u());
        }
        map.put("rawPayload", cVar.l());
        return map;
    }

    public static HashMap m(boolean z10) {
        HashMap map = new HashMap();
        map.put("permission", Boolean.valueOf(z10));
        return map;
    }

    public static HashMap n(p080f9.f fVar) {
        HashMap map = new HashMap();
        map.put(SentryThread.JsonKeys.CURRENT, o(fVar.a()));
        map.put("previous", o(fVar.b()));
        return map;
    }

    private static HashMap o(g gVar) {
        HashMap map = new HashMap();
        if (gVar.c() == null || gVar.c().isEmpty()) {
            map.put("token", JSONObject.NULL);
        } else {
            map.put("token", gVar.c());
        }
        if (gVar.a() == null || gVar.a().isEmpty()) {
            map.put("id", JSONObject.NULL);
        } else {
            map.put("id", gVar.a());
        }
        map.put("optedIn", Boolean.valueOf(gVar.b()));
        return map;
    }

    public static Collection p(ReadableArray readableArray) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : readableArray.toArrayList()) {
            if (obj instanceof String) {
                arrayList.add((String) obj);
            }
        }
        return arrayList;
    }

    public static HashMap q(ReadableMap readableMap) {
        HashMap map = new HashMap();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            if (readableMap.getType(strNextKey) == ReadableType.String) {
                map.put(strNextKey, readableMap.getString(strNextKey));
            }
        }
        return map;
    }

    public static HashMap r(p066e9.b bVar) {
        HashMap map = new HashMap();
        map.put(SentryThread.JsonKeys.CURRENT, s(bVar.a()));
        return map;
    }

    private static HashMap s(p066e9.c cVar) {
        HashMap map = new HashMap();
        if (cVar.a() == null || cVar.a().isEmpty()) {
            map.put("externalId", JSONObject.NULL);
        } else {
            map.put("externalId", cVar.a());
        }
        if (cVar.b() == null || cVar.b().isEmpty()) {
            map.put("onesignalId", JSONObject.NULL);
            return map;
        }
        map.put("onesignalId", cVar.b());
        return map;
    }
}
