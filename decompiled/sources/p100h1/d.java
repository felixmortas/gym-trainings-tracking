package p100h1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.primitives.c;
import p152l0.A;

/* JADX INFO: loaded from: classes.dex */
public final class d implements A.b {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f29289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29290b;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d createFromParcel(Parcel parcel) {
            return new d(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d[] newArray(int i10) {
            return new d[i10];
        }
    }

    /* synthetic */ d(Parcel parcel, a aVar) {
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
        if (obj != null && d.class == obj.getClass()) {
            d dVar = (d) obj;
            if (this.f29289a == dVar.f29289a && this.f29290b == dVar.f29290b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + c.a(this.f29289a)) * 31) + this.f29290b;
    }

    public String toString() {
        return "smta: captureFrameRate=" + this.f29289a + ", svcTemporalLayerCount=" + this.f29290b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeFloat(this.f29289a);
        parcel.writeInt(this.f29290b);
    }

    public d(float f10, int i10) {
        this.f29289a = f10;
        this.f29290b = i10;
    }

    private d(Parcel parcel) {
        this.f29289a = parcel.readFloat();
        this.f29290b = parcel.readInt();
    }
}
