package p204p0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.primitives.c;
import p152l0.A;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public final class b implements A.b {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f33529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f33530b;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i10) {
            return new b[i10];
        }
    }

    /* synthetic */ b(Parcel parcel, a aVar) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f33529a == bVar.f33529a && this.f33530b == bVar.f33530b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + c.a(this.f33529a)) * 31) + c.a(this.f33530b);
    }

    public String toString() {
        return "xyz: latitude=" + this.f33529a + ", longitude=" + this.f33530b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeFloat(this.f33529a);
        parcel.writeFloat(this.f33530b);
    }

    public b(float f10, float f11) {
        AbstractC2240a.b(f10 >= -90.0f && f10 <= 90.0f && f11 >= -180.0f && f11 <= 180.0f, "Invalid latitude or longitude");
        this.f33529a = f10;
        this.f33530b = f11;
    }

    private b(Parcel parcel) {
        this.f33529a = parcel.readFloat();
        this.f33530b = parcel.readFloat();
    }
}
