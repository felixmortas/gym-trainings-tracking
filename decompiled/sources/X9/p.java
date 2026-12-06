package X9;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface p {
    static p a(String str) {
        return y.h(str);
    }

    static p b(List list) {
        return r.h(list);
    }

    static p c(double d10) {
        return w.h(d10);
    }

    static p d(long j10) {
        return x.h(j10);
    }

    static p e(boolean z10) {
        return s.h(z10);
    }

    static p f(byte[] bArr) {
        return v.h(bArr);
    }

    static p g(Map map) {
        return o.l(map);
    }

    String asString();

    z getType();

    Object getValue();
}
