package p171m6;

import Q5.k;
import T5.a;
import T5.c;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends a implements k {
    public static final Parcelable.Creator<b> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f32242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f32243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Intent f32244c;

    b(int i10, int i11, Intent intent) {
        this.f32242a = i10;
        this.f32243b = i11;
        this.f32244c = intent;
    }

    @Override // Q5.k
    public final Status getStatus() {
        return this.f32243b == 0 ? Status.f20845f : Status.f20849j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f32242a;
        int iA = c.a(parcel);
        c.h(parcel, 1, i11);
        c.h(parcel, 2, this.f32243b);
        c.l(parcel, 3, this.f32244c, i10, false);
        c.b(parcel, iA);
    }
}
