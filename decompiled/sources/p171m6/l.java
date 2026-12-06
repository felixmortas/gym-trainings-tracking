package p171m6;

import P5.C0838b;
import S5.V;
import T5.a;
import T5.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends a {
    public static final Parcelable.Creator<l> CREATOR = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f32249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0838b f32250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final V f32251c;

    l(int i10, C0838b c0838b, V v10) {
        this.f32249a = i10;
        this.f32250b = c0838b;
        this.f32251c = v10;
    }

    public final C0838b d() {
        return this.f32250b;
    }

    public final V j() {
        return this.f32251c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.h(parcel, 1, this.f32249a);
        c.l(parcel, 2, this.f32250b, i10, false);
        c.l(parcel, 3, this.f32251c, i10, false);
        c.b(parcel, iA);
    }
}
