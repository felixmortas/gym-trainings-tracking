package app.notifee.core;

import Fc.m;
import android.content.Context;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.ForegroundServiceEvent;
import app.notifee.core.event.LogEvent;
import app.notifee.core.event.NotificationEvent;
import app.notifee.core.interfaces.EventListener;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import mc.f;
import mc.g;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public class EventSubscriber {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EventSubscriber f16765b = new EventSubscriber();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f16766a = new HashSet();

    private EventSubscriber() {
        g.c(this);
    }

    @KeepForSdk
    public static Context getContext() {
        return f.f32281a;
    }

    @KeepForSdk
    public static void register(EventListener eventListener) {
        f16765b.f16766a.add(eventListener);
    }

    @KeepForSdk
    public static void unregister(EventListener eventListener) {
        f16765b.f16766a.remove(eventListener);
    }

    @m(threadMode = ThreadMode.MAIN)
    public void onBlockStateEvent(BlockStateEvent blockStateEvent) {
        Iterator it = this.f16766a.iterator();
        while (it.hasNext()) {
            ((EventListener) it.next()).onBlockStateEvent(blockStateEvent);
        }
    }

    @m(threadMode = ThreadMode.MAIN)
    public void onForegroundServiceEvent(ForegroundServiceEvent foregroundServiceEvent) {
        Iterator it = this.f16766a.iterator();
        while (it.hasNext()) {
            ((EventListener) it.next()).onForegroundServiceEvent(foregroundServiceEvent);
        }
    }

    @m(threadMode = ThreadMode.MAIN)
    public void onLogEvent(LogEvent logEvent) {
        Iterator it = this.f16766a.iterator();
        while (it.hasNext()) {
            ((EventListener) it.next()).onLogEvent(logEvent);
        }
    }

    @m(threadMode = ThreadMode.MAIN)
    public void onNotificationEvent(NotificationEvent notificationEvent) {
        Iterator it = this.f16766a.iterator();
        while (it.hasNext()) {
            ((EventListener) it.next()).onNotificationEvent(notificationEvent);
        }
    }
}
