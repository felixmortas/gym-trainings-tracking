package com.facebook;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f19370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f19371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f19372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f19373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f19374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Uri f19375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Uri f19376g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f19368h = new b(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f19369i = a0.class.getSimpleName();
    public static final Parcelable.Creator<a0> CREATOR = new a();

    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a0 createFromParcel(Parcel source) {
            kotlin.jvm.internal.q.g(source, "source");
            return new a0(source, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a0[] newArray(int i10) {
            return new a0[i10];
        }
    }

    public static final class b {

        public static final class a implements v4.Y.a {
            a() {
            }

            @Override // v4.Y.a
            public void a(JSONObject jSONObject) {
                String strOptString = jSONObject != null ? jSONObject.optString("id") : null;
                if (strOptString == null) {
                    Log.w(a0.f19369i, "No user ID returned on Me request");
                    return;
                }
                String strOptString2 = jSONObject.optString("link");
                String strOptString3 = jSONObject.optString("profile_picture", null);
                a0.f19368h.c(new a0(strOptString, jSONObject.optString("first_name"), jSONObject.optString("middle_name"), jSONObject.optString("last_name"), jSONObject.optString("name"), strOptString2 != null ? Uri.parse(strOptString2) : null, strOptString3 != null ? Uri.parse(strOptString3) : null));
            }

            @Override // v4.Y.a
            public void b(C1512z c1512z) {
                Log.e(a0.f19369i, "Got unexpected exception: " + c1512z);
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a() {
            C1378a.c cVar = C1378a.f19351l;
            C1378a c1378aE = cVar.e();
            if (c1378aE == null) {
                return;
            }
            if (cVar.g()) {
                p286v4.Y.H(c1378aE.E(), new a());
            } else {
                c(null);
            }
        }

        public final a0 b() {
            return c0.f19383d.a().c();
        }

        public final void c(a0 a0Var) {
            c0.f19383d.a().f(a0Var);
        }

        private b() {
        }
    }

    public /* synthetic */ a0(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    public static final a0 j() {
        return f19368h.b();
    }

    public final JSONObject A() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.f19370a);
            jSONObject.put("first_name", this.f19371b);
            jSONObject.put("middle_name", this.f19372c);
            jSONObject.put("last_name", this.f19373d);
            jSONObject.put("name", this.f19374e);
            Uri uri = this.f19375f;
            if (uri != null) {
                jSONObject.put("link_uri", uri.toString());
            }
            Uri uri2 = this.f19376g;
            if (uri2 != null) {
                jSONObject.put("picture_uri", uri2.toString());
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        Uri uri;
        Uri uri2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        String str5 = this.f19370a;
        return ((str5 == null && ((a0) obj).f19370a == null) || kotlin.jvm.internal.q.b(str5, ((a0) obj).f19370a)) && (((str = this.f19371b) == null && ((a0) obj).f19371b == null) || kotlin.jvm.internal.q.b(str, ((a0) obj).f19371b)) && ((((str2 = this.f19372c) == null && ((a0) obj).f19372c == null) || kotlin.jvm.internal.q.b(str2, ((a0) obj).f19372c)) && ((((str3 = this.f19373d) == null && ((a0) obj).f19373d == null) || kotlin.jvm.internal.q.b(str3, ((a0) obj).f19373d)) && ((((str4 = this.f19374e) == null && ((a0) obj).f19374e == null) || kotlin.jvm.internal.q.b(str4, ((a0) obj).f19374e)) && ((((uri = this.f19375f) == null && ((a0) obj).f19375f == null) || kotlin.jvm.internal.q.b(uri, ((a0) obj).f19375f)) && (((uri2 = this.f19376g) == null && ((a0) obj).f19376g == null) || kotlin.jvm.internal.q.b(uri2, ((a0) obj).f19376g))))));
    }

    public final String getName() {
        return this.f19374e;
    }

    public int hashCode() {
        String str = this.f19370a;
        int iHashCode = 527 + (str != null ? str.hashCode() : 0);
        String str2 = this.f19371b;
        if (str2 != null) {
            iHashCode = (iHashCode * 31) + str2.hashCode();
        }
        String str3 = this.f19372c;
        if (str3 != null) {
            iHashCode = (iHashCode * 31) + str3.hashCode();
        }
        String str4 = this.f19373d;
        if (str4 != null) {
            iHashCode = (iHashCode * 31) + str4.hashCode();
        }
        String str5 = this.f19374e;
        if (str5 != null) {
            iHashCode = (iHashCode * 31) + str5.hashCode();
        }
        Uri uri = this.f19375f;
        if (uri != null) {
            iHashCode = (iHashCode * 31) + uri.hashCode();
        }
        Uri uri2 = this.f19376g;
        return uri2 != null ? (iHashCode * 31) + uri2.hashCode() : iHashCode;
    }

    public final String o() {
        return this.f19371b;
    }

    public final String v() {
        return this.f19370a;
    }

    public final String w() {
        return this.f19373d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.q.g(dest, "dest");
        dest.writeString(this.f19370a);
        dest.writeString(this.f19371b);
        dest.writeString(this.f19372c);
        dest.writeString(this.f19373d);
        dest.writeString(this.f19374e);
        Uri uri = this.f19375f;
        dest.writeString(uri != null ? uri.toString() : null);
        Uri uri2 = this.f19376g;
        dest.writeString(uri2 != null ? uri2.toString() : null);
    }

    public final Uri x() {
        return this.f19375f;
    }

    public final String y() {
        return this.f19372c;
    }

    public final Uri z(int i10, int i11) {
        String strE;
        Uri uri = this.f19376g;
        if (uri != null) {
            return uri;
        }
        C1378a.c cVar = C1378a.f19351l;
        if (cVar.g()) {
            C1378a c1378aE = cVar.e();
            strE = c1378aE != null ? c1378aE.E() : null;
        } else {
            strE = "";
        }
        return p286v4.D.f36451a.a(this.f19370a, i10, i11, strE);
    }

    public a0(String str, String str2, String str3, String str4, String str5, Uri uri, Uri uri2) {
        p286v4.Z.n(str, "id");
        this.f19370a = str;
        this.f19371b = str2;
        this.f19372c = str3;
        this.f19373d = str4;
        this.f19374e = str5;
        this.f19375f = uri;
        this.f19376g = uri2;
    }

    public a0(JSONObject jsonObject) {
        kotlin.jvm.internal.q.g(jsonObject, "jsonObject");
        this.f19370a = jsonObject.optString("id", null);
        this.f19371b = jsonObject.optString("first_name", null);
        this.f19372c = jsonObject.optString("middle_name", null);
        this.f19373d = jsonObject.optString("last_name", null);
        this.f19374e = jsonObject.optString("name", null);
        String strOptString = jsonObject.optString("link_uri", null);
        this.f19375f = strOptString == null ? null : Uri.parse(strOptString);
        String strOptString2 = jsonObject.optString("picture_uri", null);
        this.f19376g = strOptString2 != null ? Uri.parse(strOptString2) : null;
    }

    private a0(Parcel parcel) {
        this.f19370a = parcel.readString();
        this.f19371b = parcel.readString();
        this.f19372c = parcel.readString();
        this.f19373d = parcel.readString();
        this.f19374e = parcel.readString();
        String string = parcel.readString();
        this.f19375f = string == null ? null : Uri.parse(string);
        String string2 = parcel.readString();
        this.f19376g = string2 != null ? Uri.parse(string2) : null;
    }
}
