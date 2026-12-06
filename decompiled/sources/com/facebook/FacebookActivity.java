package com.facebook;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.AbstractActivityC1191u;
import androidx.fragment.app.Fragment;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p286v4.C2311n;

/* JADX INFO: loaded from: classes.dex */
public class FacebookActivity extends AbstractActivityC1191u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f19245b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f19246c = FacebookActivity.class.getName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Fragment f19247a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final void y() {
        Intent requestIntent = getIntent();
        kotlin.jvm.internal.q.f(requestIntent, "requestIntent");
        C1512z c1512zV = p286v4.M.v(p286v4.M.A(requestIntent));
        Intent intent = getIntent();
        kotlin.jvm.internal.q.f(intent, "intent");
        setResult(0, p286v4.M.p(intent, null, c1512zV));
        finish();
    }

    @Override // androidx.fragment.app.AbstractActivityC1191u, android.app.Activity
    public void dump(String prefix, FileDescriptor fileDescriptor, PrintWriter writer, String[] strArr) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.q.g(prefix, "prefix");
            kotlin.jvm.internal.q.g(writer, "writer");
            D4.a.f1565a.a();
            super.dump(prefix, fileDescriptor, writer, strArr);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.q.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Fragment fragment = this.f19247a;
        if (fragment != null) {
            fragment.onConfigurationChanged(newConfig);
        }
    }

    @Override // androidx.fragment.app.AbstractActivityC1191u, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (!M.J()) {
            p286v4.Y.l0(f19246c, "Facebook SDK not initialized. Make sure you call sdkInitialize inside your Application's onCreate method.");
            Context applicationContext = getApplicationContext();
            kotlin.jvm.internal.q.f(applicationContext, "applicationContext");
            M.Q(applicationContext);
        }
        setContentView(p233r3.d.f35100a);
        if (kotlin.jvm.internal.q.b("PassThrough", intent.getAction())) {
            y();
        } else {
            this.f19247a = x();
        }
    }

    public final Fragment w() {
        return this.f19247a;
    }

    protected Fragment x() {
        Intent intent = getIntent();
        androidx.fragment.app.I supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.q.f(supportFragmentManager, "supportFragmentManager");
        Fragment fragmentN0 = supportFragmentManager.n0("SingleFragment");
        if (fragmentN0 != null) {
            return fragmentN0;
        }
        if (kotlin.jvm.internal.q.b("FacebookDialogFragment", intent.getAction())) {
            C2311n c2311n = new C2311n();
            c2311n.setRetainInstance(true);
            c2311n.show(supportFragmentManager, "SingleFragment");
            return c2311n;
        }
        F4.z zVar = new F4.z();
        zVar.setRetainInstance(true);
        supportFragmentManager.r().c(p233r3.c.f35096c, zVar, "SingleFragment").g();
        return zVar;
    }
}
