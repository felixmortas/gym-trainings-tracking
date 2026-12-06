package com.facebook.yoga;

import com.facebook.react.uimanager.ViewDefaults;

/* JADX INFO: loaded from: classes2.dex */
public enum k {
    NONE(0),
    STRETCH_FLEX_BASIS(1),
    ABSOLUTE_POSITION_WITHOUT_INSETS_EXCLUDES_PADDING(2),
    ABSOLUTE_PERCENT_AGAINST_INNER_SIZE(4),
    ALL(ViewDefaults.NUMBER_OF_LINES),
    CLASSIC(2147483646);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f20662a;

    k(int i10) {
        this.f20662a = i10;
    }

    public int b() {
        return this.f20662a;
    }
}
