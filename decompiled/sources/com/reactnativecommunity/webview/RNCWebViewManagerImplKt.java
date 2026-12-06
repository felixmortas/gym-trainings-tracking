package com.reactnativecommunity.webview;

import Rb.j;

/* JADX INFO: loaded from: classes2.dex */
public final class RNCWebViewManagerImplKt {
    private static final j invalidCharRegex = new j("[\\\\/%\"]");

    public static final j getInvalidCharRegex() {
        return invalidCharRegex;
    }
}
