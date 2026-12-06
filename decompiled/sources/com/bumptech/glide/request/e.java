package com.bumptech.glide.request;

/* JADX INFO: loaded from: classes.dex */
public interface e {

    public enum a {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f19141a;

        a(boolean z10) {
            this.f19141a = z10;
        }

        boolean b() {
            return this.f19141a;
        }
    }

    e a();

    boolean b();

    boolean c(d dVar);

    boolean d(d dVar);

    void f(d dVar);

    void j(d dVar);

    boolean k(d dVar);
}
