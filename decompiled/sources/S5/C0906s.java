package S5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: S5.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0906s extends T5.a {
    public static final Parcelable.Creator<C0906s> CREATOR = new g0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f7218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f7219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f7220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f7221e;

    public C0906s(int i10, boolean z10, boolean z11, int i11, int i12) {
        this.f7217a = i10;
        this.f7218b = z10;
        this.f7219c = z11;
        this.f7220d = i11;
        this.f7221e = i12;
    }

    public int d() {
        return this.f7220d;
    }

    public int j() {
        return this.f7221e;
    }

    public boolean o() {
        return this.f7218b;
    }

    public boolean v() {
        return this.f7219c;
    }

    public int w() {
        return this.f7217a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = T5.c.a(parcel);
        T5.c.h(parcel, 1, w());
        T5.c.c(parcel, 2, o());
        T5.c.c(parcel, 3, v());
        T5.c.h(parcel, 4, d());
        T5.c.h(parcel, 5, j());
        T5.c.b(parcel, iA);
    }
}
