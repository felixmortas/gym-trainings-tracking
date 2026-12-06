package p086g1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class l extends i {
    public static final Parcelable.Creator<l> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f28287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f28288f;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public l createFromParcel(Parcel parcel) {
            return new l(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public l[] newArray(int i10) {
            return new l[i10];
        }
    }

    public l(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f28284b = i10;
        this.f28285c = i11;
        this.f28286d = i12;
        this.f28287e = iArr;
        this.f28288f = iArr2;
    }

    @Override // p086g1.i, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l.class == obj.getClass()) {
            l lVar = (l) obj;
            if (this.f28284b == lVar.f28284b && this.f28285c == lVar.f28285c && this.f28286d == lVar.f28286d && Arrays.equals(this.f28287e, lVar.f28287e) && Arrays.equals(this.f28288f, lVar.f28288f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + this.f28284b) * 31) + this.f28285c) * 31) + this.f28286d) * 31) + Arrays.hashCode(this.f28287e)) * 31) + Arrays.hashCode(this.f28288f);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f28284b);
        parcel.writeInt(this.f28285c);
        parcel.writeInt(this.f28286d);
        parcel.writeIntArray(this.f28287e);
        parcel.writeIntArray(this.f28288f);
    }

    l(Parcel parcel) {
        super("MLLT");
        this.f28284b = parcel.readInt();
        this.f28285c = parcel.readInt();
        this.f28286d = parcel.readInt();
        this.f28287e = (int[]) N.i(parcel.createIntArray());
        this.f28288f = (int[]) N.i(parcel.createIntArray());
    }
}
