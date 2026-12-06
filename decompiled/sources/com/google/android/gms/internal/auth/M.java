package com.google.android.gms.internal.auth;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class M {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile K f21143h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f21147l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final I f21148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f21149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f21150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile int f21151d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Object f21152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f21153f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f21142g = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final AtomicReference f21144i = new AtomicReference();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final O f21145j = new O(D.f21103a, null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final AtomicInteger f21146k = new AtomicInteger();

    /* synthetic */ M(I i10, String str, Object obj, boolean z10, L l10) {
        if (i10.f21119b == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.f21148a = i10;
        this.f21149b = str;
        this.f21150c = obj;
        this.f21153f = true;
    }

    public static void d() {
        f21146k.incrementAndGet();
    }

    public static void e(final Context context) {
        if (f21143h == null) {
            Object obj = f21142g;
            synchronized (obj) {
                try {
                    if (f21143h == null) {
                        synchronized (obj) {
                            try {
                                K k10 = f21143h;
                                Context applicationContext = context.getApplicationContext();
                                if (applicationContext != null) {
                                    context = applicationContext;
                                }
                                if (k10 == null || k10.a() != context) {
                                    C1586q.d();
                                    N.c();
                                    C1603x.e();
                                    f21143h = new C1577n(context, Y.a(new U() { // from class: com.google.android.gms.internal.auth.C
                                        @Override // com.google.android.gms.internal.auth.U
                                        public final Object a() {
                                            Context context2 = context;
                                            int i10 = M.f21147l;
                                            return AbstractC1605y.a(context2);
                                        }
                                    }));
                                    f21146k.incrementAndGet();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    abstract Object a(Object obj);

    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    /* JADX WARN: Code duplicated, block: B:31:0x007b  */
    /* JADX WARN: Code duplicated, block: B:32:0x007c A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:26:0x0069, B:28:0x0073, B:44:0x00a4, B:46:0x00b4, B:48:0x00c8, B:49:0x00cb, B:50:0x00cf, B:32:0x007c, B:34:0x0082, B:38:0x0094, B:40:0x009a, B:43:0x00a2, B:37:0x0092, B:24:0x0059, B:51:0x00d4, B:52:0x00d9, B:53:0x00da), top: B:59:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0082 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:26:0x0069, B:28:0x0073, B:44:0x00a4, B:46:0x00b4, B:48:0x00c8, B:49:0x00cb, B:50:0x00cf, B:32:0x007c, B:34:0x0082, B:38:0x0094, B:40:0x009a, B:43:0x00a2, B:37:0x0092, B:24:0x0059, B:51:0x00d4, B:52:0x00d9, B:53:0x00da), top: B:59:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0090  */
    /* JADX WARN: Code duplicated, block: B:37:0x0092 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:26:0x0069, B:28:0x0073, B:44:0x00a4, B:46:0x00b4, B:48:0x00c8, B:49:0x00cb, B:50:0x00cf, B:32:0x007c, B:34:0x0082, B:38:0x0094, B:40:0x009a, B:43:0x00a2, B:37:0x0092, B:24:0x0059, B:51:0x00d4, B:52:0x00d9, B:53:0x00da), top: B:59:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:40:0x009a A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:26:0x0069, B:28:0x0073, B:44:0x00a4, B:46:0x00b4, B:48:0x00c8, B:49:0x00cb, B:50:0x00cf, B:32:0x007c, B:34:0x0082, B:38:0x0094, B:40:0x009a, B:43:0x00a2, B:37:0x0092, B:24:0x0059, B:51:0x00d4, B:52:0x00d9, B:53:0x00da), top: B:59:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:41:0x009f  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a2 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:26:0x0069, B:28:0x0073, B:44:0x00a4, B:46:0x00b4, B:48:0x00c8, B:49:0x00cb, B:50:0x00cf, B:32:0x007c, B:34:0x0082, B:38:0x0094, B:40:0x009a, B:43:0x00a2, B:37:0x0092, B:24:0x0059, B:51:0x00d4, B:52:0x00d9, B:53:0x00da), top: B:59:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b4 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:26:0x0069, B:28:0x0073, B:44:0x00a4, B:46:0x00b4, B:48:0x00c8, B:49:0x00cb, B:50:0x00cf, B:32:0x007c, B:34:0x0082, B:38:0x0094, B:40:0x009a, B:43:0x00a2, B:37:0x0092, B:24:0x0059, B:51:0x00d4, B:52:0x00d9, B:53:0x00da), top: B:59:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00c8 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:26:0x0069, B:28:0x0073, B:44:0x00a4, B:46:0x00b4, B:48:0x00c8, B:49:0x00cb, B:50:0x00cf, B:32:0x007c, B:34:0x0082, B:38:0x0094, B:40:0x009a, B:43:0x00a2, B:37:0x0092, B:24:0x0059, B:51:0x00d4, B:52:0x00d9, B:53:0x00da), top: B:59:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00cb A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:26:0x0069, B:28:0x0073, B:44:0x00a4, B:46:0x00b4, B:48:0x00c8, B:49:0x00cb, B:50:0x00cf, B:32:0x007c, B:34:0x0082, B:38:0x0094, B:40:0x009a, B:43:0x00a2, B:37:0x0092, B:24:0x0059, B:51:0x00d4, B:52:0x00d9, B:53:0x00da), top: B:59:0x001c }] */
    public final Object b() {
        C1586q c1586qB;
        Object objA;
        String str;
        String strC;
        S s10;
        String strA;
        Object objA2;
        if (!this.f21153f && this.f21149b == null) {
            throw new NullPointerException("flagName must not be null");
        }
        int i10 = f21146k.get();
        if (this.f21151d < i10) {
            synchronized (this) {
                try {
                    if (this.f21151d < i10) {
                        K k10 = f21143h;
                        if (k10 == null) {
                            throw new IllegalStateException("Must call PhenotypeFlag.init() first");
                        }
                        I i11 = this.f21148a;
                        boolean z10 = i11.f21123f;
                        if (i11.f21119b != null) {
                            if (AbstractC1607z.a(k10.a(), this.f21148a.f21119b)) {
                                boolean z11 = this.f21148a.f21125h;
                                c1586qB = C1586q.b(k10.a().getContentResolver(), this.f21148a.f21119b, new Runnable() { // from class: com.google.android.gms.internal.auth.B
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        M.d();
                                    }
                                });
                            }
                            if (c1586qB != null || (objA2 = c1586qB.a(c())) == null) {
                                objA = null;
                            } else {
                                objA = a(objA2);
                            }
                            if (objA == null) {
                                if (this.f21148a.f21122e) {
                                    objA = null;
                                } else {
                                    C1603x c1603xB = C1603x.b(k10.a());
                                    if (this.f21148a.f21122e) {
                                        str = null;
                                    } else {
                                        str = this.f21149b;
                                    }
                                    strC = c1603xB.a(str);
                                    if (strC != null) {
                                        objA = a(strC);
                                    } else {
                                        objA = null;
                                    }
                                }
                                if (objA == null) {
                                    objA = this.f21150c;
                                }
                            }
                            s10 = (S) k10.b().a();
                            if (s10.b()) {
                                r rVar = (r) s10.a();
                                I i12 = this.f21148a;
                                strA = rVar.a(i12.f21119b, null, i12.f21121d, this.f21149b);
                                if (strA == null) {
                                    objA = this.f21150c;
                                } else {
                                    objA = a(strA);
                                }
                            }
                            this.f21152e = objA;
                            this.f21151d = i10;
                        } else {
                            Context contextA = k10.a();
                            String str2 = this.f21148a.f21118a;
                            N.b(contextA, null, new Runnable() { // from class: com.google.android.gms.internal.auth.B
                                @Override // java.lang.Runnable
                                public final void run() {
                                    M.d();
                                }
                            });
                        }
                        c1586qB = null;
                        if (c1586qB != null) {
                            objA = null;
                        } else {
                            objA = null;
                        }
                        if (objA == null) {
                            if (this.f21148a.f21122e) {
                                C1603x c1603xB2 = C1603x.b(k10.a());
                                if (this.f21148a.f21122e) {
                                    str = null;
                                } else {
                                    str = this.f21149b;
                                }
                                strC = c1603xB2.a(str);
                                if (strC != null) {
                                    objA = a(strC);
                                } else {
                                    objA = null;
                                }
                            } else {
                                objA = null;
                            }
                            if (objA == null) {
                                objA = this.f21150c;
                            }
                        }
                        s10 = (S) k10.b().a();
                        if (s10.b()) {
                            r rVar2 = (r) s10.a();
                            I i13 = this.f21148a;
                            strA = rVar2.a(i13.f21119b, null, i13.f21121d, this.f21149b);
                            if (strA == null) {
                                objA = this.f21150c;
                            } else {
                                objA = a(strA);
                            }
                        }
                        this.f21152e = objA;
                        this.f21151d = i10;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f21152e;
    }

    public final String c() {
        String str = this.f21148a.f21121d;
        return this.f21149b;
    }
}
