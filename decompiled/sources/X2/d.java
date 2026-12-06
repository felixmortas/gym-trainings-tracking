package X2;

import android.content.SharedPreferences;
import com.facebook.M;
import com.facebook.Q;
import com.facebook.W;
import com.facebook.X;
import com.facebook.Z;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p286v4.J;
import p286v4.Y;
import p293vb.AbstractC2327e;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f9351a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f9352b = d.class.getCanonicalName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f9353c;

    private d() {
    }

    public static final void b() {
        try {
            Q q10 = new Q(null, M.n() + "/cloudbridge_settings", null, X.GET, new Q.b() { // from class: X2.c
                @Override // com.facebook.Q.b
                public final void a(W w10) {
                    d.c(w10);
                }
            }, null, 32, null);
            J.a aVar = J.f36463e;
            Z z10 = Z.APP_EVENTS;
            String str = f9352b;
            q.e(str, "null cannot be cast to non-null type kotlin.String");
            aVar.c(z10, str, " \n\nCreating Graph Request: \n=============\n%s\n\n ", q10);
            q10.l();
        } catch (JSONException e10) {
            J.a aVar2 = J.f36463e;
            Z z11 = Z.APP_EVENTS;
            String str2 = f9352b;
            q.e(str2, "null cannot be cast to non-null type kotlin.String");
            aVar2.c(z11, str2, " \n\nGraph Request Exception: \n=============\n%s\n\n ", AbstractC2327e.b(e10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(W response) {
        q.g(response, "response");
        f9351a.d(response);
    }

    public static final Map e() {
        if (A4.a.c(d.class)) {
            return null;
        }
        try {
            SharedPreferences sharedPreferences = M.m().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
            if (sharedPreferences == null) {
                return null;
            }
            o oVar = o.DATASETID;
            String string = sharedPreferences.getString(oVar.b(), null);
            o oVar2 = o.URL;
            String string2 = sharedPreferences.getString(oVar2.b(), null);
            o oVar3 = o.ACCESSKEY;
            String string3 = sharedPreferences.getString(oVar3.b(), null);
            if (string != null && !Rb.m.b0(string) && string2 != null && !Rb.m.b0(string2) && string3 != null && !Rb.m.b0(string3)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(oVar2.b(), string2);
                linkedHashMap.put(oVar.b(), string);
                linkedHashMap.put(oVar3.b(), string3);
                return linkedHashMap;
            }
            return null;
        } catch (Throwable th) {
            A4.a.b(th, d.class);
            return null;
        }
    }

    public final void d(W response) {
        Object obj;
        boolean zBooleanValue;
        q.g(response, "response");
        if (response.b() != null) {
            J.a aVar = J.f36463e;
            Z z10 = Z.APP_EVENTS;
            String str = f9352b;
            q.e(str, "null cannot be cast to non-null type kotlin.String");
            aVar.c(z10, str, " \n\nGraph Response Error: \n================\nResponse Error: %s\nResponse Error Exception: %s\n\n ", response.b().toString(), String.valueOf(response.b().z()));
            Map mapE = e();
            if (mapE != null) {
                URL url = new URL(String.valueOf(mapE.get(o.URL.b())));
                g.d(String.valueOf(mapE.get(o.DATASETID.b())), url.getProtocol() + "://" + url.getHost(), String.valueOf(mapE.get(o.ACCESSKEY.b())));
                f9353c = true;
                return;
            }
            return;
        }
        J.a aVar2 = J.f36463e;
        Z z11 = Z.APP_EVENTS;
        String TAG = f9352b;
        q.e(TAG, "null cannot be cast to non-null type kotlin.String");
        aVar2.c(z11, TAG, " \n\nGraph Response Received: \n================\n%s\n\n ", response);
        JSONObject jSONObjectC = response.c();
        if (jSONObjectC != null) {
            try {
                obj = jSONObjectC.get("data");
            } catch (NullPointerException e10) {
                J.a aVar3 = J.f36463e;
                Z z12 = Z.APP_EVENTS;
                String TAG2 = f9352b;
                q.f(TAG2, "TAG");
                aVar3.c(z12, TAG2, "CloudBridge Settings API response is not a valid json: \n%s ", AbstractC2327e.b(e10));
                return;
            } catch (JSONException e11) {
                J.a aVar4 = J.f36463e;
                Z z13 = Z.APP_EVENTS;
                String TAG3 = f9352b;
                q.f(TAG3, "TAG");
                aVar4.c(z13, TAG3, "CloudBridge Settings API response is not a valid json: \n%s ", AbstractC2327e.b(e11));
                return;
            }
        } else {
            obj = null;
        }
        q.e(obj, "null cannot be cast to non-null type org.json.JSONArray");
        Map mapO = Y.o(new JSONObject((String) AbstractC2399p.e0(Y.n((JSONArray) obj))));
        String str2 = (String) mapO.get(o.URL.b());
        String str3 = (String) mapO.get(o.DATASETID.b());
        String str4 = (String) mapO.get(o.ACCESSKEY.b());
        if (str2 == null || str3 == null || str4 == null) {
            q.f(TAG, "TAG");
            aVar2.b(z11, TAG, "CloudBridge Settings API response doesn't have valid data");
            return;
        }
        try {
            g.d(str3, str2, str4);
            g(mapO);
            o oVar = o.ENABLED;
            if (mapO.get(oVar.b()) != null) {
                Object obj2 = mapO.get(oVar.b());
                q.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                zBooleanValue = ((Boolean) obj2).booleanValue();
            } else {
                zBooleanValue = false;
            }
            f9353c = zBooleanValue;
        } catch (MalformedURLException e12) {
            J.a aVar5 = J.f36463e;
            Z z14 = Z.APP_EVENTS;
            String TAG4 = f9352b;
            q.f(TAG4, "TAG");
            aVar5.c(z14, TAG4, "CloudBridge Settings API response doesn't have valid url\n %s ", AbstractC2327e.b(e12));
        }
    }

    public final boolean f() {
        return f9353c;
    }

    public final void g(Map map) {
        SharedPreferences sharedPreferences = M.m().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
        if (sharedPreferences == null) {
            return;
        }
        if (map == null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.clear();
            editorEdit.apply();
            return;
        }
        o oVar = o.DATASETID;
        Object obj = map.get(oVar.b());
        o oVar2 = o.URL;
        Object obj2 = map.get(oVar2.b());
        o oVar3 = o.ACCESSKEY;
        Object obj3 = map.get(oVar3.b());
        if (obj == null || obj2 == null || obj3 == null) {
            return;
        }
        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
        editorEdit2.putString(oVar.b(), obj.toString());
        editorEdit2.putString(oVar2.b(), obj2.toString());
        editorEdit2.putString(oVar3.b(), obj3.toString());
        editorEdit2.apply();
        J.f36463e.c(Z.APP_EVENTS, f9352b.toString(), " \n\nSaving Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", obj, obj2, obj3);
    }
}
