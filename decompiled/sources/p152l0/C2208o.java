package p152l0;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: renamed from: l0.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2208o implements Comparator, Parcelable {
    public static final Parcelable.Creator<C2208o> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b[] f31349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f31350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31352d;

    /* JADX INFO: renamed from: l0.o$a */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C2208o createFromParcel(Parcel parcel) {
            return new C2208o(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C2208o[] newArray(int i10) {
            return new C2208o[i10];
        }
    }

    /* JADX INFO: renamed from: l0.o$b */
    public static final class b implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f31353a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final UUID f31354b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f31355c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f31356d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f31357e;

        /* JADX INFO: renamed from: l0.o$b$a */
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

        public b(UUID uuid, String str, byte[] bArr) {
            this(uuid, null, str, bArr);
        }

        public boolean d(b bVar) {
            return o() && !bVar.o() && v(bVar.f31354b);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            b bVar = (b) obj;
            return N.c(this.f31355c, bVar.f31355c) && N.c(this.f31356d, bVar.f31356d) && N.c(this.f31354b, bVar.f31354b) && Arrays.equals(this.f31357e, bVar.f31357e);
        }

        public int hashCode() {
            if (this.f31353a == 0) {
                int iHashCode = this.f31354b.hashCode() * 31;
                String str = this.f31355c;
                this.f31353a = ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f31356d.hashCode()) * 31) + Arrays.hashCode(this.f31357e);
            }
            return this.f31353a;
        }

        public b j(byte[] bArr) {
            return new b(this.f31354b, this.f31355c, this.f31356d, bArr);
        }

        public boolean o() {
            return this.f31357e != null;
        }

        public boolean v(UUID uuid) {
            return AbstractC2202i.f31309a.equals(this.f31354b) || uuid.equals(this.f31354b);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeLong(this.f31354b.getMostSignificantBits());
            parcel.writeLong(this.f31354b.getLeastSignificantBits());
            parcel.writeString(this.f31355c);
            parcel.writeString(this.f31356d);
            parcel.writeByteArray(this.f31357e);
        }

        public b(UUID uuid, String str, String str2, byte[] bArr) {
            this.f31354b = (UUID) AbstractC2240a.e(uuid);
            this.f31355c = str;
            this.f31356d = B.t((String) AbstractC2240a.e(str2));
            this.f31357e = bArr;
        }

        b(Parcel parcel) {
            this.f31354b = new UUID(parcel.readLong(), parcel.readLong());
            this.f31355c = parcel.readString();
            this.f31356d = (String) N.i(parcel.readString());
            this.f31357e = parcel.createByteArray();
        }
    }

    public C2208o(List list) {
        this(null, false, (b[]) list.toArray(new b[0]));
    }

    private static boolean j(ArrayList arrayList, int i10, UUID uuid) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (((b) arrayList.get(i11)).f31354b.equals(uuid)) {
                return true;
            }
        }
        return false;
    }

    public static C2208o v(C2208o c2208o, C2208o c2208o2) {
        String str;
        ArrayList arrayList = new ArrayList();
        if (c2208o != null) {
            str = c2208o.f31351c;
            for (b bVar : c2208o.f31349a) {
                if (bVar.o()) {
                    arrayList.add(bVar);
                }
            }
        } else {
            str = null;
        }
        if (c2208o2 != null) {
            if (str == null) {
                str = c2208o2.f31351c;
            }
            int size = arrayList.size();
            for (b bVar2 : c2208o2.f31349a) {
                if (bVar2.o() && !j(arrayList, size, bVar2.f31354b)) {
                    arrayList.add(bVar2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C2208o(str, arrayList);
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compare(b bVar, b bVar2) {
        UUID uuid = AbstractC2202i.f31309a;
        if (uuid.equals(bVar.f31354b)) {
            return uuid.equals(bVar2.f31354b) ? 0 : 1;
        }
        return bVar.f31354b.compareTo(bVar2.f31354b);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C2208o.class == obj.getClass()) {
            C2208o c2208o = (C2208o) obj;
            if (N.c(this.f31351c, c2208o.f31351c) && Arrays.equals(this.f31349a, c2208o.f31349a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f31350b == 0) {
            String str = this.f31351c;
            this.f31350b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f31349a);
        }
        return this.f31350b;
    }

    public C2208o o(String str) {
        return N.c(this.f31351c, str) ? this : new C2208o(str, false, this.f31349a);
    }

    public b w(int i10) {
        return this.f31349a[i10];
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f31351c);
        parcel.writeTypedArray(this.f31349a, 0);
    }

    public C2208o x(C2208o c2208o) {
        String str;
        String str2 = this.f31351c;
        AbstractC2240a.g(str2 == null || (str = c2208o.f31351c) == null || TextUtils.equals(str2, str));
        String str3 = this.f31351c;
        if (str3 == null) {
            str3 = c2208o.f31351c;
        }
        return new C2208o(str3, (b[]) N.Y0(this.f31349a, c2208o.f31349a));
    }

    public C2208o(String str, List list) {
        this(str, false, (b[]) list.toArray(new b[0]));
    }

    public C2208o(b... bVarArr) {
        this((String) null, bVarArr);
    }

    public C2208o(String str, b... bVarArr) {
        this(str, true, bVarArr);
    }

    private C2208o(String str, boolean z10, b... bVarArr) {
        this.f31351c = str;
        bVarArr = z10 ? (b[]) bVarArr.clone() : bVarArr;
        this.f31349a = bVarArr;
        this.f31352d = bVarArr.length;
        Arrays.sort(bVarArr, this);
    }

    C2208o(Parcel parcel) {
        this.f31351c = parcel.readString();
        b[] bVarArr = (b[]) N.i((b[]) parcel.createTypedArray(b.CREATOR));
        this.f31349a = bVarArr;
        this.f31352d = bVarArr.length;
    }
}
