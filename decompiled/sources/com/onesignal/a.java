package com.onesignal;

import Tb.Y;
import java.util.function.Consumer;
import kotlin.jvm.internal.q;
import p293vb.r;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f23636a = new a();

    /* JADX INFO: renamed from: com.onesignal.a$a, reason: collision with other inner class name */
    public static final class C0391a implements Ab.d {
        C0391a() {
        }

        @Override // Ab.d
        public Ab.g getContext() {
            return Y.c();
        }

        @Override // Ab.d
        public void resumeWith(Object obj) {
        }
    }

    public static final class b implements Ab.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ab.g f23637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Consumer f23638b;

        b(Ab.g gVar, Consumer<com.onesignal.b> consumer) {
            this.f23637a = gVar;
            this.f23638b = consumer;
        }

        @Override // Ab.d
        public Ab.g getContext() {
            return this.f23637a;
        }

        @Override // Ab.d
        public void resumeWith(Object obj) {
            this.f23638b.accept(new com.onesignal.b(r.h(obj), r.g(obj) ? null : obj, r.e(obj)));
        }
    }

    private a() {
    }

    public static final Ab.d a() {
        return new C0391a();
    }

    public static final Ab.d b(Consumer onFinished) {
        q.g(onFinished, "onFinished");
        return d(onFinished, null, 2, null);
    }

    public static final Ab.d c(Consumer onFinished, Ab.g context) {
        q.g(onFinished, "onFinished");
        q.g(context, "context");
        return new b(context, onFinished);
    }

    public static /* synthetic */ Ab.d d(Consumer consumer, Ab.g gVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            gVar = Y.c();
        }
        return c(consumer, gVar);
    }
}
