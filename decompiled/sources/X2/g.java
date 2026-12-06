package X2;

import com.facebook.Q;
import com.facebook.Z;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.O;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import org.json.JSONArray;
import org.json.JSONObject;
import p286v4.J;
import p286v4.Y;
import p293vb.G;
import p293vb.H;
import p293vb.w;
import p306wb.AbstractC2399p;
import p306wb.L;
import p306wb.U;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f9377a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashSet f9378b = U.f(200, 202);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final HashSet f9379c = U.f(503, 504, 429);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static a f9380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static List f9381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f9382f;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f9383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f9384b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f9385c;

        public a(String datasetID, String cloudBridgeURL, String accessKey) {
            q.g(datasetID, "datasetID");
            q.g(cloudBridgeURL, "cloudBridgeURL");
            q.g(accessKey, "accessKey");
            this.f9383a = datasetID;
            this.f9384b = cloudBridgeURL;
            this.f9385c = accessKey;
        }

        public final String a() {
            return this.f9385c;
        }

        public final String b() {
            return this.f9384b;
        }

        public final String c() {
            return this.f9383a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return q.b(this.f9383a, aVar.f9383a) && q.b(this.f9384b, aVar.f9384b) && q.b(this.f9385c, aVar.f9385c);
        }

        public int hashCode() {
            return (((this.f9383a.hashCode() * 31) + this.f9384b.hashCode()) * 31) + this.f9385c.hashCode();
        }

        public String toString() {
            return "CloudBridgeCredentials(datasetID=" + this.f9383a + ", cloudBridgeURL=" + this.f9384b + ", accessKey=" + this.f9385c + ')';
        }
    }

    static final class b extends r implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f9386a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(List list) {
            super(2);
            this.f9386a = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(Integer num, List processedEvents) {
            q.g(processedEvents, "$processedEvents");
            if (AbstractC2399p.V(g.f9378b, num)) {
                return;
            }
            g.f9377a.g(num, processedEvents, 5);
        }

        public final void b(String str, final Integer num) {
            final List list = this.f9386a;
            Y.F0(new Runnable() { // from class: X2.h
                @Override // java.lang.Runnable
                public final void run() {
                    g.b.c(num, list);
                }
            });
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((String) obj, (Integer) obj2);
            return H.f36859a;
        }
    }

    private g() {
    }

    public static final void d(String datasetID, String url, String accessKey) {
        q.g(datasetID, "datasetID");
        q.g(url, "url");
        q.g(accessKey, "accessKey");
        g gVar = f9377a;
        gVar.i(new a(datasetID, url, accessKey));
        gVar.j(new ArrayList());
    }

    private final List k(Q q10) {
        JSONObject jSONObjectQ = q10.q();
        if (jSONObjectQ == null) {
            return null;
        }
        Map mapZ = L.z(Y.o(jSONObjectQ));
        Object objW = q10.w();
        q.e(objW, "null cannot be cast to non-null type kotlin.Any");
        mapZ.put("custom_events", objW);
        StringBuilder sb2 = new StringBuilder();
        for (String str : mapZ.keySet()) {
            sb2.append(str);
            sb2.append(" : ");
            sb2.append(mapZ.get(str));
            sb2.append(System.getProperty("line.separator"));
        }
        J.f36463e.c(Z.APP_EVENTS, "CAPITransformerWebRequests", "\nGraph Request data: \n\n%s \n\n", sb2);
        return e.f9354a.e(mapZ);
    }

    public static final void l(final Q request) {
        q.g(request, "request");
        Y.F0(new Runnable() { // from class: X2.f
            @Override // java.lang.Runnable
            public final void run() {
                g.m(request);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(Q request) {
        q.g(request, "$request");
        String strR = request.r();
        List listZ0 = strR != null ? Rb.m.z0(strR, new String[]{"/"}, false, 0, 6, null) : null;
        if (listZ0 == null || listZ0.size() != 2) {
            J.f36463e.c(Z.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "\n GraphPathComponents Error when logging: \n%s", request);
            return;
        }
        try {
            g gVar = f9377a;
            String str = gVar.e().b() + "/capi/" + gVar.e().c() + "/events";
            List listK = gVar.k(request);
            if (listK == null) {
                return;
            }
            gVar.c(listK);
            int iMin = Math.min(gVar.f().size(), 10);
            List listW0 = AbstractC2399p.w0(gVar.f(), new Ob.g(0, iMin - 1));
            gVar.f().subList(0, iMin).clear();
            JSONArray jSONArray = new JSONArray((Collection) listW0);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("data", jSONArray);
            linkedHashMap.put("accessKey", gVar.e().a());
            gVar.h(str, "POST", new JSONObject(linkedHashMap).toString(), L.f(w.a("Content-Type", "application/json")), 60000, new b(listW0));
        } catch (G e10) {
            J.f36463e.c(Z.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "\n Credentials not initialized Error when logging: \n%s", e10);
        }
    }

    public final void c(List list) {
        if (list != null) {
            f().addAll(list);
        }
        int iMax = Math.max(0, f().size() - 1000);
        if (iMax > 0) {
            List listX = AbstractC2399p.X(f(), iMax);
            q.e(listX, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.collections.Map<kotlin.String, kotlin.Any>>");
            j(O.c(listX));
        }
    }

    public final a e() {
        a aVar = f9380d;
        if (aVar != null) {
            return aVar;
        }
        q.v("credentials");
        return null;
    }

    public final List f() {
        List list = f9381e;
        if (list != null) {
            return list;
        }
        q.v("transformedEvents");
        return null;
    }

    public final void g(Integer num, List processedEvents, int i10) {
        q.g(processedEvents, "processedEvents");
        if (AbstractC2399p.V(f9379c, num)) {
            if (f9382f >= i10) {
                f().clear();
                f9382f = 0;
            } else {
                f().addAll(0, processedEvents);
                f9382f++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0117  */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    public final void h(String urlStr, String requestMethod, String str, Map map, int i10, Function2 function2) {
        Set<String> setKeySet;
        q.g(urlStr, "urlStr");
        q.g(requestMethod, "requestMethod");
        try {
            URLConnection uRLConnectionOpenConnection = new URL(urlStr).openConnection();
            q.e(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setRequestMethod(requestMethod);
            if (map != null && (setKeySet = map.keySet()) != null) {
                for (String str2 : setKeySet) {
                    httpURLConnection.setRequestProperty(str2, (String) map.get(str2));
                }
            }
            httpURLConnection.setDoOutput(httpURLConnection.getRequestMethod().equals("POST") || httpURLConnection.getRequestMethod().equals("PUT"));
            httpURLConnection.setConnectTimeout(i10);
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(bufferedOutputStream, "UTF-8"));
            bufferedWriter.write(str);
            bufferedWriter.flush();
            bufferedWriter.close();
            bufferedOutputStream.close();
            StringBuilder sb2 = new StringBuilder();
            if (f9378b.contains(Integer.valueOf(httpURLConnection.getResponseCode()))) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        } else {
                            sb2.append(line);
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            Gb.c.a(bufferedReader, th);
                            throw th2;
                        }
                    }
                    J.f36463e.c(Z.APP_EVENTS, "CAPITransformerWebRequests", "Connection failed, retrying: \n%s", e.toString());
                    if (function2 != null) {
                        function2.invoke(null, 503);
                    }
                }
                H h10 = H.f36859a;
                Gb.c.a(bufferedReader, null);
            }
            String string = sb2.toString();
            q.f(string, "connResponseSB.toString()");
            J.f36463e.c(Z.APP_EVENTS, "CAPITransformerWebRequests", "\nResponse Received: \n%s\n%s", string, Integer.valueOf(httpURLConnection.getResponseCode()));
            if (function2 != null) {
                function2.invoke(string, Integer.valueOf(httpURLConnection.getResponseCode()));
            }
        } catch (UnknownHostException e10) {
            J.f36463e.c(Z.APP_EVENTS, "CAPITransformerWebRequests", "Connection failed, retrying: \n%s", e10.toString());
            if (function2 != null) {
                function2.invoke(null, 503);
            }
        } catch (IOException e11) {
            J.f36463e.c(Z.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "Send to server failed: \n%s", e11.toString());
        }
    }

    public final void i(a aVar) {
        q.g(aVar, "<set-?>");
        f9380d = aVar;
    }

    public final void j(List list) {
        q.g(list, "<set-?>");
        f9381e = list;
    }
}
