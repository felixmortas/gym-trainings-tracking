package p204p0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.primitives.f;
import java.util.Arrays;
import p152l0.A;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class a implements A.b {
    public static final Parcelable.Creator<a> CREATOR = new C0604a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f33526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33528d;

    /* JADX INFO: renamed from: p0.a$a, reason: collision with other inner class name */
    class C0604a implements Parcelable.Creator {
        C0604a() {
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

    /* synthetic */ a(Parcel parcel, C0604a c0604a) {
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
            if (this.f33525a.equals(aVar.f33525a) && Arrays.equals(this.f33526b, aVar.f33526b) && this.f33527c == aVar.f33527c && this.f33528d == aVar.f33528d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((527 + this.f33525a.hashCode()) * 31) + Arrays.hashCode(this.f33526b)) * 31) + this.f33527c) * 31) + this.f33528d;
    }

    public String toString() {
        String strI;
        int i10 = this.f33528d;
        if (i10 == 1) {
            strI = N.I(this.f33526b);
        } else if (i10 != 23) {
            strI = i10 != 67 ? N.w1(this.f33526b) : String.valueOf(f.f(this.f33526b));
        } else {
            strI = String.valueOf(Float.intBitsToFloat(f.f(this.f33526b)));
        }
        return "mdta: key=" + this.f33525a + ", value=" + strI;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f33525a);
        parcel.writeByteArray(this.f33526b);
        parcel.writeInt(this.f33527c);
        parcel.writeInt(this.f33528d);
    }

    public a(String str, byte[] bArr, int i10, int i11) {
        this.f33525a = str;
        this.f33526b = bArr;
        this.f33527c = i10;
        this.f33528d = i11;
    }

    private a(Parcel parcel) {
        this.f33525a = (String) N.i(parcel.readString());
        this.f33526b = (byte[]) N.i(parcel.createByteArray());
        this.f33527c = parcel.readInt();
        this.f33528d = parcel.readInt();
    }
}
