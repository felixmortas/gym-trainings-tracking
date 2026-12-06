package B4;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;
import p312x4.k;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0015a f724d = new C0015a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Long f727c;

    /* JADX INFO: renamed from: B4.a$a, reason: collision with other inner class name */
    public static final class C0015a {
        public /* synthetic */ C0015a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0015a() {
        }
    }

    public a(String str) {
        this.f727c = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        this.f726b = str;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("error_log_");
        Long l10 = this.f727c;
        q.e(l10, "null cannot be cast to non-null type kotlin.Long");
        stringBuffer.append(l10.longValue());
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        q.f(string, "StringBuffer()\n         …)\n            .toString()");
        this.f725a = string;
    }

    public final void a() {
        k.d(this.f725a);
    }

    public final int b(a data) {
        q.g(data, "data");
        Long l10 = this.f727c;
        if (l10 == null) {
            return -1;
        }
        long jLongValue = l10.longValue();
        Long l11 = data.f727c;
        if (l11 != null) {
            return q.j(l11.longValue(), jLongValue);
        }
        return 1;
    }

    public final JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long l10 = this.f727c;
            if (l10 != null) {
                jSONObject.put("timestamp", l10);
            }
            jSONObject.put(DiagnosticsTracker.ERROR_MESSAGE_KEY, this.f726b);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public final boolean d() {
        return (this.f726b == null || this.f727c == null) ? false : true;
    }

    public final void e() {
        if (d()) {
            k.t(this.f725a, toString());
        }
    }

    public String toString() {
        JSONObject jSONObjectC = c();
        if (jSONObjectC == null) {
            return super.toString();
        }
        String string = jSONObjectC.toString();
        q.f(string, "params.toString()");
        return string;
    }

    public a(File file) {
        q.g(file, "file");
        String name = file.getName();
        q.f(name, "file.name");
        this.f725a = name;
        JSONObject jSONObjectR = k.r(name, true);
        if (jSONObjectR != null) {
            this.f727c = Long.valueOf(jSONObjectR.optLong("timestamp", 0L));
            this.f726b = jSONObjectR.optString(DiagnosticsTracker.ERROR_MESSAGE_KEY, null);
        }
    }
}
