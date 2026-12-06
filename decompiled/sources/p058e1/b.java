package p058e1;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.a.a.o.b.f;
import p152l0.A;
import p152l0.z;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public class b implements A.b {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27561b;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i10) {
            return new b[i10];
        }
    }

    public b(String str, String str2) {
        this.f27560a = K6.b.f(str);
        this.f27561b = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f27560a.equals(bVar.f27560a) && this.f27561b.equals(bVar.f27561b)) {
                return true;
            }
        }
        return false;
    }

    @Override // l0.A.b
    public void h(z.b bVar) {
        String str = this.f27560a;
        str.getClass();
        switch (str) {
            case "ALBUM":
                bVar.O(this.f27561b);
                break;
            case "TITLE":
                bVar.n0(this.f27561b);
                break;
            case "DESCRIPTION":
                bVar.V(this.f27561b);
                break;
            case "ALBUMARTIST":
                bVar.N(this.f27561b);
                break;
            case "ARTIST":
                bVar.P(this.f27561b);
                break;
        }
    }

    public int hashCode() {
        return ((527 + this.f27560a.hashCode()) * 31) + this.f27561b.hashCode();
    }

    public String toString() {
        return "VC: " + this.f27560a + f.f17905b + this.f27561b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f27560a);
        parcel.writeString(this.f27561b);
    }

    protected b(Parcel parcel) {
        this.f27560a = (String) N.i(parcel.readString());
        this.f27561b = (String) N.i(parcel.readString());
    }
}
