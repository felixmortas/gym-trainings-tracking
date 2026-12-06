package p152l0;

import com.google.common.collect.AbstractC1768x;
import java.util.Collections;
import java.util.List;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f31127c = N.I0(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f31128d = N.I0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L f31129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC1768x f31130b;

    public M(L l10, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= l10.f31122a)) {
            throw new IndexOutOfBoundsException();
        }
        this.f31129a = l10;
        this.f31130b = AbstractC1768x.r(list);
    }

    public int a() {
        return this.f31129a.f31124c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && M.class == obj.getClass()) {
            M m10 = (M) obj;
            if (this.f31129a.equals(m10.f31129a) && this.f31130b.equals(m10.f31130b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f31129a.hashCode() + (this.f31130b.hashCode() * 31);
    }
}
