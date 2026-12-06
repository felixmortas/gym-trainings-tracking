package com.onesignal.core.internal.permissions;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.WindowManager;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f24091a = new e();

    public interface a {
        void a();

        void b();
    }

    private e() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(a callback, DialogInterface dialogInterface, int i10) {
        q.g(callback, "$callback");
        callback.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(a callback, DialogInterface dialogInterface, int i10) {
        q.g(callback, "$callback");
        callback.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(a callback, DialogInterface dialogInterface) {
        q.g(callback, "$callback");
        callback.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(Function0 function0, DialogInterface dialogInterface) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void e(Activity activity, String titlePrefix, String previouslyDeniedPostfix, a callback) {
        q.g(activity, "activity");
        q.g(titlePrefix, "titlePrefix");
        q.g(previouslyDeniedPostfix, "previouslyDeniedPostfix");
        q.g(callback, "callback");
        f(activity, titlePrefix, previouslyDeniedPostfix, callback, null);
    }

    public final void f(Activity activity, String titlePrefix, String previouslyDeniedPostfix, final a callback, final Function0 function0) {
        q.g(activity, "activity");
        q.g(titlePrefix, "titlePrefix");
        q.g(previouslyDeniedPostfix, "previouslyDeniedPostfix");
        q.g(callback, "callback");
        String string = activity.getString(com.onesignal.core.b.f23802c);
        q.f(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{titlePrefix}, 1));
        q.f(str, "format(...)");
        String string2 = activity.getString(com.onesignal.core.b.f23800a);
        q.f(string2, "getString(...)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{previouslyDeniedPostfix}, 1));
        q.f(str2, "format(...)");
        try {
            new AlertDialog.Builder(activity).setTitle(str).setMessage(str2).setPositiveButton(com.onesignal.core.b.f23801b, new DialogInterface.OnClickListener() { // from class: com.onesignal.core.internal.permissions.a
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    e.g(callback, dialogInterface, i10);
                }
            }).setNegativeButton(R.string.no, new DialogInterface.OnClickListener() { // from class: com.onesignal.core.internal.permissions.b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    e.h(callback, dialogInterface, i10);
                }
            }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.onesignal.core.internal.permissions.c
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    e.i(callback, dialogInterface);
                }
            }).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.onesignal.core.internal.permissions.d
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    e.j(function0, dialogInterface);
                }
            }).show();
        } catch (WindowManager.BadTokenException unused) {
            com.onesignal.debug.internal.logging.a.l(Z7.b.ERROR, "Alert dialog for Android settings was skipped because the activity was unavailable to display it.");
            callback.b();
        }
    }
}
