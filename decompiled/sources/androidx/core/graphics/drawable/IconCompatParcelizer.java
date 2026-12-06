package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.a;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f12879a = aVar.p(iconCompat.f12879a, 1);
        iconCompat.f12881c = aVar.j(iconCompat.f12881c, 2);
        iconCompat.f12882d = aVar.r(iconCompat.f12882d, 3);
        iconCompat.f12883e = aVar.p(iconCompat.f12883e, 4);
        iconCompat.f12884f = aVar.p(iconCompat.f12884f, 5);
        iconCompat.f12885g = (ColorStateList) aVar.r(iconCompat.f12885g, 6);
        iconCompat.f12887i = aVar.t(iconCompat.f12887i, 7);
        iconCompat.f12888j = aVar.t(iconCompat.f12888j, 8);
        iconCompat.k();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.x(true, true);
        iconCompat.l(aVar.f());
        int i10 = iconCompat.f12879a;
        if (-1 != i10) {
            aVar.F(i10, 1);
        }
        byte[] bArr = iconCompat.f12881c;
        if (bArr != null) {
            aVar.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f12882d;
        if (parcelable != null) {
            aVar.H(parcelable, 3);
        }
        int i11 = iconCompat.f12883e;
        if (i11 != 0) {
            aVar.F(i11, 4);
        }
        int i12 = iconCompat.f12884f;
        if (i12 != 0) {
            aVar.F(i12, 5);
        }
        ColorStateList colorStateList = iconCompat.f12885g;
        if (colorStateList != null) {
            aVar.H(colorStateList, 6);
        }
        String str = iconCompat.f12887i;
        if (str != null) {
            aVar.J(str, 7);
        }
        String str2 = iconCompat.f12888j;
        if (str2 != null) {
            aVar.J(str2, 8);
        }
    }
}
