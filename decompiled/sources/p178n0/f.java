package p178n0;

import android.os.Bundle;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class f implements e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f32385c = N.I0(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f32386d = N.I0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f32387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32388b;

    public f(String str, int i10) {
        this.f32387a = str;
        this.f32388b = i10;
    }

    public static f a(Bundle bundle) {
        return new f((String) AbstractC2240a.e(bundle.getString(f32385c)), bundle.getInt(f32386d));
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putString(f32385c, this.f32387a);
        bundle.putInt(f32386d, this.f32388b);
        return bundle;
    }
}
