package p178n0;

import android.os.Bundle;
import android.text.Spannable;
import android.text.Spanned;
import java.util.ArrayList;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f32380a = N.I0(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f32381b = N.I0(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f32382c = N.I0(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f32383d = N.I0(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f32384e = N.I0(4);

    public static ArrayList a(Spanned spanned) {
        ArrayList arrayList = new ArrayList();
        for (f fVar : (f[]) spanned.getSpans(0, spanned.length(), f.class)) {
            arrayList.add(b(spanned, fVar, 1, fVar.b()));
        }
        for (h hVar : (h[]) spanned.getSpans(0, spanned.length(), h.class)) {
            arrayList.add(b(spanned, hVar, 2, hVar.b()));
        }
        for (d dVar : (d[]) spanned.getSpans(0, spanned.length(), d.class)) {
            arrayList.add(b(spanned, dVar, 3, null));
        }
        return arrayList;
    }

    private static Bundle b(Spanned spanned, Object obj, int i10, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f32380a, spanned.getSpanStart(obj));
        bundle2.putInt(f32381b, spanned.getSpanEnd(obj));
        bundle2.putInt(f32382c, spanned.getSpanFlags(obj));
        bundle2.putInt(f32383d, i10);
        if (bundle != null) {
            bundle2.putBundle(f32384e, bundle);
        }
        return bundle2;
    }

    public static void c(Bundle bundle, Spannable spannable) {
        int i10 = bundle.getInt(f32380a);
        int i11 = bundle.getInt(f32381b);
        int i12 = bundle.getInt(f32382c);
        int i13 = bundle.getInt(f32383d, -1);
        Bundle bundle2 = bundle.getBundle(f32384e);
        if (i13 == 1) {
            spannable.setSpan(f.a((Bundle) AbstractC2240a.e(bundle2)), i10, i11, i12);
        } else if (i13 == 2) {
            spannable.setSpan(h.a((Bundle) AbstractC2240a.e(bundle2)), i10, i11, i12);
        } else {
            if (i13 != 3) {
                return;
            }
            spannable.setSpan(new d(), i10, i11, i12);
        }
    }
}
