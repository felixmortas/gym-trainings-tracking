package p095ga;

import p053da.m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class k {
    public static String a() {
        return "0000000000000000";
    }

    public static int b() {
        return 16;
    }

    public static boolean c(CharSequence charSequence) {
        return charSequence != null && charSequence.length() == 16 && !"0000000000000000".contentEquals(charSequence) && m.i(charSequence);
    }
}
