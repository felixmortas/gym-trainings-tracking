package p308x0;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import p152l0.B;
import p152l0.C2197d;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class D implements M.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f37771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f37772b;

    private static final class a {
        public static C2417k a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z10) {
            return !AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes) ? C2417k.f37975d : new C2417k.b().e(true).g(z10).d();
        }
    }

    private static final class b {
        public static C2417k a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z10) {
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
            if (playbackOffloadSupport == 0) {
                return C2417k.f37975d;
            }
            return new C2417k.b().e(true).f(N.f33109a > 32 && playbackOffloadSupport == 2).g(z10).d();
        }
    }

    public D(Context context) {
        this.f37771a = context;
    }

    private boolean b(Context context) {
        AudioManager audioManager;
        Boolean bool = this.f37772b;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null || (audioManager = (AudioManager) context.getSystemService("audio")) == null) {
            this.f37772b = Boolean.FALSE;
        } else {
            String parameters = audioManager.getParameters("offloadVariableRateSupported");
            this.f37772b = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
        }
        return this.f37772b.booleanValue();
    }

    @Override // x0.M.d
    public C2417k a(C2212t c2212t, C2197d c2197d) {
        AbstractC2240a.e(c2212t);
        AbstractC2240a.e(c2197d);
        int i10 = N.f33109a;
        if (i10 < 29 || c2212t.f31397C == -1) {
            return C2417k.f37975d;
        }
        boolean zB = b(this.f37771a);
        int iF = B.f((String) AbstractC2240a.e(c2212t.f31420n), c2212t.f31416j);
        if (iF == 0 || i10 < N.L(iF)) {
            return C2417k.f37975d;
        }
        int iO = N.O(c2212t.f31396B);
        if (iO == 0) {
            return C2417k.f37975d;
        }
        try {
            AudioFormat audioFormatN = N.N(c2212t.f31397C, iO, iF);
            return i10 >= 31 ? b.a(audioFormatN, c2197d.a().f31300a, zB) : a.a(audioFormatN, c2197d.a().f31300a, zB);
        } catch (IllegalArgumentException unused) {
            return C2417k.f37975d;
        }
    }
}
