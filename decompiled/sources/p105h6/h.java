package p105h6;

import android.location.Location;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends AbstractC2032a implements i {
    h(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService");
    }

    @Override // p105h6.i
    public final Location B() {
        Parcel parcelL0 = l0(7, i0());
        Location location = (Location) v.b(parcelL0, Location.CREATOR);
        parcelL0.recycle();
        return location;
    }

    @Override // p105h6.i
    public final void k0(boolean z10) {
        Parcel parcelI0 = i0();
        v.a(parcelI0, z10);
        m0(12, parcelI0);
    }

    @Override // p105h6.i
    public final void q(q qVar) {
        Parcel parcelI0 = i0();
        v.c(parcelI0, qVar);
        m0(59, parcelI0);
    }

    @Override // p105h6.i
    public final Location s(String str) {
        Parcel parcelI0 = i0();
        parcelI0.writeString(str);
        Parcel parcelL0 = l0(80, parcelI0);
        Location location = (Location) v.b(parcelL0, Location.CREATOR);
        parcelL0.recycle();
        return location;
    }
}
