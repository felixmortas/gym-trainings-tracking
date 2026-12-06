package Wb;

/* JADX INFO: renamed from: Wb.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
abstract /* synthetic */ class AbstractC1028h {

    /* JADX INFO: renamed from: Wb.h$a */
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9138b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f9139c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f9140d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f9141e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f9142f;

        a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f9141e = obj;
            this.f9142f |= androidx.customview.widget.a.INVALID_ID;
            return AbstractC1028h.c(null, null, false, this);
        }
    }

    public static final Object b(InterfaceC1025e interfaceC1025e, Vb.s sVar, Ab.d dVar) {
        Object objC = c(interfaceC1025e, sVar, true, dVar);
        return objC == Bb.b.e() ? objC : p293vb.H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    /* JADX WARN: Code duplicated, block: B:30:0x007f A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #0 {all -> 0x003c, blocks: (B:13:0x0036, B:24:0x0062, B:28:0x0077, B:30:0x007f, B:20:0x0054, B:23:0x005e), top: B:42:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
    
        if (r2.m(r9, r0) == r1) goto L32;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0091 -> B:14:0x0039). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(Wb.InterfaceC1025e r6, Vb.s r7, boolean r8, Ab.d r9) {
        /*
            boolean r0 = r9 instanceof Wb.AbstractC1028h.a
            if (r0 == 0) goto L13
            r0 = r9
            Wb.h$a r0 = (Wb.AbstractC1028h.a) r0
            int r1 = r0.f9142f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9142f = r1
            goto L18
        L13:
            Wb.h$a r0 = new Wb.h$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f9141e
            java.lang.Object r1 = Bb.b.e()
            int r2 = r0.f9142f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L58
            if (r2 == r4) goto L46
            if (r2 != r3) goto L3e
            boolean r8 = r0.f9140d
            java.lang.Object r6 = r0.f9139c
            Vb.f r6 = (Vb.f) r6
            java.lang.Object r7 = r0.f9138b
            Vb.s r7 = (Vb.s) r7
            java.lang.Object r2 = r0.f9137a
            Wb.e r2 = (Wb.InterfaceC1025e) r2
            p293vb.s.b(r9)     // Catch: java.lang.Throwable -> L3c
        L39:
            r9 = r6
            r6 = r2
            goto L62
        L3c:
            r6 = move-exception
            goto L9d
        L3e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L46:
            boolean r8 = r0.f9140d
            java.lang.Object r6 = r0.f9139c
            Vb.f r6 = (Vb.f) r6
            java.lang.Object r7 = r0.f9138b
            Vb.s r7 = (Vb.s) r7
            java.lang.Object r2 = r0.f9137a
            Wb.e r2 = (Wb.InterfaceC1025e) r2
            p293vb.s.b(r9)     // Catch: java.lang.Throwable -> L3c
            goto L77
        L58:
            p293vb.s.b(r9)
            Wb.AbstractC1026f.l(r6)
            Vb.f r9 = r7.iterator()     // Catch: java.lang.Throwable -> L3c
        L62:
            r0.f9137a = r6     // Catch: java.lang.Throwable -> L3c
            r0.f9138b = r7     // Catch: java.lang.Throwable -> L3c
            r0.f9139c = r9     // Catch: java.lang.Throwable -> L3c
            r0.f9140d = r8     // Catch: java.lang.Throwable -> L3c
            r0.f9142f = r4     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r2 = r9.a(r0)     // Catch: java.lang.Throwable -> L3c
            if (r2 != r1) goto L73
            goto L93
        L73:
            r5 = r2
            r2 = r6
            r6 = r9
            r9 = r5
        L77:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L3c
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L3c
            if (r9 == 0) goto L94
            java.lang.Object r9 = r6.next()     // Catch: java.lang.Throwable -> L3c
            r0.f9137a = r2     // Catch: java.lang.Throwable -> L3c
            r0.f9138b = r7     // Catch: java.lang.Throwable -> L3c
            r0.f9139c = r6     // Catch: java.lang.Throwable -> L3c
            r0.f9140d = r8     // Catch: java.lang.Throwable -> L3c
            r0.f9142f = r3     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r9 = r2.m(r9, r0)     // Catch: java.lang.Throwable -> L3c
            if (r9 != r1) goto L39
        L93:
            return r1
        L94:
            if (r8 == 0) goto L9a
            r6 = 0
            Vb.k.a(r7, r6)
        L9a:
            vb.H r6 = p293vb.H.f36859a
            return r6
        L9d:
            throw r6     // Catch: java.lang.Throwable -> L9e
        L9e:
            r9 = move-exception
            if (r8 == 0) goto La4
            Vb.k.a(r7, r6)
        La4:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: Wb.AbstractC1028h.c(Wb.e, Vb.s, boolean, Ab.d):java.lang.Object");
    }
}
