package com.facebook;

import Rb.C0867d;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1424p implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f20142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f20143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f20144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f20145e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f20146f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f20147g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f20148h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f20149i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f20150j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f20151k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f20152l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f20153m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Set f20154n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f20155o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Map f20156p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Map f20157q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Map f20158r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f20159s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final String f20160t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final b f20140u = new b(null);
    public static final Parcelable.Creator<C1424p> CREATOR = new a();

    /* JADX INFO: renamed from: com.facebook.p$a */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1424p createFromParcel(Parcel source) {
            kotlin.jvm.internal.q.g(source, "source");
            return new C1424p(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C1424p[] newArray(int i10) {
            return new C1424p[i10];
        }
    }

    /* JADX INFO: renamed from: com.facebook.p$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(JSONObject jSONObject, String name) {
            kotlin.jvm.internal.q.g(jSONObject, "<this>");
            kotlin.jvm.internal.q.g(name, "name");
            if (jSONObject.has(name)) {
                return jSONObject.getString(name);
            }
            return null;
        }

        private b() {
        }
    }

    public C1424p(String encodedClaims, String expectedNonce) throws JSONException {
        kotlin.jvm.internal.q.g(encodedClaims, "encodedClaims");
        kotlin.jvm.internal.q.g(expectedNonce, "expectedNonce");
        p286v4.Z.j(encodedClaims, "encodedClaims");
        byte[] decodedBytes = Base64.decode(encodedClaims, 8);
        kotlin.jvm.internal.q.f(decodedBytes, "decodedBytes");
        JSONObject jSONObject = new JSONObject(new String(decodedBytes, C0867d.f6524b));
        if (!d(jSONObject, expectedNonce)) {
            throw new IllegalArgumentException("Invalid claims");
        }
        String string = jSONObject.getString("jti");
        kotlin.jvm.internal.q.f(string, "jsonObj.getString(JSON_KEY_JIT)");
        this.f20141a = string;
        String string2 = jSONObject.getString("iss");
        kotlin.jvm.internal.q.f(string2, "jsonObj.getString(JSON_KEY_ISS)");
        this.f20142b = string2;
        String string3 = jSONObject.getString("aud");
        kotlin.jvm.internal.q.f(string3, "jsonObj.getString(JSON_KEY_AUD)");
        this.f20143c = string3;
        String string4 = jSONObject.getString("nonce");
        kotlin.jvm.internal.q.f(string4, "jsonObj.getString(JSON_KEY_NONCE)");
        this.f20144d = string4;
        this.f20145e = jSONObject.getLong("exp");
        this.f20146f = jSONObject.getLong("iat");
        String string5 = jSONObject.getString("sub");
        kotlin.jvm.internal.q.f(string5, "jsonObj.getString(JSON_KEY_SUB)");
        this.f20147g = string5;
        b bVar = f20140u;
        this.f20148h = bVar.a(jSONObject, "name");
        this.f20149i = bVar.a(jSONObject, "given_name");
        this.f20150j = bVar.a(jSONObject, "middle_name");
        this.f20151k = bVar.a(jSONObject, "family_name");
        this.f20152l = bVar.a(jSONObject, "email");
        this.f20153m = bVar.a(jSONObject, "picture");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("user_friends");
        this.f20154n = jSONArrayOptJSONArray == null ? null : Collections.unmodifiableSet(p286v4.Y.h0(jSONArrayOptJSONArray));
        this.f20155o = bVar.a(jSONObject, "user_birthday");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("user_age_range");
        this.f20156p = jSONObjectOptJSONObject == null ? null : Collections.unmodifiableMap(p286v4.Y.o(jSONObjectOptJSONObject));
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("user_hometown");
        this.f20157q = jSONObjectOptJSONObject2 == null ? null : Collections.unmodifiableMap(p286v4.Y.p(jSONObjectOptJSONObject2));
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("user_location");
        this.f20158r = jSONObjectOptJSONObject3 != null ? Collections.unmodifiableMap(p286v4.Y.p(jSONObjectOptJSONObject3)) : null;
        this.f20159s = bVar.a(jSONObject, "user_gender");
        this.f20160t = bVar.a(jSONObject, "user_link");
    }

    private final boolean d(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return false;
        }
        String jti = jSONObject.optString("jti");
        kotlin.jvm.internal.q.f(jti, "jti");
        if (jti.length() == 0) {
            return false;
        }
        try {
            String iss = jSONObject.optString("iss");
            kotlin.jvm.internal.q.f(iss, "iss");
            if (iss.length() != 0 && (kotlin.jvm.internal.q.b(new URL(iss).getHost(), "facebook.com") || kotlin.jvm.internal.q.b(new URL(iss).getHost(), "www.facebook.com"))) {
                String aud = jSONObject.optString("aud");
                kotlin.jvm.internal.q.f(aud, "aud");
                if (aud.length() == 0 || !kotlin.jvm.internal.q.b(aud, M.n())) {
                    return false;
                }
                long j10 = 1000;
                if (new Date().after(new Date(jSONObject.optLong("exp") * j10))) {
                    return false;
                }
                if (new Date().after(new Date((jSONObject.optLong("iat") * j10) + HTTPTimeoutManager.TIMEOUT_RESET_INTERVAL_MS))) {
                    return false;
                }
                String sub = jSONObject.optString("sub");
                kotlin.jvm.internal.q.f(sub, "sub");
                if (sub.length() == 0) {
                    return false;
                }
                String nonce = jSONObject.optString("nonce");
                kotlin.jvm.internal.q.f(nonce, "nonce");
                return nonce.length() != 0 && kotlin.jvm.internal.q.b(nonce, str);
            }
            return false;
        } catch (MalformedURLException unused) {
            return false;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1424p)) {
            return false;
        }
        C1424p c1424p = (C1424p) obj;
        return kotlin.jvm.internal.q.b(this.f20141a, c1424p.f20141a) && kotlin.jvm.internal.q.b(this.f20142b, c1424p.f20142b) && kotlin.jvm.internal.q.b(this.f20143c, c1424p.f20143c) && kotlin.jvm.internal.q.b(this.f20144d, c1424p.f20144d) && this.f20145e == c1424p.f20145e && this.f20146f == c1424p.f20146f && kotlin.jvm.internal.q.b(this.f20147g, c1424p.f20147g) && kotlin.jvm.internal.q.b(this.f20148h, c1424p.f20148h) && kotlin.jvm.internal.q.b(this.f20149i, c1424p.f20149i) && kotlin.jvm.internal.q.b(this.f20150j, c1424p.f20150j) && kotlin.jvm.internal.q.b(this.f20151k, c1424p.f20151k) && kotlin.jvm.internal.q.b(this.f20152l, c1424p.f20152l) && kotlin.jvm.internal.q.b(this.f20153m, c1424p.f20153m) && kotlin.jvm.internal.q.b(this.f20154n, c1424p.f20154n) && kotlin.jvm.internal.q.b(this.f20155o, c1424p.f20155o) && kotlin.jvm.internal.q.b(this.f20156p, c1424p.f20156p) && kotlin.jvm.internal.q.b(this.f20157q, c1424p.f20157q) && kotlin.jvm.internal.q.b(this.f20158r, c1424p.f20158r) && kotlin.jvm.internal.q.b(this.f20159s, c1424p.f20159s) && kotlin.jvm.internal.q.b(this.f20160t, c1424p.f20160t);
    }

    public int hashCode() {
        int iHashCode = (((((((((((((527 + this.f20141a.hashCode()) * 31) + this.f20142b.hashCode()) * 31) + this.f20143c.hashCode()) * 31) + this.f20144d.hashCode()) * 31) + Long.hashCode(this.f20145e)) * 31) + Long.hashCode(this.f20146f)) * 31) + this.f20147g.hashCode()) * 31;
        String str = this.f20148h;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f20149i;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f20150j;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f20151k;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f20152l;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.f20153m;
        int iHashCode7 = (iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        Set set = this.f20154n;
        int iHashCode8 = (iHashCode7 + (set != null ? set.hashCode() : 0)) * 31;
        String str7 = this.f20155o;
        int iHashCode9 = (iHashCode8 + (str7 != null ? str7.hashCode() : 0)) * 31;
        Map map = this.f20156p;
        int iHashCode10 = (iHashCode9 + (map != null ? map.hashCode() : 0)) * 31;
        Map map2 = this.f20157q;
        int iHashCode11 = (iHashCode10 + (map2 != null ? map2.hashCode() : 0)) * 31;
        Map map3 = this.f20158r;
        int iHashCode12 = (iHashCode11 + (map3 != null ? map3.hashCode() : 0)) * 31;
        String str8 = this.f20159s;
        int iHashCode13 = (iHashCode12 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.f20160t;
        return iHashCode13 + (str9 != null ? str9.hashCode() : 0);
    }

    public final JSONObject j() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("jti", this.f20141a);
        jSONObject.put("iss", this.f20142b);
        jSONObject.put("aud", this.f20143c);
        jSONObject.put("nonce", this.f20144d);
        jSONObject.put("exp", this.f20145e);
        jSONObject.put("iat", this.f20146f);
        String str = this.f20147g;
        if (str != null) {
            jSONObject.put("sub", str);
        }
        String str2 = this.f20148h;
        if (str2 != null) {
            jSONObject.put("name", str2);
        }
        String str3 = this.f20149i;
        if (str3 != null) {
            jSONObject.put("given_name", str3);
        }
        String str4 = this.f20150j;
        if (str4 != null) {
            jSONObject.put("middle_name", str4);
        }
        String str5 = this.f20151k;
        if (str5 != null) {
            jSONObject.put("family_name", str5);
        }
        String str6 = this.f20152l;
        if (str6 != null) {
            jSONObject.put("email", str6);
        }
        String str7 = this.f20153m;
        if (str7 != null) {
            jSONObject.put("picture", str7);
        }
        if (this.f20154n != null) {
            jSONObject.put("user_friends", new JSONArray((Collection) this.f20154n));
        }
        String str8 = this.f20155o;
        if (str8 != null) {
            jSONObject.put("user_birthday", str8);
        }
        if (this.f20156p != null) {
            jSONObject.put("user_age_range", new JSONObject(this.f20156p));
        }
        if (this.f20157q != null) {
            jSONObject.put("user_hometown", new JSONObject(this.f20157q));
        }
        if (this.f20158r != null) {
            jSONObject.put("user_location", new JSONObject(this.f20158r));
        }
        String str9 = this.f20159s;
        if (str9 != null) {
            jSONObject.put("user_gender", str9);
        }
        String str10 = this.f20160t;
        if (str10 != null) {
            jSONObject.put("user_link", str10);
        }
        return jSONObject;
    }

    public String toString() {
        String string = j().toString();
        kotlin.jvm.internal.q.f(string, "claimsJsonObject.toString()");
        return string;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.q.g(dest, "dest");
        dest.writeString(this.f20141a);
        dest.writeString(this.f20142b);
        dest.writeString(this.f20143c);
        dest.writeString(this.f20144d);
        dest.writeLong(this.f20145e);
        dest.writeLong(this.f20146f);
        dest.writeString(this.f20147g);
        dest.writeString(this.f20148h);
        dest.writeString(this.f20149i);
        dest.writeString(this.f20150j);
        dest.writeString(this.f20151k);
        dest.writeString(this.f20152l);
        dest.writeString(this.f20153m);
        if (this.f20154n == null) {
            dest.writeStringList(null);
        } else {
            dest.writeStringList(new ArrayList(this.f20154n));
        }
        dest.writeString(this.f20155o);
        dest.writeMap(this.f20156p);
        dest.writeMap(this.f20157q);
        dest.writeMap(this.f20158r);
        dest.writeString(this.f20159s);
        dest.writeString(this.f20160t);
    }

    public C1424p(Parcel parcel) {
        kotlin.jvm.internal.q.g(parcel, "parcel");
        this.f20141a = p286v4.Z.n(parcel.readString(), "jti");
        this.f20142b = p286v4.Z.n(parcel.readString(), "iss");
        this.f20143c = p286v4.Z.n(parcel.readString(), "aud");
        this.f20144d = p286v4.Z.n(parcel.readString(), "nonce");
        this.f20145e = parcel.readLong();
        this.f20146f = parcel.readLong();
        this.f20147g = p286v4.Z.n(parcel.readString(), "sub");
        this.f20148h = parcel.readString();
        this.f20149i = parcel.readString();
        this.f20150j = parcel.readString();
        this.f20151k = parcel.readString();
        this.f20152l = parcel.readString();
        this.f20153m = parcel.readString();
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        this.f20154n = arrayListCreateStringArrayList != null ? Collections.unmodifiableSet(new HashSet(arrayListCreateStringArrayList)) : null;
        this.f20155o = parcel.readString();
        HashMap hashMap = parcel.readHashMap(kotlin.jvm.internal.p.f31015a.getClass().getClassLoader());
        hashMap = hashMap == null ? null : hashMap;
        this.f20156p = hashMap != null ? Collections.unmodifiableMap(hashMap) : null;
        kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
        HashMap hashMap2 = parcel.readHashMap(n10.getClass().getClassLoader());
        hashMap2 = hashMap2 == null ? null : hashMap2;
        this.f20157q = hashMap2 != null ? Collections.unmodifiableMap(hashMap2) : null;
        HashMap hashMap3 = parcel.readHashMap(n10.getClass().getClassLoader());
        hashMap3 = hashMap3 == null ? null : hashMap3;
        this.f20158r = hashMap3 != null ? Collections.unmodifiableMap(hashMap3) : null;
        this.f20159s = parcel.readString();
        this.f20160t = parcel.readString();
    }
}
