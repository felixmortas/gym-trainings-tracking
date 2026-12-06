package com.onesignal.location.internal.controller.impl;

import android.location.Location;
import android.os.Looper;
import com.google.android.gms.location.LocationRequest;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements h {
    @Override // com.onesignal.location.internal.controller.impl.h
    public boolean a(Q5.f googleApiClient, LocationRequest locationRequest, p145k6.c locationListener) {
        q.g(googleApiClient, "googleApiClient");
        q.g(locationRequest, "locationRequest");
        q.g(locationListener, "locationListener");
        try {
            if (Looper.myLooper() == null) {
                Looper.prepare();
            }
            if (!googleApiClient.k()) {
                return false;
            }
            p145k6.d.f30810b.a(googleApiClient, locationRequest, locationListener);
            return true;
        } catch (Throwable th) {
            com.onesignal.debug.internal.logging.a.w("FusedLocationApi.requestLocationUpdates failed!", th);
            return false;
        }
    }

    @Override // com.onesignal.location.internal.controller.impl.h
    public Location b(Q5.f googleApiClient) {
        q.g(googleApiClient, "googleApiClient");
        try {
            if (googleApiClient.k()) {
                return p145k6.d.f30810b.b(googleApiClient);
            }
            return null;
        } catch (Throwable th) {
            com.onesignal.debug.internal.logging.a.w("FusedLocationApi.getLastLocation failed!", th);
            return null;
        }
    }

    @Override // com.onesignal.location.internal.controller.impl.h
    public void c(Q5.f googleApiClient, p145k6.c locationListener) {
        q.g(googleApiClient, "googleApiClient");
        q.g(locationListener, "locationListener");
        try {
            if (googleApiClient.k()) {
                p145k6.d.f30810b.c(googleApiClient, locationListener);
            } else {
                com.onesignal.debug.internal.logging.a.x("GoogleApiClient is not connected. Unable to cancel location updates.", null, 2, null);
            }
        } catch (Throwable th) {
            com.onesignal.debug.internal.logging.a.w("FusedLocationApi.cancelLocationUpdates failed!", th);
        }
    }
}
