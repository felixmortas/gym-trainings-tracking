package S5;

import P5.C0838b;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class V extends T5.a {
    public static final Parcelable.Creator<V> CREATOR = new W();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f7082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final IBinder f7083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0838b f7084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f7085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f7086e;

    V(int i10, IBinder iBinder, C0838b c0838b, boolean z10, boolean z11) {
        this.f7082a = i10;
        this.f7083b = iBinder;
        this.f7084c = c0838b;
        this.f7085d = z10;
        this.f7086e = z11;
    }

    public final C0838b d() {
        return this.f7084c;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V)) {
            return false;
        }
        V v10 = (V) obj;
        return this.f7084c.equals(v10.f7084c) && AbstractC0903o.a(j(), v10.j());
    }

    public final InterfaceC0899k j() {
        IBinder iBinder = this.f7083b;
        if (iBinder == null) {
            return null;
        }
        return InterfaceC0899k.a.b(iBinder);
    }

    public final boolean o() {
        return this.f7085d;
    }

    public final boolean v() {
        return this.f7086e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = T5.c.a(parcel);
        T5.c.h(parcel, 1, this.f7082a);
        T5.c.g(parcel, 2, this.f7083b, false);
        T5.c.l(parcel, 3, this.f7084c, i10, false);
        T5.c.c(parcel, 4, this.f7085d);
        T5.c.c(parcel, 5, this.f7086e);
        T5.c.b(parcel, iA);
    }
}
