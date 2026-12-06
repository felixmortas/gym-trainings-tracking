package S5;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: loaded from: classes2.dex */
public final class X extends T5.a {
    public static final Parcelable.Creator<X> CREATOR = new Y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f7087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f7089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Scope[] f7090d;

    X(int i10, int i11, int i12, Scope[] scopeArr) {
        this.f7087a = i10;
        this.f7088b = i11;
        this.f7089c = i12;
        this.f7090d = scopeArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f7087a;
        int iA = T5.c.a(parcel);
        T5.c.h(parcel, 1, i11);
        T5.c.h(parcel, 2, this.f7088b);
        T5.c.h(parcel, 3, this.f7089c);
        T5.c.o(parcel, 4, this.f7090d, i10, false);
        T5.c.b(parcel, iA);
    }
}
