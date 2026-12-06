package androidx.activity;

import android.content.res.Resources;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f10560e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function1 f10564d;

    public static final class a {

        /* JADX INFO: renamed from: androidx.activity.J$a$a, reason: collision with other inner class name */
        static final class C0216a extends kotlin.jvm.internal.r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0216a f10565a = new C0216a();

            C0216a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Resources resources) {
                kotlin.jvm.internal.q.g(resources, "<anonymous parameter 0>");
                return Boolean.TRUE;
            }
        }

        static final class b extends kotlin.jvm.internal.r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f10566a = new b();

            b() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Resources resources) {
                kotlin.jvm.internal.q.g(resources, "<anonymous parameter 0>");
                return Boolean.FALSE;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final J a(int i10) {
            return new J(i10, i10, 2, C0216a.f10565a, null);
        }

        public final J b(int i10, int i11) {
            return new J(i10, i11, 1, b.f10566a, null);
        }

        private a() {
        }
    }

    public /* synthetic */ J(int i10, int i11, int i12, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12, function1);
    }

    public static final J a(int i10) {
        return f10560e.a(i10);
    }

    public static final J g(int i10, int i11) {
        return f10560e.b(i10, i11);
    }

    public final int b() {
        return this.f10562b;
    }

    public final Function1 c() {
        return this.f10564d;
    }

    public final int d() {
        return this.f10563c;
    }

    public final int e(boolean z10) {
        return z10 ? this.f10562b : this.f10561a;
    }

    public final int f(boolean z10) {
        if (this.f10563c == 0) {
            return 0;
        }
        return z10 ? this.f10562b : this.f10561a;
    }

    private J(int i10, int i11, int i12, Function1 function1) {
        this.f10561a = i10;
        this.f10562b = i11;
        this.f10563c = i12;
        this.f10564d = function1;
    }
}
