package p105h6;

import Q5.k;
import T5.a;
import T5.c;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: h6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2033b extends a implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Status f29373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C2033b f29372b = new C2033b(Status.f20845f);
    public static final Parcelable.Creator<C2033b> CREATOR = new C2034c();

    public C2033b(Status status) {
        this.f29373a = status;
    }

    @Override // Q5.k
    public final Status getStatus() {
        return this.f29373a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.l(parcel, 1, this.f29373a, i10, false);
        c.b(parcel, iA);
    }
}
