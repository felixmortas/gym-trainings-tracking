package com.google.common.util.concurrent;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h extends g implements p {

    public static abstract class a extends h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p f23282a;

        protected a(p pVar) {
            this.f23282a = (p) K6.m.j(pVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.util.concurrent.g
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public final p c() {
            return this.f23282a;
        }
    }

    protected h() {
    }

    @Override // com.google.common.util.concurrent.p
    public void b(Runnable runnable, Executor executor) {
        a().b(runnable, executor);
    }

    /* JADX INFO: renamed from: e */
    protected abstract p a();
}
