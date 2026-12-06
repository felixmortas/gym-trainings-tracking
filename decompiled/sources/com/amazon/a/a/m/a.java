package com.amazon.a.a.m;

import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends com.amazon.a.a.e.a<a> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f17671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Date f17672c;

    public a(Object obj, Date date) {
        this.f17671b = obj;
        this.f17672c = date;
    }

    @Override // com.amazon.a.a.e.a
    public final Date a() {
        return this.f17672c;
    }

    public final Object h() {
        return this.f17671b;
    }
}
