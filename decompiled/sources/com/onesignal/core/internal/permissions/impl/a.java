package com.onesignal.core.internal.permissions.impl;

import L7.d;
import android.app.Activity;
import android.content.Intent;
import com.onesignal.core.activities.PermissionsActivity;
import com.onesignal.core.internal.permissions.f;
import java.util.HashMap;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L7.f f24114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f24115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f24116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f24117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap f24118e;

    /* JADX INFO: renamed from: com.onesignal.core.internal.permissions.impl.a$a, reason: collision with other inner class name */
    public static final class C0412a implements d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24120b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f24121c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Class f24122d;

        C0412a(String str, String str2, Class<?> cls) {
            this.f24120b = str;
            this.f24121c = str2;
            this.f24122d = cls;
        }

        @Override // L7.d
        public void a(Activity activity) {
            q.g(activity, "activity");
            if (q.b(activity.getClass(), PermissionsActivity.class)) {
                a.this.f24114a.i(this);
                return;
            }
            Intent intent = new Intent(activity, (Class<?>) PermissionsActivity.class);
            intent.setFlags(131072);
            intent.putExtra("INTENT_EXTRA_PERMISSION_TYPE", this.f24120b).putExtra("INTENT_EXTRA_ANDROID_PERMISSION_STRING", this.f24121c).putExtra("INTENT_EXTRA_CALLBACK_CLASS", this.f24122d.getName());
            activity.startActivity(intent);
            activity.overridePendingTransition(com.onesignal.core.a.f23778a, com.onesignal.core.a.f23779b);
        }

        @Override // L7.d
        public void onActivityStopped(Activity activity) {
            q.g(activity, "activity");
        }
    }

    public a(L7.f _application) {
        q.g(_application, "_application");
        this.f24114a = _application;
        this.f24118e = new HashMap();
    }

    @Override // com.onesignal.core.internal.permissions.f
    public void a(boolean z10, String str, String str2, Class callbackClass) {
        q.g(callbackClass, "callbackClass");
        if (this.f24115b) {
            return;
        }
        this.f24116c = z10;
        this.f24114a.k(new C0412a(str, str2, callbackClass));
    }

    @Override // com.onesignal.core.internal.permissions.f
    public void b(String permissionType, f.a callback) {
        q.g(permissionType, "permissionType");
        q.g(callback, "callback");
        this.f24118e.put(permissionType, callback);
    }

    public final f.a d(String permissionType) {
        q.g(permissionType, "permissionType");
        return (f.a) this.f24118e.get(permissionType);
    }

    public final boolean e() {
        return this.f24116c;
    }

    public final boolean f() {
        return this.f24117d;
    }

    public final void g(boolean z10) {
        this.f24117d = z10;
    }
}
