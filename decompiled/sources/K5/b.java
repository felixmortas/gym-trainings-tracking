package K5;

import Q5.k;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
public class b implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Status f4269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final GoogleSignInAccount f4270b;

    public b(GoogleSignInAccount googleSignInAccount, Status status) {
        this.f4270b = googleSignInAccount;
        this.f4269a = status;
    }

    public GoogleSignInAccount a() {
        return this.f4270b;
    }

    @Override // Q5.k
    public Status getStatus() {
        return this.f4269a;
    }
}
