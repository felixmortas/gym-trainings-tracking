package p086g1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class b extends i {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f28255b;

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

    public b(String str, byte[] bArr) {
        super(str);
        this.f28255b = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f28279a.equals(bVar.f28279a) && Arrays.equals(this.f28255b, bVar.f28255b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f28279a.hashCode()) * 31) + Arrays.hashCode(this.f28255b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f28279a);
        parcel.writeByteArray(this.f28255b);
    }

    b(Parcel parcel) {
        super((String) N.i(parcel.readString()));
        this.f28255b = (byte[]) N.i(parcel.createByteArray());
    }
}
