package com.amazon.a.a.j;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f17641a = "RESPONSE";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f17642b = "RESET_OFFSET";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f17643d = "RECEIPT_STRING";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f17644e = "KIWI_EXECUTION_RESULT_CODE";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f17645f = "RECEIPT_DELIVERED";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f17646g = "PURCHASE_REQUEST_ID";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f17647h = "userId";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final /* synthetic */ boolean f17648i = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, Object> f17649c = new HashMap();

    public Object a(String str) {
        return this.f17649c.get(str);
    }

    public boolean b(String str) {
        return this.f17649c.containsKey(str);
    }

    public Object c(String str) {
        return this.f17649c.remove(str);
    }

    public void a(String str, Object obj) {
        this.f17649c.put(str, obj);
    }

    public Object b() {
        return this.f17649c.get(f17641a);
    }

    public void c() {
        this.f17649c.remove(f17641a);
    }

    public boolean a(Class cls) {
        return b(f17641a) && a(f17641a).getClass().equals(cls);
    }

    public void a() {
        this.f17649c.clear();
    }

    public void a(Object obj) {
        if (!f17648i && obj == null) {
            throw new AssertionError();
        }
        this.f17649c.put(f17641a, obj);
    }
}
