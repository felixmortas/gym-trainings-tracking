package com.amazon.a.a.n.a;

import android.os.Binder;
import android.os.RemoteException;
import com.amazon.d.a.j;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f17711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RemoteException f17712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private j f17713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.amazon.d.a.h f17714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.amazon.d.a.f f17715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.amazon.d.a.g f17716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f17717g = Binder.getCallingUid();

    public c(j jVar) {
        this.f17713c = jVar;
        try {
            this.f17711a = jVar.a();
        } catch (RemoteException e10) {
            this.f17712b = e10;
        }
    }

    public String a() throws RemoteException {
        RemoteException remoteException = this.f17712b;
        if (remoteException == null) {
            return this.f17711a;
        }
        throw remoteException;
    }

    public j b() {
        return this.f17713c;
    }

    public com.amazon.d.a.h c() {
        return this.f17714d;
    }

    public com.amazon.d.a.f d() {
        return this.f17715e;
    }

    public com.amazon.d.a.g e() {
        return this.f17716f;
    }

    public int f() {
        return this.f17717g;
    }

    public String toString() {
        return "CommandResult: [CallingUid: " + this.f17717g + ", SuccessResult: " + this.f17713c + ", FailureResult: " + this.f17714d + ", DecisionResult: " + this.f17715e + ", ExceptionResult: " + this.f17716f + "]";
    }

    public c(com.amazon.d.a.h hVar) {
        this.f17714d = hVar;
        try {
            this.f17711a = hVar.a();
        } catch (RemoteException e10) {
            this.f17712b = e10;
        }
    }

    public c(com.amazon.d.a.f fVar) {
        this.f17715e = fVar;
        try {
            this.f17711a = fVar.a();
        } catch (RemoteException e10) {
            this.f17712b = e10;
        }
    }

    public c(com.amazon.d.a.g gVar) {
        this.f17716f = gVar;
    }
}
