package p086g1;

import android.os.Parcel;
import android.os.Parcelable;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class o extends i {
    public static final Parcelable.Creator<o> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28295c;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public o createFromParcel(Parcel parcel) {
            return new o(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public o[] newArray(int i10) {
            return new o[i10];
        }
    }

    public o(String str, String str2, String str3) {
        super(str);
        this.f28294b = str2;
        this.f28295c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o.class == obj.getClass()) {
            o oVar = (o) obj;
            if (this.f28279a.equals(oVar.f28279a) && N.c(this.f28294b, oVar.f28294b) && N.c(this.f28295c, oVar.f28295c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (527 + this.f28279a.hashCode()) * 31;
        String str = this.f28294b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f28295c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // p086g1.i
    public String toString() {
        return this.f28279a + ": url=" + this.f28295c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f28279a);
        parcel.writeString(this.f28294b);
        parcel.writeString(this.f28295c);
    }

    o(Parcel parcel) {
        super((String) N.i(parcel.readString()));
        this.f28294b = parcel.readString();
        this.f28295c = (String) N.i(parcel.readString());
    }
}
