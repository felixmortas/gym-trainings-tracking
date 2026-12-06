package com.sayem.keepawake;

import android.app.Activity;
import com.facebook.react.bridge.ReactApplicationContext;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;

/* JADX INFO: loaded from: classes2.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static ReactApplicationContext f26530a;

    /* JADX INFO: renamed from: com.sayem.keepawake.a$a, reason: collision with other inner class name */
    class RunnableC0508a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f26531a;

        RunnableC0508a(Activity activity) {
            this.f26531a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f26531a.getWindow().addFlags(CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f26533a;

        b(Activity activity) {
            this.f26533a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f26533a.getWindow().clearFlags(CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
        }
    }

    public a(ReactApplicationContext reactApplicationContext) {
        f26530a = reactApplicationContext;
    }

    public void a() {
        Activity currentActivity = f26530a.getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.runOnUiThread(new RunnableC0508a(currentActivity));
        }
    }

    public void b() {
        Activity currentActivity = f26530a.getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.runOnUiThread(new b(currentActivity));
        }
    }
}
