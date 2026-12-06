package p100h1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.primitives.h;
import p152l0.A;

/* JADX INFO: loaded from: classes.dex */
public final class a implements A.b {
    public static final Parcelable.Creator<a> CREATOR = new C0549a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f29279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f29281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f29282d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f29283e;

    /* JADX INFO: renamed from: h1.a$a, reason: collision with other inner class name */
    class C0549a implements Parcelable.Creator {
        C0549a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    /* synthetic */ a(Parcel parcel, C0549a c0549a) {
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
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f29279a == aVar.f29279a && this.f29280b == aVar.f29280b && this.f29281c == aVar.f29281c && this.f29282d == aVar.f29282d && this.f29283e == aVar.f29283e) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + h.a(this.f29279a)) * 31) + h.a(this.f29280b)) * 31) + h.a(this.f29281c)) * 31) + h.a(this.f29282d)) * 31) + h.a(this.f29283e);
    }

    public String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f29279a + ", photoSize=" + this.f29280b + ", photoPresentationTimestampUs=" + this.f29281c + ", videoStartPosition=" + this.f29282d + ", videoSize=" + this.f29283e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f29279a);
        parcel.writeLong(this.f29280b);
        parcel.writeLong(this.f29281c);
        parcel.writeLong(this.f29282d);
        parcel.writeLong(this.f29283e);
    }

    public a(long j10, long j11, long j12, long j13, long j14) {
        this.f29279a = j10;
        this.f29280b = j11;
        this.f29281c = j12;
        this.f29282d = j13;
        this.f29283e = j14;
    }

    private a(Parcel parcel) {
        this.f29279a = parcel.readLong();
        this.f29280b = parcel.readLong();
        this.f29281c = parcel.readLong();
        this.f29282d = parcel.readLong();
        this.f29283e = parcel.readLong();
    }
}
