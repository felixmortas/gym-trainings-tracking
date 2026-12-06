package com.facebook.yoga;

/* JADX INFO: loaded from: classes2.dex */
public enum w {
    UNDEFINED(0),
    POINT(1),
    PERCENT(2),
    AUTO(3);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f20702a;

    w(int i10) {
        this.f20702a = i10;
    }

    public static w b(int i10) {
        if (i10 == 0) {
            return UNDEFINED;
        }
        if (i10 == 1) {
            return POINT;
        }
        if (i10 == 2) {
            return PERCENT;
        }
        if (i10 == 3) {
            return AUTO;
        }
        throw new IllegalArgumentException("Unknown enum value: " + i10);
    }

    public int c() {
        return this.f20702a;
    }
}
