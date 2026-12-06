package p293vb;

import Rb.AbstractC0864a;
import androidx.customview.widget.a;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public abstract class J {
    public static final int a(int i10, int i11) {
        return q.i(i10 ^ a.INVALID_ID, i11 ^ a.INVALID_ID);
    }

    public static final int b(long j10, long j11) {
        return q.j(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE);
    }

    public static final String c(long j10, int i10) {
        if (j10 >= 0) {
            String string = Long.toString(j10, AbstractC0864a.a(i10));
            q.f(string, "toString(...)");
            return string;
        }
        long j11 = i10;
        long j12 = ((j10 >>> 1) / j11) << 1;
        long j13 = j10 - (j12 * j11);
        if (j13 >= j11) {
            j13 -= j11;
            j12++;
        }
        StringBuilder sb2 = new StringBuilder();
        String string2 = Long.toString(j12, AbstractC0864a.a(i10));
        q.f(string2, "toString(...)");
        sb2.append(string2);
        String string3 = Long.toString(j13, AbstractC0864a.a(i10));
        q.f(string3, "toString(...)");
        sb2.append(string3);
        return sb2.toString();
    }
}
