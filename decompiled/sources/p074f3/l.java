package p074f3;

import Rb.m;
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
import p293vb.H;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes.dex */
public final class l implements i {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static l f27905s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f27910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f27911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class f27912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Class f27913d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Class f27914e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class f27915f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Class f27916g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Class f27917h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Method f27918i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Method f27919j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Method f27920k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Method f27921l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Method f27922m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Method f27923n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Method f27924o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final t f27925p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final b f27903q = new b(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f27904r = l.class.getCanonicalName();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final AtomicBoolean f27906t = new AtomicBoolean(false);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Map f27907u = new ConcurrentHashMap();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Map f27908v = new ConcurrentHashMap();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Map f27909w = new ConcurrentHashMap();

    public static final class a implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f27926a;

        public a(Runnable runnable) {
            this.f27926a = runnable;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method m10, Object[] objArr) {
            Method methodD;
            if (A4.a.c(this)) {
                return null;
            }
            try {
                q.g(proxy, "proxy");
                q.g(m10, "m");
                if (q.b(m10.getName(), "onBillingSetupFinished")) {
                    Object objJ = objArr != null ? AbstractC2392i.J(objArr, 0) : null;
                    Class clsA = u.a("com.android.billingclient.api.BillingResult");
                    if (clsA != null && (methodD = u.d(clsA, "getResponseCode", new Class[0])) != null && q.b(u.e(clsA, methodD, objJ, new Object[0]), 0)) {
                        l.f27903q.g().set(true);
                        Runnable runnable = this.f27926a;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                } else {
                    String name = m10.getName();
                    q.f(name, "m.name");
                    if (m.w(name, "onBillingServiceDisconnected", false, 2, null)) {
                        l.f27903q.g().set(false);
                    }
                }
                return null;
            } catch (Throwable th) {
                A4.a.b(th, this);
                return null;
            }
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Object a(Context context, Class cls) {
            Object objE;
            Object objE2;
            Object objE3;
            Class clsA = u.a("com.android.billingclient.api.BillingClient$Builder");
            Class clsA2 = u.a("com.android.billingclient.api.PurchasesUpdatedListener");
            if (clsA != null && clsA2 != null) {
                Method methodD = u.d(cls, "newBuilder", Context.class);
                Method methodD2 = u.d(clsA, com.amazon.a.a.o.b.f17853ac, new Class[0]);
                Method methodD3 = u.d(clsA, "setListener", clsA2);
                Method methodD4 = u.d(clsA, OperatingSystem.JsonKeys.BUILD, new Class[0]);
                if (methodD == null || methodD2 == null || methodD3 == null || methodD4 == null || (objE = u.e(cls, methodD, null, context)) == null || (objE2 = u.e(clsA, methodD3, objE, Proxy.newProxyInstance(clsA2.getClassLoader(), new Class[]{clsA2}, new d()))) == null || (objE3 = u.e(clsA, methodD2, objE2, new Object[0])) == null) {
                    return null;
                }
                return u.e(clsA, methodD4, objE3, new Object[0]);
            }
            return null;
        }

        private final l b(Context context) {
            t tVarB = t.f28005g.b();
            if (tVarB == null) {
                return null;
            }
            Class clsA = u.a("com.android.billingclient.api.BillingClient");
            Class clsA2 = u.a("com.android.billingclient.api.Purchase");
            Class clsA3 = u.a("com.android.billingclient.api.Purchase$PurchasesResult");
            Class clsA4 = u.a("com.android.billingclient.api.SkuDetails");
            Class clsA5 = u.a("com.android.billingclient.api.PurchaseHistoryRecord");
            Class clsA6 = u.a("com.android.billingclient.api.SkuDetailsResponseListener");
            Class clsA7 = u.a("com.android.billingclient.api.PurchaseHistoryResponseListener");
            if (clsA == null || clsA3 == null || clsA2 == null || clsA4 == null || clsA6 == null || clsA5 == null || clsA7 == null) {
                Log.w(l.l(), "Failed to create Google Play billing library wrapper for in-app purchase auto-logging");
                return null;
            }
            Method methodD = u.d(clsA, "queryPurchases", String.class);
            Method methodD2 = u.d(clsA3, "getPurchasesList", new Class[0]);
            Method methodD3 = u.d(clsA2, "getOriginalJson", new Class[0]);
            Method methodD4 = u.d(clsA4, "getOriginalJson", new Class[0]);
            Method methodD5 = u.d(clsA5, "getOriginalJson", new Class[0]);
            Method methodD6 = u.d(clsA, "querySkuDetailsAsync", tVarB.d(), clsA6);
            Method methodD7 = u.d(clsA, "queryPurchaseHistoryAsync", String.class, clsA7);
            if (methodD == null || methodD2 == null || methodD3 == null || methodD4 == null || methodD5 == null || methodD6 == null || methodD7 == null) {
                Log.w(l.l(), "Failed to create Google Play billing library wrapper for in-app purchase auto-logging");
                return null;
            }
            Object objA = a(context, clsA);
            if (objA == null) {
                Log.w(l.l(), "Failed to build a Google Play billing library wrapper for in-app purchase auto-logging");
                return null;
            }
            l.o(new l(objA, clsA, clsA3, clsA2, clsA4, clsA5, clsA6, clsA7, methodD, methodD2, methodD3, methodD4, methodD5, methodD6, methodD7, tVarB, null));
            return l.g();
        }

        public final Map c() {
            return l.f();
        }

        public final synchronized l d(Context context) {
            l lVarG;
            q.g(context, "context");
            lVarG = l.g();
            if (lVarG == null) {
                lVarG = b(context);
            }
            return lVarG;
        }

        public final Map e() {
            return l.j();
        }

        public final Map f() {
            return l.k();
        }

        public final AtomicBoolean g() {
            return l.m();
        }

        private b() {
        }
    }

    public final class c implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private u.b f27927a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Runnable f27928b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l f27929c;

        public c(l lVar, u.b skuType, Runnable completionHandler) {
            q.g(skuType, "skuType");
            q.g(completionHandler, "completionHandler");
            this.f27929c = lVar;
            this.f27927a = skuType;
            this.f27928b = completionHandler;
        }

        public void a(Object proxy, Method method, Object[] objArr) {
            if (A4.a.c(this)) {
                return;
            }
            try {
                q.g(proxy, "proxy");
                q.g(method, "method");
                if (q.b(method.getName(), "onPurchaseHistoryResponse")) {
                    Object objJ = objArr != null ? AbstractC2392i.J(objArr, 1) : null;
                    if (objJ != null && (objJ instanceof List)) {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = ((List) objJ).iterator();
                        while (it.hasNext()) {
                            try {
                                Object objE = u.e(l.h(this.f27929c), l.d(this.f27929c), it.next(), new Object[0]);
                                String str = objE instanceof String ? (String) objE : null;
                                if (str != null) {
                                    JSONObject jSONObject = new JSONObject(str);
                                    if (jSONObject.has("productId")) {
                                        String skuID = jSONObject.getString("productId");
                                        q.f(skuID, "skuID");
                                        arrayList.add(skuID);
                                        if (this.f27927a == u.b.INAPP) {
                                            l.f27903q.c().put(skuID, jSONObject);
                                        } else {
                                            l.f27903q.f().put(skuID, jSONObject);
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        if (arrayList.isEmpty()) {
                            this.f27928b.run();
                        } else {
                            l.n(this.f27929c, this.f27927a, arrayList, this.f27928b);
                        }
                    }
                }
            } catch (Throwable th) {
                A4.a.b(th, this);
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Method method, Object[] objArr) {
            if (A4.a.c(this)) {
                return null;
            }
            try {
                a(obj, method, objArr);
                return H.f36859a;
            } catch (Throwable th) {
                A4.a.b(th, this);
                return null;
            }
        }
    }

    public static final class d implements InvocationHandler {
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method m10, Object[] objArr) {
            if (A4.a.c(this)) {
                return null;
            }
            try {
                q.g(proxy, "proxy");
                q.g(m10, "m");
                return null;
            } catch (Throwable th) {
                A4.a.b(th, this);
                return null;
            }
        }
    }

    public final class e implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Runnable f27930a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l f27931b;

        public e(l lVar, Runnable completionHandler) {
            q.g(completionHandler, "completionHandler");
            this.f27931b = lVar;
            this.f27930a = completionHandler;
        }

        public void a(Object proxy, Method m10, Object[] objArr) {
            if (A4.a.c(this)) {
                return;
            }
            try {
                q.g(proxy, "proxy");
                q.g(m10, "m");
                if (q.b(m10.getName(), "onSkuDetailsResponse")) {
                    Object objJ = objArr != null ? AbstractC2392i.J(objArr, 1) : null;
                    if (objJ != null && (objJ instanceof List)) {
                        Iterator it = ((List) objJ).iterator();
                        while (it.hasNext()) {
                            try {
                                Object objE = u.e(l.i(this.f27931b), l.e(this.f27931b), it.next(), new Object[0]);
                                String str = objE instanceof String ? (String) objE : null;
                                if (str != null) {
                                    JSONObject jSONObject = new JSONObject(str);
                                    if (jSONObject.has("productId")) {
                                        String skuID = jSONObject.getString("productId");
                                        Map mapE = l.f27903q.e();
                                        q.f(skuID, "skuID");
                                        mapE.put(skuID, jSONObject);
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        this.f27930a.run();
                    }
                }
            } catch (Throwable th) {
                A4.a.b(th, this);
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Method method, Object[] objArr) {
            if (A4.a.c(this)) {
                return null;
            }
            try {
                a(obj, method, objArr);
                return H.f36859a;
            } catch (Throwable th) {
                A4.a.b(th, this);
                return null;
            }
        }
    }

    public /* synthetic */ l(Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, t tVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, cls, cls2, cls3, cls4, cls5, cls6, cls7, method, method2, method3, method4, method5, method6, method7, tVar);
    }

    public static final /* synthetic */ Method d(l lVar) {
        if (A4.a.c(l.class)) {
            return null;
        }
        try {
            return lVar.f27922m;
        } catch (Throwable th) {
            A4.a.b(th, l.class);
            return null;
        }
    }

    public static final /* synthetic */ Method e(l lVar) {
        if (A4.a.c(l.class)) {
            return null;
        }
        try {
            return lVar.f27921l;
        } catch (Throwable th) {
            A4.a.b(th, l.class);
            return null;
        }
    }

    public static final /* synthetic */ Map f() {
        if (A4.a.c(l.class)) {
            return null;
        }
        try {
            return f27907u;
        } catch (Throwable th) {
            A4.a.b(th, l.class);
            return null;
        }
    }

    public static final /* synthetic */ l g() {
        if (A4.a.c(l.class)) {
            return null;
        }
        try {
            return f27905s;
        } catch (Throwable th) {
            A4.a.b(th, l.class);
            return null;
        }
    }

    public static final /* synthetic */ Class h(l lVar) {
        if (A4.a.c(l.class)) {
            return null;
        }
        try {
            return lVar.f27915f;
        } catch (Throwable th) {
            A4.a.b(th, l.class);
            return null;
        }
    }

    public static final /* synthetic */ Class i(l lVar) {
        if (A4.a.c(l.class)) {
            return null;
        }
        try {
            return lVar.f27914e;
        } catch (Throwable th) {
            A4.a.b(th, l.class);
            return null;
        }
    }

    public static final /* synthetic */ Map j() {
        if (A4.a.c(l.class)) {
            return null;
        }
        try {
            return f27909w;
        } catch (Throwable th) {
            A4.a.b(th, l.class);
            return null;
        }
    }

    public static final /* synthetic */ Map k() {
        if (A4.a.c(l.class)) {
            return null;
        }
        try {
            return f27908v;
        } catch (Throwable th) {
            A4.a.b(th, l.class);
            return null;
        }
    }

    public static final /* synthetic */ String l() {
        if (A4.a.c(l.class)) {
            return null;
        }
        try {
            return f27904r;
        } catch (Throwable th) {
            A4.a.b(th, l.class);
            return null;
        }
    }

    public static final /* synthetic */ AtomicBoolean m() {
        if (A4.a.c(l.class)) {
            return null;
        }
        try {
            return f27906t;
        } catch (Throwable th) {
            A4.a.b(th, l.class);
            return null;
        }
    }

    public static final /* synthetic */ void n(l lVar, u.b bVar, List list, Runnable runnable) {
        if (A4.a.c(l.class)) {
            return;
        }
        try {
            lVar.s(bVar, list, runnable);
        } catch (Throwable th) {
            A4.a.b(th, l.class);
        }
    }

    public static final /* synthetic */ void o(l lVar) {
        if (A4.a.c(l.class)) {
            return;
        }
        try {
            f27905s = lVar;
        } catch (Throwable th) {
            A4.a.b(th, l.class);
        }
    }

    private final void p(Runnable runnable) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            if (f27906t.get()) {
                runnable.run();
            } else {
                u(runnable);
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(l this$0, u.b productType, Runnable completionHandler) {
        if (A4.a.c(l.class)) {
            return;
        }
        try {
            q.g(this$0, "this$0");
            q.g(productType, "$productType");
            q.g(completionHandler, "$completionHandler");
            u.e(this$0.f27911b, this$0.f27924o, this$0.q(), productType.b(), Proxy.newProxyInstance(this$0.f27917h.getClassLoader(), new Class[]{this$0.f27917h}, new c(this$0, productType, completionHandler)));
        } catch (Throwable th) {
            A4.a.b(th, l.class);
        }
    }

    private final void s(final u.b bVar, final List list, final Runnable runnable) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            p(new Runnable() { // from class: f3.k
                @Override // java.lang.Runnable
                public final void run() {
                    l.t(this.f27899a, runnable, bVar, list);
                }
            });
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(l this$0, Runnable completionHandler, u.b skuType, List skuIDs) {
        if (A4.a.c(l.class)) {
            return;
        }
        try {
            q.g(this$0, "this$0");
            q.g(completionHandler, "$completionHandler");
            q.g(skuType, "$skuType");
            q.g(skuIDs, "$skuIDs");
            Object objNewProxyInstance = Proxy.newProxyInstance(this$0.f27916g.getClassLoader(), new Class[]{this$0.f27916g}, new e(this$0, completionHandler));
            u.e(this$0.f27911b, this$0.f27923n, this$0.q(), this$0.f27925p.c(skuType, skuIDs), objNewProxyInstance);
        } catch (Throwable th) {
            A4.a.b(th, l.class);
        }
    }

    private final void u(Runnable runnable) {
        Method methodD;
        if (A4.a.c(this)) {
            return;
        }
        try {
            Class clsA = u.a("com.android.billingclient.api.BillingClientStateListener");
            if (clsA == null || (methodD = u.d(this.f27911b, "startConnection", clsA)) == null) {
                return;
            }
            u.e(this.f27911b, methodD, q(), Proxy.newProxyInstance(clsA.getClassLoader(), new Class[]{clsA}, new a(runnable)));
        } catch (Throwable th) {
            A4.a.b(th, this);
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
            p(new Runnable() { // from class: f3.j
                @Override // java.lang.Runnable
                public final void run() {
                    l.r(this.f27896a, productType, completionHandler);
                }
            });
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public Object q() {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            return this.f27910a;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    private l(Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, t tVar) {
        this.f27910a = obj;
        this.f27911b = cls;
        this.f27912c = cls2;
        this.f27913d = cls3;
        this.f27914e = cls4;
        this.f27915f = cls5;
        this.f27916g = cls6;
        this.f27917h = cls7;
        this.f27918i = method;
        this.f27919j = method2;
        this.f27920k = method3;
        this.f27921l = method4;
        this.f27922m = method5;
        this.f27923n = method6;
        this.f27924o = method7;
        this.f27925p = tVar;
    }
}
