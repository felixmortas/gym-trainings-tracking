package Rb;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
public abstract class t extends s {
    public static Double i(String str) {
        kotlin.jvm.internal.q.g(str, "<this>");
        try {
            if (l.f6558b.d(str)) {
                return Double.valueOf(Double.parseDouble(str));
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    public static Float j(String str) {
        kotlin.jvm.internal.q.g(str, "<this>");
        try {
            if (l.f6558b.d(str)) {
                return Float.valueOf(Float.parseFloat(str));
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }
}
