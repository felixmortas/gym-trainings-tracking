package com.facebook.imagepipeline.producers;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1399g extends C1401i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f19844d = new a(null);

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.g$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1399g(p061e4.x memoryCache, p061e4.k cacheKeyFactory, d0 inputProducer) {
        super(memoryCache, cacheKeyFactory, inputProducer);
        kotlin.jvm.internal.q.g(memoryCache, "memoryCache");
        kotlin.jvm.internal.q.g(cacheKeyFactory, "cacheKeyFactory");
        kotlin.jvm.internal.q.g(inputProducer, "inputProducer");
    }

    @Override // com.facebook.imagepipeline.producers.C1401i
    protected String d() {
        return "pipe_ui";
    }

    @Override // com.facebook.imagepipeline.producers.C1401i
    protected String e() {
        return "BitmapMemoryCacheGetProducer";
    }

    @Override // com.facebook.imagepipeline.producers.C1401i
    protected InterfaceC1406n g(InterfaceC1406n consumer, p194o3.d cacheKey, boolean z10) {
        kotlin.jvm.internal.q.g(consumer, "consumer");
        kotlin.jvm.internal.q.g(cacheKey, "cacheKey");
        return consumer;
    }
}
