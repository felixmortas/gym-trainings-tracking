package com.android.billingclient.api;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class Purchase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f18514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final JSONObject f18515c;

    public Purchase(String str, String str2) {
        this.f18513a = str;
        this.f18514b = str2;
        this.f18515c = new JSONObject(str);
    }

    private final ArrayList j() {
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObject = this.f18515c;
        if (jSONObject.has("productIds")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("productIds");
            if (jSONArrayOptJSONArray != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    arrayList.add(jSONArrayOptJSONArray.optString(i10));
                }
            }
        } else if (jSONObject.has("productId")) {
            arrayList.add(jSONObject.optString("productId"));
        }
        return arrayList;
    }

    public String a() {
        String strOptString = this.f18515c.optString("orderId");
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        return strOptString;
    }

    public String b() {
        return this.f18513a;
    }

    public List c() {
        return j();
    }

    public int d() {
        return this.f18515c.optInt("purchaseState", 1) != 4 ? 1 : 2;
    }

    public long e() {
        return this.f18515c.optLong("purchaseTime");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Purchase)) {
            return false;
        }
        Purchase purchase = (Purchase) obj;
        return TextUtils.equals(this.f18513a, purchase.b()) && TextUtils.equals(this.f18514b, purchase.g());
    }

    public String f() {
        JSONObject jSONObject = this.f18515c;
        return jSONObject.optString("token", jSONObject.optString("purchaseToken"));
    }

    public String g() {
        return this.f18514b;
    }

    public boolean h() {
        return this.f18515c.optBoolean("acknowledged", true);
    }

    public int hashCode() {
        return this.f18513a.hashCode();
    }

    public boolean i() {
        return this.f18515c.optBoolean("autoRenewing");
    }

    public String toString() {
        return "Purchase. Json: ".concat(String.valueOf(this.f18513a));
    }
}
