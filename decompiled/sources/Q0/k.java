package Q0;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Pair;
import android.view.Display;
import android.view.Surface;
import androidx.media3.exoplayer.C1221h;
import androidx.media3.exoplayer.u0;
import com.facebook.react.uimanager.ReactStage;
import com.facebook.react.uimanager.Spacing;
import com.facebook.react.uimanager.drawable.InsetBoxShadowDrawableKt;
import com.facebook.react.uimanager.drawable.OutsetBoxShadowDrawableKt;
import com.google.common.collect.AbstractC1768x;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.revenuecat.purchases.utils.EventsFileHelper;
import com.revenuecat.purchases.utils.PurchaseParamsValidator;
import com.swmansion.reanimated.BuildConfig;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import java.nio.ByteBuffer;
import java.util.List;
import p152l0.C2212t;
import p152l0.T;
import p191o0.AbstractC2240a;
import p191o0.I;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public class k extends E0.t implements q.b {

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private static final int[] f5981v1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    private static boolean f5982w1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private static boolean f5983x1;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private final Context f5984O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private final G f5985P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private final boolean f5986Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private final E.a f5987R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private final int f5988S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    private final boolean f5989T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    private final q f5990U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    private final q.a f5991V0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    private c f5992W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    private boolean f5993X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    private boolean f5994Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    private F f5995Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private boolean f5996a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private List f5997b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private Surface f5998c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private m f5999d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private p191o0.D f6000e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private boolean f6001f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private int f6002g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private long f6003h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private int f6004i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private int f6005j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private int f6006k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private long f6007l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private int f6008m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private long f6009n1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    private T f6010o1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private T f6011p1;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    private int f6012q1;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    private boolean f6013r1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private int f6014s1;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    d f6015t1;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    private p f6016u1;

    private static final class b {
        public static boolean a(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            Display display = displayManager != null ? displayManager.getDisplay(0) : null;
            if (display != null && display.isHdr()) {
                for (int i10 : display.getHdrCapabilities().getSupportedHdrTypes()) {
                    if (i10 == 1) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    protected static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f6019b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f6020c;

        public c(int i10, int i11, int i12) {
            this.f6018a = i10;
            this.f6019b = i11;
            this.f6020c = i12;
        }
    }

    private final class d implements E0.j.d, Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f6021a;

        public d(E0.j jVar) {
            Handler handlerB = N.B(this);
            this.f6021a = handlerB;
            jVar.m(this, handlerB);
        }

        private void b(long j10) {
            k kVar = k.this;
            if (this != kVar.f6015t1 || kVar.N0() == null) {
                return;
            }
            if (j10 == Long.MAX_VALUE) {
                k.this.E2();
                return;
            }
            try {
                k.this.D2(j10);
            } catch (C1221h e10) {
                k.this.N1(e10);
            }
        }

        @Override // E0.j.d
        public void a(E0.j jVar, long j10, long j11) {
            if (N.f33109a >= 30) {
                b(j10);
            } else {
                this.f6021a.sendMessageAtFrontOfQueue(Message.obtain(this.f6021a, 0, (int) (j10 >> 32), (int) j10));
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            b(N.x1(message.arg1, message.arg2));
            return true;
        }
    }

    public k(Context context, E0.j.b bVar, E0.w wVar, long j10, boolean z10, Handler handler, E e10, int i10) {
        this(context, bVar, wVar, j10, z10, handler, e10, i10, 30.0f);
    }

    private void A2() {
        int i10;
        E0.j jVarN0;
        if (!this.f6013r1 || (i10 = N.f33109a) < 23 || (jVarN0 = N0()) == null) {
            return;
        }
        this.f6015t1 = new d(jVarN0);
        if (i10 >= 33) {
            Bundle bundle = new Bundle();
            bundle.putInt("tunnel-peek", 1);
            jVarN0.b(bundle);
        }
    }

    private void B2(long j10, long j11, C2212t c2212t) {
        p pVar = this.f6016u1;
        if (pVar != null) {
            pVar.d(j10, j11, c2212t, S0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C2() {
        this.f5987R0.q(this.f5998c1);
        this.f6001f1 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E2() {
        M1();
    }

    private void G2() {
        Surface surface = this.f5998c1;
        m mVar = this.f5999d1;
        if (surface == mVar) {
            this.f5998c1 = null;
        }
        if (mVar != null) {
            mVar.release();
            this.f5999d1 = null;
        }
    }

    private void I2(E0.j jVar, int i10, long j10, long j11) {
        if (N.f33109a >= 21) {
            J2(jVar, i10, j10, j11);
        } else {
            H2(jVar, i10, j10);
        }
    }

    private static void K2(E0.j jVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        jVar.b(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [Q0.q] */
    /* JADX WARN: Type inference failed for: r5v0, types: [E0.t, Q0.k, androidx.media3.exoplayer.d] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r6v8, types: [Q0.m] */
    /* JADX WARN: Type inference failed for: r6v9 */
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
    private void L2(Object obj) throws C1221h {
        ?? O10 = obj instanceof Surface ? (Surface) obj : 0;
        if (O10 == 0) {
            m mVar = this.f5999d1;
            if (mVar != null) {
                O10 = mVar;
            } else {
                E0.m mVarP0 = P0();
                if (mVarP0 != null && S2(mVarP0)) {
                    O10 = m.o(this.f5984O0, mVarP0.f1766g);
                    this.f5999d1 = O10;
                }
            }
        }
        if (this.f5998c1 == O10) {
            if (O10 == 0 || O10 == this.f5999d1) {
                return;
            }
            y2();
            x2();
            return;
        }
        this.f5998c1 = O10;
        if (this.f5995Z0 == null) {
            this.f5990U0.q(O10);
        }
        this.f6001f1 = false;
        int state = getState();
        E0.j jVarN0 = N0();
        if (jVarN0 != null && this.f5995Z0 == null) {
            if (N.f33109a < 23 || O10 == 0 || this.f5993X0) {
                E1();
                n1();
            } else {
                M2(jVarN0, O10);
            }
        }
        if (O10 == 0 || O10 == this.f5999d1) {
            this.f6011p1 = null;
            F f10 = this.f5995Z0;
            if (f10 != null) {
                f10.y();
            }
        } else {
            y2();
            if (state == 2) {
                this.f5990U0.e(true);
            }
        }
        A2();
    }

    private boolean S2(E0.m mVar) {
        if (N.f33109a < 23 || this.f6013r1 || e2(mVar.f1760a)) {
            return false;
        }
        return !mVar.f1766g || m.j(this.f5984O0);
    }

    private void U2() {
        E0.j jVarN0 = N0();
        if (jVarN0 != null && N.f33109a >= 35) {
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.f6012q1));
            jVarN0.b(bundle);
        }
    }

    private static boolean d2() {
        return N.f33109a >= 21;
    }

    private static void f2(MediaFormat mediaFormat, int i10) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i10);
    }

    private static boolean g2() {
        return "NVIDIA".equals(N.f33111c);
    }

    private static boolean i2() {
        byte b10 = 26;
        int i10 = N.f33109a;
        if (i10 <= 28) {
            String str = N.f33110b;
            str.getClass();
            switch (str) {
                case "dangal":
                case "dangalFHD":
                case "dangalUHD":
                case "oneday":
                case "aquaman":
                case "magnolia":
                case "once":
                case "machuca":
                    return true;
            }
        }
        if (i10 <= 27 && "HWEML".equals(N.f33110b)) {
            return true;
        }
        String str2 = N.f33112d;
        str2.getClass();
        switch (str2) {
            case "AFTJMST12":
            case "AFTKMST12":
            case "AFTA":
            case "AFTN":
            case "AFTR":
            case "AFTEU011":
            case "AFTEU014":
            case "AFTSO001":
            case "AFTEUFF014":
                return true;
            default:
                if (i10 <= 26) {
                    String str3 = N.f33110b;
                    str3.getClass();
                    switch (str3.hashCode()) {
                        case -2144781245:
                            b10 = !str3.equals("GIONEE_SWW1609") ? (byte) -1 : (byte) 0;
                            break;
                        case -2144781185:
                            b10 = !str3.equals("GIONEE_SWW1627") ? (byte) -1 : (byte) 1;
                            break;
                        case -2144781160:
                            b10 = !str3.equals("GIONEE_SWW1631") ? (byte) -1 : (byte) 2;
                            break;
                        case -2097309513:
                            b10 = !str3.equals("K50a40") ? (byte) -1 : (byte) 3;
                            break;
                        case -2022874474:
                            b10 = !str3.equals("CP8676_I02") ? (byte) -1 : (byte) 4;
                            break;
                        case -1978993182:
                            b10 = !str3.equals("NX541J") ? (byte) -1 : (byte) 5;
                            break;
                        case -1978990237:
                            b10 = !str3.equals("NX573J") ? (byte) -1 : (byte) 6;
                            break;
                        case -1936688988:
                            b10 = !str3.equals("PGN528") ? (byte) -1 : (byte) 7;
                            break;
                        case -1936688066:
                            b10 = !str3.equals("PGN610") ? (byte) -1 : (byte) 8;
                            break;
                        case -1936688065:
                            b10 = !str3.equals("PGN611") ? (byte) -1 : (byte) 9;
                            break;
                        case -1931988508:
                            b10 = !str3.equals("AquaPowerM") ? (byte) -1 : (byte) 10;
                            break;
                        case -1885099851:
                            b10 = !str3.equals("RAIJIN") ? (byte) -1 : (byte) 11;
                            break;
                        case -1696512866:
                            b10 = !str3.equals("XT1663") ? (byte) -1 : (byte) 12;
                            break;
                        case -1680025915:
                            b10 = !str3.equals("ComioS1") ? (byte) -1 : (byte) 13;
                            break;
                        case -1615810839:
                            b10 = !str3.equals("Phantom6") ? (byte) -1 : (byte) 14;
                            break;
                        case -1600724499:
                            b10 = !str3.equals("pacificrim") ? (byte) -1 : (byte) 15;
                            break;
                        case -1554255044:
                            b10 = !str3.equals("vernee_M5") ? (byte) -1 : (byte) 16;
                            break;
                        case -1481772737:
                            b10 = !str3.equals("panell_dl") ? (byte) -1 : (byte) 17;
                            break;
                        case -1481772730:
                            b10 = !str3.equals("panell_ds") ? (byte) -1 : (byte) 18;
                            break;
                        case -1481772729:
                            b10 = !str3.equals("panell_dt") ? (byte) -1 : (byte) 19;
                            break;
                        case -1320080169:
                            b10 = !str3.equals("GiONEE_GBL7319") ? (byte) -1 : (byte) 20;
                            break;
                        case -1217592143:
                            b10 = !str3.equals("BRAVIA_ATV2") ? (byte) -1 : (byte) 21;
                            break;
                        case -1180384755:
                            b10 = !str3.equals("iris60") ? (byte) -1 : (byte) 22;
                            break;
                        case -1139198265:
                            b10 = !str3.equals("Slate_Pro") ? (byte) -1 : (byte) 23;
                            break;
                        case -1052835013:
                            b10 = !str3.equals("namath") ? (byte) -1 : (byte) 24;
                            break;
                        case -993250464:
                            b10 = !str3.equals("A10-70F") ? (byte) -1 : (byte) 25;
                            break;
                        case -993250458:
                            if (!str3.equals("A10-70L")) {
                                b10 = -1;
                            }
                            break;
                        case -965403638:
                            b10 = !str3.equals("s905x018") ? (byte) -1 : (byte) 27;
                            break;
                        case -958336948:
                            b10 = !str3.equals("ELUGA_Ray_X") ? (byte) -1 : (byte) 28;
                            break;
                        case -879245230:
                            b10 = !str3.equals("tcl_eu") ? (byte) -1 : (byte) 29;
                            break;
                        case -842500323:
                            b10 = !str3.equals("nicklaus_f") ? (byte) -1 : (byte) 30;
                            break;
                        case -821392978:
                            b10 = !str3.equals("A7000-a") ? (byte) -1 : (byte) 31;
                            break;
                        case -797483286:
                            b10 = !str3.equals("SVP-DTV15") ? (byte) -1 : (byte) 32;
                            break;
                        case -794946968:
                            b10 = !str3.equals("watson") ? (byte) -1 : (byte) 33;
                            break;
                        case -788334647:
                            b10 = !str3.equals("whyred") ? (byte) -1 : (byte) 34;
                            break;
                        case -782144577:
                            b10 = !str3.equals("OnePlus5T") ? (byte) -1 : (byte) 35;
                            break;
                        case -575125681:
                            b10 = !str3.equals("GiONEE_CBL7513") ? (byte) -1 : (byte) 36;
                            break;
                        case -521118391:
                            b10 = !str3.equals("GIONEE_GBL7360") ? (byte) -1 : (byte) 37;
                            break;
                        case -430914369:
                            b10 = !str3.equals("Pixi4-7_3G") ? (byte) -1 : (byte) 38;
                            break;
                        case -290434366:
                            b10 = !str3.equals("taido_row") ? (byte) -1 : (byte) 39;
                            break;
                        case -282781963:
                            b10 = !str3.equals("BLACK-1X") ? (byte) -1 : (byte) 40;
                            break;
                        case -277133239:
                            b10 = !str3.equals("Z12_PRO") ? (byte) -1 : (byte) 41;
                            break;
                        case -173639913:
                            b10 = !str3.equals("ELUGA_A3_Pro") ? (byte) -1 : (byte) 42;
                            break;
                        case -56598463:
                            b10 = !str3.equals("woods_fn") ? (byte) -1 : (byte) 43;
                            break;
                        case 2126:
                            b10 = !str3.equals("C1") ? (byte) -1 : (byte) 44;
                            break;
                        case 2564:
                            b10 = !str3.equals("Q5") ? (byte) -1 : (byte) 45;
                            break;
                        case 2715:
                            b10 = !str3.equals("V1") ? (byte) -1 : (byte) 46;
                            break;
                        case 2719:
                            b10 = !str3.equals("V5") ? (byte) -1 : (byte) 47;
                            break;
                        case 3091:
                            b10 = !str3.equals("b5") ? (byte) -1 : (byte) 48;
                            break;
                        case 3483:
                            b10 = !str3.equals("mh") ? (byte) -1 : (byte) 49;
                            break;
                        case 73405:
                            b10 = !str3.equals("JGZ") ? (byte) -1 : (byte) 50;
                            break;
                        case 75537:
                            b10 = !str3.equals("M04") ? (byte) -1 : (byte) 51;
                            break;
                        case 75739:
                            b10 = !str3.equals("M5c") ? (byte) -1 : (byte) 52;
                            break;
                        case 76779:
                            b10 = !str3.equals("MX6") ? (byte) -1 : (byte) 53;
                            break;
                        case 78669:
                            b10 = !str3.equals("P85") ? (byte) -1 : (byte) 54;
                            break;
                        case 79305:
                            b10 = !str3.equals("PLE") ? (byte) -1 : (byte) 55;
                            break;
                        case 80618:
                            b10 = !str3.equals("QX1") ? (byte) -1 : (byte) 56;
                            break;
                        case 88274:
                            b10 = !str3.equals("Z80") ? (byte) -1 : (byte) 57;
                            break;
                        case 98846:
                            b10 = !str3.equals("cv1") ? (byte) -1 : (byte) 58;
                            break;
                        case 98848:
                            b10 = !str3.equals("cv3") ? (byte) -1 : (byte) 59;
                            break;
                        case 99329:
                            b10 = !str3.equals("deb") ? (byte) -1 : (byte) 60;
                            break;
                        case 101481:
                            b10 = !str3.equals("flo") ? (byte) -1 : (byte) 61;
                            break;
                        case 1513190:
                            b10 = !str3.equals("1601") ? (byte) -1 : (byte) 62;
                            break;
                        case 1514184:
                            b10 = !str3.equals("1713") ? (byte) -1 : (byte) 63;
                            break;
                        case 1514185:
                            b10 = !str3.equals("1714") ? (byte) -1 : (byte) 64;
                            break;
                        case 2133089:
                            b10 = !str3.equals("F01H") ? (byte) -1 : (byte) 65;
                            break;
                        case 2133091:
                            b10 = !str3.equals("F01J") ? (byte) -1 : (byte) 66;
                            break;
                        case 2133120:
                            b10 = !str3.equals("F02H") ? (byte) -1 : (byte) 67;
                            break;
                        case 2133151:
                            b10 = !str3.equals("F03H") ? (byte) -1 : (byte) 68;
                            break;
                        case 2133182:
                            b10 = !str3.equals("F04H") ? (byte) -1 : (byte) 69;
                            break;
                        case 2133184:
                            b10 = !str3.equals("F04J") ? (byte) -1 : (byte) 70;
                            break;
                        case 2436959:
                            b10 = !str3.equals("P681") ? (byte) -1 : (byte) 71;
                            break;
                        case 2463773:
                            b10 = !str3.equals("Q350") ? (byte) -1 : (byte) 72;
                            break;
                        case 2464648:
                            b10 = !str3.equals("Q427") ? (byte) -1 : (byte) 73;
                            break;
                        case 2689555:
                            b10 = !str3.equals("XE2X") ? (byte) -1 : (byte) 74;
                            break;
                        case 3154429:
                            b10 = !str3.equals("fugu") ? (byte) -1 : (byte) 75;
                            break;
                        case 3284551:
                            b10 = !str3.equals("kate") ? (byte) -1 : (byte) 76;
                            break;
                        case 3351335:
                            b10 = !str3.equals("mido") ? (byte) -1 : (byte) 77;
                            break;
                        case 3386211:
                            b10 = !str3.equals("p212") ? (byte) -1 : (byte) 78;
                            break;
                        case 41325051:
                            b10 = !str3.equals("MEIZU_M5") ? (byte) -1 : (byte) 79;
                            break;
                        case 51349633:
                            b10 = !str3.equals("601LV") ? (byte) -1 : (byte) 80;
                            break;
                        case 51350594:
                            b10 = !str3.equals("602LV") ? (byte) -1 : (byte) 81;
                            break;
                        case 55178625:
                            b10 = !str3.equals("Aura_Note_2") ? (byte) -1 : (byte) 82;
                            break;
                        case 61542055:
                            b10 = !str3.equals("A1601") ? (byte) -1 : (byte) 83;
                            break;
                        case 65355429:
                            b10 = !str3.equals("E5643") ? (byte) -1 : (byte) 84;
                            break;
                        case 66214468:
                            b10 = !str3.equals("F3111") ? (byte) -1 : (byte) 85;
                            break;
                        case 66214470:
                            b10 = !str3.equals("F3113") ? (byte) -1 : (byte) 86;
                            break;
                        case 66214473:
                            b10 = !str3.equals("F3116") ? (byte) -1 : (byte) 87;
                            break;
                        case 66215429:
                            b10 = !str3.equals("F3211") ? (byte) -1 : (byte) 88;
                            break;
                        case 66215431:
                            b10 = !str3.equals("F3213") ? (byte) -1 : (byte) 89;
                            break;
                        case 66215433:
                            b10 = !str3.equals("F3215") ? (byte) -1 : (byte) 90;
                            break;
                        case 66216390:
                            b10 = !str3.equals("F3311") ? (byte) -1 : (byte) 91;
                            break;
                        case 76402249:
                            b10 = !str3.equals("PRO7S") ? (byte) -1 : (byte) 92;
                            break;
                        case 76404105:
                            b10 = !str3.equals("Q4260") ? (byte) -1 : (byte) 93;
                            break;
                        case 76404911:
                            b10 = !str3.equals("Q4310") ? (byte) -1 : (byte) 94;
                            break;
                        case 80963634:
                            b10 = !str3.equals("V23GB") ? (byte) -1 : (byte) 95;
                            break;
                        case 82882791:
                            b10 = !str3.equals("X3_HK") ? (byte) -1 : (byte) 96;
                            break;
                        case 98715550:
                            b10 = !str3.equals("i9031") ? (byte) -1 : (byte) 97;
                            break;
                        case 101370885:
                            b10 = !str3.equals("l5460") ? (byte) -1 : (byte) 98;
                            break;
                        case 102844228:
                            b10 = !str3.equals("le_x6") ? (byte) -1 : (byte) 99;
                            break;
                        case 165221241:
                            b10 = !str3.equals("A2016a40") ? (byte) -1 : (byte) 100;
                            break;
                        case 182191441:
                            b10 = !str3.equals("CPY83_I00") ? (byte) -1 : (byte) 101;
                            break;
                        case 245388979:
                            b10 = !str3.equals("marino_f") ? (byte) -1 : (byte) 102;
                            break;
                        case 287431619:
                            b10 = !str3.equals("griffin") ? (byte) -1 : (byte) 103;
                            break;
                        case 307593612:
                            b10 = !str3.equals("A7010a48") ? (byte) -1 : (byte) 104;
                            break;
                        case 308517133:
                            b10 = !str3.equals("A7020a48") ? (byte) -1 : (byte) 105;
                            break;
                        case 316215098:
                            b10 = !str3.equals("TB3-730F") ? (byte) -1 : (byte) 106;
                            break;
                        case 316215116:
                            b10 = !str3.equals("TB3-730X") ? (byte) -1 : (byte) 107;
                            break;
                        case 316246811:
                            b10 = !str3.equals("TB3-850F") ? (byte) -1 : (byte) 108;
                            break;
                        case 316246818:
                            b10 = !str3.equals("TB3-850M") ? (byte) -1 : (byte) 109;
                            break;
                        case 407160593:
                            b10 = !str3.equals("Pixi5-10_4G") ? (byte) -1 : (byte) 110;
                            break;
                        case 507412548:
                            b10 = !str3.equals("QM16XE_U") ? (byte) -1 : (byte) 111;
                            break;
                        case 793982701:
                            b10 = !str3.equals("GIONEE_WBL5708") ? (byte) -1 : (byte) 112;
                            break;
                        case 794038622:
                            b10 = !str3.equals("GIONEE_WBL7365") ? (byte) -1 : (byte) 113;
                            break;
                        case 794040393:
                            b10 = !str3.equals("GIONEE_WBL7519") ? (byte) -1 : (byte) 114;
                            break;
                        case 835649806:
                            b10 = !str3.equals("manning") ? (byte) -1 : (byte) 115;
                            break;
                        case 917340916:
                            b10 = !str3.equals("A7000plus") ? (byte) -1 : (byte) 116;
                            break;
                        case 958008161:
                            b10 = !str3.equals("j2xlteins") ? (byte) -1 : (byte) 117;
                            break;
                        case 1060579533:
                            b10 = !str3.equals("panell_d") ? (byte) -1 : (byte) 118;
                            break;
                        case 1150207623:
                            b10 = !str3.equals("LS-5017") ? (byte) -1 : (byte) 119;
                            break;
                        case 1176899427:
                            b10 = !str3.equals("itel_S41") ? (byte) -1 : (byte) 120;
                            break;
                        case 1280332038:
                            b10 = !str3.equals("hwALE-H") ? (byte) -1 : (byte) 121;
                            break;
                        case 1306947716:
                            b10 = !str3.equals("EverStar_S") ? (byte) -1 : (byte) 122;
                            break;
                        case 1349174697:
                            b10 = !str3.equals("htc_e56ml_dtul") ? (byte) -1 : (byte) 123;
                            break;
                        case 1522194893:
                            b10 = !str3.equals("woods_f") ? (byte) -1 : (byte) 124;
                            break;
                        case 1691543273:
                            b10 = !str3.equals("CPH1609") ? (byte) -1 : (byte) 125;
                            break;
                        case 1691544261:
                            b10 = !str3.equals("CPH1715") ? (byte) -1 : (byte) 126;
                            break;
                        case 1709443163:
                            b10 = !str3.equals("iball8735_9806") ? (byte) -1 : (byte) 127;
                            break;
                        case 1865889110:
                            b10 = !str3.equals("santoni") ? (byte) -1 : (byte) 128;
                            break;
                        case 1906253259:
                            b10 = !str3.equals("PB2-670M") ? (byte) -1 : (byte) 129;
                            break;
                        case 1977196784:
                            b10 = !str3.equals("Infinix-X572") ? (byte) -1 : (byte) 130;
                            break;
                        case 2006372676:
                            b10 = !str3.equals("BRAVIA_ATV3_4K") ? (byte) -1 : (byte) 131;
                            break;
                        case 2019281702:
                            b10 = !str3.equals("DM-01K") ? (byte) -1 : (byte) 132;
                            break;
                        case 2029784656:
                            b10 = !str3.equals("HWBLN-H") ? (byte) -1 : (byte) 133;
                            break;
                        case 2030379515:
                            b10 = !str3.equals("HWCAM-H") ? (byte) -1 : (byte) 134;
                            break;
                        case 2033393791:
                            b10 = !str3.equals("ASUS_X00AD_2") ? (byte) -1 : (byte) 135;
                            break;
                        case 2047190025:
                            b10 = !str3.equals("ELUGA_Note") ? (byte) -1 : (byte) 136;
                            break;
                        case 2047252157:
                            b10 = !str3.equals("ELUGA_Prim") ? (byte) -1 : (byte) 137;
                            break;
                        case 2048319463:
                            b10 = !str3.equals("HWVNS-H") ? (byte) -1 : (byte) 138;
                            break;
                        case 2048855701:
                            b10 = !str3.equals("HWWAS-H") ? (byte) -1 : (byte) 139;
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    switch (b10) {
                        default:
                            str2.getClass();
                            if (!str2.equals("JSN-L21")) {
                            }
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case Spacing.BLOCK /* 9 */:
                        case Spacing.BLOCK_END /* 10 */:
                        case Spacing.BLOCK_START /* 11 */:
                        case 12:
                        case 13:
                        case 14:
                        case SentryLockReason.ANY /* 15 */:
                        case 16:
                        case 17:
                        case 18:
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                        case InsetBoxShadowDrawableKt.MIN_INSET_BOX_SHADOW_SDK_VERSION /* 29 */:
                        case 30:
                        case 31:
                        case com.amazon.c.a.a.c.f18035h /* 32 */:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case PurchaseParamsValidator.MAX_NUMBER_OF_ADD_ON_PRODUCTS /* 49 */:
                        case 50:
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                        case 58:
                        case 59:
                        case 60:
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                        case 68:
                        case 69:
                        case 70:
                        case 71:
                        case 72:
                        case 73:
                        case 74:
                        case 75:
                        case 76:
                        case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 77 */:
                        case 78:
                        case 79:
                        case EventsFileHelper.MAX_EVENT_PROPERTY_SIZE /* 80 */:
                        case 81:
                        case 82:
                        case 83:
                        case 84:
                        case 85:
                        case 86:
                        case 87:
                        case 88:
                        case 89:
                        case 90:
                        case 91:
                        case 92:
                        case 93:
                        case 94:
                        case 95:
                        case 96:
                        case 97:
                        case 98:
                        case 99:
                        case 100:
                        case ReactStage.ON_ATTACH_TO_INSTANCE /* 101 */:
                        case 102:
                        case 103:
                        case 104:
                        case 105:
                        case 106:
                        case 107:
                        case 108:
                        case 109:
                        case 110:
                        case 111:
                        case 112:
                        case 113:
                        case 114:
                        case 115:
                        case 116:
                        case 117:
                        case 118:
                        case 119:
                        case 120:
                        case 121:
                        case 122:
                        case 123:
                        case 124:
                        case 125:
                        case 126:
                        case 127:
                        case CipherStorageKeystoreAesGcm.IV.TAG_LENGTH /* 128 */:
                        case 129:
                        case 130:
                        case 131:
                        case 132:
                        case 133:
                        case 134:
                        case 135:
                        case 136:
                        case 137:
                        case 138:
                        case 139:
                            return true;
                    }
                }
                return false;
        }
    }

    public static int k2(E0.m mVar, C2212t c2212t) {
        int iIntValue;
        byte b10 = 1;
        int i10 = c2212t.f31426t;
        int i11 = c2212t.f31427u;
        if (i10 == -1 || i11 == -1) {
            return -1;
        }
        String str = (String) AbstractC2240a.e(c2212t.f31420n);
        if ("video/dolby-vision".equals(str)) {
            Pair pairR = E0.F.r(c2212t);
            str = (pairR == null || !((iIntValue = ((Integer) pairR.first).intValue()) == 512 || iIntValue == 1 || iIntValue == 2)) ? "video/hevc" : "video/avc";
        }
        str.getClass();
        switch (str.hashCode()) {
            case -1664118616:
                b10 = !str.equals("video/3gpp") ? (byte) -1 : (byte) 0;
                break;
            case -1662735862:
                if (!str.equals("video/av01")) {
                    b10 = -1;
                }
                break;
            case -1662541442:
                b10 = !str.equals("video/hevc") ? (byte) -1 : (byte) 2;
                break;
            case 1187890754:
                b10 = !str.equals("video/mp4v-es") ? (byte) -1 : (byte) 3;
                break;
            case 1331836730:
                b10 = !str.equals("video/avc") ? (byte) -1 : (byte) 4;
                break;
            case 1599127256:
                b10 = !str.equals("video/x-vnd.on2.vp8") ? (byte) -1 : (byte) 5;
                break;
            case 1599127257:
                b10 = !str.equals("video/x-vnd.on2.vp9") ? (byte) -1 : (byte) 6;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
            case 1:
            case 3:
            case 5:
                return p2(i10 * i11, 2);
            case 2:
                return Math.max(2097152, p2(i10 * i11, 2));
            case 4:
                String str2 = N.f33112d;
                if ("BRAVIA 4K 2015".equals(str2) || ("Amazon".equals(N.f33111c) && ("KFSOWI".equals(str2) || ("AFTS".equals(str2) && mVar.f1766g)))) {
                    return -1;
                }
                return p2(N.k(i10, 16) * N.k(i11, 16) * 256, 2);
            case 6:
                return p2(i10 * i11, 4);
            default:
                return -1;
        }
    }

    private static Point l2(E0.m mVar, C2212t c2212t) {
        int i10 = c2212t.f31427u;
        int i11 = c2212t.f31426t;
        boolean z10 = i10 > i11;
        int i12 = z10 ? i10 : i11;
        if (z10) {
            i10 = i11;
        }
        float f10 = i10 / i12;
        for (int i13 : f5981v1) {
            int i14 = (int) (i13 * f10);
            if (i13 <= i12 || i14 <= i10) {
                break;
            }
            if (N.f33109a >= 21) {
                int i15 = z10 ? i14 : i13;
                if (!z10) {
                    i13 = i14;
                }
                Point pointB = mVar.b(i15, i13);
                float f11 = c2212t.f31428v;
                if (pointB != null && mVar.u(pointB.x, pointB.y, f11)) {
                    return pointB;
                }
            } else {
                try {
                    int iK = N.k(i13, 16) * 16;
                    int iK2 = N.k(i14, 16) * 16;
                    if (iK * iK2 <= E0.F.L()) {
                        int i16 = z10 ? iK2 : iK;
                        if (!z10) {
                            iK = iK2;
                        }
                        return new Point(i16, iK);
                    }
                } catch (E0.F.c unused) {
                }
            }
        }
        return null;
    }

    private static List n2(Context context, E0.w wVar, C2212t c2212t, boolean z10, boolean z11) {
        String str = c2212t.f31420n;
        if (str == null) {
            return AbstractC1768x.w();
        }
        if (N.f33109a >= 26 && "video/dolby-vision".equals(str) && !b.a(context)) {
            List listN = E0.F.n(wVar, c2212t, z10, z11);
            if (!listN.isEmpty()) {
                return listN;
            }
        }
        return E0.F.v(wVar, c2212t, z10, z11);
    }

    protected static int o2(E0.m mVar, C2212t c2212t) {
        if (c2212t.f31421o == -1) {
            return k2(mVar, c2212t);
        }
        int size = c2212t.f31423q.size();
        int length = 0;
        for (int i10 = 0; i10 < size; i10++) {
            length += ((byte[]) c2212t.f31423q.get(i10)).length;
        }
        return c2212t.f31421o + length;
    }

    private static int p2(int i10, int i11) {
        return (i10 * 3) / (i11 * 2);
    }

    private void s2() {
        if (this.f6004i1 > 0) {
            long jC = T().c();
            this.f5987R0.n(this.f6004i1, jC - this.f6003h1);
            this.f6004i1 = 0;
            this.f6003h1 = jC;
        }
    }

    private void t2() {
        if (!this.f5990U0.i() || this.f5998c1 == null) {
            return;
        }
        C2();
    }

    private void u2() {
        int i10 = this.f6008m1;
        if (i10 != 0) {
            this.f5987R0.r(this.f6007l1, i10);
            this.f6007l1 = 0L;
            this.f6008m1 = 0;
        }
    }

    private void v2(T t10) {
        if (t10.equals(T.f31243e) || t10.equals(this.f6011p1)) {
            return;
        }
        this.f6011p1 = t10;
        this.f5987R0.t(t10);
    }

    private boolean w2(E0.j jVar, int i10, long j10, C2212t c2212t) {
        long jG = this.f5991V0.g();
        long jF = this.f5991V0.f();
        if (N.f33109a >= 21) {
            if (R2() && jG == this.f6009n1) {
                T2(jVar, i10, j10);
            } else {
                B2(j10, jG, c2212t);
                J2(jVar, i10, j10, jG);
                jG = jG;
            }
            W2(jF);
            this.f6009n1 = jG;
            return true;
        }
        if (jF >= 30000) {
            return false;
        }
        if (jF > 11000) {
            try {
                Thread.sleep((jF - 10000) / 1000);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        B2(j10, jG, c2212t);
        H2(jVar, i10, j10);
        W2(jF);
        return true;
    }

    private void x2() {
        Surface surface = this.f5998c1;
        if (surface == null || !this.f6001f1) {
            return;
        }
        this.f5987R0.q(surface);
    }

    private void y2() {
        T t10 = this.f6011p1;
        if (t10 != null) {
            this.f5987R0.t(t10);
        }
    }

    private void z2(MediaFormat mediaFormat) {
        F f10 = this.f5995Z0;
        if (f10 == null || f10.r()) {
            return;
        }
        mediaFormat.setInteger("allow-frame-drop", 0);
    }

    @Override // E0.t
    protected boolean A1(long j10, long j11, E0.j jVar, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, C2212t c2212t) throws C1221h {
        AbstractC2240a.e(jVar);
        long jX0 = j12 - X0();
        int iC = this.f5990U0.c(j12, j10, j11, Y0(), z11, this.f5991V0);
        if (iC == 4) {
            return false;
        }
        if (z10 && !z11) {
            T2(jVar, i10, jX0);
            return true;
        }
        if (this.f5998c1 == this.f5999d1 && this.f5995Z0 == null) {
            if (this.f5991V0.f() >= 30000) {
                return false;
            }
            T2(jVar, i10, jX0);
            W2(this.f5991V0.f());
            return true;
        }
        F f10 = this.f5995Z0;
        if (f10 != null) {
            try {
                f10.h(j10, j11);
                long jL = this.f5995Z0.l(j12 + j2(), z11);
                if (jL == -9223372036854775807L) {
                    return false;
                }
                I2(jVar, i10, jX0, jL);
                return true;
            } catch (F.b e10) {
                throw R(e10, e10.f5914a, 7001);
            }
        }
        if (iC == 0) {
            long jB = T().b();
            B2(jX0, jB, c2212t);
            I2(jVar, i10, jX0, jB);
            W2(this.f5991V0.f());
            return true;
        }
        if (iC == 1) {
            return w2((E0.j) AbstractC2240a.i(jVar), i10, jX0, c2212t);
        }
        if (iC == 2) {
            h2(jVar, i10, jX0);
            W2(this.f5991V0.f());
            return true;
        }
        if (iC != 3) {
            if (iC == 5) {
                return false;
            }
            throw new IllegalStateException(String.valueOf(iC));
        }
        T2(jVar, i10, jX0);
        W2(this.f5991V0.f());
        return true;
    }

    @Override // Q0.q.b
    public boolean B(long j10, long j11, long j12, boolean z10, boolean z11) {
        return O2(j10, j12, z10) && r2(j11, z11);
    }

    @Override // E0.t
    protected E0.l B0(Throwable th, E0.m mVar) {
        return new j(th, mVar, this.f5998c1);
    }

    protected void D2(long j10) {
        X1(j10);
        v2(this.f6010o1);
        this.f1791J0.f36316e++;
        t2();
        v1(j10);
    }

    @Override // E0.t
    protected void G1() {
        super.G1();
        this.f6006k1 = 0;
    }

    protected void H2(E0.j jVar, int i10, long j10) {
        I.a("releaseOutputBuffer");
        jVar.n(i10, true);
        I.b();
        this.f1791J0.f36316e++;
        this.f6005j1 = 0;
        if (this.f5995Z0 == null) {
            v2(this.f6010o1);
            t2();
        }
    }

    @Override // E0.t, androidx.media3.exoplayer.t0
    public void I(float f10, float f11) throws C1221h {
        super.I(f10, f11);
        F f12 = this.f5995Z0;
        if (f12 != null) {
            f12.x(f10);
        } else {
            this.f5990U0.r(f10);
        }
    }

    @Override // Q0.q.b
    public boolean J(long j10, long j11, boolean z10) {
        return P2(j10, j11, z10);
    }

    protected void J2(E0.j jVar, int i10, long j10, long j11) {
        I.a("releaseOutputBuffer");
        jVar.j(i10, j11);
        I.b();
        this.f1791J0.f36316e++;
        this.f6005j1 = 0;
        if (this.f5995Z0 == null) {
            v2(this.f6010o1);
            t2();
        }
    }

    protected void M2(E0.j jVar, Surface surface) {
        jVar.h(surface);
    }

    public void N2(List list) {
        this.f5997b1 = list;
        F f10 = this.f5995Z0;
        if (f10 != null) {
            f10.o(list);
        }
    }

    @Override // E0.t
    protected int O0(p269u0.f fVar) {
        return (N.f33109a < 34 || !this.f6013r1 || fVar.f36091f >= X()) ? 0 : 32;
    }

    protected boolean O2(long j10, long j11, boolean z10) {
        return j10 < -500000 && !z10;
    }

    protected boolean P2(long j10, long j11, boolean z10) {
        return j10 < -30000 && !z10;
    }

    @Override // E0.t
    protected boolean Q0() {
        return this.f6013r1 && N.f33109a < 23;
    }

    @Override // E0.t
    protected boolean Q1(E0.m mVar) {
        return this.f5998c1 != null || S2(mVar);
    }

    protected boolean Q2(long j10, long j11) {
        return j10 < -30000 && j11 > 100000;
    }

    @Override // E0.t
    protected float R0(float f10, C2212t c2212t, C2212t[] c2212tArr) {
        float fMax = -1.0f;
        for (C2212t c2212t2 : c2212tArr) {
            float f11 = c2212t2.f31428v;
            if (f11 != -1.0f) {
                fMax = Math.max(fMax, f11);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f10;
    }

    protected boolean R2() {
        return true;
    }

    @Override // E0.t
    protected List T0(E0.w wVar, C2212t c2212t, boolean z10) {
        return E0.F.w(n2(this.f5984O0, wVar, c2212t, z10, this.f6013r1), c2212t);
    }

    @Override // E0.t
    protected int T1(E0.w wVar, C2212t c2212t) {
        boolean z10;
        int i10 = 0;
        if (!p152l0.B.s(c2212t.f31420n)) {
            return u0.s(0);
        }
        boolean z11 = c2212t.f31424r != null;
        List listN2 = n2(this.f5984O0, wVar, c2212t, z11, false);
        if (z11 && listN2.isEmpty()) {
            listN2 = n2(this.f5984O0, wVar, c2212t, false, false);
        }
        if (listN2.isEmpty()) {
            return u0.s(1);
        }
        if (!E0.t.U1(c2212t)) {
            return u0.s(2);
        }
        E0.m mVar = (E0.m) listN2.get(0);
        boolean zM = mVar.m(c2212t);
        if (!zM) {
            int i11 = 1;
            while (true) {
                if (i11 >= listN2.size()) {
                    z10 = true;
                    break;
                }
                E0.m mVar2 = (E0.m) listN2.get(i11);
                if (mVar2.m(c2212t)) {
                    z10 = false;
                    zM = true;
                    mVar = mVar2;
                    break;
                }
                i11++;
            }
        } else {
            z10 = true;
            break;
        }
        int i12 = zM ? 4 : 3;
        int i13 = mVar.p(c2212t) ? 16 : 8;
        int i14 = mVar.f1767h ? 64 : 0;
        int i15 = z10 ? CipherStorageKeystoreAesGcm.IV.TAG_LENGTH : 0;
        if (N.f33109a >= 26 && "video/dolby-vision".equals(c2212t.f31420n) && !b.a(this.f5984O0)) {
            i15 = 256;
        }
        if (zM) {
            List listN3 = n2(this.f5984O0, wVar, c2212t, z11, true);
            if (!listN3.isEmpty()) {
                E0.m mVar3 = (E0.m) E0.F.w(listN3, c2212t).get(0);
                if (mVar3.m(c2212t) && mVar3.p(c2212t)) {
                    i10 = 32;
                }
            }
        }
        return u0.n(i12, i13, i10, i14, i15);
    }

    protected void T2(E0.j jVar, int i10, long j10) {
        I.a("skipVideoBuffer");
        jVar.n(i10, false);
        I.b();
        this.f1791J0.f36317f++;
    }

    protected void V2(int i10, int i11) {
        p282v0.k kVar = this.f1791J0;
        kVar.f36319h += i10;
        int i12 = i10 + i11;
        kVar.f36318g += i12;
        this.f6004i1 += i12;
        int i13 = this.f6005j1 + i12;
        this.f6005j1 = i13;
        kVar.f36320i = Math.max(i13, kVar.f36320i);
        int i14 = this.f5988S0;
        if (i14 <= 0 || this.f6004i1 < i14) {
            return;
        }
        s2();
    }

    @Override // E0.t
    protected E0.j.a W0(E0.m mVar, C2212t c2212t, MediaCrypto mediaCrypto, float f10) {
        m mVar2 = this.f5999d1;
        if (mVar2 != null && mVar2.f6025a != mVar.f1766g) {
            G2();
        }
        String str = mVar.f1762c;
        c cVarM2 = m2(mVar, c2212t, Z());
        this.f5992W0 = cVarM2;
        MediaFormat mediaFormatQ2 = q2(c2212t, str, cVarM2, f10, this.f5989T0, this.f6013r1 ? this.f6014s1 : 0);
        if (this.f5998c1 == null) {
            if (!S2(mVar)) {
                throw new IllegalStateException();
            }
            if (this.f5999d1 == null) {
                this.f5999d1 = m.o(this.f5984O0, mVar.f1766g);
            }
            this.f5998c1 = this.f5999d1;
        }
        z2(mediaFormatQ2);
        F f11 = this.f5995Z0;
        return E0.j.a.b(mVar, mediaFormatQ2, c2212t, f11 != null ? f11.u() : this.f5998c1, mediaCrypto);
    }

    protected void W2(long j10) {
        this.f1791J0.a(j10);
        this.f6007l1 += j10;
        this.f6008m1++;
    }

    @Override // E0.t, androidx.media3.exoplayer.t0
    public boolean b() {
        m mVar;
        F f10;
        boolean z10 = super.b() && ((f10 = this.f5995Z0) == null || f10.b());
        if (z10 && (((mVar = this.f5999d1) != null && this.f5998c1 == mVar) || N0() == null || this.f6013r1)) {
            return true;
        }
        return this.f5990U0.d(z10);
    }

    @Override // E0.t, androidx.media3.exoplayer.AbstractC1217d
    protected void b0() {
        this.f6011p1 = null;
        F f10 = this.f5995Z0;
        if (f10 != null) {
            f10.w();
        } else {
            this.f5990U0.g();
        }
        A2();
        this.f6001f1 = false;
        this.f6015t1 = null;
        try {
            super.b0();
        } finally {
            this.f5987R0.m(this.f1791J0);
            this.f5987R0.t(T.f31243e);
        }
    }

    @Override // E0.t
    protected void b1(p269u0.f fVar) {
        if (this.f5994Y0) {
            ByteBuffer byteBuffer = (ByteBuffer) AbstractC2240a.e(fVar.f36092g);
            if (byteBuffer.remaining() >= 7) {
                byte b10 = byteBuffer.get();
                short s10 = byteBuffer.getShort();
                short s11 = byteBuffer.getShort();
                byte b11 = byteBuffer.get();
                byte b12 = byteBuffer.get();
                byteBuffer.position(0);
                if (b10 == -75 && s10 == 60 && s11 == 1 && b11 == 4) {
                    if (b12 == 0 || b12 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        K2((E0.j) AbstractC2240a.e(N0()), bArr);
                    }
                }
            }
        }
    }

    @Override // E0.t, androidx.media3.exoplayer.t0
    public boolean c() {
        if (!super.c()) {
            return false;
        }
        F f10 = this.f5995Z0;
        return f10 == null || f10.c();
    }

    @Override // E0.t, androidx.media3.exoplayer.AbstractC1217d
    protected void c0(boolean z10, boolean z11) {
        super.c0(z10, z11);
        boolean z12 = U().f36296b;
        AbstractC2240a.g((z12 && this.f6014s1 == 0) ? false : true);
        if (this.f6013r1 != z12) {
            this.f6013r1 = z12;
            E1();
        }
        this.f5987R0.o(this.f1791J0);
        if (!this.f5996a1) {
            if ((this.f5997b1 != null || !this.f5986Q0) && this.f5995Z0 == null) {
                G gE = this.f5985P0;
                if (gE == null) {
                    gE = new C0844d.b(this.f5984O0, this.f5990U0).f(T()).e();
                }
                this.f5995Z0 = gE.b();
            }
            this.f5996a1 = true;
        }
        F f10 = this.f5995Z0;
        if (f10 == null) {
            this.f5990U0.o(T());
            this.f5990U0.h(z11);
            return;
        }
        f10.j(new a(), com.google.common.util.concurrent.s.a());
        p pVar = this.f6016u1;
        if (pVar != null) {
            this.f5995Z0.p(pVar);
        }
        if (this.f5998c1 != null && !this.f6000e1.equals(p191o0.D.f33092c)) {
            this.f5995Z0.k(this.f5998c1, this.f6000e1);
        }
        this.f5995Z0.x(Z0());
        List list = this.f5997b1;
        if (list != null) {
            this.f5995Z0.o(list);
        }
        this.f5995Z0.t(z11);
    }

    @Override // androidx.media3.exoplayer.AbstractC1217d
    protected void d0() {
        super.d0();
    }

    @Override // E0.t, androidx.media3.exoplayer.AbstractC1217d
    protected void e0(long j10, boolean z10) throws C1221h {
        F f10 = this.f5995Z0;
        if (f10 != null) {
            f10.z(true);
            this.f5995Z0.q(X0(), j2());
        }
        super.e0(j10, z10);
        if (this.f5995Z0 == null) {
            this.f5990U0.m();
        }
        if (z10) {
            this.f5990U0.e(false);
        }
        A2();
        this.f6005j1 = 0;
    }

    protected boolean e2(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (k.class) {
            try {
                if (!f5982w1) {
                    f5983x1 = i2();
                    f5982w1 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f5983x1;
    }

    @Override // androidx.media3.exoplayer.t0
    public void f() {
        F f10 = this.f5995Z0;
        if (f10 != null) {
            f10.f();
        } else {
            this.f5990U0.a();
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC1217d
    protected void f0() {
        super.f0();
        F f10 = this.f5995Z0;
        if (f10 == null || !this.f5986Q0) {
            return;
        }
        f10.release();
    }

    @Override // androidx.media3.exoplayer.t0, androidx.media3.exoplayer.u0
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // E0.t, androidx.media3.exoplayer.t0
    public void h(long j10, long j11) throws C1221h {
        super.h(j10, j11);
        F f10 = this.f5995Z0;
        if (f10 != null) {
            try {
                f10.h(j10, j11);
            } catch (F.b e10) {
                throw R(e10, e10.f5914a, 7001);
            }
        }
    }

    @Override // E0.t, androidx.media3.exoplayer.AbstractC1217d
    protected void h0() {
        try {
            super.h0();
        } finally {
            this.f5996a1 = false;
            if (this.f5999d1 != null) {
                G2();
            }
        }
    }

    protected void h2(E0.j jVar, int i10, long j10) {
        I.a("dropVideoBuffer");
        jVar.n(i10, false);
        I.b();
        V2(0, 1);
    }

    @Override // E0.t, androidx.media3.exoplayer.AbstractC1217d
    protected void i0() {
        super.i0();
        this.f6004i1 = 0;
        this.f6003h1 = T().c();
        this.f6007l1 = 0L;
        this.f6008m1 = 0;
        F f10 = this.f5995Z0;
        if (f10 != null) {
            f10.v();
        } else {
            this.f5990U0.k();
        }
    }

    @Override // E0.t, androidx.media3.exoplayer.AbstractC1217d
    protected void j0() {
        s2();
        u2();
        F f10 = this.f5995Z0;
        if (f10 != null) {
            f10.n();
        } else {
            this.f5990U0.l();
        }
        super.j0();
    }

    protected long j2() {
        return 0L;
    }

    protected c m2(E0.m mVar, C2212t c2212t, C2212t[] c2212tArr) {
        int iK2;
        int iMax = c2212t.f31426t;
        int iMax2 = c2212t.f31427u;
        int iO2 = o2(mVar, c2212t);
        if (c2212tArr.length == 1) {
            if (iO2 != -1 && (iK2 = k2(mVar, c2212t)) != -1) {
                iO2 = Math.min((int) (iO2 * 1.5f), iK2);
            }
            return new c(iMax, iMax2, iO2);
        }
        int length = c2212tArr.length;
        boolean z10 = false;
        for (int i10 = 0; i10 < length; i10++) {
            C2212t c2212tK = c2212tArr[i10];
            if (c2212t.f31395A != null && c2212tK.f31395A == null) {
                c2212tK = c2212tK.a().P(c2212t.f31395A).K();
            }
            if (mVar.e(c2212t, c2212tK).f36327d != 0) {
                int i11 = c2212tK.f31426t;
                z10 |= i11 == -1 || c2212tK.f31427u == -1;
                iMax = Math.max(iMax, i11);
                iMax2 = Math.max(iMax2, c2212tK.f31427u);
                iO2 = Math.max(iO2, o2(mVar, c2212tK));
            }
        }
        if (z10) {
            p191o0.q.h("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
            Point pointL2 = l2(mVar, c2212t);
            if (pointL2 != null) {
                iMax = Math.max(iMax, pointL2.x);
                iMax2 = Math.max(iMax2, pointL2.y);
                iO2 = Math.max(iO2, k2(mVar, c2212t.a().v0(iMax).Y(iMax2).K()));
                p191o0.q.h("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
            }
        }
        return new c(iMax, iMax2, iO2);
    }

    @Override // E0.t
    protected void p1(Exception exc) {
        p191o0.q.d("MediaCodecVideoRenderer", "Video codec error", exc);
        this.f5987R0.s(exc);
    }

    @Override // E0.t
    protected void q1(String str, E0.j.a aVar, long j10, long j11) {
        this.f5987R0.k(str, j10, j11);
        this.f5993X0 = e2(str);
        this.f5994Y0 = ((E0.m) AbstractC2240a.e(P0())).n();
        A2();
    }

    protected MediaFormat q2(C2212t c2212t, String str, c cVar, float f10, boolean z10, int i10) {
        Pair pairR;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", c2212t.f31426t);
        mediaFormat.setInteger("height", c2212t.f31427u);
        p191o0.t.e(mediaFormat, c2212t.f31423q);
        p191o0.t.c(mediaFormat, "frame-rate", c2212t.f31428v);
        p191o0.t.d(mediaFormat, "rotation-degrees", c2212t.f31429w);
        p191o0.t.b(mediaFormat, c2212t.f31395A);
        if ("video/dolby-vision".equals(c2212t.f31420n) && (pairR = E0.F.r(c2212t)) != null) {
            p191o0.t.d(mediaFormat, "profile", ((Integer) pairR.first).intValue());
        }
        mediaFormat.setInteger("max-width", cVar.f6018a);
        mediaFormat.setInteger("max-height", cVar.f6019b);
        p191o0.t.d(mediaFormat, "max-input-size", cVar.f6020c);
        int i11 = N.f33109a;
        if (i11 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f10 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f10);
            }
        }
        if (z10) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i10 != 0) {
            f2(mediaFormat, i10);
        }
        if (i11 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f6012q1));
        }
        return mediaFormat;
    }

    @Override // E0.t
    protected void r1(String str) {
        this.f5987R0.l(str);
    }

    protected boolean r2(long j10, boolean z10) throws C1221h {
        int iO0 = o0(j10);
        if (iO0 == 0) {
            return false;
        }
        if (z10) {
            p282v0.k kVar = this.f1791J0;
            kVar.f36315d += iO0;
            kVar.f36317f += this.f6006k1;
        } else {
            this.f1791J0.f36321j++;
            V2(iO0, this.f6006k1);
        }
        K0();
        F f10 = this.f5995Z0;
        if (f10 != null) {
            f10.z(false);
        }
        return true;
    }

    @Override // E0.t
    protected p282v0.l s0(E0.m mVar, C2212t c2212t, C2212t c2212t2) {
        p282v0.l lVarE = mVar.e(c2212t, c2212t2);
        int i10 = lVarE.f36328e;
        c cVar = (c) AbstractC2240a.e(this.f5992W0);
        if (c2212t2.f31426t > cVar.f6018a || c2212t2.f31427u > cVar.f6019b) {
            i10 |= 256;
        }
        if (o2(mVar, c2212t2) > cVar.f6020c) {
            i10 |= 64;
        }
        int i11 = i10;
        return new p282v0.l(mVar.f1760a, c2212t, c2212t2, i11 != 0 ? 0 : lVarE.f36327d, i11);
    }

    @Override // E0.t
    protected p282v0.l s1(p282v0.A a10) throws C1221h {
        p282v0.l lVarS1 = super.s1(a10);
        this.f5987R0.p((C2212t) AbstractC2240a.e(a10.f36293b), lVarS1);
        return lVarS1;
    }

    @Override // E0.t
    protected void t1(C2212t c2212t, MediaFormat mediaFormat) {
        int integer;
        int i10;
        E0.j jVarN0 = N0();
        if (jVarN0 != null) {
            jVarN0.f(this.f6002g1);
        }
        int i11 = 0;
        if (this.f6013r1) {
            i10 = c2212t.f31426t;
            integer = c2212t.f31427u;
        } else {
            AbstractC2240a.e(mediaFormat);
            boolean z10 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            int integer2 = z10 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            integer = z10 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
            i10 = integer2;
        }
        float f10 = c2212t.f31430x;
        if (d2()) {
            int i12 = c2212t.f31429w;
            if (i12 == 90 || i12 == 270) {
                f10 = 1.0f / f10;
                int i13 = integer;
                integer = i10;
                i10 = i13;
            }
        } else if (this.f5995Z0 == null) {
            i11 = c2212t.f31429w;
        }
        this.f6010o1 = new T(i10, integer, i11, f10);
        if (this.f5995Z0 == null) {
            this.f5990U0.p(c2212t.f31428v);
        } else {
            F2();
            this.f5995Z0.s(1, c2212t.a().v0(i10).Y(integer).n0(i11).k0(f10).K());
        }
    }

    @Override // E0.t, androidx.media3.exoplayer.AbstractC1217d, androidx.media3.exoplayer.r0.b
    public void v(int i10, Object obj) throws C1221h {
        if (i10 == 1) {
            L2(obj);
            return;
        }
        if (i10 == 7) {
            p pVar = (p) AbstractC2240a.e(obj);
            this.f6016u1 = pVar;
            F f10 = this.f5995Z0;
            if (f10 != null) {
                f10.p(pVar);
                return;
            }
            return;
        }
        if (i10 == 10) {
            int iIntValue = ((Integer) AbstractC2240a.e(obj)).intValue();
            if (this.f6014s1 != iIntValue) {
                this.f6014s1 = iIntValue;
                if (this.f6013r1) {
                    E1();
                    return;
                }
                return;
            }
            return;
        }
        if (i10 == 16) {
            this.f6012q1 = ((Integer) AbstractC2240a.e(obj)).intValue();
            U2();
            return;
        }
        if (i10 == 4) {
            this.f6002g1 = ((Integer) AbstractC2240a.e(obj)).intValue();
            E0.j jVarN0 = N0();
            if (jVarN0 != null) {
                jVarN0.f(this.f6002g1);
                return;
            }
            return;
        }
        if (i10 == 5) {
            this.f5990U0.n(((Integer) AbstractC2240a.e(obj)).intValue());
            return;
        }
        if (i10 == 13) {
            N2((List) AbstractC2240a.e(obj));
            return;
        }
        if (i10 != 14) {
            super.v(i10, obj);
            return;
        }
        p191o0.D d10 = (p191o0.D) AbstractC2240a.e(obj);
        if (d10.b() == 0 || d10.a() == 0) {
            return;
        }
        this.f6000e1 = d10;
        F f11 = this.f5995Z0;
        if (f11 != null) {
            f11.k((Surface) AbstractC2240a.i(this.f5998c1), d10);
        }
    }

    @Override // E0.t
    protected void v1(long j10) {
        super.v1(j10);
        if (this.f6013r1) {
            return;
        }
        this.f6006k1--;
    }

    @Override // E0.t
    protected void w1() {
        super.w1();
        F f10 = this.f5995Z0;
        if (f10 != null) {
            f10.q(X0(), j2());
        } else {
            this.f5990U0.j();
        }
        A2();
    }

    @Override // E0.t
    protected void x1(p269u0.f fVar) {
        boolean z10 = this.f6013r1;
        if (!z10) {
            this.f6006k1++;
        }
        if (N.f33109a >= 23 || !z10) {
            return;
        }
        D2(fVar.f36091f);
    }

    @Override // Q0.q.b
    public boolean y(long j10, long j11) {
        return Q2(j10, j11);
    }

    @Override // E0.t
    protected void y1(C2212t c2212t) throws C1221h {
        F f10 = this.f5995Z0;
        if (f10 == null || f10.i()) {
            return;
        }
        try {
            this.f5995Z0.m(c2212t);
        } catch (F.b e10) {
            throw R(e10, c2212t, 7000);
        }
    }

    public k(Context context, E0.j.b bVar, E0.w wVar, long j10, boolean z10, Handler handler, E e10, int i10, float f10) {
        this(context, bVar, wVar, j10, z10, handler, e10, i10, f10, null);
    }

    public k(Context context, E0.j.b bVar, E0.w wVar, long j10, boolean z10, Handler handler, E e10, int i10, float f10, G g10) {
        super(2, bVar, wVar, z10, f10);
        Context applicationContext = context.getApplicationContext();
        this.f5984O0 = applicationContext;
        this.f5988S0 = i10;
        this.f5985P0 = g10;
        this.f5987R0 = new E.a(handler, e10);
        this.f5986Q0 = g10 == null;
        if (g10 == null) {
            this.f5990U0 = new q(applicationContext, this, j10);
        } else {
            this.f5990U0 = g10.a();
        }
        this.f5991V0 = new q.a();
        this.f5989T0 = g2();
        this.f6000e1 = p191o0.D.f33092c;
        this.f6002g1 = 1;
        this.f6010o1 = T.f31243e;
        this.f6014s1 = 0;
        this.f6011p1 = null;
        this.f6012q1 = -1000;
    }

    protected void F2() {
    }

    class a implements F.a {
        a() {
        }

        @Override // Q0.F.a
        public void a(F f10) {
            k.this.V2(0, 1);
        }

        @Override // Q0.F.a
        public void c(F f10) {
            AbstractC2240a.i(k.this.f5998c1);
            k.this.C2();
        }

        @Override // Q0.F.a
        public void b(F f10, T t10) {
        }
    }
}
