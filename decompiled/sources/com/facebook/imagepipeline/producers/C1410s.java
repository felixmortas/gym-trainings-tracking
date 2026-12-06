package com.facebook.imagepipeline.producers;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1410s implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f19953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f19954b;

    public C1410s(d0 inputProducer, ScheduledExecutorService scheduledExecutorService) {
        kotlin.jvm.internal.q.g(inputProducer, "inputProducer");
        this.f19953a = inputProducer;
        this.f19954b = scheduledExecutorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(C1410s this$0, InterfaceC1406n consumer, e0 context) {
        kotlin.jvm.internal.q.g(this$0, "this$0");
        kotlin.jvm.internal.q.g(consumer, "$consumer");
        kotlin.jvm.internal.q.g(context, "$context");
        this$0.f19953a.a(consumer, context);
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void a(final InterfaceC1406n consumer, final e0 context) {
        kotlin.jvm.internal.q.g(consumer, "consumer");
        kotlin.jvm.internal.q.g(context, "context");
        com.facebook.imagepipeline.request.b bVarV = context.V();
        ScheduledExecutorService scheduledExecutorService = this.f19954b;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.schedule(new Runnable() { // from class: com.facebook.imagepipeline.producers.r
                @Override // java.lang.Runnable
                public final void run() {
                    C1410s.d(this.f19942a, consumer, context);
                }
            }, bVarV.getDelayMs(), TimeUnit.MILLISECONDS);
        } else {
            this.f19953a.a(consumer, context);
        }
    }
}
