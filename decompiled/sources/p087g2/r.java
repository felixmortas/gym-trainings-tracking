package p087g2;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.os.Build;
import com.amazon.device.simplesignin.a.a.a;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: loaded from: classes.dex */
public class r extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f28304a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f28305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static r f28306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Promise f28307d;

    public static void a(String str) {
        Promise promise = f28307d;
        if (promise != null) {
            promise.reject(str);
        }
        f28307d = null;
    }

    public static void b(Object obj) {
        Promise promise = f28307d;
        if (promise != null) {
            promise.resolve(obj);
        }
        f28307d = null;
    }

    public static IntentSender c(ReactContext reactContext) {
        synchronized (f28304a) {
            try {
                if (f28305b == null) {
                    f28305b = reactContext.getPackageName() + "/" + r.class.getName() + "_ACTION";
                }
                Context applicationContext = reactContext.getApplicationContext();
                r rVar = f28306c;
                if (rVar != null) {
                    applicationContext.unregisterReceiver(rVar);
                }
                f28306c = new r();
                if (Build.VERSION.SDK_INT < 34 || applicationContext.getApplicationInfo().targetSdkVersion < 34) {
                    applicationContext.registerReceiver(f28306c, new IntentFilter(f28305b));
                } else {
                    applicationContext.registerReceiver(f28306c, new IntentFilter(f28305b), 2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Intent intent = new Intent(f28305b);
        intent.setPackage(reactContext.getPackageName());
        intent.setClass(reactContext.getApplicationContext(), r.class);
        intent.putExtra("receiver_token", f28306c.hashCode());
        return PendingIntent.getBroadcast(reactContext, 0, intent, 1409286144).getIntentSender();
    }

    public static boolean d() {
        return true;
    }

    public static void e(Promise promise) {
        f28307d = promise;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        synchronized (f28304a) {
            try {
                if (f28306c != this) {
                    return;
                }
                context.getApplicationContext().unregisterReceiver(f28306c);
                f28306c = null;
                if (intent.hasExtra("receiver_token") && intent.getIntExtra("receiver_token", 0) == hashCode()) {
                    ComponentName componentName = (ComponentName) intent.getParcelableExtra("android.intent.extra.CHOSEN_COMPONENT");
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    writableMapCreateMap.putBoolean(a.f18389s, true);
                    if (componentName != null) {
                        writableMapCreateMap.putString("message", componentName.flattenToString());
                    } else {
                        writableMapCreateMap.putString("message", "OK");
                    }
                    b(writableMapCreateMap);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
