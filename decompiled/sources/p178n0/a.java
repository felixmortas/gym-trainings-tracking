package p178n0;

import K6.j;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f32341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Layout.Alignment f32342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Layout.Alignment f32343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bitmap f32344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f32345e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f32346f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f32347g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f32348h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f32349i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f32350j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f32351k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f32352l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f32353m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f32354n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f32355o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f32356p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f32357q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f32332r = new b().o("").a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f32333s = N.I0(0);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f32334t = N.I0(17);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f32335u = N.I0(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f32336v = N.I0(2);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f32337w = N.I0(3);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f32338x = N.I0(18);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f32339y = N.I0(4);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f32340z = N.I0(5);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final String f32321A = N.I0(6);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final String f32322B = N.I0(7);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final String f32323C = N.I0(8);

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final String f32324D = N.I0(9);

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final String f32325E = N.I0(10);

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final String f32326F = N.I0(11);

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final String f32327G = N.I0(12);

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final String f32328H = N.I0(13);

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final String f32329I = N.I0(14);

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final String f32330J = N.I0(15);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final String f32331K = N.I0(16);

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private CharSequence f32358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Bitmap f32359b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Layout.Alignment f32360c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Layout.Alignment f32361d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f32362e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f32363f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f32364g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f32365h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f32366i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f32367j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private float f32368k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private float f32369l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private float f32370m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f32371n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f32372o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f32373p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private float f32374q;

        public a a() {
            return new a(this.f32358a, this.f32360c, this.f32361d, this.f32359b, this.f32362e, this.f32363f, this.f32364g, this.f32365h, this.f32366i, this.f32367j, this.f32368k, this.f32369l, this.f32370m, this.f32371n, this.f32372o, this.f32373p, this.f32374q);
        }

        public b b() {
            this.f32371n = false;
            return this;
        }

        public int c() {
            return this.f32364g;
        }

        public int d() {
            return this.f32366i;
        }

        public CharSequence e() {
            return this.f32358a;
        }

        public b f(Bitmap bitmap) {
            this.f32359b = bitmap;
            return this;
        }

        public b g(float f10) {
            this.f32370m = f10;
            return this;
        }

        public b h(float f10, int i10) {
            this.f32362e = f10;
            this.f32363f = i10;
            return this;
        }

        public b i(int i10) {
            this.f32364g = i10;
            return this;
        }

        public b j(Layout.Alignment alignment) {
            this.f32361d = alignment;
            return this;
        }

        public b k(float f10) {
            this.f32365h = f10;
            return this;
        }

        public b l(int i10) {
            this.f32366i = i10;
            return this;
        }

        public b m(float f10) {
            this.f32374q = f10;
            return this;
        }

        public b n(float f10) {
            this.f32369l = f10;
            return this;
        }

        public b o(CharSequence charSequence) {
            this.f32358a = charSequence;
            return this;
        }

        public b p(Layout.Alignment alignment) {
            this.f32360c = alignment;
            return this;
        }

        public b q(float f10, int i10) {
            this.f32368k = f10;
            this.f32367j = i10;
            return this;
        }

        public b r(int i10) {
            this.f32373p = i10;
            return this;
        }

        public b s(int i10) {
            this.f32372o = i10;
            this.f32371n = true;
            return this;
        }

        public b() {
            this.f32358a = null;
            this.f32359b = null;
            this.f32360c = null;
            this.f32361d = null;
            this.f32362e = -3.4028235E38f;
            this.f32363f = androidx.customview.widget.a.INVALID_ID;
            this.f32364g = androidx.customview.widget.a.INVALID_ID;
            this.f32365h = -3.4028235E38f;
            this.f32366i = androidx.customview.widget.a.INVALID_ID;
            this.f32367j = androidx.customview.widget.a.INVALID_ID;
            this.f32368k = -3.4028235E38f;
            this.f32369l = -3.4028235E38f;
            this.f32370m = -3.4028235E38f;
            this.f32371n = false;
            this.f32372o = -16777216;
            this.f32373p = androidx.customview.widget.a.INVALID_ID;
        }

        private b(a aVar) {
            this.f32358a = aVar.f32341a;
            this.f32359b = aVar.f32344d;
            this.f32360c = aVar.f32342b;
            this.f32361d = aVar.f32343c;
            this.f32362e = aVar.f32345e;
            this.f32363f = aVar.f32346f;
            this.f32364g = aVar.f32347g;
            this.f32365h = aVar.f32348h;
            this.f32366i = aVar.f32349i;
            this.f32367j = aVar.f32354n;
            this.f32368k = aVar.f32355o;
            this.f32369l = aVar.f32350j;
            this.f32370m = aVar.f32351k;
            this.f32371n = aVar.f32352l;
            this.f32372o = aVar.f32353m;
            this.f32373p = aVar.f32356p;
            this.f32374q = aVar.f32357q;
        }
    }

    public static a b(Bundle bundle) {
        b bVar = new b();
        CharSequence charSequence = bundle.getCharSequence(f32333s);
        if (charSequence != null) {
            bVar.o(charSequence);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f32334t);
            if (parcelableArrayList != null) {
                SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    c.c((Bundle) it.next(), spannableStringValueOf);
                }
                bVar.o(spannableStringValueOf);
            }
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(f32335u);
        if (alignment != null) {
            bVar.p(alignment);
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(f32336v);
        if (alignment2 != null) {
            bVar.j(alignment2);
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(f32337w);
        if (bitmap != null) {
            bVar.f(bitmap);
        } else {
            byte[] byteArray = bundle.getByteArray(f32338x);
            if (byteArray != null) {
                bVar.f(BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length));
            }
        }
        String str = f32339y;
        if (bundle.containsKey(str)) {
            String str2 = f32340z;
            if (bundle.containsKey(str2)) {
                bVar.h(bundle.getFloat(str), bundle.getInt(str2));
            }
        }
        String str3 = f32321A;
        if (bundle.containsKey(str3)) {
            bVar.i(bundle.getInt(str3));
        }
        String str4 = f32322B;
        if (bundle.containsKey(str4)) {
            bVar.k(bundle.getFloat(str4));
        }
        String str5 = f32323C;
        if (bundle.containsKey(str5)) {
            bVar.l(bundle.getInt(str5));
        }
        String str6 = f32325E;
        if (bundle.containsKey(str6)) {
            String str7 = f32324D;
            if (bundle.containsKey(str7)) {
                bVar.q(bundle.getFloat(str6), bundle.getInt(str7));
            }
        }
        String str8 = f32326F;
        if (bundle.containsKey(str8)) {
            bVar.n(bundle.getFloat(str8));
        }
        String str9 = f32327G;
        if (bundle.containsKey(str9)) {
            bVar.g(bundle.getFloat(str9));
        }
        String str10 = f32328H;
        if (bundle.containsKey(str10)) {
            bVar.s(bundle.getInt(str10));
        }
        if (!bundle.getBoolean(f32329I, false)) {
            bVar.b();
        }
        String str11 = f32330J;
        if (bundle.containsKey(str11)) {
            bVar.r(bundle.getInt(str11));
        }
        String str12 = f32331K;
        if (bundle.containsKey(str12)) {
            bVar.m(bundle.getFloat(str12));
        }
        return bVar.a();
    }

    private Bundle c() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.f32341a;
        if (charSequence != null) {
            bundle.putCharSequence(f32333s, charSequence);
            CharSequence charSequence2 = this.f32341a;
            if (charSequence2 instanceof Spanned) {
                ArrayList<? extends Parcelable> arrayListA = c.a((Spanned) charSequence2);
                if (!arrayListA.isEmpty()) {
                    bundle.putParcelableArrayList(f32334t, arrayListA);
                }
            }
        }
        bundle.putSerializable(f32335u, this.f32342b);
        bundle.putSerializable(f32336v, this.f32343c);
        bundle.putFloat(f32339y, this.f32345e);
        bundle.putInt(f32340z, this.f32346f);
        bundle.putInt(f32321A, this.f32347g);
        bundle.putFloat(f32322B, this.f32348h);
        bundle.putInt(f32323C, this.f32349i);
        bundle.putInt(f32324D, this.f32354n);
        bundle.putFloat(f32325E, this.f32355o);
        bundle.putFloat(f32326F, this.f32350j);
        bundle.putFloat(f32327G, this.f32351k);
        bundle.putBoolean(f32329I, this.f32352l);
        bundle.putInt(f32328H, this.f32353m);
        bundle.putInt(f32330J, this.f32356p);
        bundle.putFloat(f32331K, this.f32357q);
        return bundle;
    }

    public b a() {
        return new b();
    }

    public Bundle d() {
        Bundle bundleC = c();
        if (this.f32344d != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            AbstractC2240a.g(this.f32344d.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
            bundleC.putByteArray(f32338x, byteArrayOutputStream.toByteArray());
        }
        return bundleC;
    }

    public boolean equals(Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (TextUtils.equals(this.f32341a, aVar.f32341a) && this.f32342b == aVar.f32342b && this.f32343c == aVar.f32343c && ((bitmap = this.f32344d) != null ? !((bitmap2 = aVar.f32344d) == null || !bitmap.sameAs(bitmap2)) : aVar.f32344d == null) && this.f32345e == aVar.f32345e && this.f32346f == aVar.f32346f && this.f32347g == aVar.f32347g && this.f32348h == aVar.f32348h && this.f32349i == aVar.f32349i && this.f32350j == aVar.f32350j && this.f32351k == aVar.f32351k && this.f32352l == aVar.f32352l && this.f32353m == aVar.f32353m && this.f32354n == aVar.f32354n && this.f32355o == aVar.f32355o && this.f32356p == aVar.f32356p && this.f32357q == aVar.f32357q) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return j.b(this.f32341a, this.f32342b, this.f32343c, this.f32344d, Float.valueOf(this.f32345e), Integer.valueOf(this.f32346f), Integer.valueOf(this.f32347g), Float.valueOf(this.f32348h), Integer.valueOf(this.f32349i), Float.valueOf(this.f32350j), Float.valueOf(this.f32351k), Boolean.valueOf(this.f32352l), Integer.valueOf(this.f32353m), Integer.valueOf(this.f32354n), Float.valueOf(this.f32355o), Integer.valueOf(this.f32356p), Float.valueOf(this.f32357q));
    }

    private a(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f10, int i10, int i11, float f11, int i12, int i13, float f12, float f13, float f14, boolean z10, int i14, int i15, float f15) {
        if (charSequence == null) {
            AbstractC2240a.e(bitmap);
        } else {
            AbstractC2240a.a(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f32341a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f32341a = charSequence.toString();
        } else {
            this.f32341a = null;
        }
        this.f32342b = alignment;
        this.f32343c = alignment2;
        this.f32344d = bitmap;
        this.f32345e = f10;
        this.f32346f = i10;
        this.f32347g = i11;
        this.f32348h = f11;
        this.f32349i = i12;
        this.f32350j = f13;
        this.f32351k = f14;
        this.f32352l = z10;
        this.f32353m = i14;
        this.f32354n = i13;
        this.f32355o = f12;
        this.f32356p = i15;
        this.f32357q = f15;
    }
}
