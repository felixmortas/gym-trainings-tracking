package S5;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: loaded from: classes2.dex */
public final class T extends T5.a {
    public static final Parcelable.Creator<T> CREATOR = new U();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f7078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Account f7079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f7080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final GoogleSignInAccount f7081d;

    T(int i10, Account account, int i11, GoogleSignInAccount googleSignInAccount) {
        this.f7078a = i10;
        this.f7079b = account;
        this.f7080c = i11;
        this.f7081d = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f7078a;
        int iA = T5.c.a(parcel);
        T5.c.h(parcel, 1, i11);
        T5.c.l(parcel, 2, this.f7079b, i10, false);
        T5.c.h(parcel, 3, this.f7080c);
        T5.c.l(parcel, 4, this.f7081d, i10, false);
        T5.c.b(parcel, iA);
    }

    public T(Account account, int i10, GoogleSignInAccount googleSignInAccount) {
        this(2, account, i10, googleSignInAccount);
    }
}
