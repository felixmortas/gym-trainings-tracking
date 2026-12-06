package Za;

import java.time.Duration;
import java.util.function.Predicate;
import p053da.o;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f f10135a = a().b();

    public static abstract class a {
        a() {
        }

        abstract f a();

        public f b() {
            f fVarA = a();
            o.a(fVarA.e() > 1 && fVarA.e() < 6, "maxAttempts must be greater than 1 and less than 6");
            o.a(fVarA.d().toNanos() > 0, "initialBackoff must be greater than 0");
            o.a(fVarA.f().toNanos() > 0, "maxBackoff must be greater than 0");
            o.a(fVarA.b() > 0.0d, "backoffMultiplier must be greater than 0");
            return fVarA;
        }

        public abstract a c(double d10);

        public abstract a d(Duration duration);

        public abstract a e(Duration duration);
    }

    f() {
    }

    public static a a() {
        return new c.b().f(5).d(Duration.ofSeconds(1L)).e(Duration.ofSeconds(5L)).c(1.5d);
    }

    public static f c() {
        return f10135a;
    }

    public abstract double b();

    public abstract Duration d();

    public abstract int e();

    public abstract Duration f();

    public abstract Predicate g();
}
