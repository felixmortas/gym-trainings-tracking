package p074f3;

import io.sentry.protocol.OperatingSystem;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f28005g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static t f28006h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f28007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f28008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Method f28009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Method f28010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Method f28011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Method f28012f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final t a() {
            Class clsA = u.a("com.android.billingclient.api.SkuDetailsParams");
            Class clsA2 = u.a("com.android.billingclient.api.SkuDetailsParams$Builder");
            if (clsA == null || clsA2 == null) {
                return null;
            }
            Method methodD = u.d(clsA, "newBuilder", new Class[0]);
            Method methodD2 = u.d(clsA2, "setType", String.class);
            Method methodD3 = u.d(clsA2, "setSkusList", List.class);
            Method methodD4 = u.d(clsA2, OperatingSystem.JsonKeys.BUILD, new Class[0]);
            if (methodD == null || methodD2 == null || methodD3 == null || methodD4 == null) {
                return null;
            }
            t.b(new t(clsA, clsA2, methodD, methodD2, methodD3, methodD4));
            return t.a();
        }

        public final synchronized t b() {
            t tVarA;
            tVarA = t.a();
            if (tVarA == null) {
                tVarA = a();
            }
            return tVarA;
        }

        private a() {
        }
    }

    public t(Class skuDetailsParamsClazz, Class builderClazz, Method newBuilderMethod, Method setTypeMethod, Method setSkusListMethod, Method buildMethod) {
        q.g(skuDetailsParamsClazz, "skuDetailsParamsClazz");
        q.g(builderClazz, "builderClazz");
        q.g(newBuilderMethod, "newBuilderMethod");
        q.g(setTypeMethod, "setTypeMethod");
        q.g(setSkusListMethod, "setSkusListMethod");
        q.g(buildMethod, "buildMethod");
        this.f28007a = skuDetailsParamsClazz;
        this.f28008b = builderClazz;
        this.f28009c = newBuilderMethod;
        this.f28010d = setTypeMethod;
        this.f28011e = setSkusListMethod;
        this.f28012f = buildMethod;
    }

    public static final /* synthetic */ t a() {
        if (A4.a.c(t.class)) {
            return null;
        }
        try {
            return f28006h;
        } catch (Throwable th) {
            A4.a.b(th, t.class);
            return null;
        }
    }

    public static final /* synthetic */ void b(t tVar) {
        if (A4.a.c(t.class)) {
            return;
        }
        try {
            f28006h = tVar;
        } catch (Throwable th) {
            A4.a.b(th, t.class);
        }
    }

    public final Object c(u.b productType, List list) {
        Object objE;
        Object objE2;
        if (A4.a.c(this)) {
            return null;
        }
        try {
            q.g(productType, "productType");
            Object objE3 = u.e(this.f28007a, this.f28009c, null, new Object[0]);
            if (objE3 == null || (objE = u.e(this.f28008b, this.f28010d, objE3, productType.b())) == null || (objE2 = u.e(this.f28008b, this.f28011e, objE, list)) == null) {
                return null;
            }
            return u.e(this.f28008b, this.f28012f, objE2, new Object[0]);
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public final Class d() {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            return this.f28007a;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }
}
