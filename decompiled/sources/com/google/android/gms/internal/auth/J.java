package com.google.android.gms.internal.auth;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class J extends AbstractC1538a implements F0 {
    J(IBinder iBinder) {
        super(iBinder, "com.google.android.auth.IAuthManagerService");
    }

    @Override // com.google.android.gms.internal.auth.F0
    public final Bundle C(String str, Bundle bundle) {
        Parcel parcelI0 = i0();
        parcelI0.writeString(str);
        AbstractC1565j.c(parcelI0, bundle);
        Parcel parcelL0 = l0(2, parcelI0);
        Bundle bundle2 = (Bundle) AbstractC1565j.a(parcelL0, Bundle.CREATOR);
        parcelL0.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.auth.F0
    public final Bundle N(Account account, String str, Bundle bundle) {
        Parcel parcelI0 = i0();
        AbstractC1565j.c(parcelI0, account);
        parcelI0.writeString(str);
        AbstractC1565j.c(parcelI0, bundle);
        Parcel parcelL0 = l0(5, parcelI0);
        Bundle bundle2 = (Bundle) AbstractC1565j.a(parcelL0, Bundle.CREATOR);
        parcelL0.recycle();
        return bundle2;
    }
}
