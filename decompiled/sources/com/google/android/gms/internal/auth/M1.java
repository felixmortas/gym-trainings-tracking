package com.google.android.gms.internal.auth;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
public abstract class M1 extends AbstractBinderC1544c implements N1 {
    public M1() {
        super("com.google.android.gms.auth.account.data.IGetTokenWithDetailsCallback");
    }

    @Override // com.google.android.gms.internal.auth.AbstractBinderC1544c
    protected final boolean a(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 2) {
            return false;
        }
        Status status = (Status) AbstractC1565j.a(parcel, Status.CREATOR);
        Bundle bundle = (Bundle) AbstractC1565j.a(parcel, Bundle.CREATOR);
        AbstractC1565j.b(parcel);
        G(status, bundle);
        return true;
    }
}
