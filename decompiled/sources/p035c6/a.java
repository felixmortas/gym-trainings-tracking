package p035c6;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f17178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17179b;

    protected a(IBinder iBinder, String str) {
        this.f17178a = iBinder;
        this.f17179b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f17178a;
    }

    protected final Parcel i0() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f17179b);
        return parcelObtain;
    }

    protected final void l0(int i10, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f17178a.transact(i10, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }
}
