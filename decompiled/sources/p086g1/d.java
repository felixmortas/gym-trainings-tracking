package p086g1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class d extends i {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f28263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f28264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f28265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i[] f28266f;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d createFromParcel(Parcel parcel) {
            return new d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d[] newArray(int i10) {
            return new d[i10];
        }
    }

    public d(String str, boolean z10, boolean z11, String[] strArr, i[] iVarArr) {
        super("CTOC");
        this.f28262b = str;
        this.f28263c = z10;
        this.f28264d = z11;
        this.f28265e = strArr;
        this.f28266f = iVarArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            d dVar = (d) obj;
            if (this.f28263c == dVar.f28263c && this.f28264d == dVar.f28264d && N.c(this.f28262b, dVar.f28262b) && Arrays.equals(this.f28265e, dVar.f28265e) && Arrays.equals(this.f28266f, dVar.f28266f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (((527 + (this.f28263c ? 1 : 0)) * 31) + (this.f28264d ? 1 : 0)) * 31;
        String str = this.f28262b;
        return i10 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f28262b);
        parcel.writeByte(this.f28263c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f28264d ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f28265e);
        parcel.writeInt(this.f28266f.length);
        for (i iVar : this.f28266f) {
            parcel.writeParcelable(iVar, 0);
        }
    }

    d(Parcel parcel) {
        super("CTOC");
        this.f28262b = (String) N.i(parcel.readString());
        this.f28263c = parcel.readByte() != 0;
        this.f28264d = parcel.readByte() != 0;
        this.f28265e = (String[]) N.i(parcel.createStringArray());
        int i10 = parcel.readInt();
        this.f28266f = new i[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            this.f28266f[i11] = (i) parcel.readParcelable(i.class.getClassLoader());
        }
    }
}
