package com.facebook;

import android.util.Log;
import io.sentry.SentryLogEvent;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f19324i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f19325j = W.class.getCanonicalName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Q f19326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HttpURLConnection f19327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f19328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final JSONObject f19329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final JSONArray f19330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C f19331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final JSONObject f19332g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final JSONArray f19333h;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final W b(Q q10, HttpURLConnection httpURLConnection, Object NULL, Object obj) throws JSONException {
            if (NULL instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) NULL;
                C cA = C.f19206o.a(jSONObject, obj, httpURLConnection);
                if (cA != null) {
                    Log.e(W.f19325j, cA.toString());
                    if (cA.o() == 190 && p286v4.Y.a0(q10.m())) {
                        if (cA.D() != 493) {
                            C1378a.f19351l.i(null);
                        } else {
                            C1378a.c cVar = C1378a.f19351l;
                            C1378a c1378aE = cVar.e();
                            if (c1378aE != null && !c1378aE.G()) {
                                cVar.d();
                            }
                        }
                    }
                    return new W(q10, httpURLConnection, cA);
                }
                Object objP = p286v4.Y.P(jSONObject, SentryLogEvent.JsonKeys.BODY, "FACEBOOK_NON_JSON_RESULT");
                if (objP instanceof JSONObject) {
                    JSONObject jSONObject2 = (JSONObject) objP;
                    return new W(q10, httpURLConnection, jSONObject2.toString(), jSONObject2);
                }
                if (objP instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) objP;
                    return new W(q10, httpURLConnection, jSONArray.toString(), jSONArray);
                }
                NULL = JSONObject.NULL;
                kotlin.jvm.internal.q.f(NULL, "NULL");
            }
            if (NULL == JSONObject.NULL) {
                return new W(q10, httpURLConnection, NULL.toString(), (JSONObject) null);
            }
            throw new C1512z("Got unexpected object type in response, class: " + NULL.getClass().getSimpleName());
        }

        private final List c(HttpURLConnection httpURLConnection, List list, Object obj) {
            Object obj2;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            if (size == 1) {
                Q q10 = (Q) list.get(0);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(SentryLogEvent.JsonKeys.BODY, obj);
                    jSONObject.put("code", httpURLConnection != null ? httpURLConnection.getResponseCode() : 200);
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(jSONObject);
                    obj2 = jSONArray;
                } catch (IOException e10) {
                    arrayList.add(new W(q10, httpURLConnection, new C(httpURLConnection, e10)));
                    obj2 = obj;
                } catch (JSONException e11) {
                    arrayList.add(new W(q10, httpURLConnection, new C(httpURLConnection, e11)));
                    obj2 = obj;
                }
            } else {
                obj2 = obj;
            }
            if (obj2 instanceof JSONArray) {
                JSONArray jSONArray2 = (JSONArray) obj2;
                if (jSONArray2.length() == size) {
                    int length = jSONArray2.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        Q q11 = (Q) list.get(i10);
                        try {
                            Object obj3 = ((JSONArray) obj2).get(i10);
                            kotlin.jvm.internal.q.f(obj3, "obj");
                            arrayList.add(b(q11, httpURLConnection, obj3, obj));
                        } catch (C1512z e12) {
                            arrayList.add(new W(q11, httpURLConnection, new C(httpURLConnection, e12)));
                        } catch (JSONException e13) {
                            arrayList.add(new W(q11, httpURLConnection, new C(httpURLConnection, e13)));
                        }
                    }
                    return arrayList;
                }
            }
            throw new C1512z("Unexpected number of results");
        }

        public final List a(List requests, HttpURLConnection httpURLConnection, C1512z c1512z) {
            kotlin.jvm.internal.q.g(requests, "requests");
            ArrayList arrayList = new ArrayList(AbstractC2399p.u(requests, 10));
            Iterator it = requests.iterator();
            while (it.hasNext()) {
                arrayList.add(new W((Q) it.next(), httpURLConnection, new C(httpURLConnection, c1512z)));
            }
            return arrayList;
        }

        public final List d(InputStream inputStream, HttpURLConnection httpURLConnection, V requests) throws IOException {
            kotlin.jvm.internal.q.g(requests, "requests");
            String strW0 = p286v4.Y.w0(inputStream);
            p286v4.J.f36463e.c(Z.INCLUDE_RAW_RESPONSES, "Response", "Response (raw)\n  Size: %d\n  Response:\n%s\n", Integer.valueOf(strW0.length()), strW0);
            return e(strW0, httpURLConnection, requests);
        }

        public final List e(String responseString, HttpURLConnection httpURLConnection, V requests) throws JSONException {
            kotlin.jvm.internal.q.g(responseString, "responseString");
            kotlin.jvm.internal.q.g(requests, "requests");
            Object resultObject = new JSONTokener(responseString).nextValue();
            kotlin.jvm.internal.q.f(resultObject, "resultObject");
            List listC = c(httpURLConnection, requests, resultObject);
            p286v4.J.f36463e.c(Z.REQUESTS, "Response", "Response\n  Id: %s\n  Size: %d\n  Responses:\n%s\n", requests.r(), Integer.valueOf(responseString.length()), listC);
            return listC;
        }

        public final List f(HttpURLConnection connection, V requests) {
            List listA;
            kotlin.jvm.internal.q.g(connection, "connection");
            kotlin.jvm.internal.q.g(requests, "requests");
            try {
                try {
                    try {
                        if (!M.I()) {
                            Log.e(W.f19325j, "GraphRequest can't be used when Facebook SDK isn't fully initialized");
                            throw new C1512z("GraphRequest can't be used when Facebook SDK isn't fully initialized");
                        }
                        InputStream errorStream = connection.getResponseCode() >= 400 ? connection.getErrorStream() : connection.getInputStream();
                        List listD = d(errorStream, connection, requests);
                        p286v4.Y.j(errorStream);
                        return listD;
                    } catch (Exception e10) {
                        p286v4.J.f36463e.c(Z.REQUESTS, "Response", "Response <Error>: %s", e10);
                        listA = a(requests, connection, new C1512z(e10));
                        p286v4.Y.j(null);
                        return listA;
                    }
                } catch (C1512z e11) {
                    p286v4.J.f36463e.c(Z.REQUESTS, "Response", "Response <Error>: %s", e11);
                    listA = a(requests, connection, e11);
                    p286v4.Y.j(null);
                    return listA;
                }
            } catch (Throwable th) {
                p286v4.Y.j(null);
                throw th;
            }
        }

        private a() {
        }
    }

    public W(Q request, HttpURLConnection httpURLConnection, String str, JSONObject jSONObject, JSONArray jSONArray, C c10) {
        kotlin.jvm.internal.q.g(request, "request");
        this.f19326a = request;
        this.f19327b = httpURLConnection;
        this.f19328c = str;
        this.f19329d = jSONObject;
        this.f19330e = jSONArray;
        this.f19331f = c10;
        this.f19332g = jSONObject;
        this.f19333h = jSONArray;
    }

    public final C b() {
        return this.f19331f;
    }

    public final JSONObject c() {
        return this.f19329d;
    }

    public final JSONObject d() {
        return this.f19332g;
    }

    public String toString() {
        String str;
        try {
            kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
            Locale locale = Locale.US;
            HttpURLConnection httpURLConnection = this.f19327b;
            str = String.format(locale, "%d", Arrays.copyOf(new Object[]{Integer.valueOf(httpURLConnection != null ? httpURLConnection.getResponseCode() : 200)}, 1));
            kotlin.jvm.internal.q.f(str, "format(locale, format, *args)");
        } catch (IOException unused) {
            str = "unknown";
        }
        String str2 = "{Response:  responseCode: " + str + ", graphObject: " + this.f19329d + ", error: " + this.f19331f + "}";
        kotlin.jvm.internal.q.f(str2, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return str2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public W(Q request, HttpURLConnection httpURLConnection, String rawResponse, JSONObject jSONObject) {
        this(request, httpURLConnection, rawResponse, jSONObject, null, null);
        kotlin.jvm.internal.q.g(request, "request");
        kotlin.jvm.internal.q.g(rawResponse, "rawResponse");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public W(Q request, HttpURLConnection httpURLConnection, String rawResponse, JSONArray graphObjects) {
        this(request, httpURLConnection, rawResponse, null, graphObjects, null);
        kotlin.jvm.internal.q.g(request, "request");
        kotlin.jvm.internal.q.g(rawResponse, "rawResponse");
        kotlin.jvm.internal.q.g(graphObjects, "graphObjects");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public W(Q request, HttpURLConnection httpURLConnection, C error) {
        this(request, httpURLConnection, null, null, null, error);
        kotlin.jvm.internal.q.g(request, "request");
        kotlin.jvm.internal.q.g(error, "error");
    }
}
