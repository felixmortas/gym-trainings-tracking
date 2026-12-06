package com.google.android.gms.internal.auth;

import R5.InterfaceC0852e;
import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class O1 extends AbstractC1538a implements IInterface {
    O1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.account.data.IGoogleAuthService");
    }

    public final void n0(InterfaceC0852e interfaceC0852e, C1556g c1556g) {
        Parcel parcelI0 = i0();
        AbstractC1565j.d(parcelI0, interfaceC0852e);
        AbstractC1565j.c(parcelI0, c1556g);
        m0(2, parcelI0);
    }

    public final void o0(N1 n10, Account account, String str, Bundle bundle) {
        Parcel parcelI0 = i0();
        AbstractC1565j.d(parcelI0, n10);
        AbstractC1565j.c(parcelI0, account);
        parcelI0.writeString(str);
        AbstractC1565j.c(parcelI0, bundle);
        m0(1, parcelI0);
    }
}
