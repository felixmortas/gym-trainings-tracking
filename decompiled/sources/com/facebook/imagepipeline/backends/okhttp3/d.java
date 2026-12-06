package com.facebook.imagepipeline.backends.okhttp3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import nc.D;
import nc.t;

/* JADX INFO: loaded from: classes.dex */
public final class d extends Exception {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f19594c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f19595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t f19596b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final d a(D response) {
            q.g(response, "response");
            D dA0 = response.a0();
            Integer numValueOf = dA0 != null ? Integer.valueOf(dA0.j()) : null;
            D dA1 = response.a0();
            return new d(numValueOf, dA1 != null ? dA1.X() : null);
        }

        private a() {
        }
    }

    public d(Integer num, t tVar) {
        this.f19595a = num;
        this.f19596b = tVar;
    }
}
