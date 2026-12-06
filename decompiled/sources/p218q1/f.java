package p218q1;

import java.util.Collections;
import java.util.List;
import p191o0.AbstractC2240a;
import p205p1.k;

/* JADX INFO: loaded from: classes.dex */
final class f implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f34700a;

    public f(List list) {
        this.f34700a = list;
    }

    @Override // p205p1.k
    public int a(long j10) {
        return j10 < 0 ? 0 : -1;
    }

    @Override // p205p1.k
    public List b(long j10) {
        return j10 >= 0 ? this.f34700a : Collections.EMPTY_LIST;
    }

    @Override // p205p1.k
    public long c(int i10) {
        AbstractC2240a.a(i10 == 0);
        return 0L;
    }

    @Override // p205p1.k
    public int e() {
        return 1;
    }
}
