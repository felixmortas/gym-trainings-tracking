package com.onesignal.user.internal.operations.impl.executors;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.o;
import p293vb.s;
import p293vb.w;
import p306wb.AbstractC2399p;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements U7.d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f26034g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final W8.b f26035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.user.internal.identity.b f26036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final X8.a f26037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p038c9.a f26038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.onesignal.user.internal.jwt.c f26039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.onesignal.core.internal.config.impl.c f26040f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26041a;

        static {
            int[] iArr = new int[com.onesignal.common.f.a.values().length];
            try {
                iArr[com.onesignal.common.f.a.RETRYABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.onesignal.common.f.a.INVALID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.onesignal.common.f.a.CONFLICT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[com.onesignal.common.f.a.UNAUTHORIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[com.onesignal.common.f.a.MISSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f26041a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.user.internal.operations.impl.executors.c$c, reason: collision with other inner class name */
    static final class C0477c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f26042a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f26043b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f26044c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f26046e;

        C0477c(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f26044c = obj;
            this.f26046e |= androidx.customview.widget.a.INVALID_ID;
            return c.this.a(null, this);
        }
    }

    public c(W8.b _identityBackend, com.onesignal.user.internal.identity.b _identityModelStore, X8.a _buildUserService, p038c9.a _newRecordState, com.onesignal.user.internal.jwt.c _jwtTokenStore, com.onesignal.core.internal.config.impl.c _identityVerificationService) {
        q.g(_identityBackend, "_identityBackend");
        q.g(_identityModelStore, "_identityModelStore");
        q.g(_buildUserService, "_buildUserService");
        q.g(_newRecordState, "_newRecordState");
        q.g(_jwtTokenStore, "_jwtTokenStore");
        q.g(_identityVerificationService, "_identityVerificationService");
        this.f26035a = _identityBackend;
        this.f26036b = _identityModelStore;
        this.f26037c = _buildUserService;
        this.f26038d = _newRecordState;
        this.f26039e = _jwtTokenStore;
        this.f26040f = _identityVerificationService;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:107:0x0205  */
    /* JADX WARN: Code duplicated, block: B:109:0x0214  */
    /* JADX WARN: Code duplicated, block: B:111:0x021a  */
    /* JADX WARN: Code duplicated, block: B:112:0x022a  */
    /* JADX WARN: Code duplicated, block: B:113:0x023b  */
    /* JADX WARN: Code duplicated, block: B:114:0x024a  */
    /* JADX WARN: Code duplicated, block: B:125:0x02b3 A[Catch: a -> 0x02cf, TRY_LEAVE, TryCatch #8 {a -> 0x02cf, blocks: (B:123:0x029a, B:125:0x02b3), top: B:169:0x029a }] */
    /* JADX WARN: Code duplicated, block: B:133:0x02e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x02ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x02ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x02ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:139:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:144:0x0325  */
    /* JADX WARN: Code duplicated, block: B:146:0x032b  */
    /* JADX WARN: Code duplicated, block: B:147:0x033b  */
    /* JADX WARN: Code duplicated, block: B:148:0x034a  */
    /* JADX WARN: Code duplicated, block: B:149:0x0359  */
    /* JADX WARN: Code duplicated, block: B:77:0x016f A[Catch: a -> 0x0190, TRY_LEAVE, TryCatch #9 {a -> 0x0190, blocks: (B:75:0x0156, B:77:0x016f), top: B:171:0x0156 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:93:0x01b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x01b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x01ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x01bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x01be  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c6  */
    @Override // U7.d
    public Object a(List list, Ab.d dVar) throws Exception {
        C0477c c0477c;
        int i10;
        c cVar;
        U7.f fVar;
        int i11;
        c cVar2;
        U7.f fVar2;
        int i12;
        int i13;
        if (dVar instanceof C0477c) {
            c0477c = (C0477c) dVar;
            int i14 = c0477c.f26046e;
            if ((i14 & androidx.customview.widget.a.INVALID_ID) != 0) {
                c0477c.f26046e = i14 - androidx.customview.widget.a.INVALID_ID;
            } else {
                c0477c = new C0477c(dVar);
            }
        } else {
            c0477c = new C0477c(dVar);
        }
        C0477c c0477c2 = c0477c;
        Object obj = c0477c2.f26044c;
        Object objE = Bb.b.e();
        int i15 = c0477c2.f26046e;
        if (i15 != 0) {
            if (i15 != 1) {
                if (i15 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fVar = (U7.f) c0477c2.f26043b;
                cVar = (c) c0477c2.f26042a;
                try {
                    s.b(obj);
                    i10 = 2;
                    try {
                        if (q.b(((com.onesignal.user.internal.identity.a) cVar.f26036b.a()).getOnesignalId(), ((p010a9.b) fVar).getOnesignalId())) {
                            com.onesignal.common.modeling.g.R0(cVar.f26036b.a(), ((p010a9.b) fVar).getLabel(), null, "HYDRATE", false, 8, null);
                        }
                        return new U7.a(U7.b.SUCCESS, null, null, null, 14, null);
                    } catch (I7.a e10) {
                        e = e10;
                        i13 = b.f26041a[com.onesignal.common.f.f23677a.b(e.c()).ordinal()];
                        if (i13 == 1) {
                            return new U7.a(U7.b.FAIL_RETRY, null, null, e.b(), 6, null);
                        }
                        if (i13 == i10) {
                            return new U7.a(U7.b.FAIL_NORETRY, null, null, null, 14, null);
                        }
                        if (i13 == 3) {
                            return new U7.a(U7.b.SUCCESS, null, null, null, 14, null);
                        }
                        if (i13 == 4) {
                            return new U7.a(U7.b.FAIL_UNAUTHORIZED, null, null, e.b(), 6, null);
                        }
                        if (i13 == 5) {
                            if (e.c() == 404) {
                            }
                        }
                        throw new o();
                    }
                } catch (I7.a e11) {
                    e = e11;
                    i10 = 2;
                    i13 = b.f26041a[com.onesignal.common.f.f23677a.b(e.c()).ordinal()];
                    if (i13 == 1) {
                        return new U7.a(U7.b.FAIL_RETRY, null, null, e.b(), 6, null);
                    }
                    if (i13 == i10) {
                        return new U7.a(U7.b.FAIL_NORETRY, null, null, null, 14, null);
                    }
                    if (i13 == 3) {
                        return new U7.a(U7.b.SUCCESS, null, null, null, 14, null);
                    }
                    if (i13 == 4) {
                        return new U7.a(U7.b.FAIL_UNAUTHORIZED, null, null, e.b(), 6, null);
                    }
                    if (i13 == 5) {
                        return (e.c() == 404 || !cVar.f26038d.c(((p010a9.b) fVar).getOnesignalId())) ? new U7.a(U7.b.SUCCESS, null, null, null, 14, null) : new U7.a(U7.b.FAIL_RETRY, null, null, e.b(), 6, null);
                    }
                    throw new o();
                }
            }
            fVar2 = (U7.f) c0477c2.f26043b;
            cVar2 = (c) c0477c2.f26042a;
            try {
                s.b(obj);
                i11 = 2;
                try {
                    if (q.b(((com.onesignal.user.internal.identity.a) cVar2.f26036b.a()).getOnesignalId(), ((p010a9.i) fVar2).getOnesignalId())) {
                        com.onesignal.common.modeling.g.T0(cVar2.f26036b.a(), ((p010a9.i) fVar2).getLabel(), ((p010a9.i) fVar2).getValue(), "HYDRATE", false, 8, null);
                    }
                    return new U7.a(U7.b.SUCCESS, null, null, null, 14, null);
                } catch (I7.a e12) {
                    e = e12;
                    i12 = b.f26041a[com.onesignal.common.f.f23677a.b(e.c()).ordinal()];
                    if (i12 == 1) {
                        return new U7.a(U7.b.FAIL_RETRY, null, null, e.b(), 6, null);
                    }
                    if (i12 == i11) {
                        return new U7.a(U7.b.FAIL_NORETRY, null, null, null, 14, null);
                    }
                    if (i12 == 3) {
                        return new U7.a(U7.b.FAIL_CONFLICT, null, null, e.b(), 6, null);
                    }
                    if (i12 == 4) {
                        return new U7.a(U7.b.FAIL_UNAUTHORIZED, null, null, e.b(), 6, null);
                    }
                    if (i12 != 5) {
                        throw new o();
                    }
                    if (e.c() != 404) {
                    }
                    p010a9.i iVar = (p010a9.i) fVar2;
                    List listA = cVar2.f26037c.a(iVar.getAppId(), iVar.getOnesignalId());
                    return listA == null ? new U7.a(U7.b.FAIL_NORETRY, null, null, null, 14, null) : new U7.a(U7.b.FAIL_RETRY, null, listA, e.b(), 2, null);
                }
            } catch (I7.a e13) {
                e = e13;
                i11 = 2;
                i12 = b.f26041a[com.onesignal.common.f.f23677a.b(e.c()).ordinal()];
                if (i12 == 1) {
                    return new U7.a(U7.b.FAIL_RETRY, null, null, e.b(), 6, null);
                }
                if (i12 == i11) {
                    return new U7.a(U7.b.FAIL_NORETRY, null, null, null, 14, null);
                }
                if (i12 == 3) {
                    return new U7.a(U7.b.FAIL_CONFLICT, null, null, e.b(), 6, null);
                }
                if (i12 == 4) {
                    return new U7.a(U7.b.FAIL_UNAUTHORIZED, null, null, e.b(), 6, null);
                }
                if (i12 != 5) {
                    throw new o();
                }
                if (e.c() != 404) {
                }
                p010a9.i iVar2 = (p010a9.i) fVar2;
                List listA2 = cVar2.f26037c.a(iVar2.getAppId(), iVar2.getOnesignalId());
                if (listA2 == null) {
                }
            }
        }
        s.b(obj);
        com.onesignal.debug.internal.logging.a.d("IdentityOperationExecutor(operations: " + list + ')', null, 2, null);
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                U7.f fVar3 = (U7.f) it.next();
                if (!(fVar3 instanceof p010a9.i) && !(fVar3 instanceof p010a9.b)) {
                    throw new Exception("Unrecognized operation(s)! Attempted operations:\n" + list);
                }
            }
        }
        if (list == null || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (((U7.f) it2.next()) instanceof p010a9.i) {
                    if (list != null && list.isEmpty()) {
                        break;
                    }
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        if (((U7.f) it3.next()) instanceof p010a9.b) {
                            throw new Exception("Can't process SetAliasOperation and DeleteAliasOperation at the same time.");
                        }
                    }
                    break;
                }
            }
        }
        U7.f fVar4 = (U7.f) AbstractC2399p.m0(list);
        if (!(fVar4 instanceof p010a9.i)) {
            i10 = 2;
            if (fVar4 instanceof p010a9.b) {
                d dVarA = com.onesignal.user.internal.operations.impl.executors.b.a(fVar4, ((p010a9.b) fVar4).getOnesignalId(), this.f26039e, this.f26040f);
                try {
                    W8.b bVar = this.f26035a;
                    String appId = ((p010a9.b) fVar4).getAppId();
                    String strA = dVarA.a();
                    String strB = dVarA.b();
                    String label = ((p010a9.b) fVar4).getLabel();
                    String strC = dVarA.c();
                    c0477c2.f26042a = this;
                    c0477c2.f26043b = fVar4;
                    c0477c2.f26046e = 2;
                    if (bVar.a(appId, strA, strB, label, strC, c0477c2) != objE) {
                        cVar = this;
                        fVar = fVar4;
                        if (q.b(((com.onesignal.user.internal.identity.a) cVar.f26036b.a()).getOnesignalId(), ((p010a9.b) fVar).getOnesignalId())) {
                            com.onesignal.common.modeling.g.R0(cVar.f26036b.a(), ((p010a9.b) fVar).getLabel(), null, "HYDRATE", false, 8, null);
                        }
                    }
                } catch (I7.a e14) {
                    e = e14;
                    cVar = this;
                    fVar = fVar4;
                    i13 = b.f26041a[com.onesignal.common.f.f23677a.b(e.c()).ordinal()];
                    if (i13 == 1) {
                        return new U7.a(U7.b.FAIL_RETRY, null, null, e.b(), 6, null);
                    }
                    if (i13 == i10) {
                        return new U7.a(U7.b.FAIL_NORETRY, null, null, null, 14, null);
                    }
                    if (i13 == 3) {
                        return new U7.a(U7.b.SUCCESS, null, null, null, 14, null);
                    }
                    if (i13 == 4) {
                        return new U7.a(U7.b.FAIL_UNAUTHORIZED, null, null, e.b(), 6, null);
                    }
                    if (i13 == 5) {
                        if (e.c() == 404) {
                        }
                    }
                    throw new o();
                }
            }
            return new U7.a(U7.b.SUCCESS, null, null, null, 14, null);
        }
        d dVarA2 = com.onesignal.user.internal.operations.impl.executors.b.a(fVar4, ((p010a9.i) fVar4).getOnesignalId(), this.f26039e, this.f26040f);
        try {
            W8.b bVar2 = this.f26035a;
            String appId2 = ((p010a9.i) fVar4).getAppId();
            try {
                String strA2 = dVarA2.a();
                try {
                    String strB2 = dVarA2.b();
                    try {
                        Map mapF = L.f(w.a(((p010a9.i) fVar4).getLabel(), ((p010a9.i) fVar4).getValue()));
                        String strC2 = dVarA2.c();
                        c0477c2.f26042a = this;
                        c0477c2.f26043b = fVar4;
                        c0477c2.f26046e = 1;
                        i11 = 2;
                        try {
                            if (bVar2.b(appId2, strA2, strB2, mapF, strC2, c0477c2) != objE) {
                                cVar2 = this;
                                fVar2 = fVar4;
                                if (q.b(((com.onesignal.user.internal.identity.a) cVar2.f26036b.a()).getOnesignalId(), ((p010a9.i) fVar2).getOnesignalId())) {
                                    com.onesignal.common.modeling.g.T0(cVar2.f26036b.a(), ((p010a9.i) fVar2).getLabel(), ((p010a9.i) fVar2).getValue(), "HYDRATE", false, 8, null);
                                }
                                return new U7.a(U7.b.SUCCESS, null, null, null, 14, null);
                            }
                        } catch (I7.a e15) {
                            e = e15;
                            cVar2 = this;
                            fVar2 = fVar4;
                            i12 = b.f26041a[com.onesignal.common.f.f23677a.b(e.c()).ordinal()];
                            if (i12 == 1) {
                                return new U7.a(U7.b.FAIL_RETRY, null, null, e.b(), 6, null);
                            }
                            if (i12 == i11) {
                                return new U7.a(U7.b.FAIL_NORETRY, null, null, null, 14, null);
                            }
                            if (i12 == 3) {
                                return new U7.a(U7.b.FAIL_CONFLICT, null, null, e.b(), 6, null);
                            }
                            if (i12 == 4) {
                                return new U7.a(U7.b.FAIL_UNAUTHORIZED, null, null, e.b(), 6, null);
                            }
                            if (i12 != 5) {
                                throw new o();
                            }
                            if (e.c() != 404 && cVar2.f26038d.c(((p010a9.i) fVar2).getOnesignalId())) {
                                return new U7.a(U7.b.FAIL_RETRY, null, null, e.b(), 6, null);
                            }
                            p010a9.i iVar3 = (p010a9.i) fVar2;
                            List listA3 = cVar2.f26037c.a(iVar3.getAppId(), iVar3.getOnesignalId());
                            if (listA3 == null) {
                            }
                        }
                    } catch (I7.a e16) {
                        e = e16;
                        i11 = 2;
                    }
                } catch (I7.a e17) {
                    e = e17;
                    i11 = 2;
                }
            } catch (I7.a e18) {
                e = e18;
                i11 = 2;
            }
        } catch (I7.a e19) {
            e = e19;
            i11 = 2;
        }
        return objE;
    }

    @Override // U7.d
    public List b() {
        return AbstractC2399p.n("set-alias", "delete-alias");
    }
}
