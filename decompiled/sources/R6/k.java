package R6;

import S5.AbstractC0903o;
import S5.AbstractC0905q;
import S5.C0907t;
import X5.m;
import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f6485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f6486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f6487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f6488g;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f6489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f6490b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f6491c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f6492d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f6493e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f6494f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f6495g;

        public k a() {
            return new k(this.f6490b, this.f6489a, this.f6491c, this.f6492d, this.f6493e, this.f6494f, this.f6495g);
        }

        public b b(String str) {
            this.f6489a = AbstractC0905q.g(str, "ApiKey must be set.");
            return this;
        }

        public b c(String str) {
            this.f6490b = AbstractC0905q.g(str, "ApplicationId must be set.");
            return this;
        }

        public b d(String str) {
            this.f6493e = str;
            return this;
        }

        public b e(String str) {
            this.f6495g = str;
            return this;
        }
    }

    public static k a(Context context) {
        C0907t c0907t = new C0907t(context);
        String strA = c0907t.a("google_app_id");
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return new k(strA, c0907t.a("google_api_key"), c0907t.a("firebase_database_url"), c0907t.a("ga_trackingId"), c0907t.a("gcm_defaultSenderId"), c0907t.a("google_storage_bucket"), c0907t.a("project_id"));
    }

    public String b() {
        return this.f6482a;
    }

    public String c() {
        return this.f6483b;
    }

    public String d() {
        return this.f6486e;
    }

    public String e() {
        return this.f6488g;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return AbstractC0903o.a(this.f6483b, kVar.f6483b) && AbstractC0903o.a(this.f6482a, kVar.f6482a) && AbstractC0903o.a(this.f6484c, kVar.f6484c) && AbstractC0903o.a(this.f6485d, kVar.f6485d) && AbstractC0903o.a(this.f6486e, kVar.f6486e) && AbstractC0903o.a(this.f6487f, kVar.f6487f) && AbstractC0903o.a(this.f6488g, kVar.f6488g);
    }

    public int hashCode() {
        return AbstractC0903o.b(this.f6483b, this.f6482a, this.f6484c, this.f6485d, this.f6486e, this.f6487f, this.f6488g);
    }

    public String toString() {
        return AbstractC0903o.c(this).a("applicationId", this.f6483b).a("apiKey", this.f6482a).a("databaseUrl", this.f6484c).a("gcmSenderId", this.f6486e).a("storageBucket", this.f6487f).a("projectId", this.f6488g).toString();
    }

    private k(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        AbstractC0905q.o(!m.a(str), "ApplicationId must be set.");
        this.f6483b = str;
        this.f6482a = str2;
        this.f6484c = str3;
        this.f6485d = str4;
        this.f6486e = str5;
        this.f6487f = str6;
        this.f6488g = str7;
    }
}
