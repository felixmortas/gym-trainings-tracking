package Ob;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.q;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
public abstract class m extends l {
    public static double b(double d10, double d11) {
        return d10 < d11 ? d11 : d10;
    }

    public static float c(float f10, float f11) {
        return f10 < f11 ? f11 : f10;
    }

    public static int d(int i10, int i11) {
        return i10 < i11 ? i11 : i10;
    }

    public static long e(long j10, long j11) {
        return j10 < j11 ? j11 : j10;
    }

    public static float f(float f10, float f11) {
        return f10 > f11 ? f11 : f10;
    }

    public static int g(int i10, int i11) {
        return i10 > i11 ? i11 : i10;
    }

    public static long h(long j10, long j11) {
        return j10 > j11 ? j11 : j10;
    }

    public static float i(float f10, float f11, float f12) {
        if (f11 <= f12) {
            if (f10 < f11) {
                return f11;
            }
            return f10 > f12 ? f12 : f10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f12 + " is less than minimum " + f11 + com.amazon.a.a.o.c.a.b.f17916a);
    }

    public static int j(int i10, int i11, int i12) {
        if (i11 <= i12) {
            if (i10 < i11) {
                return i11;
            }
            return i10 > i12 ? i12 : i10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i12 + " is less than minimum " + i11 + com.amazon.a.a.o.c.a.b.f17916a);
    }

    public static long k(long j10, long j11, long j12) {
        if (j11 <= j12) {
            if (j10 < j11) {
                return j11;
            }
            return j10 > j12 ? j12 : j10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j12 + " is less than minimum " + j11 + com.amazon.a.a.o.c.a.b.f17916a);
    }

    public static long l(long j10, d range) {
        q.g(range, "range");
        if (!range.isEmpty()) {
            if (j10 < ((Number) range.b()).longValue()) {
                return ((Number) range.b()).longValue();
            }
            return j10 > ((Number) range.c()).longValue() ? ((Number) range.c()).longValue() : j10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + com.amazon.a.a.o.c.a.b.f17916a);
    }

    public static e m(int i10, int i11) {
        return e.f5593d.a(i10, i11, -1);
    }

    public static long n(j jVar, Mb.c random) {
        q.g(jVar, "<this>");
        q.g(random, "random");
        try {
            return Mb.d.d(random, jVar);
        } catch (IllegalArgumentException e10) {
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    public static e o(e eVar, int i10) {
        q.g(eVar, "<this>");
        l.a(i10 > 0, Integer.valueOf(i10));
        e.a aVar = e.f5593d;
        int iE = eVar.e();
        int iF = eVar.f();
        if (eVar.g() <= 0) {
            i10 = -i10;
        }
        return aVar.a(iE, iF, i10);
    }

    public static h p(h hVar, long j10) {
        q.g(hVar, "<this>");
        l.a(j10 > 0, Long.valueOf(j10));
        h.a aVar = h.f5603d;
        long jE = hVar.e();
        long jF = hVar.f();
        if (hVar.g() <= 0) {
            j10 = -j10;
        }
        return aVar.a(jE, jF, j10);
    }

    public static g q(int i10, int i11) {
        return i11 <= Integer.MIN_VALUE ? g.f5601e.a() : new g(i10, i11 - 1);
    }

    public static j r(long j10, long j11) {
        return j11 <= Long.MIN_VALUE ? j.f5611e.a() : new j(j10, j11 - 1);
    }
}
