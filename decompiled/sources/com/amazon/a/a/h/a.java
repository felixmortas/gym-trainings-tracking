package com.amazon.a.a.h;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f17559a = "name";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f17560b = "time";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f17561c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, String> f17562d;

    public a(String str) {
        HashMap map = new HashMap();
        this.f17562d = map;
        map.put("name", str);
        map.put(f17560b, String.valueOf(System.currentTimeMillis()));
    }

    public a a(String str, String str2) {
        this.f17562d.put(str, str2);
        return this;
    }

    public String toString() {
        return "Metric: [" + this.f17562d.toString() + "]";
    }

    public Map<String, String> a() {
        return this.f17562d;
    }
}
