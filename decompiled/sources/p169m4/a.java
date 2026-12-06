package p169m4;

import java.util.Map;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements e {
    @Override // com.facebook.imagepipeline.producers.h0
    public void onProducerEvent(String requestId, String producerName, String eventName) {
        q.g(requestId, "requestId");
        q.g(producerName, "producerName");
        q.g(eventName, "eventName");
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public void onProducerFinishWithCancellation(String requestId, String producerName, Map map) {
        q.g(requestId, "requestId");
        q.g(producerName, "producerName");
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public void onProducerFinishWithFailure(String requestId, String producerName, Throwable t10, Map map) {
        q.g(requestId, "requestId");
        q.g(producerName, "producerName");
        q.g(t10, "t");
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public void onProducerFinishWithSuccess(String requestId, String producerName, Map map) {
        q.g(requestId, "requestId");
        q.g(producerName, "producerName");
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public void onProducerStart(String requestId, String producerName) {
        q.g(requestId, "requestId");
        q.g(producerName, "producerName");
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public void onUltimateProducerReached(String requestId, String producerName, boolean z10) {
        q.g(requestId, "requestId");
        q.g(producerName, "producerName");
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public boolean requiresExtraMap(String requestId) {
        q.g(requestId, "requestId");
        return false;
    }
}
