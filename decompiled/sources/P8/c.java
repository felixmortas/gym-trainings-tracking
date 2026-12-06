package P8;

import Rb.m;
import android.util.Log;
import java.time.Duration;
import java.util.Collection;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p026bb.u;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f5833a = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(String apiBaseUrl, String appId) {
            q.g(apiBaseUrl, "apiBaseUrl");
            q.g(appId, "appId");
            return apiBaseUrl + "sdk/log?app_id=" + appId;
        }

        private a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f5834a = new b();

        /* JADX INFO: Access modifiers changed from: private */
        static final class a implements p068eb.f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final p068eb.f f5835a;

            public a(p068eb.f delegate) {
                q.g(delegate, "delegate");
                this.f5835a = delegate;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void b(Ya.e eVar, a this$0) {
                q.g(this$0, "this$0");
                if (eVar.g()) {
                    Log.d("OneSignalOtel", "OTEL export response received: success");
                    return;
                }
                Throwable thE = eVar.e();
                Log.e("OneSignalOtel", "OTEL export response received: failed - " + this$0.d(thE), thE);
            }

            private final String d(Throwable th) {
                String str;
                if (th == null) {
                    return "unknown";
                }
                try {
                    String name = th.getClass().getName();
                    q.f(name, "getName(...)");
                    if (!m.w(name, "FailedExportException$HttpExportException", false, 2, null)) {
                        String message = th.getMessage();
                        return message == null ? "unknown" : message;
                    }
                    Object objInvoke = th.getClass().getMethod("getResponse", new Class[0]).invoke(th, new Object[0]);
                    if (objInvoke == null) {
                        String message2 = th.getMessage();
                        return message2 == null ? "unknown" : message2;
                    }
                    Object objInvoke2 = objInvoke.getClass().getMethod("statusCode", new Class[0]).invoke(objInvoke, new Object[0]);
                    Object objInvoke3 = objInvoke.getClass().getMethod("statusMessage", new Class[0]).invoke(objInvoke, new Object[0]);
                    Object objInvoke4 = objInvoke.getClass().getMethod("responseBody", new Class[0]).invoke(objInvoke, new Object[0]);
                    byte[] bArr = objInvoke4 instanceof byte[] ? (byte[]) objInvoke4 : null;
                    String strR = bArr != null ? m.r(bArr) : null;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("status=");
                    sb2.append(objInvoke2);
                    sb2.append(" message=");
                    sb2.append(objInvoke3);
                    if (strR == null || m.b0(strR)) {
                        str = "";
                    } else {
                        str = " body=" + strR;
                    }
                    sb2.append(str);
                    return sb2.toString();
                } catch (Throwable unused) {
                    String message3 = th.getMessage();
                    return message3 == null ? "unknown" : message3;
                }
            }

            @Override // p068eb.f
            public Ya.e D(Collection logs) {
                q.g(logs, "logs");
                Log.d("OneSignalOtel", "OTEL export request sent to backend. count=" + logs.size());
                final Ya.e eVarD = this.f5835a.D(logs);
                eVarD.n(new Runnable() { // from class: P8.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.b.a.b(eVarD, this);
                    }
                });
                q.d(eVarD);
                return eVarD;
            }

            @Override // p068eb.f
            public Ya.e shutdown() {
                Ya.e eVarShutdown = this.f5835a.shutdown();
                q.f(eVarShutdown, "shutdown(...)");
                return eVarShutdown;
            }
        }

        private b() {
        }

        public final p068eb.f a(p068eb.f delegate) {
            q.g(delegate, "delegate");
            return new a(delegate);
        }
    }

    /* JADX INFO: renamed from: P8.c$c, reason: collision with other inner class name */
    public static final class C0127c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0127c f5836a = new C0127c();

        private C0127c() {
        }

        public final p068eb.f a(Map extraHttpHeaders, String appId, String apiBaseUrl, boolean z10) {
            q.g(extraHttpHeaders, "extraHttpHeaders");
            q.g(appId, "appId");
            q.g(apiBaseUrl, "apiBaseUrl");
            p068eb.f fVarA = d.f5837a.a(extraHttpHeaders, c.f5833a.a(apiBaseUrl, appId));
            return z10 ? b.f5834a.a(fVarA) : fVarA;
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f5837a = new d();

        private d() {
        }

        public final p068eb.f a(Map headers, String endpoint) {
            q.g(headers, "headers");
            q.g(endpoint, "endpoint");
            Qa.e eVarA = Qa.b.a();
            for (Map.Entry entry : headers.entrySet()) {
                eVarA.a((String) entry.getKey(), (String) entry.getValue());
            }
            eVarA.c(endpoint).e(Duration.ofSeconds(10L));
            Qa.b bVarB = eVarA.b();
            q.f(bVarB, "build(...)");
            return bVarB;
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f5838a = new e();

        private e() {
        }

        public final u a(p228qb.c resource, Map extraHttpHeaders, String appId, String apiBaseUrl, boolean z10) {
            q.g(resource, "resource");
            q.g(extraHttpHeaders, "extraHttpHeaders");
            q.g(appId, "appId");
            q.g(apiBaseUrl, "apiBaseUrl");
            u uVarB = u.j().d(resource).a(g.f5842a.a(C0127c.f5836a.a(extraHttpHeaders, appId, apiBaseUrl, z10))).c(new P8.a(f.f5841a)).b();
            q.f(uVarB, "build(...)");
            return uVarB;
        }
    }
}
