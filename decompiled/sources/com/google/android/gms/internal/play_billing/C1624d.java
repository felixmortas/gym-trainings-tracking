package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.android.vending.billing.IInAppBillingService;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1624d extends AbstractC1649i implements InterfaceC1634f {
    C1624d(IBinder iBinder) {
        super(iBinder, IInAppBillingService.DESCRIPTOR);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC1634f
    public final void A(int i10, String str, Bundle bundle, InterfaceC1619c interfaceC1619c) {
        Parcel parcelI0 = i0();
        parcelI0.writeInt(18);
        parcelI0.writeString(str);
        AbstractC1659k.c(parcelI0, bundle);
        parcelI0.writeStrongBinder(interfaceC1619c);
        m0(1301, parcelI0);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1634f
    public final Bundle F(int i10, String str, String str2, String str3, Bundle bundle) {
        Parcel parcelI0 = i0();
        parcelI0.writeInt(i10);
        parcelI0.writeString(str);
        parcelI0.writeString(str2);
        parcelI0.writeString(str3);
        AbstractC1659k.c(parcelI0, bundle);
        Parcel parcelL0 = l0(11, parcelI0);
        Bundle bundle2 = (Bundle) AbstractC1659k.a(parcelL0, Bundle.CREATOR);
        parcelL0.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1634f
    public final int K(int i10, String str, String str2) {
        Parcel parcelI0 = i0();
        parcelI0.writeInt(i10);
        parcelI0.writeString(str);
        parcelI0.writeString(str2);
        Parcel parcelL0 = l0(1, parcelI0);
        int i11 = parcelL0.readInt();
        parcelL0.recycle();
        return i11;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1634f
    public final Bundle M(int i10, String str, String str2, Bundle bundle) {
        Parcel parcelI0 = i0();
        parcelI0.writeInt(9);
        parcelI0.writeString(str);
        parcelI0.writeString(str2);
        AbstractC1659k.c(parcelI0, bundle);
        Parcel parcelL0 = l0(12, parcelI0);
        Bundle bundle2 = (Bundle) AbstractC1659k.a(parcelL0, Bundle.CREATOR);
        parcelL0.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1634f
    public final Bundle S(int i10, String str, String str2, String str3, String str4) {
        Parcel parcelI0 = i0();
        parcelI0.writeInt(3);
        parcelI0.writeString(str);
        parcelI0.writeString(str2);
        parcelI0.writeString(str3);
        parcelI0.writeString(null);
        Parcel parcelL0 = l0(3, parcelI0);
        Bundle bundle = (Bundle) AbstractC1659k.a(parcelL0, Bundle.CREATOR);
        parcelL0.recycle();
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC1634f
    public final void T(int i10, String str, Bundle bundle, InterfaceC1644h interfaceC1644h) {
        Parcel parcelI0 = i0();
        parcelI0.writeInt(12);
        parcelI0.writeString(str);
        AbstractC1659k.c(parcelI0, bundle);
        parcelI0.writeStrongBinder(interfaceC1644h);
        m0(1201, parcelI0);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1634f
    public final int a0(int i10, String str, String str2, Bundle bundle) {
        Parcel parcelI0 = i0();
        parcelI0.writeInt(i10);
        parcelI0.writeString(str);
        parcelI0.writeString(str2);
        AbstractC1659k.c(parcelI0, bundle);
        Parcel parcelL0 = l0(10, parcelI0);
        int i11 = parcelL0.readInt();
        parcelL0.recycle();
        return i11;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1634f
    public final Bundle b0(int i10, String str, String str2, Bundle bundle, Bundle bundle2) {
        Parcel parcelI0 = i0();
        parcelI0.writeInt(i10);
        parcelI0.writeString(str);
        parcelI0.writeString(str2);
        AbstractC1659k.c(parcelI0, bundle);
        AbstractC1659k.c(parcelI0, bundle2);
        Parcel parcelL0 = l0(901, parcelI0);
        Bundle bundle3 = (Bundle) AbstractC1659k.a(parcelL0, Bundle.CREATOR);
        parcelL0.recycle();
        return bundle3;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1634f
    public final int g(int i10, String str, String str2) {
        Parcel parcelI0 = i0();
        parcelI0.writeInt(3);
        parcelI0.writeString(str);
        parcelI0.writeString(str2);
        Parcel parcelL0 = l0(5, parcelI0);
        int i11 = parcelL0.readInt();
        parcelL0.recycle();
        return i11;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1634f
    public final Bundle j0(int i10, String str, String str2, Bundle bundle) {
        Parcel parcelI0 = i0();
        parcelI0.writeInt(9);
        parcelI0.writeString(str);
        parcelI0.writeString(str2);
        AbstractC1659k.c(parcelI0, bundle);
        Parcel parcelL0 = l0(902, parcelI0);
        Bundle bundle2 = (Bundle) AbstractC1659k.a(parcelL0, Bundle.CREATOR);
        parcelL0.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1634f
    public final Bundle v(int i10, String str, String str2, String str3) {
        Parcel parcelI0 = i0();
        parcelI0.writeInt(3);
        parcelI0.writeString(str);
        parcelI0.writeString(str2);
        parcelI0.writeString(str3);
        Parcel parcelL0 = l0(4, parcelI0);
        Bundle bundle = (Bundle) AbstractC1659k.a(parcelL0, Bundle.CREATOR);
        parcelL0.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1634f
    public final Bundle y(int i10, String str, String str2, String str3, String str4, Bundle bundle) {
        Parcel parcelI0 = i0();
        parcelI0.writeInt(i10);
        parcelI0.writeString(str);
        parcelI0.writeString(str2);
        parcelI0.writeString(str3);
        parcelI0.writeString(null);
        AbstractC1659k.c(parcelI0, bundle);
        Parcel parcelL0 = l0(8, parcelI0);
        Bundle bundle2 = (Bundle) AbstractC1659k.a(parcelL0, Bundle.CREATOR);
        parcelL0.recycle();
        return bundle2;
    }
}
