package U5;

import S5.C0908u;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends p063e6.a implements IInterface {
    a(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    public final void o0(C0908u c0908u) {
        Parcel parcelI0 = i0();
        p063e6.c.c(parcelI0, c0908u);
        n0(1, parcelI0);
    }
}
