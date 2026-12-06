package com.onesignal.inAppMessages.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f24531d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f24532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f24533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f24534c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public f(JSONObject json) throws JSONException {
        q.g(json, "json");
        String string = json.getString("name");
        q.f(string, "getString(...)");
        this.f24532a = string;
        this.f24533b = json.has("weight") ? (float) json.getDouble("weight") : 0.0f;
        this.f24534c = json.has("unique") && json.getBoolean("unique");
    }

    public final String a() {
        return this.f24532a;
    }

    public final float b() {
        return this.f24533b;
    }

    public final boolean c() {
        return this.f24534c;
    }

    public String toString() {
        return "OSInAppMessageOutcome{name='" + this.f24532a + "', weight=" + this.f24533b + ", unique=" + this.f24534c + '}';
    }
}
