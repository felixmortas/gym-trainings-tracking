package W7;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public interface a {

    /* JADX INFO: renamed from: W7.a$a, reason: collision with other inner class name */
    public static final class C0184a {
        public static /* synthetic */ String a(a aVar, String str, String str2, String str3, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getString");
            }
            if ((i10 & 4) != 0) {
                str3 = null;
            }
            return aVar.c(str, str2, str3);
        }
    }

    Set a(String str, String str2, Set set);

    Boolean b(String str, String str2, Boolean bool);

    String c(String str, String str2, String str3);

    void d(String str, String str2, Set set);

    void e(String str, String str2, Long l10);

    void f(String str, String str2, String str3);

    Long g(String str, String str2, Long l10);

    void h(String str, String str2, Boolean bool);
}
