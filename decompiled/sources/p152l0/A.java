package p152l0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.primitives.h;
import java.util.Arrays;
import java.util.List;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class A implements Parcelable {
    public static final Parcelable.Creator<A> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b[] f31020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f31021b;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public A createFromParcel(Parcel parcel) {
            return new A(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public A[] newArray(int i10) {
            return new A[i10];
        }
    }

    public A(b... bVarArr) {
        this(-9223372036854775807L, bVarArr);
    }

    public A d(b... bVarArr) {
        return bVarArr.length == 0 ? this : new A(this.f31021b, (b[]) N.Y0(this.f31020a, bVarArr));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && A.class == obj.getClass()) {
            A a10 = (A) obj;
            if (Arrays.equals(this.f31020a, a10.f31020a) && this.f31021b == a10.f31021b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f31020a) * 31) + h.a(this.f31021b);
    }

    public A j(A a10) {
        return a10 == null ? this : d(a10.f31020a);
    }

    public A o(long j10) {
        return this.f31021b == j10 ? this : new A(j10, this.f31020a);
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("entries=");
        sb2.append(Arrays.toString(this.f31020a));
        if (this.f31021b == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + this.f31021b;
        }
        sb2.append(str);
        return sb2.toString();
    }

    public b v(int i10) {
        return this.f31020a[i10];
    }

    public int w() {
        return this.f31020a.length;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f31020a.length);
        for (b bVar : this.f31020a) {
            parcel.writeParcelable(bVar, 0);
        }
        parcel.writeLong(this.f31021b);
    }

    public A(long j10, b... bVarArr) {
        this.f31021b = j10;
        this.f31020a = bVarArr;
    }

    public A(List list) {
        this((b[]) list.toArray(new b[0]));
    }

    public A(long j10, List list) {
        this(j10, (b[]) list.toArray(new b[0]));
    }

    A(Parcel parcel) {
        this.f31020a = new b[parcel.readInt()];
        int i10 = 0;
        while (true) {
            b[] bVarArr = this.f31020a;
            if (i10 < bVarArr.length) {
                bVarArr[i10] = (b) parcel.readParcelable(b.class.getClassLoader());
                i10++;
            } else {
                this.f31021b = parcel.readLong();
                return;
            }
        }
    }

    public interface b extends Parcelable {
        default C2212t a() {
            return null;
        }

        default byte[] t() {
            return null;
        }

        default void h(z.b bVar) {
        }
    }
}
