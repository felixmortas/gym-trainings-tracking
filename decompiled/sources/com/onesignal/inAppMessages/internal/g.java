package com.onesignal.inAppMessages.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f24535c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f24536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24537b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public g(JSONObject jsonObject) {
        q.g(jsonObject, "jsonObject");
        this.f24536a = jsonObject.optString("pageId", null);
        this.f24537b = jsonObject.optString("pageIndex", null);
    }

    public final String a() {
        return this.f24536a;
    }
}
