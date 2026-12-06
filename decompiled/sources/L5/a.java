package L5;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class a extends T5.a {
    public static final Parcelable.Creator<a> CREATOR = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f4524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bundle f4526c;

    a(int i10, int i11, Bundle bundle) {
        this.f4524a = i10;
        this.f4525b = i11;
        this.f4526c = bundle;
    }

    public int d() {
        return this.f4525b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = T5.c.a(parcel);
        T5.c.h(parcel, 1, this.f4524a);
        T5.c.h(parcel, 2, d());
        T5.c.d(parcel, 3, this.f4526c, false);
        T5.c.b(parcel, iA);
    }
}
