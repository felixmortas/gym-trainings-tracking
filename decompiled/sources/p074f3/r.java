package p074f3;

import A4.a;
import Rb.m;
import android.content.SharedPreferences;
import com.facebook.M;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.q;
import org.json.JSONObject;
import p102h3.k;
import p306wb.L;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f27998a = new r();

    private r() {
    }

    public static final void c() {
        if (a.c(r.class)) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = M.m().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);
            SharedPreferences sharedPreferences2 = M.m().getSharedPreferences("com.facebook.internal.PURCHASE", 0);
            sharedPreferences.edit().clear().apply();
            sharedPreferences2.edit().clear().apply();
            M.m().getSharedPreferences("com.facebook.internal.iap.PRODUCT_DETAILS", 0).edit().clear().apply();
        } catch (Throwable th) {
            a.b(th, r.class);
        }
    }

    public static final void d(Map purchaseDetailsMap, Map skuDetailsMap, boolean z10, String packageName, u.a billingClientVersion, boolean z11) {
        if (a.c(r.class)) {
            return;
        }
        try {
            q.g(purchaseDetailsMap, "purchaseDetailsMap");
            q.g(skuDetailsMap, "skuDetailsMap");
            q.g(packageName, "packageName");
            q.g(billingClientVersion, "billingClientVersion");
            r rVar = f27998a;
            rVar.f(rVar.b(rVar.a(purchaseDetailsMap, z10), skuDetailsMap, packageName), z10, billingClientVersion, z11);
        } catch (Throwable th) {
            a.b(th, r.class);
        }
    }

    public static final boolean e() {
        if (a.c(r.class)) {
            return false;
        }
        try {
            return !M.m().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0).contains("APP_HAS_BEEN_LAUNCHED_KEY");
        } catch (Throwable th) {
            a.b(th, r.class);
            return false;
        }
    }

    private final void f(Map map, boolean z10, u.a aVar, boolean z11) {
        if (a.c(this)) {
            return;
        }
        try {
            for (Map.Entry entry : map.entrySet()) {
                k.j((String) entry.getKey(), (String) entry.getValue(), z10, aVar, z11);
            }
        } catch (Throwable th) {
            a.b(th, this);
        }
    }

    public static final void g() {
        if (a.c(r.class)) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = M.m().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0);
            long jMax = Math.max(Math.max(sharedPreferences.getLong("TIME_OF_LAST_LOGGED_PURCHASE", 0L), sharedPreferences.getLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", 0L)), 1736528400000L);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            SharedPreferences sharedPreferences2 = M.m().getSharedPreferences("com.facebook.internal.iap.PRODUCT_DETAILS", 0);
            if (sharedPreferences2.contains("PURCHASE_DETAILS_SET")) {
                Set<String> stringSet = sharedPreferences2.getStringSet("PURCHASE_DETAILS_SET", new HashSet());
                if (stringSet == null) {
                    stringSet = new HashSet<>();
                }
                copyOnWriteArraySet.addAll(stringSet);
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    try {
                        long j10 = Long.parseLong((String) m.z0((String) it.next(), new String[]{";"}, false, 2, 2, null).get(1)) * 1000;
                        if (Math.abs(String.valueOf(j10).length() - 13) < Math.log10(1000.0d)) {
                            jMax = Math.max(jMax, j10);
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", jMax).apply();
            sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_PURCHASE", jMax).apply();
            c();
        } catch (Throwable th) {
            a.b(th, r.class);
        }
    }

    public static final void h() {
        if (a.c(r.class)) {
            return;
        }
        try {
            try {
                M.m().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0).edit().putBoolean("APP_HAS_BEEN_LAUNCHED_KEY", true).apply();
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            a.b(th, r.class);
        }
    }

    public static final void i() {
        if (a.c(r.class)) {
            return;
        }
        try {
            h();
            try {
                SharedPreferences sharedPreferences = M.m().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0);
                long jCurrentTimeMillis = System.currentTimeMillis();
                sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", jCurrentTimeMillis).apply();
                sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_PURCHASE", jCurrentTimeMillis).apply();
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            a.b(th, r.class);
        }
    }

    public final Map a(Map purchaseDetailsMap, boolean z10) {
        if (a.c(this)) {
            return null;
        }
        try {
            q.g(purchaseDetailsMap, "purchaseDetailsMap");
            SharedPreferences sharedPreferences = M.m().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0);
            long j10 = z10 ? sharedPreferences.getLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", 1736528400000L) : sharedPreferences.getLong("TIME_OF_LAST_LOGGED_PURCHASE", 1736528400000L);
            long jMax = 0;
            for (Map.Entry entry : L.x(purchaseDetailsMap).entrySet()) {
                String str = (String) entry.getKey();
                JSONObject jSONObject = (JSONObject) entry.getValue();
                try {
                    if (jSONObject.has("purchaseToken") && jSONObject.has("purchaseTime")) {
                        long j11 = jSONObject.getLong("purchaseTime");
                        if (j11 <= j10) {
                            purchaseDetailsMap.remove(str);
                        }
                        jMax = Math.max(jMax, j11);
                    }
                } catch (Exception unused) {
                }
            }
            if (jMax >= j10) {
                if (z10) {
                    sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", jMax).apply();
                } else {
                    sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_PURCHASE", jMax).apply();
                }
            }
            return new HashMap(purchaseDetailsMap);
        } catch (Throwable th) {
            a.b(th, this);
            return null;
        }
    }

    public final Map b(Map purchaseDetailsMap, Map skuDetailsMap, String packageName) {
        if (a.c(this)) {
            return null;
        }
        try {
            q.g(purchaseDetailsMap, "purchaseDetailsMap");
            q.g(skuDetailsMap, "skuDetailsMap");
            q.g(packageName, "packageName");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : purchaseDetailsMap.entrySet()) {
                String str = (String) entry.getKey();
                JSONObject jSONObject = (JSONObject) entry.getValue();
                JSONObject jSONObject2 = (JSONObject) skuDetailsMap.get(str);
                try {
                    jSONObject.put("packageName", packageName);
                    if (jSONObject2 != null) {
                        String string = jSONObject.toString();
                        q.f(string, "purchaseDetail.toString()");
                        String string2 = jSONObject2.toString();
                        q.f(string2, "skuDetail.toString()");
                        linkedHashMap.put(string, string2);
                    }
                } catch (Exception unused) {
                }
            }
            return linkedHashMap;
        } catch (Throwable th) {
            a.b(th, this);
            return null;
        }
    }
}
