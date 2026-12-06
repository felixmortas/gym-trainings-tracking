package app.notifee.core.event;

import android.os.Bundle;
import app.notifee.core.KeepForSdk;
import app.notifee.core.interfaces.MethodCallResult;

/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public class BlockStateEvent {

    @KeepForSdk
    public static final int TYPE_APP_BLOCKED = 4;

    @KeepForSdk
    public static final int TYPE_CHANNEL_BLOCKED = 5;

    @KeepForSdk
    public static final int TYPE_CHANNEL_GROUP_BLOCKED = 6;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f16796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f16797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MethodCallResult f16798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f16799e = false;

    public BlockStateEvent(int i10, Bundle bundle, boolean z10, MethodCallResult methodCallResult) {
        this.f16795a = i10;
        this.f16798d = methodCallResult;
        this.f16796b = z10;
        this.f16797c = bundle;
    }

    @KeepForSdk
    public Bundle getChannelOrGroupBundle() {
        return this.f16797c;
    }

    @KeepForSdk
    public int getType() {
        return this.f16795a;
    }

    @KeepForSdk
    public boolean isBlocked() {
        return this.f16796b;
    }

    @KeepForSdk
    public void setCompletionResult() {
        if (this.f16799e) {
            return;
        }
        this.f16799e = true;
        this.f16798d.onComplete(null, null);
    }
}
