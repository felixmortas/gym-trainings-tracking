package Sa;

import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Map;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import nc.D;
import nc.v;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements v {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f7289f = Logger.getLogger(o.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Za.f f7290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function f7291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Predicate f7292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f7293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Supplier f7294e;

    interface a {
        void a(long j10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public o(Za.f fVar, Function function) {
        Predicate predicateG = fVar.g() == null ? new Predicate() { // from class: Sa.k
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return o.c((IOException) obj);
            }
        } : fVar.g();
        final TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        Objects.requireNonNull(timeUnit);
        this(fVar, function, predicateG, new a() { // from class: Sa.l
            @Override // Sa.o.a
            public final void a(long j10) throws InterruptedException {
                timeUnit.sleep(j10);
            }
        }, new Supplier() { // from class: Sa.m
            @Override // java.util.function.Supplier
            public final Object get() {
                return Double.valueOf(ThreadLocalRandom.current().nextDouble(0.8d, 1.2d));
            }
        });
    }

    public static /* synthetic */ String b(Map.Entry entry) {
        return ((String) entry.getKey()) + com.amazon.a.a.o.b.f.f17905b + W4.c.a(com.amazon.a.a.o.b.f.f17904a, (Iterable) entry.getValue());
    }

    static boolean c(IOException iOException) {
        return (iOException instanceof SocketTimeoutException) || (iOException instanceof ConnectException) || (iOException instanceof UnknownHostException) || (iOException instanceof SocketException);
    }

    private static String d(D d10) {
        StringJoiner stringJoiner = new StringJoiner(com.amazon.a.a.o.b.f.f17904a, "Response{", "}");
        stringJoiner.add("code=" + d10.j());
        stringJoiner.add("headers=" + ((String) d10.X().h().entrySet().stream().map(new Function() { // from class: Sa.n
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return o.b((Map.Entry) obj);
            }
        }).collect(Collectors.joining(com.amazon.a.a.o.b.f.f17904a, "[", "]"))));
        return stringJoiner.toString();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x005a A[Catch: IOException -> 0x009c, TryCatch #0 {IOException -> 0x009c, blocks: (B:10:0x0050, B:12:0x005a, B:14:0x0070, B:18:0x0085, B:23:0x00a1, B:24:0x00a8), top: B:40:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x0070 A[Catch: IOException -> 0x009c, TryCatch #0 {IOException -> 0x009c, blocks: (B:10:0x0050, B:12:0x005a, B:14:0x0070, B:18:0x0085, B:23:0x00a1, B:24:0x00a8), top: B:40:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0082  */
    /* JADX WARN: Code duplicated, block: B:17:0x0084  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a1 A[Catch: IOException -> 0x009c, TryCatch #0 {IOException -> 0x009c, blocks: (B:10:0x0050, B:12:0x005a, B:14:0x0070, B:18:0x0085, B:23:0x00a1, B:24:0x00a8), top: B:40:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a0 A[SYNTHETIC] */
    @Override // nc.v
    public D intercept(v.a aVar) throws IOException {
        boolean zEquals;
        Logger logger;
        Level level;
        String str;
        long nanos = this.f7290a.d().toNanos();
        int i10 = 0;
        D dA = null;
        IOException iOException = null;
        do {
            if (i10 > 0) {
                double dMin = Math.min(nanos, this.f7290a.f().toNanos());
                long jDoubleValue = (long) (((Double) this.f7294e.get()).doubleValue() * dMin);
                nanos = (long) (dMin * this.f7290a.b());
                try {
                    this.f7293d.a(jDoubleValue);
                    if (dA != null) {
                        dA.close();
                    }
                    iOException = null;
                    try {
                        dA = aVar.a(aVar.i());
                        if (dA != null) {
                            throw new NullPointerException("response cannot be null.");
                        }
                        zEquals = Boolean.TRUE.equals(this.f7291b.apply(dA));
                        logger = f7289f;
                        level = Level.FINER;
                        if (logger.isLoggable(level)) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Attempt ");
                            sb2.append(i10);
                            sb2.append(" returned ");
                            if (zEquals) {
                                str = "retryable";
                            } else {
                                str = "non-retryable";
                            }
                            sb2.append(str);
                            sb2.append(" response: ");
                            sb2.append(d(dA));
                            logger.log(level, sb2.toString());
                        }
                        if (!zEquals) {
                            return dA;
                        }
                    } catch (IOException e10) {
                        boolean zTest = this.f7292c.test(e10);
                        Logger logger2 = f7289f;
                        Level level2 = Level.FINER;
                        if (logger2.isLoggable(level2)) {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("Attempt ");
                            sb3.append(i10);
                            sb3.append(" failed with ");
                            sb3.append(zTest ? "retryable" : "non-retryable");
                            sb3.append(" exception");
                            logger2.log(level2, sb3.toString(), (Throwable) e10);
                        }
                        if (!zTest) {
                            throw e10;
                        }
                        iOException = e10;
                        dA = null;
                    }
                    i10++;
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            } else {
                dA = aVar.a(aVar.i());
                if (dA != null) {
                    throw new NullPointerException("response cannot be null.");
                }
                zEquals = Boolean.TRUE.equals(this.f7291b.apply(dA));
                logger = f7289f;
                level = Level.FINER;
                if (logger.isLoggable(level)) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Attempt ");
                    sb4.append(i10);
                    sb4.append(" returned ");
                    if (zEquals) {
                        str = "retryable";
                    } else {
                        str = "non-retryable";
                    }
                    sb4.append(str);
                    sb4.append(" response: ");
                    sb4.append(d(dA));
                    logger.log(level, sb4.toString());
                }
                if (!zEquals) {
                    return dA;
                }
                i10++;
            }
            if (dA != null) {
                return dA;
            }
            throw iOException;
        } while (i10 < this.f7290a.e());
        if (dA != null) {
            return dA;
        }
        throw iOException;
    }

    o(Za.f fVar, Function function, Predicate predicate, a aVar, Supplier supplier) {
        this.f7290a = fVar;
        this.f7291b = function;
        this.f7292c = predicate;
        this.f7293d = aVar;
        this.f7294e = supplier;
    }
}
