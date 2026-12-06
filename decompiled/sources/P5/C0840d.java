package P5;

import S5.AbstractC0903o;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: P5.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0840d extends T5.a {
    public static final Parcelable.Creator<C0840d> CREATOR = new u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f5752c;

    public C0840d(String str, int i10, long j10) {
        this.f5750a = str;
        this.f5751b = i10;
        this.f5752c = j10;
    }

    public long d() {
        long j10 = this.f5752c;
        return j10 == -1 ? this.f5751b : j10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0840d) {
            C0840d c0840d = (C0840d) obj;
            if (((getName() != null && getName().equals(c0840d.getName())) || (getName() == null && c0840d.getName() == null)) && d() == c0840d.d()) {
                return true;
            }
        }
        return false;
    }

    public String getName() {
        return this.f5750a;
    }

    public final int hashCode() {
        return AbstractC0903o.b(getName(), Long.valueOf(d()));
    }

    public final String toString() {
        AbstractC0903o.a aVarC = AbstractC0903o.c(this);
        aVarC.a("name", getName());
        aVarC.a("version", Long.valueOf(d()));
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = T5.c.a(parcel);
        T5.c.m(parcel, 1, getName(), false);
        T5.c.h(parcel, 2, this.f5751b);
        T5.c.j(parcel, 3, d());
        T5.c.b(parcel, iA);
    }

    public C0840d(String str, long j10) {
        this.f5750a = str;
        this.f5752c = j10;
        this.f5751b = -1;
    }
}
