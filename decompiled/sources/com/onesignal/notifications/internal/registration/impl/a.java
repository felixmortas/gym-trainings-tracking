package com.onesignal.notifications.internal.registration.impl;

import Tb.AbstractC0928g;
import Tb.J;
import Tb.Y;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.onesignal.common.AndroidUtils;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0462a f25534d = new C0462a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L7.f f25535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Q7.a f25536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f25537c;

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.registration.impl.a$a, reason: collision with other inner class name */
    public static final class C0462a {
        public /* synthetic */ C0462a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0462a() {
        }
    }

    static final class b extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25538a;

        b(Ab.d dVar) {
            super(2, dVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void q(a aVar, Activity activity, DialogInterface dialogInterface, int i10) {
            aVar.e(activity);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void r(a aVar, DialogInterface dialogInterface, int i10) {
            ((com.onesignal.core.internal.config.a) aVar.f25537c.a()).q1(true);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return a.this.new b(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((b) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f25538a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            final Activity activityB = a.this.f25535a.b();
            if (activityB == null) {
                return H.f36859a;
            }
            AndroidUtils androidUtils = AndroidUtils.f23642a;
            String strI = androidUtils.i(activityB, "onesignal_gms_missing_alert_text", "To receive push notifications please press 'Update' to enable 'Google Play services'.");
            String strI2 = androidUtils.i(activityB, "onesignal_gms_missing_alert_button_update", "Update");
            String strI3 = androidUtils.i(activityB, "onesignal_gms_missing_alert_button_skip", "Skip");
            String strI4 = androidUtils.i(activityB, "onesignal_gms_missing_alert_button_close", "Close");
            AlertDialog.Builder message = new AlertDialog.Builder(activityB).setMessage(strI);
            final a aVar = a.this;
            AlertDialog.Builder positiveButton = message.setPositiveButton(strI2, new DialogInterface.OnClickListener() { // from class: com.onesignal.notifications.internal.registration.impl.b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    a.b.q(aVar, activityB, dialogInterface, i10);
                }
            });
            final a aVar2 = a.this;
            positiveButton.setNegativeButton(strI3, new DialogInterface.OnClickListener() { // from class: com.onesignal.notifications.internal.registration.impl.c
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    a.b.r(aVar2, dialogInterface, i10);
                }
            }).setNeutralButton(strI4, (DialogInterface.OnClickListener) null).create().show();
            return H.f36859a;
        }
    }

    public a(L7.f _applicationService, Q7.a _deviceService, com.onesignal.core.internal.config.b _configModelStore) {
        q.g(_applicationService, "_applicationService");
        q.g(_deviceService, "_deviceService");
        q.g(_configModelStore, "_configModelStore");
        this.f25535a = _applicationService;
        this.f25536b = _deviceService;
        this.f25537c = _configModelStore;
    }

    private final boolean d() {
        try {
            PackageManager packageManager = this.f25535a.g().getPackageManager();
            CharSequence charSequenceLoadLabel = packageManager.getPackageInfo("com.google.android.gms", CipherStorageKeystoreAesGcm.IV.TAG_LENGTH).applicationInfo.loadLabel(packageManager);
            q.e(charSequenceLoadLabel, "null cannot be cast to non-null type kotlin.String");
            return !q.b((String) charSequenceLoadLabel, "Market");
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(Activity activity) {
        try {
            P5.h hVarP = P5.h.p();
            q.f(hVarP, "getInstance(...)");
            PendingIntent pendingIntentD = hVarP.d(activity, hVarP.h(this.f25535a.g()), 9000);
            if (pendingIntentD != null) {
                pendingIntentD.send();
            }
        } catch (PendingIntent.CanceledException e10) {
            e10.printStackTrace();
        }
    }

    public final Object f(Ab.d dVar) {
        if (!this.f25536b.g()) {
            return H.f36859a;
        }
        if (!d() || ((com.onesignal.core.internal.config.a) this.f25537c.a()).getDisableGMSMissingPrompt() || ((com.onesignal.core.internal.config.a) this.f25537c.a()).getUserRejectedGMSUpdate()) {
            return H.f36859a;
        }
        Object objG = AbstractC0928g.g(Y.c(), new b(null), dVar);
        return objG == Bb.b.e() ? objG : H.f36859a;
    }
}
