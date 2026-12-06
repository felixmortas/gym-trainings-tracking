package S5;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class z0 extends p091g6.a implements InterfaceC0899k {
    z0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override // S5.InterfaceC0899k
    public final Account k() {
        Parcel parcelA = a(2, i0());
        Account account = (Account) p091g6.c.a(parcelA, Account.CREATOR);
        parcelA.recycle();
        return account;
    }
}
