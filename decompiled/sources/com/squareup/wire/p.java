package com.squareup.wire;

import Cc.C0717h;
import Cc.Z;
import com.airbnb.lottie.utils.Utils;
import java.io.EOFException;
import java.io.IOException;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.K;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p {

    public static final class a extends com.squareup.wire.m {
        a(EnumC1949e enumC1949e, Pb.c cVar, H h10) {
            super(enumC1949e, cVar, null, h10, Boolean.FALSE, null, 32, null);
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ void f(C c10, Object obj) {
            t(c10, ((Boolean) obj).booleanValue());
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ void g(G g10, Object obj) {
            u(g10, ((Boolean) obj).booleanValue());
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ int l(Object obj) {
            return v(((Boolean) obj).booleanValue());
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public Boolean b(z reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            return Boolean.valueOf(reader.h() != 0);
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public Boolean c(y reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            return Boolean.valueOf(reader.i() != 0);
        }

        public void t(C writer, boolean z10) {
            kotlin.jvm.internal.q.g(writer, "writer");
            writer.g(z10 ? 1 : 0);
        }

        public void u(G writer, boolean z10) {
            kotlin.jvm.internal.q.g(writer, "writer");
            writer.p(z10 ? 1 : 0);
        }

        public int v(boolean z10) {
            return 1;
        }
    }

    public static final class b extends com.squareup.wire.m {
        b(EnumC1949e enumC1949e, Pb.c cVar, H h10, C0717h c0717h) {
            super(enumC1949e, cVar, null, h10, c0717h, null, 32, null);
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public C0717h b(z reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            return reader.c();
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public C0717h c(y reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            return reader.d();
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void f(C writer, C0717h value) {
            kotlin.jvm.internal.q.g(writer, "writer");
            kotlin.jvm.internal.q.g(value, "value");
            writer.a(value);
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public void g(G writer, C0717h value) {
            kotlin.jvm.internal.q.g(writer, "writer");
            kotlin.jvm.internal.q.g(value, "value");
            writer.i(value);
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public int l(C0717h value) {
            kotlin.jvm.internal.q.g(value, "value");
            return value.H();
        }
    }

    public static final class c extends com.squareup.wire.m {
        c(EnumC1949e enumC1949e, Pb.c cVar, H h10) {
            super(enumC1949e, cVar, "type.googleapis.com/google.protobuf.Duration", h10, null, null, 48, null);
        }

        private final int w(Duration duration) {
            return (duration.getSeconds() >= 0 || duration.getNano() == 0) ? duration.getNano() : duration.getNano() - Utils.SECOND_IN_NANOS;
        }

        private final long x(Duration duration) {
            return (duration.getSeconds() >= 0 || duration.getNano() == 0) ? duration.getSeconds() : duration.getSeconds() + 1;
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ void f(C c10, Object obj) {
            t(c10, com.squareup.wire.r.a(obj));
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ void g(G g10, Object obj) {
            u(g10, com.squareup.wire.r.a(obj));
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ int l(Object obj) {
            return v(com.squareup.wire.r.a(obj));
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public Duration b(z reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            int iF = reader.f();
            long jLongValue = 0;
            int iIntValue = 0;
            while (true) {
                int iJ = reader.j();
                if (iJ == -1) {
                    reader.i(iF);
                    Duration durationOfSeconds = Duration.ofSeconds(jLongValue, iIntValue);
                    kotlin.jvm.internal.q.f(durationOfSeconds, "ofSeconds(...)");
                    return durationOfSeconds;
                }
                if (iJ == 1) {
                    jLongValue = ((Number) com.squareup.wire.m.f26627u.b(reader)).longValue();
                } else if (iJ != 2) {
                    reader.b(iJ);
                } else {
                    iIntValue = ((Number) com.squareup.wire.m.f26617k.b(reader)).intValue();
                }
            }
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public Duration c(y reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            long jA = reader.a();
            long jLongValue = 0;
            int iIntValue = 0;
            while (true) {
                int iC = reader.c();
                if (iC == -1) {
                    reader.b(jA);
                    Duration durationOfSeconds = Duration.ofSeconds(jLongValue, iIntValue);
                    kotlin.jvm.internal.q.f(durationOfSeconds, "ofSeconds(...)");
                    return durationOfSeconds;
                }
                if (iC == 1) {
                    jLongValue = ((Number) com.squareup.wire.m.f26627u.c(reader)).longValue();
                } else if (iC != 2) {
                    reader.h(iC);
                } else {
                    iIntValue = ((Number) com.squareup.wire.m.f26617k.c(reader)).intValue();
                }
            }
        }

        public void t(C writer, Duration value) {
            kotlin.jvm.internal.q.g(writer, "writer");
            kotlin.jvm.internal.q.g(value, "value");
            long jX = x(value);
            if (jX != 0) {
                com.squareup.wire.m.f26627u.j(writer, 1, Long.valueOf(jX));
            }
            int iW = w(value);
            if (iW != 0) {
                com.squareup.wire.m.f26617k.j(writer, 2, Integer.valueOf(iW));
            }
        }

        public void u(G writer, Duration value) {
            kotlin.jvm.internal.q.g(writer, "writer");
            kotlin.jvm.internal.q.g(value, "value");
            int iW = w(value);
            if (iW != 0) {
                com.squareup.wire.m.f26617k.k(writer, 2, Integer.valueOf(iW));
            }
            long jX = x(value);
            if (jX != 0) {
                com.squareup.wire.m.f26627u.k(writer, 1, Long.valueOf(jX));
            }
        }

        public int v(Duration value) {
            kotlin.jvm.internal.q.g(value, "value");
            long jX = x(value);
            int iM = jX != 0 ? com.squareup.wire.m.f26627u.m(1, Long.valueOf(jX)) : 0;
            int iW = w(value);
            return iW != 0 ? iM + com.squareup.wire.m.f26617k.m(2, Integer.valueOf(iW)) : iM;
        }
    }

    public static final class d extends com.squareup.wire.m {
        d(EnumC1949e enumC1949e, Pb.c cVar, H h10) {
            super(enumC1949e, cVar, "type.googleapis.com/google.protobuf.Empty", h10, null, null, 48, null);
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ Object b(z zVar) {
            r(zVar);
            return p293vb.H.f36859a;
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ Object c(y yVar) {
            s(yVar);
            return p293vb.H.f36859a;
        }

        public void r(z reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            int iF = reader.f();
            while (true) {
                int iJ = reader.j();
                if (iJ == -1) {
                    reader.i(iF);
                    return;
                }
                reader.b(iJ);
            }
        }

        public void s(y reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            long jA = reader.a();
            while (true) {
                int iC = reader.c();
                if (iC == -1) {
                    reader.b(jA);
                    return;
                }
                reader.h(iC);
            }
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void f(C writer, p293vb.H value) {
            kotlin.jvm.internal.q.g(writer, "writer");
            kotlin.jvm.internal.q.g(value, "value");
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public void g(G writer, p293vb.H value) {
            kotlin.jvm.internal.q.g(writer, "writer");
            kotlin.jvm.internal.q.g(value, "value");
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public int l(p293vb.H value) {
            kotlin.jvm.internal.q.g(value, "value");
            return 0;
        }
    }

    public static final class e extends com.squareup.wire.m {
        e(EnumC1949e enumC1949e, Pb.c cVar, H h10) {
            super(enumC1949e, cVar, null, h10, 0, null, 32, null);
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ void f(C c10, Object obj) {
            t(c10, ((Number) obj).intValue());
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ void g(G g10, Object obj) throws EOFException {
            u(g10, ((Number) obj).intValue());
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ int l(Object obj) {
            return v(((Number) obj).intValue());
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public Integer b(z reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            return Integer.valueOf(reader.d());
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public Integer c(y reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            return Integer.valueOf(reader.e());
        }

        public void t(C writer, int i10) {
            kotlin.jvm.internal.q.g(writer, "writer");
            writer.b(i10);
        }

        public void u(G writer, int i10) throws EOFException {
            kotlin.jvm.internal.q.g(writer, "writer");
            writer.j(i10);
        }

        public int v(int i10) {
            return 4;
        }
    }

    public static final class f extends com.squareup.wire.m {
        f(EnumC1949e enumC1949e, Pb.c cVar, H h10) {
            super(enumC1949e, cVar, null, h10, 0L, null, 32, null);
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ void f(C c10, Object obj) {
            t(c10, ((Number) obj).longValue());
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ void g(G g10, Object obj) throws EOFException {
            u(g10, ((Number) obj).longValue());
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ int l(Object obj) {
            return v(((Number) obj).longValue());
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public Long b(z reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            return Long.valueOf(reader.a());
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public Long c(y reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            return Long.valueOf(reader.f());
        }

        public void t(C writer, long j10) {
            kotlin.jvm.internal.q.g(writer, "writer");
            writer.c(j10);
        }

        public void u(G writer, long j10) throws EOFException {
            kotlin.jvm.internal.q.g(writer, "writer");
            writer.k(j10);
        }

        public int v(long j10) {
            return 8;
        }
    }

    public static final class g extends com.squareup.wire.m {
        g(EnumC1949e enumC1949e, Pb.c cVar, H h10) {
            super(enumC1949e, cVar, "type.googleapis.com/google.protobuf.Timestamp", h10, null, null, 48, null);
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ void f(C c10, Object obj) {
            t(c10, v.a(obj));
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ void g(G g10, Object obj) {
            u(g10, v.a(obj));
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ int l(Object obj) {
            return v(v.a(obj));
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public Instant b(z reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            int iF = reader.f();
            long jLongValue = 0;
            int iIntValue = 0;
            while (true) {
                int iJ = reader.j();
                if (iJ == -1) {
                    reader.i(iF);
                    Instant instantOfEpochSecond = Instant.ofEpochSecond(jLongValue, iIntValue);
                    kotlin.jvm.internal.q.f(instantOfEpochSecond, "ofEpochSecond(...)");
                    return instantOfEpochSecond;
                }
                if (iJ == 1) {
                    jLongValue = ((Number) com.squareup.wire.m.f26627u.b(reader)).longValue();
                } else if (iJ != 2) {
                    reader.b(iJ);
                } else {
                    iIntValue = ((Number) com.squareup.wire.m.f26617k.b(reader)).intValue();
                }
            }
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public Instant c(y reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            long jA = reader.a();
            long jLongValue = 0;
            int iIntValue = 0;
            while (true) {
                int iC = reader.c();
                if (iC == -1) {
                    reader.b(jA);
                    Instant instantOfEpochSecond = Instant.ofEpochSecond(jLongValue, iIntValue);
                    kotlin.jvm.internal.q.f(instantOfEpochSecond, "ofEpochSecond(...)");
                    return instantOfEpochSecond;
                }
                if (iC == 1) {
                    jLongValue = ((Number) com.squareup.wire.m.f26627u.c(reader)).longValue();
                } else if (iC != 2) {
                    reader.h(iC);
                } else {
                    iIntValue = ((Number) com.squareup.wire.m.f26617k.c(reader)).intValue();
                }
            }
        }

        public void t(C writer, Instant value) {
            kotlin.jvm.internal.q.g(writer, "writer");
            kotlin.jvm.internal.q.g(value, "value");
            long epochSecond = value.getEpochSecond();
            if (epochSecond != 0) {
                com.squareup.wire.m.f26627u.j(writer, 1, Long.valueOf(epochSecond));
            }
            int nano = value.getNano();
            if (nano != 0) {
                com.squareup.wire.m.f26617k.j(writer, 2, Integer.valueOf(nano));
            }
        }

        public void u(G writer, Instant value) {
            kotlin.jvm.internal.q.g(writer, "writer");
            kotlin.jvm.internal.q.g(value, "value");
            int nano = value.getNano();
            if (nano != 0) {
                com.squareup.wire.m.f26617k.k(writer, 2, Integer.valueOf(nano));
            }
            long epochSecond = value.getEpochSecond();
            if (epochSecond != 0) {
                com.squareup.wire.m.f26627u.k(writer, 1, Long.valueOf(epochSecond));
            }
        }

        public int v(Instant value) {
            kotlin.jvm.internal.q.g(value, "value");
            long epochSecond = value.getEpochSecond();
            int iM = epochSecond != 0 ? com.squareup.wire.m.f26627u.m(1, Long.valueOf(epochSecond)) : 0;
            int nano = value.getNano();
            return nano != 0 ? iM + com.squareup.wire.m.f26617k.m(2, Integer.valueOf(nano)) : iM;
        }
    }

    public static final class h extends com.squareup.wire.m {
        h(EnumC1949e enumC1949e, Pb.c cVar, H h10) {
            super(enumC1949e, cVar, null, h10, 0, null, 32, null);
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ void f(C c10, Object obj) {
            t(c10, ((Number) obj).intValue());
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ void g(G g10, Object obj) throws EOFException {
            u(g10, ((Number) obj).intValue());
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ int l(Object obj) {
            return v(((Number) obj).intValue());
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public Integer b(z reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            return Integer.valueOf(reader.h());
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public Integer c(y reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            return Integer.valueOf(reader.i());
        }

        public void t(C writer, int i10) {
            kotlin.jvm.internal.q.g(writer, "writer");
            writer.d(i10);
        }

        public void u(G writer, int i10) throws EOFException {
            kotlin.jvm.internal.q.g(writer, "writer");
            writer.l(i10);
        }

        public int v(int i10) {
            return C.f26536b.e(i10);
        }
    }

    public static final class i extends com.squareup.wire.m {
        i(EnumC1949e enumC1949e, Pb.c cVar, H h10) {
            super(enumC1949e, cVar, null, h10, 0L, null, 32, null);
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ void f(C c10, Object obj) {
            t(c10, ((Number) obj).longValue());
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ void g(G g10, Object obj) throws EOFException {
            u(g10, ((Number) obj).longValue());
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ int l(Object obj) {
            return v(((Number) obj).longValue());
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public Long b(z reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            return Long.valueOf(reader.k());
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public Long c(y reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            return Long.valueOf(reader.j());
        }

        public void t(C writer, long j10) {
            kotlin.jvm.internal.q.g(writer, "writer");
            writer.h(j10);
        }

        public void u(G writer, long j10) throws EOFException {
            kotlin.jvm.internal.q.g(writer, "writer");
            writer.q(j10);
        }

        public int v(long j10) {
            return C.f26536b.i(j10);
        }
    }

    public static final class j extends com.squareup.wire.m {
        j(EnumC1949e enumC1949e, Pb.c cVar, H h10) {
            super(enumC1949e, cVar, null, h10, 0, null, 32, null);
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ void f(C c10, Object obj) {
            t(c10, ((Number) obj).intValue());
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ void g(G g10, Object obj) {
            u(g10, ((Number) obj).intValue());
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ int l(Object obj) {
            return v(((Number) obj).intValue());
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public Integer b(z reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            return Integer.valueOf(C.f26536b.a(reader.h()));
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public Integer c(y reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            return Integer.valueOf(C.f26536b.a(reader.i()));
        }

        public void t(C writer, int i10) {
            kotlin.jvm.internal.q.g(writer, "writer");
            writer.g(C.f26536b.c(i10));
        }

        public void u(G writer, int i10) {
            kotlin.jvm.internal.q.g(writer, "writer");
            writer.p(C.f26536b.c(i10));
        }

        public int v(int i10) {
            C.a aVar = C.f26536b;
            return aVar.h(aVar.c(i10));
        }
    }

    public static final class k extends com.squareup.wire.m {
        k(EnumC1949e enumC1949e, Pb.c cVar, H h10) {
            super(enumC1949e, cVar, null, h10, 0L, null, 32, null);
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ void f(C c10, Object obj) {
            t(c10, ((Number) obj).longValue());
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ void g(G g10, Object obj) throws EOFException {
            u(g10, ((Number) obj).longValue());
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ int l(Object obj) {
            return v(((Number) obj).longValue());
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public Long b(z reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            return Long.valueOf(C.f26536b.b(reader.k()));
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public Long c(y reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            return Long.valueOf(C.f26536b.b(reader.j()));
        }

        public void t(C writer, long j10) {
            kotlin.jvm.internal.q.g(writer, "writer");
            writer.h(C.f26536b.d(j10));
        }

        public void u(G writer, long j10) throws EOFException {
            kotlin.jvm.internal.q.g(writer, "writer");
            writer.q(C.f26536b.d(j10));
        }

        public int v(long j10) {
            C.a aVar = C.f26536b;
            return aVar.i(aVar.d(j10));
        }
    }

    public static final class l extends com.squareup.wire.m {
        l(EnumC1949e enumC1949e, Pb.c cVar, H h10) {
            super(enumC1949e, cVar, null, h10, "", null, 32, null);
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public String b(z reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            return reader.e();
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public String c(y reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            return reader.g();
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void f(C writer, String value) {
            kotlin.jvm.internal.q.g(writer, "writer");
            kotlin.jvm.internal.q.g(value, "value");
            writer.e(value);
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public void g(G writer, String value) throws EOFException {
            kotlin.jvm.internal.q.g(writer, "writer");
            kotlin.jvm.internal.q.g(value, "value");
            writer.m(value);
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public int l(String value) {
            kotlin.jvm.internal.q.g(value, "value");
            return (int) Z.b(value, 0, 0, 3, null);
        }
    }

    public static final class m extends com.squareup.wire.m {
        m(EnumC1949e enumC1949e, Pb.c cVar, H h10) {
            super(enumC1949e, cVar, "type.googleapis.com/google.protobuf.ListValue", h10, null, null, 48, null);
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public List b(z reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            ArrayList arrayList = new ArrayList();
            int iF = reader.f();
            while (true) {
                int iJ = reader.j();
                if (iJ == -1) {
                    reader.i(iF);
                    return arrayList;
                }
                if (iJ != 1) {
                    reader.l();
                } else {
                    arrayList.add(com.squareup.wire.m.f26603O.b(reader));
                }
            }
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public List c(y reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            ArrayList arrayList = new ArrayList();
            long jA = reader.a();
            while (true) {
                int iC = reader.c();
                if (iC == -1) {
                    reader.b(jA);
                    return arrayList;
                }
                if (iC != 1) {
                    reader.k();
                } else {
                    arrayList.add(com.squareup.wire.m.f26603O.c(reader));
                }
            }
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void f(C writer, List list) {
            kotlin.jvm.internal.q.g(writer, "writer");
            if (list == null) {
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                com.squareup.wire.m.f26603O.j(writer, 1, it.next());
            }
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public void g(G writer, List list) {
            kotlin.jvm.internal.q.g(writer, "writer");
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; -1 < size; size--) {
                com.squareup.wire.m.f26603O.k(writer, 1, list.get(size));
            }
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public int l(List list) {
            int iM = 0;
            if (list == null) {
                return 0;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                iM += com.squareup.wire.m.f26603O.m(1, it.next());
            }
            return iM;
        }
    }

    public static final class n extends com.squareup.wire.m {
        n(EnumC1949e enumC1949e, Pb.c cVar, H h10) {
            super(enumC1949e, cVar, "type.googleapis.com/google.protobuf.Struct", h10, null, null, 48, null);
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public Map b(z reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int iF = reader.f();
            while (true) {
                int iJ = reader.j();
                if (iJ == -1) {
                    reader.i(iF);
                    return linkedHashMap;
                }
                if (iJ != 1) {
                    reader.l();
                } else {
                    int iF2 = reader.f();
                    Object objB = null;
                    Object objB2 = null;
                    while (true) {
                        int iJ2 = reader.j();
                        if (iJ2 == -1) {
                            break;
                        }
                        if (iJ2 == 1) {
                            objB = com.squareup.wire.m.f26598J.b(reader);
                        } else if (iJ2 != 2) {
                            reader.b(iJ2);
                        } else {
                            objB2 = com.squareup.wire.m.f26603O.b(reader);
                        }
                    }
                    reader.i(iF2);
                    if (objB != null) {
                        linkedHashMap.put(objB, objB2);
                    }
                }
            }
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public Map c(y reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            long jA = reader.a();
            while (true) {
                int iC = reader.c();
                if (iC == -1) {
                    reader.b(jA);
                    return linkedHashMap;
                }
                if (iC != 1) {
                    reader.k();
                } else {
                    long jA2 = reader.a();
                    Object objC = null;
                    Object objC2 = null;
                    while (true) {
                        int iC2 = reader.c();
                        if (iC2 == -1) {
                            break;
                        }
                        if (iC2 == 1) {
                            objC = com.squareup.wire.m.f26598J.c(reader);
                        } else if (iC2 != 2) {
                            reader.h(iC2);
                        } else {
                            objC2 = com.squareup.wire.m.f26603O.c(reader);
                        }
                    }
                    reader.b(jA2);
                    if (objC != null) {
                        linkedHashMap.put(objC, objC2);
                    }
                }
            }
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void f(C writer, Map map) {
            kotlin.jvm.internal.q.g(writer, "writer");
            if (map == null) {
                return;
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                com.squareup.wire.m mVar = com.squareup.wire.m.f26598J;
                int iM = mVar.m(1, str);
                com.squareup.wire.m mVar2 = com.squareup.wire.m.f26603O;
                int iM2 = iM + mVar2.m(2, value);
                writer.f(1, EnumC1949e.LENGTH_DELIMITED);
                writer.g(iM2);
                mVar.j(writer, 1, str);
                mVar2.j(writer, 2, value);
            }
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public void g(G writer, Map map) {
            kotlin.jvm.internal.q.g(writer, "writer");
            if (map == null) {
                return;
            }
            Map.Entry[] entryArr = (Map.Entry[]) map.entrySet().toArray(new Map.Entry[0]);
            AbstractC2392i.a0(entryArr);
            for (Map.Entry entry : entryArr) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                int iF = writer.f();
                com.squareup.wire.m.f26603O.k(writer, 2, value);
                com.squareup.wire.m.f26598J.k(writer, 1, str);
                writer.p(writer.f() - iF);
                writer.n(1, EnumC1949e.LENGTH_DELIMITED);
            }
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public int l(Map map) {
            int iG = 0;
            if (map == null) {
                return 0;
            }
            for (Map.Entry entry : map.entrySet()) {
                int iM = com.squareup.wire.m.f26598J.m(1, (String) entry.getKey()) + com.squareup.wire.m.f26603O.m(2, entry.getValue());
                C.a aVar = C.f26536b;
                iG += aVar.g(1) + aVar.h(iM) + iM;
            }
            return iG;
        }
    }

    public static final class o extends com.squareup.wire.m {
        o(EnumC1949e enumC1949e, Pb.c cVar, H h10) {
            super(enumC1949e, cVar, "type.googleapis.com/google.protobuf.NullValue", h10, null, null, 48, null);
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public Void b(z reader) throws IOException {
            kotlin.jvm.internal.q.g(reader, "reader");
            int iH = reader.h();
            if (iH == 0) {
                return null;
            }
            throw new IOException("expected 0 but was " + iH);
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public Void c(y reader) throws IOException {
            kotlin.jvm.internal.q.g(reader, "reader");
            int i10 = reader.i();
            if (i10 == 0) {
                return null;
            }
            throw new IOException("expected 0 but was " + i10);
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void f(C writer, Void r10) {
            kotlin.jvm.internal.q.g(writer, "writer");
            writer.g(0);
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public void g(G writer, Void r10) {
            kotlin.jvm.internal.q.g(writer, "writer");
            writer.p(0);
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public void j(C writer, int i10, Void r10) {
            kotlin.jvm.internal.q.g(writer, "writer");
            writer.f(i10, n());
            f(writer, r10);
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public void k(G writer, int i10, Void r10) {
            kotlin.jvm.internal.q.g(writer, "writer");
            g(writer, r10);
            writer.n(i10, n());
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public int l(Void r10) {
            return C.f26536b.h(0);
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public int m(int i10, Void r10) {
            int iL = l(r10);
            C.a aVar = C.f26536b;
            return aVar.g(i10) + aVar.h(iL);
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.p$p, reason: collision with other inner class name */
    public static final class C0510p extends com.squareup.wire.m {
        C0510p(EnumC1949e enumC1949e, Pb.c cVar, H h10) {
            super(enumC1949e, cVar, "type.googleapis.com/google.protobuf.Value", h10, null, null, 48, null);
        }

        @Override // com.squareup.wire.m
        public Object b(z reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            int iF = reader.f();
            Object objB = null;
            while (true) {
                int iJ = reader.j();
                if (iJ == -1) {
                    reader.i(iF);
                    return objB;
                }
                switch (iJ) {
                    case 1:
                        objB = com.squareup.wire.m.f26602N.b(reader);
                        break;
                    case 2:
                        objB = com.squareup.wire.m.f26595G.b(reader);
                        break;
                    case 3:
                        objB = com.squareup.wire.m.f26598J.b(reader);
                        break;
                    case 4:
                        objB = com.squareup.wire.m.f26616j.b(reader);
                        break;
                    case 5:
                        objB = com.squareup.wire.m.f26600L.b(reader);
                        break;
                    case 6:
                        objB = com.squareup.wire.m.f26601M.b(reader);
                        break;
                    default:
                        reader.l();
                        break;
                }
            }
        }

        @Override // com.squareup.wire.m
        public Object c(y reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            long jA = reader.a();
            Object objC = null;
            while (true) {
                int iC = reader.c();
                if (iC == -1) {
                    reader.b(jA);
                    return objC;
                }
                switch (iC) {
                    case 1:
                        objC = com.squareup.wire.m.f26602N.c(reader);
                        break;
                    case 2:
                        objC = com.squareup.wire.m.f26595G.c(reader);
                        break;
                    case 3:
                        objC = com.squareup.wire.m.f26598J.c(reader);
                        break;
                    case 4:
                        objC = com.squareup.wire.m.f26616j.c(reader);
                        break;
                    case 5:
                        objC = com.squareup.wire.m.f26600L.c(reader);
                        break;
                    case 6:
                        objC = com.squareup.wire.m.f26601M.c(reader);
                        break;
                    default:
                        reader.k();
                        break;
                }
            }
        }

        @Override // com.squareup.wire.m
        public void f(C writer, Object obj) {
            kotlin.jvm.internal.q.g(writer, "writer");
            if (obj == null) {
                com.squareup.wire.m.f26602N.j(writer, 1, obj);
                return;
            }
            if (obj instanceof Number) {
                com.squareup.wire.m.f26595G.j(writer, 2, Double.valueOf(((Number) obj).doubleValue()));
                return;
            }
            if (obj instanceof String) {
                com.squareup.wire.m.f26598J.j(writer, 3, obj);
                return;
            }
            if (obj instanceof Boolean) {
                com.squareup.wire.m.f26616j.j(writer, 4, obj);
                return;
            }
            if (obj instanceof Map) {
                com.squareup.wire.m mVar = com.squareup.wire.m.f26600L;
                kotlin.jvm.internal.q.e(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
                mVar.j(writer, 5, (Map) obj);
            } else {
                if (obj instanceof List) {
                    com.squareup.wire.m.f26601M.j(writer, 6, obj);
                    return;
                }
                throw new IllegalArgumentException("unexpected struct value: " + obj);
            }
        }

        @Override // com.squareup.wire.m
        public void g(G writer, Object obj) {
            kotlin.jvm.internal.q.g(writer, "writer");
            if (obj == null) {
                com.squareup.wire.m.f26602N.k(writer, 1, obj);
                return;
            }
            if (obj instanceof Number) {
                com.squareup.wire.m.f26595G.k(writer, 2, Double.valueOf(((Number) obj).doubleValue()));
                return;
            }
            if (obj instanceof String) {
                com.squareup.wire.m.f26598J.k(writer, 3, obj);
                return;
            }
            if (obj instanceof Boolean) {
                com.squareup.wire.m.f26616j.k(writer, 4, obj);
                return;
            }
            if (obj instanceof Map) {
                com.squareup.wire.m mVar = com.squareup.wire.m.f26600L;
                kotlin.jvm.internal.q.e(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
                mVar.k(writer, 5, (Map) obj);
            } else {
                if (obj instanceof List) {
                    com.squareup.wire.m.f26601M.k(writer, 6, obj);
                    return;
                }
                throw new IllegalArgumentException("unexpected struct value: " + obj);
            }
        }

        @Override // com.squareup.wire.m
        public void j(C writer, int i10, Object obj) {
            kotlin.jvm.internal.q.g(writer, "writer");
            if (obj != null) {
                super.j(writer, i10, obj);
                return;
            }
            writer.f(i10, n());
            writer.g(l(obj));
            f(writer, obj);
        }

        @Override // com.squareup.wire.m
        public void k(G writer, int i10, Object obj) {
            kotlin.jvm.internal.q.g(writer, "writer");
            if (obj != null) {
                super.k(writer, i10, obj);
                return;
            }
            int iF = writer.f();
            g(writer, obj);
            writer.p(writer.f() - iF);
            writer.n(i10, n());
        }

        @Override // com.squareup.wire.m
        public int l(Object obj) {
            if (obj == null) {
                return com.squareup.wire.m.f26602N.m(1, obj);
            }
            if (obj instanceof Number) {
                return com.squareup.wire.m.f26595G.m(2, Double.valueOf(((Number) obj).doubleValue()));
            }
            if (obj instanceof String) {
                return com.squareup.wire.m.f26598J.m(3, obj);
            }
            if (obj instanceof Boolean) {
                return com.squareup.wire.m.f26616j.m(4, obj);
            }
            if (obj instanceof Map) {
                com.squareup.wire.m mVar = com.squareup.wire.m.f26600L;
                kotlin.jvm.internal.q.e(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
                return mVar.m(5, (Map) obj);
            }
            if (obj instanceof List) {
                return com.squareup.wire.m.f26601M.m(6, obj);
            }
            throw new IllegalArgumentException("unexpected struct value: " + obj);
        }

        @Override // com.squareup.wire.m
        public int m(int i10, Object obj) {
            if (obj != null) {
                return super.m(i10, obj);
            }
            int iL = l(obj);
            C.a aVar = C.f26536b;
            return aVar.g(i10) + aVar.h(iL) + iL;
        }
    }

    public static final class q extends com.squareup.wire.m {
        q(EnumC1949e enumC1949e, Pb.c cVar, H h10) {
            super(enumC1949e, cVar, null, h10, 0, null, 32, null);
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ void f(C c10, Object obj) {
            t(c10, ((Number) obj).intValue());
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ void g(G g10, Object obj) {
            u(g10, ((Number) obj).intValue());
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ int l(Object obj) {
            return v(((Number) obj).intValue());
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public Integer b(z reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            return Integer.valueOf(reader.h());
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public Integer c(y reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            return Integer.valueOf(reader.i());
        }

        public void t(C writer, int i10) {
            kotlin.jvm.internal.q.g(writer, "writer");
            writer.g(i10);
        }

        public void u(G writer, int i10) {
            kotlin.jvm.internal.q.g(writer, "writer");
            writer.p(i10);
        }

        public int v(int i10) {
            return C.f26536b.h(i10);
        }
    }

    public static final class r extends com.squareup.wire.m {
        r(EnumC1949e enumC1949e, Pb.c cVar, H h10) {
            super(enumC1949e, cVar, null, h10, 0L, null, 32, null);
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ void f(C c10, Object obj) {
            t(c10, ((Number) obj).longValue());
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ void g(G g10, Object obj) throws EOFException {
            u(g10, ((Number) obj).longValue());
        }

        @Override // com.squareup.wire.m
        public /* bridge */ /* synthetic */ int l(Object obj) {
            return v(((Number) obj).longValue());
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public Long b(z reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            return Long.valueOf(reader.k());
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public Long c(y reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            return Long.valueOf(reader.j());
        }

        public void t(C writer, long j10) {
            kotlin.jvm.internal.q.g(writer, "writer");
            writer.h(j10);
        }

        public void u(G writer, long j10) throws EOFException {
            kotlin.jvm.internal.q.g(writer, "writer");
            writer.q(j10);
        }

        public int v(long j10) {
            return C.f26536b.i(j10);
        }
    }

    public static final class s extends com.squareup.wire.m {

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        final /* synthetic */ com.squareup.wire.m f26642a0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(String str, com.squareup.wire.m mVar, EnumC1949e enumC1949e, Pb.c cVar, H h10, Object obj) {
            super(enumC1949e, cVar, str, h10, obj, null, 32, null);
            this.f26642a0 = mVar;
        }

        @Override // com.squareup.wire.m
        public Object b(z reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            Object objO = this.f26642a0.o();
            com.squareup.wire.m mVar = this.f26642a0;
            int iF = reader.f();
            while (true) {
                int iJ = reader.j();
                if (iJ == -1) {
                    reader.i(iF);
                    return objO;
                }
                if (iJ == 1) {
                    objO = mVar.b(reader);
                } else {
                    reader.b(iJ);
                }
            }
        }

        @Override // com.squareup.wire.m
        public Object c(y reader) {
            kotlin.jvm.internal.q.g(reader, "reader");
            Object objO = this.f26642a0.o();
            com.squareup.wire.m mVar = this.f26642a0;
            long jA = reader.a();
            while (true) {
                int iC = reader.c();
                if (iC == -1) {
                    reader.b(jA);
                    return objO;
                }
                if (iC == 1) {
                    objO = mVar.c(reader);
                } else {
                    reader.h(iC);
                }
            }
        }

        @Override // com.squareup.wire.m
        public void f(C writer, Object obj) {
            kotlin.jvm.internal.q.g(writer, "writer");
            if (obj == null || kotlin.jvm.internal.q.b(obj, this.f26642a0.o())) {
                return;
            }
            this.f26642a0.j(writer, 1, obj);
        }

        @Override // com.squareup.wire.m
        public void g(G writer, Object obj) {
            kotlin.jvm.internal.q.g(writer, "writer");
            if (obj == null || kotlin.jvm.internal.q.b(obj, this.f26642a0.o())) {
                return;
            }
            this.f26642a0.k(writer, 1, obj);
        }

        @Override // com.squareup.wire.m
        public int l(Object obj) {
            if (obj == null || kotlin.jvm.internal.q.b(obj, this.f26642a0.o())) {
                return 0;
            }
            return this.f26642a0.m(1, obj);
        }
    }

    public static final com.squareup.wire.m a() {
        return new a(EnumC1949e.VARINT, K.b(Boolean.TYPE), H.PROTO_2);
    }

    public static final com.squareup.wire.m b() {
        return new b(EnumC1949e.LENGTH_DELIMITED, K.b(C0717h.class), H.PROTO_2, C0717h.f1453e);
    }

    public static final C1947c c() {
        return new C1947c();
    }

    public static final com.squareup.wire.m d() {
        return new c(EnumC1949e.LENGTH_DELIMITED, K.b(com.squareup.wire.o.a()), H.PROTO_3);
    }

    public static final com.squareup.wire.m e() {
        return new d(EnumC1949e.LENGTH_DELIMITED, K.b(p293vb.H.class), H.PROTO_3);
    }

    public static final com.squareup.wire.m f() {
        return new e(EnumC1949e.FIXED32, K.b(Integer.TYPE), H.PROTO_2);
    }

    public static final com.squareup.wire.m g() {
        return new f(EnumC1949e.FIXED64, K.b(Long.TYPE), H.PROTO_2);
    }

    public static final C1951g h() {
        return new C1951g();
    }

    public static final com.squareup.wire.m i() {
        return new g(EnumC1949e.LENGTH_DELIMITED, K.b(com.squareup.wire.n.a()), H.PROTO_3);
    }

    public static final com.squareup.wire.m j() {
        return new h(EnumC1949e.VARINT, K.b(Integer.TYPE), H.PROTO_2);
    }

    public static final com.squareup.wire.m k() {
        return new i(EnumC1949e.VARINT, K.b(Long.TYPE), H.PROTO_2);
    }

    public static final com.squareup.wire.m l() {
        return f();
    }

    public static final com.squareup.wire.m m() {
        return g();
    }

    public static final com.squareup.wire.m n() {
        return new j(EnumC1949e.VARINT, K.b(Integer.TYPE), H.PROTO_2);
    }

    public static final com.squareup.wire.m o() {
        return new k(EnumC1949e.VARINT, K.b(Long.TYPE), H.PROTO_2);
    }

    public static final com.squareup.wire.m p() {
        return new l(EnumC1949e.LENGTH_DELIMITED, K.b(String.class), H.PROTO_2);
    }

    public static final com.squareup.wire.m q() {
        return new m(EnumC1949e.LENGTH_DELIMITED, K.b(Map.class), H.PROTO_3);
    }

    public static final com.squareup.wire.m r() {
        return new n(EnumC1949e.LENGTH_DELIMITED, K.b(Map.class), H.PROTO_3);
    }

    public static final com.squareup.wire.m s() {
        return new o(EnumC1949e.VARINT, K.b(Void.class), H.PROTO_3);
    }

    public static final com.squareup.wire.m t() {
        return new C0510p(EnumC1949e.LENGTH_DELIMITED, K.b(Object.class), H.PROTO_3);
    }

    public static final com.squareup.wire.m u() {
        return new q(EnumC1949e.VARINT, K.b(Integer.TYPE), H.PROTO_2);
    }

    public static final com.squareup.wire.m v() {
        return new r(EnumC1949e.VARINT, K.b(Long.TYPE), H.PROTO_2);
    }

    public static final com.squareup.wire.m w(com.squareup.wire.m delegate, String typeUrl) {
        kotlin.jvm.internal.q.g(delegate, "delegate");
        kotlin.jvm.internal.q.g(typeUrl, "typeUrl");
        return new s(typeUrl, delegate, EnumC1949e.LENGTH_DELIMITED, delegate.q(), H.PROTO_3, delegate.o());
    }
}
