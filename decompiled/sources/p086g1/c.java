package p086g1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class c extends i {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f28259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f28260f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i[] f28261g;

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

    public c(String str, int i10, int i11, long j10, long j11, i[] iVarArr) {
        super("CHAP");
        this.f28256b = str;
        this.f28257c = i10;
        this.f28258d = i11;
        this.f28259e = j10;
        this.f28260f = j11;
        this.f28261g = iVarArr;
    }

    @Override // p086g1.i, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f28257c == cVar.f28257c && this.f28258d == cVar.f28258d && this.f28259e == cVar.f28259e && this.f28260f == cVar.f28260f && N.c(this.f28256b, cVar.f28256b) && Arrays.equals(this.f28261g, cVar.f28261g)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (((((((527 + this.f28257c) * 31) + this.f28258d) * 31) + ((int) this.f28259e)) * 31) + ((int) this.f28260f)) * 31;
        String str = this.f28256b;
        return i10 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f28256b);
        parcel.writeInt(this.f28257c);
        parcel.writeInt(this.f28258d);
        parcel.writeLong(this.f28259e);
        parcel.writeLong(this.f28260f);
        parcel.writeInt(this.f28261g.length);
        for (i iVar : this.f28261g) {
            parcel.writeParcelable(iVar, 0);
        }
    }

    c(Parcel parcel) {
        super("CHAP");
        this.f28256b = (String) N.i(parcel.readString());
        this.f28257c = parcel.readInt();
        this.f28258d = parcel.readInt();
        this.f28259e = parcel.readLong();
        this.f28260f = parcel.readLong();
        int i10 = parcel.readInt();
        this.f28261g = new i[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            this.f28261g[i11] = (i) parcel.readParcelable(i.class.getClassLoader());
        }
    }
}
