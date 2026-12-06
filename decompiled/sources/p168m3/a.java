package p168m3;

import V2.C1012p;
import V2.C1015t;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.C1512z;
import com.facebook.M;
import com.facebook.Q;
import io.sentry.protocol.Request;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p286v4.C2299b;
import p286v4.C2315s;
import p286v4.Y;
import p286v4.Z;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f32224g = "m3.a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f32225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Uri f32226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JSONObject f32227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Bundle f32228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f32229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private JSONObject f32230f;

    /* JADX INFO: renamed from: m3.a$a, reason: collision with other inner class name */
    class RunnableC0587a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f32231a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f32232b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f32233c;

        RunnableC0587a(Context context, String str, b bVar) {
            this.f32231a = context;
            this.f32232b = str;
            this.f32233c = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (A4.a.c(this)) {
                return;
            }
            try {
                a.e(this.f32231a, this.f32232b, this.f32233c);
            } catch (Throwable th) {
                A4.a.b(th, this);
            }
        }
    }

    public interface b {
        void a(a aVar);
    }

    private a() {
    }

    private static a b(String str) {
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("version");
            if (jSONObject.getJSONObject("bridge_args").getString(Request.JsonKeys.METHOD).equals("applink") && string.equals("2")) {
                a aVar = new a();
                JSONObject jSONObject2 = jSONObject.getJSONObject("method_args");
                aVar.f32227c = jSONObject2;
                if (jSONObject2.has("ref")) {
                    aVar.f32225a = aVar.f32227c.getString("ref");
                } else if (aVar.f32227c.has("referer_data")) {
                    JSONObject jSONObject3 = aVar.f32227c.getJSONObject("referer_data");
                    if (jSONObject3.has("fb_ref")) {
                        aVar.f32225a = jSONObject3.getString("fb_ref");
                    }
                }
                if (aVar.f32227c.has("target_url")) {
                    Uri uri = Uri.parse(aVar.f32227c.getString("target_url"));
                    aVar.f32226b = uri;
                    aVar.f32230f = f(uri);
                }
                if (aVar.f32227c.has("extras")) {
                    JSONObject jSONObject4 = aVar.f32227c.getJSONObject("extras");
                    if (jSONObject4.has("deeplink_context")) {
                        JSONObject jSONObject5 = jSONObject4.getJSONObject("deeplink_context");
                        if (jSONObject5.has("promo_code")) {
                            aVar.f32229e = jSONObject5.getString("promo_code");
                        }
                    }
                }
                aVar.f32228d = h(aVar.f32227c);
                return aVar;
            }
        } catch (C1512z e10) {
            Y.m0(f32224g, "Unable to parse AppLink JSON", e10);
        } catch (JSONException e11) {
            Y.m0(f32224g, "Unable to parse AppLink JSON", e11);
        }
        return null;
    }

    public static void c(Context context, String str, b bVar) {
        Z.m(context, "context");
        Z.m(bVar, "completionHandler");
        if (str == null) {
            str = Y.K(context);
        }
        Z.m(str, "applicationId");
        M.u().execute(new RunnableC0587a(context.getApplicationContext(), str, bVar));
    }

    public static void d(Context context, b bVar) {
        c(context, null, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a5 A[Catch: JSONException -> 0x00b0, Exception -> 0x00d2, TRY_ENTER, TryCatch #4 {JSONException -> 0x00b0, blocks: (B:27:0x009f, B:30:0x00a5, B:31:0x00a8, B:33:0x00ac), top: B:61:0x009f, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ac A[Catch: JSONException -> 0x00b0, Exception -> 0x00d2, TRY_LEAVE, TryCatch #4 {JSONException -> 0x00b0, blocks: (B:27:0x009f, B:30:0x00a5, B:31:0x00a8, B:33:0x00ac), top: B:61:0x009f, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bf A[Catch: JSONException -> 0x00ca, Exception -> 0x00d2, TRY_ENTER, TryCatch #1 {JSONException -> 0x00ca, blocks: (B:37:0x00b9, B:40:0x00bf, B:41:0x00c2, B:43:0x00c6), top: B:55:0x00b9, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c6 A[Catch: JSONException -> 0x00ca, Exception -> 0x00d2, TRY_LEAVE, TryCatch #1 {JSONException -> 0x00ca, blocks: (B:37:0x00b9, B:40:0x00bf, B:41:0x00c2, B:43:0x00c6), top: B:55:0x00b9, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x009f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void e(Context context, String str, b bVar) {
        JSONObject jSONObject;
        Bundle bundle;
        JSONObject jSONObject2;
        Bundle bundle2;
        String strO;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("event", "DEFERRED_APP_LINK");
            Y.G0(jSONObject3, C2299b.k(context), C1012p.c(context), M.B(context), context);
            Y.H0(jSONObject3, M.m());
            jSONObject3.put("application_package_name", context.getPackageName());
            if (C2315s.g(C2315s.b.ReferrerForDeepLink) && (strO = C1015t.o()) != null) {
                jSONObject3.put("install_referrer", strO);
            }
            String str2 = String.format("%s/activities", str);
            a aVarB = null;
            try {
                JSONObject jSONObjectC = Q.B(null, str2, jSONObject3, null).k().c();
                if (jSONObjectC != null) {
                    String strOptString = jSONObjectC.optString("applink_args");
                    long jOptLong = jSONObjectC.optLong("click_time", -1L);
                    String strOptString2 = jSONObjectC.optString("applink_class");
                    String strOptString3 = jSONObjectC.optString("applink_url");
                    if (!TextUtils.isEmpty(strOptString) && (aVarB = b(strOptString)) != null) {
                        if (jOptLong != -1) {
                            try {
                                JSONObject jSONObject4 = aVarB.f32227c;
                                if (jSONObject4 != null) {
                                    jSONObject4.put("com.facebook.platform.APPLINK_TAP_TIME_UTC", jOptLong);
                                }
                                Bundle bundle3 = aVarB.f32228d;
                                if (bundle3 != null) {
                                    bundle3.putString("com.facebook.platform.APPLINK_TAP_TIME_UTC", Long.toString(jOptLong));
                                    if (strOptString2 != null) {
                                        try {
                                            jSONObject = aVarB.f32227c;
                                            if (jSONObject != null) {
                                                jSONObject.put("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                            }
                                            bundle = aVarB.f32228d;
                                            if (bundle != null) {
                                                bundle.putString("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                                if (strOptString3 != null) {
                                                    try {
                                                        jSONObject2 = aVarB.f32227c;
                                                        if (jSONObject2 != null) {
                                                            jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                        }
                                                        bundle2 = aVarB.f32228d;
                                                        if (bundle2 != null) {
                                                            bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                        }
                                                    } catch (JSONException unused) {
                                                        Y.l0(f32224g, "Unable to put app link URL in AppLinkData.arguments");
                                                    }
                                                }
                                            } else if (strOptString3 != null) {
                                                jSONObject2 = aVarB.f32227c;
                                                if (jSONObject2 != null) {
                                                    jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                }
                                                bundle2 = aVarB.f32228d;
                                                if (bundle2 != null) {
                                                    bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                                }
                                            }
                                        } catch (JSONException unused2) {
                                            Y.l0(f32224g, "Unable to put app link class name in AppLinkData.arguments");
                                        }
                                    } else if (strOptString3 != null) {
                                        jSONObject2 = aVarB.f32227c;
                                        if (jSONObject2 != null) {
                                            jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                        }
                                        bundle2 = aVarB.f32228d;
                                        if (bundle2 != null) {
                                            bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                        }
                                    }
                                } else if (strOptString2 != null) {
                                    jSONObject = aVarB.f32227c;
                                    if (jSONObject != null) {
                                        jSONObject.put("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                    }
                                    bundle = aVarB.f32228d;
                                    if (bundle != null) {
                                        bundle.putString("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                        if (strOptString3 != null) {
                                            jSONObject2 = aVarB.f32227c;
                                            if (jSONObject2 != null) {
                                                jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                            }
                                            bundle2 = aVarB.f32228d;
                                            if (bundle2 != null) {
                                                bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                            }
                                        }
                                    } else if (strOptString3 != null) {
                                        jSONObject2 = aVarB.f32227c;
                                        if (jSONObject2 != null) {
                                            jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                        }
                                        bundle2 = aVarB.f32228d;
                                        if (bundle2 != null) {
                                            bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                        }
                                    }
                                } else if (strOptString3 != null) {
                                    jSONObject2 = aVarB.f32227c;
                                    if (jSONObject2 != null) {
                                        jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                    }
                                    bundle2 = aVarB.f32228d;
                                    if (bundle2 != null) {
                                        bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                    }
                                }
                            } catch (JSONException unused3) {
                                Y.l0(f32224g, "Unable to put tap time in AppLinkData.arguments");
                            }
                        } else if (strOptString2 != null) {
                            jSONObject = aVarB.f32227c;
                            if (jSONObject != null) {
                                jSONObject.put("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                            }
                            bundle = aVarB.f32228d;
                            if (bundle != null) {
                                bundle.putString("com.facebook.platform.APPLINK_NATIVE_CLASS", strOptString2);
                                if (strOptString3 != null) {
                                    jSONObject2 = aVarB.f32227c;
                                    if (jSONObject2 != null) {
                                        jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                    }
                                    bundle2 = aVarB.f32228d;
                                    if (bundle2 != null) {
                                        bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                    }
                                }
                            } else if (strOptString3 != null) {
                                jSONObject2 = aVarB.f32227c;
                                if (jSONObject2 != null) {
                                    jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                }
                                bundle2 = aVarB.f32228d;
                                if (bundle2 != null) {
                                    bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                                }
                            }
                        } else if (strOptString3 != null) {
                            jSONObject2 = aVarB.f32227c;
                            if (jSONObject2 != null) {
                                jSONObject2.put("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                            }
                            bundle2 = aVarB.f32228d;
                            if (bundle2 != null) {
                                bundle2.putString("com.facebook.platform.APPLINK_NATIVE_URL", strOptString3);
                            }
                        }
                    }
                }
            } catch (Exception unused4) {
                Y.l0(f32224g, "Unable to fetch deferred applink from server");
            }
            bVar.a(aVarB);
        } catch (JSONException e10) {
            throw new C1512z("An error occurred while preparing deferred app link", e10);
        }
    }

    private static JSONObject f(Uri uri) {
        if (A4.a.c(a.class) || uri == null) {
            return null;
        }
        try {
            String queryParameter = uri.getQueryParameter("al_applink_data");
            if (queryParameter == null) {
                return null;
            }
            try {
                return new JSONObject(queryParameter);
            } catch (JSONException unused) {
                return null;
            }
        } catch (Throwable th) {
            A4.a.b(th, a.class);
            return null;
        }
    }

    private static Bundle h(JSONObject jSONObject) throws JSONException {
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof JSONObject) {
                bundle.putBundle(next, h((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                int i10 = 0;
                if (jSONArray.length() == 0) {
                    bundle.putStringArray(next, new String[0]);
                } else {
                    Object obj2 = jSONArray.get(0);
                    if (obj2 instanceof JSONObject) {
                        Bundle[] bundleArr = new Bundle[jSONArray.length()];
                        while (i10 < jSONArray.length()) {
                            bundleArr[i10] = h(jSONArray.getJSONObject(i10));
                            i10++;
                        }
                        bundle.putParcelableArray(next, bundleArr);
                    } else {
                        if (obj2 instanceof JSONArray) {
                            throw new C1512z("Nested arrays are not supported.");
                        }
                        String[] strArr = new String[jSONArray.length()];
                        while (i10 < jSONArray.length()) {
                            strArr[i10] = jSONArray.get(i10).toString();
                            i10++;
                        }
                        bundle.putStringArray(next, strArr);
                    }
                }
            } else {
                bundle.putString(next, obj.toString());
            }
        }
        return bundle;
    }

    public Uri g() {
        return this.f32226b;
    }
}
