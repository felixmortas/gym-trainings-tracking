package com.facebook.react.modules.fresco;

import Rb.m;
import android.util.Pair;
import com.facebook.imagepipeline.request.b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.q;
import p169m4.a;

/* JADX INFO: loaded from: classes.dex */
public final class SystraceRequestListener extends a {
    private int currentId;
    private final Map<String, Pair<Integer, String>> producerId = new LinkedHashMap();
    private final Map<String, Pair<Integer, String>> requestsId = new LinkedHashMap();

    @Override // p169m4.a, com.facebook.imagepipeline.producers.h0
    public void onProducerEvent(String requestId, String producerName, String eventName) {
        q.g(requestId, "requestId");
        q.g(producerName, "producerName");
        q.g(eventName, "eventName");
        if (W4.a.j(0L)) {
            W4.a.n(0L, "FRESCO_PRODUCER_EVENT_" + m.D(requestId, ':', '_', false, 4, null) + "_" + m.D(producerName, ':', '_', false, 4, null) + "_" + m.D(eventName, ':', '_', false, 4, null), W4.a.EnumC0182a.THREAD);
        }
    }

    @Override // p169m4.a, com.facebook.imagepipeline.producers.h0
    public void onProducerFinishWithCancellation(String requestId, String producerName, Map<String, String> map) {
        Pair<Integer, String> pair;
        q.g(requestId, "requestId");
        q.g(producerName, "producerName");
        if (W4.a.j(0L) && (pair = this.producerId.get(requestId)) != null) {
            Object second = pair.second;
            q.f(second, "second");
            Object first = pair.first;
            q.f(first, "first");
            W4.a.g(0L, (String) second, ((Number) first).intValue());
            this.producerId.remove(requestId);
        }
    }

    @Override // p169m4.a, com.facebook.imagepipeline.producers.h0
    public void onProducerFinishWithFailure(String requestId, String producerName, Throwable t10, Map<String, String> map) {
        Pair<Integer, String> pair;
        q.g(requestId, "requestId");
        q.g(producerName, "producerName");
        q.g(t10, "t");
        if (W4.a.j(0L) && (pair = this.producerId.get(requestId)) != null) {
            Object second = pair.second;
            q.f(second, "second");
            Object first = pair.first;
            q.f(first, "first");
            W4.a.g(0L, (String) second, ((Number) first).intValue());
            this.producerId.remove(requestId);
        }
    }

    @Override // p169m4.a, com.facebook.imagepipeline.producers.h0
    public void onProducerFinishWithSuccess(String requestId, String producerName, Map<String, String> map) {
        Pair<Integer, String> pair;
        q.g(requestId, "requestId");
        q.g(producerName, "producerName");
        if (W4.a.j(0L) && (pair = this.producerId.get(requestId)) != null) {
            Object second = pair.second;
            q.f(second, "second");
            Object first = pair.first;
            q.f(first, "first");
            W4.a.g(0L, (String) second, ((Number) first).intValue());
            this.producerId.remove(requestId);
        }
    }

    @Override // p169m4.a, com.facebook.imagepipeline.producers.h0
    public void onProducerStart(String requestId, String producerName) {
        q.g(requestId, "requestId");
        q.g(producerName, "producerName");
        if (W4.a.j(0L)) {
            Pair<Integer, String> pairCreate = Pair.create(Integer.valueOf(this.currentId), "FRESCO_PRODUCER_" + m.D(producerName, ':', '_', false, 4, null));
            Object second = pairCreate.second;
            q.f(second, "second");
            W4.a.a(0L, (String) second, this.currentId);
            this.producerId.put(requestId, pairCreate);
            this.currentId++;
        }
    }

    @Override // p169m4.e
    public void onRequestCancellation(String requestId) {
        Pair<Integer, String> pair;
        q.g(requestId, "requestId");
        if (W4.a.j(0L) && (pair = this.requestsId.get(requestId)) != null) {
            Object second = pair.second;
            q.f(second, "second");
            Object first = pair.first;
            q.f(first, "first");
            W4.a.g(0L, (String) second, ((Number) first).intValue());
            this.requestsId.remove(requestId);
        }
    }

    @Override // p169m4.e
    public void onRequestFailure(b request, String requestId, Throwable throwable, boolean z10) {
        Pair<Integer, String> pair;
        q.g(request, "request");
        q.g(requestId, "requestId");
        q.g(throwable, "throwable");
        if (W4.a.j(0L) && (pair = this.requestsId.get(requestId)) != null) {
            Object second = pair.second;
            q.f(second, "second");
            Object first = pair.first;
            q.f(first, "first");
            W4.a.g(0L, (String) second, ((Number) first).intValue());
            this.requestsId.remove(requestId);
        }
    }

    @Override // p169m4.e
    public void onRequestStart(b request, Object callerContext, String requestId, boolean z10) {
        q.g(request, "request");
        q.g(callerContext, "callerContext");
        q.g(requestId, "requestId");
        if (W4.a.j(0L)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("FRESCO_REQUEST_");
            String string = request.getSourceUri().toString();
            q.f(string, "toString(...)");
            sb2.append(m.D(string, ':', '_', false, 4, null));
            Pair<Integer, String> pairCreate = Pair.create(Integer.valueOf(this.currentId), sb2.toString());
            Object second = pairCreate.second;
            q.f(second, "second");
            W4.a.a(0L, (String) second, this.currentId);
            this.requestsId.put(requestId, pairCreate);
            this.currentId++;
        }
    }

    @Override // p169m4.e
    public void onRequestSuccess(b request, String requestId, boolean z10) {
        Pair<Integer, String> pair;
        q.g(request, "request");
        q.g(requestId, "requestId");
        if (W4.a.j(0L) && (pair = this.requestsId.get(requestId)) != null) {
            Object second = pair.second;
            q.f(second, "second");
            Object first = pair.first;
            q.f(first, "first");
            W4.a.g(0L, (String) second, ((Number) first).intValue());
            this.requestsId.remove(requestId);
        }
    }

    @Override // p169m4.a, com.facebook.imagepipeline.producers.h0
    public boolean requiresExtraMap(String requestId) {
        q.g(requestId, "requestId");
        return false;
    }
}
