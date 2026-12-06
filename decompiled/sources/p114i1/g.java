package p114i1;

import android.os.Parcel;
import android.os.Parcelable;
import p191o0.B;
import p191o0.H;

/* JADX INFO: loaded from: classes.dex */
public final class g extends b {
    public static final Parcelable.Creator<g> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f29480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29481b;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public g createFromParcel(Parcel parcel) {
            return new g(parcel.readLong(), parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g[] newArray(int i10) {
            return new g[i10];
        }
    }

    /* synthetic */ g(long j10, long j11, a aVar) {
        this(j10, j11);
    }

    static g d(B b10, long j10, H h10) {
        long j11 = j(b10, j10);
        return new g(j11, h10.b(j11));
    }

    static long j(B b10, long j10) {
        long jH = b10.H();
        if ((128 & jH) != 0) {
            return 8589934591L & ((((jH & 1) << 32) | b10.J()) + j10);
        }
        return -9223372036854775807L;
    }

    @Override // p114i1.b
    public String toString() {
        return "SCTE-35 TimeSignalCommand { ptsTime=" + this.f29480a + ", playbackPositionUs= " + this.f29481b + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f29480a);
        parcel.writeLong(this.f29481b);
    }

    private g(long j10, long j11) {
        this.f29480a = j10;
        this.f29481b = j11;
    }
}
