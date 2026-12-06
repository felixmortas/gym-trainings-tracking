package com.onesignal.session.internal.outcomes.impl;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f25775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f25776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f25777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f25778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f25779e;

    public f(String outcomeId, k kVar, float f10, long j10, long j11) {
        q.g(outcomeId, "outcomeId");
        this.f25775a = outcomeId;
        this.f25776b = kVar;
        this.f25777c = f10;
        this.f25778d = j10;
        this.f25779e = j11;
    }

    public final String a() {
        return this.f25775a;
    }

    public final k b() {
        return this.f25776b;
    }

    public final long c() {
        return this.f25778d;
    }

    public final long d() {
        return this.f25779e;
    }

    public final float e() {
        return this.f25777c;
    }

    public final boolean f() {
        k kVar = this.f25776b;
        if (kVar != null) {
            return kVar.a() == null && this.f25776b.b() == null;
        }
        return true;
    }

    public final void g(long j10) {
        this.f25779e = j10;
    }

    public String toString() {
        return "OutcomeEventParams{outcomeId='" + this.f25775a + "', outcomeSource=" + this.f25776b + ", weight=" + this.f25777c + ", timestamp=" + this.f25779e + ", sessionTime=" + this.f25778d + '}';
    }
}
