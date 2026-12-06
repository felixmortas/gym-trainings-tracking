package app.notifee.core.event;

import app.notifee.core.KeepForSdk;
import app.notifee.core.interfaces.MethodCallResult;
import app.notifee.core.model.NotificationModel;

/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public class ForegroundServiceEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NotificationModel f16800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MethodCallResult f16801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16802c = false;

    public ForegroundServiceEvent(NotificationModel notificationModel, MethodCallResult methodCallResult) {
        this.f16800a = notificationModel;
        this.f16801b = methodCallResult;
    }

    @KeepForSdk
    public NotificationModel getNotification() {
        return this.f16800a;
    }

    @KeepForSdk
    public void setCompletionResult() {
        if (this.f16802c) {
            return;
        }
        this.f16802c = true;
        this.f16801b.onComplete(null, null);
    }
}
