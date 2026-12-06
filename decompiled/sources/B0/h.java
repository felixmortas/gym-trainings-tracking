package B0;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p152l0.A;

/* JADX INFO: loaded from: classes.dex */
public final class h implements A.b {
    public static final Parcelable.Creator<h> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f662c;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public h createFromParcel(Parcel parcel) {
            return new h(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public h[] newArray(int i10) {
            return new h[i10];
        }
    }

    public h(String str, String str2, List list) {
        this.f660a = str;
        this.f661b = str2;
        this.f662c = Collections.unmodifiableList(new ArrayList(list));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && h.class == obj.getClass()) {
            h hVar = (h) obj;
            if (TextUtils.equals(this.f660a, hVar.f660a) && TextUtils.equals(this.f661b, hVar.f661b) && this.f662c.equals(hVar.f662c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f660a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f661b;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f662c.hashCode();
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("HlsTrackMetadataEntry");
        if (this.f660a != null) {
            str = " [" + this.f660a + ", " + this.f661b + "]";
        } else {
            str = "";
        }
        sb2.append(str);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f660a);
        parcel.writeString(this.f661b);
        int size = this.f662c.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeParcelable((Parcelable) this.f662c.get(i11), 0);
        }
    }

    h(Parcel parcel) {
        this.f660a = parcel.readString();
        this.f661b = parcel.readString();
        int i10 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add((b) parcel.readParcelable(b.class.getClassLoader()));
        }
        this.f662c = Collections.unmodifiableList(arrayList);
    }

    public static final class b implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f664b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f665c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f666d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f667e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f668f;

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

        public b(int i10, int i11, String str, String str2, String str3, String str4) {
            this.f663a = i10;
            this.f664b = i11;
            this.f665c = str;
            this.f666d = str2;
            this.f667e = str3;
            this.f668f = str4;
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
                if (this.f663a == bVar.f663a && this.f664b == bVar.f664b && TextUtils.equals(this.f665c, bVar.f665c) && TextUtils.equals(this.f666d, bVar.f666d) && TextUtils.equals(this.f667e, bVar.f667e) && TextUtils.equals(this.f668f, bVar.f668f)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i10 = ((this.f663a * 31) + this.f664b) * 31;
            String str = this.f665c;
            int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f666d;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f667e;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.f668f;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f663a);
            parcel.writeInt(this.f664b);
            parcel.writeString(this.f665c);
            parcel.writeString(this.f666d);
            parcel.writeString(this.f667e);
            parcel.writeString(this.f668f);
        }

        b(Parcel parcel) {
            this.f663a = parcel.readInt();
            this.f664b = parcel.readInt();
            this.f665c = parcel.readString();
            this.f666d = parcel.readString();
            this.f667e = parcel.readString();
            this.f668f = parcel.readString();
        }
    }
}
