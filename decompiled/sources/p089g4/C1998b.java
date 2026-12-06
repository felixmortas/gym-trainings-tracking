package p089g4;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: renamed from: g4.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1998b implements InterfaceC2012p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f28435f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f28436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f28437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f28438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f28439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ScheduledExecutorService f28440e;

    /* JADX INFO: renamed from: g4.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1998b(int i10) {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(2, new A(10, "FrescoIoBoundExecutor", true));
        q.f(executorServiceNewFixedThreadPool, "newFixedThreadPool(...)");
        this.f28436a = executorServiceNewFixedThreadPool;
        ExecutorService executorServiceNewFixedThreadPool2 = Executors.newFixedThreadPool(i10, new A(10, "FrescoDecodeExecutor", true));
        q.f(executorServiceNewFixedThreadPool2, "newFixedThreadPool(...)");
        this.f28437b = executorServiceNewFixedThreadPool2;
        ExecutorService executorServiceNewFixedThreadPool3 = Executors.newFixedThreadPool(i10, new A(10, "FrescoBackgroundExecutor", true));
        q.f(executorServiceNewFixedThreadPool3, "newFixedThreadPool(...)");
        this.f28438c = executorServiceNewFixedThreadPool3;
        ExecutorService executorServiceNewFixedThreadPool4 = Executors.newFixedThreadPool(1, new A(10, "FrescoLightWeightBackgroundExecutor", true));
        q.f(executorServiceNewFixedThreadPool4, "newFixedThreadPool(...)");
        this.f28439d = executorServiceNewFixedThreadPool4;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(i10, new A(10, "FrescoBackgroundExecutor", true));
        q.f(scheduledExecutorServiceNewScheduledThreadPool, "newScheduledThreadPool(...)");
        this.f28440e = scheduledExecutorServiceNewScheduledThreadPool;
    }

    @Override // p089g4.InterfaceC2012p
    public Executor a() {
        return this.f28439d;
    }

    @Override // p089g4.InterfaceC2012p
    public Executor b() {
        return this.f28436a;
    }

    @Override // p089g4.InterfaceC2012p
    public ScheduledExecutorService c() {
        return this.f28440e;
    }

    @Override // p089g4.InterfaceC2012p
    public Executor d() {
        return this.f28437b;
    }

    @Override // p089g4.InterfaceC2012p
    public Executor e() {
        return this.f28438c;
    }

    @Override // p089g4.InterfaceC2012p
    public Executor f() {
        return this.f28436a;
    }

    @Override // p089g4.InterfaceC2012p
    public Executor g() {
        return this.f28436a;
    }
}
