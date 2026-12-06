package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseIntArray f16355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Parcel f16356e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f16357f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f16358g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f16359h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f16360i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f16361j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f16362k;

    b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new p242s.a(), new p242s.a(), new p242s.a());
    }

    @Override // androidx.versionedparcelable.a
    public void A(byte[] bArr) {
        if (bArr == null) {
            this.f16356e.writeInt(-1);
        } else {
            this.f16356e.writeInt(bArr.length);
            this.f16356e.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.a
    protected void C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f16356e, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void E(int i10) {
        this.f16356e.writeInt(i10);
    }

    @Override // androidx.versionedparcelable.a
    public void G(Parcelable parcelable) {
        this.f16356e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void I(String str) {
        this.f16356e.writeString(str);
    }

    @Override // androidx.versionedparcelable.a
    public void a() {
        int i10 = this.f16360i;
        if (i10 >= 0) {
            int i11 = this.f16355d.get(i10);
            int iDataPosition = this.f16356e.dataPosition();
            this.f16356e.setDataPosition(i11);
            this.f16356e.writeInt(iDataPosition - i11);
            this.f16356e.setDataPosition(iDataPosition);
        }
    }

    @Override // androidx.versionedparcelable.a
    protected a b() {
        Parcel parcel = this.f16356e;
        int iDataPosition = parcel.dataPosition();
        int i10 = this.f16361j;
        if (i10 == this.f16357f) {
            i10 = this.f16358g;
        }
        return new b(parcel, iDataPosition, i10, this.f16359h + "  ", this.f16352a, this.f16353b, this.f16354c);
    }

    @Override // androidx.versionedparcelable.a
    public boolean g() {
        return this.f16356e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.a
    public byte[] i() {
        int i10 = this.f16356e.readInt();
        if (i10 < 0) {
            return null;
        }
        byte[] bArr = new byte[i10];
        this.f16356e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.a
    protected CharSequence k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f16356e);
    }

    @Override // androidx.versionedparcelable.a
    public boolean m(int i10) {
        while (this.f16361j < this.f16358g) {
            int i11 = this.f16362k;
            if (i11 == i10) {
                return true;
            }
            if (String.valueOf(i11).compareTo(String.valueOf(i10)) > 0) {
                return false;
            }
            this.f16356e.setDataPosition(this.f16361j);
            int i12 = this.f16356e.readInt();
            this.f16362k = this.f16356e.readInt();
            this.f16361j += i12;
        }
        return this.f16362k == i10;
    }

    @Override // androidx.versionedparcelable.a
    public int o() {
        return this.f16356e.readInt();
    }

    @Override // androidx.versionedparcelable.a
    public Parcelable q() {
        return this.f16356e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.a
    public String s() {
        return this.f16356e.readString();
    }

    @Override // androidx.versionedparcelable.a
    public void w(int i10) {
        a();
        this.f16360i = i10;
        this.f16355d.put(i10, this.f16356e.dataPosition());
        E(0);
        E(i10);
    }

    @Override // androidx.versionedparcelable.a
    public void y(boolean z10) {
        this.f16356e.writeInt(z10 ? 1 : 0);
    }

    private b(Parcel parcel, int i10, int i11, String str, p242s.a aVar, p242s.a aVar2, p242s.a aVar3) {
        super(aVar, aVar2, aVar3);
        this.f16355d = new SparseIntArray();
        this.f16360i = -1;
        this.f16362k = -1;
        this.f16356e = parcel;
        this.f16357f = i10;
        this.f16358g = i11;
        this.f16361j = i10;
        this.f16359h = str;
    }
}
