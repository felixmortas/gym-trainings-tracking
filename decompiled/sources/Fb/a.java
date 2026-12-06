package Fb;

import Mb.c;

/* JADX INFO: loaded from: classes3.dex */
public class a extends Eb.a {

    /* JADX INFO: renamed from: Fb.a$a, reason: collision with other inner class name */
    private static final class C0063a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0063a f2927a = new C0063a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Integer f2928b;

        static {
            Integer num;
            Integer num2 = null;
            try {
                Object obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
                num = obj instanceof Integer ? (Integer) obj : null;
            } catch (Throwable unused) {
            }
            if (num != null && num.intValue() > 0) {
                num2 = num;
            }
            f2928b = num2;
        }

        private C0063a() {
        }
    }

    private final boolean c(int i10) {
        Integer num = C0063a.f2928b;
        return num == null || num.intValue() >= i10;
    }

    @Override // Db.a
    public c b() {
        return c(34) ? new Nb.a() : super.b();
    }
}
