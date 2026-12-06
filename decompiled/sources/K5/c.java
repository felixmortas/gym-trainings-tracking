package K5;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c extends Q5.c {
    public static String a(int i10) {
        switch (i10) {
            case 12500:
                return "A non-recoverable sign in failure occurred";
            case 12501:
                return "Sign in action cancelled";
            case 12502:
                return "Sign-in in progress";
            default:
                return Q5.c.a(i10);
        }
    }
}
