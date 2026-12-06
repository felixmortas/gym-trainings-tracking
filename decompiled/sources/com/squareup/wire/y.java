package com.squareup.wire;

import Cc.C0717h;
import Cc.InterfaceC0716g;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public abstract class y {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f26643g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0716g f26644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f26645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f26646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f26647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f26648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f26649f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public y(InterfaceC0716g source) {
        kotlin.jvm.internal.q.g(source, "source");
        this.f26644a = source;
        this.f26645b = Long.MAX_VALUE;
        this.f26646c = 2;
        this.f26647d = -1;
        this.f26648e = -1L;
        this.f26649f = new ArrayList();
    }

    public abstract long a();

    public abstract C0717h b(long j10);

    public abstract int c();

    public abstract C0717h d();

    public abstract int e();

    public abstract long f();

    public abstract String g();

    public abstract void h(int i10);

    public abstract int i();

    public abstract long j();

    public abstract void k();
}
