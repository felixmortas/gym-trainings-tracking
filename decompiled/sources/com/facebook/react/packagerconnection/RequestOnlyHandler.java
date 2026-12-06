package com.facebook.react.packagerconnection;

import p298w3.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class RequestOnlyHandler implements RequestHandler {
    @Override // com.facebook.react.packagerconnection.RequestHandler
    public final void onNotification(Object obj) {
        a.m(JSPackagerClient.class.getSimpleName(), "Notification is not supported");
    }

    @Override // com.facebook.react.packagerconnection.RequestHandler
    public abstract void onRequest(Object obj, Responder responder);
}
