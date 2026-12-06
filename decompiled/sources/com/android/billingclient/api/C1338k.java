package com.android.billingclient.api;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.android.billingclient.api.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1338k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f18723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f18724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f18725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f18726e;

    C1338k(String str) {
        this.f18722a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f18723b = jSONObject.optString("productId");
        String strOptString = jSONObject.optString("type");
        this.f18724c = strOptString;
        this.f18725d = jSONObject.has("statusCode") ? jSONObject.optInt("statusCode") : 0;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.f18726e = jSONObject.optString("serializedDocid");
    }

    public String a() {
        return this.f18723b;
    }

    public String b() {
        return this.f18724c;
    }

    public String c() {
        return this.f18726e;
    }

    public int d() {
        return this.f18725d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1338k) {
            return TextUtils.equals(this.f18722a, ((C1338k) obj).f18722a);
        }
        return false;
    }

    public int hashCode() {
        return this.f18722a.hashCode();
    }

    public String toString() {
        return "UnfetchedProduct{productId='" + this.f18723b + "', productType='" + this.f18724c + "', statusCode=" + this.f18725d + "}";
    }
}
