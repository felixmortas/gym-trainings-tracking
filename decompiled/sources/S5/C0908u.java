package S5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: S5.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0908u extends T5.a {
    public static final Parcelable.Creator<C0908u> CREATOR = new A();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f7232b;

    public C0908u(int i10, List list) {
        this.f7231a = i10;
        this.f7232b = list;
    }

    public final int d() {
        return this.f7231a;
    }

    public final List j() {
        return this.f7232b;
    }

    public final void o(C0902n c0902n) {
        if (this.f7232b == null) {
            this.f7232b = new ArrayList();
        }
        this.f7232b.add(c0902n);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = T5.c.a(parcel);
        T5.c.h(parcel, 1, this.f7231a);
        T5.c.p(parcel, 2, this.f7232b, false);
        T5.c.b(parcel, iA);
    }
}
