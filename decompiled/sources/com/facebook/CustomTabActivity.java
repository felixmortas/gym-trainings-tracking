package com.facebook;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class CustomTabActivity extends Activity {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f19228b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f19229c = CustomTabActivity.class.getSimpleName() + ".action_customTabRedirect";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f19230d = CustomTabActivity.class.getSimpleName() + ".action_destroy";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BroadcastReceiver f19231a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static final class b extends BroadcastReceiver {
        b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            kotlin.jvm.internal.q.g(context, "context");
            kotlin.jvm.internal.q.g(intent, "intent");
            CustomTabActivity.this.finish();
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i11 == 0) {
            Intent intent2 = new Intent(f19229c);
            intent2.putExtra(CustomTabMainActivity.f19237g, getIntent().getDataString());
            p139k0.a.b(this).d(intent2);
            b bVar = new b();
            p139k0.a.b(this).c(bVar, new IntentFilter(f19230d));
            this.f19231a = bVar;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = new Intent(this, (Class<?>) CustomTabMainActivity.class);
        intent.setAction(f19229c);
        intent.putExtra(CustomTabMainActivity.f19237g, getIntent().getDataString());
        intent.addFlags(603979776);
        startActivityForResult(intent, 2);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        BroadcastReceiver broadcastReceiver = this.f19231a;
        if (broadcastReceiver != null) {
            p139k0.a.b(this).e(broadcastReceiver);
        }
        super.onDestroy();
    }
}
