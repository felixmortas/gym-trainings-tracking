package p044d1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p152l0.A;
import p152l0.C2212t;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class a implements A.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f27424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f27425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f27426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f27427f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final C2212t f27420g = new C2212t.b().o0("application/id3").K();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final C2212t f27421h = new C2212t.b().o0("application/x-scte35").K();
    public static final Parcelable.Creator<a> CREATOR = new C0521a();

    /* JADX INFO: renamed from: d1.a$a, reason: collision with other inner class name */
    class C0521a implements Parcelable.Creator {
        C0521a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a(String str, String str2, long j10, long j11, byte[] bArr) {
        this.f27422a = str;
        this.f27423b = str2;
        this.f27424c = j10;
        this.f27425d = j11;
        this.f27426e = bArr;
    }

    @Override // l0.A.b
    public C2212t a() {
        String str = this.f27422a;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f27421h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f27420g;
            default:
                return null;
        }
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
            if (this.f27424c == aVar.f27424c && this.f27425d == aVar.f27425d && N.c(this.f27422a, aVar.f27422a) && N.c(this.f27423b, aVar.f27423b) && Arrays.equals(this.f27426e, aVar.f27426e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f27427f == 0) {
            String str = this.f27422a;
            int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f27423b;
            int iHashCode2 = str2 != null ? str2.hashCode() : 0;
            long j10 = this.f27424c;
            int i10 = (((iHashCode + iHashCode2) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f27425d;
            this.f27427f = ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + Arrays.hashCode(this.f27426e);
        }
        return this.f27427f;
    }

    @Override // l0.A.b
    public byte[] t() {
        if (a() != null) {
            return this.f27426e;
        }
        return null;
    }

    public String toString() {
        return "EMSG: scheme=" + this.f27422a + ", id=" + this.f27425d + ", durationMs=" + this.f27424c + ", value=" + this.f27423b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f27422a);
        parcel.writeString(this.f27423b);
        parcel.writeLong(this.f27424c);
        parcel.writeLong(this.f27425d);
        parcel.writeByteArray(this.f27426e);
    }

    a(Parcel parcel) {
        this.f27422a = (String) N.i(parcel.readString());
        this.f27423b = (String) N.i(parcel.readString());
        this.f27424c = parcel.readLong();
        this.f27425d = parcel.readLong();
        this.f27426e = (byte[]) N.i(parcel.createByteArray());
    }
}
