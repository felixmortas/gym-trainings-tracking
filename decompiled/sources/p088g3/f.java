package p088g3;

import A4.a;
import com.facebook.M;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONObject;
import p286v4.A;
import p286v4.C2319w;
import p286v4.Y;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f28327b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f28326a = new f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map f28328c = new HashMap();

    private f() {
    }

    public static final void a() {
        if (a.c(f.class)) {
            return;
        }
        try {
            f28326a.c();
            if (f28328c.isEmpty()) {
                return;
            }
            f28327b = true;
        } catch (Throwable th) {
            a.b(th, f.class);
        }
    }

    private final String b(String str) {
        if (a.c(this)) {
            return null;
        }
        try {
            for (String str2 : f28328c.keySet()) {
                HashSet hashSet = (HashSet) f28328c.get(str2);
                if (hashSet != null && hashSet.contains(str)) {
                    return str2;
                }
            }
            return null;
        } catch (Throwable th) {
            a.b(th, this);
            return null;
        }
    }

    private final void c() {
        HashSet hashSetM;
        if (a.c(this)) {
            return;
        }
        try {
            C2319w c2319wV = A.v(M.n(), false);
            if (c2319wV == null) {
                return;
            }
            try {
                f28328c = new HashMap();
                JSONArray jSONArrayR = c2319wV.r();
                if (jSONArrayR == null || jSONArrayR.length() == 0) {
                    return;
                }
                int length = jSONArrayR.length();
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObject = jSONArrayR.getJSONObject(i10);
                    boolean zHas = jSONObject.has(SubscriberAttributeKt.JSON_NAME_KEY);
                    boolean zHas2 = jSONObject.has("value");
                    if (zHas && zHas2) {
                        String string = jSONObject.getString(SubscriberAttributeKt.JSON_NAME_KEY);
                        JSONArray jSONArray = jSONObject.getJSONArray("value");
                        if (string != null && (hashSetM = Y.m(jSONArray)) != null) {
                            f28328c.put(string, hashSetM);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            a.b(th, this);
        }
    }

    public static final String d(String eventName) {
        String strB;
        if (a.c(f.class)) {
            return null;
        }
        try {
            q.g(eventName, "eventName");
            return (!f28327b || (strB = f28326a.b(eventName)) == null) ? eventName : strB;
        } catch (Throwable th) {
            a.b(th, f.class);
            return null;
        }
    }
}
