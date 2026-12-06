package p095ga;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m {
    public static String a() {
        return "00000000000000000000000000000000";
    }

    public static int b() {
        return 32;
    }

    public static boolean c(CharSequence charSequence) {
        return charSequence != null && charSequence.length() == 32 && !"00000000000000000000000000000000".contentEquals(charSequence) && p053da.m.i(charSequence);
    }
}
