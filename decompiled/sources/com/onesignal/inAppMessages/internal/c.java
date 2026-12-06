package com.onesignal.inAppMessages.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements p023b8.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f24344k = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f24345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f24346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p023b8.k f24347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f24348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f24349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f24350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f24351g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private i f24352h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f24353i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f24354j;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public c(JSONObject json, p134j8.a promptFactory) throws JSONException {
        q.g(json, "json");
        q.g(promptFactory, "promptFactory");
        this.f24350f = new ArrayList();
        this.f24351g = new ArrayList();
        this.f24345a = json.optString("id", null);
        this.f24346b = json.optString("name", null);
        this.f24348d = json.optString("url", null);
        this.f24349e = json.optString("pageId", null);
        l(p023b8.k.Companion.a(json.optString("url_target", null)));
        if (b() == null) {
            l(p023b8.k.IN_APP_WEBVIEW);
        }
        this.f24354j = json.optBoolean("close", true);
        if (json.has("outcomes")) {
            i(json);
        }
        if (json.has("tags")) {
            JSONObject jSONObject = json.getJSONObject("tags");
            q.f(jSONObject, "getJSONObject(...)");
            this.f24352h = new i(jSONObject);
        }
        if (json.has("prompts")) {
            j(json, promptFactory);
        }
    }

    private final void i(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONArray("outcomes");
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            List list = this.f24350f;
            Object obj = jSONArray.get(i10);
            q.e(obj, "null cannot be cast to non-null type org.json.JSONObject");
            list.add(new f((JSONObject) obj));
        }
    }

    private final void j(JSONObject jSONObject, p134j8.a aVar) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONArray("prompts");
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            String string = jSONArray.getString(i10);
            q.d(string);
            com.onesignal.inAppMessages.internal.prompt.impl.b bVarA = aVar.a(string);
            if (bVarA != null) {
                this.f24351g.add(bVarA);
            }
        }
    }

    @Override // p023b8.d
    public String a() {
        return this.f24346b;
    }

    @Override // p023b8.d
    public p023b8.k b() {
        return this.f24347c;
    }

    @Override // p023b8.d
    public boolean c() {
        return this.f24354j;
    }

    public final String d() {
        return this.f24345a;
    }

    public final List e() {
        return this.f24350f;
    }

    public final List f() {
        return this.f24351g;
    }

    public final i g() {
        return this.f24352h;
    }

    @Override // p023b8.d
    public String getUrl() {
        return this.f24348d;
    }

    public final boolean h() {
        return this.f24353i;
    }

    public final void k(boolean z10) {
        this.f24353i = z10;
    }

    public void l(p023b8.k kVar) {
        this.f24347c = kVar;
    }
}
