package S5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: S5.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0894f extends T5.a {
    public static final Parcelable.Creator<C0894f> CREATOR = new p0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0906s f7149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f7150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f7151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f7152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f7153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f7154f;

    public C0894f(C0906s c0906s, boolean z10, boolean z11, int[] iArr, int i10, int[] iArr2) {
        this.f7149a = c0906s;
        this.f7150b = z10;
        this.f7151c = z11;
        this.f7152d = iArr;
        this.f7153e = i10;
        this.f7154f = iArr2;
    }

    public int d() {
        return this.f7153e;
    }

    public int[] j() {
        return this.f7152d;
    }

    public int[] o() {
        return this.f7154f;
    }

    public boolean v() {
        return this.f7150b;
    }

    public boolean w() {
        return this.f7151c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = T5.c.a(parcel);
        T5.c.l(parcel, 1, this.f7149a, i10, false);
        T5.c.c(parcel, 2, v());
        T5.c.c(parcel, 3, w());
        T5.c.i(parcel, 4, j(), false);
        T5.c.h(parcel, 5, d());
        T5.c.i(parcel, 6, o(), false);
        T5.c.b(parcel, iA);
    }

    public final C0906s x() {
        return this.f7149a;
    }
}
