package app.notifee.core;

import T1.e;
import T1.m;
import T1.v;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.concurrent.futures.c;
import androidx.work.b;
import app.notifee.core.BlockStateBroadcastReceiver;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.interfaces.MethodCallResult;
import java.util.concurrent.TimeUnit;
import mc.f;
import mc.g;
import mc.q;

/* JADX INFO: loaded from: classes.dex */
public class BlockStateBroadcastReceiver extends BroadcastReceiver {
    @Keep
    public BlockStateBroadcastReceiver() {
    }

    public static /* synthetic */ void b(c.a aVar, Exception exc, Void r10) {
        if (exc != null) {
            Logger.e("BlockState", "background work failed with error: ", exc);
            aVar.b(androidx.work.c.a.a());
        } else {
            Logger.v("BlockState", "background work completed successfully");
            aVar.b(androidx.work.c.a.c());
        }
    }

    public static /* synthetic */ void c(c.a aVar, q.a aVar2, Exception exc, Bundle bundle) {
        if (exc == null) {
            aVar2.a(bundle);
        } else {
            Logger.e("BlockState", "Failed getting channel or channel group bundle, received error: ", exc);
            aVar.b(androidx.work.c.a.c());
        }
    }

    public static void d(b bVar, final c.a aVar) {
        Logger.v("BlockState", "starting background work");
        final boolean zI = bVar.i("blocked", false);
        final int iK = bVar.k("type", 4);
        final q.a aVar2 = new q.a() { // from class: c2.a
            @Override // mc.q.a
            public final void a(Object obj) {
                Bundle bundle = (Bundle) obj;
                g.a(new BlockStateEvent(iK, bundle, zI, new MethodCallResult() { // from class: c2.c
                    @Override // app.notifee.core.interfaces.MethodCallResult
                    public final void onComplete(Exception exc, Object obj2) {
                        BlockStateBroadcastReceiver.b(aVar, exc, (Void) obj2);
                    }
                }));
            }
        };
        if (iK == 4) {
            aVar2.a(null);
            return;
        }
        MethodCallResult<Bundle> methodCallResult = new MethodCallResult() { // from class: c2.b
            @Override // app.notifee.core.interfaces.MethodCallResult
            public final void onComplete(Exception exc, Object obj) {
                BlockStateBroadcastReceiver.c(aVar, aVar2, exc, (Bundle) obj);
            }
        };
        String strN = bVar.n("channelOrGroupId");
        if (iK == 5) {
            Notifee.getInstance().getChannel(strN, methodCallResult);
        } else if (iK == 6) {
            Notifee.getInstance().getChannelGroup(strN, methodCallResult);
        } else {
            Logger.e("BlockState", "unknown block state work type");
            aVar.b(androidx.work.c.a.c());
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action;
        if (Build.VERSION.SDK_INT >= 28 && (action = intent.getAction()) != null) {
            if (f.f32281a == null) {
                f.a(context.getApplicationContext());
            }
            b.a aVar = new b.a();
            aVar.h("workType", "app.notifee.core.BlockStateBroadcastReceiver.WORKER");
            switch (action) {
                case "android.app.action.APP_BLOCK_STATE_CHANGED":
                    aVar.f("type", 4);
                    break;
                case "android.app.action.NOTIFICATION_CHANNEL_GROUP_BLOCK_STATE_CHANGED":
                    aVar.f("type", 6);
                    String stringExtra = intent.getStringExtra("android.app.extra.NOTIFICATION_CHANNEL_GROUP_ID");
                    aVar.h("channelOrGroupId", stringExtra);
                    action = action + "." + stringExtra;
                    break;
                case "android.app.action.NOTIFICATION_CHANNEL_BLOCK_STATE_CHANGED":
                    aVar.f("type", 5);
                    String stringExtra2 = intent.getStringExtra("android.app.extra.NOTIFICATION_CHANNEL_ID");
                    aVar.h("channelOrGroupId", stringExtra2);
                    action = action + "." + stringExtra2;
                    break;
                default:
                    Logger.d("BlockState", "unknown intent action received, ignoring.");
                    return;
            }
            aVar.e("blocked", intent.getBooleanExtra("android.app.extra.BLOCKED_STATE", false));
            try {
                v.h(f.f32281a).f(action, e.REPLACE, (m) ((m.a) ((m.a) new m.a(Worker.class).l(1L, TimeUnit.SECONDS)).m(aVar.a())).b());
            } catch (IllegalStateException e10) {
                Logger.e("BlockState", "Error while calling WorkManager.getInstance", (Exception) e10);
                if (f.f32281a == null) {
                    Logger.e("BlockState", "Application Context is null");
                }
            }
            Logger.v("BlockState", "scheduled new background work with id " + action);
        }
    }
}
