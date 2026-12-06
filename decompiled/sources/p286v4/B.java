package p286v4;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Fragment f36445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private android.app.Fragment f36446b;

    public B(Fragment fragment) {
        q.g(fragment, "fragment");
        this.f36445a = fragment;
    }

    public final Activity a() {
        Fragment fragment = this.f36445a;
        if (fragment != null) {
            if (fragment != null) {
                return fragment.getActivity();
            }
            return null;
        }
        android.app.Fragment fragment2 = this.f36446b;
        if (fragment2 != null) {
            return fragment2.getActivity();
        }
        return null;
    }

    public final android.app.Fragment b() {
        return this.f36446b;
    }

    public final Fragment c() {
        return this.f36445a;
    }

    public final void d(Intent intent, int i10) {
        Fragment fragment = this.f36445a;
        if (fragment != null) {
            if (fragment != null) {
                fragment.startActivityForResult(intent, i10);
            }
        } else {
            android.app.Fragment fragment2 = this.f36446b;
            if (fragment2 != null) {
                fragment2.startActivityForResult(intent, i10);
            }
        }
    }

    public B(android.app.Fragment fragment) {
        q.g(fragment, "fragment");
        this.f36446b = fragment;
    }
}
