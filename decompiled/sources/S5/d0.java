package S5;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
final class d0 implements InterfaceC0901m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f7129a;

    d0(IBinder iBinder) {
        this.f7129a = iBinder;
    }

    @Override // S5.InterfaceC0901m
    public final void E(InterfaceC0900l interfaceC0900l, C0895g c0895g) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder(interfaceC0900l != null ? interfaceC0900l.asBinder() : null);
            if (c0895g != null) {
                parcelObtain.writeInt(1);
                q0.a(c0895g, parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.f7129a.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f7129a;
    }
}
