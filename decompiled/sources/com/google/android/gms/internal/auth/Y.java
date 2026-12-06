package com.google.android.gms.internal.auth;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Y {
    public static U a(U u10) {
        if ((u10 instanceof W) || (u10 instanceof V)) {
            return u10;
        }
        return u10 instanceof Serializable ? new V(u10) : new W(u10);
    }

    public static U b(Object obj) {
        return new X(obj);
    }
}
