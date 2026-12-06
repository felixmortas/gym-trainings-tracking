package Gb;

import com.facebook.react.uimanager.ViewDefaults;
import java.io.File;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2385b;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements Qb.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f3288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f3289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function1 f3290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function1 f3291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Function2 f3292e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f3293f;

    private static abstract class a extends c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(File rootDir) {
            super(rootDir);
            kotlin.jvm.internal.q.g(rootDir, "rootDir");
        }
    }

    private final class b extends AbstractC2385b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ArrayDeque f3294c;

        private final class a extends a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f3296b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private File[] f3297c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f3298d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f3299e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ b f3300f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, File rootDir) {
                super(rootDir);
                kotlin.jvm.internal.q.g(rootDir, "rootDir");
                this.f3300f = bVar;
            }

            @Override // Gb.h.c
            public File b() {
                if (!this.f3299e && this.f3297c == null) {
                    Function1 function1 = h.this.f3290c;
                    if (function1 != null && !((Boolean) function1.invoke(a())).booleanValue()) {
                        return null;
                    }
                    File[] fileArrListFiles = a().listFiles();
                    this.f3297c = fileArrListFiles;
                    if (fileArrListFiles == null) {
                        Function2 function2 = h.this.f3292e;
                        if (function2 != null) {
                            function2.invoke(a(), new Gb.a(a(), null, "Cannot list files in a directory", 2, null));
                        }
                        this.f3299e = true;
                    }
                }
                File[] fileArr = this.f3297c;
                if (fileArr != null) {
                    int i10 = this.f3298d;
                    kotlin.jvm.internal.q.d(fileArr);
                    if (i10 < fileArr.length) {
                        File[] fileArr2 = this.f3297c;
                        kotlin.jvm.internal.q.d(fileArr2);
                        int i11 = this.f3298d;
                        this.f3298d = i11 + 1;
                        return fileArr2[i11];
                    }
                }
                if (!this.f3296b) {
                    this.f3296b = true;
                    return a();
                }
                Function1 function3 = h.this.f3291d;
                if (function3 != null) {
                    function3.invoke(a());
                }
                return null;
            }
        }

        /* JADX INFO: renamed from: Gb.h$b$b, reason: collision with other inner class name */
        private final class C0067b extends c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f3301b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ b f3302c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0067b(b bVar, File rootFile) {
                super(rootFile);
                kotlin.jvm.internal.q.g(rootFile, "rootFile");
                this.f3302c = bVar;
            }

            @Override // Gb.h.c
            public File b() {
                if (this.f3301b) {
                    return null;
                }
                this.f3301b = true;
                return a();
            }
        }

        private final class c extends a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f3303b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private File[] f3304c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f3305d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ b f3306e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(b bVar, File rootDir) {
                super(rootDir);
                kotlin.jvm.internal.q.g(rootDir, "rootDir");
                this.f3306e = bVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:30:0x007e, code lost:
            
                if (r0.length == 0) goto L31;
             */
            @Override // Gb.h.c
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public java.io.File b() {
                /*
                    r9 = this;
                    boolean r0 = r9.f3303b
                    r1 = 0
                    if (r0 != 0) goto L28
                    Gb.h$b r0 = r9.f3306e
                    Gb.h r0 = Gb.h.this
                    kotlin.jvm.functions.Function1 r0 = Gb.h.e(r0)
                    if (r0 == 0) goto L20
                    java.io.File r2 = r9.a()
                    java.lang.Object r0 = r0.invoke(r2)
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 != 0) goto L20
                    return r1
                L20:
                    r0 = 1
                    r9.f3303b = r0
                    java.io.File r0 = r9.a()
                    return r0
                L28:
                    java.io.File[] r0 = r9.f3304c
                    if (r0 == 0) goto L47
                    int r2 = r9.f3305d
                    kotlin.jvm.internal.q.d(r0)
                    int r0 = r0.length
                    if (r2 >= r0) goto L35
                    goto L47
                L35:
                    Gb.h$b r0 = r9.f3306e
                    Gb.h r0 = Gb.h.this
                    kotlin.jvm.functions.Function1 r0 = Gb.h.g(r0)
                    if (r0 == 0) goto L46
                    java.io.File r2 = r9.a()
                    r0.invoke(r2)
                L46:
                    return r1
                L47:
                    java.io.File[] r0 = r9.f3304c
                    if (r0 != 0) goto L92
                    java.io.File r0 = r9.a()
                    java.io.File[] r0 = r0.listFiles()
                    r9.f3304c = r0
                    if (r0 != 0) goto L76
                    Gb.h$b r0 = r9.f3306e
                    Gb.h r0 = Gb.h.this
                    kotlin.jvm.functions.Function2 r0 = Gb.h.f(r0)
                    if (r0 == 0) goto L76
                    java.io.File r2 = r9.a()
                    Gb.a r3 = new Gb.a
                    java.io.File r4 = r9.a()
                    r7 = 2
                    r8 = 0
                    r5 = 0
                    java.lang.String r6 = "Cannot list files in a directory"
                    r3.<init>(r4, r5, r6, r7, r8)
                    r0.invoke(r2, r3)
                L76:
                    java.io.File[] r0 = r9.f3304c
                    if (r0 == 0) goto L80
                    kotlin.jvm.internal.q.d(r0)
                    int r0 = r0.length
                    if (r0 != 0) goto L92
                L80:
                    Gb.h$b r0 = r9.f3306e
                    Gb.h r0 = Gb.h.this
                    kotlin.jvm.functions.Function1 r0 = Gb.h.g(r0)
                    if (r0 == 0) goto L91
                    java.io.File r2 = r9.a()
                    r0.invoke(r2)
                L91:
                    return r1
                L92:
                    java.io.File[] r0 = r9.f3304c
                    kotlin.jvm.internal.q.d(r0)
                    int r1 = r9.f3305d
                    int r2 = r1 + 1
                    r9.f3305d = r2
                    r0 = r0[r1]
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: Gb.h.b.c.b():java.io.File");
            }
        }

        public /* synthetic */ class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f3307a;

            static {
                int[] iArr = new int[i.values().length];
                try {
                    iArr[i.TOP_DOWN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[i.BOTTOM_UP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f3307a = iArr;
            }
        }

        public b() {
            ArrayDeque arrayDeque = new ArrayDeque();
            this.f3294c = arrayDeque;
            if (h.this.f3288a.isDirectory()) {
                arrayDeque.push(g(h.this.f3288a));
            } else if (h.this.f3288a.isFile()) {
                arrayDeque.push(new C0067b(this, h.this.f3288a));
            } else {
                d();
            }
        }

        private final a g(File file) {
            int i10 = d.f3307a[h.this.f3289b.ordinal()];
            if (i10 == 1) {
                return new c(this, file);
            }
            if (i10 == 2) {
                return new a(this, file);
            }
            throw new p293vb.o();
        }

        private final File h() {
            while (true) {
                c cVar = (c) this.f3294c.peek();
                if (cVar == null) {
                    return null;
                }
                File fileB = cVar.b();
                if (fileB == null) {
                    this.f3294c.pop();
                } else {
                    if (kotlin.jvm.internal.q.b(fileB, cVar.a()) || !fileB.isDirectory() || this.f3294c.size() >= h.this.f3293f) {
                        return fileB;
                    }
                    this.f3294c.push(g(fileB));
                }
            }
        }

        @Override // p306wb.AbstractC2385b
        protected void b() {
            File fileH = h();
            if (fileH != null) {
                e(fileH);
            } else {
                d();
            }
        }
    }

    private static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f3308a;

        public c(File root) {
            kotlin.jvm.internal.q.g(root, "root");
            this.f3308a = root;
        }

        public final File a() {
            return this.f3308a;
        }

        public abstract File b();
    }

    private h(File file, i iVar, Function1 function1, Function1 function2, Function2 function3, int i10) {
        this.f3288a = file;
        this.f3289b = iVar;
        this.f3290c = function1;
        this.f3291d = function2;
        this.f3292e = function3;
        this.f3293f = i10;
    }

    @Override // Qb.g
    public Iterator iterator() {
        return new b();
    }

    /* synthetic */ h(File file, i iVar, Function1 function1, Function1 function2, Function2 function3, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i11 & 2) != 0 ? i.TOP_DOWN : iVar, function1, function2, function3, (i11 & 32) != 0 ? ViewDefaults.NUMBER_OF_LINES : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(File start, i direction) {
        this(start, direction, null, null, null, 0, 32, null);
        kotlin.jvm.internal.q.g(start, "start");
        kotlin.jvm.internal.q.g(direction, "direction");
    }
}
