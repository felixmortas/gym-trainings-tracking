package S5;

import P5.C0840d;
import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.react.uimanager.Spacing;
import com.google.android.gms.common.api.Scope;
import io.sentry.SentryLockReason;

/* JADX INFO: loaded from: classes2.dex */
public final class q0 implements Parcelable.Creator {
    static void a(C0895g c0895g, Parcel parcel, int i10) {
        int iA = T5.c.a(parcel);
        T5.c.h(parcel, 1, c0895g.f7157a);
        T5.c.h(parcel, 2, c0895g.f7158b);
        T5.c.h(parcel, 3, c0895g.f7159c);
        T5.c.m(parcel, 4, c0895g.f7160d, false);
        T5.c.g(parcel, 5, c0895g.f7161e, false);
        T5.c.o(parcel, 6, c0895g.f7162f, i10, false);
        T5.c.d(parcel, 7, c0895g.f7163g, false);
        T5.c.l(parcel, 8, c0895g.f7164h, i10, false);
        T5.c.o(parcel, 10, c0895g.f7165i, i10, false);
        T5.c.o(parcel, 11, c0895g.f7166j, i10, false);
        T5.c.c(parcel, 12, c0895g.f7167k);
        T5.c.h(parcel, 13, c0895g.f7168l);
        T5.c.c(parcel, 14, c0895g.f7169m);
        T5.c.m(parcel, 15, c0895g.d(), false);
        T5.c.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iT = T5.b.t(parcel);
        Scope[] scopeArr = C0895g.f7155o;
        Bundle bundle = new Bundle();
        C0840d[] c0840dArr = C0895g.f7156p;
        C0840d[] c0840dArr2 = c0840dArr;
        String strE = null;
        IBinder iBinderN = null;
        Account account = null;
        String strE2 = null;
        int iO = 0;
        int iO2 = 0;
        int iO3 = 0;
        boolean zK = false;
        int iO4 = 0;
        boolean zK2 = false;
        while (parcel.dataPosition() < iT) {
            int iM = T5.b.m(parcel);
            switch (T5.b.j(iM)) {
                case 1:
                    iO = T5.b.o(parcel, iM);
                    break;
                case 2:
                    iO2 = T5.b.o(parcel, iM);
                    break;
                case 3:
                    iO3 = T5.b.o(parcel, iM);
                    break;
                case 4:
                    strE = T5.b.e(parcel, iM);
                    break;
                case 5:
                    iBinderN = T5.b.n(parcel, iM);
                    break;
                case 6:
                    scopeArr = (Scope[]) T5.b.g(parcel, iM, Scope.CREATOR);
                    break;
                case 7:
                    bundle = T5.b.a(parcel, iM);
                    break;
                case 8:
                    account = (Account) T5.b.d(parcel, iM, Account.CREATOR);
                    break;
                case Spacing.BLOCK /* 9 */:
                default:
                    T5.b.s(parcel, iM);
                    break;
                case Spacing.BLOCK_END /* 10 */:
                    c0840dArr = (C0840d[]) T5.b.g(parcel, iM, C0840d.CREATOR);
                    break;
                case Spacing.BLOCK_START /* 11 */:
                    c0840dArr2 = (C0840d[]) T5.b.g(parcel, iM, C0840d.CREATOR);
                    break;
                case 12:
                    zK = T5.b.k(parcel, iM);
                    break;
                case 13:
                    iO4 = T5.b.o(parcel, iM);
                    break;
                case 14:
                    zK2 = T5.b.k(parcel, iM);
                    break;
                case SentryLockReason.ANY /* 15 */:
                    strE2 = T5.b.e(parcel, iM);
                    break;
            }
        }
        T5.b.i(parcel, iT);
        return new C0895g(iO, iO2, iO3, strE, iBinderN, scopeArr, bundle, account, c0840dArr, c0840dArr2, zK, iO4, zK2, strE2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C0895g[i10];
    }
}
