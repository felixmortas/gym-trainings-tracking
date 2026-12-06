package p312x4;

import Rb.m;
import android.os.Build;
import io.sentry.ProfilingTraceData;
import io.sentry.clientreport.DiscardedEvent;
import io.sentry.protocol.App;
import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p286v4.Y;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f38193h = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f38194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EnumC0657c f38195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JSONArray f38196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f38197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f38198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f38199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Long f38200g;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f38201a = new a();

        private a() {
        }

        public static final c a(String str, String str2) {
            return new c(str, str2, (DefaultConstructorMarker) null);
        }

        public static final c b(Throwable th, EnumC0657c t10) {
            q.g(t10, "t");
            return new c(th, t10, (DefaultConstructorMarker) null);
        }

        public static final c c(JSONArray features) {
            q.g(features, "features");
            return new c(features, (DefaultConstructorMarker) null);
        }

        public static final c d(File file) {
            q.g(file, "file");
            return new c(file, (DefaultConstructorMarker) null);
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final EnumC0657c b(String str) {
            if (m.I(str, "crash_log_", false, 2, null)) {
                return EnumC0657c.CrashReport;
            }
            if (m.I(str, "shield_log_", false, 2, null)) {
                return EnumC0657c.CrashShield;
            }
            if (m.I(str, "thread_check_log_", false, 2, null)) {
                return EnumC0657c.ThreadCheck;
            }
            if (m.I(str, "analysis_log_", false, 2, null)) {
                return EnumC0657c.Analysis;
            }
            return m.I(str, "anr_log_", false, 2, null) ? EnumC0657c.AnrReport : EnumC0657c.Unknown;
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: x4.c$c, reason: collision with other inner class name */
    public enum EnumC0657c {
        Unknown,
        Analysis,
        AnrReport,
        CrashReport,
        CrashShield,
        ThreadCheck;

        /* JADX INFO: renamed from: x4.c$c$a */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f38209a;

            static {
                int[] iArr = new int[EnumC0657c.values().length];
                try {
                    iArr[EnumC0657c.Analysis.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC0657c.AnrReport.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC0657c.CrashReport.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC0657c.CrashShield.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC0657c.ThreadCheck.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f38209a = iArr;
            }
        }

        public final String b() {
            int i10 = a.f38209a[ordinal()];
            if (i10 == 1) {
                return "analysis_log_";
            }
            if (i10 == 2) {
                return "anr_log_";
            }
            if (i10 == 3) {
                return "crash_log_";
            }
            if (i10 != 4) {
                return i10 != 5 ? "Unknown" : "thread_check_log_";
            }
            return "shield_log_";
        }

        @Override // java.lang.Enum
        public String toString() {
            int i10 = a.f38209a[ordinal()];
            if (i10 == 1) {
                return "Analysis";
            }
            if (i10 == 2) {
                return "AnrReport";
            }
            if (i10 == 3) {
                return "CrashReport";
            }
            if (i10 != 4) {
                return i10 != 5 ? "Unknown" : "ThreadCheck";
            }
            return "CrashShield";
        }
    }

    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f38210a;

        static {
            int[] iArr = new int[EnumC0657c.values().length];
            try {
                iArr[EnumC0657c.Analysis.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0657c.AnrReport.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0657c.CrashReport.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC0657c.CrashShield.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC0657c.ThreadCheck.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f38210a = iArr;
        }
    }

    public /* synthetic */ c(File file, DefaultConstructorMarker defaultConstructorMarker) {
        this(file);
    }

    private final JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = this.f38196c;
            if (jSONArray != null) {
                jSONObject.put("feature_names", jSONArray);
            }
            Long l10 = this.f38200g;
            if (l10 != null) {
                jSONObject.put("timestamp", l10);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    private final JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ProfilingTraceData.JsonKeys.DEVICE_OS_VERSION, Build.VERSION.RELEASE);
            jSONObject.put(ProfilingTraceData.JsonKeys.DEVICE_MODEL, Build.MODEL);
            String str = this.f38197d;
            if (str != null) {
                jSONObject.put(App.JsonKeys.APP_VERSION, str);
            }
            Long l10 = this.f38200g;
            if (l10 != null) {
                jSONObject.put("timestamp", l10);
            }
            String str2 = this.f38198e;
            if (str2 != null) {
                jSONObject.put(DiscardedEvent.JsonKeys.REASON, str2);
            }
            String str3 = this.f38199f;
            if (str3 != null) {
                jSONObject.put("callstack", str3);
            }
            EnumC0657c enumC0657c = this.f38195b;
            if (enumC0657c != null) {
                jSONObject.put("type", enumC0657c);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    private final JSONObject e() {
        EnumC0657c enumC0657c = this.f38195b;
        int i10 = enumC0657c == null ? -1 : d.f38210a[enumC0657c.ordinal()];
        if (i10 == 1) {
            return c();
        }
        if (i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5) {
            return d();
        }
        return null;
    }

    public final void a() {
        k.d(this.f38194a);
    }

    public final int b(c data) {
        q.g(data, "data");
        Long l10 = this.f38200g;
        if (l10 == null) {
            return -1;
        }
        long jLongValue = l10.longValue();
        Long l11 = data.f38200g;
        if (l11 != null) {
            return q.j(l11.longValue(), jLongValue);
        }
        return 1;
    }

    public final boolean f() {
        EnumC0657c enumC0657c = this.f38195b;
        int i10 = enumC0657c == null ? -1 : d.f38210a[enumC0657c.ordinal()];
        if (i10 == 1) {
            return (this.f38196c == null || this.f38200g == null) ? false : true;
        }
        if (i10 != 2) {
            return ((i10 != 3 && i10 != 4 && i10 != 5) || this.f38199f == null || this.f38200g == null) ? false : true;
        }
        return (this.f38199f == null || this.f38198e == null || this.f38200g == null) ? false : true;
    }

    public final void g() {
        if (f()) {
            k.t(this.f38194a, toString());
        }
    }

    public String toString() {
        JSONObject jSONObjectE = e();
        if (jSONObjectE == null) {
            String string = new JSONObject().toString();
            q.f(string, "JSONObject().toString()");
            return string;
        }
        String string2 = jSONObjectE.toString();
        q.f(string2, "params.toString()");
        return string2;
    }

    public /* synthetic */ c(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    public /* synthetic */ c(Throwable th, EnumC0657c enumC0657c, DefaultConstructorMarker defaultConstructorMarker) {
        this(th, enumC0657c);
    }

    public /* synthetic */ c(JSONArray jSONArray, DefaultConstructorMarker defaultConstructorMarker) {
        this(jSONArray);
    }

    private c(JSONArray jSONArray) {
        this.f38195b = EnumC0657c.Analysis;
        this.f38200g = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        this.f38196c = jSONArray;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("analysis_log_");
        stringBuffer.append(String.valueOf(this.f38200g));
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        q.f(string, "StringBuffer()\n         …)\n            .toString()");
        this.f38194a = string;
    }

    private c(Throwable th, EnumC0657c enumC0657c) {
        this.f38195b = enumC0657c;
        this.f38197d = Y.w();
        this.f38198e = k.e(th);
        this.f38199f = k.h(th);
        this.f38200g = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(enumC0657c.b());
        stringBuffer.append(String.valueOf(this.f38200g));
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        q.f(string, "StringBuffer().append(t.…ppend(\".json\").toString()");
        this.f38194a = string;
    }

    private c(String str, String str2) {
        this.f38195b = EnumC0657c.AnrReport;
        this.f38197d = Y.w();
        this.f38198e = str;
        this.f38199f = str2;
        this.f38200g = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("anr_log_");
        stringBuffer.append(String.valueOf(this.f38200g));
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        q.f(string, "StringBuffer()\n         …)\n            .toString()");
        this.f38194a = string;
    }

    private c(File file) {
        String name = file.getName();
        q.f(name, "file.name");
        this.f38194a = name;
        this.f38195b = f38193h.b(name);
        JSONObject jSONObjectR = k.r(this.f38194a, true);
        if (jSONObjectR != null) {
            this.f38200g = Long.valueOf(jSONObjectR.optLong("timestamp", 0L));
            this.f38197d = jSONObjectR.optString(App.JsonKeys.APP_VERSION, null);
            this.f38198e = jSONObjectR.optString(DiscardedEvent.JsonKeys.REASON, null);
            this.f38199f = jSONObjectR.optString("callstack", null);
            this.f38196c = jSONObjectR.optJSONArray("feature_names");
        }
    }
}
