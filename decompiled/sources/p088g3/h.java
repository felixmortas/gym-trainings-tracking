package p088g3;

import A4.a;
import Rb.j;
import android.os.Bundle;
import com.facebook.M;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONObject;
import p286v4.A;
import p286v4.C2319w;
import p286v4.Y;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f28334b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f28333a = new h();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map f28335c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Map f28336d = new HashMap();

    private h() {
    }

    private final void a(JSONArray jSONArray) {
        if (a.c(this) || jSONArray == null) {
            return;
        }
        try {
            if (f28334b) {
                return;
            }
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                String key = jSONObject.getString(SubscriberAttributeKt.JSON_NAME_KEY);
                if (key != null && key.length() != 0) {
                    try {
                        JSONArray jSONArray2 = jSONObject.getJSONArray("value");
                        int length2 = jSONArray2.length();
                        for (int i11 = 0; i11 < length2; i11++) {
                            boolean z10 = jSONArray2.getJSONObject(i11).getBoolean("require_exact_match");
                            HashSet hashSetF = f(jSONArray2.getJSONObject(i11).getJSONArray("potential_matches"));
                            if (z10) {
                                Map map = f28336d;
                                q.f(key, "key");
                                HashSet hashSet = (HashSet) f28336d.get(key);
                                if (hashSet != null) {
                                    hashSet.addAll(hashSetF);
                                    hashSetF = hashSet;
                                }
                                map.put(key, hashSetF);
                            } else {
                                Map map2 = f28335c;
                                q.f(key, "key");
                                HashSet hashSet2 = (HashSet) f28335c.get(key);
                                if (hashSet2 != null) {
                                    hashSet2.addAll(hashSetF);
                                    hashSetF = hashSet2;
                                }
                                map2.put(key, hashSetF);
                            }
                        }
                    } catch (Exception unused) {
                        f28336d.remove(key);
                        f28335c.remove(key);
                    }
                }
            }
        } catch (Throwable th) {
            a.b(th, this);
        }
    }

    public static final void b() {
        if (a.c(h.class)) {
            return;
        }
        try {
            if (f28334b) {
                return;
            }
            f28333a.e();
            f28334b = (f28335c.isEmpty() && f28336d.isEmpty()) ? false : true;
        } catch (Throwable th) {
            a.b(th, h.class);
        }
    }

    private final boolean c(String str, Set set) {
        if (!a.c(this) && set != null) {
            try {
                if (set.isEmpty()) {
                    return false;
                }
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    Locale locale = Locale.ROOT;
                    String lowerCase = str2.toLowerCase(locale);
                    q.f(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    String lowerCase2 = str.toLowerCase(locale);
                    q.f(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    if (q.b(lowerCase, lowerCase2)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                a.b(th, this);
            }
        }
        return false;
    }

    private final boolean d(String str, Set set) {
        if (!a.c(this) && set != null) {
            try {
                if (set.isEmpty()) {
                    return false;
                }
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (new j((String) it.next()).d(str)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                a.b(th, this);
            }
        }
        return false;
    }

    private final void e() {
        if (a.c(this)) {
            return;
        }
        try {
            C2319w c2319wV = A.v(M.n(), false);
            if (c2319wV == null) {
                return;
            }
            a(c2319wV.t());
        } catch (Throwable th) {
            a.b(th, this);
        }
    }

    private final HashSet f(JSONArray jSONArray) {
        try {
            if (a.c(this)) {
                return null;
            }
            try {
                HashSet hashSetM = Y.m(jSONArray);
                return hashSetM == null ? new HashSet() : hashSetM;
            } catch (Exception unused) {
                return new HashSet();
            }
        } catch (Throwable th) {
            a.b(th, this);
            return null;
        }
    }

    public static final void g(Bundle bundle) {
        if (a.c(h.class)) {
            return;
        }
        try {
            if (f28334b && bundle != null) {
                ArrayList arrayList = new ArrayList();
                for (String key : bundle.keySet()) {
                    String strValueOf = String.valueOf(bundle.get(key));
                    boolean z10 = f28335c.get(key) != null;
                    boolean z11 = f28336d.get(key) != null;
                    if (z10 || z11) {
                        h hVar = f28333a;
                        boolean zD = hVar.d(strValueOf, (Set) f28335c.get(key));
                        boolean zC = hVar.c(strValueOf, (Set) f28336d.get(key));
                        if (!zD && !zC) {
                            q.f(key, "key");
                            arrayList.add(key);
                        }
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    bundle.remove((String) it.next());
                }
            }
        } catch (Throwable th) {
            a.b(th, h.class);
        }
    }
}
