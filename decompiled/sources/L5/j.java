package L5;

import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
final class j extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ k f4538a;

    j(k kVar) {
        this.f4538a = kVar;
    }

    @Override // L5.e, L5.v
    public final void u(GoogleSignInAccount googleSignInAccount, Status status) {
        if (googleSignInAccount != null) {
            r.c(this.f4538a.f4539p).e(this.f4538a.f4540q, googleSignInAccount);
        }
        this.f4538a.i(new K5.b(googleSignInAccount, status));
    }
}
