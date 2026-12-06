package com.facebook;

import Rb.C0867d;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1425q implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f20163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f20164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f20161d = new b(null);
    public static final Parcelable.Creator<C1425q> CREATOR = new a();

    /* JADX INFO: renamed from: com.facebook.q$a */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1425q createFromParcel(Parcel source) {
            kotlin.jvm.internal.q.g(source, "source");
            return new C1425q(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C1425q[] newArray(int i10) {
            return new C1425q[i10];
        }
    }

    /* JADX INFO: renamed from: com.facebook.q$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public C1425q(String encodedHeaderString) throws JSONException {
        kotlin.jvm.internal.q.g(encodedHeaderString, "encodedHeaderString");
        if (!j(encodedHeaderString)) {
            throw new IllegalArgumentException("Invalid Header");
        }
        byte[] decodedBytes = Base64.decode(encodedHeaderString, 0);
        kotlin.jvm.internal.q.f(decodedBytes, "decodedBytes");
        JSONObject jSONObject = new JSONObject(new String(decodedBytes, C0867d.f6524b));
        String string = jSONObject.getString("alg");
        kotlin.jvm.internal.q.f(string, "jsonObj.getString(\"alg\")");
        this.f20162a = string;
        String string2 = jSONObject.getString("typ");
        kotlin.jvm.internal.q.f(string2, "jsonObj.getString(\"typ\")");
        this.f20163b = string2;
        String string3 = jSONObject.getString("kid");
        kotlin.jvm.internal.q.f(string3, "jsonObj.getString(\"kid\")");
        this.f20164c = string3;
    }

    private final boolean j(String str) {
        p286v4.Z.j(str, "encodedHeaderString");
        byte[] decodedBytes = Base64.decode(str, 0);
        kotlin.jvm.internal.q.f(decodedBytes, "decodedBytes");
        try {
            JSONObject jSONObject = new JSONObject(new String(decodedBytes, C0867d.f6524b));
            String alg = jSONObject.optString("alg");
            kotlin.jvm.internal.q.f(alg, "alg");
            boolean z10 = alg.length() > 0 && kotlin.jvm.internal.q.b(alg, "RS256");
            String strOptString = jSONObject.optString("kid");
            kotlin.jvm.internal.q.f(strOptString, "jsonObj.optString(\"kid\")");
            boolean z11 = strOptString.length() > 0;
            String strOptString2 = jSONObject.optString("typ");
            kotlin.jvm.internal.q.f(strOptString2, "jsonObj.optString(\"typ\")");
            return z10 && z11 && (strOptString2.length() > 0);
        } catch (JSONException unused) {
        }
    }

    public final String d() {
        return this.f20164c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1425q)) {
            return false;
        }
        C1425q c1425q = (C1425q) obj;
        return kotlin.jvm.internal.q.b(this.f20162a, c1425q.f20162a) && kotlin.jvm.internal.q.b(this.f20163b, c1425q.f20163b) && kotlin.jvm.internal.q.b(this.f20164c, c1425q.f20164c);
    }

    public int hashCode() {
        return ((((527 + this.f20162a.hashCode()) * 31) + this.f20163b.hashCode()) * 31) + this.f20164c.hashCode();
    }

    public final JSONObject o() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("alg", this.f20162a);
        jSONObject.put("typ", this.f20163b);
        jSONObject.put("kid", this.f20164c);
        return jSONObject;
    }

    public String toString() {
        String string = o().toString();
        kotlin.jvm.internal.q.f(string, "headerJsonObject.toString()");
        return string;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.q.g(dest, "dest");
        dest.writeString(this.f20162a);
        dest.writeString(this.f20163b);
        dest.writeString(this.f20164c);
    }

    public C1425q(Parcel parcel) {
        kotlin.jvm.internal.q.g(parcel, "parcel");
        this.f20162a = p286v4.Z.n(parcel.readString(), "alg");
        this.f20163b = p286v4.Z.n(parcel.readString(), "typ");
        this.f20164c = p286v4.Z.n(parcel.readString(), "kid");
    }
}
