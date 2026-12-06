package S0;

import android.net.Uri;
import com.facebook.react.uimanager.Spacing;
import com.google.common.collect.AbstractC1768x;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p322y1.C2433b;
import p322y1.C2436e;
import p322y1.C2439h;
import p322y1.C2441j;

/* JADX INFO: renamed from: S0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0880l implements u {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f6729r = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final a f6730s = new a(new a.InterfaceC0142a() { // from class: S0.j
        @Override // S0.C0880l.a.InterfaceC0142a
        public final Constructor a() {
            return C0880l.j();
        }
    });

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final a f6731t = new a(new a.InterfaceC0142a() { // from class: S0.k
        @Override // S0.C0880l.a.InterfaceC0142a
        public final Constructor a() {
            return C0880l.k();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f6733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6736f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6737g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6738h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6739i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6740j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6742l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private AbstractC1768x f6743m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6747q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6741k = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f6744n = 112800;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private p1.s.a f6746p = new p205p1.h();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f6745o = true;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S0.l$a */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC0142a f6748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicBoolean f6749b = new AtomicBoolean(false);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Constructor f6750c;

        /* JADX INFO: renamed from: S0.l$a$a, reason: collision with other inner class name */
        public interface InterfaceC0142a {
            Constructor a();
        }

        public a(InterfaceC0142a interfaceC0142a) {
            this.f6748a = interfaceC0142a;
        }

        private Constructor b() {
            synchronized (this.f6749b) {
                if (this.f6749b.get()) {
                    return this.f6750c;
                }
                try {
                    return this.f6748a.a();
                } catch (ClassNotFoundException unused) {
                    this.f6749b.set(true);
                    return this.f6750c;
                } catch (Exception e10) {
                    throw new RuntimeException("Error instantiating extension", e10);
                }
            }
        }

        public InterfaceC0884p a(Object... objArr) {
            Constructor constructorB = b();
            if (constructorB == null) {
                return null;
            }
            try {
                return (InterfaceC0884p) constructorB.newInstance(objArr);
            } catch (Exception e10) {
                throw new IllegalStateException("Unexpected error creating extractor", e10);
            }
        }
    }

    private void h(int i10, List list) {
        switch (i10) {
            case 0:
                list.add(new C2433b());
                break;
            case 1:
                list.add(new C2436e());
                break;
            case 2:
                list.add(new C2439h((this.f6733c ? 2 : 0) | ((this.f6734d | (this.f6732b ? 1 : 0)) == true ? 1 : 0)));
                break;
            case 3:
                list.add(new T0.b((this.f6733c ? 2 : 0) | this.f6735e | (this.f6732b ? 1 : 0)));
                break;
            case 4:
                InterfaceC0884p interfaceC0884pA = f6730s.a(Integer.valueOf(this.f6736f));
                if (interfaceC0884pA == null) {
                    list.add(new X0.d(this.f6736f));
                } else {
                    list.add(interfaceC0884pA);
                }
                break;
            case 5:
                list.add(new Y0.c());
                break;
            case 6:
                list.add(new p140k1.e(this.f6746p, (this.f6745o ? 0 : 2) | this.f6737g));
                break;
            case 7:
                list.add(new p153l1.f((this.f6733c ? 2 : 0) | this.f6740j | (this.f6732b ? 1 : 0)));
                break;
            case 8:
                list.add(new p166m1.h(this.f6746p, this.f6739i | (this.f6745o ? 0 : 32)));
                list.add(new p166m1.m(this.f6746p, (this.f6745o ? 0 : 16) | this.f6738h));
                break;
            case Spacing.BLOCK /* 9 */:
                list.add(new p179n1.d());
                break;
            case Spacing.BLOCK_END /* 10 */:
                list.add(new p322y1.C());
                break;
            case Spacing.BLOCK_START /* 11 */:
                if (this.f6743m == null) {
                    this.f6743m = AbstractC1768x.w();
                }
                list.add(new p322y1.J(this.f6741k, !this.f6745o ? 1 : 0, this.f6746p, new p191o0.H(0L), new C2441j(this.f6742l, this.f6743m), this.f6744n));
                break;
            case 12:
                list.add(new p335z1.b());
                break;
            case 14:
                list.add(new p002a1.a(this.f6747q));
                break;
            case SentryLockReason.ANY /* 15 */:
                InterfaceC0884p interfaceC0884pA2 = f6731t.a(new Object[0]);
                if (interfaceC0884pA2 != null) {
                    list.add(interfaceC0884pA2);
                }
                break;
            case 16:
                list.add(new U0.b(!this.f6745o ? 1 : 0, this.f6746p));
                break;
            case 17:
                list.add(new p192o1.a());
                break;
            case 18:
                list.add(new A1.a());
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                list.add(new W0.a());
                break;
            case 20:
                int i11 = this.f6738h;
                if ((i11 & 2) == 0 && (i11 & 4) == 0) {
                    list.add(new Z0.a());
                    break;
                }
                break;
            case 21:
                list.add(new V0.a());
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Constructor j() {
        if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", new Class[0]).invoke(null, new Object[0]))) {
            return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(InterfaceC0884p.class).getConstructor(Integer.TYPE);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Constructor k() {
        return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(InterfaceC0884p.class).getConstructor(new Class[0]);
    }

    @Override // S0.u
    public synchronized InterfaceC0884p[] c(Uri uri, Map map) {
        InterfaceC0884p[] interfaceC0884pArr;
        try {
            int[] iArr = f6729r;
            ArrayList arrayList = new ArrayList(iArr.length);
            int iB = p152l0.r.b(map);
            if (iB != -1) {
                h(iB, arrayList);
            }
            int iC = p152l0.r.c(uri);
            if (iC != -1 && iC != iB) {
                h(iC, arrayList);
            }
            for (int i10 : iArr) {
                if (i10 != iB && i10 != iC) {
                    h(i10, arrayList);
                }
            }
            interfaceC0884pArr = new InterfaceC0884p[arrayList.size()];
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                InterfaceC0884p tVar = (InterfaceC0884p) arrayList.get(i11);
                if (this.f6745o && !(tVar.f() instanceof p166m1.h) && !(tVar.f() instanceof p166m1.m) && !(tVar.f() instanceof p322y1.J) && !(tVar.f() instanceof U0.b) && !(tVar.f() instanceof p140k1.e)) {
                    tVar = new p205p1.t(tVar, this.f6746p);
                }
                interfaceC0884pArr[i11] = tVar;
            }
        } catch (Throwable th) {
            throw th;
        }
        return interfaceC0884pArr;
    }

    @Override // S0.u
    public synchronized InterfaceC0884p[] e() {
        return c(Uri.EMPTY, new HashMap());
    }

    @Override // S0.u
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public synchronized C0880l b(boolean z10) {
        this.f6745o = z10;
        return this;
    }

    public synchronized C0880l l(int i10) {
        this.f6747q = i10;
        return this;
    }

    @Override // S0.u
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public synchronized C0880l a(p1.s.a aVar) {
        this.f6746p = aVar;
        return this;
    }
}
