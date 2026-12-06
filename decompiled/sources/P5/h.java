package P5;

import R5.InterfaceC0854g;
import S5.AbstractC0905q;
import S5.G;
import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ProgressBar;
import androidx.fragment.app.AbstractActivityC1191u;
import com.google.android.gms.common.api.GoogleApiActivity;
import io.sentry.protocol.SentryStackFrame;
import p031c2.AbstractC1293i;

/* JADX INFO: loaded from: classes2.dex */
public class h extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f5756c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f5754e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final h f5755f = new h();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f5753d = i.f5757a;

    public static h p() {
        return f5755f;
    }

    @Override // P5.i
    public Intent c(Context context, int i10, String str) {
        return super.c(context, i10, str);
    }

    @Override // P5.i
    public PendingIntent d(Context context, int i10, int i11) {
        return super.d(context, i10, i11);
    }

    @Override // P5.i
    public final String f(int i10) {
        return super.f(i10);
    }

    @Override // P5.i
    public int h(Context context) {
        return super.h(context);
    }

    @Override // P5.i
    public int i(Context context, int i10) {
        return super.i(context, i10);
    }

    @Override // P5.i
    public final boolean l(int i10) {
        return super.l(i10);
    }

    public Dialog m(Activity activity, int i10, int i11) {
        return n(activity, i10, i11, null);
    }

    public Dialog n(Activity activity, int i10, int i11, DialogInterface.OnCancelListener onCancelListener) {
        return s(activity, i10, G.b(activity, c(activity, i10, "d"), i11), onCancelListener, null);
    }

    public PendingIntent o(Context context, C0838b c0838b) {
        return c0838b.v() ? c0838b.o() : d(context, c0838b.d(), 0);
    }

    public boolean q(Activity activity, int i10, int i11, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogN = n(activity, i10, i11, onCancelListener);
        if (dialogN == null) {
            return false;
        }
        v(activity, dialogN, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    public void r(Context context, int i10) {
        w(context, i10, null, e(context, i10, 0, "n"));
    }

    final Dialog s(Context context, int i10, G g10, DialogInterface.OnCancelListener onCancelListener, DialogInterface.OnClickListener onClickListener) {
        if (i10 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(context, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(S5.D.c(context, i10));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String strB = S5.D.b(context, i10);
        DialogInterface.OnClickListener onClickListener2 = g10;
        if (strB != null) {
            if (g10 == null) {
                onClickListener2 = onClickListener;
            }
            builder.setPositiveButton(strB, onClickListener2);
        }
        String strF = S5.D.f(context, i10);
        if (strF != null) {
            builder.setTitle(strF);
        }
        Log.w("GoogleApiAvailability", String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", Integer.valueOf(i10)), new IllegalArgumentException());
        return builder.create();
    }

    public final Dialog t(Activity activity, DialogInterface.OnCancelListener onCancelListener) {
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleLarge);
        progressBar.setIndeterminate(true);
        progressBar.setVisibility(0);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setView(progressBar);
        builder.setMessage(S5.D.c(activity, 18));
        builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
        AlertDialog alertDialogCreate = builder.create();
        v(activity, alertDialogCreate, "GooglePlayServicesUpdatingDialog", onCancelListener);
        return alertDialogCreate;
    }

    public final R5.y u(Context context, R5.x xVar) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme(SentryStackFrame.JsonKeys.PACKAGE);
        R5.y yVar = new R5.y(xVar);
        p063e6.f.p(context, yVar, intentFilter);
        yVar.a(context);
        if (k(context, "com.google.android.gms")) {
            return yVar;
        }
        xVar.a();
        yVar.b();
        return null;
    }

    final void v(Activity activity, Dialog dialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof AbstractActivityC1191u) {
                q.x(dialog, onCancelListener).show(((AbstractActivityC1191u) activity).getSupportFragmentManager(), str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        DialogFragmentC0839c.a(dialog, onCancelListener).show(activity.getFragmentManager(), str);
    }

    final void w(Context context, int i10, String str, PendingIntent pendingIntent) {
        int i11;
        String str2;
        Log.w("GoogleApiAvailability", String.format("GMS core API Availability. ConnectionResult=%s, tag=%s", Integer.valueOf(i10), null), new IllegalArgumentException());
        if (i10 == 18) {
            x(context);
            return;
        }
        if (pendingIntent == null) {
            if (i10 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strE = S5.D.e(context, i10);
        String strD = S5.D.d(context, i10);
        Resources resources = context.getResources();
        NotificationManager notificationManager = (NotificationManager) AbstractC0905q.l(context.getSystemService("notification"));
        androidx.core.app.l.e eVarP = new androidx.core.app.l.e(context).C(true).h(true).r(strE).P(new androidx.core.app.l.c().h(strD));
        if (X5.g.c(context)) {
            AbstractC0905q.n(X5.j.e());
            eVarP.L(context.getApplicationInfo().icon).G(2);
            if (X5.g.d(context)) {
                eVarP.a(N5.b.f5148a, resources.getString(N5.c.f5167o), pendingIntent);
            } else {
                eVarP.p(pendingIntent);
            }
        } else {
            eVarP.L(R.drawable.stat_sys_warning).R(resources.getString(N5.c.f5160h)).W(System.currentTimeMillis()).p(pendingIntent).q(strD);
        }
        if (X5.j.h()) {
            AbstractC0905q.n(X5.j.h());
            synchronized (f5754e) {
                str2 = this.f5756c;
            }
            if (str2 == null) {
                str2 = "com.google.android.gms.availability";
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                String string = context.getResources().getString(N5.c.f5159g);
                if (notificationChannel == null) {
                    notificationManager.createNotificationChannel(AbstractC1293i.a("com.google.android.gms.availability", string, 4));
                } else if (!string.contentEquals(notificationChannel.getName())) {
                    notificationChannel.setName(string);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            }
            eVarP.k(str2);
        }
        Notification notificationD = eVarP.d();
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            m.f5763b.set(false);
            i11 = 10436;
        } else {
            i11 = 39789;
        }
        notificationManager.notify(i11, notificationD);
    }

    final void x(Context context) {
        new s(this, context).sendEmptyMessageDelayed(1, 120000L);
    }

    public final boolean y(Activity activity, InterfaceC0854g interfaceC0854g, int i10, int i11, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogS = s(activity, i10, G.c(interfaceC0854g, c(activity, i10, "d"), 2), onCancelListener, null);
        if (dialogS == null) {
            return false;
        }
        v(activity, dialogS, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    public final boolean z(Context context, C0838b c0838b, int i10) {
        PendingIntent pendingIntentO;
        if (Z5.b.a(context) || (pendingIntentO = o(context, c0838b)) == null) {
            return false;
        }
        w(context, c0838b.d(), null, PendingIntent.getActivity(context, 0, GoogleApiActivity.a(context, pendingIntentO, i10, true), p063e6.g.f27668a | 134217728));
        return true;
    }
}
