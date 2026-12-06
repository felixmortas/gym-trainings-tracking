package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.AbstractC1203g;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1173b implements Parcelable {
    public static final Parcelable.Creator<C1173b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int[] f13897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList f13898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int[] f13899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int[] f13900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f13901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final String f13902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f13903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final int f13904h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final CharSequence f13905i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int f13906j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final CharSequence f13907k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final ArrayList f13908l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final ArrayList f13909m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final boolean f13910n;

    /* JADX INFO: renamed from: androidx.fragment.app.b$a */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1173b createFromParcel(Parcel parcel) {
            return new C1173b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C1173b[] newArray(int i10) {
            return new C1173b[i10];
        }
    }

    C1173b(C1172a c1172a) {
        int size = c1172a.f13795c.size();
        this.f13897a = new int[size * 6];
        if (!c1172a.f13801i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f13898b = new ArrayList(size);
        this.f13899c = new int[size];
        this.f13900d = new int[size];
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            Q.a aVar = (Q.a) c1172a.f13795c.get(i11);
            int i12 = i10 + 1;
            this.f13897a[i10] = aVar.f13812a;
            ArrayList arrayList = this.f13898b;
            Fragment fragment = aVar.f13813b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.f13897a;
            iArr[i12] = aVar.f13814c ? 1 : 0;
            iArr[i10 + 2] = aVar.f13815d;
            iArr[i10 + 3] = aVar.f13816e;
            int i13 = i10 + 5;
            iArr[i10 + 4] = aVar.f13817f;
            i10 += 6;
            iArr[i13] = aVar.f13818g;
            this.f13899c[i11] = aVar.f13819h.ordinal();
            this.f13900d[i11] = aVar.f13820i.ordinal();
        }
        this.f13901e = c1172a.f13800h;
        this.f13902f = c1172a.f13803k;
        this.f13903g = c1172a.f13895v;
        this.f13904h = c1172a.f13804l;
        this.f13905i = c1172a.f13805m;
        this.f13906j = c1172a.f13806n;
        this.f13907k = c1172a.f13807o;
        this.f13908l = c1172a.f13808p;
        this.f13909m = c1172a.f13809q;
        this.f13910n = c1172a.f13810r;
    }

    private void d(C1172a c1172a) {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            boolean z10 = true;
            if (i10 >= this.f13897a.length) {
                c1172a.f13800h = this.f13901e;
                c1172a.f13803k = this.f13902f;
                c1172a.f13801i = true;
                c1172a.f13804l = this.f13904h;
                c1172a.f13805m = this.f13905i;
                c1172a.f13806n = this.f13906j;
                c1172a.f13807o = this.f13907k;
                c1172a.f13808p = this.f13908l;
                c1172a.f13809q = this.f13909m;
                c1172a.f13810r = this.f13910n;
                return;
            }
            Q.a aVar = new Q.a();
            int i12 = i10 + 1;
            aVar.f13812a = this.f13897a[i10];
            if (I.N0(2)) {
                Log.v("FragmentManager", "Instantiate " + c1172a + " op #" + i11 + " base fragment #" + this.f13897a[i12]);
            }
            aVar.f13819h = AbstractC1203g.b.values()[this.f13899c[i11]];
            aVar.f13820i = AbstractC1203g.b.values()[this.f13900d[i11]];
            int[] iArr = this.f13897a;
            int i13 = i10 + 2;
            if (iArr[i12] == 0) {
                z10 = false;
            }
            aVar.f13814c = z10;
            int i14 = iArr[i13];
            aVar.f13815d = i14;
            int i15 = iArr[i10 + 3];
            aVar.f13816e = i15;
            int i16 = i10 + 5;
            int i17 = iArr[i10 + 4];
            aVar.f13817f = i17;
            i10 += 6;
            int i18 = iArr[i16];
            aVar.f13818g = i18;
            c1172a.f13796d = i14;
            c1172a.f13797e = i15;
            c1172a.f13798f = i17;
            c1172a.f13799g = i18;
            c1172a.f(aVar);
            i11++;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public C1172a j(I i10) {
        C1172a c1172a = new C1172a(i10);
        d(c1172a);
        c1172a.f13895v = this.f13903g;
        for (int i11 = 0; i11 < this.f13898b.size(); i11++) {
            String str = (String) this.f13898b.get(i11);
            if (str != null) {
                ((Q.a) c1172a.f13795c.get(i11)).f13813b = i10.j0(str);
            }
        }
        c1172a.u(1);
        return c1172a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeIntArray(this.f13897a);
        parcel.writeStringList(this.f13898b);
        parcel.writeIntArray(this.f13899c);
        parcel.writeIntArray(this.f13900d);
        parcel.writeInt(this.f13901e);
        parcel.writeString(this.f13902f);
        parcel.writeInt(this.f13903g);
        parcel.writeInt(this.f13904h);
        TextUtils.writeToParcel(this.f13905i, parcel, 0);
        parcel.writeInt(this.f13906j);
        TextUtils.writeToParcel(this.f13907k, parcel, 0);
        parcel.writeStringList(this.f13908l);
        parcel.writeStringList(this.f13909m);
        parcel.writeInt(this.f13910n ? 1 : 0);
    }

    C1173b(Parcel parcel) {
        this.f13897a = parcel.createIntArray();
        this.f13898b = parcel.createStringArrayList();
        this.f13899c = parcel.createIntArray();
        this.f13900d = parcel.createIntArray();
        this.f13901e = parcel.readInt();
        this.f13902f = parcel.readString();
        this.f13903g = parcel.readInt();
        this.f13904h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f13905i = (CharSequence) creator.createFromParcel(parcel);
        this.f13906j = parcel.readInt();
        this.f13907k = (CharSequence) creator.createFromParcel(parcel);
        this.f13908l = parcel.createStringArrayList();
        this.f13909m = parcel.createStringArrayList();
        this.f13910n = parcel.readInt() != 0;
    }
}
