package com.google.common.primitives;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static boolean a(boolean[] zArr, boolean z10) {
        for (boolean z11 : zArr) {
            if (z11 == z10) {
                return true;
            }
        }
        return false;
    }
}
