package p105h6;

import T5.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: h6.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2034c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = b.t(parcel);
        Status status = null;
        while (parcel.dataPosition() < iT) {
            int iM = b.m(parcel);
            if (b.j(iM) != 1) {
                b.s(parcel, iM);
            } else {
                status = (Status) b.d(parcel, iM, Status.CREATOR);
            }
        }
        b.i(parcel, iT);
        return new C2033b(status);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i10) {
        return new C2033b[i10];
    }
}
