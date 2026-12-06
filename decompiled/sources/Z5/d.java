package Z5;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d f10110b = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f10111a = null;

    public static c a(Context context) {
        return f10110b.b(context);
    }

    public final synchronized c b(Context context) {
        try {
            if (this.f10111a == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.f10111a = new c(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f10111a;
    }
}
