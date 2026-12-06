package p286v4;

import Gb.c;
import Rb.C0867d;
import Rb.m;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Parcel;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.autofill.AutofillManager;
import android.webkit.CookieManager;
import com.amazon.a.a.o.b.f;
import com.facebook.C1378a;
import com.facebook.C1512z;
import com.facebook.M;
import com.facebook.Q;
import com.facebook.W;
import com.facebook.X;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import p102h3.j;
import p293vb.H;

/* JADX INFO: loaded from: classes.dex */
public final class Y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile int f36516b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile Locale f36524j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y f36515a = new Y();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile long f36517c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile long f36518d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile long f36519e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile String f36520f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile String f36521g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile String f36522h = "NoCarrier";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile String f36523i = "";

    public interface a {
        void a(JSONObject jSONObject);

        void b(C1512z c1512z);
    }

    private Y() {
    }

    public static final long A(Uri contentUri) {
        q.g(contentUri, "contentUri");
        Cursor cursorQuery = null;
        try {
            cursorQuery = M.m().getContentResolver().query(contentUri, null, null, null, null);
            if (cursorQuery == null) {
                return 0L;
            }
            int columnIndex = cursorQuery.getColumnIndex("_size");
            cursorQuery.moveToFirst();
            long j10 = cursorQuery.getLong(columnIndex);
            cursorQuery.close();
            return j10;
        } catch (Throwable th) {
            if (cursorQuery == null) {
                throw th;
            }
            cursorQuery.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A0(File file, String str) {
        return Pattern.matches("cpu[0-9]+", str);
    }

    public static final Locale B() {
        Locale localeO = O();
        if (localeO != null) {
            return localeO;
        }
        Locale locale = Locale.getDefault();
        q.f(locale, "getDefault()");
        return locale;
    }

    private final void B0(Context context) {
        if (q.b(f36522h, "NoCarrier")) {
            try {
                Object systemService = context.getSystemService("phone");
                q.e(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                String networkOperatorName = ((TelephonyManager) systemService).getNetworkOperatorName();
                q.f(networkOperatorName, "telephonyManager.networkOperatorName");
                f36522h = networkOperatorName;
            } catch (Exception e10) {
                m0("FacebookSDK", "Failed to refresh carrier name", e10);
            }
        }
    }

    private final String C() {
        C1378a c1378aE = C1378a.f19351l.e();
        return (c1378aE == null || c1378aE.A() == null) ? "facebook" : c1378aE.A();
    }

    private final void C0(Context context) {
        if (f36517c == -1 || System.currentTimeMillis() - f36517c >= 1800000) {
            f36517c = System.currentTimeMillis();
            D0();
            B0(context);
            E0();
            y0();
        }
    }

    public static final JSONObject D() {
        if (A4.a.c(Y.class)) {
            return null;
        }
        try {
            String string = M.m().getSharedPreferences("com.facebook.sdk.DataProcessingOptions", 0).getString("data_processing_options", null);
            if (string != null) {
                try {
                    return new JSONObject(string);
                } catch (JSONException e10) {
                    m0("FacebookSDK", "Failed to parse data processing options", e10);
                }
            }
            return null;
        } catch (Throwable th) {
            A4.a.b(th, Y.class);
            return null;
        }
    }

    private final void D0() {
        try {
            TimeZone timeZone = TimeZone.getDefault();
            String displayName = timeZone.getDisplayName(timeZone.inDaylightTime(new Date()), 0);
            q.f(displayName, "tz.getDisplayName(tz.inD…(Date()), TimeZone.SHORT)");
            f36520f = displayName;
            String id = timeZone.getID();
            q.f(id, "tz.id");
            f36521g = id;
        } catch (AssertionError unused) {
        } catch (Exception e10) {
            m0("FacebookSDK", "Failed to refresh timezone", e10);
        }
    }

    private final void E0() {
        try {
            if (s()) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                f36518d = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
            }
            f36518d = l(f36518d);
        } catch (Exception unused) {
        }
    }

    public static final String F(String str) {
        String strV = M.v();
        if (str != null) {
            if (q.b(str, "gaming")) {
                return m.E(strV, "facebook.com", "fb.gg", false, 4, null);
            }
            if (q.b(str, "instagram")) {
                return m.E(strV, "facebook.com", "instagram.com", false, 4, null);
            }
        }
        return strV;
    }

    public static final void F0(Runnable runnable) {
        try {
            M.u().execute(runnable);
        } catch (Exception unused) {
        }
    }

    private final Q G(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("fields", N(C()));
        bundle.putString("access_token", str);
        Q qY = Q.f19280n.y(null, null);
        qY.J(bundle);
        qY.I(X.GET);
        return qY;
    }

    public static final void G0(JSONObject params, C2299b c2299b, String str, boolean z10, Context context) throws JSONException {
        q.g(params, "params");
        q.g(context, "context");
        C2315s.b bVar = C2315s.b.ServiceUpdateCompliance;
        if (!C2315s.g(bVar)) {
            params.put("anon_id", str);
        }
        params.put("application_tracking_enabled", !z10);
        params.put("advertiser_id_collection_enabled", M.l());
        Boolean boolK = M.k();
        if (boolK != null) {
            params.put("add_to_messaging_customer_base_for_whatsapp", boolK.booleanValue() ? "1" : "0");
        }
        if (c2299b != null) {
            if (C2315s.g(bVar)) {
                f36515a.c(params, c2299b, str, context);
            }
            if (c2299b.j() != null) {
                if (C2315s.g(bVar)) {
                    f36515a.d(params, c2299b, context);
                } else {
                    params.put("attribution", c2299b.j());
                }
            }
            if (c2299b.h() != null) {
                params.put("advertiser_id", c2299b.h());
                params.put("advertiser_tracking_enabled", !c2299b.l());
            }
            if (!c2299b.l()) {
                String strC = V2.Y.c();
                if (strC.length() != 0) {
                    params.put("ud", strC);
                }
            }
            if (c2299b.i() != null) {
                params.put("installer_package", c2299b.i());
            }
        }
        j.a aVar = j.f29337b;
        j jVarA = aVar.a();
        Object objE = jVarA != null ? jVarA.e("campaign_ids") : null;
        if (objE != null) {
            params.put("campaign_ids", objE);
        }
        j jVarA2 = aVar.a();
        Object objE2 = jVarA2 != null ? jVarA2.e("click_id") : null;
        if (objE2 != null) {
            params.put("click_id", objE2);
        }
    }

    public static final void H(final String accessToken, final a callback) {
        q.g(accessToken, "accessToken");
        q.g(callback, "callback");
        JSONObject jSONObjectA = O.a(accessToken);
        if (jSONObjectA != null) {
            callback.a(jSONObjectA);
            return;
        }
        Q.b bVar = new Q.b() { // from class: v4.X
            @Override // com.facebook.Q.b
            public final void a(W w10) {
                Y.I(callback, accessToken, w10);
            }
        };
        Q qG = f36515a.G(accessToken);
        qG.E(bVar);
        qG.l();
    }

    public static final void H0(JSONObject params, Context appContext) throws JSONException {
        Locale locale;
        int i10;
        q.g(params, "params");
        q.g(appContext, "appContext");
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("a2");
        f36515a.C0(appContext);
        String packageName = appContext.getPackageName();
        int i11 = 0;
        int i12 = -1;
        try {
            PackageInfo packageInfo = appContext.getPackageManager().getPackageInfo(packageName, 0);
            if (packageInfo == null) {
                return;
            }
            i12 = packageInfo.versionCode;
            f36523i = packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        jSONArray.put(packageName);
        jSONArray.put(i12);
        jSONArray.put(f36523i);
        jSONArray.put(Build.VERSION.RELEASE);
        jSONArray.put(Build.MODEL);
        try {
            locale = appContext.getResources().getConfiguration().getLocales().get(0);
        } catch (Exception unused2) {
            locale = Locale.getDefault();
        }
        f36524j = locale;
        StringBuilder sb2 = new StringBuilder();
        Locale locale2 = f36524j;
        String language = locale2 != null ? locale2.getLanguage() : null;
        if (language == null) {
            language = "";
        }
        sb2.append(language);
        sb2.append('_');
        Locale locale3 = f36524j;
        String country = locale3 != null ? locale3.getCountry() : null;
        sb2.append(country != null ? country : "");
        jSONArray.put(sb2.toString());
        jSONArray.put(f36520f);
        jSONArray.put(f36522h);
        double d10 = 0.0d;
        try {
            Object systemService = appContext.getSystemService("display");
            DisplayManager displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
            Display display = displayManager != null ? displayManager.getDisplay(0) : null;
            if (display != null) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                display.getMetrics(displayMetrics);
                int i13 = displayMetrics.widthPixels;
                try {
                    i11 = displayMetrics.heightPixels;
                    d10 = displayMetrics.density;
                } catch (Exception unused3) {
                }
                i10 = i11;
                i11 = i13;
            } else {
                i10 = 0;
            }
        } catch (Exception unused4) {
        }
        jSONArray.put(i11);
        jSONArray.put(i10);
        jSONArray.put(new DecimalFormat("#.##").format(d10));
        jSONArray.put(f36515a.z0());
        jSONArray.put(f36518d);
        jSONArray.put(f36519e);
        jSONArray.put(f36521g);
        params.put("extinfo", jSONArray.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(a callback, String accessToken, W response) {
        q.g(callback, "$callback");
        q.g(accessToken, "$accessToken");
        q.g(response, "response");
        if (response.b() != null) {
            callback.b(response.b().z());
            return;
        }
        JSONObject jSONObjectD = response.d();
        if (jSONObjectD == null) {
            throw new IllegalStateException("Required value was null.");
        }
        O.b(accessToken, jSONObjectD);
        callback.a(response.d());
    }

    public static final String I0(byte[] bytes) {
        q.g(bytes, "bytes");
        return f36515a.U("SHA-1", bytes);
    }

    public static final String J0(String str) {
        if (str == null) {
            return null;
        }
        return f36515a.T("SHA-256", str);
    }

    public static final String K(Context context) {
        Z.m(context, "context");
        return M.n();
    }

    public static final boolean K0(String str, String str2) {
        boolean z10 = str == null || str.length() == 0;
        boolean z11 = str2 == null || str2.length() == 0;
        if (z10 && z11) {
            return true;
        }
        if (z10 || z11) {
            return false;
        }
        return q.b(str, str2);
    }

    public static final Method L(Class clazz, String methodName, Class... parameterTypes) {
        q.g(clazz, "clazz");
        q.g(methodName, "methodName");
        q.g(parameterTypes, "parameterTypes");
        try {
            return clazz.getMethod(methodName, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public static final void L0(Parcel parcel, Map map) {
        q.g(parcel, "parcel");
        if (map == null) {
            parcel.writeInt(-1);
            return;
        }
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            parcel.writeString(str);
            parcel.writeString(str2);
        }
    }

    public static final Method M(String className, String methodName, Class... parameterTypes) {
        q.g(className, "className");
        q.g(methodName, "methodName");
        q.g(parameterTypes, "parameterTypes");
        try {
            Class<?> clazz = Class.forName(className);
            q.f(clazz, "clazz");
            return L(clazz, methodName, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static final void M0(Parcel parcel, Map map) {
        q.g(parcel, "parcel");
        if (map == null) {
            parcel.writeInt(-1);
            return;
        }
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            parcel.writeString(str);
            parcel.writeString(str2);
        }
    }

    private final String N(String str) {
        return q.b(str, "instagram") ? "id,name,profile_picture" : "id,name,first_name,middle_name,last_name";
    }

    public static final Locale O() {
        try {
            return M.m().getResources().getConfiguration().locale;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final Object P(JSONObject jsonObject, String str, String str2) throws JSONException {
        q.g(jsonObject, "jsonObject");
        Object objOpt = jsonObject.opt(str);
        if (objOpt != null && (objOpt instanceof String)) {
            objOpt = new JSONTokener((String) objOpt).nextValue();
        }
        if (objOpt == null || (objOpt instanceof JSONObject) || (objOpt instanceof JSONArray)) {
            return objOpt;
        }
        if (str2 == null) {
            throw new C1512z("Got an unexpected non-JSON object.");
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt(str2, objOpt);
        return jSONObject;
    }

    public static final String Q(Uri uri) {
        if (uri != null) {
            return uri.toString();
        }
        return null;
    }

    private final String S(MessageDigest messageDigest, byte[] bArr) {
        messageDigest.update(bArr);
        byte[] digest = messageDigest.digest();
        StringBuilder sb2 = new StringBuilder();
        q.f(digest, "digest");
        for (byte b10 : digest) {
            sb2.append(Integer.toHexString((b10 >> 4) & 15));
            sb2.append(Integer.toHexString(b10 & 15));
        }
        String string = sb2.toString();
        q.f(string, "builder.toString()");
        return string;
    }

    private final String T(String str, String str2) {
        byte[] bytes = str2.getBytes(C0867d.f6524b);
        q.f(bytes, "this as java.lang.String).getBytes(charset)");
        return U(str, bytes);
    }

    private final String U(String str, byte[] bArr) {
        try {
            MessageDigest hash = MessageDigest.getInstance(str);
            q.f(hash, "hash");
            return S(hash, bArr);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static final Object V(Object obj, Method method, Object... args) {
        q.g(method, "method");
        q.g(args, "args");
        try {
            return method.invoke(obj, Arrays.copyOf(args, args.length));
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static final boolean W() {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            N n10 = N.f30998a;
            String str = String.format("fb%s://applinks", Arrays.copyOf(new Object[]{M.n()}, 1));
            q.f(str, "format(format, *args)");
            intent.setData(Uri.parse(str));
            Context contextM = M.m();
            PackageManager packageManager = contextM.getPackageManager();
            String packageName = contextM.getPackageName();
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            q.f(listQueryIntentActivities, "packageManager.queryInte…nager.MATCH_DEFAULT_ONLY)");
            Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
            while (it.hasNext()) {
                if (q.b(packageName, it.next().activityInfo.packageName)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final boolean X(Context context) {
        AutofillManager autofillManagerA;
        q.g(context, "context");
        return Build.VERSION.SDK_INT >= 26 && (autofillManagerA = T.a(context.getSystemService(S.a()))) != null && autofillManagerA.isAutofillSupported() && autofillManagerA.isEnabled();
    }

    public static final boolean Y(Context context) {
        q.g(context, "context");
        if (Build.VERSION.SDK_INT >= 27) {
            return context.getPackageManager().hasSystemFeature("android.hardware.type.pc");
        }
        String DEVICE = Build.DEVICE;
        if (DEVICE == null) {
            return false;
        }
        q.f(DEVICE, "DEVICE");
        return new Rb.j(".+_cheets|cheets_.+").d(DEVICE);
    }

    public static final boolean Z(Uri uri) {
        return uri != null && m.x("content", uri.getScheme(), true);
    }

    public static final boolean a0(C1378a c1378a) {
        return c1378a != null && q.b(c1378a, C1378a.f19351l.e());
    }

    public static final boolean b0() {
        if (A4.a.c(Y.class)) {
            return false;
        }
        try {
            JSONObject jSONObjectD = D();
            if (jSONObjectD == null) {
                return false;
            }
            try {
                JSONArray jSONArray = jSONObjectD.getJSONArray("data_processing_options");
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    String string = jSONArray.getString(i10);
                    q.f(string, "options.getString(i)");
                    String lowerCase = string.toLowerCase();
                    q.f(lowerCase, "this as java.lang.String).toLowerCase()");
                    if (q.b(lowerCase, "ldu")) {
                        return true;
                    }
                }
            } catch (Exception e10) {
                m0("FacebookSDK", "Failed to check data processing restriction", e10);
            }
            return false;
        } catch (Throwable th) {
            A4.a.b(th, Y.class);
            return false;
        }
    }

    private final void c(JSONObject jSONObject, C2299b c2299b, String str, Context context) throws JSONException {
        if (Build.VERSION.SDK_INT < 31 || !d0(context)) {
            jSONObject.put("anon_id", str);
        } else {
            if (c2299b.l()) {
                return;
            }
            jSONObject.put("anon_id", str);
        }
    }

    public static final boolean c0(Uri uri) {
        return uri != null && m.x("file", uri.getScheme(), true);
    }

    private final void d(JSONObject jSONObject, C2299b c2299b, Context context) throws JSONException {
        if (Build.VERSION.SDK_INT < 31 || !d0(context)) {
            jSONObject.put("attribution", c2299b.j());
        } else {
            if (c2299b.l()) {
                return;
            }
            jSONObject.put("attribution", c2299b.j());
        }
    }

    private final boolean d0(Context context) {
        Method methodM = M("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
        if (methodM == null) {
            return false;
        }
        Object objV = V(null, methodM, context);
        return (objV instanceof Integer) && q.b(objV, 0);
    }

    public static final boolean e(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return q.b(obj, obj2);
    }

    public static final boolean e0(String str) {
        return str == null || str.length() == 0;
    }

    public static final JSONObject f(String accessToken) {
        q.g(accessToken, "accessToken");
        JSONObject jSONObjectA = O.a(accessToken);
        if (jSONObjectA != null) {
            return jSONObjectA;
        }
        W wK = f36515a.G(accessToken).k();
        if (wK.b() != null) {
            return null;
        }
        return wK.d();
    }

    public static final boolean f0(Collection collection) {
        return collection == null || collection.isEmpty();
    }

    public static final Uri g(String str, String str2, Bundle bundle) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("https");
        builder.authority(str);
        builder.path(str2);
        if (bundle != null) {
            for (String str3 : bundle.keySet()) {
                Object obj = bundle.get(str3);
                if (obj instanceof String) {
                    builder.appendQueryParameter(str3, (String) obj);
                }
            }
        }
        Uri uriBuild = builder.build();
        q.f(uriBuild, "builder.build()");
        return uriBuild;
    }

    public static final boolean g0(Uri uri) {
        if (uri != null) {
            return m.x("http", uri.getScheme(), true) || m.x("https", uri.getScheme(), true) || m.x("fbstaging", uri.getScheme(), true);
        }
        return false;
    }

    private final void h(Context context, String str) {
        CookieManager cookieManager = CookieManager.getInstance();
        String cookie = cookieManager.getCookie(str);
        if (cookie == null) {
            return;
        }
        for (String str2 : (String[]) m.z0(cookie, new String[]{";"}, false, 0, 6, null).toArray(new String[0])) {
            String[] strArr = (String[]) m.z0(str2, new String[]{f.f17905b}, false, 0, 6, null).toArray(new String[0]);
            if (strArr.length > 0) {
                StringBuilder sb2 = new StringBuilder();
                String str3 = strArr[0];
                int length = str3.length() - 1;
                int i10 = 0;
                boolean z10 = false;
                while (i10 <= length) {
                    boolean z11 = q.i(str3.charAt(!z10 ? i10 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z11) {
                        i10++;
                    } else {
                        z10 = true;
                    }
                }
                sb2.append(str3.subSequence(i10, length + 1).toString());
                sb2.append("=;expires=Sat, 1 Jan 2000 00:00:01 UTC;");
                cookieManager.setCookie(str, sb2.toString());
            }
        }
        cookieManager.flush();
    }

    public static final Set h0(JSONArray jsonArray) throws JSONException {
        q.g(jsonArray, "jsonArray");
        HashSet hashSet = new HashSet();
        int length = jsonArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            String string = jsonArray.getString(i10);
            q.f(string, "jsonArray.getString(i)");
            hashSet.add(string);
        }
        return hashSet;
    }

    public static final void i(Context context) {
        q.g(context, "context");
        try {
            Y y10 = f36515a;
            y10.h(context, "facebook.com");
            y10.h(context, ".facebook.com");
            y10.h(context, "https://facebook.com");
            y10.h(context, "https://.facebook.com");
        } catch (Exception unused) {
        }
    }

    public static final List i0(JSONArray jsonArray) {
        q.g(jsonArray, "jsonArray");
        ArrayList arrayList = new ArrayList();
        int length = jsonArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            arrayList.add(jsonArray.getString(i10));
        }
        return arrayList;
    }

    public static final void j(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static final Map j0(String str) {
        q.g(str, "str");
        if (str.length() == 0) {
            return new HashMap();
        }
        try {
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                q.f(key, "key");
                String string = jSONObject.getString(key);
                q.f(string, "jsonObject.getString(key)");
                map.put(key, string);
            }
            return map;
        } catch (JSONException unused) {
            return new HashMap();
        }
    }

    public static final String k(String str, String str2) {
        return e0(str) ? str2 : str;
    }

    public static final void k0(String str, Exception exc) {
        if (!M.G() || str == null || exc == null) {
            return;
        }
        Log.d(str, exc.getClass().getSimpleName() + ": " + exc.getMessage());
    }

    private final long l(double d10) {
        return Math.round(d10 / 1.073741824E9d);
    }

    public static final void l0(String str, String str2) {
        if (!M.G() || str == null || str2 == null) {
            return;
        }
        Log.d(str, str2);
    }

    public static final HashSet m(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        HashSet hashSet = new HashSet();
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            String string = jSONArray.getString(i10);
            q.f(string, "jsonArray.getString(i)");
            hashSet.add(string);
        }
        return hashSet;
    }

    public static final void m0(String str, String str2, Throwable th) {
        if (!M.G() || e0(str)) {
            return;
        }
        Log.d(str, str2, th);
    }

    public static final List n(JSONArray jsonArray) {
        q.g(jsonArray, "jsonArray");
        try {
            ArrayList arrayList = new ArrayList();
            int length = jsonArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                String string = jsonArray.getString(i10);
                q.f(string, "jsonArray.getString(i)");
                arrayList.add(string);
            }
            return arrayList;
        } catch (JSONException unused) {
            return new ArrayList();
        }
    }

    public static final String n0(Map map) {
        q.g(map, "map");
        String string = "";
        if (map.isEmpty()) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), (String) entry.getValue());
            }
            string = jSONObject.toString();
        } catch (JSONException unused) {
        }
        q.f(string, "{\n      try {\n        va…\n        \"\"\n      }\n    }");
        return string;
    }

    public static final Map o(JSONObject jsonObject) {
        q.g(jsonObject, "jsonObject");
        HashMap map = new HashMap();
        JSONArray jSONArrayNames = jsonObject.names();
        if (jSONArrayNames != null) {
            int length = jSONArrayNames.length();
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    String string = jSONArrayNames.getString(i10);
                    q.f(string, "keys.getString(i)");
                    Object value = jsonObject.get(string);
                    if (value instanceof JSONObject) {
                        value = o((JSONObject) value);
                    }
                    q.f(value, "value");
                    map.put(string, value);
                } catch (JSONException e10) {
                    m0("FacebookSDK", "Failed to convert JSONObject to HashMap", e10);
                }
            }
        }
        return map;
    }

    public static final String o0(String key) {
        q.g(key, "key");
        return f36515a.T("MD5", key);
    }

    public static final Map p(JSONObject jsonObject) {
        q.g(jsonObject, "jsonObject");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jsonObject.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            String strOptString = jsonObject.optString(key);
            if (strOptString != null) {
                q.f(key, "key");
                map.put(key, strOptString);
            }
        }
        return map;
    }

    public static final boolean p0(Context context) {
        q.g(context, "context");
        return X(context);
    }

    public static final int q(InputStream inputStream, OutputStream outputStream) throws IOException {
        q.g(outputStream, "outputStream");
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            byte[] bArr = new byte[8192];
            int i10 = 0;
            while (true) {
                int i11 = bufferedInputStream.read(bArr);
                if (i11 == -1) {
                    H h10 = H.f36859a;
                    c.a(bufferedInputStream, null);
                    return i10;
                }
                outputStream.write(bArr, 0, i11);
                i10 += i11;
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                c.a(bufferedInputStream, th);
                throw th2;
            }
        }
    }

    public static final Bundle q0(String str) {
        Bundle bundle = new Bundle();
        if (!e0(str)) {
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            for (String str2 : (String[]) m.z0(str, new String[]{"&"}, false, 0, 6, null).toArray(new String[0])) {
                String[] strArr = (String[]) m.z0(str2, new String[]{f.f17905b}, false, 0, 6, null).toArray(new String[0]);
                try {
                    if (strArr.length == 2) {
                        bundle.putString(URLDecoder.decode(strArr[0], "UTF-8"), URLDecoder.decode(strArr[1], "UTF-8"));
                    } else if (strArr.length == 1) {
                        bundle.putString(URLDecoder.decode(strArr[0], "UTF-8"), "");
                    }
                } catch (UnsupportedEncodingException e10) {
                    k0("FacebookSDK", e10);
                }
            }
        }
        return bundle;
    }

    public static final void r(URLConnection uRLConnection) {
        if (uRLConnection == null || !(uRLConnection instanceof HttpURLConnection)) {
            return;
        }
        ((HttpURLConnection) uRLConnection).disconnect();
    }

    public static final void r0(Bundle b10, String str, List list) {
        q.g(b10, "b");
        if (list != null) {
            b10.putString(str, TextUtils.join(f.f17904a, list));
        }
    }

    private final boolean s() {
        return q.b("mounted", Environment.getExternalStorageState());
    }

    public static final boolean s0(Bundle bundle, String str, Object obj) {
        q.g(bundle, "bundle");
        if (obj == null) {
            bundle.remove(str);
            return true;
        }
        if (obj instanceof Boolean) {
            bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            return true;
        }
        if (obj instanceof boolean[]) {
            bundle.putBooleanArray(str, (boolean[]) obj);
            return true;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Number) obj).doubleValue());
            return true;
        }
        if (obj instanceof double[]) {
            bundle.putDoubleArray(str, (double[]) obj);
            return true;
        }
        if (obj instanceof Integer) {
            bundle.putInt(str, ((Number) obj).intValue());
            return true;
        }
        if (obj instanceof int[]) {
            bundle.putIntArray(str, (int[]) obj);
            return true;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Number) obj).longValue());
            return true;
        }
        if (obj instanceof long[]) {
            bundle.putLongArray(str, (long[]) obj);
            return true;
        }
        if (obj instanceof String) {
            bundle.putString(str, (String) obj);
            return true;
        }
        if (obj instanceof JSONArray) {
            bundle.putString(str, ((JSONArray) obj).toString());
            return true;
        }
        if (!(obj instanceof JSONObject)) {
            return false;
        }
        bundle.putString(str, ((JSONObject) obj).toString());
        return true;
    }

    public static final String t(int i10) {
        String string = new BigInteger(i10 * 5, new SecureRandom()).toString(32);
        q.f(string, "BigInteger(length * 5, r).toString(32)");
        return string;
    }

    public static final void t0(Bundle b10, String str, String str2) {
        q.g(b10, "b");
        if (e0(str2)) {
            return;
        }
        b10.putString(str, str2);
    }

    public static final String u(Context context) {
        if (context == null) {
            return "null";
        }
        if (context == context.getApplicationContext()) {
            return "unknown";
        }
        String simpleName = context.getClass().getSimpleName();
        q.f(simpleName, "{\n      context.javaClass.simpleName\n    }");
        return simpleName;
    }

    public static final void u0(Bundle b10, String str, Uri uri) {
        q.g(b10, "b");
        if (uri != null) {
            t0(b10, str, uri.toString());
        }
    }

    public static final String v(Context context) {
        q.g(context, "context");
        try {
            String strO = M.o();
            if (strO != null) {
                return strO;
            }
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i10 = applicationInfo.labelRes;
            if (i10 == 0) {
                return applicationInfo.nonLocalizedLabel.toString();
            }
            String string = context.getString(i10);
            q.f(string, "context.getString(stringId)");
            return string;
        } catch (Exception unused) {
            return "";
        }
    }

    public static final Map v0(Parcel parcel) {
        q.g(parcel, "parcel");
        int i10 = parcel.readInt();
        if (i10 < 0) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i11 = 0; i11 < i10; i11++) {
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (string != null && string2 != null) {
                map.put(string, string2);
            }
        }
        return map;
    }

    public static final String w() {
        Context contextM = M.m();
        if (contextM == null) {
            return null;
        }
        try {
            PackageInfo packageInfo = contextM.getPackageManager().getPackageInfo(contextM.getPackageName(), 0);
            if (packageInfo == null) {
                return null;
            }
            return packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static final String w0(InputStream inputStream) throws IOException {
        InputStreamReader inputStreamReader = new InputStreamReader(new BufferedInputStream(inputStream));
        try {
            StringBuilder sb2 = new StringBuilder();
            char[] cArr = new char[CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE];
            while (true) {
                int i10 = inputStreamReader.read(cArr);
                if (i10 == -1) {
                    String string = sb2.toString();
                    c.a(inputStreamReader, null);
                    q.f(string, "InputStreamReader(buffer…gBuilder.toString()\n    }");
                    return string;
                }
                sb2.append(cArr, 0, i10);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                c.a(inputStreamReader, th);
                throw th2;
            }
        }
    }

    public static final Map x0(Parcel parcel) {
        q.g(parcel, "parcel");
        int i10 = parcel.readInt();
        if (i10 < 0) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i11 = 0; i11 < i10; i11++) {
            map.put(parcel.readString(), parcel.readString());
        }
        return map;
    }

    public static final Date y(Bundle bundle, String str, Date dateBase) {
        long jLongValue;
        q.g(dateBase, "dateBase");
        if (bundle == null) {
            return null;
        }
        Object obj = bundle.get(str);
        if (obj instanceof Long) {
            jLongValue = ((Number) obj).longValue();
        } else {
            if (!(obj instanceof String)) {
                return null;
            }
            try {
                jLongValue = Long.parseLong((String) obj);
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        return jLongValue == 0 ? new Date(Long.MAX_VALUE) : new Date(dateBase.getTime() + (jLongValue * 1000));
    }

    private final void y0() {
        try {
            if (s()) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                f36519e = ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
            }
            f36519e = l(f36519e);
        } catch (Exception unused) {
        }
    }

    private final int z0() {
        if (f36516b > 0) {
            return f36516b;
        }
        try {
            File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new FilenameFilter() { // from class: v4.W
                @Override // java.io.FilenameFilter
                public final boolean accept(File file, String str) {
                    return Y.A0(file, str);
                }
            });
            if (fileArrListFiles != null) {
                f36516b = fileArrListFiles.length;
            }
        } catch (Exception e10) {
            m0("FacebookSDK", "Failed to enumerate CPU cores", e10);
        }
        if (f36516b <= 0) {
            f36516b = Math.max(Runtime.getRuntime().availableProcessors(), 1);
        }
        return f36516b;
    }

    public final String E() {
        return f36521g;
    }

    public final Locale J() {
        return f36524j;
    }

    public final String R() {
        return f36523i;
    }

    public final long x() {
        return f36519e;
    }

    public final String z() {
        return f36522h;
    }
}
