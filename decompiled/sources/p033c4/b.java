package p033c4;

import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.q;
import p061e4.n;
import p089g4.InterfaceC2012p;
import p259t3.d;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f17175a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f17176b;

    private b() {
    }

    public static final a a(p047d4.b bVar, InterfaceC2012p interfaceC2012p, n nVar, boolean z10, boolean z11, int i10, int i11, ExecutorService executorService) {
        if (f17176b) {
            return null;
        }
        try {
            Class<?> cls = Class.forName("com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl");
            Class cls2 = Boolean.TYPE;
            Class cls3 = Integer.TYPE;
            Object objNewInstance = cls.getConstructor(p047d4.b.class, InterfaceC2012p.class, n.class, cls2, cls2, cls3, cls3, d.class).newInstance(bVar, interfaceC2012p, nVar, Boolean.valueOf(z10), Boolean.valueOf(z11), Integer.valueOf(i10), Integer.valueOf(i11), executorService);
            q.e(objNewInstance, "null cannot be cast to non-null type com.facebook.imagepipeline.animated.factory.AnimatedFactory");
            android.support.v4.media.session.b.a(objNewInstance);
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
