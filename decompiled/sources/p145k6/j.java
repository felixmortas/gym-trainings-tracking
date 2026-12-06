package p145k6;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p105h6.n;
import p105h6.v;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j extends n implements k {
    public j() {
        super("com.google.android.gms.location.ILocationListener");
    }

    public static k b(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationListener");
        return iInterfaceQueryLocalInterface instanceof k ? (k) iInterfaceQueryLocalInterface : new i(iBinder);
    }

    @Override // p105h6.n
    protected final boolean a(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        f((Location) v.b(parcel, Location.CREATOR));
        return true;
    }
}
