package com.android.billingclient.api;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.android.billingclient.api.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1335h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JSONObject f18661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f18662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f18663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f18664e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f18665f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f18666g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f18667h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f18668i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f18669j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f18670k;

    /* JADX INFO: renamed from: com.android.billingclient.api.h$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f18671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f18672b;

        a(JSONObject jSONObject) {
            this.f18671a = jSONObject.getInt("commitmentPaymentsCount");
            this.f18672b = jSONObject.optInt("subsequentCommitmentPaymentsCount");
        }

        public int a() {
            return this.f18671a;
        }

        public int b() {
            return this.f18672b;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.h$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f18673a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f18674b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f18675c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f18676d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f18677e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f18678f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final List f18679g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Long f18680h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final a f18681i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final d f18682j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final C0339b f18683k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final String f18684l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final c f18685m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final Z f18686n;

        /* JADX INFO: renamed from: com.android.billingclient.api.h$b$a */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Integer f18687a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final C0338a f18688b;

            /* JADX INFO: renamed from: com.android.billingclient.api.h$b$a$a, reason: collision with other inner class name */
            public static final class C0338a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final String f18689a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final long f18690b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private final String f18691c;

                C0338a(JSONObject jSONObject) {
                    this.f18689a = jSONObject.optString("formattedDiscountAmount");
                    this.f18690b = jSONObject.optLong("discountAmountMicros");
                    this.f18691c = jSONObject.optString("discountAmountCurrencyCode");
                }
            }

            a(JSONObject jSONObject) {
                this.f18687a = jSONObject.has("percentageDiscount") ? Integer.valueOf(jSONObject.optInt("percentageDiscount")) : null;
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("discountAmount");
                this.f18688b = jSONObjectOptJSONObject != null ? new C0338a(jSONObjectOptJSONObject) : null;
            }
        }

        /* JADX INFO: renamed from: com.android.billingclient.api.h$b$b, reason: collision with other inner class name */
        public static final class C0339b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f18692a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f18693b;

            C0339b(JSONObject jSONObject) {
                this.f18692a = jSONObject.getInt("maximumQuantity");
                this.f18693b = jSONObject.getInt("remainingQuantity");
            }
        }

        /* JADX INFO: renamed from: com.android.billingclient.api.h$b$c */
        public static final class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f18694a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f18695b;

            c(JSONObject jSONObject) {
                this.f18694a = jSONObject.getString("rentalPeriod");
                String strOptString = jSONObject.optString("rentalExpirationPeriod");
                this.f18695b = true == strOptString.isEmpty() ? null : strOptString;
            }
        }

        /* JADX INFO: renamed from: com.android.billingclient.api.h$b$d */
        public static final class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Long f18696a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Long f18697b;

            d(JSONObject jSONObject) {
                this.f18696a = jSONObject.has("startTimeMillis") ? Long.valueOf(jSONObject.optLong("startTimeMillis")) : null;
                this.f18697b = jSONObject.has("endTimeMillis") ? Long.valueOf(jSONObject.optLong("endTimeMillis")) : null;
            }
        }

        b(JSONObject jSONObject) throws JSONException {
            this.f18673a = jSONObject.optString("formattedPrice");
            this.f18674b = jSONObject.optLong("priceAmountMicros");
            this.f18675c = jSONObject.optString("priceCurrencyCode");
            String strOptString = jSONObject.optString("offerIdToken");
            this.f18676d = true == strOptString.isEmpty() ? null : strOptString;
            String strOptString2 = jSONObject.optString("offerId");
            this.f18677e = true == strOptString2.isEmpty() ? null : strOptString2;
            String strOptString3 = jSONObject.optString("purchaseOptionId");
            this.f18678f = true == strOptString3.isEmpty() ? null : strOptString3;
            jSONObject.optInt("offerType");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("offerTags");
            this.f18679g = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    this.f18679g.add(jSONArrayOptJSONArray.getString(i10));
                }
            }
            this.f18680h = jSONObject.has("fullPriceMicros") ? Long.valueOf(jSONObject.optLong("fullPriceMicros")) : null;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("discountDisplayInfo");
            this.f18681i = jSONObjectOptJSONObject == null ? null : new a(jSONObjectOptJSONObject);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("validTimeWindow");
            this.f18682j = jSONObjectOptJSONObject2 == null ? null : new d(jSONObjectOptJSONObject2);
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("limitedQuantityInfo");
            this.f18683k = jSONObjectOptJSONObject3 == null ? null : new C0339b(jSONObjectOptJSONObject3);
            this.f18684l = jSONObject.optString("serializedDocid");
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("preorderDetails");
            if (jSONObjectOptJSONObject4 != null) {
                jSONObjectOptJSONObject4.getLong("preorderReleaseTimeMillis");
                jSONObjectOptJSONObject4.getLong("preorderPresaleEndTimeMillis");
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("rentalDetails");
            this.f18685m = jSONObjectOptJSONObject5 == null ? null : new c(jSONObjectOptJSONObject5);
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("autoPayDetails");
            this.f18686n = jSONObjectOptJSONObject6 != null ? new Z(jSONObjectOptJSONObject6) : null;
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("pricingPhases");
            if (jSONArrayOptJSONArray2 == null) {
                return;
            }
            new d(jSONArrayOptJSONArray2);
        }

        public String a() {
            return this.f18673a;
        }

        public String b() {
            return this.f18676d;
        }

        public long c() {
            return this.f18674b;
        }

        public String d() {
            return this.f18675c;
        }

        public final Z e() {
            return this.f18686n;
        }

        final String f() {
            return this.f18684l;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.h$c */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f18698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f18699b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f18700c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f18701d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f18702e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f18703f;

        c(JSONObject jSONObject) {
            this.f18701d = jSONObject.optString("billingPeriod");
            this.f18700c = jSONObject.optString("priceCurrencyCode");
            this.f18698a = jSONObject.optString("formattedPrice");
            this.f18699b = jSONObject.optLong("priceAmountMicros");
            this.f18703f = jSONObject.optInt("recurrenceMode");
            this.f18702e = jSONObject.optInt("billingCycleCount");
        }

        public int a() {
            return this.f18702e;
        }

        public String b() {
            return this.f18701d;
        }

        public String c() {
            return this.f18698a;
        }

        public long d() {
            return this.f18699b;
        }

        public String e() {
            return this.f18700c;
        }

        public int f() {
            return this.f18703f;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.h$d */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f18704a;

        d(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList.add(new c(jSONObjectOptJSONObject));
                    }
                }
            }
            this.f18704a = arrayList;
        }

        public List a() {
            return this.f18704a;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.h$e */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f18705a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f18706b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f18707c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final d f18708d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List f18709e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final a f18710f;

        e(JSONObject jSONObject) throws JSONException {
            this.f18705a = jSONObject.optString("basePlanId");
            String strOptString = jSONObject.optString("offerId");
            this.f18706b = true == strOptString.isEmpty() ? null : strOptString;
            this.f18707c = jSONObject.getString("offerIdToken");
            this.f18708d = new d(jSONObject.getJSONArray("pricingPhases"));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("installmentPlanDetails");
            this.f18710f = jSONObjectOptJSONObject != null ? new a(jSONObjectOptJSONObject) : null;
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("transitionPlanDetails");
            if (jSONObjectOptJSONObject2 != null) {
                jSONObjectOptJSONObject2.getString("productId");
                jSONObjectOptJSONObject2.optString("title");
                jSONObjectOptJSONObject2.optString("name");
                jSONObjectOptJSONObject2.optString("description");
                jSONObjectOptJSONObject2.optString("basePlanId");
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("pricingPhase");
                if (jSONObjectOptJSONObject3 != null) {
                    new c(jSONObjectOptJSONObject3);
                }
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("offerTags");
            if (jSONArrayOptJSONArray != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    arrayList.add(jSONArrayOptJSONArray.getString(i10));
                }
            }
            this.f18709e = arrayList;
        }

        public String a() {
            return this.f18705a;
        }

        public a b() {
            return this.f18710f;
        }

        public String c() {
            return this.f18706b;
        }

        public List d() {
            return this.f18709e;
        }

        public String e() {
            return this.f18707c;
        }

        public d f() {
            return this.f18708d;
        }
    }

    C1335h(String str) {
        this.f18660a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f18661b = jSONObject;
        String strOptString = jSONObject.optString("productId");
        this.f18662c = strOptString;
        String strOptString2 = jSONObject.optString("type");
        this.f18663d = strOptString2;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product id cannot be empty.");
        }
        if (TextUtils.isEmpty(strOptString2)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.f18664e = jSONObject.optString("title");
        this.f18665f = jSONObject.optString("name");
        this.f18666g = jSONObject.optString("description");
        jSONObject.optString("packageDisplayName");
        jSONObject.optString(com.amazon.a.a.o.b.f17862j);
        this.f18667h = jSONObject.optString("skuDetailsToken");
        this.f18668i = jSONObject.optString("serializedDocid");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("subscriptionOfferDetails");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                arrayList.add(new e(jSONArrayOptJSONArray.getJSONObject(i10)));
            }
            this.f18669j = arrayList;
        } else {
            this.f18669j = (strOptString2.equals("subs") || strOptString2.equals("play_pass_subs")) ? new ArrayList() : null;
        }
        JSONObject jSONObjectOptJSONObject = this.f18661b.optJSONObject("oneTimePurchaseOfferDetails");
        JSONArray jSONArrayOptJSONArray2 = this.f18661b.optJSONArray("oneTimePurchaseOfferDetailsList");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                arrayList2.add(new b(jSONArrayOptJSONArray2.getJSONObject(i11)));
            }
            this.f18670k = arrayList2;
            return;
        }
        if (jSONObjectOptJSONObject == null) {
            this.f18670k = null;
        } else {
            arrayList2.add(new b(jSONObjectOptJSONObject));
            this.f18670k = arrayList2;
        }
    }

    public String a() {
        return this.f18666g;
    }

    public String b() {
        return this.f18665f;
    }

    public b c() {
        List list = this.f18670k;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (b) list.get(0);
    }

    public List d() {
        return this.f18670k;
    }

    public String e() {
        return this.f18662c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1335h) {
            return TextUtils.equals(this.f18660a, ((C1335h) obj).f18660a);
        }
        return false;
    }

    public String f() {
        return this.f18663d;
    }

    public List g() {
        return this.f18669j;
    }

    public String h() {
        return this.f18664e;
    }

    public int hashCode() {
        return this.f18660a.hashCode();
    }

    public final String i() {
        return this.f18661b.optString("packageName");
    }

    final String j() {
        return this.f18667h;
    }

    public String k() {
        return this.f18668i;
    }

    final List l() {
        return this.f18670k;
    }

    public String toString() {
        List list = this.f18669j;
        return "ProductDetails{jsonString='" + this.f18660a + "', parsedJson=" + this.f18661b.toString() + ", productId='" + this.f18662c + "', productType='" + this.f18663d + "', title='" + this.f18664e + "', productDetailsToken='" + this.f18667h + "', subscriptionOfferDetails=" + String.valueOf(list) + "}";
    }
}
