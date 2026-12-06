package com.google.android.gms.common.api.internal;

import R5.C0853f;
import R5.InterfaceC0854g;
import S5.AbstractC0905q;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes2.dex */
public class LifecycleCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final InterfaceC0854g f20919a;

    protected LifecycleCallback(InterfaceC0854g interfaceC0854g) {
        this.f20919a = interfaceC0854g;
    }

    protected static InterfaceC0854g c(C0853f c0853f) {
        if (c0853f.d()) {
            return R5.P.x(c0853f.b());
        }
        if (c0853f.c()) {
            return R5.N.e(c0853f.a());
        }
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }

    public static InterfaceC0854g d(Activity activity) {
        return c(new C0853f(activity));
    }

    @Keep
    private static InterfaceC0854g getChimeraLifecycleFragmentImpl(C0853f c0853f) {
        throw new IllegalStateException("Method not available in SDK.");
    }

    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public Activity b() {
        Activity activityL = this.f20919a.l();
        AbstractC0905q.l(activityL);
        return activityL;
    }

    public void e(int i10, int i11, Intent intent) {
    }

    public void f(Bundle bundle) {
    }

    public void g() {
    }

    public void h() {
    }

    public void i(Bundle bundle) {
    }

    public void j() {
    }

    public void k() {
    }
}
