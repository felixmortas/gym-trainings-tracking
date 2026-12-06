package com.onesignal.user.internal.operations.impl.executors;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements U7.d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f26142i = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final W8.d f26143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.user.internal.identity.b f26144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.onesignal.user.internal.properties.b f26145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final X8.a f26146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p038c9.a f26147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final H7.c f26148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.onesignal.user.internal.jwt.c f26149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.onesignal.core.internal.config.impl.c f26150h;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26151a;

        static {
            int[] iArr = new int[com.onesignal.common.f.a.values().length];
            try {
                iArr[com.onesignal.common.f.a.RETRYABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.onesignal.common.f.a.UNAUTHORIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.onesignal.common.f.a.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f26151a = iArr;
        }
    }

    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f26152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f26153b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f26154c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f26155d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f26156e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f26158g;

        c(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f26156e = obj;
            this.f26158g |= androidx.customview.widget.a.INVALID_ID;
            return j.this.a(null, this);
        }
    }

    public j(W8.d _userBackend, com.onesignal.user.internal.identity.b _identityModelStore, com.onesignal.user.internal.properties.b _propertiesModelStore, X8.a _buildUserService, p038c9.a _newRecordState, H7.c _consistencyManager, com.onesignal.user.internal.jwt.c _jwtTokenStore, com.onesignal.core.internal.config.impl.c _identityVerificationService) {
        q.g(_userBackend, "_userBackend");
        q.g(_identityModelStore, "_identityModelStore");
        q.g(_propertiesModelStore, "_propertiesModelStore");
        q.g(_buildUserService, "_buildUserService");
        q.g(_newRecordState, "_newRecordState");
        q.g(_consistencyManager, "_consistencyManager");
        q.g(_jwtTokenStore, "_jwtTokenStore");
        q.g(_identityVerificationService, "_identityVerificationService");
        this.f26143a = _userBackend;
        this.f26144b = _identityModelStore;
        this.f26145c = _propertiesModelStore;
        this.f26146d = _buildUserService;
        this.f26147e = _newRecordState;
        this.f26148f = _consistencyManager;
        this.f26149g = _jwtTokenStore;
        this.f26150h = _identityVerificationService;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02e5 A[Catch: a -> 0x004a, TryCatch #1 {a -> 0x004a, blocks: (B:15:0x0045, B:100:0x02d3, B:102:0x02e5, B:103:0x02e9, B:105:0x02ef, B:107:0x02f9, B:108:0x031c, B:110:0x0320, B:111:0x033d, B:113:0x0341), top: B:145:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x02ef A[Catch: a -> 0x004a, TryCatch #1 {a -> 0x004a, blocks: (B:15:0x0045, B:100:0x02d3, B:102:0x02e5, B:103:0x02e9, B:105:0x02ef, B:107:0x02f9, B:108:0x031c, B:110:0x0320, B:111:0x033d, B:113:0x0341), top: B:145:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x037b  */
    /* JADX WARN: Code duplicated, block: B:123:0x037e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0381  */
    /* JADX WARN: Code duplicated, block: B:126:0x038f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0397  */
    /* JADX WARN: Code duplicated, block: B:134:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:136:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:138:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:139:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:151:0x031c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x02f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x033d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x0341 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x0320 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x02e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:93:0x02a3 A[Catch: a -> 0x007f, TryCatch #3 {a -> 0x007f, blocks: (B:23:0x007a, B:91:0x029f, B:93:0x02a3, B:97:0x02bd), top: B:149:0x007a }] */
    /* JADX WARN: Code duplicated, block: B:95:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:97:0x02bd A[Catch: a -> 0x007f, TRY_LEAVE, TryCatch #3 {a -> 0x007f, blocks: (B:23:0x007a, B:91:0x029f, B:93:0x02a3, B:97:0x02bd), top: B:149:0x007a }] */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x02d0, code lost:
    
        if (r2.b("IamFetchReadyCondition", r12) == r3) goto L99;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // U7.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(java.util.List r27, Ab.d r28) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1028
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.user.internal.operations.impl.executors.j.a(java.util.List, Ab.d):java.lang.Object");
    }

    @Override // U7.d
    public List b() {
        return AbstractC2399p.n("set-tag", "delete-tag", "set-property", "track-session-start", "track-session-end", "track-purchase");
    }
}
