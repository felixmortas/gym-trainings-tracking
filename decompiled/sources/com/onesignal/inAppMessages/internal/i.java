package com.onesignal.inAppMessages.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f24545c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f24546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private JSONArray f24547b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public i(JSONObject json) {
        q.g(json, "json");
        this.f24546a = json.has("adds") ? json.getJSONObject("adds") : null;
        this.f24547b = json.has("removes") ? json.getJSONArray("removes") : null;
    }

    public final JSONObject a() {
        return this.f24546a;
    }

    public final JSONArray b() {
        return this.f24547b;
    }

    public String toString() {
        return "OSInAppMessageTag{adds=" + this.f24546a + ", removes=" + this.f24547b + '}';
    }
}
