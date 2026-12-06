package F4;

import Rb.C0867d;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Log;
import com.facebook.C1378a;
import com.facebook.C1422n;
import com.facebook.C1512z;
import com.facebook.EnumC1420l;
import com.facebook.W;
import io.sentry.TraceContext;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;
import p286v4.Y;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public abstract class F implements Parcelable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f2333c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map f2334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0767v f2335b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C1378a a(Bundle bundle, EnumC1420l enumC1420l, String applicationId) {
            String string;
            kotlin.jvm.internal.q.g(bundle, "bundle");
            kotlin.jvm.internal.q.g(applicationId, "applicationId");
            Date dateY = Y.y(bundle, "com.facebook.platform.extra.EXPIRES_SECONDS_SINCE_EPOCH", new Date(0L));
            ArrayList<String> stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
            String string2 = bundle.getString("com.facebook.platform.extra.ACCESS_TOKEN");
            Date dateY2 = Y.y(bundle, "com.facebook.platform.extra.EXTRA_DATA_ACCESS_EXPIRATION_TIME", new Date(0L));
            if (string2 == null || string2.length() == 0 || (string = bundle.getString("com.facebook.platform.extra.USER_ID")) == null || string.length() == 0) {
                return null;
            }
            return new C1378a(string2, applicationId, string, stringArrayList, null, null, enumC1420l, dateY, new Date(), dateY2, bundle.getString("graph_domain"));
        }

        public final C1378a b(Collection collection, Bundle bundle, EnumC1420l enumC1420l, String applicationId) {
            Collection collectionG;
            ArrayList arrayListG;
            ArrayList arrayListG2;
            kotlin.jvm.internal.q.g(bundle, "bundle");
            kotlin.jvm.internal.q.g(applicationId, "applicationId");
            Date dateY = Y.y(bundle, "expires_in", new Date());
            String string = bundle.getString("access_token");
            if (string == null) {
                return null;
            }
            Date dateY2 = Y.y(bundle, "data_access_expiration_time", new Date(0L));
            String string2 = bundle.getString("granted_scopes");
            if (string2 == null || string2.length() <= 0) {
                collectionG = collection;
            } else {
                String[] strArr = (String[]) Rb.m.z0(string2, new String[]{com.amazon.a.a.o.b.f.f17904a}, false, 0, 6, null).toArray(new String[0]);
                collectionG = AbstractC2399p.g(Arrays.copyOf(strArr, strArr.length));
            }
            String string3 = bundle.getString("denied_scopes");
            if (string3 == null || string3.length() <= 0) {
                arrayListG = null;
            } else {
                String[] strArr2 = (String[]) Rb.m.z0(string3, new String[]{com.amazon.a.a.o.b.f.f17904a}, false, 0, 6, null).toArray(new String[0]);
                arrayListG = AbstractC2399p.g(Arrays.copyOf(strArr2, strArr2.length));
            }
            String string4 = bundle.getString("expired_scopes");
            if (string4 == null || string4.length() <= 0) {
                arrayListG2 = null;
            } else {
                String[] strArr3 = (String[]) Rb.m.z0(string4, new String[]{com.amazon.a.a.o.b.f.f17904a}, false, 0, 6, null).toArray(new String[0]);
                arrayListG2 = AbstractC2399p.g(Arrays.copyOf(strArr3, strArr3.length));
            }
            if (Y.e0(string)) {
                return null;
            }
            return new C1378a(string, applicationId, e(bundle.getString("signed_request")), collectionG, arrayListG, arrayListG2, enumC1420l, dateY, new Date(), dateY2, bundle.getString("graph_domain"));
        }

        public final C1422n c(Bundle bundle, String str) {
            kotlin.jvm.internal.q.g(bundle, "bundle");
            String string = bundle.getString("com.facebook.platform.extra.ID_TOKEN");
            if (string == null || string.length() == 0 || str == null || str.length() == 0) {
                return null;
            }
            try {
                return new C1422n(string, str);
            } catch (Exception e10) {
                throw new C1512z(e10.getMessage());
            }
        }

        public final C1422n d(Bundle bundle, String str) {
            kotlin.jvm.internal.q.g(bundle, "bundle");
            String string = bundle.getString("id_token");
            if (string == null || string.length() == 0 || str == null || str.length() == 0) {
                return null;
            }
            try {
                return new C1422n(string, str);
            } catch (Exception e10) {
                throw new C1512z(e10.getMessage(), e10);
            }
        }

        public final String e(String str) {
            if (str == null || str.length() == 0) {
                throw new C1512z("Authorization response does not contain the signed_request");
            }
            try {
                String[] strArr = (String[]) Rb.m.z0(str, new String[]{"."}, false, 0, 6, null).toArray(new String[0]);
                if (strArr.length == 2) {
                    byte[] data = Base64.decode(strArr[1], 0);
                    kotlin.jvm.internal.q.f(data, "data");
                    String string = new JSONObject(new String(data, C0867d.f6524b)).getString(TraceContext.JsonKeys.USER_ID);
                    kotlin.jvm.internal.q.f(string, "jsonObject.getString(\"user_id\")");
                    return string;
                }
            } catch (UnsupportedEncodingException | JSONException unused) {
            }
            throw new C1512z("Failed to retrieve user_id from signed_request");
        }

        private a() {
        }
    }

    public F(C0767v loginClient) {
        kotlin.jvm.internal.q.g(loginClient, "loginClient");
        E(loginClient);
    }

    public boolean A() {
        return false;
    }

    public boolean B(int i10, int i11, Intent intent) {
        return false;
    }

    protected Bundle C(C0767v.e request, Bundle values) {
        kotlin.jvm.internal.q.g(request, "request");
        kotlin.jvm.internal.q.g(values, "values");
        String string = values.getString("code");
        if (Y.e0(string)) {
            throw new C1512z("No code param found from the request");
        }
        if (string != null) {
            String strY = y();
            String strY2 = request.y();
            if (strY2 == null) {
                strY2 = "";
            }
            com.facebook.Q qA = L.a(string, strY, strY2);
            if (qA != null) {
                W wK = qA.k();
                com.facebook.C cB = wK.b();
                if (cB != null) {
                    throw new com.facebook.O(cB, cB.v());
                }
                try {
                    JSONObject jSONObjectC = wK.c();
                    String string2 = jSONObjectC != null ? jSONObjectC.getString("access_token") : null;
                    if (jSONObjectC == null || Y.e0(string2)) {
                        throw new C1512z("No access token found from result");
                    }
                    values.putString("access_token", string2);
                    if (jSONObjectC.has("id_token")) {
                        values.putString("id_token", jSONObjectC.getString("id_token"));
                    }
                    return values;
                } catch (JSONException e10) {
                    throw new C1512z("Fail to process code exchange response: " + e10.getMessage());
                }
            }
        }
        throw new C1512z("Failed to create code exchange request");
    }

    public void D(JSONObject param) {
        kotlin.jvm.internal.q.g(param, "param");
    }

    public final void E(C0767v c0767v) {
        kotlin.jvm.internal.q.g(c0767v, "<set-?>");
        this.f2335b = c0767v;
    }

    public boolean F() {
        return false;
    }

    public abstract int G(C0767v.e eVar);

    protected void d(String str, Object obj) {
        if (this.f2334a == null) {
            this.f2334a = new HashMap();
        }
        Map map = this.f2334a;
        if (map != null) {
        }
    }

    protected String o(String authId) {
        kotlin.jvm.internal.q.g(authId, "authId");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("0_auth_logger_id", authId);
            jSONObject.put("3_method", x());
            D(jSONObject);
        } catch (JSONException e10) {
            Log.w("LoginMethodHandler", "Error creating client state json: " + e10.getMessage());
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.q.f(string, "param.toString()");
        return string;
    }

    public final C0767v v() {
        C0767v c0767v = this.f2335b;
        if (c0767v != null) {
            return c0767v;
        }
        kotlin.jvm.internal.q.v("loginClient");
        return null;
    }

    public final Map w() {
        return this.f2334a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.q.g(dest, "dest");
        Y.M0(dest, this.f2334a);
    }

    public abstract String x();

    protected String y() {
        return "fb" + com.facebook.M.n() + "://authorize/";
    }

    protected void z(String str) {
        String strN;
        C0767v.e eVarH = v().H();
        if (eVarH == null || (strN = eVarH.j()) == null) {
            strN = com.facebook.M.n();
        }
        V2.P p10 = new V2.P(v().B(), strN);
        Bundle bundle = new Bundle();
        bundle.putString("fb_web_login_e2e", str);
        bundle.putLong("fb_web_login_switchback_time", System.currentTimeMillis());
        bundle.putString("app_id", strN);
        p10.h("fb_dialogs_web_login_dialog_complete", null, bundle);
    }

    protected F(Parcel source) {
        kotlin.jvm.internal.q.g(source, "source");
        Map mapX0 = Y.x0(source);
        this.f2334a = mapX0 != null ? p306wb.L.z(mapX0) : null;
    }

    public void j() {
    }
}
