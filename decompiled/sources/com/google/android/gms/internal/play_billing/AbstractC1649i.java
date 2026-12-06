package com.google.android.gms.internal.play_billing;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1649i implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f21711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f21712b;

    protected AbstractC1649i(IBinder iBinder, String str) {
        this.f21711a = iBinder;
        this.f21712b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f21711a;
    }

    protected final Parcel i0() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f21712b);
        return parcelObtain;
    }

    protected final Parcel l0(int i10, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f21711a.transact(i10, parcel, parcelObtain, 0);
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
            this.f21711a.transact(i10, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    protected final void n0(int i10, Parcel parcel) {
        try {
            this.f21711a.transact(i10, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
