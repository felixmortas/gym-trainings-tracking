package Mb;

import Ob.j;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    public static final String a(Object from, Object until) {
        q.g(from, "from");
        q.g(until, "until");
        return "Random range is empty: [" + from + ", " + until + ").";
    }

    public static final void b(long j10, long j11) {
        if (j11 <= j10) {
            throw new IllegalArgumentException(a(Long.valueOf(j10), Long.valueOf(j11)).toString());
        }
    }

    public static final int c(int i10) {
        return 31 - Integer.numberOfLeadingZeros(i10);
    }

    public static final long d(c cVar, j range) {
        q.g(cVar, "<this>");
        q.g(range, "range");
        if (!range.isEmpty()) {
            if (range.f() < Long.MAX_VALUE) {
                return cVar.g(range.e(), range.f() + 1);
            }
            return range.e() > Long.MIN_VALUE ? cVar.g(range.e() - 1, range.f()) + 1 : cVar.f();
        }
        throw new IllegalArgumentException("Cannot get random in empty range: " + range);
    }

    public static final int e(int i10, int i11) {
        return (i10 >>> (32 - i11)) & ((-i11) >> 31);
    }
}
