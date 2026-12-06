package com.onesignal.inAppMessages.internal;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements p023b8.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f24288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f24289b;

    public b(a msg, c actn) {
        q.g(msg, "msg");
        q.g(actn, "actn");
        this.f24288a = msg;
        this.f24289b = actn;
    }

    @Override // p023b8.b
    public p023b8.a getMessage() {
        return this.f24288a;
    }

    @Override // p023b8.b
    public p023b8.d getResult() {
        return this.f24289b;
    }
}
