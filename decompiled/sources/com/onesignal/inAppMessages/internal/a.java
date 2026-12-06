package com.onesignal.inAppMessages.internal;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p306wb.AbstractC2399p;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements p023b8.a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0420a f24275m = new C0420a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f24276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map f24277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f24278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Set f24279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h f24280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private double f24281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f24282g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f24283h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f24284i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Date f24285j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f24286k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f24287l;

    /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.a$a, reason: collision with other inner class name */
    public static final class C0420a {
        public /* synthetic */ C0420a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0420a() {
        }
    }

    public a(String messageId, X7.a time) {
        q.g(messageId, "messageId");
        q.g(time, "time");
        this.f24276a = messageId;
        this.f24277b = L.h();
        this.f24278c = AbstractC2399p.k();
        this.f24279d = new LinkedHashSet();
        this.f24280e = new h(time);
    }

    private final Date m(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("end_time");
            q.d(string);
            if (q.b(string, "null")) {
                return null;
            }
            try {
                return com.onesignal.common.a.f23645a.a().parse(string);
            } catch (ParseException e10) {
                e10.printStackTrace();
                return null;
            }
        } catch (JSONException unused) {
        }
    }

    private final ArrayList n(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONArray jSONArray2 = jSONArray.getJSONArray(i10);
            ArrayList arrayList2 = new ArrayList();
            int length2 = jSONArray2.length();
            for (int i11 = 0; i11 < length2; i11++) {
                JSONObject jSONObject = jSONArray2.getJSONObject(i11);
                q.f(jSONObject, "getJSONObject(...)");
                arrayList2.add(new m(jSONObject));
            }
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    private final HashMap o(JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObject2 = jSONObject.getJSONObject(next);
            HashMap map2 = new HashMap();
            Iterator<String> itKeys2 = jSONObject2.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                q.d(next2);
                String string = jSONObject2.getString(next2);
                q.f(string, "getString(...)");
                map2.put(next2, string);
            }
            q.d(next);
            map.put(next, map2);
        }
        return map;
    }

    @Override // p023b8.a
    public String a() {
        return this.f24276a;
    }

    public final void b(String clickId) {
        q.g(clickId, "clickId");
        this.f24279d.add(clickId);
    }

    public final void c() {
        this.f24279d.clear();
    }

    public final Set d() {
        return this.f24279d;
    }

    public final h e() {
        return this.f24280e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !q.b(a.class, obj.getClass())) {
            return false;
        }
        return q.b(a(), ((a) obj).a());
    }

    public final List f() {
        return this.f24278c;
    }

    public final Map g() {
        return this.f24277b;
    }

    public final boolean h(String clickId) {
        q.g(clickId, "clickId");
        return !this.f24279d.contains(clickId);
    }

    public int hashCode() {
        return a().hashCode();
    }

    public final boolean i() {
        return this.f24282g;
    }

    public final boolean j() {
        if (this.f24285j == null) {
            return false;
        }
        Date date = new Date();
        Date date2 = this.f24285j;
        q.d(date2);
        return date2.before(date);
    }

    public final boolean k() {
        return this.f24286k;
    }

    public final boolean l() {
        return this.f24283h;
    }

    public final void p(String clickId) {
        q.g(clickId, "clickId");
        this.f24279d.remove(clickId);
    }

    public final void q(double d10) {
        this.f24281f = d10;
    }

    public final void r(boolean z10) {
        this.f24282g = z10;
    }

    public final void s(boolean z10) {
        this.f24283h = z10;
    }

    public final boolean t() {
        if (this.f24284i) {
            return false;
        }
        this.f24284i = true;
        return true;
    }

    public String toString() {
        return "OSInAppMessage{messageId='" + a() + "', variants=" + this.f24277b + ", triggers=" + this.f24278c + ", clickedClickIds=" + this.f24279d + ", redisplayStats=" + this.f24280e + ", displayDuration=" + this.f24281f + ", displayedInSession=" + this.f24282g + ", triggerChanged=" + this.f24283h + ", actionTaken=" + this.f24284i + ", isPreview=" + this.f24286k + ", endTime=" + this.f24285j + ", hasLiquid=" + this.f24287l + '}';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(boolean z10, X7.a time) {
        this("", time);
        q.g(time, "time");
        this.f24286k = z10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(String messageId, Set<String> clickIds, boolean z10, h redisplayStats, X7.a time) {
        this(messageId, time);
        q.g(messageId, "messageId");
        q.g(clickIds, "clickIds");
        q.g(redisplayStats, "redisplayStats");
        q.g(time, "time");
        this.f24279d = AbstractC2399p.I0(clickIds);
        this.f24282g = z10;
        this.f24280e = redisplayStats;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(JSONObject json, X7.a time) throws JSONException {
        q.g(json, "json");
        q.g(time, "time");
        String string = json.getString("id");
        q.f(string, "getString(...)");
        this(string, time);
        JSONObject jSONObject = json.getJSONObject("variants");
        q.f(jSONObject, "getJSONObject(...)");
        this.f24277b = o(jSONObject);
        JSONArray jSONArray = json.getJSONArray("triggers");
        q.f(jSONArray, "getJSONArray(...)");
        this.f24278c = n(jSONArray);
        this.f24285j = m(json);
        if (json.has("has_liquid")) {
            this.f24287l = json.getBoolean("has_liquid");
        }
        if (json.has("redisplay")) {
            JSONObject jSONObject2 = json.getJSONObject("redisplay");
            q.f(jSONObject2, "getJSONObject(...)");
            this.f24280e = new h(jSONObject2, time);
        }
    }
}
