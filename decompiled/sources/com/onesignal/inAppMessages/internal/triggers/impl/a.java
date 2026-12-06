package com.onesignal.inAppMessages.internal.triggers.impl;

import com.onesignal.inAppMessages.internal.m;
import java.util.ArrayList;
import java.util.List;
import java.util.TimerTask;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements com.onesignal.common.events.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0435a f24774f = new C0435a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p160l8.a f24775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.session.internal.session.b f24776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final X7.a f24777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.onesignal.common.events.b f24778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f24779e;

    /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.triggers.impl.a$a, reason: collision with other inner class name */
    public static final class C0435a {
        public /* synthetic */ C0435a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0435a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24780a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f24781b;

        static {
            int[] iArr = new int[m.a.values().length];
            try {
                iArr[m.a.SESSION_TIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m.a.TIME_SINCE_LAST_IN_APP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f24780a = iArr;
            int[] iArr2 = new int[m.b.values().length];
            try {
                iArr2[m.b.LESS_THAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[m.b.LESS_THAN_OR_EQUAL_TO.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[m.b.GREATER_THAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[m.b.GREATER_THAN_OR_EQUAL_TO.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[m.b.EQUAL_TO.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[m.b.NOT_EQUAL_TO.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            f24781b = iArr2;
        }
    }

    static final class c extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24782a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str) {
            super(1);
            this.f24782a = str;
        }

        public final void a(com.onesignal.inAppMessages.internal.triggers.b it) {
            q.g(it, "it");
            it.f(this.f24782a);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((com.onesignal.inAppMessages.internal.triggers.b) obj);
            return H.f36859a;
        }
    }

    public static final class d extends TimerTask {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24784b;

        /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.triggers.impl.a$d$a, reason: collision with other inner class name */
        static final class C0436a extends r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f24785a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0436a(String str) {
                super(1);
                this.f24785a = str;
            }

            public final void a(com.onesignal.inAppMessages.internal.triggers.b it) {
                q.g(it, "it");
                it.k(this.f24785a);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((com.onesignal.inAppMessages.internal.triggers.b) obj);
                return H.f36859a;
            }
        }

        d(String str) {
            this.f24784b = str;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            a.this.f24779e.remove(this.f24784b);
            a.this.i().d(new C0436a(this.f24784b));
        }
    }

    public a(p160l8.a _state, com.onesignal.session.internal.session.b _session, X7.a _time) {
        q.g(_state, "_state");
        q.g(_session, "_session");
        q.g(_time, "_time");
        this.f24775a = _state;
        this.f24776b = _session;
        this.f24777c = _time;
        this.f24778d = new com.onesignal.common.events.b();
        this.f24779e = new ArrayList();
    }

    private final boolean h(double d10, double d11, m.b bVar) {
        switch (b.f24781b[bVar.ordinal()]) {
            case 1:
                return d11 < d10;
            case 2:
                return d11 <= d10 || j(d10, d11);
            case 3:
                return d11 >= d10;
            case 4:
                return d11 >= d10 || j(d10, d11);
            case 5:
                return j(d10, d11);
            case 6:
                return !j(d10, d11);
            default:
                com.onesignal.debug.internal.logging.a.f("Attempted to apply an invalid operator on a time-based in-app-message trigger: " + bVar, null, 2, null);
                return false;
        }
    }

    private final boolean j(double d10, double d11) {
        return Math.abs(d10 - d11) < 0.3d;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0089 A[Catch: all -> 0x0057, TRY_LEAVE, TryCatch #0 {all -> 0x0057, blocks: (B:7:0x0014, B:11:0x001e, B:29:0x0067, B:31:0x0089, B:38:0x009c, B:42:0x00a6, B:16:0x0034, B:20:0x003e, B:23:0x004a, B:28:0x0065, B:27:0x0059), top: B:47:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0095  */
    /* JADX WARN: Code duplicated, block: B:36:0x009a A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:38:0x009c A[Catch: all -> 0x0057, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0057, blocks: (B:7:0x0014, B:11:0x001e, B:29:0x0067, B:31:0x0089, B:38:0x009c, B:42:0x00a6, B:16:0x0034, B:20:0x003e, B:23:0x004a, B:28:0x0065, B:27:0x0059), top: B:47:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a4 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a6 A[Catch: all -> 0x0057, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0057, blocks: (B:7:0x0014, B:11:0x001e, B:29:0x0067, B:31:0x0089, B:38:0x009c, B:42:0x00a6, B:16:0x0034, B:20:0x003e, B:23:0x004a, B:28:0x0065, B:27:0x0059), top: B:47:0x0014 }] */
    public final boolean d(m trigger) {
        long currentTimeMillis;
        long startTime;
        long j10;
        long j11;
        String strD;
        long jDoubleValue;
        long j12;
        q.g(trigger, "trigger");
        if (trigger.e() == null) {
            return false;
        }
        synchronized (this.f24779e) {
            try {
                if (!(trigger.e() instanceof Number)) {
                    return false;
                }
                int i10 = b.f24780a[trigger.a().ordinal()];
                if (i10 != 1) {
                    if (i10 != 2) {
                        j11 = 0;
                    } else {
                        if (this.f24775a.b() != null) {
                            return false;
                        }
                        Long lC = this.f24775a.c();
                        if (lC == null) {
                            j10 = 999999;
                        } else {
                            currentTimeMillis = this.f24777c.getCurrentTimeMillis();
                            startTime = lC.longValue();
                        }
                        j11 = j10;
                    }
                    strD = trigger.d();
                    Number number = (Number) trigger.e();
                    q.d(number);
                    jDoubleValue = (long) (number.doubleValue() * ((double) 1000));
                    if (h(jDoubleValue, j11, trigger.b())) {
                        this.f24778d.d(new c(strD));
                        return true;
                    }
                    j12 = jDoubleValue - j11;
                    if (j12 <= 0) {
                        return false;
                    }
                    if (this.f24779e.contains(strD)) {
                        return false;
                    }
                    com.onesignal.inAppMessages.internal.triggers.impl.b.f24786a.a(new d(strD), strD, j12);
                    this.f24779e.add(strD);
                    return false;
                }
                currentTimeMillis = this.f24777c.getCurrentTimeMillis();
                startTime = this.f24776b.getStartTime();
                j10 = currentTimeMillis - startTime;
                j11 = j10;
                strD = trigger.d();
                Number number2 = (Number) trigger.e();
                q.d(number2);
                jDoubleValue = (long) (number2.doubleValue() * ((double) 1000));
                if (h(jDoubleValue, j11, trigger.b())) {
                    this.f24778d.d(new c(strD));
                    return true;
                }
                j12 = jDoubleValue - j11;
                if (j12 <= 0) {
                    return false;
                }
                if (this.f24779e.contains(strD)) {
                    return false;
                }
                com.onesignal.inAppMessages.internal.triggers.impl.b.f24786a.a(new d(strD), strD, j12);
                this.f24779e.add(strD);
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final com.onesignal.common.events.b i() {
        return this.f24778d;
    }

    public void s(com.onesignal.inAppMessages.internal.triggers.b handler) {
        q.g(handler, "handler");
        this.f24778d.B(handler);
    }
}
