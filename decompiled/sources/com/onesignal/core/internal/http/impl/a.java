package com.onesignal.core.internal.http.impl;

import Rb.m;
import Tb.InterfaceC0956u0;
import Tb.J;
import Tb.U;
import Tb.Y0;
import Tb.a1;
import android.net.TrafficStats;
import android.os.Build;
import com.onesignal.common.h;
import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;
import io.sentry.metrics.MetricsBatchProcessor;
import java.io.InputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.UUID;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONObject;
import p293vb.H;
import p293vb.s;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements R7.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0410a f23976g = new C0410a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.onesignal.core.internal.http.impl.d f23977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final W7.a f23978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f23979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final X7.a f23980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Q7.b f23981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f23982f;

    /* JADX INFO: renamed from: com.onesignal.core.internal.http.impl.a$a, reason: collision with other inner class name */
    public static final class C0410a {
        public /* synthetic */ C0410a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0410a() {
        }
    }

    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f23983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f23984b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f23985c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f23986d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f23987e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f23988f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f23989g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f23991i;

        b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f23989g = obj;
            this.f23991i |= androidx.customview.widget.a.INVALID_ID;
            return a.this.t(null, null, null, 0, null, this);
        }
    }

    static final class c extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23992a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f23994c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f23995d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ JSONObject f23996e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f23997f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ com.onesignal.core.internal.http.impl.e f23998g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, String str2, JSONObject jSONObject, int i10, com.onesignal.core.internal.http.impl.e eVar, Ab.d dVar) {
            super(2, dVar);
            this.f23994c = str;
            this.f23995d = str2;
            this.f23996e = jSONObject;
            this.f23997f = i10;
            this.f23998g = eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return a.this.new c(this.f23994c, this.f23995d, this.f23996e, this.f23997f, this.f23998g, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((c) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f23992a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return obj;
            }
            s.b(obj);
            a aVar = a.this;
            String str = this.f23994c;
            String str2 = this.f23995d;
            JSONObject jSONObject = this.f23996e;
            int i11 = this.f23997f;
            com.onesignal.core.internal.http.impl.e eVar = this.f23998g;
            this.f23992a = 1;
            Object objU = aVar.u(str, str2, jSONObject, i11, eVar, this);
            return objU == objE ? objE : objU;
        }
    }

    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f23999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f24000b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f24002d;

        d(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24000b = obj;
            this.f24002d |= androidx.customview.widget.a.INVALID_ID;
            return a.this.u(null, null, null, 0, null, this);
        }
    }

    static final class e extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24003a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24004b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f24005c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f24006d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f24007e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f24009g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f24010h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ JSONObject f24011i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f24012j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ com.onesignal.core.internal.http.impl.e f24013k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.J f24014l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, int i10, JSONObject jSONObject, String str2, com.onesignal.core.internal.http.impl.e eVar, kotlin.jvm.internal.J j10, Ab.d dVar) {
            super(1, dVar);
            this.f24009g = str;
            this.f24010h = i10;
            this.f24011i = jSONObject;
            this.f24012j = str2;
            this.f24013k = eVar;
            this.f24014l = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return a.this.new e(this.f24009g, this.f24010h, this.f24011i, this.f24012j, this.f24013k, this.f24014l, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((e) create(dVar)).invokeSuspend(H.f36859a);
        }

        /* JADX WARN: Code duplicated, block: B:134:0x0446 A[Catch: all -> 0x0467, TryCatch #0 {all -> 0x0467, blocks: (B:132:0x0442, B:134:0x0446, B:137:0x044b, B:141:0x0487, B:140:0x0469), top: B:149:0x0442 }] */
        /* JADX WARN: Code duplicated, block: B:140:0x0469 A[Catch: all -> 0x0467, TryCatch #0 {all -> 0x0467, blocks: (B:132:0x0442, B:134:0x0446, B:137:0x044b, B:141:0x0487, B:140:0x0469), top: B:149:0x0442 }] */
        /* JADX WARN: Code duplicated, block: B:143:0x0498 A[DONT_GENERATE] */
        /* JADX WARN: Instruction removed from duplicated block: B:140:0x0469, please report this as an issue */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            int i10;
            HttpURLConnection httpURLConnection;
            HttpURLConnection httpURLConnectionA;
            Object objA;
            int i11;
            String str;
            HttpURLConnection httpURLConnection2;
            String next;
            String headerField;
            String str2;
            Object objE = Bb.b.e();
            int i12 = this.f24007e;
            if (i12 == 0) {
                s.b(obj);
                if (Build.VERSION.SDK_INT >= 26) {
                    TrafficStats.setThreadStatsTag(MetricsBatchProcessor.MAX_QUEUE_SIZE);
                }
                try {
                    httpURLConnectionA = a.this.f23977a.a(this.f24009g);
                    try {
                        httpURLConnectionA.setUseCaches(false);
                        httpURLConnectionA.setConnectTimeout(this.f24010h);
                        httpURLConnectionA.setReadTimeout(this.f24010h);
                        httpURLConnectionA.setRequestProperty("SDK-Version", com.onesignal.core.internal.http.impl.b.a());
                        if (h.a() != null && h.b() != null) {
                            httpURLConnectionA.setRequestProperty("SDK-Wrapper", "onesignal/" + h.a() + '/' + h.b());
                        }
                        httpURLConnectionA.setRequestProperty("Accept", "application/vnd.onesignal.v1+json");
                        String pushSubscriptionId = ((com.onesignal.core.internal.config.a) a.this.f23979c.a()).getPushSubscriptionId();
                        if (pushSubscriptionId != null && pushSubscriptionId.length() > 0) {
                            httpURLConnectionA.setRequestProperty("OneSignal-Subscription-Id", pushSubscriptionId);
                        }
                        Q7.b bVar = a.this.f23981e;
                        this.f24004b = httpURLConnectionA;
                        this.f24005c = httpURLConnectionA;
                        this.f24006d = "OneSignal-Install-Id";
                        this.f24003a = -1;
                        this.f24007e = 1;
                        objA = bVar.a(this);
                        if (objA == objE) {
                            return objE;
                        }
                        i11 = -1;
                        str = "OneSignal-Install-Id";
                        httpURLConnection2 = httpURLConnectionA;
                    } catch (Throwable th2) {
                        th = th2;
                        i10 = -1;
                        httpURLConnection = httpURLConnectionA;
                        if (th instanceof ConnectException) {
                            com.onesignal.debug.internal.logging.a.k("HttpClient: Could not send last request, device is offline. Throwable: " + th.getClass().getName(), null, 2, null);
                        } else {
                            com.onesignal.debug.internal.logging.a.k("HttpClient: Could not send last request, device is offline. Throwable: " + th.getClass().getName(), null, 2, null);
                        }
                        this.f24014l.f30994a = new R7.a(i10, null, th, null, null, 24, null);
                        return H.f36859a;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    i10 = -1;
                    httpURLConnection = null;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i11 = this.f24003a;
                str = (String) this.f24006d;
                httpURLConnectionA = (HttpURLConnection) this.f24005c;
                httpURLConnection2 = (HttpURLConnection) this.f24004b;
                try {
                    s.b(obj);
                    objA = obj;
                } catch (Throwable th4) {
                    th = th4;
                    i10 = i11;
                    httpURLConnection = httpURLConnection2;
                    try {
                        if ((th instanceof ConnectException) || (th instanceof UnknownHostException)) {
                            com.onesignal.debug.internal.logging.a.k("HttpClient: Could not send last request, device is offline. Throwable: " + th.getClass().getName(), null, 2, null);
                        } else {
                            com.onesignal.debug.internal.logging.a.w("HttpClient: " + this.f24012j + " Error thrown from network stack. ", th);
                        }
                        this.f24014l.f30994a = new R7.a(i10, null, th, null, null, 24, null);
                        return H.f36859a;
                    } finally {
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                    }
                }
            }
            httpURLConnectionA.setRequestProperty(str, ((UUID) objA).toString());
            if (this.f24011i != null) {
                httpURLConnection2.setDoInput(true);
            }
            if (this.f24012j != null) {
                httpURLConnection2.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                httpURLConnection2.setRequestMethod(this.f24012j);
                httpURLConnection2.setDoOutput(true);
            }
            com.onesignal.core.internal.http.impl.e eVar = this.f24013k;
            if ((eVar != null ? eVar.a() : null) != null) {
                String strA = W7.a.C0184a.a(a.this.f23978b, "OneSignal", "PREFS_OS_ETAG_PREFIX_" + this.f24013k.a(), null, 4, null);
                if (strA != null) {
                    httpURLConnection2.setRequestProperty("If-None-Match", strA);
                    com.onesignal.debug.internal.logging.a.d("HttpClient: Adding header if-none-match: " + strA, null, 2, null);
                }
            }
            com.onesignal.core.internal.http.impl.e eVar2 = this.f24013k;
            if ((eVar2 != null ? eVar2.d() : null) != null) {
                httpURLConnection2.setRequestProperty("OneSignal-RYW-Token", this.f24013k.d().toString());
            }
            com.onesignal.core.internal.http.impl.e eVar3 = this.f24013k;
            if ((eVar3 != null ? eVar3.c() : null) != null) {
                httpURLConnection2.setRequestProperty("Onesignal-Retry-Count", this.f24013k.c().toString());
            }
            com.onesignal.core.internal.http.impl.e eVar4 = this.f24013k;
            if ((eVar4 != null ? eVar4.e() : null) != null) {
                httpURLConnection2.setRequestProperty("OneSignal-Session-Duration", this.f24013k.e().toString());
            }
            com.onesignal.core.internal.http.impl.e eVar5 = this.f24013k;
            if ((eVar5 != null ? eVar5.b() : null) != null) {
                httpURLConnection2.setRequestProperty("Authorization", "Bearer " + this.f24013k.b());
            }
            a aVar = a.this;
            String requestMethod = httpURLConnection2.getRequestMethod();
            URL url = httpURLConnection2.getURL();
            q.f(url, "getURL(...)");
            JSONObject jSONObject = this.f24011i;
            Map<String, List<String>> requestProperties = httpURLConnection2.getRequestProperties();
            q.f(requestProperties, "getRequestProperties(...)");
            aVar.s(requestMethod, url, jSONObject, requestProperties);
            JSONObject jSONObject2 = this.f24011i;
            if (jSONObject2 != null) {
                String strI = com.onesignal.common.e.f23667a.i(jSONObject2);
                Charset charsetForName = Charset.forName("UTF-8");
                q.f(charsetForName, "forName(...)");
                byte[] bytes = strI.getBytes(charsetForName);
                q.f(bytes, "getBytes(...)");
                httpURLConnection2.setFixedLengthStreamingMode(bytes.length);
                httpURLConnection2.getOutputStream().write(bytes);
            }
            int responseCode = httpURLConnection2.getResponseCode();
            try {
                Integer numV = a.this.v(httpURLConnection2);
                Integer numW = a.this.w(httpURLConnection2);
                long currentTimeMillis = a.this.f23980d.getCurrentTimeMillis() + ((long) ((numV != null ? numV.intValue() : 0) * 1000));
                if (currentTimeMillis > a.this.f23982f) {
                    a.this.f23982f = currentTimeMillis;
                }
                String str3 = "GET";
                if (responseCode != 304) {
                    switch (responseCode) {
                        case 200:
                        case RCHTTPStatusCodes.CREATED /* 201 */:
                        case 202:
                            Scanner scanner = new Scanner(httpURLConnection2.getInputStream(), "UTF-8");
                            next = scanner.useDelimiter("\\A").hasNext() ? scanner.next() : "";
                            scanner.close();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("HttpClient: Got Response = ");
                            String str4 = this.f24012j;
                            sb2.append(str4 == null ? "GET" : str4);
                            sb2.append(' ');
                            sb2.append(httpURLConnection2.getURL());
                            sb2.append(" - STATUS: ");
                            sb2.append(responseCode);
                            sb2.append(" - Body: ");
                            sb2.append(next);
                            com.onesignal.debug.internal.logging.a.d(sb2.toString(), null, 2, null);
                            com.onesignal.core.internal.http.impl.e eVar6 = this.f24013k;
                            if ((eVar6 != null ? eVar6.a() : null) != null && (headerField = httpURLConnection2.getHeaderField("etag")) != null) {
                                com.onesignal.debug.internal.logging.a.d("HttpClient: Got Response = Response has etag of " + headerField + " so caching the response.", null, 2, null);
                                a.this.f23978b.f("OneSignal", "PREFS_OS_ETAG_PREFIX_" + this.f24013k.a(), headerField);
                                a.this.f23978b.f("OneSignal", "PREFS_OS_HTTP_CACHE_PREFIX_" + this.f24013k.a(), next);
                            }
                            this.f24014l.f30994a = new R7.a(responseCode, next, null, numV, numW, 4, null);
                            break;
                        default:
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("HttpClient: Got Response = ");
                            String str5 = this.f24012j;
                            if (str5 != null) {
                                str3 = str5;
                            }
                            sb3.append(str3);
                            sb3.append(' ');
                            sb3.append(httpURLConnection2.getURL());
                            sb3.append(" - FAILED STATUS: ");
                            sb3.append(responseCode);
                            com.onesignal.debug.internal.logging.a.d(sb3.toString(), null, 2, null);
                            InputStream errorStream = httpURLConnection2.getErrorStream();
                            if (errorStream == null) {
                                errorStream = httpURLConnection2.getInputStream();
                            }
                            if (errorStream != null) {
                                Scanner scanner2 = new Scanner(errorStream, "UTF-8");
                                next = scanner2.useDelimiter("\\A").hasNext() ? scanner2.next() : "";
                                scanner2.close();
                                com.onesignal.debug.internal.logging.a.x("HttpClient: Got Response = " + this.f24012j + " - STATUS: " + responseCode + " - Body: " + next, null, 2, null);
                                str2 = next;
                            } else {
                                com.onesignal.debug.internal.logging.a.x("HttpClient: Got Response = " + this.f24012j + " - STATUS: " + responseCode + " - No response body!", null, 2, null);
                                str2 = null;
                            }
                            this.f24014l.f30994a = new R7.a(responseCode, str2, null, numV, numW, 4, null);
                            break;
                    }
                } else {
                    W7.a aVar2 = a.this.f23978b;
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("PREFS_OS_HTTP_CACHE_PREFIX_");
                    com.onesignal.core.internal.http.impl.e eVar7 = this.f24013k;
                    sb4.append(eVar7 != null ? eVar7.a() : null);
                    String strA2 = W7.a.C0184a.a(aVar2, "OneSignal", sb4.toString(), null, 4, null);
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append("HttpClient: Got Response = ");
                    String str6 = this.f24012j;
                    sb5.append(str6 == null ? "GET" : str6);
                    sb5.append(' ');
                    sb5.append(httpURLConnection2.getURL());
                    sb5.append(" - Using Cached response due to 304: ");
                    sb5.append(strA2);
                    com.onesignal.debug.internal.logging.a.d(sb5.toString(), null, 2, null);
                    this.f24014l.f30994a = new R7.a(responseCode, strA2, null, numV, numW, 4, null);
                }
                httpURLConnection2.disconnect();
            } catch (Throwable th5) {
                th = th5;
                httpURLConnection = httpURLConnection2;
                i10 = responseCode;
                if (th instanceof ConnectException) {
                    com.onesignal.debug.internal.logging.a.k("HttpClient: Could not send last request, device is offline. Throwable: " + th.getClass().getName(), null, 2, null);
                } else {
                    com.onesignal.debug.internal.logging.a.k("HttpClient: Could not send last request, device is offline. Throwable: " + th.getClass().getName(), null, 2, null);
                }
                this.f24014l.f30994a = new R7.a(i10, null, th, null, null, 24, null);
            }
            return H.f36859a;
        }
    }

    public a(com.onesignal.core.internal.http.impl.d _connectionFactory, W7.a _prefs, com.onesignal.core.internal.config.b _configModelStore, X7.a _time, Q7.b _installIdService) {
        q.g(_connectionFactory, "_connectionFactory");
        q.g(_prefs, "_prefs");
        q.g(_configModelStore, "_configModelStore");
        q.g(_time, "_time");
        q.g(_installIdService, "_installIdService");
        this.f23977a = _connectionFactory;
        this.f23978b = _prefs;
        this.f23979c = _configModelStore;
        this.f23980d = _time;
        this.f23981e = _installIdService;
    }

    private final int r(int i10) {
        return i10 + 5000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(String str, URL url, JSONObject jSONObject, Map map) {
        String strK0 = AbstractC2399p.k0(map.entrySet(), null, null, null, 0, null, null, 63, null);
        if (str == null) {
            str = "GET";
        }
        com.onesignal.debug.internal.logging.a.d("HttpClient: Request Sent = " + str + ' ' + url + " - Body: " + (jSONObject != null ? com.onesignal.common.e.f23667a.i(jSONObject) : null) + " - Headers: " + strK0, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x0124 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object t(String str, String str2, JSONObject jSONObject, int i10, com.onesignal.core.internal.http.impl.e eVar, Ab.d dVar) {
        b bVar;
        JSONObject jSONObject2;
        int i11;
        com.onesignal.core.internal.http.impl.e eVar2;
        String str3;
        a aVar;
        String str4;
        a aVar2;
        Y0 y10;
        String str5;
        Object objC;
        String str6 = str2;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i12 = bVar.f23991i;
            if ((i12 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f23991i = i12 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(dVar);
            }
        } else {
            bVar = new b(dVar);
        }
        Object obj = bVar.f23989g;
        Object objE = Bb.b.e();
        int i13 = bVar.f23991i;
        try {
            try {
                if (i13 != 0) {
                    if (i13 == 1) {
                        int i14 = bVar.f23988f;
                        com.onesignal.core.internal.http.impl.e eVar3 = (com.onesignal.core.internal.http.impl.e) bVar.f23987e;
                        JSONObject jSONObject3 = (JSONObject) bVar.f23986d;
                        String str7 = (String) bVar.f23985c;
                        str4 = (String) bVar.f23984b;
                        aVar2 = (a) bVar.f23983a;
                        s.b(obj);
                        i11 = i14;
                        jSONObject2 = jSONObject3;
                        eVar2 = eVar3;
                        str6 = str7;
                    } else {
                        if (i13 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str5 = (String) bVar.f23983a;
                        try {
                            s.b(obj);
                            return obj;
                        } catch (Y0 e10) {
                            y10 = e10;
                        }
                    }
                    com.onesignal.debug.internal.logging.a.j("HttpClient: Request timed out: " + str5, y10);
                    return new R7.a(0, null, y10, null, null, 24, null);
                }
                s.b(obj);
                if (str6 != null && q.b(((com.onesignal.core.internal.config.a) this.f23979c.a()).getConsentRequired(), kotlin.coroutines.jvm.internal.b.a(true)) && !q.b(((com.onesignal.core.internal.config.a) this.f23979c.a()).getConsentGiven(), kotlin.coroutines.jvm.internal.b.a(true))) {
                    com.onesignal.debug.internal.logging.a.x(str6 + " `" + str + "` was called before the user provided privacy consent. Your application is set to require the user's privacy consent before the OneSignal SDK can be initialized. Please ensure the user has provided consent before calling this method. You can check the latest OneSignal consent status by calling OneSignal.privacyConsent", null, 2, null);
                    return new R7.a(0, null, null, null, null, 24, null);
                }
                long currentTimeMillis = this.f23982f - this.f23980d.getCurrentTimeMillis();
                if (currentTimeMillis > 0) {
                    bVar.f23983a = this;
                    bVar.f23984b = str;
                    bVar.f23985c = str6;
                    jSONObject2 = jSONObject;
                    bVar.f23986d = jSONObject2;
                    eVar2 = eVar;
                    bVar.f23987e = eVar2;
                    i11 = i10;
                    bVar.f23988f = i11;
                    bVar.f23991i = 1;
                    if (U.a(currentTimeMillis, bVar) != objE) {
                        str4 = str;
                        aVar2 = this;
                    }
                } else {
                    jSONObject2 = jSONObject;
                    i11 = i10;
                    eVar2 = eVar;
                    str3 = str;
                    aVar = this;
                    String str8 = str6;
                    JSONObject jSONObject4 = jSONObject2;
                    com.onesignal.core.internal.http.impl.e eVar4 = eVar2;
                    long jR = aVar.r(i11);
                    c cVar = aVar.new c(str3, str8, jSONObject4, i11, eVar4, null);
                    bVar.f23983a = str3;
                    bVar.f23984b = null;
                    bVar.f23985c = null;
                    bVar.f23986d = null;
                    bVar.f23987e = null;
                    bVar.f23991i = 2;
                    objC = a1.c(jR, cVar, bVar);
                    if (objC != objE) {
                        return objC;
                    }
                }
                return objE;
                long jR2 = aVar.r(i11);
                c cVar2 = aVar.new c(str3, str8, jSONObject4, i11, eVar4, null);
                bVar.f23983a = str3;
                bVar.f23984b = null;
                bVar.f23985c = null;
                bVar.f23986d = null;
                bVar.f23987e = null;
                bVar.f23991i = 2;
                objC = a1.c(jR2, cVar2, bVar);
                if (objC != objE) {
                    return objE;
                }
                return objC;
            } catch (Y0 e11) {
                y10 = e11;
                str5 = str3;
            }
            str3 = str4;
            aVar = aVar2;
            String str9 = str6;
            JSONObject jSONObject5 = jSONObject2;
            com.onesignal.core.internal.http.impl.e eVar5 = eVar2;
        } catch (Throwable th) {
            return new R7.a(0, null, th, null, null, 24, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object u(String str, String str2, JSONObject jSONObject, int i10, com.onesignal.core.internal.http.impl.e eVar, Ab.d dVar) {
        d dVar2;
        kotlin.jvm.internal.J j10;
        if (dVar instanceof d) {
            dVar2 = (d) dVar;
            int i11 = dVar2.f24002d;
            if ((i11 & androidx.customview.widget.a.INVALID_ID) != 0) {
                dVar2.f24002d = i11 - androidx.customview.widget.a.INVALID_ID;
            } else {
                dVar2 = new d(dVar);
            }
        } else {
            dVar2 = new d(dVar);
        }
        Object obj = dVar2.f24000b;
        Object objE = Bb.b.e();
        int i12 = dVar2.f24002d;
        if (i12 == 0) {
            s.b(obj);
            kotlin.jvm.internal.J j11 = new kotlin.jvm.internal.J();
            InterfaceC0956u0 interfaceC0956u0A = com.onesignal.common.threading.c.a(new e(str, i10, jSONObject, str2, eVar, j11, null));
            dVar2.f23999a = j11;
            dVar2.f24002d = 1;
            if (interfaceC0956u0A.d0(dVar2) == objE) {
                return objE;
            }
            j10 = j11;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = (kotlin.jvm.internal.J) dVar2.f23999a;
            s.b(obj);
        }
        Object obj2 = j10.f30994a;
        q.d(obj2);
        return obj2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer v(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField("Retry-After");
        if (headerField == null) {
            if (httpURLConnection.getResponseCode() == 429) {
                return Integer.valueOf(((com.onesignal.core.internal.config.a) this.f23979c.a()).getHttpRetryAfterParseFailFallback());
            }
            return null;
        }
        com.onesignal.debug.internal.logging.a.d("HttpClient: Response Retry-After: " + headerField, null, 2, null);
        Integer numL = m.l(headerField);
        return Integer.valueOf(numL != null ? numL.intValue() : ((com.onesignal.core.internal.config.a) this.f23979c.a()).getHttpRetryAfterParseFailFallback());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer w(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField("OneSignal-Retry-Limit");
        if (headerField == null) {
            return null;
        }
        com.onesignal.debug.internal.logging.a.d("HttpClient: Response OneSignal-Retry-Limit: " + headerField, null, 2, null);
        return m.l(headerField);
    }

    @Override // R7.b
    public Object a(String str, com.onesignal.core.internal.http.impl.e eVar, Ab.d dVar) {
        return t(str, null, null, ((com.onesignal.core.internal.config.a) this.f23979c.a()).getHttpGetTimeout(), eVar, dVar);
    }

    @Override // R7.b
    public Object b(String str, JSONObject jSONObject, com.onesignal.core.internal.http.impl.e eVar, Ab.d dVar) {
        return t(str, "PUT", jSONObject, ((com.onesignal.core.internal.config.a) this.f23979c.a()).getHttpTimeout(), eVar, dVar);
    }

    @Override // R7.b
    public Object c(String str, com.onesignal.core.internal.http.impl.e eVar, Ab.d dVar) {
        return t(str, "DELETE", null, ((com.onesignal.core.internal.config.a) this.f23979c.a()).getHttpTimeout(), eVar, dVar);
    }

    @Override // R7.b
    public Object d(String str, JSONObject jSONObject, com.onesignal.core.internal.http.impl.e eVar, Ab.d dVar) {
        return t(str, "PATCH", jSONObject, ((com.onesignal.core.internal.config.a) this.f23979c.a()).getHttpTimeout(), eVar, dVar);
    }

    @Override // R7.b
    public Object e(String str, JSONObject jSONObject, com.onesignal.core.internal.http.impl.e eVar, Ab.d dVar) {
        return t(str, "POST", jSONObject, ((com.onesignal.core.internal.config.a) this.f23979c.a()).getHttpTimeout(), eVar, dVar);
    }
}
