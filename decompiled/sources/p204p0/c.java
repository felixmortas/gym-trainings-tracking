package p204p0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.primitives.h;
import p152l0.A;

/* JADX INFO: loaded from: classes.dex */
public final class c implements A.b {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f33531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f33532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f33533c;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c createFromParcel(Parcel parcel) {
            return new c(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c[] newArray(int i10) {
            return new c[i10];
        }
    }

    /* synthetic */ c(Parcel parcel, a aVar) {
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
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f33531a == cVar.f33531a && this.f33532b == cVar.f33532b && this.f33533c == cVar.f33533c;
    }

    public int hashCode() {
        return ((((527 + h.a(this.f33531a)) * 31) + h.a(this.f33532b)) * 31) + h.a(this.f33533c);
    }

    public String toString() {
        return "Mp4Timestamp: creation time=" + this.f33531a + ", modification time=" + this.f33532b + ", timescale=" + this.f33533c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f33531a);
        parcel.writeLong(this.f33532b);
        parcel.writeLong(this.f33533c);
    }

    public c(long j10, long j11, long j12) {
        this.f33531a = j10;
        this.f33532b = j11;
        this.f33533c = j12;
    }

    private c(Parcel parcel) {
        this.f33531a = parcel.readLong();
        this.f33532b = parcel.readLong();
        this.f33533c = parcel.readLong();
    }
}
