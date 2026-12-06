package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.AbstractC1203g;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.InterfaceC1211o;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements M1.a {

    static class a extends f.c {
        protected a(Context context) {
            super(new b(context));
            b(1);
        }
    }

    static class b implements f.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f13532a;

        class a extends f.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ f.h f13533a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ThreadPoolExecutor f13534b;

            a(f.h hVar, ThreadPoolExecutor threadPoolExecutor) {
                this.f13533a = hVar;
                this.f13534b = threadPoolExecutor;
            }

            @Override // androidx.emoji2.text.f.h
            public void a(Throwable th) {
                try {
                    this.f13533a.a(th);
                } finally {
                    this.f13534b.shutdown();
                }
            }

            @Override // androidx.emoji2.text.f.h
            public void b(n nVar) {
                try {
                    this.f13533a.b(nVar);
                } finally {
                    this.f13534b.shutdown();
                }
            }
        }

        b(Context context) {
            this.f13532a = context.getApplicationContext();
        }

        @Override // androidx.emoji2.text.f.g
        public void a(final f.h hVar) {
            final ThreadPoolExecutor threadPoolExecutorB = androidx.emoji2.text.c.b("EmojiCompatInitializer");
            threadPoolExecutorB.execute(new Runnable() { // from class: androidx.emoji2.text.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f13572a.c(hVar, threadPoolExecutorB);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void c(f.h hVar, ThreadPoolExecutor threadPoolExecutor) {
            try {
                k kVarA = d.a(this.f13532a);
                if (kVarA == null) {
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                }
                kVarA.c(threadPoolExecutor);
                kVarA.a().a(new a(hVar, threadPoolExecutor));
            } catch (Throwable th) {
                hVar.a(th);
                threadPoolExecutor.shutdown();
            }
        }
    }

    static class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                I.l.a("EmojiCompat.EmojiCompatInitializer.run");
                if (f.h()) {
                    f.b().k();
                }
            } finally {
                I.l.b();
            }
        }
    }

    @Override // M1.a
    public List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // M1.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Boolean b(Context context) {
        f.g(new a(context));
        d(context);
        return Boolean.TRUE;
    }

    void d(Context context) {
        final AbstractC1203g lifecycle = ((InterfaceC1211o) androidx.startup.a.e(context).f(ProcessLifecycleInitializer.class)).getLifecycle();
        lifecycle.a(new DefaultLifecycleObserver() { // from class: androidx.emoji2.text.EmojiCompatInitializer.1
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onResume(InterfaceC1211o interfaceC1211o) {
                EmojiCompatInitializer.this.e();
                lifecycle.d(this);
            }
        });
    }

    void e() {
        androidx.emoji2.text.c.c().postDelayed(new c(), 500L);
    }
}
