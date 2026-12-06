package D8;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Intent f1599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f1600c;

    public a(Context context, Intent intent, boolean z10) {
        q.g(context, "context");
        this.f1598a = context;
        this.f1599b = intent;
        this.f1600c = z10;
    }

    private final Intent a() {
        Intent launchIntentForPackage;
        if (!this.f1600c || (launchIntentForPackage = this.f1598a.getPackageManager().getLaunchIntentForPackage(this.f1598a.getPackageName())) == null) {
            return null;
        }
        launchIntentForPackage.setPackage(null);
        launchIntentForPackage.setFlags(270532608);
        return launchIntentForPackage;
    }

    public final Intent b() {
        Intent intent = this.f1599b;
        return intent != null ? intent : a();
    }
}
