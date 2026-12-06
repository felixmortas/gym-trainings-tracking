package qc;

import Rb.m;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import nc.B;
import nc.C2234d;
import nc.D;
import nc.t;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f34794c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f34795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final D f34796b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:24:0x003b  */
        public final boolean a(D response, B request) {
            q.g(response, "response");
            q.g(request, "request");
            int iJ = response.j();
            if (iJ != 200 && iJ != 410 && iJ != 414 && iJ != 501 && iJ != 203 && iJ != 204) {
                if (iJ == 307) {
                    if (D.V(response, "Expires", null, 2, null) == null && response.b().c() == -1 && !response.b().b() && !response.b().a()) {
                        return false;
                    }
                } else if (iJ != 308 && iJ != 404 && iJ != 405) {
                    switch (iJ) {
                        case 300:
                        case 301:
                            break;
                        case 302:
                            if (D.V(response, "Expires", null, 2, null) == null) {
                                return false;
                            }
                            break;
                        default:
                            return false;
                    }
                }
            }
            return (response.b().h() || request.b().h()) ? false : true;
        }

        private a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f34797a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final B f34798b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final D f34799c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Date f34800d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f34801e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Date f34802f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f34803g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Date f34804h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f34805i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f34806j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f34807k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f34808l;

        public b(long j10, B request, D d10) {
            q.g(request, "request");
            this.f34797a = j10;
            this.f34798b = request;
            this.f34799c = d10;
            this.f34808l = -1;
            if (d10 != null) {
                this.f34805i = d10.q0();
                this.f34806j = d10.i0();
                t tVarX = d10.X();
                int size = tVarX.size();
                for (int i10 = 0; i10 < size; i10++) {
                    String strC = tVarX.c(i10);
                    String strI = tVarX.i(i10);
                    if (m.x(strC, "Date", true)) {
                        this.f34800d = tc.c.a(strI);
                        this.f34801e = strI;
                    } else if (m.x(strC, "Expires", true)) {
                        this.f34804h = tc.c.a(strI);
                    } else if (m.x(strC, "Last-Modified", true)) {
                        this.f34802f = tc.c.a(strI);
                        this.f34803g = strI;
                    } else if (m.x(strC, "ETag", true)) {
                        this.f34807k = strI;
                    } else if (m.x(strC, "Age", true)) {
                        this.f34808l = oc.e.Y(strI, -1);
                    }
                }
            }
        }

        private final long a() {
            Date date = this.f34800d;
            long jMax = date != null ? Math.max(0L, this.f34806j - date.getTime()) : 0L;
            int i10 = this.f34808l;
            if (i10 != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i10));
            }
            long j10 = this.f34806j;
            return jMax + (j10 - this.f34805i) + (this.f34797a - j10);
        }

        private final c c() {
            String str;
            if (this.f34799c == null) {
                return new c(this.f34798b, null);
            }
            if (this.f34798b.g() && this.f34799c.o() == null) {
                return new c(this.f34798b, null);
            }
            if (!c.f34794c.a(this.f34799c, this.f34798b)) {
                return new c(this.f34798b, null);
            }
            C2234d c2234dB = this.f34798b.b();
            if (c2234dB.g() || e(this.f34798b)) {
                return new c(this.f34798b, null);
            }
            C2234d c2234dB2 = this.f34799c.b();
            long jA = a();
            long jD = d();
            if (c2234dB.c() != -1) {
                jD = Math.min(jD, TimeUnit.SECONDS.toMillis(c2234dB.c()));
            }
            long millis = 0;
            long millis2 = c2234dB.e() != -1 ? TimeUnit.SECONDS.toMillis(c2234dB.e()) : 0L;
            if (!c2234dB2.f() && c2234dB.d() != -1) {
                millis = TimeUnit.SECONDS.toMillis(c2234dB.d());
            }
            if (!c2234dB2.g()) {
                long j10 = millis2 + jA;
                if (j10 < millis + jD) {
                    D.a aVarB0 = this.f34799c.b0();
                    if (j10 >= jD) {
                        aVarB0.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (jA > 86400000 && f()) {
                        aVarB0.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new c(null, aVarB0.c());
                }
            }
            String str2 = this.f34807k;
            if (str2 != null) {
                str = "If-None-Match";
            } else {
                if (this.f34802f != null) {
                    str2 = this.f34803g;
                } else {
                    if (this.f34800d == null) {
                        return new c(this.f34798b, null);
                    }
                    str2 = this.f34801e;
                }
                str = "If-Modified-Since";
            }
            t.a aVarF = this.f34798b.f().f();
            q.d(str2);
            aVarF.c(str, str2);
            return new c(this.f34798b.i().f(aVarF.e()).b(), this.f34799c);
        }

        private final long d() {
            D d10 = this.f34799c;
            q.d(d10);
            C2234d c2234dB = d10.b();
            if (c2234dB.c() != -1) {
                return TimeUnit.SECONDS.toMillis(c2234dB.c());
            }
            Date date = this.f34804h;
            if (date != null) {
                Date date2 = this.f34800d;
                long time = date.getTime() - (date2 != null ? date2.getTime() : this.f34806j);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f34802f != null && this.f34799c.j0().l().o() == null) {
                Date date3 = this.f34800d;
                long time2 = date3 != null ? date3.getTime() : this.f34805i;
                Date date4 = this.f34802f;
                q.d(date4);
                long time3 = time2 - date4.getTime();
                if (time3 > 0) {
                    return time3 / ((long) 10);
                }
            }
            return 0L;
        }

        private final boolean e(B b10) {
            return (b10.d("If-Modified-Since") == null && b10.d("If-None-Match") == null) ? false : true;
        }

        private final boolean f() {
            D d10 = this.f34799c;
            q.d(d10);
            return d10.b().c() == -1 && this.f34804h == null;
        }

        public final c b() {
            c cVarC = c();
            return (cVarC.b() == null || !this.f34798b.b().i()) ? cVarC : new c(null, null);
        }
    }

    public c(B b10, D d10) {
        this.f34795a = b10;
        this.f34796b = d10;
    }

    public final D a() {
        return this.f34796b;
    }

    public final B b() {
        return this.f34795a;
    }
}
