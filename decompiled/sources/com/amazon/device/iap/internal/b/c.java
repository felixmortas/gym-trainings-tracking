package com.amazon.device.iap.internal.b;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f18256a = "KEY_TIMESTAMP";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f18257b = "KEY_REQUEST_ID";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f18258c = "KEY_USER_ID";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f18259d = "KEY_RECEIPT_STRING";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f18260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f18261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f18262g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f18263h;

    public c(String str, String str2, String str3, long j10) {
        this.f18260e = str;
        this.f18261f = str2;
        this.f18263h = str3;
        this.f18262g = j10;
    }

    public String a() {
        return this.f18260e;
    }

    public String b() {
        return this.f18263h;
    }

    public String c() {
        return this.f18261f;
    }

    public long d() {
        return this.f18262g;
    }

    public String e() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(f18258c, this.f18260e);
        jSONObject.put(f18259d, this.f18261f);
        jSONObject.put(f18257b, this.f18263h);
        jSONObject.put(f18256a, this.f18262g);
        return jSONObject.toString();
    }

    public static c a(String str) throws b {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new c(jSONObject.getString(f18258c), jSONObject.getString(f18259d), jSONObject.getString(f18257b), jSONObject.getLong(f18256a));
        } catch (Throwable th) {
            throw new b("Input invalid for PendingReceipt Object:" + str, th);
        }
    }
}
