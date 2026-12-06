package Ca;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    public static abstract class a {
        abstract c a();

        public final c b() {
            c cVarA = a();
            if (cVarA.f() > cVarA.c()) {
                return cVarA;
            }
            throw new IllegalArgumentException("The configured max file age for writing must be lower than the configured min file age for reading");
        }

        public abstract a c(long j10);

        public abstract a d(long j10);

        public abstract a e(int i10);

        public abstract a f(long j10);
    }

    public static a a() {
        a aVarE = new Ca.a.b().g(1048576).e(10485760);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return aVarE.d(timeUnit.toMillis(30L)).f(timeUnit.toMillis(33L)).c(TimeUnit.HOURS.toMillis(18L));
    }

    public abstract long b();

    public abstract long c();

    public abstract int d();

    public abstract int e();

    public abstract long f();
}
