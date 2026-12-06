package com.facebook.react.modules.network;

/* JADX INFO: loaded from: classes.dex */
class HeaderUtil {
    HeaderUtil() {
    }

    public static String stripHeaderName(String str) {
        StringBuilder sb2 = new StringBuilder(str.length());
        int length = str.length();
        boolean z10 = false;
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt <= ' ' || cCharAt >= 127) {
                z10 = true;
            } else {
                sb2.append(cCharAt);
            }
        }
        return z10 ? sb2.toString() : str;
    }
}
