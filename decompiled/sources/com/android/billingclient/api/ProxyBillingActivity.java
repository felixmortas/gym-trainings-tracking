package com.android.billingclient.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.facebook.react.uimanager.ReactStage;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.internal.play_billing.R2;
import com.google.android.gms.internal.play_billing.Y2;
import com.revenuecat.purchases.google.history.BillingConstants;

/* JADX INFO: loaded from: classes.dex */
@UsedByReflection("PlatformActivityProxy")
public class ProxyBillingActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ResultReceiver f18501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f18502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f18503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f18504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f18505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f18506f;

    private R2 a(int i10) {
        if (i10 == -1) {
            return R2.NULL_DATA_WITH_OK_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT;
        }
        if (i10 == 0) {
            return R2.NULL_DATA_WITH_CANCELLED_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT;
        }
        if (i10 == 3) {
            return R2.NULL_DATA_WITH_PLAY_CANCELED_RESULT_CODE;
        }
        if (i10 != 4) {
            return i10 != 5 ? R2.NULL_DATA_WITH_OTHER_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT : R2.NULL_DATA_WITH_ON_CREATE_RUNTIME_EXCEPTION_RESULT_CODE;
        }
        return R2.NULL_DATA_WITH_PLAY_CANCELED_WITHOUT_COMPLETE_ACTION_RESULT_CODE;
    }

    private Intent b(String str) {
        Intent intent = new Intent("com.android.vending.billing.ALTERNATIVE_BILLING");
        intent.setPackage(getApplicationContext().getPackageName());
        intent.putExtra("ALTERNATIVE_BILLING_USER_CHOICE_DATA", str);
        return intent;
    }

    private Intent c(R2 r10, long j10) {
        Intent intentD = d();
        intentD.putExtra(BillingConstants.RESPONSE_CODE, 6);
        intentD.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
        C1332e.a aVarD = C1332e.d();
        aVarD.d(6);
        aVarD.b("An internal error occurred.");
        C1332e c1332eA = aVarD.a();
        int i10 = U.f18523a;
        intentD.putExtra("FAILURE_LOGGING_PAYLOAD", U.b(r10, 2, c1332eA, null, Y2.BROADCAST_ACTION_UNSPECIFIED).f());
        intentD.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
        intentD.putExtra("billingClientTransactionId", j10);
        intentD.putExtra("wasServiceAutoReconnected", this.f18506f);
        return intentD;
    }

    private Intent d() {
        Intent intent = new Intent("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intent.setPackage(getApplicationContext().getPackageName());
        return intent;
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i10, int i11, Intent intent) {
        Intent intentC;
        super.onActivityResult(i10, i11, intent);
        if (i10 == 100 || i10 == 110) {
            int iC = com.google.android.gms.internal.play_billing.V.g(intent, "ProxyBillingActivity").c();
            int i12 = -1;
            if (i11 != -1) {
                com.google.android.gms.internal.play_billing.V.m("ProxyBillingActivity", "Activity finished with resultCode " + i11 + " and billing's responseCode: " + iC);
                i12 = i11;
            } else if (iC != 0) {
                i11 = -1;
                com.google.android.gms.internal.play_billing.V.m("ProxyBillingActivity", "Activity finished with resultCode " + i11 + " and billing's responseCode: " + iC);
                i12 = i11;
            }
            if (intent == null) {
                com.google.android.gms.internal.play_billing.V.m("ProxyBillingActivity", "Got null data with resultCode " + i12 + "!");
                intentC = c(a(i12), this.f18505e);
            } else if (intent.getExtras() != null) {
                String string = intent.getExtras().getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                if (string != null) {
                    intentC = b(string);
                    intentC.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                } else {
                    intentC = d();
                    intentC.putExtras(intent.getExtras());
                    intentC.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                }
                intentC.putExtra("billingClientTransactionId", this.f18505e);
                intentC.putExtra("wasServiceAutoReconnected", this.f18506f);
            } else {
                com.google.android.gms.internal.play_billing.V.m("ProxyBillingActivity", "Got null bundle!");
                intentC = c(R2.NULL_BUNDLE_IN_ACTIVITY_RESULT, this.f18505e);
            }
            if (i10 == 110) {
                intentC.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            sendBroadcast(intentC);
        } else if (i10 == 101) {
            int iA = com.google.android.gms.internal.play_billing.V.a(intent, "ProxyBillingActivity");
            ResultReceiver resultReceiver = this.f18501a;
            if (resultReceiver != null) {
                resultReceiver.send(iA, intent == null ? null : intent.getExtras());
            }
        } else {
            com.google.android.gms.internal.play_billing.V.m("ProxyBillingActivity", "Got onActivityResult with wrong requestCode: " + i10 + "; skipping...");
        }
        this.f18502b = false;
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        PendingIntent pendingIntent;
        super.onCreate(bundle);
        if (bundle != null) {
            com.google.android.gms.internal.play_billing.V.l("ProxyBillingActivity", "Launching Play Store billing flow from savedInstanceState");
            this.f18502b = bundle.getBoolean("send_cancelled_broadcast_if_finished", false);
            if (bundle.containsKey("in_app_message_result_receiver")) {
                this.f18501a = (ResultReceiver) bundle.getParcelable("in_app_message_result_receiver");
            }
            this.f18503c = bundle.getBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false);
            this.f18504d = bundle.getInt("activity_code", 100);
            if (bundle.containsKey("billingClientTransactionId")) {
                this.f18505e = bundle.getLong("billingClientTransactionId");
            }
            if (bundle.containsKey("wasServiceAutoReconnected")) {
                this.f18506f = bundle.getBoolean("wasServiceAutoReconnected");
                return;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.V.l("ProxyBillingActivity", "Launching Play Store billing flow");
        this.f18504d = 100;
        if (getIntent().hasExtra("BUY_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("BUY_INTENT");
            if (getIntent().hasExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT") && getIntent().getBooleanExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false)) {
                this.f18503c = true;
                this.f18504d = 110;
            }
        } else if (getIntent().hasExtra("IN_APP_MESSAGE_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("IN_APP_MESSAGE_INTENT");
            this.f18501a = (ResultReceiver) getIntent().getParcelableExtra("in_app_message_result_receiver");
            this.f18504d = ReactStage.ON_ATTACH_TO_INSTANCE;
        } else {
            pendingIntent = null;
        }
        if (getIntent().hasExtra("billingClientTransactionId")) {
            this.f18505e = getIntent().getLongExtra("billingClientTransactionId", 0L);
        }
        if (getIntent().hasExtra("wasServiceAutoReconnected")) {
            this.f18506f = getIntent().getBooleanExtra("wasServiceAutoReconnected", false);
        }
        try {
            this.f18502b = true;
            startIntentSenderForResult(pendingIntent.getIntentSender(), this.f18504d, new Intent(), 0, 0, 0);
        } catch (IntentSender.SendIntentException e10) {
            com.google.android.gms.internal.play_billing.V.n("ProxyBillingActivity", "Got exception while trying to start a purchase flow.", e10);
            ResultReceiver resultReceiver = this.f18501a;
            if (resultReceiver != null) {
                resultReceiver.send(0, null);
            } else {
                Intent intentC = c(R2.INTENT_SENDER_EXCEPTION, this.f18505e);
                if (this.f18503c) {
                    intentC.putExtra("IS_FIRST_PARTY_PURCHASE", true);
                }
                sendBroadcast(intentC);
            }
            this.f18502b = false;
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (isFinishing() && this.f18502b) {
            Intent intentD = d();
            intentD.putExtra(BillingConstants.RESPONSE_CODE, 1);
            intentD.putExtra("DEBUG_MESSAGE", "Billing dialog closed.");
            if (this.f18503c) {
                intentD.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            int i10 = this.f18504d;
            if (i10 == 110 || i10 == 100) {
                intentD.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                intentD.putExtra("billingClientTransactionId", this.f18505e);
            }
            sendBroadcast(intentD);
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.f18501a;
        if (resultReceiver != null) {
            bundle.putParcelable("in_app_message_result_receiver", resultReceiver);
        }
        bundle.putBoolean("send_cancelled_broadcast_if_finished", this.f18502b);
        bundle.putBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", this.f18503c);
        bundle.putInt("activity_code", this.f18504d);
        bundle.putLong("billingClientTransactionId", this.f18505e);
        bundle.putBoolean("wasServiceAutoReconnected", this.f18506f);
    }
}
