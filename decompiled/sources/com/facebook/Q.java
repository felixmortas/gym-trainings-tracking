package com.facebook;

import Rb.C0867d;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import app.notifee.core.event.LogEvent;
import com.revenuecat.purchases.common.Constants;
import io.sentry.ProfileChunk;
import io.sentry.SentryLogEvent;
import io.sentry.protocol.Request;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final c f19280n = new c(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f19281o = Q.class.getSimpleName();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f19282p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static String f19283q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Pattern f19284r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static volatile String f19285s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C1378a f19286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f19287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JSONObject f19288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f19289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f19290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f19291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Bundle f19292g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Object f19293h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f19294i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f19295j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private X f19296k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f19297l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f19298m;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Q f19299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f19300b;

        public a(Q request, Object obj) {
            kotlin.jvm.internal.q.g(request, "request");
            this.f19299a = request;
            this.f19300b = obj;
        }

        public final Q a() {
            return this.f19299a;
        }

        public final Object b() {
            return this.f19300b;
        }
    }

    public interface b {
        void a(W w10);
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String C(Object obj) {
            if (obj instanceof String) {
                return (String) obj;
            }
            if ((obj instanceof Boolean) || (obj instanceof Number)) {
                return obj.toString();
            }
            if (!(obj instanceof Date)) {
                throw new IllegalArgumentException("Unsupported parameter type.");
            }
            String str = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
            kotlin.jvm.internal.q.f(str, "iso8601DateFormat.format(value)");
            return str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:10:0x0023  */
        public final void D(JSONObject jSONObject, String str, e eVar) {
            boolean z10;
            if (u(str)) {
                int iZ = Rb.m.Z(str, Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR, 0, false, 6, null);
                int iZ2 = Rb.m.Z(str, "?", 0, false, 6, null);
                if (iZ <= 3 || (iZ2 != -1 && iZ >= iZ2)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else {
                z10 = false;
            }
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                Object value = jSONObject.opt(key);
                boolean z11 = z10 && Rb.m.x(key, "image", true);
                kotlin.jvm.internal.q.f(key, "key");
                kotlin.jvm.internal.q.f(value, "value");
                E(key, value, eVar, z11);
            }
        }

        private final void E(String str, Object obj, e eVar, boolean z10) {
            Class<?> cls = obj.getClass();
            if (JSONObject.class.isAssignableFrom(cls)) {
                kotlin.jvm.internal.q.e(obj, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject = (JSONObject) obj;
                if (z10) {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
                        String str2 = String.format("%s[%s]", Arrays.copyOf(new Object[]{str, next}, 2));
                        kotlin.jvm.internal.q.f(str2, "format(format, *args)");
                        Object objOpt = jSONObject.opt(next);
                        kotlin.jvm.internal.q.f(objOpt, "jsonObject.opt(propertyName)");
                        E(str2, objOpt, eVar, z10);
                    }
                    return;
                }
                if (jSONObject.has("id")) {
                    String strOptString = jSONObject.optString("id");
                    kotlin.jvm.internal.q.f(strOptString, "jsonObject.optString(\"id\")");
                    E(str, strOptString, eVar, z10);
                    return;
                } else if (jSONObject.has("url")) {
                    String strOptString2 = jSONObject.optString("url");
                    kotlin.jvm.internal.q.f(strOptString2, "jsonObject.optString(\"url\")");
                    E(str, strOptString2, eVar, z10);
                    return;
                } else {
                    if (jSONObject.has("fbsdk:create_object")) {
                        String string = jSONObject.toString();
                        kotlin.jvm.internal.q.f(string, "jsonObject.toString()");
                        E(str, string, eVar, z10);
                        return;
                    }
                    return;
                }
            }
            if (JSONArray.class.isAssignableFrom(cls)) {
                kotlin.jvm.internal.q.e(obj, "null cannot be cast to non-null type org.json.JSONArray");
                JSONArray jSONArray = (JSONArray) obj;
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    kotlin.jvm.internal.N n11 = kotlin.jvm.internal.N.f30998a;
                    String str3 = String.format(Locale.ROOT, "%s[%d]", Arrays.copyOf(new Object[]{str, Integer.valueOf(i10)}, 2));
                    kotlin.jvm.internal.q.f(str3, "format(locale, format, *args)");
                    Object objOpt2 = jSONArray.opt(i10);
                    kotlin.jvm.internal.q.f(objOpt2, "jsonArray.opt(i)");
                    E(str3, objOpt2, eVar, z10);
                }
                return;
            }
            if (String.class.isAssignableFrom(cls) || Number.class.isAssignableFrom(cls) || Boolean.class.isAssignableFrom(cls)) {
                eVar.a(str, obj.toString());
                return;
            }
            if (Date.class.isAssignableFrom(cls)) {
                kotlin.jvm.internal.q.e(obj, "null cannot be cast to non-null type java.util.Date");
                String str4 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
                kotlin.jvm.internal.q.f(str4, "iso8601DateFormat.format(date)");
                eVar.a(str, str4);
                return;
            }
            p286v4.Y.l0(Q.f19281o, "The type of property " + str + " in the graph object is unknown. It won't be sent in the request.");
        }

        private final void F(V v10, p286v4.J j10, int i10, URL url, OutputStream outputStream, boolean z10) throws JSONException, IOException {
            g gVar = new g(outputStream, j10, z10);
            if (i10 != 1) {
                String strP = p(v10);
                if (strP.length() == 0) {
                    throw new C1512z("App ID was not specified at the request or Settings.");
                }
                gVar.a("batch_app_id", strP);
                HashMap map = new HashMap();
                K(gVar, v10, map);
                if (j10 != null) {
                    j10.b("  Attachments:\n");
                }
                I(map, gVar);
                return;
            }
            Q qM = v10.get(0);
            HashMap map2 = new HashMap();
            for (String key : qM.u().keySet()) {
                Object obj = qM.u().get(key);
                if (v(obj)) {
                    kotlin.jvm.internal.q.f(key, "key");
                    map2.put(key, new a(qM, obj));
                }
            }
            if (j10 != null) {
                j10.b("  Parameters:\n");
            }
            J(qM.u(), gVar, qM);
            if (j10 != null) {
                j10.b("  Attachments:\n");
            }
            I(map2, gVar);
            JSONObject jSONObjectQ = qM.q();
            if (jSONObjectQ != null) {
                String path = url.getPath();
                kotlin.jvm.internal.q.f(path, "url.path");
                D(jSONObjectQ, path, gVar);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void H(ArrayList callbacks, V requests) {
            kotlin.jvm.internal.q.g(callbacks, "$callbacks");
            kotlin.jvm.internal.q.g(requests, "$requests");
            Iterator it = callbacks.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                b bVar = (b) pair.first;
                Object obj = pair.second;
                kotlin.jvm.internal.q.f(obj, "pair.second");
                bVar.a((W) obj);
            }
            Iterator it2 = requests.q().iterator();
            while (it2.hasNext()) {
                ((V.a) it2.next()).a(requests);
            }
        }

        private final void I(Map map, g gVar) throws IOException {
            for (Map.Entry entry : map.entrySet()) {
                if (Q.f19280n.v(((a) entry.getValue()).b())) {
                    gVar.j((String) entry.getKey(), ((a) entry.getValue()).b(), ((a) entry.getValue()).a());
                }
            }
        }

        private final void J(Bundle bundle, g gVar, Q q10) throws IOException {
            for (String key : bundle.keySet()) {
                Object obj = bundle.get(key);
                if (w(obj)) {
                    kotlin.jvm.internal.q.f(key, "key");
                    gVar.j(key, obj, q10);
                }
            }
        }

        private final void K(g gVar, Collection collection, Map map) throws JSONException, IOException {
            JSONArray jSONArray = new JSONArray();
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                ((Q) it.next()).C(jSONArray, map);
            }
            gVar.l("batch", jSONArray, collection);
        }

        private final void M(HttpURLConnection httpURLConnection, boolean z10) {
            if (!z10) {
                httpURLConnection.setRequestProperty("Content-Type", q());
            } else {
                httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
            }
        }

        private final HttpURLConnection g(URL url) throws IOException {
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            kotlin.jvm.internal.q.e(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setRequestProperty("User-Agent", r());
            httpURLConnection.setRequestProperty("Accept-Language", Locale.getDefault().toString());
            httpURLConnection.setChunkedStreamingMode(0);
            return httpURLConnection;
        }

        private final String p(V v10) {
            String strN = v10.n();
            if (strN != null && !v10.isEmpty()) {
                return strN;
            }
            Iterator<E> it = v10.iterator();
            while (it.hasNext()) {
                C1378a c1378aM = ((Q) it.next()).m();
                if (c1378aM != null) {
                    return c1378aM.o();
                }
            }
            String str = Q.f19283q;
            return (str == null || str.length() <= 0) ? M.n() : str;
        }

        private final String q() {
            kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
            String str = String.format("multipart/form-data; boundary=%s", Arrays.copyOf(new Object[]{Q.f19282p}, 1));
            kotlin.jvm.internal.q.f(str, "format(format, *args)");
            return str;
        }

        private final String r() {
            if (Q.f19285s == null) {
                kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
                String str = String.format("%s.%s", Arrays.copyOf(new Object[]{"FBAndroidSDK", "18.3.0"}, 2));
                kotlin.jvm.internal.q.f(str, "format(format, *args)");
                Q.f19285s = str;
                String strA = p286v4.G.a();
                if (!p286v4.Y.e0(strA)) {
                    String str2 = String.format(Locale.ROOT, "%s/%s", Arrays.copyOf(new Object[]{Q.f19285s, strA}, 2));
                    kotlin.jvm.internal.q.f(str2, "format(locale, format, *args)");
                    Q.f19285s = str2;
                }
            }
            return Q.f19285s;
        }

        private final boolean s(V v10) {
            for (V.a aVar : v10.q()) {
            }
            Iterator<E> it = v10.iterator();
            while (it.hasNext()) {
                ((Q) it.next()).o();
            }
            return false;
        }

        private final boolean t(V v10) {
            Iterator<E> it = v10.iterator();
            while (it.hasNext()) {
                Q q10 = (Q) it.next();
                Iterator<String> it2 = q10.u().keySet().iterator();
                while (it2.hasNext()) {
                    if (v(q10.u().get(it2.next()))) {
                        return false;
                    }
                }
            }
            return true;
        }

        private final boolean u(String str) {
            Matcher matcher = Q.f19284r.matcher(str);
            if (matcher.matches()) {
                str = matcher.group(1);
                kotlin.jvm.internal.q.f(str, "matcher.group(1)");
            }
            return Rb.m.I(str, "me/", false, 2, null) || Rb.m.I(str, "/me/", false, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean v(Object obj) {
            return (obj instanceof Bitmap) || (obj instanceof byte[]) || (obj instanceof Uri) || (obj instanceof ParcelFileDescriptor) || (obj instanceof f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean w(Object obj) {
            return (obj instanceof String) || (obj instanceof Boolean) || (obj instanceof Number) || (obj instanceof Date);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void z(d dVar, W response) {
            kotlin.jvm.internal.q.g(response, "response");
            if (dVar != null) {
                dVar.a(response.c(), response);
            }
        }

        public final Q A(C1378a c1378a, String str, JSONObject jSONObject, b bVar) {
            Q q10 = new Q(c1378a, str, null, X.POST, bVar, null, 32, null);
            q10.G(jSONObject);
            return q10;
        }

        public final Q B(C1378a c1378a, String str, Bundle bundle, b bVar) {
            return new Q(c1378a, str, bundle, X.POST, bVar, null, 32, null);
        }

        public final void G(final V requests, List responses) {
            kotlin.jvm.internal.q.g(requests, "requests");
            kotlin.jvm.internal.q.g(responses, "responses");
            int size = requests.size();
            final ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < size; i10++) {
                Q qM = requests.get(i10);
                if (qM.o() != null) {
                    arrayList.add(new Pair(qM.o(), responses.get(i10)));
                }
            }
            if (arrayList.size() > 0) {
                Runnable runnable = new Runnable() { // from class: com.facebook.S
                    @Override // java.lang.Runnable
                    public final void run() {
                        Q.c.H(arrayList, requests);
                    }
                };
                Handler handlerP = requests.p();
                if (handlerP != null) {
                    handlerP.post(runnable);
                } else {
                    runnable.run();
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:38:0x00fc  */
        /* JADX WARN: Code duplicated, block: B:52:? A[SYNTHETIC] */
        public final void L(V requests, HttpURLConnection connection) throws Throwable {
            Throwable th;
            URL url;
            OutputStream f0Var;
            V v10;
            kotlin.jvm.internal.q.g(requests, "requests");
            kotlin.jvm.internal.q.g(connection, "connection");
            p286v4.J j10 = new p286v4.J(Z.REQUESTS, "Request");
            int size = requests.size();
            boolean zT = t(requests);
            OutputStream outputStream = null;
            X xT = size == 1 ? requests.get(0).t() : null;
            if (xT == null) {
                xT = X.POST;
            }
            connection.setRequestMethod(xT.name());
            M(connection, zT);
            URL url2 = connection.getURL();
            j10.b("Request:\n");
            j10.d("Id", requests.r());
            kotlin.jvm.internal.q.f(url2, "url");
            j10.d("URL", url2);
            Object requestMethod = connection.getRequestMethod();
            kotlin.jvm.internal.q.f(requestMethod, "connection.requestMethod");
            j10.d("Method", requestMethod);
            Object requestProperty = connection.getRequestProperty("User-Agent");
            kotlin.jvm.internal.q.f(requestProperty, "connection.getRequestProperty(\"User-Agent\")");
            j10.d("User-Agent", requestProperty);
            Object requestProperty2 = connection.getRequestProperty("Content-Type");
            kotlin.jvm.internal.q.f(requestProperty2, "connection.getRequestProperty(\"Content-Type\")");
            j10.d("Content-Type", requestProperty2);
            connection.setConnectTimeout(requests.u());
            connection.setReadTimeout(requests.u());
            if (xT != X.POST) {
                j10.e();
                return;
            }
            connection.setDoOutput(true);
            try {
                OutputStream bufferedOutputStream = new BufferedOutputStream(connection.getOutputStream());
                if (zT) {
                    try {
                        bufferedOutputStream = new GZIPOutputStream(bufferedOutputStream);
                    } catch (Throwable th2) {
                        th = th2;
                        outputStream = bufferedOutputStream;
                        if (outputStream == null) {
                            throw th;
                        }
                        outputStream.close();
                        throw th;
                    }
                }
                try {
                    if (s(requests)) {
                        e0 e0Var = new e0(requests.p());
                        F(requests, null, size, url2, e0Var, zT);
                        url = url2;
                        OutputStream outputStream2 = bufferedOutputStream;
                        try {
                            f0Var = new f0(outputStream2, requests, e0Var.i(), e0Var.d());
                            zT = zT;
                            size = size;
                            v10 = requests;
                        } catch (Throwable th3) {
                            th = th3;
                            outputStream = outputStream2;
                            th = th;
                            if (outputStream == null) {
                                throw th;
                            }
                            outputStream.close();
                            throw th;
                        }
                    } else {
                        url = url2;
                        f0Var = bufferedOutputStream;
                        v10 = requests;
                    }
                    try {
                        F(v10, j10, size, url, f0Var, zT);
                        f0Var.close();
                        j10.e();
                    } catch (Throwable th4) {
                        th = th4;
                        outputStream = f0Var;
                        th = th;
                        if (outputStream == null) {
                            throw th;
                        }
                        outputStream.close();
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    outputStream = bufferedOutputStream;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        }

        public final HttpURLConnection N(V requests) throws Throwable {
            kotlin.jvm.internal.q.g(requests, "requests");
            O(requests);
            try {
                HttpURLConnection httpURLConnectionG = null;
                try {
                    httpURLConnectionG = g(requests.size() == 1 ? new URL(requests.get(0).x()) : new URL(p286v4.P.h()));
                    L(requests, httpURLConnectionG);
                    return httpURLConnectionG;
                } catch (IOException e10) {
                    p286v4.Y.r(httpURLConnectionG);
                    throw new C1512z("could not construct request body", e10);
                } catch (JSONException e11) {
                    p286v4.Y.r(httpURLConnectionG);
                    throw new C1512z("could not construct request body", e11);
                }
            } catch (MalformedURLException e12) {
                throw new C1512z("could not construct URL for request", e12);
            }
        }

        public final void O(V requests) {
            kotlin.jvm.internal.q.g(requests, "requests");
            Iterator<E> it = requests.iterator();
            while (it.hasNext()) {
                Q q10 = (Q) it.next();
                if (X.GET == q10.t() && p286v4.Y.e0(q10.u().getString("fields"))) {
                    v4.J.a aVar = p286v4.J.f36463e;
                    Z z10 = Z.DEVELOPER_ERRORS;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("GET requests for /");
                    String strR = q10.r();
                    if (strR == null) {
                        strR = "";
                    }
                    sb2.append(strR);
                    sb2.append(" should contain an explicit \"fields\" parameter.");
                    aVar.a(z10, 5, "Request", sb2.toString());
                }
            }
        }

        public final W h(Q request) {
            kotlin.jvm.internal.q.g(request, "request");
            List listK = k(request);
            if (listK.size() == 1) {
                return (W) listK.get(0);
            }
            throw new C1512z("invalid state: expected a single response");
        }

        public final List i(V requests) throws Throwable {
            Exception exc;
            HttpURLConnection httpURLConnectionN;
            List listO;
            kotlin.jvm.internal.q.g(requests, "requests");
            p286v4.Z.l(requests, "requests");
            HttpURLConnection httpURLConnection = null;
            try {
                httpURLConnectionN = N(requests);
                exc = null;
            } catch (Exception e10) {
                exc = e10;
                httpURLConnectionN = null;
            } catch (Throwable th) {
                th = th;
                p286v4.Y.r(httpURLConnection);
                throw th;
            }
            try {
                if (httpURLConnectionN != null) {
                    listO = o(httpURLConnectionN, requests);
                } else {
                    List listA = W.f19324i.a(requests.s(), null, new C1512z(exc));
                    G(requests, listA);
                    listO = listA;
                }
                p286v4.Y.r(httpURLConnectionN);
                return listO;
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection = httpURLConnectionN;
                p286v4.Y.r(httpURLConnection);
                throw th;
            }
        }

        public final List j(Collection requests) {
            kotlin.jvm.internal.q.g(requests, "requests");
            return i(new V(requests));
        }

        public final List k(Q... requests) {
            kotlin.jvm.internal.q.g(requests, "requests");
            return j(AbstractC2392i.f0(requests));
        }

        public final U l(V requests) {
            kotlin.jvm.internal.q.g(requests, "requests");
            p286v4.Z.l(requests, "requests");
            U u10 = new U(requests);
            u10.executeOnExecutor(M.u(), new Void[0]);
            return u10;
        }

        public final U m(Collection requests) {
            kotlin.jvm.internal.q.g(requests, "requests");
            return l(new V(requests));
        }

        public final U n(Q... requests) {
            kotlin.jvm.internal.q.g(requests, "requests");
            return m(AbstractC2392i.f0(requests));
        }

        public final List o(HttpURLConnection connection, V requests) {
            kotlin.jvm.internal.q.g(connection, "connection");
            kotlin.jvm.internal.q.g(requests, "requests");
            List listF = W.f19324i.f(connection, requests);
            p286v4.Y.r(connection);
            int size = requests.size();
            if (size == listF.size()) {
                G(requests, listF);
                C1419k.f20033f.e().l();
                return listF;
            }
            kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
            String str = String.format(Locale.US, "Received %d responses while expecting %d", Arrays.copyOf(new Object[]{Integer.valueOf(listF.size()), Integer.valueOf(size)}, 2));
            kotlin.jvm.internal.q.f(str, "format(locale, format, *args)");
            throw new C1512z(str);
        }

        public final Q x(C1378a c1378a, String str, b bVar) {
            return new Q(c1378a, str, null, null, bVar, null, 32, null);
        }

        public final Q y(C1378a c1378a, final d dVar) {
            return new Q(c1378a, "me", null, null, new b(dVar) { // from class: com.facebook.T
                @Override // com.facebook.Q.b
                public final void a(W w10) {
                    Q.c.z(null, w10);
                }
            }, null, 32, null);
        }

        private c() {
        }
    }

    public interface d {
        void a(JSONObject jSONObject, W w10);
    }

    private interface e {
        void a(String str, String str2);
    }

    public static final class f implements Parcelable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f19302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Parcelable f19303b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f19301c = new b(null);
        public static final Parcelable.Creator<f> CREATOR = new a();

        public static final class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public f createFromParcel(Parcel source) {
                kotlin.jvm.internal.q.g(source, "source");
                return new f(source, (DefaultConstructorMarker) null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public f[] newArray(int i10) {
                return new f[i10];
            }
        }

        public static final class b {
            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private b() {
            }
        }

        public /* synthetic */ f(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
            this(parcel);
        }

        public final String d() {
            return this.f19302a;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 1;
        }

        public final Parcelable j() {
            return this.f19303b;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int i10) {
            kotlin.jvm.internal.q.g(out, "out");
            out.writeString(this.f19302a);
            out.writeParcelable(this.f19303b, i10);
        }

        public f(Parcelable parcelable, String str) {
            this.f19302a = str;
            this.f19303b = parcelable;
        }

        private f(Parcel parcel) {
            this.f19302a = parcel.readString();
            this.f19303b = parcel.readParcelable(M.m().getClassLoader());
        }
    }

    private static final class g implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final OutputStream f19304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p286v4.J f19305b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f19306c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f19307d;

        public g(OutputStream outputStream, p286v4.J j10, boolean z10) {
            kotlin.jvm.internal.q.g(outputStream, "outputStream");
            this.f19304a = outputStream;
            this.f19305b = j10;
            this.f19306c = true;
            this.f19307d = z10;
        }

        private final RuntimeException b() {
            return new IllegalArgumentException("value is not a supported type.");
        }

        @Override // com.facebook.Q.e
        public void a(String key, String value) throws IOException {
            kotlin.jvm.internal.q.g(key, "key");
            kotlin.jvm.internal.q.g(value, "value");
            f(key, null, null);
            i("%s", value);
            k();
            p286v4.J j10 = this.f19305b;
            if (j10 != null) {
                j10.d("    " + key, value);
            }
        }

        public final void c(String format, Object... args) throws IOException {
            kotlin.jvm.internal.q.g(format, "format");
            kotlin.jvm.internal.q.g(args, "args");
            if (this.f19307d) {
                OutputStream outputStream = this.f19304a;
                kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
                Locale locale = Locale.US;
                Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
                String str = String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                kotlin.jvm.internal.q.f(str, "format(locale, format, *args)");
                String strEncode = URLEncoder.encode(str, "UTF-8");
                kotlin.jvm.internal.q.f(strEncode, "encode(String.format(Loc… format, *args), \"UTF-8\")");
                byte[] bytes = strEncode.getBytes(C0867d.f6524b);
                kotlin.jvm.internal.q.f(bytes, "this as java.lang.String).getBytes(charset)");
                outputStream.write(bytes);
                return;
            }
            if (this.f19306c) {
                OutputStream outputStream2 = this.f19304a;
                Charset charset = C0867d.f6524b;
                byte[] bytes2 = "--".getBytes(charset);
                kotlin.jvm.internal.q.f(bytes2, "this as java.lang.String).getBytes(charset)");
                outputStream2.write(bytes2);
                OutputStream outputStream3 = this.f19304a;
                byte[] bytes3 = Q.f19282p.getBytes(charset);
                kotlin.jvm.internal.q.f(bytes3, "this as java.lang.String).getBytes(charset)");
                outputStream3.write(bytes3);
                OutputStream outputStream4 = this.f19304a;
                byte[] bytes4 = "\r\n".getBytes(charset);
                kotlin.jvm.internal.q.f(bytes4, "this as java.lang.String).getBytes(charset)");
                outputStream4.write(bytes4);
                this.f19306c = false;
            }
            OutputStream outputStream5 = this.f19304a;
            kotlin.jvm.internal.N n11 = kotlin.jvm.internal.N.f30998a;
            Object[] objArrCopyOf2 = Arrays.copyOf(args, args.length);
            String str2 = String.format(format, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length));
            kotlin.jvm.internal.q.f(str2, "format(format, *args)");
            byte[] bytes5 = str2.getBytes(C0867d.f6524b);
            kotlin.jvm.internal.q.f(bytes5, "this as java.lang.String).getBytes(charset)");
            outputStream5.write(bytes5);
        }

        public final void d(String key, Bitmap bitmap) throws IOException {
            kotlin.jvm.internal.q.g(key, "key");
            kotlin.jvm.internal.q.g(bitmap, "bitmap");
            f(key, key, "image/png");
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, this.f19304a);
            i("", new Object[0]);
            k();
            p286v4.J j10 = this.f19305b;
            if (j10 != null) {
                j10.d("    " + key, "<Image>");
            }
        }

        public final void e(String key, byte[] bytes) throws IOException {
            kotlin.jvm.internal.q.g(key, "key");
            kotlin.jvm.internal.q.g(bytes, "bytes");
            f(key, key, "content/unknown");
            this.f19304a.write(bytes);
            i("", new Object[0]);
            k();
            p286v4.J j10 = this.f19305b;
            if (j10 != null) {
                kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
                String str = String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(bytes.length)}, 1));
                kotlin.jvm.internal.q.f(str, "format(locale, format, *args)");
                j10.d("    " + key, str);
            }
        }

        public final void f(String str, String str2, String str3) throws IOException {
            if (this.f19307d) {
                OutputStream outputStream = this.f19304a;
                kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
                String str4 = String.format("%s=", Arrays.copyOf(new Object[]{str}, 1));
                kotlin.jvm.internal.q.f(str4, "format(format, *args)");
                byte[] bytes = str4.getBytes(C0867d.f6524b);
                kotlin.jvm.internal.q.f(bytes, "this as java.lang.String).getBytes(charset)");
                outputStream.write(bytes);
                return;
            }
            c("Content-Disposition: form-data; name=\"%s\"", str);
            if (str2 != null) {
                c("; filename=\"%s\"", str2);
            }
            i("", new Object[0]);
            if (str3 != null) {
                i("%s: %s", "Content-Type", str3);
            }
            i("", new Object[0]);
        }

        public final void g(String key, Uri contentUri, String str) throws IOException {
            int iQ;
            kotlin.jvm.internal.q.g(key, "key");
            kotlin.jvm.internal.q.g(contentUri, "contentUri");
            if (str == null) {
                str = "content/unknown";
            }
            f(key, key, str);
            if (this.f19304a instanceof e0) {
                ((e0) this.f19304a).b(p286v4.Y.A(contentUri));
                iQ = 0;
            } else {
                iQ = p286v4.Y.q(M.m().getContentResolver().openInputStream(contentUri), this.f19304a);
            }
            i("", new Object[0]);
            k();
            p286v4.J j10 = this.f19305b;
            if (j10 != null) {
                kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
                String str2 = String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(iQ)}, 1));
                kotlin.jvm.internal.q.f(str2, "format(locale, format, *args)");
                j10.d("    " + key, str2);
            }
        }

        public final void h(String key, ParcelFileDescriptor descriptor, String str) throws IOException {
            int iQ;
            kotlin.jvm.internal.q.g(key, "key");
            kotlin.jvm.internal.q.g(descriptor, "descriptor");
            if (str == null) {
                str = "content/unknown";
            }
            f(key, key, str);
            OutputStream outputStream = this.f19304a;
            if (outputStream instanceof e0) {
                ((e0) outputStream).b(descriptor.getStatSize());
                iQ = 0;
            } else {
                iQ = p286v4.Y.q(new ParcelFileDescriptor.AutoCloseInputStream(descriptor), this.f19304a);
            }
            i("", new Object[0]);
            k();
            p286v4.J j10 = this.f19305b;
            if (j10 != null) {
                kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
                String str2 = String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(iQ)}, 1));
                kotlin.jvm.internal.q.f(str2, "format(locale, format, *args)");
                j10.d("    " + key, str2);
            }
        }

        public final void i(String format, Object... args) throws IOException {
            kotlin.jvm.internal.q.g(format, "format");
            kotlin.jvm.internal.q.g(args, "args");
            c(format, Arrays.copyOf(args, args.length));
            if (this.f19307d) {
                return;
            }
            c("\r\n", new Object[0]);
        }

        public final void j(String key, Object obj, Q q10) throws IOException {
            kotlin.jvm.internal.q.g(key, "key");
            Closeable closeable = this.f19304a;
            if (closeable instanceof g0) {
                kotlin.jvm.internal.q.e(closeable, "null cannot be cast to non-null type com.facebook.RequestOutputStream");
                ((g0) closeable).a(q10);
            }
            c cVar = Q.f19280n;
            if (cVar.w(obj)) {
                a(key, cVar.C(obj));
                return;
            }
            if (obj instanceof Bitmap) {
                d(key, (Bitmap) obj);
                return;
            }
            if (obj instanceof byte[]) {
                e(key, (byte[]) obj);
                return;
            }
            if (obj instanceof Uri) {
                g(key, (Uri) obj, null);
                return;
            }
            if (obj instanceof ParcelFileDescriptor) {
                h(key, (ParcelFileDescriptor) obj, null);
                return;
            }
            if (!(obj instanceof f)) {
                throw b();
            }
            f fVar = (f) obj;
            Parcelable parcelableJ = fVar.j();
            String strD = fVar.d();
            if (parcelableJ instanceof ParcelFileDescriptor) {
                h(key, (ParcelFileDescriptor) parcelableJ, strD);
            } else {
                if (!(parcelableJ instanceof Uri)) {
                    throw b();
                }
                g(key, (Uri) parcelableJ, strD);
            }
        }

        public final void k() throws IOException {
            if (!this.f19307d) {
                i("--%s", Q.f19282p);
                return;
            }
            OutputStream outputStream = this.f19304a;
            byte[] bytes = "&".getBytes(C0867d.f6524b);
            kotlin.jvm.internal.q.f(bytes, "this as java.lang.String).getBytes(charset)");
            outputStream.write(bytes);
        }

        public final void l(String key, JSONArray requestJsonArray, Collection requests) throws JSONException, IOException {
            kotlin.jvm.internal.q.g(key, "key");
            kotlin.jvm.internal.q.g(requestJsonArray, "requestJsonArray");
            kotlin.jvm.internal.q.g(requests, "requests");
            Closeable closeable = this.f19304a;
            if (!(closeable instanceof g0)) {
                String string = requestJsonArray.toString();
                kotlin.jvm.internal.q.f(string, "requestJsonArray.toString()");
                a(key, string);
                return;
            }
            kotlin.jvm.internal.q.e(closeable, "null cannot be cast to non-null type com.facebook.RequestOutputStream");
            g0 g0Var = (g0) closeable;
            f(key, null, null);
            c("[", new Object[0]);
            Iterator it = requests.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                int i11 = i10 + 1;
                Q q10 = (Q) it.next();
                JSONObject jSONObject = requestJsonArray.getJSONObject(i10);
                g0Var.a(q10);
                if (i10 > 0) {
                    c(",%s", jSONObject.toString());
                } else {
                    c("%s", jSONObject.toString());
                }
                i10 = i11;
            }
            c("]", new Object[0]);
            p286v4.J j10 = this.f19305b;
            if (j10 != null) {
                String string2 = requestJsonArray.toString();
                kotlin.jvm.internal.q.f(string2, "requestJsonArray.toString()");
                j10.d("    " + key, string2);
            }
        }
    }

    public static final class h implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f19308a;

        h(ArrayList arrayList) {
            this.f19308a = arrayList;
        }

        @Override // com.facebook.Q.e
        public void a(String key, String value) {
            kotlin.jvm.internal.q.g(key, "key");
            kotlin.jvm.internal.q.g(value, "value");
            ArrayList arrayList = this.f19308a;
            kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
            String str = String.format(Locale.US, "%s=%s", Arrays.copyOf(new Object[]{key, URLEncoder.encode(value, "UTF-8")}, 2));
            kotlin.jvm.internal.q.f(str, "format(locale, format, *args)");
            arrayList.add(str);
        }
    }

    static {
        char[] charArray = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        kotlin.jvm.internal.q.f(charArray, "this as java.lang.String).toCharArray()");
        StringBuilder sb2 = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        int iNextInt = secureRandom.nextInt(11) + 30;
        for (int i10 = 0; i10 < iNextInt; i10++) {
            sb2.append(charArray[secureRandom.nextInt(charArray.length)]);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.q.f(string, "buffer.toString()");
        f19282p = string;
        f19284r = Pattern.compile("^/?v\\d+\\.\\d+/(.*)");
    }

    public Q() {
        this(null, null, null, null, null, null, 63, null);
    }

    private final boolean A() {
        if (kotlin.jvm.internal.q.b(M.y(), "instagram.com")) {
            return !z();
        }
        return true;
    }

    public static final Q B(C1378a c1378a, String str, JSONObject jSONObject, b bVar) {
        return f19280n.A(c1378a, str, jSONObject, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(JSONArray jSONArray, Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = this.f19289d;
        if (str != null) {
            jSONObject.put("name", str);
            jSONObject.put("omit_response_on_success", this.f19291f);
        }
        String str2 = this.f19290e;
        if (str2 != null) {
            jSONObject.put("depends_on", str2);
        }
        String strV = v();
        jSONObject.put("relative_url", strV);
        jSONObject.put(Request.JsonKeys.METHOD, this.f19296k);
        C1378a c1378a = this.f19286a;
        if (c1378a != null) {
            p286v4.J.f36463e.d(c1378a.E());
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.f19292g.keySet().iterator();
        while (it.hasNext()) {
            Object obj = this.f19292g.get(it.next());
            if (f19280n.v(obj)) {
                kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
                String str3 = String.format(Locale.ROOT, "%s%d", Arrays.copyOf(new Object[]{"file", Integer.valueOf(map.size())}, 2));
                kotlin.jvm.internal.q.f(str3, "format(locale, format, *args)");
                arrayList.add(str3);
                map.put(str3, new a(this, obj));
            }
        }
        if (!arrayList.isEmpty()) {
            jSONObject.put("attached_files", TextUtils.join(com.amazon.a.a.o.b.f.f17904a, arrayList));
        }
        JSONObject jSONObject2 = this.f19288c;
        if (jSONObject2 != null) {
            ArrayList arrayList2 = new ArrayList();
            f19280n.D(jSONObject2, strV, new h(arrayList2));
            jSONObject.put(SentryLogEvent.JsonKeys.BODY, TextUtils.join("&", arrayList2));
        }
        jSONArray.put(jSONObject);
    }

    private final boolean M() {
        String strN = n();
        boolean zN = strN != null ? Rb.m.N(strN, com.amazon.a.a.o.b.f.f17906c, false, 2, null) : false;
        if (strN == null || !Rb.m.I(strN, "IG", false, 2, null) || zN || !z()) {
            return (A() || zN) ? false : true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(b bVar, W response) {
        kotlin.jvm.internal.q.g(response, "response");
        JSONObject jSONObjectC = response.c();
        JSONObject jSONObjectOptJSONObject = jSONObjectC != null ? jSONObjectC.optJSONObject("__debug__") : null;
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONArray("messages") : null;
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i10);
                String strOptString = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("message") : null;
                String strOptString2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("type") : null;
                String strOptString3 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("link") : null;
                if (strOptString != null && strOptString2 != null) {
                    Z z10 = Z.GRAPH_API_DEBUG_INFO;
                    if (kotlin.jvm.internal.q.b(strOptString2, "warning")) {
                        z10 = Z.GRAPH_API_DEBUG_WARNING;
                    }
                    if (!p286v4.Y.e0(strOptString3)) {
                        strOptString = strOptString + " Link: " + strOptString3;
                    }
                    v4.J.a aVar = p286v4.J.f36463e;
                    String TAG = f19281o;
                    kotlin.jvm.internal.q.f(TAG, "TAG");
                    aVar.b(z10, TAG, strOptString);
                }
            }
        }
        if (bVar != null) {
            bVar.a(response);
        }
    }

    private final void i() {
        Bundle bundle = this.f19292g;
        if (M()) {
            bundle.putString("access_token", p());
        } else {
            String strN = n();
            if (strN != null) {
                bundle.putString("access_token", strN);
            }
        }
        if (!bundle.containsKey("access_token") && p286v4.Y.e0(M.s())) {
            Log.w(f19281o, "Starting with v13 of the SDK, a client token must be embedded in your client code before making Graph API calls. Visit https://developers.facebook.com/docs/android/getting-started#client-token to learn how to implement this change.");
        }
        bundle.putString("sdk", ProfileChunk.PLATFORM_ANDROID);
        bundle.putString("format", "json");
        if (M.L(Z.GRAPH_API_DEBUG_INFO)) {
            bundle.putString("debug", LogEvent.LEVEL_INFO);
        } else if (M.L(Z.GRAPH_API_DEBUG_WARNING)) {
            bundle.putString("debug", "warning");
        }
    }

    private final String j(String str, boolean z10) {
        if (!z10 && this.f19296k == X.POST) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (String str2 : this.f19292g.keySet()) {
            Object obj = this.f19292g.get(str2);
            if (obj == null) {
                obj = "";
            }
            c cVar = f19280n;
            if (cVar.w(obj)) {
                builderBuildUpon.appendQueryParameter(str2, cVar.C(obj).toString());
            } else if (this.f19296k != X.GET) {
                kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
                String str3 = String.format(Locale.US, "Unsupported parameter type for GET request: %s", Arrays.copyOf(new Object[]{obj.getClass().getSimpleName()}, 1));
                kotlin.jvm.internal.q.f(str3, "format(locale, format, *args)");
                throw new IllegalArgumentException(str3);
            }
        }
        String string = builderBuildUpon.toString();
        kotlin.jvm.internal.q.f(string, "uriBuilder.toString()");
        return string;
    }

    private final String n() {
        C1378a c1378a = this.f19286a;
        if (c1378a != null) {
            if (!this.f19292g.containsKey("access_token")) {
                String strE = c1378a.E();
                p286v4.J.f36463e.d(strE);
                return strE;
            }
        } else if (!this.f19292g.containsKey("access_token")) {
            return p();
        }
        return this.f19292g.getString("access_token");
    }

    private final String p() {
        String strN = M.n();
        String strS = M.s();
        if (strN.length() <= 0 || strS.length() <= 0) {
            p286v4.Y.l0(f19281o, "Warning: Request without access token missing application ID or client token.");
            return null;
        }
        return strN + '|' + strS;
    }

    private final String s() {
        if (f19284r.matcher(this.f19287b).matches()) {
            return this.f19287b;
        }
        kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
        String str = String.format("%s/%s", Arrays.copyOf(new Object[]{this.f19294i, this.f19287b}, 2));
        kotlin.jvm.internal.q.f(str, "format(format, *args)");
        return str;
    }

    private final String y(String str) {
        if (!A()) {
            str = p286v4.P.f();
        }
        kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
        String str2 = String.format("%s/%s", Arrays.copyOf(new Object[]{str, s()}, 2));
        kotlin.jvm.internal.q.f(str2, "format(format, *args)");
        return str2;
    }

    private final boolean z() {
        if (this.f19287b == null) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("^/?");
        sb2.append(M.n());
        sb2.append("/?.*");
        return this.f19297l || Pattern.matches(sb2.toString(), this.f19287b) || Pattern.matches("^/?app/?.*", this.f19287b);
    }

    public final void D(C1378a c1378a) {
        this.f19286a = c1378a;
    }

    public final void E(final b bVar) {
        if (M.L(Z.GRAPH_API_DEBUG_INFO) || M.L(Z.GRAPH_API_DEBUG_WARNING)) {
            this.f19295j = new b() { // from class: com.facebook.P
                @Override // com.facebook.Q.b
                public final void a(W w10) {
                    Q.b(bVar, w10);
                }
            };
        } else {
            this.f19295j = bVar;
        }
    }

    public final void F(boolean z10) {
        this.f19297l = z10;
    }

    public final void G(JSONObject jSONObject) {
        this.f19288c = jSONObject;
    }

    public final void H(String str) {
        this.f19287b = str;
    }

    public final void I(X x10) {
        if (this.f19298m != null && x10 != X.GET) {
            throw new C1512z("Can't change HTTP method on request with overridden URL.");
        }
        if (x10 == null) {
            x10 = X.GET;
        }
        this.f19296k = x10;
    }

    public final void J(Bundle bundle) {
        kotlin.jvm.internal.q.g(bundle, "<set-?>");
        this.f19292g = bundle;
    }

    public final void K(Object obj) {
        this.f19293h = obj;
    }

    public final void L(String str) {
        this.f19294i = str;
    }

    public final W k() {
        return f19280n.h(this);
    }

    public final U l() {
        return f19280n.n(this);
    }

    public final C1378a m() {
        return this.f19286a;
    }

    public final b o() {
        return this.f19295j;
    }

    public final JSONObject q() {
        return this.f19288c;
    }

    public final String r() {
        return this.f19287b;
    }

    public final X t() {
        return this.f19296k;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{Request: ");
        sb2.append(" accessToken: ");
        Object obj = this.f19286a;
        if (obj == null) {
            obj = "null";
        }
        sb2.append(obj);
        sb2.append(", graphPath: ");
        sb2.append(this.f19287b);
        sb2.append(", graphObject: ");
        sb2.append(this.f19288c);
        sb2.append(", httpMethod: ");
        sb2.append(this.f19296k);
        sb2.append(", parameters: ");
        sb2.append(this.f19292g);
        sb2.append("}");
        String string = sb2.toString();
        kotlin.jvm.internal.q.f(string, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return string;
    }

    public final Bundle u() {
        return this.f19292g;
    }

    public final String v() {
        if (this.f19298m != null) {
            throw new C1512z("Can't override URL for a batch request");
        }
        String strY = y(p286v4.P.h());
        i();
        Uri uri = Uri.parse(j(strY, true));
        kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
        String str = String.format("%s?%s", Arrays.copyOf(new Object[]{uri.getPath(), uri.getQuery()}, 2));
        kotlin.jvm.internal.q.f(str, "format(format, *args)");
        return str;
    }

    public final Object w() {
        return this.f19293h;
    }

    public final String x() {
        String str = this.f19298m;
        if (str != null) {
            return String.valueOf(str);
        }
        String str2 = this.f19287b;
        String strY = y((this.f19296k == X.POST && str2 != null && Rb.m.w(str2, "/videos", false, 2, null)) ? p286v4.P.j() : p286v4.P.i(M.y()));
        i();
        return j(strY, false);
    }

    public /* synthetic */ Q(C1378a c1378a, String str, Bundle bundle, X x10, b bVar, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : c1378a, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : bundle, (i10 & 8) != 0 ? null : x10, (i10 & 16) != 0 ? null : bVar, (i10 & 32) != 0 ? null : str2);
    }

    public Q(C1378a c1378a, String str, Bundle bundle, X x10, b bVar, String str2) {
        this.f19291f = true;
        this.f19286a = c1378a;
        this.f19287b = str;
        this.f19294i = str2;
        E(bVar);
        I(x10);
        if (bundle != null) {
            this.f19292g = new Bundle(bundle);
        } else {
            this.f19292g = new Bundle();
        }
        if (this.f19294i == null) {
            this.f19294i = M.x();
        }
    }
}
