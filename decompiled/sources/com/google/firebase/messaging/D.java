package com.google.firebase.messaging;

import O5.C0826c;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import app.notifee.core.event.LogEvent;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;
import p197o6.AbstractC2263i;
import p197o6.InterfaceC2255a;

/* JADX INFO: loaded from: classes2.dex */
class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final R6.e f23404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I f23405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0826c f23406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p078f7.b f23407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p078f7.b f23408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p092g7.e f23409f;

    D(R6.e eVar, I i10, p078f7.b bVar, p078f7.b bVar2, p092g7.e eVar2) {
        this(eVar, i10, new C0826c(eVar.j()), bVar, bVar2, eVar2);
    }

    public static /* synthetic */ String a(D d10, AbstractC2263i abstractC2263i) {
        d10.getClass();
        return d10.g((Bundle) abstractC2263i.l(IOException.class));
    }

    private static String b(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    private AbstractC2263i c(AbstractC2263i abstractC2263i) {
        return abstractC2263i.h(new D1.b(), new InterfaceC2255a() { // from class: com.google.firebase.messaging.C
            @Override // p197o6.InterfaceC2255a
            public final Object a(AbstractC2263i abstractC2263i2) {
                return D.a(this.f23403a, abstractC2263i2);
            }
        });
    }

    private String d() {
        try {
            return b(MessageDigest.getInstance("SHA-1").digest(this.f23404a.l().getBytes()));
        } catch (NoSuchAlgorithmException unused) {
            return "[HASH-ERROR]";
        }
    }

    private String g(Bundle bundle) throws IOException {
        if (bundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString(LogEvent.LEVEL_ERROR);
        if ("RST".equals(string3)) {
            throw new IOException("INSTANCE_ID_RESET");
        }
        if (string3 != null) {
            throw new IOException(string3);
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    static boolean h(String str) {
        return "SERVICE_NOT_AVAILABLE".equals(str) || "INTERNAL_SERVER_ERROR".equals(str) || "InternalServerError".equals(str);
    }

    private void i(String str, String str2, Bundle bundle) {
        d7.j.a aVarB;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        bundle.putString("gmp_app_id", this.f23404a.m().c());
        bundle.putString("gmsv", Integer.toString(this.f23405b.d()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.f23405b.a());
        bundle.putString("app_ver_name", this.f23405b.b());
        bundle.putString("firebase-app-name-hash", d());
        try {
            String strB = ((com.google.firebase.installations.g) p197o6.l.a(this.f23409f.a(false))).b();
            if (TextUtils.isEmpty(strB)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", strB);
            }
        } catch (InterruptedException e10) {
            e = e10;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        } catch (ExecutionException e11) {
            e = e11;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) p197o6.l.a(this.f23409f.getId()));
        bundle.putString("cliv", "fcm-24.0.0");
        p050d7.j jVar = (p050d7.j) this.f23408e.get();
        p185n7.i iVar = (p185n7.i) this.f23407d.get();
        if (jVar == null || iVar == null || (aVarB = jVar.b("fire-iid")) == d7.j.a.NONE) {
            return;
        }
        bundle.putString("Firebase-Client-Log-Type", Integer.toString(aVarB.b()));
        bundle.putString("Firebase-Client", iVar.a());
    }

    private AbstractC2263i k(String str, String str2, Bundle bundle) {
        try {
            i(str, str2, bundle);
            return this.f23406c.c(bundle);
        } catch (InterruptedException | ExecutionException e10) {
            return p197o6.l.d(e10);
        }
    }

    AbstractC2263i e() {
        return this.f23406c.a();
    }

    AbstractC2263i f() {
        return c(k(I.c(this.f23404a), "*", new Bundle()));
    }

    AbstractC2263i j(boolean z10) {
        return this.f23406c.d(z10);
    }

    AbstractC2263i l(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        return c(k(str, "/topics/" + str2, bundle));
    }

    AbstractC2263i m(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        bundle.putString("delete", "1");
        return c(k(str, "/topics/" + str2, bundle));
    }

    D(R6.e eVar, I i10, C0826c c0826c, p078f7.b bVar, p078f7.b bVar2, p092g7.e eVar2) {
        this.f23404a = eVar;
        this.f23405b = i10;
        this.f23406c = c0826c;
        this.f23407d = bVar;
        this.f23408e = bVar2;
        this.f23409f = eVar2;
    }
}
