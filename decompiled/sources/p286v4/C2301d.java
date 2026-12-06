package p286v4;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: v4.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2301d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2301d f36550a = new C2301d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f36551b;

    /* JADX INFO: renamed from: v4.d$a */
    public static final class a implements h {
        a() {
        }

        @Override // p286v4.C2301d.h
        public void a(Bundle bundle, String key, Object value) {
            q.g(bundle, "bundle");
            q.g(key, "key");
            q.g(value, "value");
            bundle.putBoolean(key, ((Boolean) value).booleanValue());
        }
    }

    /* JADX INFO: renamed from: v4.d$b */
    public static final class b implements h {
        b() {
        }

        @Override // p286v4.C2301d.h
        public void a(Bundle bundle, String key, Object value) {
            q.g(bundle, "bundle");
            q.g(key, "key");
            q.g(value, "value");
            bundle.putInt(key, ((Integer) value).intValue());
        }
    }

    /* JADX INFO: renamed from: v4.d$c */
    public static final class c implements h {
        c() {
        }

        @Override // p286v4.C2301d.h
        public void a(Bundle bundle, String key, Object value) {
            q.g(bundle, "bundle");
            q.g(key, "key");
            q.g(value, "value");
            bundle.putLong(key, ((Long) value).longValue());
        }
    }

    /* JADX INFO: renamed from: v4.d$d, reason: collision with other inner class name */
    public static final class C0642d implements h {
        C0642d() {
        }

        @Override // p286v4.C2301d.h
        public void a(Bundle bundle, String key, Object value) {
            q.g(bundle, "bundle");
            q.g(key, "key");
            q.g(value, "value");
            bundle.putDouble(key, ((Double) value).doubleValue());
        }
    }

    /* JADX INFO: renamed from: v4.d$e */
    public static final class e implements h {
        e() {
        }

        @Override // p286v4.C2301d.h
        public void a(Bundle bundle, String key, Object value) {
            q.g(bundle, "bundle");
            q.g(key, "key");
            q.g(value, "value");
            bundle.putString(key, (String) value);
        }
    }

    /* JADX INFO: renamed from: v4.d$f */
    public static final class f implements h {
        f() {
        }

        @Override // p286v4.C2301d.h
        public void a(Bundle bundle, String key, Object value) {
            q.g(bundle, "bundle");
            q.g(key, "key");
            q.g(value, "value");
            throw new IllegalArgumentException("Unexpected type from JSON");
        }
    }

    /* JADX INFO: renamed from: v4.d$g */
    public static final class g implements h {
        g() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p286v4.C2301d.h
        public void a(Bundle bundle, String key, Object value) throws JSONException {
            q.g(bundle, "bundle");
            q.g(key, "key");
            q.g(value, "value");
            JSONArray jSONArray = (JSONArray) value;
            ArrayList arrayList = new ArrayList();
            if (jSONArray.length() == 0) {
                bundle.putStringArrayList(key, arrayList);
                return;
            }
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                Object obj = jSONArray.get(i10);
                if (!(obj instanceof String)) {
                    throw new IllegalArgumentException("Unexpected type in an array: " + obj.getClass());
                }
                arrayList.add(obj);
            }
            bundle.putStringArrayList(key, arrayList);
        }
    }

    /* JADX INFO: renamed from: v4.d$h */
    public interface h {
        void a(Bundle bundle, String str, Object obj);
    }

    static {
        HashMap map = new HashMap();
        f36551b = map;
        map.put(Boolean.class, new a());
        map.put(Integer.class, new b());
        map.put(Long.class, new c());
        map.put(Double.class, new C0642d());
        map.put(String.class, new e());
        map.put(String[].class, new f());
        map.put(JSONArray.class, new g());
    }

    private C2301d() {
    }

    public static final Bundle a(JSONObject jsonObject) throws JSONException {
        q.g(jsonObject, "jsonObject");
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jsonObject.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Object value = jsonObject.get(key);
            if (value != JSONObject.NULL) {
                if (value instanceof JSONObject) {
                    bundle.putBundle(key, a((JSONObject) value));
                } else {
                    h hVar = (h) f36551b.get(value.getClass());
                    if (hVar == null) {
                        throw new IllegalArgumentException("Unsupported type: " + value.getClass());
                    }
                    q.f(key, "key");
                    q.f(value, "value");
                    hVar.a(bundle, key, value);
                }
            }
        }
        return bundle;
    }
}
