package com.amazon.device.iap.internal.util;

/* JADX INFO: loaded from: classes.dex */
public enum d {
    LEGACY(0),
    V1(1),
    V2(2),
    V3(3);


    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f18355e;

    d(int i10) {
        this.f18355e = i10;
    }

    int a() {
        return this.f18355e;
    }

    public boolean a(d dVar) {
        return dVar != null && this.f18355e < dVar.f18355e;
    }
}
