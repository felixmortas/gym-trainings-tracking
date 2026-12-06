package p102h3;

import V2.C1012p;
import V2.P;
import V2.Q;
import V2.S;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.amazon.a.a.o.b;
import com.facebook.M;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Currency;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p074f3.p;
import p074f3.s;
import p074f3.u;
import p286v4.A;
import p286v4.C2315s;
import p286v4.C2318v;
import p286v4.C2319w;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f29341a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f29342b = k.class.getCanonicalName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final P f29343c = new P(M.m());

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private BigDecimal f29344a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Currency f29345b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bundle f29346c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Q f29347d;

        public a(BigDecimal purchaseAmount, Currency currency, Bundle param, Q operationalData) {
            q.g(purchaseAmount, "purchaseAmount");
            q.g(currency, "currency");
            q.g(param, "param");
            q.g(operationalData, "operationalData");
            this.f29344a = purchaseAmount;
            this.f29345b = currency;
            this.f29346c = param;
            this.f29347d = operationalData;
        }

        public final Currency a() {
            return this.f29345b;
        }

        public final Q b() {
            return this.f29347d;
        }

        public final Bundle c() {
            return this.f29346c;
        }

        public final BigDecimal d() {
            return this.f29344a;
        }
    }

    private k() {
    }

    public static final synchronized Bundle a(List purchaseLoggingParametersList) {
        a aVar;
        q.g(purchaseLoggingParametersList, "purchaseLoggingParametersList");
        aVar = (a) purchaseLoggingParametersList.get(0);
        return s.f(AbstractC2399p.e(new p074f3.a("fb_mobile_purchase", aVar.d().doubleValue(), aVar.a())), System.currentTimeMillis(), true, AbstractC2399p.e(new p293vb.q(aVar.c(), aVar.b())));
    }

    private final List b(String str, String str2, u.a aVar) {
        return c(str, str2, new HashMap(), aVar);
    }

    private final List c(String str, String str2, Map map, u.a aVar) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject(str2);
            Bundle bundle = new Bundle(1);
            Q q10 = new Q();
            if (aVar != null) {
                Q.f8613b.a(S.IAPParameters, "fb_iap_sdk_supported_library_versions", aVar.b(), bundle, q10);
            }
            Q.a aVar2 = Q.f8613b;
            S s10 = S.IAPParameters;
            String string = jSONObject.getString("productId");
            q.f(string, "purchaseJSON.getString(C…stants.GP_IAP_PRODUCT_ID)");
            aVar2.a(s10, "fb_iap_product_id", string, bundle, q10);
            String string2 = jSONObject.getString("productId");
            q.f(string2, "purchaseJSON.getString(C…stants.GP_IAP_PRODUCT_ID)");
            aVar2.a(s10, "fb_content_id", string2, bundle, q10);
            aVar2.a(s10, "android_dynamic_ads_content_id", "client_implicit", bundle, q10);
            String string3 = jSONObject.getString("purchaseTime");
            q.f(string3, "purchaseJSON.getString(C…nts.GP_IAP_PURCHASE_TIME)");
            aVar2.a(s10, "fb_iap_purchase_time", string3, bundle, q10);
            String string4 = jSONObject.getString("purchaseToken");
            q.f(string4, "purchaseJSON.getString(C…ts.GP_IAP_PURCHASE_TOKEN)");
            aVar2.a(s10, "fb_iap_purchase_token", string4, bundle, q10);
            String strOptString = jSONObject.optString("packageName");
            q.f(strOptString, "purchaseJSON.optString(C…ants.GP_IAP_PACKAGE_NAME)");
            aVar2.a(s10, "fb_iap_package_name", strOptString, bundle, q10);
            String strOptString2 = jSONObject2.optString("title");
            q.f(strOptString2, "skuDetailsJSON.optString(Constants.GP_IAP_TITLE)");
            aVar2.a(s10, "fb_iap_product_title", strOptString2, bundle, q10);
            String strOptString3 = jSONObject2.optString("description");
            q.f(strOptString3, "skuDetailsJSON.optString…tants.GP_IAP_DESCRIPTION)");
            aVar2.a(s10, "fb_iap_product_description", strOptString3, bundle, q10);
            String type = jSONObject2.optString("type");
            q.f(type, "type");
            aVar2.a(s10, "fb_iap_product_type", type, bundle, q10);
            String strE = s.e();
            if (strE != null) {
                aVar2.a(s10, "fb_iap_client_library_version", strE, bundle, q10);
            }
            for (Map.Entry entry : map.entrySet()) {
                Q.f8613b.a(S.IAPParameters, (String) entry.getKey(), (String) entry.getValue(), bundle, q10);
            }
            if (jSONObject2.has("price_amount_micros")) {
                return AbstractC2399p.p(d(type, bundle, q10, jSONObject, jSONObject2));
            }
            if (!jSONObject2.has("subscriptionOfferDetails") && !jSONObject2.has("oneTimePurchaseOfferDetails")) {
                return null;
            }
            try {
                return e(type, bundle, q10, jSONObject2);
            } catch (JSONException e10) {
                e = e10;
                Log.e(f29342b, "Error parsing in-app purchase/subscription data.", e);
                return null;
            } catch (Exception e11) {
                e = e11;
                Log.e(f29342b, "Failed to get purchase logging parameters,", e);
                return null;
            }
        } catch (JSONException e12) {
            e = e12;
        } catch (Exception e13) {
            e = e13;
        }
    }

    private final a d(String str, Bundle bundle, Q q10, JSONObject jSONObject, JSONObject jSONObject2) {
        Bundle bundle2;
        Q q11;
        if (q.b(str, u.b.SUBS.b())) {
            Q.a aVar = Q.f8613b;
            S s10 = S.IAPParameters;
            String string = Boolean.toString(jSONObject.optBoolean("autoRenewing", false));
            q.f(string, "toString(\n              …      )\n                )");
            bundle2 = bundle;
            q11 = q10;
            aVar.a(s10, "fb_iap_subs_auto_renewing", string, bundle2, q11);
            String strOptString = jSONObject2.optString(b.f17867o);
            q.f(strOptString, "skuDetailsJSON.optString…_IAP_SUBSCRIPTION_PERIOD)");
            aVar.a(s10, "fb_iap_subs_period", strOptString, bundle2, q11);
            String strOptString2 = jSONObject2.optString(b.f17868p);
            q.f(strOptString2, "skuDetailsJSON.optString…GP_IAP_FREE_TRIAL_PERIOD)");
            aVar.a(s10, "fb_free_trial_period", strOptString2, bundle2, q11);
            String introductoryPriceCycles = jSONObject2.optString("introductoryPriceCycles");
            q.f(introductoryPriceCycles, "introductoryPriceCycles");
            if (introductoryPriceCycles.length() > 0) {
                aVar.a(s10, "fb_intro_price_cycles", introductoryPriceCycles, bundle2, q11);
            }
            String introductoryPricePeriod = jSONObject2.optString("introductoryPricePeriod");
            q.f(introductoryPricePeriod, "introductoryPricePeriod");
            if (introductoryPricePeriod.length() > 0) {
                aVar.a(s10, "fb_intro_period", introductoryPricePeriod, bundle2, q11);
            }
            String introductoryPriceAmountMicros = jSONObject2.optString("introductoryPriceAmountMicros");
            q.f(introductoryPriceAmountMicros, "introductoryPriceAmountMicros");
            if (introductoryPriceAmountMicros.length() > 0) {
                aVar.a(s10, "fb_intro_price_amount_micros", introductoryPriceAmountMicros, bundle2, q11);
            }
        } else {
            bundle2 = bundle;
            q11 = q10;
        }
        BigDecimal bigDecimal = new BigDecimal(jSONObject2.getLong("price_amount_micros") / 1000000.0d);
        Currency currency = Currency.getInstance(jSONObject2.getString("price_currency_code"));
        q.f(currency, "getInstance(skuDetailsJS…RICE_CURRENCY_CODE_V2V4))");
        return new a(bigDecimal, currency, bundle2, q11);
    }

    private final List e(String str, Bundle bundle, Q q10, JSONObject jSONObject) throws JSONException {
        if (!q.b(str, u.b.SUBS.b())) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("oneTimePurchaseOfferDetails");
            if (jSONObject2 == null) {
                return null;
            }
            BigDecimal bigDecimal = new BigDecimal(jSONObject2.getLong("priceAmountMicros") / 1000000.0d);
            Currency currency = Currency.getInstance(jSONObject2.getString("priceCurrencyCode"));
            q.f(currency, "getInstance(oneTimePurch…RICE_CURRENCY_CODE_V5V7))");
            return AbstractC2399p.p(new a(bigDecimal, currency, bundle, q10));
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = jSONObject.getJSONArray("subscriptionOfferDetails");
        if (jSONArray == null) {
            return null;
        }
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObject3 = jSONObject.getJSONArray("subscriptionOfferDetails").getJSONObject(i10);
            if (jSONObject3 == null) {
                return null;
            }
            Bundle bundle2 = new Bundle(bundle);
            Q qC = q10.c();
            String basePlanId = jSONObject3.getString("basePlanId");
            Q.a aVar = Q.f8613b;
            S s10 = S.IAPParameters;
            q.f(basePlanId, "basePlanId");
            aVar.a(s10, "fb_iap_base_plan", basePlanId, bundle2, qC);
            JSONArray jSONArray2 = jSONObject3.getJSONArray("pricingPhases");
            JSONObject jSONObject4 = jSONArray2.getJSONObject(jSONArray2.length() - 1);
            if (jSONObject4 == null) {
                return null;
            }
            String strOptString = jSONObject4.optString("billingPeriod");
            q.f(strOptString, "subscriptionJSON.optStri…IOD\n                    )");
            aVar.a(s10, "fb_iap_subs_period", strOptString, bundle2, qC);
            if (!jSONObject4.has("recurrenceMode") || jSONObject4.getInt("recurrenceMode") == 3) {
                aVar.a(s10, "fb_iap_subs_auto_renewing", "false", bundle2, qC);
            } else {
                aVar.a(s10, "fb_iap_subs_auto_renewing", b.af, bundle2, qC);
            }
            BigDecimal bigDecimal2 = new BigDecimal(jSONObject4.getLong("priceAmountMicros") / 1000000.0d);
            Currency currency2 = Currency.getInstance(jSONObject4.getString("priceCurrencyCode"));
            q.f(currency2, "getInstance(subscription…RICE_CURRENCY_CODE_V5V7))");
            arrayList.add(new a(bigDecimal2, currency2, bundle2, qC));
        }
        return arrayList;
    }

    public static final synchronized Bundle f(List purchaseLoggingParametersList, String eventName) {
        ArrayList arrayList;
        long jCurrentTimeMillis;
        ArrayList arrayList2;
        try {
            q.g(purchaseLoggingParametersList, "purchaseLoggingParametersList");
            q.g(eventName, "eventName");
            arrayList = new ArrayList();
            Iterator it = purchaseLoggingParametersList.iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                arrayList.add(new p074f3.a(eventName, aVar.d().doubleValue(), aVar.a()));
            }
            jCurrentTimeMillis = System.currentTimeMillis();
            arrayList2 = new ArrayList(AbstractC2399p.u(purchaseLoggingParametersList, 10));
            Iterator it2 = purchaseLoggingParametersList.iterator();
            while (it2.hasNext()) {
                a aVar2 = (a) it2.next();
                arrayList2.add(new p293vb.q(aVar2.c(), aVar2.b()));
            }
        } catch (Throwable th) {
            throw th;
        }
        return s.f(arrayList, jCurrentTimeMillis, true, arrayList2);
    }

    public static final boolean g() {
        C2319w c2319wF = A.f(M.n());
        return c2319wF != null && M.q() && c2319wF.j();
    }

    public static final void h() {
        Context contextM = M.m();
        String strN = M.n();
        if (M.q()) {
            if (contextM instanceof Application) {
                C1012p.f8694b.b((Application) contextM, strN);
            } else {
                Log.w(f29342b, "Automatic logging of basic events will not happen, because FacebookSdk.getApplicationContext() returns object that is not instance of android.app.Application. Make sure you call FacebookSdk.sdkInitialize() from Application class and pass application context.");
            }
        }
    }

    public static final void i(String str, long j10) {
        Context contextM = M.m();
        C2319w c2319wV = A.v(M.n(), false);
        if (c2319wV == null || !c2319wV.a() || j10 <= 0) {
            return;
        }
        P p10 = new P(contextM);
        Bundle bundle = new Bundle(1);
        bundle.putCharSequence("fb_aa_time_spent_view_name", str);
        p10.c("fb_aa_time_spent_on_view", j10, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:36:0x008a  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b8  */
    public static final void j(String purchase, String skuDetails, boolean z10, u.a aVar, boolean z11) {
        List listB;
        String str;
        String str2;
        Bundle bundleA;
        q.g(purchase, "purchase");
        q.g(skuDetails, "skuDetails");
        if (!g() || (listB = f29341a.b(purchase, skuDetails, aVar)) == null || listB.isEmpty()) {
            return;
        }
        if (!z10 || !C2318v.d("app_events_if_auto_log_subs", M.n(), false)) {
            if (z11) {
                str2 = "fb_mobile_purchase_restored";
            } else {
                str = "fb_mobile_purchase";
            }
            if (!z10 && C2315s.g(C2315s.b.AndroidManualImplicitSubsDedupe)) {
                bundleA = f(listB, str);
            } else if (z10 && C2315s.g(C2315s.b.AndroidManualImplicitPurchaseDedupe)) {
                bundleA = a(listB);
            } else {
                bundleA = null;
            }
            p.f27987a.a(bundleA, ((a) listB.get(0)).c(), ((a) listB.get(0)).b());
            if (q.b(str, "fb_mobile_purchase")) {
                f29343c.j(((a) listB.get(0)).d(), ((a) listB.get(0)).a(), ((a) listB.get(0)).c(), ((a) listB.get(0)).b());
            } else {
                f29343c.i(str, ((a) listB.get(0)).d(), ((a) listB.get(0)).a(), ((a) listB.get(0)).c(), ((a) listB.get(0)).b());
            }
        }
        if (z11) {
            str2 = "SubscriptionRestore";
        } else {
            str2 = p074f3.q.f27992a.m(skuDetails) ? "StartTrial" : "Subscribe";
        }
        str = str2;
        if (!z10) {
            if (z10) {
                bundleA = null;
            } else {
                bundleA = null;
            }
        } else if (z10) {
            bundleA = null;
        } else {
            bundleA = null;
        }
        p.f27987a.a(bundleA, ((a) listB.get(0)).c(), ((a) listB.get(0)).b());
        if (q.b(str, "fb_mobile_purchase")) {
            f29343c.i(str, ((a) listB.get(0)).d(), ((a) listB.get(0)).a(), ((a) listB.get(0)).c(), ((a) listB.get(0)).b());
        } else {
            f29343c.j(((a) listB.get(0)).d(), ((a) listB.get(0)).a(), ((a) listB.get(0)).c(), ((a) listB.get(0)).b());
        }
    }

    public static /* synthetic */ void k(String str, String str2, boolean z10, u.a aVar, boolean z11, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            z11 = false;
        }
        j(str, str2, z10, aVar, z11);
    }
}
