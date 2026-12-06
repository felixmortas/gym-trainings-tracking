package p248s5;

import p222q5.c;
import p222q5.d;
import p222q5.g;

/* JADX INFO: loaded from: classes2.dex */
abstract class n {

    public static abstract class a {
        public abstract n a();

        abstract a b(c cVar);

        abstract a c(d dVar);

        abstract a d(g gVar);

        public abstract a e(o oVar);

        public abstract a f(String str);
    }

    n() {
    }

    public static a a() {
        return new c.b();
    }

    public abstract c b();

    abstract d c();

    public byte[] d() {
        return (byte[]) e().apply(c().b());
    }

    abstract g e();

    public abstract o f();

    public abstract String g();
}
