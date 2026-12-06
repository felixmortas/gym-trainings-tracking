package W9;

import java.lang.reflect.InvocationTargetException;
import java.util.logging.Level;
import java.util.logging.Logger;
import p053da.g;
import p081fa.t;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f9076a = Logger.getLogger(b.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f9077b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile a f9078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Throwable f9079d;

    static class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f9080a;

        a(c cVar) {
            this.f9080a = cVar;
        }

        @Override // W9.c
        public t b() {
            return this.f9080a.b();
        }
    }

    public static c a() {
        a aVar = f9078c;
        if (aVar != null) {
            return aVar;
        }
        synchronized (f9077b) {
            try {
                a aVar2 = f9078c;
                if (aVar2 != null) {
                    return aVar2;
                }
                c cVarC = c();
                if (cVarC != null) {
                    return cVarC;
                }
                d(c.a());
                return c.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static t b() {
        return a().b();
    }

    private static c c() {
        try {
            Class<?> cls = Class.forName("io.opentelemetry.sdk.autoconfigure.AutoConfiguredOpenTelemetrySdk");
            if (!Boolean.parseBoolean(g.d("otel.java.global-autoconfigure.enabled", "false"))) {
                f9076a.log(Level.INFO, "AutoConfiguredOpenTelemetrySdk found on classpath but automatic configuration is disabled. To enable, run your JVM with -Dotel.java.global-autoconfigure.enabled=true");
                return null;
            }
            try {
                return new a((c) cls.getMethod("getOpenTelemetrySdk", new Class[0]).invoke(cls.getMethod("initialize", new Class[0]).invoke(null, new Object[0]), new Object[0]));
            } catch (IllegalAccessException | NoSuchMethodException e10) {
                throw new IllegalStateException("AutoConfiguredOpenTelemetrySdk detected on classpath but could not invoke initialize method. This is a bug in OpenTelemetry.", e10);
            } catch (InvocationTargetException e11) {
                f9076a.log(Level.SEVERE, "Error automatically configuring OpenTelemetry SDK. OpenTelemetry will not be enabled.", e11.getTargetException());
                return null;
            }
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static void d(c cVar) {
        synchronized (f9077b) {
            try {
                if (f9078c != null) {
                    throw new IllegalStateException("GlobalOpenTelemetry.set has already been called. GlobalOpenTelemetry.set must be called only once before any calls to GlobalOpenTelemetry.get. If you are using the OpenTelemetrySdk, use OpenTelemetrySdkBuilder.buildAndRegisterGlobal instead. Previous invocation set to cause of this exception.", f9079d);
                }
                f9078c = new a(cVar);
                f9079d = new Throwable();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
