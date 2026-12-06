package S5;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c0 extends p091g6.b implements InterfaceC0900l {
    public c0() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // p091g6.b
    protected final boolean a(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            int i12 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) p091g6.c.a(parcel, Bundle.CREATOR);
            p091g6.c.b(parcel);
            w(i12, strongBinder, bundle);
        } else if (i10 == 2) {
            int i13 = parcel.readInt();
            Bundle bundle2 = (Bundle) p091g6.c.a(parcel, Bundle.CREATOR);
            p091g6.c.b(parcel);
            P(i13, bundle2);
        } else {
            if (i10 != 3) {
                return false;
            }
            int i14 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            n0 n0Var = (n0) p091g6.c.a(parcel, n0.CREATOR);
            p091g6.c.b(parcel);
            R(i14, strongBinder2, n0Var);
        }
        parcel2.writeNoException();
        return true;
    }
}
