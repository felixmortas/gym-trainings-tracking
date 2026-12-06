package p100h1;

import K6.j;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.AbstractC1761p;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import p152l0.A;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class b implements A.b {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f29284a;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            ArrayList arrayList = new ArrayList();
            parcel.readList(arrayList, C0550b.class.getClassLoader());
            return new b(arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i10) {
            return new b[i10];
        }
    }

    /* JADX INFO: renamed from: h1.b$b, reason: collision with other inner class name */
    public static final class C0550b implements Parcelable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f29286a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f29287b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f29288c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Comparator f29285d = new Comparator() { // from class: h1.c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                b.C0550b c0550b = (b.C0550b) obj;
                b.C0550b c0550b2 = (b.C0550b) obj2;
                return AbstractC1761p.j().e(c0550b.f29286a, c0550b2.f29286a).e(c0550b.f29287b, c0550b2.f29287b).d(c0550b.f29288c, c0550b2.f29288c).i();
            }
        };
        public static final Parcelable.Creator<C0550b> CREATOR = new a();

        /* JADX INFO: renamed from: h1.b$b$a */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C0550b createFromParcel(Parcel parcel) {
                return new C0550b(parcel.readLong(), parcel.readLong(), parcel.readInt());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C0550b[] newArray(int i10) {
                return new C0550b[i10];
            }
        }

        public C0550b(long j10, long j11, int i10) {
            AbstractC2240a.a(j10 < j11);
            this.f29286a = j10;
            this.f29287b = j11;
            this.f29288c = i10;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && C0550b.class == obj.getClass()) {
                C0550b c0550b = (C0550b) obj;
                if (this.f29286a == c0550b.f29286a && this.f29287b == c0550b.f29287b && this.f29288c == c0550b.f29288c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return j.b(Long.valueOf(this.f29286a), Long.valueOf(this.f29287b), Integer.valueOf(this.f29288c));
        }

        public String toString() {
            return N.H("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", Long.valueOf(this.f29286a), Long.valueOf(this.f29287b), Integer.valueOf(this.f29288c));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeLong(this.f29286a);
            parcel.writeLong(this.f29287b);
            parcel.writeInt(this.f29288c);
        }
    }

    public b(List list) {
        this.f29284a = list;
        AbstractC2240a.a(!d(list));
    }

    private static boolean d(List list) {
        if (list.isEmpty()) {
            return false;
        }
        long j10 = ((C0550b) list.get(0)).f29287b;
        for (int i10 = 1; i10 < list.size(); i10++) {
            if (((C0550b) list.get(i10)).f29286a < j10) {
                return true;
            }
            j10 = ((C0550b) list.get(i10)).f29287b;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        return this.f29284a.equals(((b) obj).f29284a);
    }

    public int hashCode() {
        return this.f29284a.hashCode();
    }

    public String toString() {
        return "SlowMotion: segments=" + this.f29284a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeList(this.f29284a);
    }
}
