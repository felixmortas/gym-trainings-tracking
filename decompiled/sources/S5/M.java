package S5;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class M extends p063e6.a implements IInterface {
    M(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ISignInButtonCreator");
    }

    public final p007a6.a o0(p007a6.a aVar, X x10) {
        Parcel parcelI0 = i0();
        p063e6.c.d(parcelI0, aVar);
        p063e6.c.c(parcelI0, x10);
        Parcel parcelL0 = l0(2, parcelI0);
        p007a6.a aVarB = p007a6.a.AbstractBinderC0212a.b(parcelL0.readStrongBinder());
        parcelL0.recycle();
        return aVarB;
    }
}
