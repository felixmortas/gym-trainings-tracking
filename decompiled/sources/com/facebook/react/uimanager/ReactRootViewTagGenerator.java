package com.facebook.react.uimanager;

/* JADX INFO: loaded from: classes2.dex */
public final class ReactRootViewTagGenerator {
    private static final int ROOT_VIEW_TAG_INCREMENT = 10;
    public static final ReactRootViewTagGenerator INSTANCE = new ReactRootViewTagGenerator();
    private static int nextRootViewTag = 1;

    private ReactRootViewTagGenerator() {
    }

    public static final synchronized int getNextRootViewTag() {
        int i10;
        i10 = nextRootViewTag;
        nextRootViewTag = i10 + 10;
        return i10;
    }
}
