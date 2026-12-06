package p114i1;

import android.os.Parcel;
import android.os.Parcelable;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p191o0.B;

/* JADX INFO: loaded from: classes.dex */
public final class f extends p114i1.b {
    public static final Parcelable.Creator<f> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f29466a;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public f createFromParcel(Parcel parcel) {
            return new f(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public f[] newArray(int i10) {
            return new f[i10];
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f29467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f29468b;

        /* synthetic */ b(int i10, long j10, a aVar) {
            this(i10, j10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b c(Parcel parcel) {
            return new b(parcel.readInt(), parcel.readLong());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(Parcel parcel) {
            parcel.writeInt(this.f29467a);
            parcel.writeLong(this.f29468b);
        }

        private b(int i10, long j10) {
            this.f29467a = i10;
            this.f29468b = j10;
        }
    }

    /* synthetic */ f(Parcel parcel, a aVar) {
        this(parcel);
    }

    static f d(B b10) {
        int iH = b10.H();
        ArrayList arrayList = new ArrayList(iH);
        for (int i10 = 0; i10 < iH; i10++) {
            arrayList.add(c.e(b10));
        }
        return new f(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int size = this.f29466a.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            ((c) this.f29466a.get(i11)).f(parcel);
        }
    }

    private f(List list) {
        this.f29466a = Collections.unmodifiableList(list);
    }

    private f(Parcel parcel) {
        int i10 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(c.d(parcel));
        }
        this.f29466a = Collections.unmodifiableList(arrayList);
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f29469a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f29470b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f29471c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f29472d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f29473e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final List f29474f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f29475g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f29476h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f29477i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f29478j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f29479k;

        private c(long j10, boolean z10, boolean z11, boolean z12, List list, long j11, boolean z13, long j12, int i10, int i11, int i12) {
            this.f29469a = j10;
            this.f29470b = z10;
            this.f29471c = z11;
            this.f29472d = z12;
            this.f29474f = Collections.unmodifiableList(list);
            this.f29473e = j11;
            this.f29475g = z13;
            this.f29476h = j12;
            this.f29477i = i10;
            this.f29478j = i11;
            this.f29479k = i12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c d(Parcel parcel) {
            return new c(parcel);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c e(B b10) {
            ArrayList arrayList;
            boolean z10;
            boolean z11;
            long j10;
            boolean z12;
            long j11;
            int i10;
            int i11;
            int iH;
            boolean z13;
            long J10;
            long J11 = b10.J();
            boolean z14 = true;
            if ((b10.H() & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) == 0) {
                z14 = false;
            }
            ArrayList arrayList2 = new ArrayList();
            if (z14) {
                arrayList = arrayList2;
                z10 = false;
                z11 = false;
                j10 = -9223372036854775807L;
                z12 = false;
                j11 = -9223372036854775807L;
                i10 = 0;
                i11 = 0;
                iH = 0;
            } else {
                int iH2 = b10.H();
                boolean z15 = (iH2 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0;
                boolean z16 = (iH2 & 64) != 0 ? z14 : false;
                boolean z17 = (iH2 & 32) != 0 ? z14 : false;
                long J12 = z16 ? b10.J() : -9223372036854775807L;
                if (!z16) {
                    int iH3 = b10.H();
                    ArrayList arrayList3 = new ArrayList(iH3);
                    int i12 = 0;
                    while (i12 < iH3) {
                        arrayList3.add(new b(b10.H(), b10.J(), null));
                        i12++;
                        iH3 = iH3;
                    }
                    arrayList2 = arrayList3;
                }
                if (z17) {
                    long jH = b10.H();
                    boolean z18 = (128 & jH) != 0;
                    J10 = ((((jH & 1) << 32) | b10.J()) * 1000) / 90;
                    z13 = z18;
                } else {
                    z13 = false;
                    J10 = -9223372036854775807L;
                }
                int iN = b10.N();
                int iH4 = b10.H();
                boolean z19 = z15;
                z12 = z13;
                z10 = z19;
                iH = b10.H();
                long j12 = J12;
                i10 = iN;
                i11 = iH4;
                long j13 = J10;
                arrayList = arrayList2;
                z11 = z16;
                j10 = j12;
                j11 = j13;
            }
            return new c(J11, z14, z10, z11, arrayList, j10, z12, j11, i10, i11, iH);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(Parcel parcel) {
            parcel.writeLong(this.f29469a);
            parcel.writeByte(this.f29470b ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f29471c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f29472d ? (byte) 1 : (byte) 0);
            int size = this.f29474f.size();
            parcel.writeInt(size);
            for (int i10 = 0; i10 < size; i10++) {
                ((b) this.f29474f.get(i10)).d(parcel);
            }
            parcel.writeLong(this.f29473e);
            parcel.writeByte(this.f29475g ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f29476h);
            parcel.writeInt(this.f29477i);
            parcel.writeInt(this.f29478j);
            parcel.writeInt(this.f29479k);
        }

        private c(Parcel parcel) {
            this.f29469a = parcel.readLong();
            this.f29470b = parcel.readByte() == 1;
            this.f29471c = parcel.readByte() == 1;
            this.f29472d = parcel.readByte() == 1;
            int i10 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(b.c(parcel));
            }
            this.f29474f = Collections.unmodifiableList(arrayList);
            this.f29473e = parcel.readLong();
            this.f29475g = parcel.readByte() == 1;
            this.f29476h = parcel.readLong();
            this.f29477i = parcel.readInt();
            this.f29478j = parcel.readInt();
            this.f29479k = parcel.readInt();
        }
    }
}
