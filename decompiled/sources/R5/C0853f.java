package R5;

import S5.AbstractC0905q;
import android.app.Activity;
import androidx.fragment.app.AbstractActivityC1191u;

/* JADX INFO: renamed from: R5.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0853f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f6453a;

    public C0853f(Activity activity) {
        AbstractC0905q.m(activity, "Activity must not be null");
        this.f6453a = activity;
    }

    public final Activity a() {
        return (Activity) this.f6453a;
    }

    public final AbstractActivityC1191u b() {
        return (AbstractActivityC1191u) this.f6453a;
    }

    public final boolean c() {
        return this.f6453a instanceof Activity;
    }

    public final boolean d() {
        return this.f6453a instanceof AbstractActivityC1191u;
    }
}
