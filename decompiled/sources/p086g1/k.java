package p086g1;

import android.os.Parcel;
import android.os.Parcelable;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class k extends i {
    public static final Parcelable.Creator<k> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f28283d;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k createFromParcel(Parcel parcel) {
            return new k(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public k[] newArray(int i10) {
            return new k[i10];
        }
    }

    public k(String str, String str2, String str3) {
        super("----");
        this.f28281b = str;
        this.f28282c = str2;
        this.f28283d = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k.class == obj.getClass()) {
            k kVar = (k) obj;
            if (N.c(this.f28282c, kVar.f28282c) && N.c(this.f28281b, kVar.f28281b) && N.c(this.f28283d, kVar.f28283d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f28281b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f28282c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f28283d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // p086g1.i
    public String toString() {
        return this.f28279a + ": domain=" + this.f28281b + ", description=" + this.f28282c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f28279a);
        parcel.writeString(this.f28281b);
        parcel.writeString(this.f28283d);
    }

    k(Parcel parcel) {
        super("----");
        this.f28281b = (String) N.i(parcel.readString());
        this.f28282c = (String) N.i(parcel.readString());
        this.f28283d = (String) N.i(parcel.readString());
    }
}
