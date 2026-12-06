package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: renamed from: com.google.common.collect.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C1767w extends AbstractC1750e implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f23215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f23216b;

    C1767w(Object obj, Object obj2) {
        this.f23215a = obj;
        this.f23216b = obj2;
    }

    @Override // com.google.common.collect.AbstractC1750e, java.util.Map.Entry
    public final Object getKey() {
        return this.f23215a;
    }

    @Override // com.google.common.collect.AbstractC1750e, java.util.Map.Entry
    public final Object getValue() {
        return this.f23216b;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
