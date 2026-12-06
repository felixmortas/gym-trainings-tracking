package S5;

import android.os.Parcel;
import android.os.Parcelable;
import com.revenuecat.purchases.common.Constants;

/* JADX INFO: renamed from: S5.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0892d extends T5.a {
    public static final Parcelable.Creator<C0892d> CREATOR = new C0912y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7128b;

    public C0892d(int i10, String str) {
        this.f7127a = i10;
        this.f7128b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0892d)) {
            return false;
        }
        C0892d c0892d = (C0892d) obj;
        return c0892d.f7127a == this.f7127a && AbstractC0903o.a(c0892d.f7128b, this.f7128b);
    }

    public final int hashCode() {
        return this.f7127a;
    }

    public final String toString() {
        return this.f7127a + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + this.f7128b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f7127a;
        int iA = T5.c.a(parcel);
        T5.c.h(parcel, 1, i11);
        T5.c.m(parcel, 2, this.f7128b, false);
        T5.c.b(parcel, iA);
    }
}
