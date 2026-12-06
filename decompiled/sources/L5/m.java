package L5;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
final class m extends p {
    m(Q5.f fVar) {
        super(fVar);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC1514b
    protected final /* bridge */ /* synthetic */ void p(Q5.a.b bVar) {
        i iVar = (i) bVar;
        ((w) iVar.F()).n0(new l(this), iVar.n0());
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    protected final /* bridge */ /* synthetic */ Q5.k e(Status status) {
        return status;
    }
}
