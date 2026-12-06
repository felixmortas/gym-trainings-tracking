package com.google.android.gms.internal.play_billing;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1664l extends AbstractC1649i implements InterfaceC1674n {
    C1664l(IBinder iBinder) {
        super(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC1674n
    public final void H(String str, String str2, InterfaceC1684p interfaceC1684p) {
        Parcel parcelI0 = i0();
        parcelI0.writeString(str);
        parcelI0.writeString(str2);
        int i10 = AbstractC1659k.f21735a;
        parcelI0.writeStrongBinder(interfaceC1684p);
        n0(1, parcelI0);
    }
}
