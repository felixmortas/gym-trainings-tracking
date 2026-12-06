package com.facebook;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.sentry.TraceContext;
import io.sentry.protocol.App;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p306wb.AbstractC2399p;

/* JADX INFO: renamed from: com.facebook.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1378a implements Parcelable {
    public static final Parcelable.Creator<C1378a> CREATOR;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final c f19351l = new c(null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Date f19352m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Date f19353n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Date f19354o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final EnumC1420l f19355p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Date f19356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f19357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f19358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f19359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f19360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final EnumC1420l f19361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Date f19362g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f19363h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f19364i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Date f19365j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f19366k;

    /* JADX INFO: renamed from: com.facebook.a$a, reason: collision with other inner class name */
    public interface InterfaceC0347a {
        void a(C1512z c1512z);

        void b(C1378a c1378a);
    }

    /* JADX INFO: renamed from: com.facebook.a$b */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1378a createFromParcel(Parcel source) {
            kotlin.jvm.internal.q.g(source, "source");
            return new C1378a(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C1378a[] newArray(int i10) {
            return new C1378a[i10];
        }
    }

    /* JADX INFO: renamed from: com.facebook.a$c */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C1378a a(C1378a current) {
            kotlin.jvm.internal.q.g(current, "current");
            return new C1378a(current.E(), current.o(), current.F(), current.C(), current.x(), current.y(), current.D(), new Date(), new Date(), current.w(), null, 1024, null);
        }

        public final C1378a b(JSONObject jsonObject) throws JSONException {
            kotlin.jvm.internal.q.g(jsonObject, "jsonObject");
            if (jsonObject.getInt("version") > 1) {
                throw new C1512z("Unknown AccessToken serialization format.");
            }
            String token = jsonObject.getString("token");
            Date date = new Date(jsonObject.getLong("expires_at"));
            JSONArray permissionsArray = jsonObject.getJSONArray(App.JsonKeys.APP_PERMISSIONS);
            JSONArray declinedPermissionsArray = jsonObject.getJSONArray("declined_permissions");
            JSONArray jSONArrayOptJSONArray = jsonObject.optJSONArray("expired_permissions");
            Date date2 = new Date(jsonObject.getLong("last_refresh"));
            String string = jsonObject.getString("source");
            kotlin.jvm.internal.q.f(string, "jsonObject.getString(SOURCE_KEY)");
            EnumC1420l enumC1420lValueOf = EnumC1420l.valueOf(string);
            String applicationId = jsonObject.getString("application_id");
            String userId = jsonObject.getString(TraceContext.JsonKeys.USER_ID);
            Date date3 = new Date(jsonObject.optLong("data_access_expiration_time", 0L));
            String strOptString = jsonObject.optString("graph_domain", null);
            kotlin.jvm.internal.q.f(token, "token");
            kotlin.jvm.internal.q.f(applicationId, "applicationId");
            kotlin.jvm.internal.q.f(userId, "userId");
            kotlin.jvm.internal.q.f(permissionsArray, "permissionsArray");
            List listI0 = p286v4.Y.i0(permissionsArray);
            kotlin.jvm.internal.q.f(declinedPermissionsArray, "declinedPermissionsArray");
            return new C1378a(token, applicationId, userId, listI0, p286v4.Y.i0(declinedPermissionsArray), jSONArrayOptJSONArray == null ? new ArrayList() : p286v4.Y.i0(jSONArrayOptJSONArray), enumC1420lValueOf, date, date2, date3, strOptString);
        }

        public final C1378a c(Bundle bundle) {
            String string;
            C1378a c1378a;
            kotlin.jvm.internal.q.g(bundle, "bundle");
            List listF = f(bundle, "com.facebook.TokenCachingStrategy.Permissions");
            List listF2 = f(bundle, "com.facebook.TokenCachingStrategy.DeclinedPermissions");
            List listF3 = f(bundle, "com.facebook.TokenCachingStrategy.ExpiredPermissions");
            Y.a aVar = Y.f19338c;
            String strA = aVar.a(bundle);
            if (p286v4.Y.e0(strA)) {
                strA = M.n();
            }
            String str = strA;
            String strF = aVar.f(bundle);
            if (strF == null) {
                return null;
            }
            JSONObject jSONObjectF = p286v4.Y.f(strF);
            if (jSONObjectF != null) {
                try {
                    string = jSONObjectF.getString("id");
                    c1378a = null;
                } catch (JSONException unused) {
                    return null;
                }
            } else {
                string = null;
                c1378a = null;
            }
            if (str == null || string == null) {
                return c1378a;
            }
            return new C1378a(strF, str, string, listF, listF2, listF3, aVar.e(bundle), aVar.c(bundle), aVar.d(bundle), null, null, 1024, null);
        }

        public final void d() {
            C1378a c1378aM = C1419k.f20033f.e().m();
            if (c1378aM != null) {
                i(a(c1378aM));
            }
        }

        public final C1378a e() {
            return C1419k.f20033f.e().m();
        }

        public final List f(Bundle bundle, String str) {
            kotlin.jvm.internal.q.g(bundle, "bundle");
            ArrayList<String> stringArrayList = bundle.getStringArrayList(str);
            if (stringArrayList == null) {
                return AbstractC2399p.k();
            }
            List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(stringArrayList));
            kotlin.jvm.internal.q.f(listUnmodifiableList, "{\n            Collection…Permissions))\n          }");
            return listUnmodifiableList;
        }

        public final boolean g() {
            C1378a c1378aM = C1419k.f20033f.e().m();
            return (c1378aM == null || c1378aM.G()) ? false : true;
        }

        public final void h(InterfaceC0347a interfaceC0347a) {
            C1419k.f20033f.e().o(interfaceC0347a);
        }

        public final void i(C1378a c1378a) {
            C1419k.f20033f.e().y(c1378a);
        }

        private c() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.a$d */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f19367a;

        static {
            int[] iArr = new int[EnumC1420l.values().length];
            try {
                iArr[EnumC1420l.FACEBOOK_APPLICATION_WEB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1420l.CHROME_CUSTOM_TAB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1420l.WEB_VIEW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f19367a = iArr;
        }
    }

    static {
        Date date = new Date(Long.MAX_VALUE);
        f19352m = date;
        f19353n = date;
        f19354o = new Date();
        f19355p = EnumC1420l.FACEBOOK_APPLICATION_WEB;
        CREATOR = new b();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1378a(String accessToken, String applicationId, String userId, Collection collection, Collection collection2, Collection collection3, EnumC1420l enumC1420l, Date date, Date date2, Date date3) {
        this(accessToken, applicationId, userId, collection, collection2, collection3, enumC1420l, date, date2, date3, null, 1024, null);
        kotlin.jvm.internal.q.g(accessToken, "accessToken");
        kotlin.jvm.internal.q.g(applicationId, "applicationId");
        kotlin.jvm.internal.q.g(userId, "userId");
    }

    public static final void H(InterfaceC0347a interfaceC0347a) {
        f19351l.h(interfaceC0347a);
    }

    public static final void I(C1378a c1378a) {
        f19351l.i(c1378a);
    }

    private final String K() {
        return M.L(Z.INCLUDE_ACCESS_TOKENS) ? this.f19360e : "ACCESS_TOKEN_REMOVED";
    }

    private final void d(StringBuilder sb2) {
        sb2.append(" permissions:");
        sb2.append("[");
        sb2.append(TextUtils.join(", ", this.f19357b));
        sb2.append("]");
    }

    private final EnumC1420l j(EnumC1420l enumC1420l, String str) {
        if (str == null || !str.equals("instagram")) {
            return enumC1420l;
        }
        int i10 = d.f19367a[enumC1420l.ordinal()];
        if (i10 == 1) {
            return EnumC1420l.INSTAGRAM_APPLICATION_WEB;
        }
        if (i10 != 2) {
            return i10 != 3 ? enumC1420l : EnumC1420l.INSTAGRAM_WEB_VIEW;
        }
        return EnumC1420l.INSTAGRAM_CUSTOM_CHROME_TAB;
    }

    public static final C1378a v() {
        return f19351l.e();
    }

    public final String A() {
        return this.f19366k;
    }

    public final Date B() {
        return this.f19362g;
    }

    public final Set C() {
        return this.f19357b;
    }

    public final EnumC1420l D() {
        return this.f19361f;
    }

    public final String E() {
        return this.f19360e;
    }

    public final String F() {
        return this.f19364i;
    }

    public final boolean G() {
        return new Date().after(this.f19356a);
    }

    public final JSONObject J() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", 1);
        jSONObject.put("token", this.f19360e);
        jSONObject.put("expires_at", this.f19356a.getTime());
        jSONObject.put(App.JsonKeys.APP_PERMISSIONS, new JSONArray((Collection) this.f19357b));
        jSONObject.put("declined_permissions", new JSONArray((Collection) this.f19358c));
        jSONObject.put("expired_permissions", new JSONArray((Collection) this.f19359d));
        jSONObject.put("last_refresh", this.f19362g.getTime());
        jSONObject.put("source", this.f19361f.name());
        jSONObject.put("application_id", this.f19363h);
        jSONObject.put(TraceContext.JsonKeys.USER_ID, this.f19364i);
        jSONObject.put("data_access_expiration_time", this.f19365j.getTime());
        String str = this.f19366k;
        if (str != null) {
            jSONObject.put("graph_domain", str);
        }
        return jSONObject;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        boolean zB;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1378a)) {
            return false;
        }
        C1378a c1378a = (C1378a) obj;
        if (kotlin.jvm.internal.q.b(this.f19356a, c1378a.f19356a) && kotlin.jvm.internal.q.b(this.f19357b, c1378a.f19357b) && kotlin.jvm.internal.q.b(this.f19358c, c1378a.f19358c) && kotlin.jvm.internal.q.b(this.f19359d, c1378a.f19359d) && kotlin.jvm.internal.q.b(this.f19360e, c1378a.f19360e) && this.f19361f == c1378a.f19361f && kotlin.jvm.internal.q.b(this.f19362g, c1378a.f19362g) && kotlin.jvm.internal.q.b(this.f19363h, c1378a.f19363h) && kotlin.jvm.internal.q.b(this.f19364i, c1378a.f19364i) && kotlin.jvm.internal.q.b(this.f19365j, c1378a.f19365j)) {
            String str = this.f19366k;
            String str2 = c1378a.f19366k;
            if (str == null) {
                zB = str2 == null;
            } else {
                zB = kotlin.jvm.internal.q.b(str, str2);
            }
            if (zB) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((((((((((((((((527 + this.f19356a.hashCode()) * 31) + this.f19357b.hashCode()) * 31) + this.f19358c.hashCode()) * 31) + this.f19359d.hashCode()) * 31) + this.f19360e.hashCode()) * 31) + this.f19361f.hashCode()) * 31) + this.f19362g.hashCode()) * 31) + this.f19363h.hashCode()) * 31) + this.f19364i.hashCode()) * 31) + this.f19365j.hashCode()) * 31;
        String str = this.f19366k;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String o() {
        return this.f19363h;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{AccessToken");
        sb2.append(" token:");
        sb2.append(K());
        d(sb2);
        sb2.append("}");
        String string = sb2.toString();
        kotlin.jvm.internal.q.f(string, "builder.toString()");
        return string;
    }

    public final Date w() {
        return this.f19365j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.q.g(dest, "dest");
        dest.writeLong(this.f19356a.getTime());
        dest.writeStringList(new ArrayList(this.f19357b));
        dest.writeStringList(new ArrayList(this.f19358c));
        dest.writeStringList(new ArrayList(this.f19359d));
        dest.writeString(this.f19360e);
        dest.writeString(this.f19361f.name());
        dest.writeLong(this.f19362g.getTime());
        dest.writeString(this.f19363h);
        dest.writeString(this.f19364i);
        dest.writeLong(this.f19365j.getTime());
        dest.writeString(this.f19366k);
    }

    public final Set x() {
        return this.f19358c;
    }

    public final Set y() {
        return this.f19359d;
    }

    public final Date z() {
        return this.f19356a;
    }

    public /* synthetic */ C1378a(String str, String str2, String str3, Collection collection, Collection collection2, Collection collection3, EnumC1420l enumC1420l, Date date, Date date2, Date date3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, collection, collection2, collection3, enumC1420l, date, date2, date3, (i10 & 1024) != 0 ? "facebook" : str4);
    }

    public C1378a(String accessToken, String applicationId, String userId, Collection collection, Collection collection2, Collection collection3, EnumC1420l enumC1420l, Date date, Date date2, Date date3, String str) {
        kotlin.jvm.internal.q.g(accessToken, "accessToken");
        kotlin.jvm.internal.q.g(applicationId, "applicationId");
        kotlin.jvm.internal.q.g(userId, "userId");
        p286v4.Z.j(accessToken, "accessToken");
        p286v4.Z.j(applicationId, "applicationId");
        p286v4.Z.j(userId, "userId");
        this.f19356a = date == null ? f19353n : date;
        Set setUnmodifiableSet = Collections.unmodifiableSet(collection != null ? new HashSet(collection) : new HashSet());
        kotlin.jvm.internal.q.f(setUnmodifiableSet, "unmodifiableSet(if (perm…missions) else HashSet())");
        this.f19357b = setUnmodifiableSet;
        Set setUnmodifiableSet2 = Collections.unmodifiableSet(collection2 != null ? new HashSet(collection2) : new HashSet());
        kotlin.jvm.internal.q.f(setUnmodifiableSet2, "unmodifiableSet(\n       …missions) else HashSet())");
        this.f19358c = setUnmodifiableSet2;
        Set setUnmodifiableSet3 = Collections.unmodifiableSet(collection3 != null ? new HashSet(collection3) : new HashSet());
        kotlin.jvm.internal.q.f(setUnmodifiableSet3, "unmodifiableSet(\n       …missions) else HashSet())");
        this.f19359d = setUnmodifiableSet3;
        this.f19360e = accessToken;
        this.f19361f = j(enumC1420l == null ? f19355p : enumC1420l, str);
        this.f19362g = date2 == null ? f19354o : date2;
        this.f19363h = applicationId;
        this.f19364i = userId;
        this.f19365j = (date3 == null || date3.getTime() == 0) ? f19353n : date3;
        this.f19366k = str == null ? "facebook" : str;
    }

    public C1378a(Parcel parcel) {
        EnumC1420l enumC1420lValueOf;
        kotlin.jvm.internal.q.g(parcel, "parcel");
        this.f19356a = new Date(parcel.readLong());
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(arrayList));
        kotlin.jvm.internal.q.f(setUnmodifiableSet, "unmodifiableSet(HashSet(permissionsList))");
        this.f19357b = setUnmodifiableSet;
        arrayList.clear();
        parcel.readStringList(arrayList);
        Set setUnmodifiableSet2 = Collections.unmodifiableSet(new HashSet(arrayList));
        kotlin.jvm.internal.q.f(setUnmodifiableSet2, "unmodifiableSet(HashSet(permissionsList))");
        this.f19358c = setUnmodifiableSet2;
        arrayList.clear();
        parcel.readStringList(arrayList);
        Set setUnmodifiableSet3 = Collections.unmodifiableSet(new HashSet(arrayList));
        kotlin.jvm.internal.q.f(setUnmodifiableSet3, "unmodifiableSet(HashSet(permissionsList))");
        this.f19359d = setUnmodifiableSet3;
        this.f19360e = p286v4.Z.n(parcel.readString(), "token");
        String string = parcel.readString();
        if (string != null) {
            enumC1420lValueOf = EnumC1420l.valueOf(string);
        } else {
            enumC1420lValueOf = f19355p;
        }
        this.f19361f = enumC1420lValueOf;
        this.f19362g = new Date(parcel.readLong());
        this.f19363h = p286v4.Z.n(parcel.readString(), "applicationId");
        this.f19364i = p286v4.Z.n(parcel.readString(), "userId");
        this.f19365j = new Date(parcel.readLong());
        this.f19366k = parcel.readString();
    }
}
