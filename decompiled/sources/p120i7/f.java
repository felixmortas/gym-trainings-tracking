package p120i7;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    public static abstract class a {
        public abstract f a();

        public abstract a b(b bVar);

        public abstract a c(String str);

        public abstract a d(long j10);
    }

    public enum b {
        OK,
        BAD_CONFIG,
        AUTH_ERROR
    }

    public static a a() {
        return new p120i7.b.C0559b().d(0L);
    }

    public abstract b b();

    public abstract String c();

    public abstract long d();
}
