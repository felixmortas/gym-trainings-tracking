package com.android.billingclient.api;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.activity.ComponentActivity;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.internal.play_billing.R2;

/* JADX INFO: loaded from: classes.dex */
@UsedByReflection("PlatformActivityProxy")
public class ProxyBillingActivityV2 extends ComponentActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p070f.c f18507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p070f.c f18508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p070f.c f18509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ResultReceiver f18510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ResultReceiver f18511e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ResultReceiver f18512f;

    @Override // androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    protected final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f18507a = registerForActivityResult(new p084g.i(), new p070f.b() { // from class: com.android.billingclient.api.a0
            @Override // p070f.b
            public final void a(Object obj) {
                this.f18567a.q((p070f.a) obj);
            }
        });
        this.f18508b = registerForActivityResult(new p084g.i(), new p070f.b() { // from class: com.android.billingclient.api.b0
            @Override // p070f.b
            public final void a(Object obj) {
                this.f18604a.r((p070f.a) obj);
            }
        });
        this.f18509c = registerForActivityResult(new p084g.i(), new p070f.b() { // from class: com.android.billingclient.api.c0
            @Override // p070f.b
            public final void a(Object obj) {
                this.f18606a.s((p070f.a) obj);
            }
        });
        if (bundle != null) {
            if (bundle.containsKey("alternative_billing_only_dialog_result_receiver")) {
                this.f18510d = (ResultReceiver) bundle.getParcelable("alternative_billing_only_dialog_result_receiver");
            }
            if (bundle.containsKey("external_payment_dialog_result_receiver")) {
                this.f18511e = (ResultReceiver) bundle.getParcelable("external_payment_dialog_result_receiver");
            }
            if (bundle.containsKey("external_offer_flow_result_receiver")) {
                this.f18512f = (ResultReceiver) bundle.getParcelable("external_offer_flow_result_receiver");
                return;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.V.l("ProxyBillingActivityV2", "Launching Play Store billing dialog");
        if (getIntent().hasExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT")) {
            PendingIntent pendingIntent = (PendingIntent) getIntent().getParcelableExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
            this.f18510d = (ResultReceiver) getIntent().getParcelableExtra("alternative_billing_only_dialog_result_receiver");
            this.f18507a.b(new f.g.a(pendingIntent).a());
        } else if (getIntent().hasExtra("external_payment_dialog_pending_intent")) {
            PendingIntent pendingIntent2 = (PendingIntent) getIntent().getParcelableExtra("external_payment_dialog_pending_intent");
            this.f18511e = (ResultReceiver) getIntent().getParcelableExtra("external_payment_dialog_result_receiver");
            this.f18508b.b(new f.g.a(pendingIntent2).a());
        } else if (getIntent().hasExtra("external_offer_flow_pending_intent")) {
            PendingIntent pendingIntent3 = (PendingIntent) getIntent().getParcelableExtra("external_offer_flow_pending_intent");
            this.f18512f = (ResultReceiver) getIntent().getParcelableExtra("external_offer_flow_result_receiver");
            this.f18509c.b(new f.g.a(pendingIntent3).a());
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    protected final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.f18510d;
        if (resultReceiver != null) {
            bundle.putParcelable("alternative_billing_only_dialog_result_receiver", resultReceiver);
        }
        ResultReceiver resultReceiver2 = this.f18511e;
        if (resultReceiver2 != null) {
            bundle.putParcelable("external_payment_dialog_result_receiver", resultReceiver2);
        }
        ResultReceiver resultReceiver3 = this.f18512f;
        if (resultReceiver3 != null) {
            bundle.putParcelable("external_offer_flow_result_receiver", resultReceiver3);
        }
    }

    final void q(p070f.a aVar) {
        Intent intentD = aVar.d();
        int iC = com.google.android.gms.internal.play_billing.V.g(intentD, "ProxyBillingActivityV2").c();
        ResultReceiver resultReceiver = this.f18510d;
        if (resultReceiver != null) {
            resultReceiver.send(iC, intentD == null ? null : intentD.getExtras());
        }
        if (aVar.j() != -1 || iC != 0) {
            com.google.android.gms.internal.play_billing.V.m("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + aVar.j() + " and billing's responseCode: " + iC);
        }
        finish();
    }

    final void r(p070f.a aVar) {
        Intent intentD = aVar.d();
        int iC = com.google.android.gms.internal.play_billing.V.g(intentD, "ProxyBillingActivityV2").c();
        ResultReceiver resultReceiver = this.f18511e;
        if (resultReceiver != null) {
            resultReceiver.send(iC, intentD == null ? null : intentD.getExtras());
        }
        if (aVar.j() != -1 || iC != 0) {
            com.google.android.gms.internal.play_billing.V.m("ProxyBillingActivityV2", String.format("External offer dialog finished with resultCode: %s and billing's responseCode: %s", Integer.valueOf(aVar.j()), Integer.valueOf(iC)));
        }
        finish();
    }

    final void s(p070f.a aVar) {
        Intent intentD = aVar.d();
        Bundle extras = intentD == null ? null : intentD.getExtras();
        if (aVar.j() != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            com.google.android.gms.internal.play_billing.V.m("ProxyBillingActivityV2", String.format("External offer flow finished with resultCode: %s", Integer.valueOf(aVar.j())));
            extras.putInt("INTERNAL_LOG_ERROR_REASON", R2.ERROR_IN_ACTIVITY_RESULT.a());
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", String.format("External offer flow finished with error resultCode: %s", Integer.valueOf(aVar.j())));
        }
        int iC = com.google.android.gms.internal.play_billing.V.g(intentD, "ProxyBillingActivityV2").c();
        ResultReceiver resultReceiver = this.f18512f;
        if (resultReceiver != null) {
            resultReceiver.send(iC, extras);
        } else {
            com.google.android.gms.internal.play_billing.V.m("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (iC != 0) {
            com.google.android.gms.internal.play_billing.V.m("ProxyBillingActivityV2", String.format("External offer flow finished with billing responseCode: %s", Integer.valueOf(iC)));
        }
        finish();
    }
}
