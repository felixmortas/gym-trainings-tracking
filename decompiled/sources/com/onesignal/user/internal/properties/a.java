package com.onesignal.user.internal.properties;

import com.onesignal.common.modeling.f;
import com.onesignal.common.modeling.g;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends g {

    /* JADX INFO: renamed from: com.onesignal.user.internal.properties.a$a, reason: collision with other inner class name */
    static final class C0478a extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0478a f26159a = new C0478a();

        C0478a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "US";
        }
    }

    static final class b extends r implements Function0 {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final f invoke() {
            return new f(a.this, "tags");
        }
    }

    public a() {
        super(null, null, 3, null);
    }

    public final void X0(String value) {
        q.g(value, "value");
        g.T0(this, "country", value, null, false, 12, null);
    }

    public final void Y0(String str) {
        g.R0(this, "language", str, null, false, 12, null);
    }

    public final void Z0(Float f10) {
        g.K0(this, "locationAccuracy", f10, null, false, 12, null);
    }

    public final void a1(Boolean bool) {
        g.G0(this, "locationBackground", bool, null, false, 12, null);
    }

    public final void b1(Double d10) {
        g.I0(this, "locationLatitude", d10, null, false, 12, null);
    }

    public final void c1(Double d10) {
        g.I0(this, "locationLongitude", d10, null, false, 12, null);
    }

    @Override // com.onesignal.common.modeling.g
    protected g d(String property, JSONObject jsonObject) throws JSONException {
        q.g(property, "property");
        q.g(jsonObject, "jsonObject");
        if (!q.b(property, "tags")) {
            return null;
        }
        f fVar = new f(this, "tags");
        Iterator<String> itKeys = jsonObject.keys();
        q.f(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            q.d(next);
            String string = jsonObject.getString(next);
            q.f(string, "getString(...)");
            g.T0(fVar, next, string, null, false, 12, null);
        }
        return fVar;
    }

    public final void d1(Long l10) {
        g.P0(this, "locationTimestamp", l10, null, false, 12, null);
    }

    public final void e1(Integer num) {
        g.M0(this, "locationType", num, null, false, 12, null);
    }

    public final void f1(String value) {
        q.g(value, "value");
        g.T0(this, "onesignalId", value, null, false, 12, null);
    }

    public final void g1(String str) {
        g.R0(this, "timezone", str, null, false, 12, null);
    }

    public final String getCountry() {
        return j0("country", C0478a.f26159a);
    }

    public final String getLanguage() {
        return g.i0(this, "language", null, 2, null);
    }

    public final Float getLocationAccuracy() {
        return g.a0(this, "locationAccuracy", null, 2, null);
    }

    public final Boolean getLocationBackground() {
        return g.W(this, "locationBackground", null, 2, null);
    }

    public final Double getLocationLatitude() {
        return g.Y(this, "locationLatitude", null, 2, null);
    }

    public final Double getLocationLongitude() {
        return g.Y(this, "locationLongitude", null, 2, null);
    }

    public final Long getLocationTimestamp() {
        return g.f0(this, "locationTimestamp", null, 2, null);
    }

    public final Integer getLocationType() {
        return g.c0(this, "locationType", null, 2, null);
    }

    public final String getOnesignalId() {
        return g.k0(this, "onesignalId", null, 2, null);
    }

    public final f getTags() {
        return R("tags", new b());
    }

    public final String getTimezone() {
        return g.i0(this, "timezone", null, 2, null);
    }
}
