package p171m6;

import S5.T;
import T5.a;
import T5.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends a {
    public static final Parcelable.Creator<j> CREATOR = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f32247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final T f32248b;

    j(int i10, T t10) {
        this.f32247a = i10;
        this.f32248b = t10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.h(parcel, 1, this.f32247a);
        c.l(parcel, 2, this.f32248b, i10, false);
        c.b(parcel, iA);
    }
}
