package p074f3;

import Rb.h;
import Rb.j;
import android.content.Context;
import android.util.Log;
import io.sentry.protocol.OperatingSystem;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONObject;
import p306wb.AbstractC2392i;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class o implements i {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private static o f27942Q;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Method f27946A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Method f27947B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Method f27948C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final Method f27949D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Method f27950E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final Method f27951F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Method f27952G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final Method f27953H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final Method f27954I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final Method f27955J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final Method f27956K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final Method f27957L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final Method f27958M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f27959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f27960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class f27961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Class f27962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Class f27963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class f27964f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Class f27965g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Class f27966h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Class f27967i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Class f27968j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Class f27969k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Class f27970l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Class f27971m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Class f27972n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Class f27973o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Class f27974p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Class f27975q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Class f27976r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Method f27977s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Method f27978t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Method f27979u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Method f27980v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Method f27981w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Method f27982x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Method f27983y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Method f27984z;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final a f27939N = new a(null);

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final String f27940O = o.class.getCanonicalName();

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final AtomicBoolean f27941P = new AtomicBoolean(false);

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private static final Map f27943R = new ConcurrentHashMap();

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static final Map f27944S = new ConcurrentHashMap();

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private static final Map f27945T = new ConcurrentHashMap();

    public static final class a implements InvocationHandler {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Object a(Context context, Class cls, Class cls2, Class cls3) {
            Object objE;
            Method methodD = u.d(cls, "newBuilder", Context.class);
            Method methodD2 = u.d(cls2, "setListener", cls3);
            Method methodD3 = u.d(cls2, com.amazon.a.a.o.b.f17853ac, new Class[0]);
            Method methodD4 = u.d(cls2, OperatingSystem.JsonKeys.BUILD, new Class[0]);
            if (methodD4 == null || methodD2 == null || methodD == null || methodD3 == null || (objE = u.e(cls2, methodD2, u.e(cls, methodD, null, context), Proxy.newProxyInstance(cls3.getClassLoader(), new Class[]{cls3}, this))) == null) {
                return null;
            }
            return u.e(cls2, methodD4, u.e(cls2, methodD3, objE, new Object[0]), new Object[0]);
        }

        private final o b(Context context) {
            Class clsA = u.a("com.android.billingclient.api.BillingClient");
            Class clsA2 = u.a("com.android.billingclient.api.Purchase");
            Class clsA3 = u.a("com.android.billingclient.api.ProductDetails");
            Class clsA4 = u.a("com.android.billingclient.api.PurchaseHistoryRecord");
            Class clsA5 = u.a("com.android.billingclient.api.QueryProductDetailsParams$Product");
            Class clsA6 = u.a("com.android.billingclient.api.BillingResult");
            Class clsA7 = u.a("com.android.billingclient.api.QueryProductDetailsParams");
            Class clsA8 = u.a("com.android.billingclient.api.QueryPurchaseHistoryParams");
            Class clsA9 = u.a("com.android.billingclient.api.QueryPurchasesParams");
            Class clsA10 = u.a("com.android.billingclient.api.QueryProductDetailsParams$Builder");
            Class clsA11 = u.a("com.android.billingclient.api.QueryPurchaseHistoryParams$Builder");
            Class clsA12 = u.a("com.android.billingclient.api.QueryPurchasesParams$Builder");
            Class clsA13 = u.a("com.android.billingclient.api.QueryProductDetailsParams$Product$Builder");
            Class clsA14 = u.a("com.android.billingclient.api.BillingClient$Builder");
            Class clsA15 = u.a("com.android.billingclient.api.PurchasesUpdatedListener");
            Class clsA16 = u.a("com.android.billingclient.api.BillingClientStateListener");
            Class clsA17 = u.a("com.android.billingclient.api.ProductDetailsResponseListener");
            Class clsA18 = u.a("com.android.billingclient.api.PurchasesResponseListener");
            Class clsA19 = u.a("com.android.billingclient.api.PurchaseHistoryResponseListener");
            if (clsA == null || clsA2 == null || clsA3 == null || clsA4 == null || clsA5 == null || clsA6 == null || clsA7 == null || clsA8 == null || clsA9 == null || clsA10 == null || clsA11 == null || clsA12 == null || clsA13 == null || clsA14 == null || clsA15 == null || clsA16 == null || clsA17 == null || clsA18 == null || clsA19 == null) {
                Log.w(o.h(), "Failed to create Google Play billing library wrapper for in-app purchase auto-logging");
                return null;
            }
            Method methodD = u.d(clsA, "queryPurchasesAsync", clsA9, clsA18);
            Method methodD2 = u.d(clsA9, "newBuilder", new Class[0]);
            Method methodD3 = u.d(clsA12, OperatingSystem.JsonKeys.BUILD, new Class[0]);
            Method methodD4 = u.d(clsA12, "setProductType", String.class);
            Method methodD5 = u.d(clsA2, "getOriginalJson", new Class[0]);
            Method methodD6 = u.d(clsA, "queryPurchaseHistoryAsync", clsA8, clsA19);
            Method methodD7 = u.d(clsA8, "newBuilder", new Class[0]);
            Method methodD8 = u.d(clsA11, OperatingSystem.JsonKeys.BUILD, new Class[0]);
            Method methodD9 = u.d(clsA11, "setProductType", String.class);
            Method methodD10 = u.d(clsA4, "getOriginalJson", new Class[0]);
            Method methodD11 = u.d(clsA, "queryProductDetailsAsync", clsA7, clsA17);
            Method methodD12 = u.d(clsA7, "newBuilder", new Class[0]);
            Method methodD13 = u.d(clsA10, OperatingSystem.JsonKeys.BUILD, new Class[0]);
            Method methodD14 = u.d(clsA10, "setProductList", List.class);
            Method methodD15 = u.d(clsA5, "newBuilder", new Class[0]);
            Method methodD16 = u.d(clsA13, OperatingSystem.JsonKeys.BUILD, new Class[0]);
            Method methodD17 = u.d(clsA13, "setProductId", String.class);
            Method methodD18 = u.d(clsA13, "setProductType", String.class);
            Method methodD19 = u.d(clsA3, "toString", new Class[0]);
            Method methodD20 = u.d(clsA, "startConnection", clsA16);
            Method methodD21 = u.d(clsA6, "getResponseCode", new Class[0]);
            if (methodD == null || methodD2 == null || methodD3 == null || methodD4 == null || methodD5 == null || methodD6 == null || methodD7 == null || methodD8 == null || methodD9 == null || methodD10 == null || methodD11 == null || methodD12 == null || methodD13 == null || methodD14 == null || methodD15 == null || methodD16 == null || methodD17 == null || methodD18 == null || methodD19 == null || methodD20 == null || methodD21 == null) {
                Log.w(o.h(), "Failed to create Google Play billing library wrapper for in-app purchase auto-logging");
                return null;
            }
            Object objA = a(context, clsA, clsA14, clsA15);
            if (objA == null) {
                Log.w(o.h(), "Failed to build a Google Play billing library wrapper for in-app purchase auto-logging");
                return null;
            }
            o.n(new o(objA, clsA, clsA2, clsA3, clsA4, clsA5, clsA6, clsA7, clsA8, clsA9, clsA10, clsA11, clsA12, clsA13, clsA16, clsA17, clsA18, clsA19, methodD, methodD2, methodD3, methodD4, methodD5, methodD6, methodD7, methodD8, methodD9, methodD10, methodD11, methodD12, methodD13, methodD14, methodD15, methodD16, methodD17, methodD18, methodD19, methodD20, methodD21, null));
            return o.e();
        }

        public final Map c() {
            return o.d();
        }

        public final synchronized o d(Context context) {
            o oVarE;
            q.g(context, "context");
            oVarE = o.e();
            if (oVarE == null) {
                oVarE = b(context);
            }
            return oVarE;
        }

        public final Map e() {
            return o.f();
        }

        public final Map f() {
            return o.g();
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method m10, Object[] objArr) {
            q.g(proxy, "proxy");
            q.g(m10, "m");
            return null;
        }

        private a() {
        }
    }

    public final class b implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object[] f27985a;

        public b(Object[] objArr) {
            this.f27985a = objArr;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method m10, Object[] objArr) {
            q.g(proxy, "proxy");
            q.g(m10, "m");
            String name = m10.getName();
            if (name == null) {
                return null;
            }
            switch (name.hashCode()) {
                case -1642587947:
                    if (name.equals("onPurchaseHistoryResponse")) {
                        o.l(o.this, this.f27985a, objArr);
                        break;
                    }
                    break;
                case -1599362358:
                    if (name.equals("onQueryPurchasesResponse")) {
                        o.m(o.this, this.f27985a, objArr);
                        break;
                    }
                    break;
                case -79406125:
                    if (name.equals("onBillingSetupFinished")) {
                        o.j(o.this, this.f27985a, objArr);
                        break;
                    }
                    break;
                case 1227540564:
                    if (name.equals("onBillingServiceDisconnected")) {
                        o.i(o.this, this.f27985a, objArr);
                        break;
                    }
                    break;
                case 1940131955:
                    if (name.equals("onProductDetailsResponse")) {
                        o.k(o.this, this.f27985a, objArr);
                        break;
                    }
                    break;
            }
            return null;
        }
    }

    public /* synthetic */ o(Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Class cls8, Class cls9, Class cls10, Class cls11, Class cls12, Class cls13, Class cls14, Class cls15, Class cls16, Class cls17, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, Method method8, Method method9, Method method10, Method method11, Method method12, Method method13, Method method14, Method method15, Method method16, Method method17, Method method18, Method method19, Method method20, Method method21, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, cls, cls2, cls3, cls4, cls5, cls6, cls7, cls8, cls9, cls10, cls11, cls12, cls13, cls14, cls15, cls16, cls17, method, method2, method3, method4, method5, method6, method7, method8, method9, method10, method11, method12, method13, method14, method15, method16, method17, method18, method19, method20, method21);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(o this$0, u.b productType, Runnable completionHandler) {
        if (A4.a.c(o.class)) {
            return;
        }
        try {
            q.g(this$0, "this$0");
            q.g(productType, "$productType");
            q.g(completionHandler, "$completionHandler");
            u.e(this$0.f27960b, this$0.f27982x, this$0.p(), this$0.s(productType), Proxy.newProxyInstance(this$0.f27976r.getClassLoader(), new Class[]{this$0.f27976r}, this$0.new b(new Object[]{productType, completionHandler})));
        } catch (Throwable th) {
            A4.a.b(th, o.class);
        }
    }

    private final void B(Runnable runnable) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            u.e(this.f27960b, this.f27957L, p(), Proxy.newProxyInstance(this.f27973o.getClassLoader(), new Class[]{this.f27973o}, new b(new Object[]{runnable})));
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public static final /* synthetic */ Map d() {
        if (A4.a.c(o.class)) {
            return null;
        }
        try {
            return f27943R;
        } catch (Throwable th) {
            A4.a.b(th, o.class);
            return null;
        }
    }

    public static final /* synthetic */ o e() {
        if (A4.a.c(o.class)) {
            return null;
        }
        try {
            return f27942Q;
        } catch (Throwable th) {
            A4.a.b(th, o.class);
            return null;
        }
    }

    public static final /* synthetic */ Map f() {
        if (A4.a.c(o.class)) {
            return null;
        }
        try {
            return f27945T;
        } catch (Throwable th) {
            A4.a.b(th, o.class);
            return null;
        }
    }

    public static final /* synthetic */ Map g() {
        if (A4.a.c(o.class)) {
            return null;
        }
        try {
            return f27944S;
        } catch (Throwable th) {
            A4.a.b(th, o.class);
            return null;
        }
    }

    public static final /* synthetic */ String h() {
        if (A4.a.c(o.class)) {
            return null;
        }
        try {
            return f27940O;
        } catch (Throwable th) {
            A4.a.b(th, o.class);
            return null;
        }
    }

    public static final /* synthetic */ void i(o oVar, Object[] objArr, Object[] objArr2) {
        if (A4.a.c(o.class)) {
            return;
        }
        try {
            oVar.t(objArr, objArr2);
        } catch (Throwable th) {
            A4.a.b(th, o.class);
        }
    }

    public static final /* synthetic */ void j(o oVar, Object[] objArr, Object[] objArr2) {
        if (A4.a.c(o.class)) {
            return;
        }
        try {
            oVar.u(objArr, objArr2);
        } catch (Throwable th) {
            A4.a.b(th, o.class);
        }
    }

    public static final /* synthetic */ void k(o oVar, Object[] objArr, Object[] objArr2) {
        if (A4.a.c(o.class)) {
            return;
        }
        try {
            oVar.v(objArr, objArr2);
        } catch (Throwable th) {
            A4.a.b(th, o.class);
        }
    }

    public static final /* synthetic */ void l(o oVar, Object[] objArr, Object[] objArr2) {
        if (A4.a.c(o.class)) {
            return;
        }
        try {
            oVar.w(objArr, objArr2);
        } catch (Throwable th) {
            A4.a.b(th, o.class);
        }
    }

    public static final /* synthetic */ void m(o oVar, Object[] objArr, Object[] objArr2) {
        if (A4.a.c(o.class)) {
            return;
        }
        try {
            oVar.x(objArr, objArr2);
        } catch (Throwable th) {
            A4.a.b(th, o.class);
        }
    }

    public static final /* synthetic */ void n(o oVar) {
        if (A4.a.c(o.class)) {
            return;
        }
        try {
            f27942Q = oVar;
        } catch (Throwable th) {
            A4.a.b(th, o.class);
        }
    }

    private final void o(Runnable runnable) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            if (f27941P.get()) {
                runnable.run();
            } else {
                B(runnable);
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    private final Object r(u.b bVar, List list) {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            if (list.isEmpty()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Object objE = u.e(this.f27972n, this.f27953H, u.e(this.f27972n, this.f27955J, u.e(this.f27972n, this.f27954I, u.e(this.f27964f, this.f27952G, null, new Object[0]), str), bVar.b()), new Object[0]);
                if (objE != null) {
                    arrayList.add(objE);
                }
            }
            return u.e(this.f27969k, this.f27950E, u.e(this.f27969k, this.f27951F, u.e(this.f27966h, this.f27949D, null, new Object[0]), arrayList), new Object[0]);
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    private final Object s(u.b bVar) {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            return u.e(this.f27970l, this.f27984z, u.e(this.f27970l, this.f27946A, u.e(this.f27967i, this.f27983y, null, new Object[0]), bVar.b()), new Object[0]);
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    private final void t(Object[] objArr, Object[] objArr2) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            f27941P.set(false);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    private final void u(Object[] objArr, Object[] objArr2) {
        Runnable runnable;
        if (A4.a.c(this) || objArr2 == null) {
            return;
        }
        try {
            if (objArr2.length == 0) {
                return;
            }
            if (q.b(u.e(this.f27965g, this.f27958M, objArr2[0], new Object[0]), 0)) {
                f27941P.set(true);
                if (objArr != null && objArr.length != 0) {
                    Object obj = objArr[0];
                    if (!(obj instanceof Runnable) || (runnable = (Runnable) obj) == null) {
                        return;
                    }
                    runnable.run();
                }
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    private final void v(Object[] objArr, Object[] objArr2) {
        Object objJ;
        String strQ;
        if (A4.a.c(this)) {
            return;
        }
        if (objArr != null) {
            try {
                objJ = AbstractC2392i.J(objArr, 0);
            } catch (Throwable th) {
                A4.a.b(th, this);
                return;
            }
        } else {
            objJ = null;
        }
        Object objJ2 = objArr2 != null ? AbstractC2392i.J(objArr2, 1) : null;
        if (objJ2 != null && (objJ2 instanceof List)) {
            Iterator it = ((List) objJ2).iterator();
            while (it.hasNext()) {
                try {
                    Object objE = u.e(this.f27962d, this.f27956K, it.next(), new Object[0]);
                    String str = objE instanceof String ? (String) objE : null;
                    if (str != null && (strQ = q(str)) != null) {
                        JSONObject jSONObject = new JSONObject(strQ);
                        if (jSONObject.has("productId")) {
                            String productId = jSONObject.getString("productId");
                            Map map = f27945T;
                            q.f(productId, "productId");
                            map.put(productId, jSONObject);
                        }
                    }
                } catch (Exception unused) {
                }
            }
            if (objJ == null || !(objJ instanceof Runnable)) {
                return;
            }
            ((Runnable) objJ).run();
        }
    }

    private final void w(Object[] objArr, Object[] objArr2) {
        Object objJ;
        if (A4.a.c(this)) {
            return;
        }
        if (objArr != null) {
            try {
                objJ = AbstractC2392i.J(objArr, 0);
            } catch (Throwable th) {
                A4.a.b(th, this);
                return;
            }
        } else {
            objJ = null;
        }
        if (objJ != null && (objJ instanceof u.b)) {
            Object objJ2 = AbstractC2392i.J(objArr, 1);
            if (objJ2 instanceof Runnable) {
                Object objJ3 = objArr2 != null ? AbstractC2392i.J(objArr2, 1) : null;
                if (objJ3 != null && (objJ3 instanceof List)) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = ((List) objJ3).iterator();
                    while (it.hasNext()) {
                        try {
                            Object objE = u.e(this.f27963e, this.f27947B, it.next(), new Object[0]);
                            String str = objE instanceof String ? (String) objE : null;
                            if (str != null) {
                                JSONObject jSONObject = new JSONObject(str);
                                if (jSONObject.has("productId")) {
                                    String productId = jSONObject.getString("productId");
                                    if (!f27945T.containsKey(productId)) {
                                        q.f(productId, "productId");
                                        arrayList.add(productId);
                                    }
                                    if (objJ == u.b.INAPP) {
                                        Map map = f27943R;
                                        q.f(productId, "productId");
                                        map.put(productId, jSONObject);
                                    } else {
                                        Map map2 = f27944S;
                                        q.f(productId, "productId");
                                        map2.put(productId, jSONObject);
                                    }
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                    if (arrayList.isEmpty()) {
                        ((Runnable) objJ2).run();
                    } else {
                        y((u.b) objJ, arrayList, (Runnable) objJ2);
                    }
                }
            }
        }
    }

    private final void x(Object[] objArr, Object[] objArr2) {
        Object objJ;
        if (A4.a.c(this)) {
            return;
        }
        if (objArr != null) {
            try {
                objJ = AbstractC2392i.J(objArr, 0);
            } catch (Throwable th) {
                A4.a.b(th, this);
                return;
            }
        } else {
            objJ = null;
        }
        if (objJ != null && (objJ instanceof u.b)) {
            Object objJ2 = AbstractC2392i.J(objArr, 1);
            if (objJ2 instanceof Runnable) {
                Object objJ3 = objArr2 != null ? AbstractC2392i.J(objArr2, 1) : null;
                if (objJ3 != null && (objJ3 instanceof List)) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = ((List) objJ3).iterator();
                    while (it.hasNext()) {
                        Object objE = u.e(this.f27961c, this.f27981w, it.next(), new Object[0]);
                        String str = objE instanceof String ? (String) objE : null;
                        if (str != null) {
                            JSONObject jSONObject = new JSONObject(str);
                            if (jSONObject.has("productId")) {
                                String productId = jSONObject.getString("productId");
                                if (!f27945T.containsKey(productId)) {
                                    q.f(productId, "productId");
                                    arrayList.add(productId);
                                }
                                if (objJ == u.b.INAPP) {
                                    Map map = f27943R;
                                    q.f(productId, "productId");
                                    map.put(productId, jSONObject);
                                } else {
                                    Map map2 = f27944S;
                                    q.f(productId, "productId");
                                    map2.put(productId, jSONObject);
                                }
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        ((Runnable) objJ2).run();
                    } else {
                        y((u.b) objJ, arrayList, (Runnable) objJ2);
                    }
                }
            }
        }
    }

    private final void y(final u.b bVar, final List list, final Runnable runnable) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            o(new Runnable() { // from class: f3.n
                @Override // java.lang.Runnable
                public final void run() {
                    o.z(this.f27935a, runnable, bVar, list);
                }
            });
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(o this$0, Runnable completionHandler, u.b productType, List productIds) {
        if (A4.a.c(o.class)) {
            return;
        }
        try {
            q.g(this$0, "this$0");
            q.g(completionHandler, "$completionHandler");
            q.g(productType, "$productType");
            q.g(productIds, "$productIds");
            Object objNewProxyInstance = Proxy.newProxyInstance(this$0.f27974p.getClassLoader(), new Class[]{this$0.f27974p}, this$0.new b(new Object[]{completionHandler}));
            Object objR = this$0.r(productType, productIds);
            if (objR != null) {
                u.e(this$0.f27960b, this$0.f27948C, this$0.p(), objR, objNewProxyInstance);
            }
        } catch (Throwable th) {
            A4.a.b(th, o.class);
        }
    }

    @Override // p074f3.i
    public void a(final u.b productType, final Runnable completionHandler) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            q.g(productType, "productType");
            q.g(completionHandler, "completionHandler");
            o(new Runnable() { // from class: f3.m
                @Override // java.lang.Runnable
                public final void run() {
                    o.A(this.f27932a, productType, completionHandler);
                }
            });
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public Object p() {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            return this.f27959a;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public final String q(String productDetailsString) {
        List listB;
        if (A4.a.c(this)) {
            return null;
        }
        try {
            q.g(productDetailsString, "productDetailsString");
            h hVarB = j.b(new j("jsonString='(.*?)'"), productDetailsString, 0, 2, null);
            if (hVarB == null || (listB = hVarB.b()) == null) {
                return null;
            }
            return (String) AbstractC2399p.f0(listB, 1);
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    private o(Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Class cls8, Class cls9, Class cls10, Class cls11, Class cls12, Class cls13, Class cls14, Class cls15, Class cls16, Class cls17, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, Method method8, Method method9, Method method10, Method method11, Method method12, Method method13, Method method14, Method method15, Method method16, Method method17, Method method18, Method method19, Method method20, Method method21) {
        this.f27959a = obj;
        this.f27960b = cls;
        this.f27961c = cls2;
        this.f27962d = cls3;
        this.f27963e = cls4;
        this.f27964f = cls5;
        this.f27965g = cls6;
        this.f27966h = cls7;
        this.f27967i = cls8;
        this.f27968j = cls9;
        this.f27969k = cls10;
        this.f27970l = cls11;
        this.f27971m = cls12;
        this.f27972n = cls13;
        this.f27973o = cls14;
        this.f27974p = cls15;
        this.f27975q = cls16;
        this.f27976r = cls17;
        this.f27977s = method;
        this.f27978t = method2;
        this.f27979u = method3;
        this.f27980v = method4;
        this.f27981w = method5;
        this.f27982x = method6;
        this.f27983y = method7;
        this.f27984z = method8;
        this.f27946A = method9;
        this.f27947B = method10;
        this.f27948C = method11;
        this.f27949D = method12;
        this.f27950E = method13;
        this.f27951F = method14;
        this.f27952G = method15;
        this.f27953H = method16;
        this.f27954I = method17;
        this.f27955J = method18;
        this.f27956K = method19;
        this.f27957L = method20;
        this.f27958M = method21;
    }
}
