package p074f3;

import A4.a;
import Rb.m;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import com.amazon.a.a.o.b;
import com.android.vending.billing.IInAppBillingService;
import com.facebook.M;
import com.revenuecat.purchases.google.history.BillingConstants;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f27992a = new q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashMap f27993b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final HashMap f27994c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f27995d = M.m().getPackageName();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final SharedPreferences f27996e = M.m().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final SharedPreferences f27997f = M.m().getSharedPreferences("com.facebook.internal.PURCHASE", 0);

    private q() {
    }

    public static final Object a(Context context, IBinder iBinder) {
        if (a.c(q.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.q.g(context, "context");
            return f27992a.n(context, "com.android.vending.billing.IInAppBillingService$Stub", "asInterface", null, new Object[]{iBinder});
        } catch (Throwable th) {
            a.b(th, q.class);
            return null;
        }
    }

    public static final void b() {
        if (a.c(q.class)) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences sharedPreferences = f27996e;
            long j10 = sharedPreferences.getLong("LAST_CLEARED_TIME", 0L);
            if (j10 == 0) {
                sharedPreferences.edit().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
            } else if (jCurrentTimeMillis - j10 > 604800) {
                sharedPreferences.edit().clear().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
            }
        } catch (Throwable th) {
            a.b(th, q.class);
        }
    }

    private final ArrayList c(ArrayList arrayList) {
        if (a.c(this)) {
            return null;
        }
        try {
            ArrayList arrayList2 = new ArrayList();
            SharedPreferences.Editor editorEdit = f27997f.edit();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    String string = jSONObject.getString("productId");
                    long j10 = jSONObject.getLong("purchaseTime");
                    String string2 = jSONObject.getString("purchaseToken");
                    if (jCurrentTimeMillis - (j10 / 1000) <= 86400 && !kotlin.jvm.internal.q.b(f27997f.getString(string, ""), string2)) {
                        editorEdit.putString(string, string2);
                        arrayList2.add(str);
                    }
                } catch (JSONException unused) {
                }
            }
            editorEdit.apply();
            return arrayList2;
        } catch (Throwable th) {
            a.b(th, this);
            return null;
        }
    }

    private final Class d(Context context, String str) {
        if (a.c(this)) {
            return null;
        }
        try {
            HashMap map = f27994c;
            Class cls = (Class) map.get(str);
            if (cls != null) {
                return cls;
            }
            Class clsB = u.b(context, str);
            if (clsB == null) {
                return clsB;
            }
            map.put(str, clsB);
            return clsB;
        } catch (Throwable th) {
            a.b(th, this);
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x0070  */
    private final Method e(Class cls, String str) {
        Class[] clsArr;
        if (a.c(this)) {
            return null;
        }
        try {
            HashMap map = f27993b;
            Method method = (Method) map.get(str);
            if (method != null) {
                return method;
            }
            Class TYPE = Integer.TYPE;
            switch (str) {
                case "getPurchases":
                    kotlin.jvm.internal.q.f(TYPE, "TYPE");
                    clsArr = new Class[]{TYPE, String.class, String.class, String.class};
                    break;
                case "isBillingSupported":
                    kotlin.jvm.internal.q.f(TYPE, "TYPE");
                    clsArr = new Class[]{TYPE, String.class, String.class};
                    break;
                case "asInterface":
                    clsArr = new Class[]{IBinder.class};
                    break;
                case "getPurchaseHistory":
                    kotlin.jvm.internal.q.f(TYPE, "TYPE");
                    clsArr = new Class[]{TYPE, String.class, String.class, String.class, Bundle.class};
                    break;
                case "getSkuDetails":
                    kotlin.jvm.internal.q.f(TYPE, "TYPE");
                    clsArr = new Class[]{TYPE, String.class, String.class, Bundle.class};
                    break;
                default:
                    clsArr = null;
                    break;
            }
            Method methodC = clsArr == null ? u.c(cls, str, null) : u.c(cls, str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (methodC != null) {
                map.put(str, methodC);
            }
            return methodC;
        } catch (Throwable th) {
            a.b(th, this);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0089  */
    private final ArrayList f(Context context, Object obj, String str) {
        ArrayList<String> stringArrayList;
        if (a.c(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (o(context, obj, str)) {
                int i10 = 0;
                String string = null;
                boolean z10 = false;
                do {
                    Object objN = n(context, IInAppBillingService.DESCRIPTOR, "getPurchaseHistory", obj, new Object[]{6, f27995d, str, string, new Bundle()});
                    if (objN != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        Bundle bundle = (Bundle) objN;
                        if (bundle.getInt(BillingConstants.RESPONSE_CODE) != 0 || (stringArrayList = bundle.getStringArrayList(BillingConstants.INAPP_PURCHASE_DATA_LIST)) == null) {
                            string = null;
                        } else {
                            for (String str2 : stringArrayList) {
                                try {
                                    if (jCurrentTimeMillis - (new JSONObject(str2).getLong("purchaseTime") / 1000) > 1200) {
                                        z10 = true;
                                        break;
                                    }
                                    arrayList.add(str2);
                                    i10++;
                                } catch (JSONException unused) {
                                }
                            }
                            string = bundle.getString(BillingConstants.INAPP_CONTINUATION_TOKEN);
                        }
                    } else {
                        string = null;
                    }
                    if (i10 >= 30 || string == null) {
                        break;
                    }
                } while (!z10);
            }
            return arrayList;
        } catch (Throwable th) {
            a.b(th, this);
            return null;
        }
    }

    public static final ArrayList g(Context context, Object obj) {
        q qVar;
        Class clsD;
        if (a.c(q.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.q.g(context, "context");
            ArrayList arrayList = new ArrayList();
            if (obj != null && (clsD = (qVar = f27992a).d(context, IInAppBillingService.DESCRIPTOR)) != null && qVar.e(clsD, "getPurchaseHistory") != null) {
                return qVar.c(qVar.f(context, obj, "inapp"));
            }
            return arrayList;
        } catch (Throwable th) {
            a.b(th, q.class);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0056  */
    private final ArrayList h(Context context, Object obj, String str) {
        if (a.c(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (obj != null && o(context, obj, str)) {
                int size = 0;
                String string = null;
                while (true) {
                    Context context2 = context;
                    Object obj2 = obj;
                    try {
                        Object objN = n(context2, IInAppBillingService.DESCRIPTOR, "getPurchases", obj2, new Object[]{3, f27995d, str, string});
                        if (objN == null) {
                            string = null;
                            if (size >= 30) {
                                break;
                            }
                            break;
                            break;
                        }
                        Bundle bundle = (Bundle) objN;
                        if (bundle.getInt(BillingConstants.RESPONSE_CODE) == 0) {
                            ArrayList<String> stringArrayList = bundle.getStringArrayList(BillingConstants.INAPP_PURCHASE_DATA_LIST);
                            if (stringArrayList == null) {
                                break;
                            }
                            size += stringArrayList.size();
                            arrayList.addAll(stringArrayList);
                            string = bundle.getString(BillingConstants.INAPP_CONTINUATION_TOKEN);
                        } else {
                            string = null;
                        }
                        if (size >= 30 || string == null) {
                            break;
                        }
                        context = context2;
                        obj = obj2;
                    } catch (Throwable th) {
                        th = th;
                        a.b(th, this);
                        return null;
                    }
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static final ArrayList i(Context context, Object obj) {
        if (a.c(q.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.q.g(context, "context");
            q qVar = f27992a;
            return qVar.c(qVar.h(context, obj, "inapp"));
        } catch (Throwable th) {
            a.b(th, q.class);
            return null;
        }
    }

    public static final ArrayList j(Context context, Object obj) {
        if (a.c(q.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.q.g(context, "context");
            q qVar = f27992a;
            return qVar.c(qVar.h(context, obj, "subs"));
        } catch (Throwable th) {
            a.b(th, q.class);
            return null;
        }
    }

    public static final Map k(Context context, ArrayList skuList, Object obj, boolean z10) {
        if (a.c(q.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.q.g(context, "context");
            kotlin.jvm.internal.q.g(skuList, "skuList");
            Map mapP = f27992a.p(skuList);
            ArrayList arrayList = new ArrayList();
            Iterator it = skuList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!mapP.containsKey(str)) {
                    arrayList.add(str);
                }
            }
            mapP.putAll(f27992a.l(context, arrayList, obj, z10));
            return mapP;
        } catch (Throwable th) {
            a.b(th, q.class);
            return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    private final Map l(Context context, ArrayList arrayList, Object obj, boolean z10) {
        if (a.c(this)) {
            return null;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (obj != null && !arrayList.isEmpty()) {
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("ITEM_ID_LIST", arrayList);
                try {
                    Object objN = n(context, IInAppBillingService.DESCRIPTOR, "getSkuDetails", obj, new Object[]{3, f27995d, z10 ? "subs" : "inapp", bundle});
                    if (objN != null) {
                        Bundle bundle2 = (Bundle) objN;
                        if (bundle2.getInt(BillingConstants.RESPONSE_CODE) == 0) {
                            ArrayList<String> stringArrayList = bundle2.getStringArrayList("DETAILS_LIST");
                            if (stringArrayList != null && arrayList.size() == stringArrayList.size()) {
                                int size = arrayList.size();
                                for (int i10 = 0; i10 < size; i10++) {
                                    Object obj2 = arrayList.get(i10);
                                    kotlin.jvm.internal.q.f(obj2, "skuList[i]");
                                    String str = stringArrayList.get(i10);
                                    kotlin.jvm.internal.q.f(str, "skuDetailsList[i]");
                                    linkedHashMap.put(obj2, str);
                                }
                            }
                            q(linkedHashMap);
                            return linkedHashMap;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    a.b(th, this);
                    return null;
                }
            }
            return linkedHashMap;
        } catch (Throwable th2) {
            th = th2;
            a.b(th, this);
            return null;
        }
    }

    private final Object n(Context context, String str, String str2, Object obj, Object[] objArr) {
        Method methodE;
        if (a.c(this)) {
            return null;
        }
        try {
            Class clsD = d(context, str);
            if (clsD == null || (methodE = e(clsD, str2)) == null) {
                return null;
            }
            return u.e(clsD, methodE, obj, Arrays.copyOf(objArr, objArr.length));
        } catch (Throwable th) {
            a.b(th, this);
            return null;
        }
    }

    private final boolean o(Context context, Object obj, String str) {
        if (a.c(this) || obj == null) {
            return false;
        }
        try {
            try {
                Object objN = n(context, IInAppBillingService.DESCRIPTOR, "isBillingSupported", obj, new Object[]{3, f27995d, str});
                return objN != null && ((Integer) objN).intValue() == 0;
            } catch (Throwable th) {
                th = th;
                a.b(th, this);
                return false;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final Map p(ArrayList arrayList) {
        if (a.c(this)) {
            return null;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String sku = (String) it.next();
                String string = f27996e.getString(sku, null);
                if (string != null) {
                    List listZ0 = m.z0(string, new String[]{";"}, false, 2, 2, null);
                    if (jCurrentTimeMillis - Long.parseLong((String) listZ0.get(0)) < 43200) {
                        kotlin.jvm.internal.q.f(sku, "sku");
                        linkedHashMap.put(sku, listZ0.get(1));
                    } else {
                        continue;
                    }
                }
            }
            return linkedHashMap;
        } catch (Throwable th) {
            a.b(th, this);
            return null;
        }
    }

    private final void q(Map map) {
        if (a.c(this)) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences.Editor editorEdit = f27996e.edit();
            for (Map.Entry entry : map.entrySet()) {
                editorEdit.putString((String) entry.getKey(), jCurrentTimeMillis + ';' + ((String) entry.getValue()));
            }
            editorEdit.apply();
        } catch (Throwable th) {
            a.b(th, this);
        }
    }

    public final boolean m(String skuDetail) {
        if (a.c(this)) {
            return false;
        }
        try {
            kotlin.jvm.internal.q.g(skuDetail, "skuDetail");
            try {
                String strOptString = new JSONObject(skuDetail).optString(b.f17868p);
                return strOptString != null && strOptString.length() > 0;
            } catch (JSONException unused) {
            }
        } catch (Throwable th) {
            a.b(th, this);
            return false;
        }
    }
}
