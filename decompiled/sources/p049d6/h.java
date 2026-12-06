package p049d6;

import M5.c;
import M5.d;
import M5.f;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends a implements IInterface {
    h(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.blockstore.internal.IBlockstoreService");
    }

    public final void m0(j jVar, c cVar) {
        Parcel parcelI0 = i0();
        e.c(parcelI0, jVar);
        e.b(parcelI0, cVar);
        l0(13, parcelI0);
    }

    public final void n0(l lVar, d dVar) {
        Parcel parcelI0 = i0();
        e.c(parcelI0, lVar);
        e.b(parcelI0, dVar);
        l0(12, parcelI0);
    }

    public final void o0(n nVar, f fVar) {
        Parcel parcelI0 = i0();
        e.c(parcelI0, nVar);
        e.b(parcelI0, fVar);
        l0(10, parcelI0);
    }
}
