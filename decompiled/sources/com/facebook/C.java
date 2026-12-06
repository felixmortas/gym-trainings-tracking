package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import app.notifee.core.event.LogEvent;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import io.sentry.SentryLogEvent;
import java.net.HttpURLConnection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;
import p286v4.C2312o;
import p286v4.C2319w;

/* JADX INFO: loaded from: classes.dex */
public final class C implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f19208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f19209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f19210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f19211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f19212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f19213f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final JSONObject f19214g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final JSONObject f19215h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f19216i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final HttpURLConnection f19217j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f19218k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private C1512z f19219l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final a f19220m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f19221n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final c f19206o = new c(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final d f19207p = new d(200, 299);
    public static final Parcelable.Creator<C> CREATOR = new b();

    public enum a {
        LOGIN_RECOVERABLE,
        OTHER,
        TRANSIENT
    }

    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C createFromParcel(Parcel parcel) {
            kotlin.jvm.internal.q.g(parcel, "parcel");
            return new C(parcel, (DefaultConstructorMarker) null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C[] newArray(int i10) {
            return new C[i10];
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C a(JSONObject singleResult, Object obj, HttpURLConnection httpURLConnection) {
            String strOptString;
            int iOptInt;
            String str;
            boolean zOptBoolean;
            String strOptString2;
            String strOptString3;
            String str2 = SentryLogEvent.JsonKeys.BODY;
            kotlin.jvm.internal.q.g(singleResult, "singleResult");
            try {
                if (singleResult.has("code")) {
                    int i10 = singleResult.getInt("code");
                    Object objP = p286v4.Y.P(singleResult, SentryLogEvent.JsonKeys.BODY, "FACEBOOK_NON_JSON_RESULT");
                    if (objP == null || !(objP instanceof JSONObject)) {
                        str2 = SentryLogEvent.JsonKeys.BODY;
                    } else {
                        boolean z10 = true;
                        int iOptInt2 = -1;
                        if (((JSONObject) objP).has(LogEvent.LEVEL_ERROR)) {
                            JSONObject jSONObject = (JSONObject) p286v4.Y.P((JSONObject) objP, LogEvent.LEVEL_ERROR, null);
                            String strOptString4 = jSONObject != null ? jSONObject.optString("type", null) : null;
                            strOptString = jSONObject != null ? jSONObject.optString("message", null) : null;
                            int iOptInt3 = jSONObject != null ? jSONObject.optInt("code", -1) : -1;
                            iOptInt2 = jSONObject != null ? jSONObject.optInt("error_subcode", -1) : -1;
                            strOptString3 = jSONObject != null ? jSONObject.optString("error_user_msg", null) : null;
                            iOptInt = iOptInt2;
                            iOptInt2 = iOptInt3;
                            str = strOptString4;
                            strOptString2 = jSONObject != null ? jSONObject.optString("error_user_title", null) : null;
                            zOptBoolean = jSONObject != null ? jSONObject.optBoolean("is_transient", false) : false;
                        } else if (((JSONObject) objP).has(DiagnosticsTracker.ERROR_CODE_KEY) || ((JSONObject) objP).has("error_msg") || ((JSONObject) objP).has("error_reason")) {
                            String strOptString5 = ((JSONObject) objP).optString("error_reason", null);
                            strOptString = ((JSONObject) objP).optString("error_msg", null);
                            iOptInt2 = ((JSONObject) objP).optInt(DiagnosticsTracker.ERROR_CODE_KEY, -1);
                            iOptInt = ((JSONObject) objP).optInt("error_subcode", -1);
                            str = strOptString5;
                            zOptBoolean = false;
                            strOptString2 = null;
                            strOptString3 = null;
                        } else {
                            z10 = false;
                            zOptBoolean = false;
                            iOptInt = -1;
                            str = null;
                            strOptString2 = null;
                            strOptString = null;
                            strOptString3 = null;
                        }
                        if (z10) {
                            return new C(i10, iOptInt2, iOptInt, str, strOptString, strOptString2, strOptString3, (JSONObject) objP, singleResult, obj, httpURLConnection, null, zOptBoolean, null);
                        }
                    }
                    if (!c().a(i10)) {
                        return new C(i10, -1, -1, null, null, null, null, singleResult.has(str2) ? (JSONObject) p286v4.Y.P(singleResult, str2, "FACEBOOK_NON_JSON_RESULT") : null, singleResult, obj, httpURLConnection, null, false, null);
                    }
                }
            } catch (JSONException unused) {
            }
            return null;
        }

        public final synchronized C2312o b() {
            C2319w c2319wF = p286v4.A.f(M.n());
            if (c2319wF == null) {
                return C2312o.f36627g.b();
            }
            return c2319wF.h();
        }

        public final d c() {
            return C.f19207p;
        }

        private c() {
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f19226a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f19227b;

        public d(int i10, int i11) {
            this.f19226a = i10;
            this.f19227b = i11;
        }

        public final boolean a(int i10) {
            return i10 <= this.f19227b && this.f19226a <= i10;
        }
    }

    public /* synthetic */ C(int i10, int i11, int i12, String str, String str2, String str3, String str4, JSONObject jSONObject, JSONObject jSONObject2, Object obj, HttpURLConnection httpURLConnection, C1512z c1512z, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12, str, str2, str3, str4, jSONObject, jSONObject2, obj, httpURLConnection, c1512z, z10);
    }

    public final JSONObject A() {
        return this.f19215h;
    }

    public final JSONObject B() {
        return this.f19214g;
    }

    public final int C() {
        return this.f19208a;
    }

    public final int D() {
        return this.f19210c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Object j() {
        return this.f19216i;
    }

    public final int o() {
        return this.f19209b;
    }

    public String toString() {
        String str = "{HttpStatus: " + this.f19208a + ", errorCode: " + this.f19209b + ", subErrorCode: " + this.f19210c + ", errorType: " + this.f19211d + ", errorMessage: " + v() + "}";
        kotlin.jvm.internal.q.f(str, "StringBuilder(\"{HttpStat…(\"}\")\n        .toString()");
        return str;
    }

    public final String v() {
        String str = this.f19218k;
        if (str != null) {
            return str;
        }
        C1512z c1512z = this.f19219l;
        if (c1512z != null) {
            return c1512z.getLocalizedMessage();
        }
        return null;
    }

    public final String w() {
        return this.f19211d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        kotlin.jvm.internal.q.g(out, "out");
        out.writeInt(this.f19208a);
        out.writeInt(this.f19209b);
        out.writeInt(this.f19210c);
        out.writeString(this.f19211d);
        out.writeString(v());
        out.writeString(this.f19212e);
        out.writeString(this.f19213f);
    }

    public final String x() {
        return this.f19213f;
    }

    public final String y() {
        return this.f19212e;
    }

    public final C1512z z() {
        return this.f19219l;
    }

    public /* synthetic */ C(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    private C(int i10, int i11, int i12, String str, String str2, String str3, String str4, JSONObject jSONObject, JSONObject jSONObject2, Object obj, HttpURLConnection httpURLConnection, C1512z c1512z, boolean z10) {
        a aVarC;
        this.f19208a = i10;
        this.f19209b = i11;
        this.f19210c = i12;
        this.f19211d = str;
        this.f19212e = str3;
        this.f19213f = str4;
        this.f19214g = jSONObject;
        this.f19215h = jSONObject2;
        this.f19216i = obj;
        this.f19217j = httpURLConnection;
        this.f19218k = str2;
        if (c1512z != null) {
            this.f19219l = c1512z;
            aVarC = a.OTHER;
        } else {
            this.f19219l = new O(this, v());
            aVarC = f19206o.b().c(i11, i12, z10);
        }
        this.f19220m = aVarC;
        this.f19221n = f19206o.b().d(aVarC);
    }

    public C(HttpURLConnection httpURLConnection, Exception exc) {
        this(-1, -1, -1, null, null, null, null, null, null, null, httpURLConnection, exc instanceof C1512z ? (C1512z) exc : new C1512z(exc), false);
    }

    public C(int i10, String str, String str2) {
        this(-1, i10, -1, str, str2, null, null, null, null, null, null, null, false);
    }

    private C(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), null, null, null, null, null, false);
    }
}
