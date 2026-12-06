package p114i1;

import android.os.Parcel;
import android.os.Parcelable;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p191o0.B;
import p191o0.H;

/* JADX INFO: loaded from: classes.dex */
public final class d extends p114i1.b {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f29450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f29451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f29452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f29454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f29455f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f29456g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f29457h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f29458i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f29459j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f29460k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f29461l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f29462m;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d createFromParcel(Parcel parcel) {
            return new d(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d[] newArray(int i10) {
            return new d[i10];
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f29463a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f29464b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f29465c;

        /* synthetic */ b(int i10, long j10, long j11, a aVar) {
            this(i10, j10, j11);
        }

        public static b a(Parcel parcel) {
            return new b(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }

        public void b(Parcel parcel) {
            parcel.writeInt(this.f29463a);
            parcel.writeLong(this.f29464b);
            parcel.writeLong(this.f29465c);
        }

        private b(int i10, long j10, long j11) {
            this.f29463a = i10;
            this.f29464b = j10;
            this.f29465c = j11;
        }
    }

    /* synthetic */ d(Parcel parcel, a aVar) {
        this(parcel);
    }

    static d d(B b10, long j10, H h10) {
        List list;
        long j11;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i10;
        int iH;
        int iH2;
        boolean z14;
        long J10 = b10.J();
        boolean z15 = (b10.H() & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0;
        List list2 = Collections.EMPTY_LIST;
        long J11 = -9223372036854775807L;
        if (z15) {
            list = list2;
            j11 = -9223372036854775807L;
            z10 = false;
            z11 = false;
            z12 = false;
            z13 = false;
            i10 = 0;
            iH = 0;
            iH2 = 0;
        } else {
            int iH3 = b10.H();
            boolean z16 = (iH3 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0;
            boolean z17 = (iH3 & 64) != 0;
            boolean z18 = (iH3 & 32) != 0;
            boolean z19 = (iH3 & 16) != 0;
            long j12 = (!z17 || z19) ? -9223372036854775807L : g.j(b10, j10);
            if (!z17) {
                int iH4 = b10.H();
                ArrayList arrayList = new ArrayList(iH4);
                int i11 = 0;
                while (i11 < iH4) {
                    int iH5 = b10.H();
                    long j13 = !z19 ? g.j(b10, j10) : -9223372036854775807L;
                    arrayList.add(new b(iH5, j13, h10.b(j13), null));
                    i11++;
                    iH4 = iH4;
                }
                list2 = arrayList;
            }
            if (z18) {
                long jH = b10.H();
                boolean z20 = (128 & jH) != 0;
                J11 = ((((jH & 1) << 32) | b10.J()) * 1000) / 90;
                z14 = z20;
            } else {
                z14 = false;
            }
            int iN = b10.N();
            long j14 = j12;
            j11 = J11;
            J11 = j14;
            iH = b10.H();
            iH2 = b10.H();
            i10 = iN;
            z13 = z14;
            z10 = z16;
            z11 = z17;
            list = list2;
            z12 = z19;
        }
        return new d(J10, z15, z10, z11, z12, J11, h10.b(J11), list, z13, j11, i10, iH, iH2);
    }

    @Override // p114i1.b
    public String toString() {
        return "SCTE-35 SpliceInsertCommand { programSplicePts=" + this.f29455f + ", programSplicePlaybackPositionUs= " + this.f29456g + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f29450a);
        parcel.writeByte(this.f29451b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f29452c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f29453d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f29454e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f29455f);
        parcel.writeLong(this.f29456g);
        int size = this.f29457h.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            ((b) this.f29457h.get(i11)).b(parcel);
        }
        parcel.writeByte(this.f29458i ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f29459j);
        parcel.writeInt(this.f29460k);
        parcel.writeInt(this.f29461l);
        parcel.writeInt(this.f29462m);
    }

    private d(long j10, boolean z10, boolean z11, boolean z12, boolean z13, long j11, long j12, List list, boolean z14, long j13, int i10, int i11, int i12) {
        this.f29450a = j10;
        this.f29451b = z10;
        this.f29452c = z11;
        this.f29453d = z12;
        this.f29454e = z13;
        this.f29455f = j11;
        this.f29456g = j12;
        this.f29457h = Collections.unmodifiableList(list);
        this.f29458i = z14;
        this.f29459j = j13;
        this.f29460k = i10;
        this.f29461l = i11;
        this.f29462m = i12;
    }

    private d(Parcel parcel) {
        this.f29450a = parcel.readLong();
        this.f29451b = parcel.readByte() == 1;
        this.f29452c = parcel.readByte() == 1;
        this.f29453d = parcel.readByte() == 1;
        this.f29454e = parcel.readByte() == 1;
        this.f29455f = parcel.readLong();
        this.f29456g = parcel.readLong();
        int i10 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(b.a(parcel));
        }
        this.f29457h = Collections.unmodifiableList(arrayList);
        this.f29458i = parcel.readByte() == 1;
        this.f29459j = parcel.readLong();
        this.f29460k = parcel.readInt();
        this.f29461l = parcel.readInt();
        this.f29462m = parcel.readInt();
    }
}
