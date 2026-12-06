package com.onesignal.user.internal.customEvents.impl;

import com.onesignal.common.d;
import io.sentry.ProfilingTraceData;
import io.sentry.protocol.App;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f25947g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f25948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f25949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f25950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f25951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f25952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f25953f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public c(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f25948a = str;
        this.f25949b = str2;
        this.f25950c = str3;
        this.f25951d = str4;
        this.f25952e = str5;
        this.f25953f = str6;
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        d.g(jSONObject, "sdk", this.f25949b);
        d.g(jSONObject, App.JsonKeys.APP_VERSION, this.f25950c);
        d.g(jSONObject, "type", this.f25951d);
        d.g(jSONObject, "device_type", this.f25948a);
        d.g(jSONObject, ProfilingTraceData.JsonKeys.DEVICE_MODEL, this.f25952e);
        d.g(jSONObject, "device_os", this.f25953f);
        return jSONObject;
    }

    public String toString() {
        String string = a().toString();
        q.f(string, "toString(...)");
        return string;
    }
}
