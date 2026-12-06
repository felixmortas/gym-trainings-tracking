package com.onesignal.core.internal.purchases.impl;

import L7.e;
import L7.f;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import com.android.vending.billing.IInAppBillingService;
import com.revenuecat.purchases.google.history.BillingConstants;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.g;
import p010a9.m;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements com.onesignal.core.internal.startup.b, e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f24133m = new a(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static int f24134n = -99;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static Class f24135o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f24136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final W7.a f24137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final U7.e f24138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f24139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.onesignal.user.internal.identity.b f24140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ServiceConnection f24141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Object f24142g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Method f24143h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Method f24144i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f24145j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f24146k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f24147l;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Method e(Class cls) {
            Method[] methods = cls.getMethods();
            q.f(methods, "getMethods(...)");
            for (Method method : methods) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1 && q.b(parameterTypes[0], IBinder.class)) {
                    return method;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Method f(Class cls) {
            q.d(cls);
            Method[] methods = cls.getMethods();
            q.f(methods, "getMethods(...)");
            for (Method method : methods) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 4 && q.b(parameterTypes[0], Integer.TYPE) && q.b(parameterTypes[1], String.class) && q.b(parameterTypes[2], String.class) && q.b(parameterTypes[3], String.class)) {
                    return method;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Method g(Class cls) {
            q.d(cls);
            Method[] methods = cls.getMethods();
            q.f(methods, "getMethods(...)");
            for (Method method : methods) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                Class<?> returnType = method.getReturnType();
                if (parameterTypes.length == 4 && q.b(parameterTypes[0], Integer.TYPE) && q.b(parameterTypes[1], String.class) && q.b(parameterTypes[2], String.class) && q.b(parameterTypes[3], Bundle.class) && q.b(returnType, Bundle.class)) {
                    return method;
                }
            }
            return null;
        }

        public final boolean d(Context context) {
            q.g(context, "context");
            if (b.f24134n == -99) {
                b.f24134n = context.checkCallingOrSelfPermission("com.android.vending.BILLING");
            }
            try {
                if (b.f24134n == 0) {
                    b.f24135o = IInAppBillingService.class;
                }
                return b.f24134n == 0;
            } catch (Throwable unused) {
                b.f24134n = 0;
                return false;
            }
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.onesignal.core.internal.purchases.impl.b$b, reason: collision with other inner class name */
    public static final class ServiceConnectionC0414b implements ServiceConnection {
        ServiceConnectionC0414b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            q.g(name, "name");
            q.g(service, "service");
            try {
                int i10 = IInAppBillingService.Stub.f18770a;
                a aVar = b.f24133m;
                q.d(IInAppBillingService.Stub.class);
                Method methodE = aVar.e(IInAppBillingService.Stub.class);
                q.d(methodE);
                methodE.setAccessible(true);
                b.this.f24142g = methodE.invoke(null, service);
                b.this.g();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            q.g(name, "name");
            b.f24134n = -99;
            b.this.f24142g = null;
        }
    }

    public b(f _applicationService, W7.a _prefs, U7.e _operationRepo, com.onesignal.core.internal.config.b _configModelStore, com.onesignal.user.internal.identity.b _identityModelStore) {
        q.g(_applicationService, "_applicationService");
        q.g(_prefs, "_prefs");
        q.g(_operationRepo, "_operationRepo");
        q.g(_configModelStore, "_configModelStore");
        q.g(_identityModelStore, "_identityModelStore");
        this.f24136a = _applicationService;
        this.f24137b = _prefs;
        this.f24138c = _operationRepo;
        this.f24139d = _configModelStore;
        this.f24140e = _identityModelStore;
        this.f24145j = new ArrayList();
        this.f24146k = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        if (this.f24147l) {
            return;
        }
        new Thread(new Runnable() { // from class: com.onesignal.core.internal.purchases.impl.a
            @Override // java.lang.Runnable
            public final void run() {
                b.h(this.f24132a);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(b this$0) {
        q.g(this$0, "this$0");
        this$0.f24147l = true;
        try {
            if (this$0.f24143h == null) {
                Method methodF = f24133m.f(f24135o);
                this$0.f24143h = methodF;
                q.d(methodF);
                methodF.setAccessible(true);
            }
            Method method = this$0.f24143h;
            q.d(method);
            Object objInvoke = method.invoke(this$0.f24142g, 3, this$0.f24136a.g().getPackageName(), "inapp", null);
            q.e(objInvoke, "null cannot be cast to non-null type android.os.Bundle");
            Bundle bundle = (Bundle) objInvoke;
            if (bundle.getInt(BillingConstants.RESPONSE_CODE) == 0) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList<String> stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                ArrayList<String> stringArrayList2 = bundle.getStringArrayList(BillingConstants.INAPP_PURCHASE_DATA_LIST);
                q.d(stringArrayList2);
                int size = stringArrayList2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    String str = stringArrayList2.get(i10);
                    q.d(stringArrayList);
                    String str2 = stringArrayList.get(i10);
                    String string = new JSONObject(str).getString("purchaseToken");
                    if (!this$0.f24145j.contains(string) && !arrayList2.contains(string)) {
                        arrayList2.add(string);
                        arrayList.add(str2);
                    }
                }
                if (arrayList.size() > 0) {
                    this$0.i(arrayList, arrayList2);
                } else if (stringArrayList2.size() == 0) {
                    this$0.f24146k = false;
                    this$0.f24137b.h("GTPlayerPurchases", "ExistingPurchases", Boolean.FALSE);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this$0.f24147l = false;
    }

    private final void i(ArrayList arrayList, ArrayList arrayList2) {
        try {
            if (this.f24144i == null) {
                Method methodG = f24133m.g(f24135o);
                this.f24144i = methodG;
                q.d(methodG);
                methodG.setAccessible(true);
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList);
            Method method = this.f24144i;
            q.d(method);
            Object objInvoke = method.invoke(this.f24142g, 3, this.f24136a.g().getPackageName(), "inapp", bundle);
            q.e(objInvoke, "null cannot be cast to non-null type android.os.Bundle");
            Bundle bundle2 = (Bundle) objInvoke;
            if (bundle2.getInt(BillingConstants.RESPONSE_CODE) == 0) {
                ArrayList<String> stringArrayList = bundle2.getStringArrayList("DETAILS_LIST");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                q.d(stringArrayList);
                Iterator<String> it = stringArrayList.iterator();
                while (it.hasNext()) {
                    JSONObject jSONObject = new JSONObject(it.next());
                    String string = jSONObject.getString("productId");
                    String string2 = jSONObject.getString("price_currency_code");
                    BigDecimal bigDecimalDivide = new BigDecimal(jSONObject.getString("price_amount_micros")).divide(new BigDecimal(1000000));
                    q.f(bigDecimalDivide, "divide(...)");
                    q.d(string);
                    q.d(string2);
                    linkedHashMap.put(string, new g(string, string2, bigDecimalDivide));
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    String str = (String) it2.next();
                    if (linkedHashMap.containsKey(str)) {
                        Object obj = linkedHashMap.get(str);
                        q.d(obj);
                        arrayList3.add(obj);
                    }
                }
                if (arrayList3.isEmpty()) {
                    return;
                }
                U7.e.a.a(this.f24138c, new m(((com.onesignal.core.internal.config.a) this.f24139d.a()).getAppId(), ((com.onesignal.user.internal.identity.a) this.f24140e.a()).getOnesignalId(), ((com.onesignal.user.internal.identity.a) this.f24140e.a()).getExternalId(), this.f24146k, new BigDecimal(0), arrayList3), false, 2, null);
                this.f24145j.addAll(arrayList2);
                this.f24137b.f("GTPlayerPurchases", "purchaseTokens", this.f24145j.toString());
                this.f24137b.h("GTPlayerPurchases", "ExistingPurchases", Boolean.TRUE);
                this.f24146k = false;
                this.f24147l = false;
            }
        } catch (Throwable th) {
            com.onesignal.debug.internal.logging.a.w("Failed to track IAP purchases", th);
        }
    }

    private final void k() {
        if (this.f24141f != null) {
            if (this.f24142g != null) {
                g();
            }
        } else {
            ServiceConnectionC0414b serviceConnectionC0414b = new ServiceConnectionC0414b();
            this.f24141f = serviceConnectionC0414b;
            Intent intent = new Intent(BillingConstants.BILLING_SERVICE_ACTION);
            intent.setPackage(BillingConstants.VENDING_PACKAGE);
            this.f24136a.g().getApplicationContext().bindService(intent, serviceConnectionC0414b, 1);
        }
    }

    @Override // L7.e
    public void j() {
    }

    @Override // com.onesignal.core.internal.startup.b
    public void start() {
        if (f24133m.d(this.f24136a.g())) {
            try {
                JSONArray jSONArray = new JSONArray(this.f24137b.c("GTPlayerPurchases", "purchaseTokens", "[]"));
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    this.f24145j.add(jSONArray.get(i10).toString());
                }
                boolean z10 = jSONArray.length() == 0;
                this.f24146k = z10;
                if (z10) {
                    Boolean boolB = this.f24137b.b("GTPlayerPurchases", "ExistingPurchases", Boolean.TRUE);
                    q.d(boolB);
                    this.f24146k = boolB.booleanValue();
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            this.f24136a.j(this);
            k();
        }
    }

    @Override // L7.e
    public void v(boolean z10) {
        k();
    }
}
