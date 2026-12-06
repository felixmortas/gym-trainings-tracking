package p114i1;

import android.os.Parcel;
import android.os.Parcelable;
import p191o0.B;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class a extends b {
    public static final Parcelable.Creator<a> CREATOR = new C0555a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f29444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f29446c;

    /* JADX INFO: renamed from: i1.a$a, reason: collision with other inner class name */
    class C0555a implements Parcelable.Creator {
        C0555a() {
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

    /* synthetic */ a(Parcel parcel, C0555a c0555a) {
        this(parcel);
    }

    static a d(B b10, int i10, long j10) {
        long J10 = b10.J();
        int i11 = i10 - 4;
        byte[] bArr = new byte[i11];
        b10.l(bArr, 0, i11);
        return new a(J10, bArr, j10);
    }

    @Override // p114i1.b
    public String toString() {
        return "SCTE-35 PrivateCommand { ptsAdjustment=" + this.f29444a + ", identifier= " + this.f29445b + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f29444a);
        parcel.writeLong(this.f29445b);
        parcel.writeByteArray(this.f29446c);
    }

    private a(long j10, byte[] bArr, long j11) {
        this.f29444a = j11;
        this.f29445b = j10;
        this.f29446c = bArr;
    }

    private a(Parcel parcel) {
        this.f29444a = parcel.readLong();
        this.f29445b = parcel.readLong();
        this.f29446c = (byte[]) N.i(parcel.createByteArray());
    }
}
