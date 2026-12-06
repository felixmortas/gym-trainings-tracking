package com.onesignal.debug.internal.crash;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.o;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f24158j = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f24159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f24160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f24161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f24162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f24163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Function0 f24164f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicLong f24165g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicLong f24166h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicLong f24167i;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.onesignal.debug.internal.crash.b$b, reason: collision with other inner class name */
    public /* synthetic */ class C0415b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24168a;

        static {
            int[] iArr = new int[f.values().length];
            try {
                iArr[f.FROZEN_PROCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f.RESPONSIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[f.FOREGROUND_ANR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[f.BACKGROUND_WARNING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f24168a = iArr;
        }
    }

    public b(long j10, long j11, long j12, long j13, long j14, Function0 now) {
        q.g(now, "now");
        this.f24159a = j10;
        this.f24160b = j11;
        this.f24161c = j12;
        this.f24162d = j13;
        this.f24163e = j14;
        this.f24164f = now;
        this.f24165g = new AtomicLong(((Number) now.invoke()).longValue());
        this.f24166h = new AtomicLong(0L);
        this.f24167i = new AtomicLong(0L);
    }

    private final void a() {
        this.f24166h.set(0L);
        this.f24167i.set(0L);
    }

    private final d d(long j10, AtomicLong atomicLong, boolean z10) {
        long jLongValue = ((Number) this.f24164f.invoke()).longValue();
        long j11 = atomicLong.get();
        if (j11 != 0) {
            long j12 = jLongValue - j11;
            if (j12 <= this.f24163e) {
                return new d.b(j10, j12, z10);
            }
        }
        atomicLong.set(jLongValue);
        return z10 ? new d.c(j10) : new d.a(j10);
    }

    public final d b(long j10, boolean z10) {
        long jLongValue = ((Number) this.f24164f.invoke()).longValue() - this.f24165g.get();
        int i10 = C0415b.f24168a[c.b(jLongValue, j10, this.f24160b, this.f24162d, this.f24159a, this.f24161c, z10).ordinal()];
        if (i10 == 1) {
            this.f24165g.set(((Number) this.f24164f.invoke()).longValue());
            return new d.C0416d(j10, this.f24160b);
        }
        if (i10 == 2) {
            a();
            return d.e.f24176a;
        }
        if (i10 == 3) {
            return d(jLongValue, this.f24166h, true);
        }
        if (i10 == 4) {
            return d(jLongValue, this.f24167i, false);
        }
        throw new o();
    }

    public final void c() {
        this.f24165g.set(((Number) this.f24164f.invoke()).longValue());
    }

    public final void e() {
        this.f24165g.set(((Number) this.f24164f.invoke()).longValue());
    }
}
