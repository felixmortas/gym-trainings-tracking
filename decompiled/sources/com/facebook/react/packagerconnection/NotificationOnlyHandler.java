package com.facebook.react.packagerconnection;

import kotlin.jvm.internal.q;
import p298w3.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class NotificationOnlyHandler implements RequestHandler {
    @Override // com.facebook.react.packagerconnection.RequestHandler
    public abstract void onNotification(Object obj);

    @Override // com.facebook.react.packagerconnection.RequestHandler
    public final void onRequest(Object obj, Responder responder) {
        q.g(responder, "responder");
        responder.error("Request is not supported");
        a.m(JSPackagerClient.class.getSimpleName(), "Request is not supported");
    }
}
