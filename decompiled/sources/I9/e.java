package I9;

import android.animation.Animator;
import com.swmansion.rnscreens.K;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f3610e = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final K f3611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f3612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f3613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f3614d;

    public enum a {
        ENTER,
        EXIT;


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f3618d = Cb.a.a(a());
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    private enum c {
        INITIALIZED,
        START_DISPATCHED,
        END_DISPATCHED;


        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f3623e = Cb.a.a(a());
    }

    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f3625b;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.START_DISPATCHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.END_DISPATCHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f3624a = iArr;
            int[] iArr2 = new int[a.values().length];
            try {
                iArr2[a.ENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[a.EXIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f3625b = iArr2;
        }
    }

    public e(K wrapper, i iVar, a animationType) {
        kotlin.jvm.internal.q.g(wrapper, "wrapper");
        kotlin.jvm.internal.q.g(animationType, "animationType");
        this.f3611a = wrapper;
        this.f3612b = iVar;
        this.f3613c = animationType;
        this.f3614d = c.INITIALIZED;
    }

    private final void a() {
        c cVar;
        int i10 = d.f3624a[this.f3614d.ordinal()];
        if (i10 == 1) {
            cVar = c.START_DISPATCHED;
        } else {
            if (i10 != 2 && i10 != 3) {
                throw new p293vb.o();
            }
            cVar = c.END_DISPATCHED;
        }
        this.f3614d = cVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.q.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.q.g(animation, "animation");
        if (this.f3614d == c.START_DISPATCHED) {
            a();
            animation.removeListener(this);
            int i10 = d.f3625b[this.f3613c.ordinal()];
            if (i10 == 1) {
                i iVar = this.f3612b;
                if (iVar != null) {
                    iVar.a();
                }
            } else {
                if (i10 != 2) {
                    throw new p293vb.o();
                }
                i iVar2 = this.f3612b;
                if (iVar2 != null) {
                    iVar2.b();
                }
            }
            boolean z10 = this.f3613c == a.EXIT;
            i iVar3 = this.f3612b;
            if (iVar3 != null) {
                iVar3.e(1.0f, z10, z10);
            }
            this.f3611a.getScreen().e();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.q.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.q.g(animation, "animation");
        if (this.f3614d == c.INITIALIZED) {
            a();
            int i10 = d.f3625b[this.f3613c.ordinal()];
            if (i10 == 1) {
                i iVar = this.f3612b;
                if (iVar != null) {
                    iVar.c();
                }
            } else {
                if (i10 != 2) {
                    throw new p293vb.o();
                }
                i iVar2 = this.f3612b;
                if (iVar2 != null) {
                    iVar2.d();
                }
            }
            boolean z10 = this.f3613c == a.EXIT;
            i iVar3 = this.f3612b;
            if (iVar3 != null) {
                iVar3.e(0.0f, z10, z10);
            }
        }
    }
}
