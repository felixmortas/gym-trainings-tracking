package p074f3;

import V2.Q;
import V2.S;
import android.os.Bundle;
import com.facebook.M;
import java.util.ArrayList;
import java.util.Currency;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p286v4.A;
import p286v4.C2319w;
import p293vb.q;
import p293vb.w;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f27987a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f27988b = AbstractC2399p.e("fb_currency");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List f27989c = AbstractC2399p.e("_valueToSum");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f27990d = TimeUnit.MINUTES.toMillis(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final List f27991e = AbstractC2399p.n(w.a("fb_iap_product_id", AbstractC2399p.e("fb_iap_product_id")), w.a("fb_iap_product_description", AbstractC2399p.e("fb_iap_product_description")), w.a("fb_iap_product_title", AbstractC2399p.e("fb_iap_product_title")), w.a("fb_iap_purchase_token", AbstractC2399p.e("fb_iap_purchase_token")));

    private p() {
    }

    public final q a(Bundle bundle, Bundle bundle2, Q q10) {
        Bundle bundle3;
        Q q11;
        if (bundle == null) {
            return new q(bundle2, q10);
        }
        try {
            bundle3 = bundle2;
            q11 = q10;
            for (String key : bundle.keySet()) {
                try {
                    String string = bundle.getString(key);
                    if (string != null) {
                        Q.a aVar = Q.f8613b;
                        S s10 = S.IAPParameters;
                        kotlin.jvm.internal.q.f(key, "key");
                        q qVarB = aVar.b(s10, key, string, bundle3, q11);
                        Bundle bundle4 = (Bundle) qVarB.a();
                        q11 = (Q) qVarB.b();
                        bundle3 = bundle4;
                    }
                } catch (Exception unused) {
                    bundle2 = bundle3;
                    q10 = q11;
                    bundle3 = bundle2;
                    q11 = q10;
                }
            }
        } catch (Exception unused2) {
        }
        return new q(bundle3, q11);
    }

    public final Currency b(Bundle bundle) {
        Iterator it = c().iterator();
        while (true) {
            String string = null;
            if (!it.hasNext()) {
                return null;
            }
            String str = (String) it.next();
            if (bundle != null) {
                try {
                    string = bundle.getString(str);
                    if (string != null && string.length() != 0) {
                        return Currency.getInstance(string);
                    }
                } catch (Exception unused) {
                    continue;
                }
            } else {
                if (string != null) {
                    return Currency.getInstance(string);
                }
                continue;
            }
        }
    }

    public final List c() {
        C2319w c2319wF = A.f(M.n());
        return ((c2319wF != null ? c2319wF.e() : null) == null || c2319wF.e().isEmpty()) ? f27988b : c2319wF.e();
    }

    public final List d(boolean z10) {
        C2319w c2319wF = A.f(M.n());
        if ((c2319wF != null ? c2319wF.n() : null) == null || c2319wF.n().isEmpty()) {
            return f27991e;
        }
        if (!z10) {
            return c2319wF.n();
        }
        ArrayList arrayList = new ArrayList();
        for (q qVar : c2319wF.n()) {
            Iterator it = ((List) qVar.d()).iterator();
            while (it.hasNext()) {
                arrayList.add(new q((String) it.next(), AbstractC2399p.e(qVar.c())));
            }
        }
        return arrayList;
    }

    public final long e() {
        Long lF;
        C2319w c2319wF = A.f(M.n());
        return ((c2319wF != null ? c2319wF.f() : null) == null || ((lF = c2319wF.f()) != null && lF.longValue() == 0)) ? f27990d : c2319wF.f().longValue();
    }

    public final List f(boolean z10) {
        List listZ;
        C2319w c2319wF = A.f(M.n());
        if (c2319wF == null || (listZ = c2319wF.z()) == null || listZ.isEmpty()) {
            return null;
        }
        if (!z10) {
            return c2319wF.z();
        }
        ArrayList arrayList = new ArrayList();
        for (q qVar : c2319wF.z()) {
            Iterator it = ((List) qVar.d()).iterator();
            while (it.hasNext()) {
                arrayList.add(new q((String) it.next(), AbstractC2399p.e(qVar.c())));
            }
        }
        return arrayList;
    }

    public final Double g(Double d10, Bundle bundle) {
        if (d10 != null) {
            return d10;
        }
        Iterator it = h().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (bundle != null) {
                try {
                    return Double.valueOf(bundle.getDouble(str));
                } catch (Exception unused) {
                    continue;
                }
            }
        }
        return null;
    }

    public final List h() {
        C2319w c2319wF = A.f(M.n());
        return ((c2319wF != null ? c2319wF.p() : null) == null || c2319wF.p().isEmpty()) ? f27989c : c2319wF.p();
    }
}
