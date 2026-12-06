package p086g1;

import android.os.Parcel;
import android.os.Parcelable;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class e extends i {
    public static final Parcelable.Creator<e> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f28269d;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e createFromParcel(Parcel parcel) {
            return new e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public e[] newArray(int i10) {
            return new e[i10];
        }
    }

    public e(String str, String str2, String str3) {
        super("COMM");
        this.f28267b = str;
        this.f28268c = str2;
        this.f28269d = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (N.c(this.f28268c, eVar.f28268c) && N.c(this.f28267b, eVar.f28267b) && N.c(this.f28269d, eVar.f28269d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f28267b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f28268c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f28269d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // p086g1.i
    public String toString() {
        return this.f28279a + ": language=" + this.f28267b + ", description=" + this.f28268c + ", text=" + this.f28269d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f28279a);
        parcel.writeString(this.f28267b);
        parcel.writeString(this.f28269d);
    }

    e(Parcel parcel) {
        super("COMM");
        this.f28267b = (String) N.i(parcel.readString());
        this.f28268c = (String) N.i(parcel.readString());
        this.f28269d = (String) N.i(parcel.readString());
    }
}
