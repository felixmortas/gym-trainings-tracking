package com.onesignal.notifications.internal;

import com.onesignal.notifications.k;
import com.onesignal.notifications.l;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f25021a = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Exception b() {
            return new Exception("Must include gradle module com.onesignal:Notification in order to use this functionality!");
        }

        private a() {
        }
    }

    @Override // com.onesignal.notifications.k
    public /* bridge */ /* synthetic */ boolean b() {
        return ((Boolean) q()).booleanValue();
    }

    @Override // com.onesignal.notifications.k
    public Object f(boolean z10, Ab.d dVar) throws Exception {
        throw f25021a.b();
    }

    @Override // com.onesignal.notifications.k
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Void e(com.onesignal.notifications.e listener) throws Exception {
        q.g(listener, "listener");
        throw f25021a.b();
    }

    @Override // com.onesignal.notifications.k
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Void n(com.onesignal.notifications.g listener) throws Exception {
        q.g(listener, "listener");
        throw f25021a.b();
    }

    @Override // com.onesignal.notifications.k
    public /* bridge */ /* synthetic */ boolean k() {
        return ((Boolean) r()).booleanValue();
    }

    @Override // com.onesignal.notifications.k
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Void a(l observer) throws Exception {
        q.g(observer, "observer");
        throw f25021a.b();
    }

    @Override // com.onesignal.notifications.k
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Void d() throws Exception {
        throw f25021a.b();
    }

    public Void q() throws Exception {
        throw f25021a.b();
    }

    public Void r() throws Exception {
        throw f25021a.b();
    }

    @Override // com.onesignal.notifications.k
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public Void c(com.onesignal.notifications.e listener) throws Exception {
        q.g(listener, "listener");
        throw f25021a.b();
    }

    @Override // com.onesignal.notifications.k
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Void h(com.onesignal.notifications.g listener) throws Exception {
        q.g(listener, "listener");
        throw f25021a.b();
    }

    @Override // com.onesignal.notifications.k
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Void l(String group) throws Exception {
        q.g(group, "group");
        throw f25021a.b();
    }

    @Override // com.onesignal.notifications.k
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public Void m(int i10) throws Exception {
        throw f25021a.b();
    }

    @Override // com.onesignal.notifications.k
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public Void g(l observer) throws Exception {
        q.g(observer, "observer");
        throw f25021a.b();
    }
}
