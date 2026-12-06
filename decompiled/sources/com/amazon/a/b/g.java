package com.amazon.a.b;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f17983a = "license";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f17984b = "customerId";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f17985c = "deviceId";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f17986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f17987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f17988f;

    public g(Map<String, String> map) throws com.amazon.a.a.n.a.a.g {
        if (map == null) {
            throw com.amazon.a.a.n.a.a.g.d();
        }
        this.f17986d = a(f17983a, map);
        this.f17987e = a(f17984b, map);
        this.f17988f = a(f17985c, map);
    }

    private String a(String str, Map<String, String> map) throws com.amazon.a.a.n.a.a.g {
        String str2 = map.get(str);
        if (a(str2)) {
            throw com.amazon.a.a.n.a.a.g.a(str);
        }
        return str2;
    }

    public String b() {
        return this.f17988f;
    }

    public String c() {
        return this.f17986d;
    }

    private boolean a(String str) {
        return str == null || str.length() == 0;
    }

    public String a() {
        return this.f17987e;
    }
}
