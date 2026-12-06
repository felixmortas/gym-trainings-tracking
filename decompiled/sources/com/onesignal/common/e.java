package com.onesignal.common;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p293vb.w;
import p306wb.AbstractC2399p;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f23667a = new e();

    private e() {
    }

    public final JSONObject a(Bundle bundle) {
        kotlin.jvm.internal.q.g(bundle, "bundle");
        JSONObject jSONObject = new JSONObject();
        for (String str : bundle.keySet()) {
            try {
                jSONObject.put(str, bundle.get(str));
            } catch (JSONException e10) {
                com.onesignal.debug.internal.logging.a.e("bundleAsJSONObject error for key: " + str, e10);
            }
        }
        return jSONObject;
    }

    public final boolean b(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null && jSONArray2 == null) {
            return true;
        }
        if (jSONArray == null || jSONArray2 == null || jSONArray.length() != jSONArray2.length()) {
            return false;
        }
        try {
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                int length2 = jSONArray2.length();
                for (int i11 = 0; i11 < length2; i11++) {
                    Object obj = jSONArray.get(i10);
                    kotlin.jvm.internal.q.f(obj, "get(...)");
                    Object objH = h(obj);
                    Object obj2 = jSONArray2.get(i11);
                    kotlin.jvm.internal.q.f(obj2, "get(...)");
                    if (kotlin.jvm.internal.q.b(objH, h(obj2))) {
                    }
                }
                return false;
            }
            return true;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public final Object c(Object obj) {
        if (obj == null) {
            return JSONObject.NULL;
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                return obj;
            }
            JSONArray jSONArray = new JSONArray();
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                jSONArray.put(f23667a.c(it.next()));
            }
            return jSONArray;
        }
        Set setEntrySet = ((Map) obj).entrySet();
        ArrayList<Map.Entry> arrayList = new ArrayList();
        for (Object obj2 : setEntrySet) {
            if (((Map.Entry) obj2).getKey() instanceof String) {
                arrayList.add(obj2);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(Ob.k.d(L.e(AbstractC2399p.u(arrayList, 10)), 16));
        for (Map.Entry entry : arrayList) {
            Object key = entry.getKey();
            kotlin.jvm.internal.q.e(key, "null cannot be cast to non-null type kotlin.String");
            p293vb.q qVarA = w.a((String) key, f23667a.c(entry.getValue()));
            linkedHashMap.put(qVarA.c(), qVarA.d());
        }
        return e(linkedHashMap);
    }

    public final boolean d(Object obj) {
        boolean z10;
        boolean z11;
        if (obj == null ? true : obj instanceof Boolean ? true : obj instanceof Number ? true : obj instanceof String ? true : obj instanceof JSONObject ? true : obj instanceof JSONArray) {
            return true;
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                return false;
            }
            Iterable iterable = (Iterable) obj;
            if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                return true;
            }
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (!f23667a.d(it.next())) {
                    return false;
                }
            }
            return true;
        }
        Map map = (Map) obj;
        Set setKeySet = map.keySet();
        if (setKeySet != null && setKeySet.isEmpty()) {
            z10 = true;
            break;
        }
        Iterator it2 = setKeySet.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z10 = true;
                break;
            }
            if (!(it2.next() instanceof String)) {
                z10 = false;
                break;
            }
        }
        if (z10) {
            Collection collectionValues = map.values();
            if (collectionValues == null || !collectionValues.isEmpty()) {
                Iterator it3 = collectionValues.iterator();
                while (it3.hasNext()) {
                    if (!f23667a.d(it3.next())) {
                        z11 = false;
                    }
                }
                z11 = true;
            } else {
                z11 = true;
            }
            if (z11) {
                return true;
            }
        }
        return false;
    }

    public final JSONObject e(Map map) throws JSONException {
        kotlin.jvm.internal.q.g(map, "map");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            jSONObject.put((String) entry.getKey(), c(entry.getValue()));
        }
        return jSONObject;
    }

    public final Map f(JSONObject jsonObject) {
        kotlin.jvm.internal.q.g(jsonObject, "jsonObject");
        Iterator<String> itKeys = jsonObject.keys();
        kotlin.jvm.internal.q.f(itKeys, "keys(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                Object objOpt = jsonObject.opt(next);
                if ((objOpt instanceof JSONArray) || (objOpt instanceof JSONObject)) {
                    com.onesignal.debug.internal.logging.a.x("Omitting key '" + next + "'! sendTags DO NOT supported nested values!", null, 2, null);
                } else if (jsonObject.isNull(next) || kotlin.jvm.internal.q.b("", objOpt)) {
                    linkedHashMap.put(next, "");
                } else {
                    linkedHashMap.put(next, objOpt.toString());
                }
            } catch (Throwable unused) {
            }
        }
        return linkedHashMap;
    }

    public final Set g(JSONArray jsonArray) throws JSONException {
        kotlin.jvm.internal.q.g(jsonArray, "jsonArray");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int length = jsonArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            String string = jsonArray.getString(i10);
            kotlin.jvm.internal.q.f(string, "getString(...)");
            linkedHashSet.add(string);
        }
        return linkedHashSet;
    }

    public final Object h(Object object) {
        kotlin.jvm.internal.q.g(object, "object");
        Class<?> cls = object.getClass();
        if (kotlin.jvm.internal.q.b(cls, Integer.TYPE)) {
            return Long.valueOf(((Integer) object).intValue());
        }
        return kotlin.jvm.internal.q.b(cls, Float.TYPE) ? Double.valueOf(((Float) object).floatValue()) : object;
    }

    public final String i(JSONObject json) {
        String strGroup;
        kotlin.jvm.internal.q.g(json, "json");
        String string = json.toString();
        kotlin.jvm.internal.q.f(string, "toString(...)");
        if (json.has("external_user_id")) {
            Matcher matcher = Pattern.compile("(?<=\"external_user_id\":\").*?(?=\")").matcher(string);
            if (matcher.find() && (strGroup = matcher.group(0)) != null) {
                String strReplaceAll = matcher.replaceAll(Matcher.quoteReplacement(Rb.m.E(strGroup, "\\/", "/", false, 4, null)));
                kotlin.jvm.internal.q.f(strReplaceAll, "replaceAll(...)");
                return strReplaceAll;
            }
        }
        return string;
    }

    public final JSONArray j(JSONObject jSONObject) {
        JSONArray jSONArrayPut = new JSONArray().put(jSONObject);
        kotlin.jvm.internal.q.f(jSONArrayPut, "put(...)");
        return jSONArrayPut;
    }
}
