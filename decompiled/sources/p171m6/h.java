package p171m6;

import Q5.k;
import T5.a;
import T5.c;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends a implements k {
    public static final Parcelable.Creator<h> CREATOR = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f32245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f32246b;

    public h(List list, String str) {
        this.f32245a = list;
        this.f32246b = str;
    }

    @Override // Q5.k
    public final Status getStatus() {
        return this.f32246b != null ? Status.f20845f : Status.f20849j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        List list = this.f32245a;
        int iA = c.a(parcel);
        c.n(parcel, 1, list, false);
        c.m(parcel, 2, this.f32246b, false);
        c.b(parcel, iA);
    }
}
