package com.onesignal.common.modeling;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f23696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f23697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f23698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f23699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f23700e;

    public h(g model, String path, String property, Object obj, Object obj2) {
        q.g(model, "model");
        q.g(path, "path");
        q.g(property, "property");
        this.f23696a = model;
        this.f23697b = path;
        this.f23698c = property;
        this.f23699d = obj;
        this.f23700e = obj2;
    }

    public final g a() {
        return this.f23696a;
    }

    public final Object b() {
        return this.f23700e;
    }

    public final Object c() {
        return this.f23699d;
    }

    public final String d() {
        return this.f23697b;
    }

    public final String e() {
        return this.f23698c;
    }
}
