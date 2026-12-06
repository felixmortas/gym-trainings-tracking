package androidx.media3.exoplayer;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import com.facebook.react.uimanager.Spacing;
import io.sentry.SentryLockReason;
import p152l0.C2197d;
import p191o0.AbstractC2240a;
import p282v0.AbstractC2291b;
import p282v0.AbstractC2292c;
import p282v0.AbstractC2293d;

/* JADX INFO: renamed from: androidx.media3.exoplayer.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1216c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AudioManager f14473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f14474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f14475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C2197d f14476d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f14478f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AudioFocusRequest f14480h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f14481i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f14479g = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14477e = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.exoplayer.c$a */
    class a implements AudioManager.OnAudioFocusChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f14482a;

        public a(Handler handler) {
            this.f14482a = handler;
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i10) {
            this.f14482a.post(new Runnable() { // from class: androidx.media3.exoplayer.b
                @Override // java.lang.Runnable
                public final void run() {
                    C1216c.this.h(i10);
                }
            });
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.c$b */
    public interface b {
        void G(float f10);

        void H(int i10);
    }

    public C1216c(Context context, Handler handler, b bVar) {
        this.f14473a = (AudioManager) AbstractC2240a.e((AudioManager) context.getApplicationContext().getSystemService("audio"));
        this.f14475c = bVar;
        this.f14474b = new a(handler);
    }

    private void a() {
        this.f14473a.abandonAudioFocus(this.f14474b);
    }

    private void b() {
        int i10 = this.f14477e;
        if (i10 == 1 || i10 == 0) {
            return;
        }
        if (p191o0.N.f33109a >= 26) {
            c();
        } else {
            a();
        }
    }

    private void c() {
        AudioFocusRequest audioFocusRequest = this.f14480h;
        if (audioFocusRequest != null) {
            this.f14473a.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    private static int e(C2197d c2197d) {
        if (c2197d == null) {
            return 0;
        }
        switch (c2197d.f31296c) {
            case 0:
                p191o0.q.h("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                return 1;
            case 1:
            case 14:
                return 1;
            case 2:
            case 4:
                return 2;
            case 3:
                return 0;
            case Spacing.BLOCK_START /* 11 */:
                if (c2197d.f31294a == 1) {
                    return 2;
                }
            case 5:
            case 6:
            case 7:
            case 8:
            case Spacing.BLOCK /* 9 */:
            case Spacing.BLOCK_END /* 10 */:
            case 12:
            case 13:
                return 3;
            case SentryLockReason.ANY /* 15 */:
            default:
                p191o0.q.h("AudioFocusManager", "Unidentified audio usage: " + c2197d.f31296c);
                return 0;
            case 16:
                return 4;
        }
    }

    private void f(int i10) {
        b bVar = this.f14475c;
        if (bVar != null) {
            bVar.H(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(int i10) {
        if (i10 == -3 || i10 == -2) {
            if (i10 != -2 && !q()) {
                n(4);
                return;
            } else {
                f(0);
                n(3);
                return;
            }
        }
        if (i10 == -1) {
            f(-1);
            b();
            n(1);
        } else if (i10 == 1) {
            n(2);
            f(1);
        } else {
            p191o0.q.h("AudioFocusManager", "Unknown focus change type: " + i10);
        }
    }

    private int j() {
        if (this.f14477e == 2) {
            return 1;
        }
        if ((p191o0.N.f33109a >= 26 ? l() : k()) == 1) {
            n(2);
            return 1;
        }
        n(1);
        return -1;
    }

    private int k() {
        return this.f14473a.requestAudioFocus(this.f14474b, p191o0.N.r0(((C2197d) AbstractC2240a.e(this.f14476d)).f31296c), this.f14478f);
    }

    private int l() {
        AudioFocusRequest.Builder builderA;
        AudioFocusRequest audioFocusRequest = this.f14480h;
        if (audioFocusRequest == null || this.f14481i) {
            if (audioFocusRequest == null) {
                AbstractC2293d.a();
                builderA = AbstractC2291b.a(this.f14478f);
            } else {
                AbstractC2293d.a();
                builderA = AbstractC2292c.a(this.f14480h);
            }
            this.f14480h = builderA.setAudioAttributes(((C2197d) AbstractC2240a.e(this.f14476d)).a().f31300a).setWillPauseWhenDucked(q()).setOnAudioFocusChangeListener(this.f14474b).build();
            this.f14481i = false;
        }
        return this.f14473a.requestAudioFocus(this.f14480h);
    }

    private void n(int i10) {
        if (this.f14477e == i10) {
            return;
        }
        this.f14477e = i10;
        float f10 = i10 == 4 ? 0.2f : 1.0f;
        if (this.f14479g == f10) {
            return;
        }
        this.f14479g = f10;
        b bVar = this.f14475c;
        if (bVar != null) {
            bVar.G(f10);
        }
    }

    private boolean o(int i10) {
        return i10 != 1 && this.f14478f == 1;
    }

    private boolean q() {
        C2197d c2197d = this.f14476d;
        return c2197d != null && c2197d.f31294a == 1;
    }

    public float g() {
        return this.f14479g;
    }

    public void i() {
        this.f14475c = null;
        b();
        n(0);
    }

    public void m(C2197d c2197d) {
        if (p191o0.N.c(this.f14476d, c2197d)) {
            return;
        }
        this.f14476d = c2197d;
        int iE = e(c2197d);
        this.f14478f = iE;
        boolean z10 = true;
        if (iE != 1 && iE != 0) {
            z10 = false;
        }
        AbstractC2240a.b(z10, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    public int p(boolean z10, int i10) {
        if (!o(i10)) {
            b();
            n(0);
            return 1;
        }
        if (z10) {
            return j();
        }
        int i11 = this.f14477e;
        if (i11 != 1) {
            return i11 != 3 ? 1 : 0;
        }
        return -1;
    }
}
