package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: renamed from: androidx.fragment.app.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1196z extends AbstractC1193w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f14001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f14002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f14003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f14004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final I f14005e;

    public AbstractC1196z(Activity activity, Context context, Handler handler, int i10) {
        kotlin.jvm.internal.q.g(context, "context");
        kotlin.jvm.internal.q.g(handler, "handler");
        this.f14001a = activity;
        this.f14002b = context;
        this.f14003c = handler;
        this.f14004d = i10;
        this.f14005e = new J();
    }

    public final Activity e() {
        return this.f14001a;
    }

    public final Context f() {
        return this.f14002b;
    }

    public final I g() {
        return this.f14005e;
    }

    public final Handler h() {
        return this.f14003c;
    }

    public abstract void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract Object j();

    public abstract LayoutInflater k();

    public void l(Fragment fragment, String[] permissions, int i10) {
        kotlin.jvm.internal.q.g(fragment, "fragment");
        kotlin.jvm.internal.q.g(permissions, "permissions");
    }

    public abstract boolean m(String str);

    public void n(Fragment fragment, Intent intent, int i10, Bundle bundle) {
        kotlin.jvm.internal.q.g(fragment, "fragment");
        kotlin.jvm.internal.q.g(intent, "intent");
        if (i10 != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        androidx.core.content.c.n(this.f14002b, intent, bundle);
    }

    public void o(Fragment fragment, IntentSender intent, int i10, Intent intent2, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        kotlin.jvm.internal.q.g(fragment, "fragment");
        kotlin.jvm.internal.q.g(intent, "intent");
        if (i10 != -1) {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
        Activity activity = this.f14001a;
        if (activity == null) {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
        androidx.core.app.b.z(activity, intent, i10, intent2, i11, i12, i13, bundle);
    }

    public abstract void p();

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC1196z(AbstractActivityC1191u activity) {
        this(activity, activity, new Handler(), 0);
        kotlin.jvm.internal.q.g(activity, "activity");
    }
}
