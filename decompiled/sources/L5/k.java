package L5;

import android.content.Context;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
final class k extends p {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final /* synthetic */ Context f4539p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ GoogleSignInOptions f4540q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    k(Q5.f fVar, Context context, GoogleSignInOptions googleSignInOptions) {
        super(fVar);
        this.f4539p = context;
        this.f4540q = googleSignInOptions;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    protected final /* synthetic */ Q5.k e(Status status) {
        return new K5.b(null, status);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC1514b
    protected final /* bridge */ /* synthetic */ void p(Q5.a.b bVar) {
        ((w) ((i) bVar).F()).o0(new j(this), this.f4540q);
    }
}
