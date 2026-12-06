package Z1;

import android.content.Context;
import android.os.PowerManager;
import java.util.LinkedHashMap;
import java.util.Map;
import p293vb.H;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f10031a;

    static {
        String strI = T1.k.i("WakeLocks");
        kotlin.jvm.internal.q.f(strI, "tagWithPrefix(\"WakeLocks\")");
        f10031a = strI;
    }

    public static final void a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        y yVar = y.f10032a;
        synchronized (yVar) {
            linkedHashMap.putAll(yVar.a());
            H h10 = H.f36859a;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) entry.getKey();
            String str = (String) entry.getValue();
            if (wakeLock != null && wakeLock.isHeld()) {
                T1.k.e().k(f10031a, "WakeLock held for " + str);
            }
        }
    }

    public static final PowerManager.WakeLock b(Context context, String tag) {
        kotlin.jvm.internal.q.g(context, "context");
        kotlin.jvm.internal.q.g(tag, "tag");
        Object systemService = context.getApplicationContext().getSystemService("power");
        kotlin.jvm.internal.q.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        String str = "WorkManager: " + tag;
        PowerManager.WakeLock wakeLock = ((PowerManager) systemService).newWakeLock(1, str);
        y yVar = y.f10032a;
        synchronized (yVar) {
        }
        kotlin.jvm.internal.q.f(wakeLock, "wakeLock");
        return wakeLock;
    }
}
