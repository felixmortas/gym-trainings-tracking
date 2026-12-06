package p058e1;

import K6.d;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p152l0.A;
import p152l0.z;
import p191o0.B;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class a implements A.b {
    public static final Parcelable.Creator<a> CREATOR = new C0523a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f27554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f27555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f27556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f27557f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f27558g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f27559h;

    /* JADX INFO: renamed from: e1.a$a, reason: collision with other inner class name */
    class C0523a implements Parcelable.Creator {
        C0523a() {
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

    public a(int i10, String str, String str2, int i11, int i12, int i13, int i14, byte[] bArr) {
        this.f27552a = i10;
        this.f27553b = str;
        this.f27554c = str2;
        this.f27555d = i11;
        this.f27556e = i12;
        this.f27557f = i13;
        this.f27558g = i14;
        this.f27559h = bArr;
    }

    public static a d(B b10) {
        int iQ = b10.q();
        String strT = p152l0.B.t(b10.F(b10.q(), d.f4282a));
        String strE = b10.E(b10.q());
        int iQ2 = b10.q();
        int iQ3 = b10.q();
        int iQ4 = b10.q();
        int iQ5 = b10.q();
        int iQ6 = b10.q();
        byte[] bArr = new byte[iQ6];
        b10.l(bArr, 0, iQ6);
        return new a(iQ, strT, strE, iQ2, iQ3, iQ4, iQ5, bArr);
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
            if (this.f27552a == aVar.f27552a && this.f27553b.equals(aVar.f27553b) && this.f27554c.equals(aVar.f27554c) && this.f27555d == aVar.f27555d && this.f27556e == aVar.f27556e && this.f27557f == aVar.f27557f && this.f27558g == aVar.f27558g && Arrays.equals(this.f27559h, aVar.f27559h)) {
                return true;
            }
        }
        return false;
    }

    @Override // l0.A.b
    public void h(z.b bVar) {
        bVar.J(this.f27559h, this.f27552a);
    }

    public int hashCode() {
        return ((((((((((((((527 + this.f27552a) * 31) + this.f27553b.hashCode()) * 31) + this.f27554c.hashCode()) * 31) + this.f27555d) * 31) + this.f27556e) * 31) + this.f27557f) * 31) + this.f27558g) * 31) + Arrays.hashCode(this.f27559h);
    }

    public String toString() {
        return "Picture: mimeType=" + this.f27553b + ", description=" + this.f27554c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f27552a);
        parcel.writeString(this.f27553b);
        parcel.writeString(this.f27554c);
        parcel.writeInt(this.f27555d);
        parcel.writeInt(this.f27556e);
        parcel.writeInt(this.f27557f);
        parcel.writeInt(this.f27558g);
        parcel.writeByteArray(this.f27559h);
    }

    a(Parcel parcel) {
        this.f27552a = parcel.readInt();
        this.f27553b = (String) N.i(parcel.readString());
        this.f27554c = (String) N.i(parcel.readString());
        this.f27555d = parcel.readInt();
        this.f27556e = parcel.readInt();
        this.f27557f = parcel.readInt();
        this.f27558g = parcel.readInt();
        this.f27559h = (byte[]) N.i(parcel.createByteArray());
    }
}
