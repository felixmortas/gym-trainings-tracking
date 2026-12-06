package com.onesignal.notifications.internal;

import androidx.core.app.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements com.onesignal.notifications.c, com.onesignal.notifications.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private String f25044A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.onesignal.common.threading.e f25045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f25046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f25047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f25048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f25049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f25050f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f25051g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f25052h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private JSONObject f25053i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f25054j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f25055k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f25056l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f25057m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f25058n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f25059o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f25060p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f25061q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f25062r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f25063s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private List f25064t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f25065u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private com.onesignal.notifications.a f25066v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f25067w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f25068x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f25069y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f25070z;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f25071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f25072b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f25073c;

        public a() {
            this(null, null, null, 7, null);
        }

        public a(String str, String str2, String str3) {
            this.f25071a = str;
            this.f25072b = str2;
            this.f25073c = str3;
        }

        public /* synthetic */ a(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(JSONObject payload, X7.a time) {
        this(null, payload, 0, time);
        q.g(payload, "payload");
        q.g(time, "time");
    }

    private final void D(JSONObject jSONObject, X7.a aVar) {
        try {
            JSONObject jSONObjectH = D8.e.f1614a.h(jSONObject);
            long currentTimeMillis = aVar.getCurrentTimeMillis();
            if (jSONObject.has("google.ttl")) {
                Y(jSONObject.optLong("google.sent_time", currentTimeMillis) / ((long) 1000));
                f0(jSONObject.optInt("google.ttl", 259200));
            } else if (jSONObject.has("hms.ttl")) {
                Y(jSONObject.optLong("hms.sent_time", currentTimeMillis) / ((long) 1000));
                f0(jSONObject.optInt("hms.ttl", 259200));
            } else {
                Y(currentTimeMillis / ((long) 1000));
                f0(259200);
            }
            V(com.onesignal.common.d.m(jSONObjectH, "i"));
            c0(com.onesignal.common.d.m(jSONObjectH, "ti"));
            d0(com.onesignal.common.d.m(jSONObjectH, "tn"));
            String string = jSONObject.toString();
            q.f(string, "toString(...)");
            X(string);
            G(com.onesignal.common.d.k(jSONObjectH, "a"));
            S(com.onesignal.common.d.m(jSONObjectH, "u"));
            L(com.onesignal.common.d.m(jSONObject, "alert"));
            e0(com.onesignal.common.d.m(jSONObject, "title"));
            Z(com.onesignal.common.d.m(jSONObject, "sicon"));
            K(com.onesignal.common.d.m(jSONObject, "bicon"));
            R(com.onesignal.common.d.m(jSONObject, "licon"));
            b0(com.onesignal.common.d.m(jSONObject, "sound"));
            O(com.onesignal.common.d.m(jSONObject, "grp"));
            P(com.onesignal.common.d.m(jSONObject, "grp_msg"));
            a0(com.onesignal.common.d.m(jSONObject, "bgac"));
            T(com.onesignal.common.d.m(jSONObject, "ledc"));
            String strM = com.onesignal.common.d.m(jSONObject, "vis");
            if (strM != null) {
                U(Integer.parseInt(strM));
            }
            N(com.onesignal.common.d.m(jSONObject, "from"));
            W(jSONObject.optInt("pri", 0));
            String strM2 = com.onesignal.common.d.m(jSONObject, "collapse_key");
            if (!q.b("do_not_collapse", strM2)) {
                M(strM2);
            }
            try {
                F();
            } catch (Throwable th) {
                com.onesignal.debug.internal.logging.a.e("Error assigning OSNotificationReceivedEvent.actionButtons values!", th);
            }
            try {
                J(jSONObject);
            } catch (Throwable th2) {
                com.onesignal.debug.internal.logging.a.e("Error assigning OSNotificationReceivedEvent.backgroundImageLayout values!", th2);
            }
        } catch (Throwable th3) {
            com.onesignal.debug.internal.logging.a.e("Error assigning OSNotificationReceivedEvent payload values!", th3);
        }
    }

    private final void F() throws JSONException {
        if (n() != null) {
            JSONObject jSONObjectN = n();
            q.d(jSONObjectN);
            if (jSONObjectN.has("actionButtons")) {
                JSONObject jSONObjectN2 = n();
                q.d(jSONObjectN2);
                JSONArray jSONArray = jSONObjectN2.getJSONArray("actionButtons");
                ArrayList arrayList = new ArrayList();
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i10);
                    q.d(jSONObject);
                    arrayList.add(new a(com.onesignal.common.d.m(jSONObject, "id"), com.onesignal.common.d.m(jSONObject, "text"), com.onesignal.common.d.m(jSONObject, "icon")));
                }
                E(arrayList);
                JSONObject jSONObjectN3 = n();
                q.d(jSONObjectN3);
                jSONObjectN3.remove("actionId");
                JSONObject jSONObjectN4 = n();
                q.d(jSONObjectN4);
                jSONObjectN4.remove("actionButtons");
            }
        }
    }

    private final void J(JSONObject jSONObject) {
        String strM = com.onesignal.common.d.m(jSONObject, "bg_img");
        if (strM != null) {
            JSONObject jSONObject2 = new JSONObject(strM);
            I(new com.onesignal.notifications.a(com.onesignal.common.d.m(jSONObject2, "img"), com.onesignal.common.d.m(jSONObject2, "tc"), com.onesignal.common.d.m(jSONObject2, "bc")));
        }
    }

    public long A() {
        return this.f25069y;
    }

    public int B() {
        return this.f25070z;
    }

    public final boolean C() {
        return f() != 0;
    }

    public void E(List list) {
        this.f25064t = list;
    }

    public void G(JSONObject jSONObject) {
        this.f25053i = jSONObject;
    }

    public void H(int i10) {
        this.f25047c = i10;
    }

    public void I(com.onesignal.notifications.a aVar) {
        this.f25066v = aVar;
    }

    public void K(String str) {
        this.f25056l = str;
    }

    public void L(String str) {
        this.f25052h = str;
    }

    public void M(String str) {
        this.f25067w = str;
    }

    public void N(String str) {
        this.f25065u = str;
    }

    public void O(String str) {
        this.f25062r = str;
    }

    public void P(String str) {
        this.f25063s = str;
    }

    public void Q(List list) {
        this.f25046b = list;
    }

    public void R(String str) {
        this.f25055k = str;
    }

    public void S(String str) {
        this.f25058n = str;
    }

    public void T(String str) {
        this.f25060p = str;
    }

    public void U(int i10) {
        this.f25061q = i10;
    }

    public void V(String str) {
        this.f25048d = str;
    }

    public void W(int i10) {
        this.f25068x = i10;
    }

    public void X(String str) {
        q.g(str, "<set-?>");
        this.f25044A = str;
    }

    public void Y(long j10) {
        this.f25069y = j10;
    }

    public void Z(String str) {
        this.f25054j = str;
    }

    @Override // com.onesignal.notifications.c
    public int a() {
        return this.f25068x;
    }

    public void a0(String str) {
        this.f25057m = str;
    }

    @Override // com.onesignal.notifications.c
    public int b() {
        return this.f25061q;
    }

    public void b0(String str) {
        this.f25059o = str;
    }

    @Override // com.onesignal.notifications.c
    public String c() {
        return this.f25062r;
    }

    public void c0(String str) {
        this.f25050f = str;
    }

    @Override // com.onesignal.notifications.c
    public String d() {
        return this.f25058n;
    }

    public void d0(String str) {
        this.f25049e = str;
    }

    @Override // com.onesignal.notifications.c
    public String e() {
        return this.f25057m;
    }

    public void e0(String str) {
        this.f25051g = str;
    }

    @Override // com.onesignal.notifications.c
    public int f() {
        return this.f25047c;
    }

    public void f0(int i10) {
        this.f25070z = i10;
    }

    @Override // com.onesignal.notifications.c
    public String g() {
        return this.f25055k;
    }

    @Override // com.onesignal.notifications.c
    public String getTitle() {
        return this.f25051g;
    }

    @Override // com.onesignal.notifications.c
    public String h() {
        return this.f25065u;
    }

    @Override // com.onesignal.notifications.c
    public String i() {
        return this.f25056l;
    }

    @Override // com.onesignal.notifications.c
    public String j() {
        return this.f25067w;
    }

    @Override // com.onesignal.notifications.c
    public String k() {
        return this.f25060p;
    }

    @Override // com.onesignal.notifications.c
    public String l() {
        return this.f25044A;
    }

    @Override // com.onesignal.notifications.c
    public String m() {
        return this.f25048d;
    }

    @Override // com.onesignal.notifications.c
    public JSONObject n() {
        return this.f25053i;
    }

    @Override // com.onesignal.notifications.b
    public void o() {
        this.f25045a.b(Boolean.TRUE);
    }

    @Override // com.onesignal.notifications.c
    public String p() {
        return this.f25050f;
    }

    @Override // com.onesignal.notifications.c
    public String q() {
        return this.f25059o;
    }

    @Override // com.onesignal.notifications.c
    public String r() {
        return this.f25063s;
    }

    @Override // com.onesignal.notifications.c
    public String s() {
        return this.f25054j;
    }

    @Override // com.onesignal.notifications.c
    public List t() {
        return this.f25046b;
    }

    public String toString() {
        return "OSNotification{notificationExtender=" + ((Object) null) + ", groupedNotifications=" + t() + ", androidNotificationId=" + f() + ", notificationId='" + m() + "', templateName='" + w() + "', templateId='" + p() + "', title='" + getTitle() + "', body='" + v() + "', additionalData=" + n() + ", smallIcon='" + s() + "', largeIcon='" + g() + "', bigPicture='" + i() + "', smallIconAccentColor='" + e() + "', launchURL='" + d() + "', sound='" + q() + "', ledColor='" + k() + "', lockScreenVisibility=" + b() + ", groupKey='" + c() + "', groupMessage='" + r() + "', actionButtons=" + u() + ", fromProjectNumber='" + h() + "', backgroundImageLayout=" + x() + ", collapseId='" + j() + "', priority=" + a() + ", rawPayload='" + l() + "'}";
    }

    @Override // com.onesignal.notifications.c
    public List u() {
        return this.f25064t;
    }

    @Override // com.onesignal.notifications.c
    public String v() {
        return this.f25052h;
    }

    @Override // com.onesignal.notifications.c
    public String w() {
        return this.f25049e;
    }

    public com.onesignal.notifications.a x() {
        return this.f25066v;
    }

    public final com.onesignal.common.threading.e y() {
        return this.f25045a;
    }

    public final l.f z() {
        return null;
    }

    public c(List<c> list, JSONObject jsonPayload, int i10, X7.a time) {
        q.g(jsonPayload, "jsonPayload");
        q.g(time, "time");
        this.f25045a = new com.onesignal.common.threading.e();
        this.f25061q = 1;
        this.f25044A = "";
        D(jsonPayload, time);
        Q(list);
        H(i10);
    }
}
