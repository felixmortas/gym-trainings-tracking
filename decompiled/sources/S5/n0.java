package S5;

import P5.C0840d;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class n0 extends T5.a {
    public static final Parcelable.Creator<n0> CREATOR = new o0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Bundle f7201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    C0840d[] f7202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f7203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    C0894f f7204d;

    n0(Bundle bundle, C0840d[] c0840dArr, int i10, C0894f c0894f) {
        this.f7201a = bundle;
        this.f7202b = c0840dArr;
        this.f7203c = i10;
        this.f7204d = c0894f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = T5.c.a(parcel);
        T5.c.d(parcel, 1, this.f7201a, false);
        T5.c.o(parcel, 2, this.f7202b, i10, false);
        T5.c.h(parcel, 3, this.f7203c);
        T5.c.l(parcel, 4, this.f7204d, i10, false);
        T5.c.b(parcel, iA);
    }
}
