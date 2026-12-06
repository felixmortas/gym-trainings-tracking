package p171m6;

import S5.InterfaceC0899k;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p063e6.a;
import p063e6.c;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends a implements IInterface {
    g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    public final void o0(int i10) {
        Parcel parcelI0 = i0();
        parcelI0.writeInt(i10);
        m0(7, parcelI0);
    }

    public final void p0(InterfaceC0899k interfaceC0899k, int i10, boolean z10) {
        Parcel parcelI0 = i0();
        c.d(parcelI0, interfaceC0899k);
        parcelI0.writeInt(i10);
        parcelI0.writeInt(z10 ? 1 : 0);
        m0(9, parcelI0);
    }

    public final void q0(j jVar, f fVar) {
        Parcel parcelI0 = i0();
        c.c(parcelI0, jVar);
        c.d(parcelI0, fVar);
        m0(12, parcelI0);
    }
}
