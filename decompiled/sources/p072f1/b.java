package p072f1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import java.util.Map;
import p152l0.A;
import p152l0.z;
import p191o0.AbstractC2240a;
import p191o0.N;
import p191o0.q;

/* JADX INFO: loaded from: classes.dex */
public final class b implements A.b {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f27832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f27833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f27834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f27835f;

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

    public b(int i10, String str, String str2, String str3, boolean z10, int i11) {
        AbstractC2240a.a(i11 == -1 || i11 > 0);
        this.f27830a = i10;
        this.f27831b = str;
        this.f27832c = str2;
        this.f27833d = str3;
        this.f27834e = z10;
        this.f27835f = i11;
    }

    public static b d(Map map) {
        boolean z10;
        int i10;
        String str;
        String str2;
        boolean zEquals;
        int i11;
        List list = (List) map.get("icy-br");
        boolean z11 = true;
        int i12 = -1;
        if (list != null) {
            String str3 = (String) list.get(0);
            try {
                i11 = Integer.parseInt(str3) * 1000;
                if (i11 > 0) {
                    z10 = true;
                } else {
                    try {
                        q.h("IcyHeaders", "Invalid bitrate: " + str3);
                        z10 = false;
                        i11 = -1;
                    } catch (NumberFormatException unused) {
                        q.h("IcyHeaders", "Invalid bitrate header: " + str3);
                        z10 = false;
                    }
                }
            } catch (NumberFormatException unused2) {
                i11 = -1;
            }
            i10 = i11;
        } else {
            z10 = false;
            i10 = -1;
        }
        List list2 = (List) map.get("icy-genre");
        String str4 = null;
        if (list2 != null) {
            str4 = (String) list2.get(0);
            z10 = true;
        }
        List list3 = (List) map.get("icy-name");
        if (list3 != null) {
            str = (String) list3.get(0);
            z10 = true;
        } else {
            str = str4;
        }
        List list4 = (List) map.get("icy-url");
        if (list4 != null) {
            str2 = (String) list4.get(0);
            z10 = true;
        } else {
            str2 = str4;
        }
        List list5 = (List) map.get("icy-pub");
        if (list5 != null) {
            zEquals = ((String) list5.get(0)).equals("1");
            z10 = true;
        } else {
            zEquals = false;
        }
        List list6 = (List) map.get("icy-metaint");
        if (list6 != null) {
            String str5 = (String) list6.get(0);
            try {
                int i13 = Integer.parseInt(str5);
                if (i13 > 0) {
                    i12 = i13;
                } else {
                    try {
                        q.h("IcyHeaders", "Invalid metadata interval: " + str5);
                        z11 = z10;
                    } catch (NumberFormatException unused3) {
                        i12 = i13;
                        q.h("IcyHeaders", "Invalid metadata interval: " + str5);
                    }
                }
                z10 = z11;
            } catch (NumberFormatException unused4) {
            }
        }
        return z10 ? new b(i10, str4, str, str2, zEquals, i12) : null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f27830a == bVar.f27830a && N.c(this.f27831b, bVar.f27831b) && N.c(this.f27832c, bVar.f27832c) && N.c(this.f27833d, bVar.f27833d) && this.f27834e == bVar.f27834e && this.f27835f == bVar.f27835f) {
                return true;
            }
        }
        return false;
    }

    @Override // l0.A.b
    public void h(z.b bVar) {
        String str = this.f27832c;
        if (str != null) {
            bVar.l0(str);
        }
        String str2 = this.f27831b;
        if (str2 != null) {
            bVar.b0(str2);
        }
    }

    public int hashCode() {
        int i10 = (527 + this.f27830a) * 31;
        String str = this.f27831b;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f27832c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f27833d;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f27834e ? 1 : 0)) * 31) + this.f27835f;
    }

    public String toString() {
        return "IcyHeaders: name=\"" + this.f27832c + "\", genre=\"" + this.f27831b + "\", bitrate=" + this.f27830a + ", metadataInterval=" + this.f27835f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f27830a);
        parcel.writeString(this.f27831b);
        parcel.writeString(this.f27832c);
        parcel.writeString(this.f27833d);
        N.B1(parcel, this.f27834e);
        parcel.writeInt(this.f27835f);
    }

    b(Parcel parcel) {
        this.f27830a = parcel.readInt();
        this.f27831b = parcel.readString();
        this.f27832c = parcel.readString();
        this.f27833d = parcel.readString();
        this.f27834e = N.e1(parcel);
        this.f27835f = parcel.readInt();
    }
}
