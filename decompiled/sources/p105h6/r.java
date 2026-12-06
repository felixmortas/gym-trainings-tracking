package p105h6;

import T5.b;
import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class r implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = b.t(parcel);
        int iO = 1;
        o oVar = null;
        IBinder iBinderN = null;
        PendingIntent pendingIntent = null;
        IBinder iBinderN2 = null;
        IBinder iBinderN3 = null;
        while (parcel.dataPosition() < iT) {
            int iM = b.m(parcel);
            switch (b.j(iM)) {
                case 1:
                    iO = b.o(parcel, iM);
                    break;
                case 2:
                    oVar = (o) b.d(parcel, iM, o.CREATOR);
                    break;
                case 3:
                    iBinderN = b.n(parcel, iM);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) b.d(parcel, iM, PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinderN2 = b.n(parcel, iM);
                    break;
                case 6:
                    iBinderN3 = b.n(parcel, iM);
                    break;
                default:
                    b.s(parcel, iM);
                    break;
            }
        }
        b.i(parcel, iT);
        return new q(iO, oVar, iBinderN, pendingIntent, iBinderN2, iBinderN3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i10) {
        return new q[i10];
    }
}
