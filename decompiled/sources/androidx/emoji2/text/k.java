package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public class k extends f.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final a f13597j = new a();

    public static class a {
        public Typeface a(Context context, J.k.b bVar) {
            return J.k.a(context, null, new J.k.b[]{bVar});
        }

        public J.k.a b(Context context, J.e eVar) {
            return J.k.b(context, null, eVar);
        }

        public void c(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b implements f.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f13598a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final J.e f13599b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final a f13600c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Object f13601d = new Object();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Handler f13602e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Executor f13603f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ThreadPoolExecutor f13604g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        f.h f13605h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private ContentObserver f13606i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Runnable f13607j;

        b(Context context, J.e eVar, a aVar) {
            L.g.h(context, "Context cannot be null");
            L.g.h(eVar, "FontRequest cannot be null");
            this.f13598a = context.getApplicationContext();
            this.f13599b = eVar;
            this.f13600c = aVar;
        }

        private void b() {
            synchronized (this.f13601d) {
                try {
                    this.f13605h = null;
                    ContentObserver contentObserver = this.f13606i;
                    if (contentObserver != null) {
                        this.f13600c.c(this.f13598a, contentObserver);
                        this.f13606i = null;
                    }
                    Handler handler = this.f13602e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f13607j);
                    }
                    this.f13602e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f13604g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f13603f = null;
                    this.f13604g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private J.k.b e() {
            try {
                J.k.a aVarB = this.f13600c.b(this.f13598a, this.f13599b);
                if (aVarB.e() == 0) {
                    J.k.b[] bVarArrC = aVarB.c();
                    if (bVarArrC == null || bVarArrC.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return bVarArrC[0];
                }
                throw new RuntimeException("fetchFonts failed (" + aVarB.e() + ")");
            } catch (PackageManager.NameNotFoundException e10) {
                throw new RuntimeException("provider not found", e10);
            }
        }

        @Override // androidx.emoji2.text.f.g
        public void a(f.h hVar) {
            L.g.h(hVar, "LoaderCallback cannot be null");
            synchronized (this.f13601d) {
                this.f13605h = hVar;
            }
            d();
        }

        void c() {
            synchronized (this.f13601d) {
                try {
                    if (this.f13605h == null) {
                        return;
                    }
                    try {
                        J.k.b bVarE = e();
                        int iB = bVarE.b();
                        if (iB == 2) {
                            synchronized (this.f13601d) {
                            }
                        }
                        if (iB != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + iB + ")");
                        }
                        try {
                            I.l.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface typefaceA = this.f13600c.a(this.f13598a, bVarE);
                            ByteBuffer byteBufferF = C.q.f(this.f13598a, null, bVarE.d());
                            if (byteBufferF == null || typefaceA == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            n nVarB = n.b(typefaceA, byteBufferF);
                            I.l.b();
                            synchronized (this.f13601d) {
                                try {
                                    f.h hVar = this.f13605h;
                                    if (hVar != null) {
                                        hVar.b(nVarB);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            b();
                        } catch (Throwable th2) {
                            I.l.b();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        synchronized (this.f13601d) {
                            try {
                                f.h hVar2 = this.f13605h;
                                if (hVar2 != null) {
                                    hVar2.a(th3);
                                }
                                b();
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            }
        }

        void d() {
            synchronized (this.f13601d) {
                try {
                    if (this.f13605h == null) {
                        return;
                    }
                    if (this.f13603f == null) {
                        ThreadPoolExecutor threadPoolExecutorB = c.b("emojiCompat");
                        this.f13604g = threadPoolExecutorB;
                        this.f13603f = threadPoolExecutorB;
                    }
                    this.f13603f.execute(new Runnable() { // from class: androidx.emoji2.text.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f13608a.c();
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void f(Executor executor) {
            synchronized (this.f13601d) {
                this.f13603f = executor;
            }
        }
    }

    public k(Context context, J.e eVar) {
        super(new b(context, eVar, f13597j));
    }

    public k c(Executor executor) {
        ((b) a()).f(executor);
        return this;
    }
}
