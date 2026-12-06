package com.onesignal.inAppMessages.internal;

import java.util.Collection;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements p023b8.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f24707a = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Exception b() {
            return new Exception("Must include gradle module com.onesignal:InAppMessages in order to use this functionality!");
        }

        private a() {
        }
    }

    @Override // p023b8.j
    public boolean G() throws Exception {
        throw f24707a.b();
    }

    @Override // p023b8.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Void C(p023b8.c listener) throws Exception {
        q.g(listener, "listener");
        throw f24707a.b();
    }

    @Override // p023b8.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Void b(p023b8.g listener) throws Exception {
        q.g(listener, "listener");
        throw f24707a.b();
    }

    @Override // p023b8.j
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Void g(String key, String value) throws Exception {
        q.g(key, "key");
        q.g(value, "value");
        throw f24707a.b();
    }

    @Override // p023b8.j
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Void a(Map triggers) throws Exception {
        q.g(triggers, "triggers");
        throw f24707a.b();
    }

    @Override // p023b8.j
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Void o() throws Exception {
        throw f24707a.b();
    }

    @Override // p023b8.j
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Void B(p023b8.c listener) throws Exception {
        q.g(listener, "listener");
        throw f24707a.b();
    }

    @Override // p023b8.j
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Void n(p023b8.g listener) throws Exception {
        q.g(listener, "listener");
        throw f24707a.b();
    }

    @Override // p023b8.j
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Void x(String key) throws Exception {
        q.g(key, "key");
        throw f24707a.b();
    }

    @Override // p023b8.j
    public void l(boolean z10) throws Exception {
        throw f24707a.b();
    }

    @Override // p023b8.j
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Void r(Collection keys) throws Exception {
        q.g(keys, "keys");
        throw f24707a.b();
    }
}
