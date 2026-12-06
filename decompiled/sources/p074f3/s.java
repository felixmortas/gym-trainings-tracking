package p074f3;

import Rb.m;
import V2.Q;
import V2.S;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import com.facebook.M;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.q;
import p102h3.k;
import p286v4.C2315s;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f28002d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f27999a = new s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ConcurrentHashMap f28000b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ConcurrentHashMap f28001c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicBoolean f28003e = new AtomicBoolean(false);

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28004a;

        static {
            int[] iArr = new int[u.a.values().length];
            try {
                iArr[u.a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[u.a.V1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[u.a.V2_V4.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[u.a.V5_V7.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f28004a = iArr;
        }
    }

    private s() {
    }

    public static final void a() {
        if (A4.a.c(s.class)) {
            return;
        }
        try {
            if (!k.g()) {
                r.i();
            } else {
                f28003e.set(true);
                h();
            }
        } catch (Throwable th) {
            A4.a.b(th, s.class);
        }
    }

    private final u.a b() {
        try {
            if (A4.a.c(this)) {
                return null;
            }
            try {
                Context contextM = M.m();
                ApplicationInfo applicationInfo = contextM.getPackageManager().getApplicationInfo(contextM.getPackageName(), CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
                q.f(applicationInfo, "context.packageManager.g…TA_DATA\n                )");
                String string = applicationInfo.metaData.getString("com.google.android.play.billingclient.version");
                if (string == null) {
                    return u.a.NONE;
                }
                List listZ0 = m.z0(string, new String[]{"."}, false, 3, 2, null);
                if (string.length() == 0) {
                    return u.a.V5_V7;
                }
                g("GPBL." + string);
                Integer numL = m.l((String) listZ0.get(0));
                if (numL == null) {
                    return u.a.V5_V7;
                }
                int iIntValue = numL.intValue();
                if (iIntValue == 1) {
                    return u.a.V1;
                }
                return iIntValue < 5 ? u.a.V2_V4 : u.a.V5_V7;
            } catch (Exception unused) {
                return u.a.V5_V7;
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public static /* synthetic */ String d(s sVar, Bundle bundle, Q q10, Bundle bundle2, Q q11, boolean z10, boolean z11, int i10, Object obj) {
        if (A4.a.c(s.class)) {
            return null;
        }
        try {
            return sVar.c(bundle, q10, bundle2, q11, z10, (i10 & 32) != 0 ? false : z11);
        } catch (Throwable th) {
            A4.a.b(th, s.class);
            return null;
        }
    }

    public static final String e() {
        if (A4.a.c(s.class)) {
            return null;
        }
        try {
            return f28002d;
        } catch (Throwable th) {
            A4.a.b(th, s.class);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.os.BaseBundle] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.os.BaseBundle] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r8v8 */
    public static final synchronized Bundle f(List list, long j10, boolean z10, List list2) {
        Bundle bundle;
        ?? r10;
        ?? ValueOf;
        ?? r11;
        boolean z11;
        List purchases = list;
        List purchaseParameters = list2;
        synchronized (s.class) {
            Bundle bundle2 = null;
            if (A4.a.c(s.class)) {
                return null;
            }
            try {
                q.g(purchases, "purchases");
                q.g(purchaseParameters, "purchaseParameters");
                if (purchaseParameters.isEmpty()) {
                    return null;
                }
                if (purchases.size() != purchaseParameters.size()) {
                    return null;
                }
                ArrayList<p293vb.q> arrayList = new ArrayList();
                int size = purchases.size();
                ?? bundle3 = 0;
                int i10 = 0;
                while (i10 < size) {
                    p074f3.a aVar = (p074f3.a) purchases.get(i10);
                    p293vb.q qVar = (p293vb.q) purchaseParameters.get(i10);
                    Bundle bundle4 = (Bundle) qVar.a();
                    Q q10 = (Q) qVar.b();
                    bundle = bundle2;
                    try {
                        int i11 = i10;
                        p074f3.a aVar2 = new p074f3.a(aVar.c(), new BigDecimal(String.valueOf(aVar.a())).setScale(2, RoundingMode.HALF_UP).doubleValue(), aVar.b());
                        List<p293vb.q> list3 = z10 ? (List) f28000b.get(aVar2) : (List) f28001c.get(aVar2);
                        if (list3 == null || list3.isEmpty()) {
                            r10 = bundle;
                            ValueOf = r10;
                            r11 = ValueOf;
                            z11 = false;
                        } else {
                            r10 = bundle;
                            ValueOf = r10;
                            r11 = ValueOf;
                            z11 = false;
                            for (p293vb.q qVar2 : list3) {
                                long jLongValue = ((Number) qVar2.c()).longValue();
                                p293vb.q qVar3 = (p293vb.q) qVar2.d();
                                Bundle bundle5 = (Bundle) qVar3.a();
                                Q q11 = (Q) qVar3.b();
                                if (Math.abs(j10 - jLongValue) <= p.f27987a.e() && (ValueOf == 0 || jLongValue < ValueOf.longValue())) {
                                    s sVar = f27999a;
                                    String strD = d(sVar, bundle4, q10, bundle5, q11, !z10, false, 32, null);
                                    String strC = sVar.c(bundle4, q10, bundle5, q11, !z10, true);
                                    r10 = r10;
                                    if (strC != null) {
                                        r10 = strC;
                                    }
                                    if (strD != null) {
                                        ValueOf = Long.valueOf(jLongValue);
                                        arrayList.add(new p293vb.q(aVar2, Long.valueOf(jLongValue)));
                                        z11 = true;
                                    }
                                    r11 = strD;
                                }
                            }
                        }
                        if (r10 != 0) {
                            if (bundle3 == 0) {
                                bundle3 = new Bundle();
                            }
                            bundle3.putString("fb_iap_test_dedup_result", "1");
                            bundle3.putString("fb_iap_test_dedup_key_used", r10);
                        }
                        if (z11) {
                            if (bundle3 == 0) {
                                bundle3 = new Bundle();
                            }
                            bundle3.putString("fb_iap_non_deduped_event_time", String.valueOf(ValueOf != 0 ? ValueOf.longValue() / ((long) 1000) : 0L));
                            bundle3.putString("fb_iap_actual_dedup_result", "1");
                            bundle3.putString("fb_iap_actual_dedup_key_used", r11);
                        }
                        if (z10 && !z11) {
                            ConcurrentHashMap concurrentHashMap = f28001c;
                            if (concurrentHashMap.get(aVar2) == null) {
                                concurrentHashMap.put(aVar2, new ArrayList());
                            }
                            List list4 = (List) concurrentHashMap.get(aVar2);
                            if (list4 != null) {
                                list4.add(new p293vb.q(Long.valueOf(j10), new p293vb.q(bundle4, q10)));
                            }
                        } else if (!z10 && !z11) {
                            ConcurrentHashMap concurrentHashMap2 = f28000b;
                            if (concurrentHashMap2.get(aVar2) == null) {
                                concurrentHashMap2.put(aVar2, new ArrayList());
                            }
                            List list5 = (List) concurrentHashMap2.get(aVar2);
                            if (list5 != null) {
                                list5.add(new p293vb.q(Long.valueOf(j10), new p293vb.q(bundle4, q10)));
                            }
                        }
                        i10 = i11 + 1;
                        purchases = list;
                        purchaseParameters = list2;
                        bundle2 = bundle;
                        bundle3 = bundle3;
                    } catch (Throwable th) {
                        th = th;
                    }
                }
                bundle = bundle2;
                for (p293vb.q qVar4 : arrayList) {
                    List list6 = z10 ? (List) f28000b.get(qVar4.c()) : (List) f28001c.get(qVar4.c());
                    if (list6 != null) {
                        Iterator it = list6.iterator();
                        int i12 = 0;
                        while (it.hasNext()) {
                            int i13 = i12 + 1;
                            if (((Number) ((p293vb.q) it.next()).c()).longValue() == ((Number) qVar4.d()).longValue()) {
                                list6.remove(i12);
                                break;
                            }
                            i12 = i13;
                        }
                        if (z10) {
                            if (list6.isEmpty()) {
                                f28000b.remove(qVar4.c());
                            } else {
                                f28000b.put(qVar4.c(), list6);
                            }
                        } else if (list6.isEmpty()) {
                            f28001c.remove(qVar4.c());
                        } else {
                            f28001c.put(qVar4.c(), list6);
                        }
                    }
                }
                return bundle3;
            } catch (Throwable th2) {
                th = th2;
                bundle = bundle2;
            }
            A4.a.b(th, s.class);
            return bundle;
        }
    }

    private static final void g(String str) {
        if (A4.a.c(s.class)) {
            return;
        }
        try {
            f28002d = str;
        } catch (Throwable th) {
            A4.a.b(th, s.class);
        }
    }

    public static final void h() {
        if (A4.a.c(s.class)) {
            return;
        }
        try {
            if (f28003e.get()) {
                u.a aVarB = f27999a.b();
                int i10 = a.f28004a[aVarB.ordinal()];
                if (i10 == 2) {
                    b.g(u.a.V1);
                    return;
                }
                if (i10 != 3) {
                    if (i10 == 4 && C2315s.g(C2315s.b.IapLoggingLib5To7)) {
                        h.e(M.m(), aVarB);
                        return;
                    }
                    return;
                }
                if (C2315s.g(C2315s.b.IapLoggingLib2)) {
                    h.e(M.m(), aVarB);
                } else {
                    b.g(u.a.V2_V4);
                }
            }
        } catch (Throwable th) {
            A4.a.b(th, s.class);
        }
    }

    public final String c(Bundle bundle, Q q10, Bundle bundle2, Q q11, boolean z10, boolean z11) {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            List<p293vb.q> listF = z11 ? p.f27987a.f(z10) : p.f27987a.d(z10);
            if (listF == null) {
                return null;
            }
            for (p293vb.q qVar : listF) {
                Object objC = Q.f8613b.c(S.IAPParameters, (String) qVar.c(), bundle, q10);
                String str = objC instanceof String ? (String) objC : null;
                if (str != null && str.length() != 0) {
                    for (String str2 : (List) qVar.d()) {
                        Object objC2 = Q.f8613b.c(S.IAPParameters, str2, bundle2, q11);
                        String str3 = objC2 instanceof String ? (String) objC2 : null;
                        if (str3 != null && str3.length() != 0 && q.b(str3, str)) {
                            return z10 ? (String) qVar.c() : str2;
                        }
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }
}
