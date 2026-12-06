package p086g1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p152l0.z;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class a extends i {
    public static final Parcelable.Creator<a> CREATOR = new C0545a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f28254e;

    /* JADX INFO: renamed from: g1.a$a, reason: collision with other inner class name */
    class C0545a implements Parcelable.Creator {
        C0545a() {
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

    public a(String str, String str2, int i10, byte[] bArr) {
        super("APIC");
        this.f28251b = str;
        this.f28252c = str2;
        this.f28253d = i10;
        this.f28254e = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f28253d == aVar.f28253d && N.c(this.f28251b, aVar.f28251b) && N.c(this.f28252c, aVar.f28252c) && Arrays.equals(this.f28254e, aVar.f28254e)) {
                return true;
            }
        }
        return false;
    }

    @Override // l0.A.b
    public void h(z.b bVar) {
        bVar.J(this.f28254e, this.f28253d);
    }

    public int hashCode() {
        int i10 = (527 + this.f28253d) * 31;
        String str = this.f28251b;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f28252c;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f28254e);
    }

    @Override // p086g1.i
    public String toString() {
        return this.f28279a + ": mimeType=" + this.f28251b + ", description=" + this.f28252c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f28251b);
        parcel.writeString(this.f28252c);
        parcel.writeInt(this.f28253d);
        parcel.writeByteArray(this.f28254e);
    }

    a(Parcel parcel) {
        super("APIC");
        this.f28251b = (String) N.i(parcel.readString());
        this.f28252c = parcel.readString();
        this.f28253d = parcel.readInt();
        this.f28254e = (byte[]) N.i(parcel.createByteArray());
    }
}
