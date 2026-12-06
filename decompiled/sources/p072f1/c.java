package p072f1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p152l0.A;
import p152l0.z;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public final class c implements A.b {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f27836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f27838c;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c[] newArray(int i10) {
            return new c[i10];
        }
    }

    public c(byte[] bArr, String str, String str2) {
        this.f27836a = bArr;
        this.f27837b = str;
        this.f27838c = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f27836a, ((c) obj).f27836a);
    }

    @Override // l0.A.b
    public void h(z.b bVar) {
        String str = this.f27837b;
        if (str != null) {
            bVar.n0(str);
        }
    }

    public int hashCode() {
        return Arrays.hashCode(this.f27836a);
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.f27837b, this.f27838c, Integer.valueOf(this.f27836a.length));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeByteArray(this.f27836a);
        parcel.writeString(this.f27837b);
        parcel.writeString(this.f27838c);
    }

    c(Parcel parcel) {
        this.f27836a = (byte[]) AbstractC2240a.e(parcel.createByteArray());
        this.f27837b = parcel.readString();
        this.f27838c = parcel.readString();
    }
}
