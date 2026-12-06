package com.swmansion.worklets;

import com.facebook.proguard.annotations.DoNotStrip;

/* JADX INFO: loaded from: classes2.dex */
@DoNotStrip
public class WorkletsMessageQueueThread extends WorkletsMessageQueueThreadBase {
    @Override // com.facebook.react.bridge.queue.MessageQueueThread
    public boolean isIdle() {
        return this.f27103a.isIdle();
    }

    @Override // com.facebook.react.bridge.queue.MessageQueueThread
    public boolean runOnQueue(Runnable runnable) {
        return this.f27103a.runOnQueue(runnable);
    }
}
