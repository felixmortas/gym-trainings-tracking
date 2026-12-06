package p152l0;

import android.os.Parcel;
import android.os.Parcelable;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class J implements Comparable, Parcelable {
    public static final Parcelable.Creator<J> CREATOR = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f31066d = N.I0(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f31067e = N.I0(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f31068f = N.I0(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31071c;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public J createFromParcel(Parcel parcel) {
            return new J(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public J[] newArray(int i10) {
            return new J[i10];
        }
    }

    public J(int i10, int i11, int i12) {
        this.f31069a = i10;
        this.f31070b = i11;
        this.f31071c = i12;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && J.class == obj.getClass()) {
            J j10 = (J) obj;
            if (this.f31069a == j10.f31069a && this.f31070b == j10.f31070b && this.f31071c == j10.f31071c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f31069a * 31) + this.f31070b) * 31) + this.f31071c;
    }

    public String toString() {
        return this.f31069a + "." + this.f31070b + "." + this.f31071c;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public int compareTo(J j10) {
        int i10 = this.f31069a - j10.f31069a;
        if (i10 != 0) {
            return i10;
        }
        int i11 = this.f31070b - j10.f31070b;
        return i11 == 0 ? this.f31071c - j10.f31071c : i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f31069a);
        parcel.writeInt(this.f31070b);
        parcel.writeInt(this.f31071c);
    }

    J(Parcel parcel) {
        this.f31069a = parcel.readInt();
        this.f31070b = parcel.readInt();
        this.f31071c = parcel.readInt();
    }
}
