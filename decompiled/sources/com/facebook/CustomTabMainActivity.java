package com.facebook;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p286v4.C2303f;

/* JADX INFO: loaded from: classes.dex */
public final class CustomTabMainActivity extends Activity {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f19233c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f19234d = CustomTabMainActivity.class.getSimpleName() + ".extra_action";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f19235e = CustomTabMainActivity.class.getSimpleName() + ".extra_params";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f19236f = CustomTabMainActivity.class.getSimpleName() + ".extra_chromePackage";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f19237g = CustomTabMainActivity.class.getSimpleName() + ".extra_url";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f19238h = CustomTabMainActivity.class.getSimpleName() + ".extra_targetApp";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f19239i = CustomTabMainActivity.class.getSimpleName() + ".action_refresh";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f19240j = CustomTabMainActivity.class.getSimpleName() + ".no_activity_exception";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f19241a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BroadcastReceiver f19242b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Bundle b(String str) {
            Uri uri = Uri.parse(str);
            Bundle bundleQ0 = p286v4.Y.q0(uri.getQuery());
            bundleQ0.putAll(p286v4.Y.q0(uri.getFragment()));
            return bundleQ0;
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f19243a;

        static {
            int[] iArr = new int[F4.H.values().length];
            try {
                iArr[F4.H.INSTAGRAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f19243a = iArr;
        }
    }

    public static final class c extends BroadcastReceiver {
        c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            kotlin.jvm.internal.q.g(context, "context");
            kotlin.jvm.internal.q.g(intent, "intent");
            Intent intent2 = new Intent(CustomTabMainActivity.this, (Class<?>) CustomTabMainActivity.class);
            intent2.setAction(CustomTabMainActivity.f19239i);
            String str = CustomTabMainActivity.f19237g;
            intent2.putExtra(str, intent.getStringExtra(str));
            intent2.addFlags(603979776);
            CustomTabMainActivity.this.startActivity(intent2);
        }
    }

    private final void a(int i10, Intent intent) {
        BroadcastReceiver broadcastReceiver = this.f19242b;
        if (broadcastReceiver != null) {
            p139k0.a.b(this).e(broadcastReceiver);
        }
        if (intent != null) {
            String stringExtra = intent.getStringExtra(f19237g);
            Bundle bundleB = stringExtra != null ? f19233c.b(stringExtra) : new Bundle();
            Intent intent2 = getIntent();
            kotlin.jvm.internal.q.f(intent2, "intent");
            Intent intentP = p286v4.M.p(intent2, bundleB, null);
            if (intentP != null) {
                intent = intentP;
            }
            setResult(i10, intent);
        } else {
            Intent intent3 = getIntent();
            kotlin.jvm.internal.q.f(intent3, "intent");
            setResult(i10, p286v4.M.p(intent3, null, null));
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        String stringExtra;
        super.onCreate(bundle);
        String str = CustomTabActivity.f19229c;
        if (kotlin.jvm.internal.q.b(str, getIntent().getAction())) {
            setResult(0);
            finish();
            return;
        }
        if (bundle != null || (stringExtra = getIntent().getStringExtra(f19234d)) == null) {
            return;
        }
        Bundle bundleExtra = getIntent().getBundleExtra(f19235e);
        boolean zA = (b.f19243a[F4.H.f2340b.a(getIntent().getStringExtra(f19238h)).ordinal()] == 1 ? new p286v4.E(stringExtra, bundleExtra) : new C2303f(stringExtra, bundleExtra)).a(this, getIntent().getStringExtra(f19236f));
        this.f19241a = false;
        if (!zA) {
            setResult(0, getIntent().putExtra(f19240j, true));
            finish();
        } else {
            c cVar = new c();
            this.f19242b = cVar;
            p139k0.a.b(this).c(cVar, new IntentFilter(str));
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        kotlin.jvm.internal.q.g(intent, "intent");
        super.onNewIntent(intent);
        if (kotlin.jvm.internal.q.b(f19239i, intent.getAction())) {
            p139k0.a.b(this).d(new Intent(CustomTabActivity.f19230d));
            a(-1, intent);
        } else if (kotlin.jvm.internal.q.b(CustomTabActivity.f19229c, intent.getAction())) {
            a(-1, intent);
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.f19241a) {
            a(0, null);
        }
        this.f19241a = true;
    }
}
