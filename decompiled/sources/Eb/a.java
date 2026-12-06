package Eb;

import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends Db.a {

    /* JADX INFO: renamed from: Eb.a$a, reason: collision with other inner class name */
    private static final class C0045a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0045a f2023a = new C0045a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Integer f2024b;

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
            f2024b = num2;
        }

        private C0045a() {
        }
    }

    private final boolean c(int i10) {
        Integer num = C0045a.f2024b;
        return num == null || num.intValue() >= i10;
    }

    @Override // Db.a
    public void a(Throwable cause, Throwable exception) throws IllegalAccessException, InvocationTargetException {
        q.g(cause, "cause");
        q.g(exception, "exception");
        if (c(19)) {
            cause.addSuppressed(exception);
        } else {
            super.a(cause, exception);
        }
    }
}
