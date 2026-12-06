package p086g1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class m extends i {
    public static final Parcelable.Creator<m> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f28290c;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m createFromParcel(Parcel parcel) {
            return new m(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public m[] newArray(int i10) {
            return new m[i10];
        }
    }

    public m(String str, byte[] bArr) {
        super("PRIV");
        this.f28289b = str;
        this.f28290c = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m.class == obj.getClass()) {
            m mVar = (m) obj;
            if (N.c(this.f28289b, mVar.f28289b) && Arrays.equals(this.f28290c, mVar.f28290c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f28289b;
        return ((527 + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.f28290c);
    }

    @Override // p086g1.i
    public String toString() {
        return this.f28279a + ": owner=" + this.f28289b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f28289b);
        parcel.writeByteArray(this.f28290c);
    }

    m(Parcel parcel) {
        super("PRIV");
        this.f28289b = (String) N.i(parcel.readString());
        this.f28290c = (byte[]) N.i(parcel.createByteArray());
    }
}
