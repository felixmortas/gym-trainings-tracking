package fit.epilog.app;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: fit.epilog.app.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1988a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1988a f28149a = new C1988a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Rb.j f28150b = new Rb.j("^https://([a-z0-9](?:[a-z0-9-]*[a-z0-9])?(?:\\.[a-z0-9](?:[a-z0-9-]*[a-z0-9])?)*)(?::443)?$");

    private C1988a() {
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0060 A[RETURN] */
    private final String a(String str) {
        List listB;
        if (str != null) {
            Rb.h hVarC = f28150b.c(str);
            String str2 = (hVarC == null || (listB = hVarC.b()) == null) ? null : (String) listB.get(1);
            if (str2 != null && str2.length() <= 253) {
                List listY0 = Rb.m.y0(str2, new char[]{com.amazon.a.a.o.c.a.b.f17916a}, false, 0, 6, null);
                if (listY0 == null || !listY0.isEmpty()) {
                    Iterator it = listY0.iterator();
                    while (it.hasNext()) {
                        if (((String) it.next()).length() > 63) {
                        }
                    }
                    if (kotlin.jvm.internal.q.b(str2, "api.epilog.fit")) {
                        return str2;
                    }
                } else if (kotlin.jvm.internal.q.b(str2, "api.epilog.fit")) {
                    return str2;
                }
            }
        }
        return null;
    }

    public final String b(boolean z10, String str, String str2, String str3) {
        String strA;
        if (kotlin.jvm.internal.q.b(str3, "fit.epilog.app.b2integratedqa")) {
            return null;
        }
        if (kotlin.jvm.internal.q.b(str3, "fit.epilog.app.recipe") && (!z10 || !kotlin.jvm.internal.q.b(str, "recipe"))) {
            return null;
        }
        if (!z10) {
            return BuildConfig.EPILOG_API_ORIGIN;
        }
        if (kotlin.jvm.internal.q.b(str, BuildConfig.EPILOG_NETWORK_MODE) && (str2 == null || str2.length() == 0 || kotlin.jvm.internal.q.b(str2, BuildConfig.EPILOG_API_ORIGIN))) {
            return BuildConfig.EPILOG_API_ORIGIN;
        }
        if (!kotlin.jvm.internal.q.b(str, "recipe") || !kotlin.jvm.internal.q.b(str3, "fit.epilog.app.recipe") || (strA = a(str2)) == null) {
            return null;
        }
        return "https://" + strA;
    }
}
