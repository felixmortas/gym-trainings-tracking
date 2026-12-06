package p049d6;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f27457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f27458b;

    protected a(IBinder iBinder, String str) {
        this.f27457a = iBinder;
        this.f27458b = str;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f27457a;
    }

    protected Parcel i0() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f27458b);
        return parcelObtain;
    }

    protected void l0(int i10, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f27457a.transact(i10, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }
}
