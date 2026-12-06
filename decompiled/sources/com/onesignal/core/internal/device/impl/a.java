package com.onesignal.core.internal.device.impl;

import L7.f;
import android.content.Context;
import android.content.pm.PackageManager;
import com.google.firebase.messaging.FirebaseMessaging;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.onesignal.common.AndroidUtils;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Q7.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0408a f23963b = new C0408a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f23964a;

    /* JADX INFO: renamed from: com.onesignal.core.internal.device.impl.a$a, reason: collision with other inner class name */
    public static final class C0408a {
        public /* synthetic */ C0408a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0408a() {
        }
    }

    public a(f _applicationService) {
        q.g(_applicationService, "_applicationService");
        this.f23964a = _applicationService;
    }

    private final boolean j() {
        try {
            Class.forName("com.huawei.agconnect.config.AGConnectServicesConfig");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private final boolean k() {
        try {
            Class.forName("com.huawei.hms.api.HuaweiApiAvailability");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private final boolean l() {
        try {
            Class.forName("com.huawei.hms.aaid.HmsInstanceId");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private final boolean m() throws IllegalAccessException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName("com.huawei.hms.api.HuaweiApiAvailability");
            Object objInvoke = cls.getMethod("isHuaweiMobileServicesAvailable", Context.class).invoke(cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]), this.f23964a.g());
            q.e(objInvoke, "null cannot be cast to non-null type kotlin.Int");
            return ((Integer) objInvoke).intValue() == 0;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private final boolean n() {
        return o("com.huawei.hwid");
    }

    private final boolean o(String str) {
        try {
            return this.f23964a.g().getPackageManager().getPackageInfo(str, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH).applicationInfo.enabled;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    private final boolean p() {
        try {
            Class.forName("com.amazon.device.messaging.ADM");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @Override // Q7.a
    public boolean a() {
        return j() && l();
    }

    @Override // Q7.a
    public boolean b() {
        return o("com.google.android.gms");
    }

    @Override // Q7.a
    public Q7.a.EnumC0135a c() {
        if (p()) {
            return Q7.a.EnumC0135a.Fire;
        }
        boolean zI = i();
        boolean zQ = q();
        if (zQ && zI) {
            return AndroidUtils.f23642a.f(this.f23964a.g(), "com.onesignal.preferHMS") ? Q7.a.EnumC0135a.Huawei : Q7.a.EnumC0135a.Android;
        }
        if (zQ) {
            return Q7.a.EnumC0135a.Android;
        }
        if (zI) {
            return Q7.a.EnumC0135a.Huawei;
        }
        if (b()) {
            return Q7.a.EnumC0135a.Android;
        }
        return n() ? Q7.a.EnumC0135a.Huawei : Q7.a.EnumC0135a.Android;
    }

    @Override // Q7.a
    public boolean d() {
        return c() == Q7.a.EnumC0135a.Huawei;
    }

    @Override // Q7.a
    public boolean e() {
        try {
            int i10 = FirebaseMessaging.f23419p;
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @Override // Q7.a
    public boolean f() {
        return c() == Q7.a.EnumC0135a.Fire;
    }

    @Override // Q7.a
    public boolean g() {
        return c() == Q7.a.EnumC0135a.Android;
    }

    @Override // Q7.a
    public Q7.a.b h() {
        return !AndroidUtils.f23642a.n() ? Q7.a.b.MISSING : Q7.a.b.OK;
    }

    public boolean i() {
        if (k() && a()) {
            return m();
        }
        return false;
    }

    public boolean q() {
        if (e()) {
            return b();
        }
        return false;
    }
}
