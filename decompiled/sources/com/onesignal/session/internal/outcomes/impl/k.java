package com.onesignal.session.internal.outcomes.impl;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private l f25864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l f25865b;

    public k(l lVar, l lVar2) {
        this.f25864a = lVar;
        this.f25865b = lVar2;
    }

    public final l a() {
        return this.f25864a;
    }

    public final l b() {
        return this.f25865b;
    }

    public final k c(l lVar) {
        this.f25864a = lVar;
        return this;
    }

    public final k d(l lVar) {
        this.f25865b = lVar;
        return this;
    }

    public String toString() {
        return "OutcomeSource{directBody=" + this.f25864a + ", indirectBody=" + this.f25865b + '}';
    }
}
