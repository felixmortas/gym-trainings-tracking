package com.facebook.react.uimanager;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class MeasureSpecAssertions {
    public static final MeasureSpecAssertions INSTANCE = new MeasureSpecAssertions();

    private MeasureSpecAssertions() {
    }

    public static final void assertExplicitMeasureSpec(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        if (mode == 0 || mode2 == 0) {
            throw new IllegalStateException("A catalyst view must have an explicit width and height given to it. This should normally happen as part of the standard catalyst UI framework.");
        }
    }
}
