package com.google.android.gms.auth.api.signin;

import S5.AbstractC0905q;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class GoogleSignInAccount extends T5.a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new c();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final X5.e f20784n = X5.f.b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f20785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f20786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f20787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f20788d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f20789e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Uri f20790f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f20791g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f20792h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f20793i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final List f20794j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f20795k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f20796l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Set f20797m = new HashSet();

    GoogleSignInAccount(int i10, String str, String str2, String str3, String str4, Uri uri, String str5, long j10, String str6, List list, String str7, String str8) {
        this.f20785a = i10;
        this.f20786b = str;
        this.f20787c = str2;
        this.f20788d = str3;
        this.f20789e = str4;
        this.f20790f = uri;
        this.f20791g = str5;
        this.f20792h = j10;
        this.f20793i = str6;
        this.f20794j = list;
        this.f20795k = str7;
        this.f20796l = str8;
    }

    public static GoogleSignInAccount D(String str, String str2, String str3, String str4, String str5, String str6, Uri uri, Long l10, String str7, Set set) {
        return new GoogleSignInAccount(3, str, str2, str3, str4, uri, null, l10.longValue(), AbstractC0905q.f(str7), new ArrayList((Collection) AbstractC0905q.l(set)), str5, str6);
    }

    public static GoogleSignInAccount E(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j10 = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            hashSet.add(new Scope(jSONArray.getString(i10)));
        }
        GoogleSignInAccount googleSignInAccountD = D(jSONObject.optString("id"), jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null, jSONObject.has("email") ? jSONObject.optString("email") : null, jSONObject.has("displayName") ? jSONObject.optString("displayName") : null, jSONObject.has("givenName") ? jSONObject.optString("givenName") : null, jSONObject.has("familyName") ? jSONObject.optString("familyName") : null, uri, Long.valueOf(j10), jSONObject.getString("obfuscatedIdentifier"), hashSet);
        googleSignInAccountD.f20791g = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccountD;
    }

    public Set A() {
        HashSet hashSet = new HashSet(this.f20794j);
        hashSet.addAll(this.f20797m);
        return hashSet;
    }

    public String B() {
        return this.f20791g;
    }

    public boolean C() {
        return f20784n.a() / 1000 >= this.f20792h + (-300);
    }

    public final String F() {
        return this.f20793i;
    }

    public final String G() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (x() != null) {
                jSONObject.put("id", x());
            }
            if (y() != null) {
                jSONObject.put("tokenId", y());
            }
            if (j() != null) {
                jSONObject.put("email", j());
            }
            if (d() != null) {
                jSONObject.put("displayName", d());
            }
            if (v() != null) {
                jSONObject.put("givenName", v());
            }
            if (o() != null) {
                jSONObject.put("familyName", o());
            }
            Uri uriZ = z();
            if (uriZ != null) {
                jSONObject.put("photoUrl", uriZ.toString());
            }
            if (B() != null) {
                jSONObject.put("serverAuthCode", B());
            }
            jSONObject.put("expirationTime", this.f20792h);
            jSONObject.put("obfuscatedIdentifier", this.f20793i);
            JSONArray jSONArray = new JSONArray();
            List list = this.f20794j;
            Scope[] scopeArr = (Scope[]) list.toArray(new Scope[list.size()]);
            Arrays.sort(scopeArr, new Comparator() { // from class: K5.d
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    Parcelable.Creator<GoogleSignInAccount> creator = GoogleSignInAccount.CREATOR;
                    return ((Scope) obj).d().compareTo(((Scope) obj2).d());
                }
            });
            for (Scope scope : scopeArr) {
                jSONArray.put(scope.d());
            }
            jSONObject.put("grantedScopes", jSONArray);
            jSONObject.remove("serverAuthCode");
            return jSONObject.toString();
        } catch (JSONException e10) {
            throw new RuntimeException(e10);
        }
    }

    public String d() {
        return this.f20789e;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        return googleSignInAccount.f20793i.equals(this.f20793i) && googleSignInAccount.A().equals(A());
    }

    public int hashCode() {
        return ((this.f20793i.hashCode() + 527) * 31) + A().hashCode();
    }

    public String j() {
        return this.f20788d;
    }

    public String o() {
        return this.f20796l;
    }

    public String v() {
        return this.f20795k;
    }

    public Set w() {
        return new HashSet(this.f20794j);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = T5.c.a(parcel);
        T5.c.h(parcel, 1, this.f20785a);
        T5.c.m(parcel, 2, x(), false);
        T5.c.m(parcel, 3, y(), false);
        T5.c.m(parcel, 4, j(), false);
        T5.c.m(parcel, 5, d(), false);
        T5.c.l(parcel, 6, z(), i10, false);
        T5.c.m(parcel, 7, B(), false);
        T5.c.j(parcel, 8, this.f20792h);
        T5.c.m(parcel, 9, this.f20793i, false);
        T5.c.p(parcel, 10, this.f20794j, false);
        T5.c.m(parcel, 11, v(), false);
        T5.c.m(parcel, 12, o(), false);
        T5.c.b(parcel, iA);
    }

    public String x() {
        return this.f20786b;
    }

    public String y() {
        return this.f20787c;
    }

    public Uri z() {
        return this.f20790f;
    }
}
