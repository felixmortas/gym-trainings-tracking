package com.onesignal.common;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.r;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    static final class a extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map f23666a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Map<String, ? extends Object> map) {
            super(1);
            this.f23666a = map;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws JSONException {
            invoke((JSONObject) obj);
            return H.f36859a;
        }

        public final void invoke(JSONObject it) throws JSONException {
            kotlin.jvm.internal.q.g(it, "it");
            d.f(it, this.f23666a);
        }
    }

    public static final List a(JSONObject jSONObject, String name, Function1 into) throws JSONException {
        kotlin.jvm.internal.q.g(jSONObject, "<this>");
        kotlin.jvm.internal.q.g(name, "name");
        kotlin.jvm.internal.q.g(into, "into");
        ArrayList arrayList = new ArrayList();
        if (jSONObject.has(name)) {
            JSONArray jSONArray = jSONObject.getJSONArray(name);
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                kotlin.jvm.internal.q.d(jSONObject2);
                Object objInvoke = into.invoke(jSONObject2);
                if (objInvoke != null) {
                    arrayList.add(objInvoke);
                }
            }
        }
        return arrayList;
    }

    public static final void b(JSONObject jSONObject, String name, Function1 into) throws JSONException {
        kotlin.jvm.internal.q.g(jSONObject, "<this>");
        kotlin.jvm.internal.q.g(name, "name");
        kotlin.jvm.internal.q.g(into, "into");
        if (jSONObject.has(name)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(name);
            kotlin.jvm.internal.q.f(jSONObject2, "getJSONObject(...)");
            into.invoke(jSONObject2);
        }
    }

    public static final JSONObject c(JSONObject jSONObject, String name, List list, Function1 create) throws JSONException {
        kotlin.jvm.internal.q.g(jSONObject, "<this>");
        kotlin.jvm.internal.q.g(name, "name");
        kotlin.jvm.internal.q.g(create, "create");
        if (list != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                JSONObject jSONObject2 = (JSONObject) create.invoke(it.next());
                if (jSONObject2 != null) {
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put(name, jSONArray);
        }
        return jSONObject;
    }

    public static final JSONObject d(JSONObject jSONObject, String name, Function1 expand) throws JSONException {
        kotlin.jvm.internal.q.g(jSONObject, "<this>");
        kotlin.jvm.internal.q.g(name, "name");
        kotlin.jvm.internal.q.g(expand, "expand");
        JSONObject jSONObject2 = new JSONObject();
        expand.invoke(jSONObject2);
        jSONObject.put(name, jSONObject2);
        return jSONObject;
    }

    public static final JSONObject e(JSONObject jSONObject, String name, Map map) throws JSONException {
        kotlin.jvm.internal.q.g(jSONObject, "<this>");
        kotlin.jvm.internal.q.g(name, "name");
        if (map != null) {
            d(jSONObject, name, new a(map));
        }
        return jSONObject;
    }

    public static final JSONObject f(JSONObject jSONObject, Map map) throws JSONException {
        kotlin.jvm.internal.q.g(jSONObject, "<this>");
        kotlin.jvm.internal.q.g(map, "map");
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value == null) {
                value = JSONObject.NULL;
            }
            jSONObject.put(str, value);
        }
        return jSONObject;
    }

    public static final JSONObject g(JSONObject jSONObject, String name, Object obj) throws JSONException {
        kotlin.jvm.internal.q.g(jSONObject, "<this>");
        kotlin.jvm.internal.q.g(name, "name");
        if (obj != null) {
            jSONObject.put(name, obj);
        }
        return jSONObject;
    }

    public static final Boolean h(JSONObject jSONObject, String name) {
        kotlin.jvm.internal.q.g(jSONObject, "<this>");
        kotlin.jvm.internal.q.g(name, "name");
        if (jSONObject.has(name)) {
            return Boolean.valueOf(jSONObject.getBoolean(name));
        }
        return null;
    }

    public static final Double i(JSONObject jSONObject, String name) {
        kotlin.jvm.internal.q.g(jSONObject, "<this>");
        kotlin.jvm.internal.q.g(name, "name");
        if (jSONObject.has(name)) {
            return Double.valueOf(jSONObject.getDouble(name));
        }
        return null;
    }

    public static final Integer j(JSONObject jSONObject, String name) {
        kotlin.jvm.internal.q.g(jSONObject, "<this>");
        kotlin.jvm.internal.q.g(name, "name");
        if (jSONObject.has(name)) {
            return Integer.valueOf(jSONObject.getInt(name));
        }
        return null;
    }

    public static final JSONObject k(JSONObject jSONObject, String name) {
        kotlin.jvm.internal.q.g(jSONObject, "<this>");
        kotlin.jvm.internal.q.g(name, "name");
        if (jSONObject.has(name)) {
            return jSONObject.getJSONObject(name);
        }
        return null;
    }

    public static final Long l(JSONObject jSONObject, String name) {
        kotlin.jvm.internal.q.g(jSONObject, "<this>");
        kotlin.jvm.internal.q.g(name, "name");
        if (jSONObject.has(name)) {
            return Long.valueOf(jSONObject.getLong(name));
        }
        return null;
    }

    public static final String m(JSONObject jSONObject, String name) {
        kotlin.jvm.internal.q.g(jSONObject, "<this>");
        kotlin.jvm.internal.q.g(name, "name");
        if (jSONObject.has(name)) {
            return jSONObject.getString(name);
        }
        return null;
    }

    public static final List n(JSONArray jSONArray) {
        kotlin.jvm.internal.q.g(jSONArray, "<this>");
        int length = jSONArray.length();
        ArrayList arrayList = new ArrayList(length);
        for (int i10 = 0; i10 < length; i10++) {
            Object objOpt = jSONArray.opt(i10);
            if (JSONObject.NULL.equals(objOpt)) {
                arrayList.add(null);
            } else if (objOpt instanceof JSONArray) {
                arrayList.add(n((JSONArray) objOpt));
            } else if (objOpt instanceof JSONObject) {
                arrayList.add(o((JSONObject) objOpt));
            } else {
                arrayList.add(objOpt);
            }
        }
        return arrayList;
    }

    public static final Map o(JSONObject jSONObject) throws JSONException {
        kotlin.jvm.internal.q.g(jSONObject, "<this>");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        kotlin.jvm.internal.q.f(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objN = jSONObject.get(next);
            kotlin.jvm.internal.q.d(next);
            if (JSONObject.NULL.equals(objN)) {
                objN = null;
            } else if (objN instanceof JSONObject) {
                objN = o((JSONObject) objN);
            } else if (objN instanceof JSONArray) {
                objN = n((JSONArray) objN);
            }
            map.put(next, objN);
        }
        return map;
    }
}
