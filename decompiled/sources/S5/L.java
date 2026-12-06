package S5;

import android.content.Context;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes2.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseIntArray f7072a = new SparseIntArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private P5.i f7073b;

    public L(P5.i iVar) {
        AbstractC0905q.l(iVar);
        this.f7073b = iVar;
    }

    public final int a(Context context, int i10) {
        return this.f7072a.get(i10, -1);
    }

    public final int b(Context context, Q5.a.f fVar) {
        AbstractC0905q.l(context);
        AbstractC0905q.l(fVar);
        int i10 = 0;
        if (!fVar.g()) {
            return 0;
        }
        int iN = fVar.n();
        int iA = a(context, iN);
        if (iA != -1) {
            return iA;
        }
        int i11 = 0;
        while (true) {
            if (i11 >= this.f7072a.size()) {
                i10 = -1;
                break;
            }
            int iKeyAt = this.f7072a.keyAt(i11);
            if (iKeyAt > iN && this.f7072a.get(iKeyAt) == 0) {
                break;
            }
            i11++;
        }
        if (i10 == -1) {
            i10 = this.f7073b.i(context, iN);
        }
        this.f7072a.put(iN, i10);
        return i10;
    }

    public final void c() {
        this.f7072a.clear();
    }
}
