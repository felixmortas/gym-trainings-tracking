package p086g1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class f extends i {
    public static final Parcelable.Creator<f> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f28272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f28273e;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public f createFromParcel(Parcel parcel) {
            return new f(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public f[] newArray(int i10) {
            return new f[i10];
        }
    }

    public f(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f28270b = str;
        this.f28271c = str2;
        this.f28272d = str3;
        this.f28273e = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f.class == obj.getClass()) {
            f fVar = (f) obj;
            if (N.c(this.f28270b, fVar.f28270b) && N.c(this.f28271c, fVar.f28271c) && N.c(this.f28272d, fVar.f28272d) && Arrays.equals(this.f28273e, fVar.f28273e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f28270b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f28271c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f28272d;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Arrays.hashCode(this.f28273e);
    }

    @Override // p086g1.i
    public String toString() {
        return this.f28279a + ": mimeType=" + this.f28270b + ", filename=" + this.f28271c + ", description=" + this.f28272d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f28270b);
        parcel.writeString(this.f28271c);
        parcel.writeString(this.f28272d);
        parcel.writeByteArray(this.f28273e);
    }

    f(Parcel parcel) {
        super("GEOB");
        this.f28270b = (String) N.i(parcel.readString());
        this.f28271c = (String) N.i(parcel.readString());
        this.f28272d = (String) N.i(parcel.readString());
        this.f28273e = (byte[]) N.i(parcel.createByteArray());
    }
}
