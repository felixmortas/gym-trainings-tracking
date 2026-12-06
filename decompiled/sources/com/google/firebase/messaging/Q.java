package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import p197o6.InterfaceC2260f;

/* JADX INFO: loaded from: classes2.dex */
abstract class Q {
    private static SharedPreferences b(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    static boolean c(Context context) {
        return b(context).getBoolean("proxy_notification_initialized", false);
    }

    static boolean d(SharedPreferences sharedPreferences, boolean z10) {
        return sharedPreferences.contains("proxy_retention") && sharedPreferences.getBoolean("proxy_retention", false) == z10;
    }

    static void e(Context context, boolean z10) {
        SharedPreferences.Editor editorEdit = b(context).edit();
        editorEdit.putBoolean("proxy_notification_initialized", z10);
        editorEdit.apply();
    }

    static void f(final Context context, D d10, final boolean z10) {
        if (X5.j.j() && !d(b(context), z10)) {
            d10.j(z10).f(new D1.b(), new InterfaceC2260f() { // from class: com.google.firebase.messaging.P
                @Override // p197o6.InterfaceC2260f
                public final void onSuccess(Object obj) {
                    Q.g(context, z10);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void g(Context context, boolean z10) {
        SharedPreferences.Editor editorEdit = b(context).edit();
        editorEdit.putBoolean("proxy_retention", z10);
        editorEdit.apply();
    }
}
