package p283v1;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import p191o0.N;
import p205p1.k;

/* JADX INFO: loaded from: classes.dex */
final class h implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f36410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f36411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f36412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f36413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f36414e;

    public h(c cVar, Map map, Map map2, Map map3) {
        this.f36410a = cVar;
        this.f36413d = map2;
        this.f36414e = map3;
        this.f36412c = map != null ? Collections.unmodifiableMap(map) : Collections.EMPTY_MAP;
        this.f36411b = cVar.j();
    }

    @Override // p205p1.k
    public int a(long j10) {
        int iD = N.d(this.f36411b, j10, false, false);
        if (iD < this.f36411b.length) {
            return iD;
        }
        return -1;
    }

    @Override // p205p1.k
    public List b(long j10) {
        return this.f36410a.h(j10, this.f36412c, this.f36413d, this.f36414e);
    }

    @Override // p205p1.k
    public long c(int i10) {
        return this.f36411b[i10];
    }

    @Override // p205p1.k
    public int e() {
        return this.f36411b.length;
    }
}
