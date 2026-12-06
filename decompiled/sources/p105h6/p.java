package p105h6;

import S5.C0892d;
import T5.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.react.uimanager.Spacing;
import com.google.android.gms.location.LocationRequest;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class p implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = b.t(parcel);
        List listH = o.f29383l;
        LocationRequest locationRequest = null;
        String strE = null;
        String strE2 = null;
        String strE3 = null;
        boolean zK = false;
        boolean zK2 = false;
        boolean zK3 = false;
        boolean zK4 = false;
        boolean zK5 = false;
        long jP = Long.MAX_VALUE;
        while (parcel.dataPosition() < iT) {
            int iM = b.m(parcel);
            int iJ = b.j(iM);
            if (iJ != 1) {
                switch (iJ) {
                    case 5:
                        listH = b.h(parcel, iM, C0892d.CREATOR);
                        break;
                    case 6:
                        strE = b.e(parcel, iM);
                        break;
                    case 7:
                        zK = b.k(parcel, iM);
                        break;
                    case 8:
                        zK2 = b.k(parcel, iM);
                        break;
                    case Spacing.BLOCK /* 9 */:
                        zK3 = b.k(parcel, iM);
                        break;
                    case Spacing.BLOCK_END /* 10 */:
                        strE2 = b.e(parcel, iM);
                        break;
                    case Spacing.BLOCK_START /* 11 */:
                        zK4 = b.k(parcel, iM);
                        break;
                    case 12:
                        zK5 = b.k(parcel, iM);
                        break;
                    case 13:
                        strE3 = b.e(parcel, iM);
                        break;
                    case 14:
                        jP = b.p(parcel, iM);
                        break;
                    default:
                        b.s(parcel, iM);
                        break;
                }
            } else {
                locationRequest = (LocationRequest) b.d(parcel, iM, LocationRequest.CREATOR);
            }
        }
        b.i(parcel, iT);
        return new o(locationRequest, listH, strE, zK, zK2, zK3, strE2, zK4, zK5, strE3, jP);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i10) {
        return new o[i10];
    }
}
