package N0;

import java.util.List;
import p152l0.L;

/* JADX INFO: loaded from: classes.dex */
public final class y extends AbstractC0821c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f5120h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f5121i;

    public y(L l10, int i10, int i11) {
        this(l10, i10, i11, 0, null);
    }

    @Override // N0.x
    public int d() {
        return 0;
    }

    @Override // N0.x
    public Object j() {
        return this.f5121i;
    }

    @Override // N0.x
    public int r() {
        return this.f5120h;
    }

    public y(L l10, int i10, int i11, int i12, Object obj) {
        super(l10, new int[]{i10}, i11);
        this.f5120h = i12;
        this.f5121i = obj;
    }

    @Override // N0.x
    public void e(long j10, long j11, long j12, List list, L0.n[] nVarArr) {
    }
}
