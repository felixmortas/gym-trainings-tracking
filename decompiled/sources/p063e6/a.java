package p063e6;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f27663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f27664b;

    protected a(IBinder iBinder, String str) {
        this.f27663a = iBinder;
        this.f27664b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f27663a;
    }

    protected final Parcel i0() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f27664b);
        return parcelObtain;
    }

    protected final Parcel l0(int i10, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f27663a.transact(2, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e10) {
                parcelObtain.recycle();
                throw e10;
            }
        } catch (Throwable th) {
            parcel.recycle();
            throw th;
        }
    }

    protected final void m0(int i10, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f27663a.transact(i10, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    protected final void n0(int i10, Parcel parcel) {
        try {
            this.f27663a.transact(1, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
