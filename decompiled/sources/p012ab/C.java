package p012ab;

import Ya.b;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class C {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final TimeUnit f10349h = TimeUnit.MINUTES;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Logger f10350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f10351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f10352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v f10353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f10354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final double f10355f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final TimeUnit f10356g;

    public C(Logger logger) {
        this(logger, b.a());
    }

    private void a(Level level, String str, Throwable th) {
        if (th != null) {
            this.f10350a.log(level, str, th);
        } else {
            this.f10350a.log(level, str);
        }
    }

    public boolean b(Level level) {
        return this.f10350a.isLoggable(level);
    }

    public void c(Level level, String str) {
        d(level, str, null);
    }

    public void d(Level level, String str, Throwable th) {
        if (b(level)) {
            if (this.f10351b.get()) {
                if (this.f10353d.a(1.0d)) {
                    a(level, str, th);
                }
            } else {
                if (this.f10352c.a(1.0d)) {
                    a(level, str, th);
                    return;
                }
                if (this.f10351b.compareAndSet(false, true)) {
                    this.f10353d.a(this.f10355f);
                    String string = this.f10356g.toString();
                    Locale locale = Locale.ROOT;
                    String lowerCase = string.toLowerCase(locale);
                    this.f10350a.log(level, String.format(locale, "Too many log messages detected. Will only log %.0f time(s) per %s from now on.", Double.valueOf(this.f10355f), lowerCase.substring(0, lowerCase.length() - 1)));
                    a(level, str, th);
                }
            }
        }
    }

    C(Logger logger, b bVar) {
        this(logger, bVar, 5.0d, 1.0d, f10349h);
    }

    C(Logger logger, b bVar, double d10, double d11, TimeUnit timeUnit) {
        this.f10351b = new AtomicBoolean(false);
        this.f10350a = logger;
        this.f10354e = d10;
        this.f10355f = d11;
        this.f10356g = timeUnit;
        this.f10352c = new v(d10 / timeUnit.toSeconds(1L), d10, bVar);
        this.f10353d = new v(d11 / timeUnit.toSeconds(1L), d11, bVar);
    }
}
