package p021b6;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends a implements f {
    d(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // p021b6.f
    public final String j() {
        Parcel parcelL0 = l0(1, i0());
        String string = parcelL0.readString();
        parcelL0.recycle();
        return string;
    }

    @Override // p021b6.f
    public final boolean o(boolean z10) {
        Parcel parcelI0 = i0();
        c.a(parcelI0, true);
        Parcel parcelL0 = l0(2, parcelI0);
        boolean zB = c.b(parcelL0);
        parcelL0.recycle();
        return zB;
    }
}
