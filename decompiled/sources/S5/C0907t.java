package S5;

import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: renamed from: S5.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0907t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f7222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7223b;

    public C0907t(Context context) {
        AbstractC0905q.l(context);
        Resources resources = context.getResources();
        this.f7222a = resources;
        this.f7223b = resources.getResourcePackageName(P5.o.f5769a);
    }

    public String a(String str) {
        int identifier = this.f7222a.getIdentifier(str, "string", this.f7223b);
        if (identifier == 0) {
            return null;
        }
        return this.f7222a.getString(identifier);
    }
}
