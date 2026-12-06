package p178n0;

import android.os.Bundle;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class h implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f32389d = N.I0(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f32390e = N.I0(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f32391f = N.I0(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32394c;

    public h(int i10, int i11, int i12) {
        this.f32392a = i10;
        this.f32393b = i11;
        this.f32394c = i12;
    }

    public static h a(Bundle bundle) {
        return new h(bundle.getInt(f32389d), bundle.getInt(f32390e), bundle.getInt(f32391f));
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f32389d, this.f32392a);
        bundle.putInt(f32390e, this.f32393b);
        bundle.putInt(f32391f, this.f32394c);
        return bundle;
    }
}
