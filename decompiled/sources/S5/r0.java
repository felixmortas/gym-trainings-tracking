package S5;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class r0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Uri f7211f = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ComponentName f7214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f7215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f7216e;

    public r0(ComponentName componentName, int i10) {
        this.f7212a = null;
        this.f7213b = null;
        AbstractC0905q.l(componentName);
        this.f7214c = componentName;
        this.f7215d = 4225;
        this.f7216e = false;
    }

    public final ComponentName a() {
        return this.f7214c;
    }

    public final Intent b(Context context) {
        Bundle bundleCall;
        if (this.f7212a == null) {
            return new Intent().setComponent(this.f7214c);
        }
        Intent intent = null;
        if (this.f7216e) {
            Bundle bundle = new Bundle();
            bundle.putString("serviceActionBundleKey", this.f7212a);
            try {
                bundleCall = context.getContentResolver().call(f7211f, "serviceIntentCall", (String) null, bundle);
            } catch (IllegalArgumentException e10) {
                Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e10.toString()));
                bundleCall = null;
            }
            intent = bundleCall != null ? (Intent) bundleCall.getParcelable("serviceResponseIntentKey") : null;
            if (intent == null) {
                Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(this.f7212a)));
            }
        }
        return intent == null ? new Intent(this.f7212a).setPackage(this.f7213b) : intent;
    }

    public final String c() {
        return this.f7213b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return AbstractC0903o.a(this.f7212a, r0Var.f7212a) && AbstractC0903o.a(this.f7213b, r0Var.f7213b) && AbstractC0903o.a(this.f7214c, r0Var.f7214c) && this.f7216e == r0Var.f7216e;
    }

    public final int hashCode() {
        return AbstractC0903o.b(this.f7212a, this.f7213b, this.f7214c, 4225, Boolean.valueOf(this.f7216e));
    }

    public final String toString() {
        String str = this.f7212a;
        if (str != null) {
            return str;
        }
        AbstractC0905q.l(this.f7214c);
        return this.f7214c.flattenToString();
    }

    public r0(String str, String str2, int i10, boolean z10) {
        AbstractC0905q.f(str);
        this.f7212a = str;
        AbstractC0905q.f(str2);
        this.f7213b = str2;
        this.f7214c = null;
        this.f7215d = 4225;
        this.f7216e = z10;
    }
}
