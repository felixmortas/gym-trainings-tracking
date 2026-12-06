package p308x0;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Handler;
import p152l0.C2197d;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: renamed from: x0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2415i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f37959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f37960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f37961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f37962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BroadcastReceiver f37963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d f37964f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C2411e f37965g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private C2416j f37966h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private C2197d f37967i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f37968j;

    /* JADX INFO: renamed from: x0.i$b */
    private static final class b {
        public static void a(Context context, AudioDeviceCallback audioDeviceCallback, Handler handler) {
            ((AudioManager) AbstractC2240a.e((AudioManager) context.getSystemService("audio"))).registerAudioDeviceCallback(audioDeviceCallback, handler);
        }

        public static void b(Context context, AudioDeviceCallback audioDeviceCallback) {
            ((AudioManager) AbstractC2240a.e((AudioManager) context.getSystemService("audio"))).unregisterAudioDeviceCallback(audioDeviceCallback);
        }
    }

    /* JADX INFO: renamed from: x0.i$c */
    private final class c extends AudioDeviceCallback {
        private c() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            C2415i c2415i = C2415i.this;
            c2415i.f(C2411e.g(c2415i.f37959a, C2415i.this.f37967i, C2415i.this.f37966h));
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (N.s(audioDeviceInfoArr, C2415i.this.f37966h)) {
                C2415i.this.f37966h = null;
            }
            C2415i c2415i = C2415i.this;
            c2415i.f(C2411e.g(c2415i.f37959a, C2415i.this.f37967i, C2415i.this.f37966h));
        }
    }

    /* JADX INFO: renamed from: x0.i$d */
    private final class d extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f37970a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f37971b;

        public d(Handler handler, ContentResolver contentResolver, Uri uri) {
            super(handler);
            this.f37970a = contentResolver;
            this.f37971b = uri;
        }

        public void a() {
            this.f37970a.registerContentObserver(this.f37971b, false, this);
        }

        public void b() {
            this.f37970a.unregisterContentObserver(this);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            C2415i c2415i = C2415i.this;
            c2415i.f(C2411e.g(c2415i.f37959a, C2415i.this.f37967i, C2415i.this.f37966h));
        }
    }

    /* JADX INFO: renamed from: x0.i$e */
    private final class e extends BroadcastReceiver {
        private e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            C2415i c2415i = C2415i.this;
            c2415i.f(C2411e.f(context, intent, c2415i.f37967i, C2415i.this.f37966h));
        }
    }

    /* JADX INFO: renamed from: x0.i$f */
    public interface f {
        void a(C2411e c2411e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    C2415i(Context context, f fVar, C2197d c2197d, C2416j c2416j) {
        Context applicationContext = context.getApplicationContext();
        this.f37959a = applicationContext;
        this.f37960b = (f) AbstractC2240a.e(fVar);
        this.f37967i = c2197d;
        this.f37966h = c2416j;
        Handler handlerC = N.C();
        this.f37961c = handlerC;
        int i10 = N.f33109a;
        Object[] objArr = 0;
        this.f37962d = i10 >= 23 ? new c() : null;
        this.f37963e = i10 >= 21 ? new e() : null;
        Uri uriJ = C2411e.j();
        this.f37964f = uriJ != null ? new d(handlerC, applicationContext.getContentResolver(), uriJ) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(C2411e c2411e) {
        if (!this.f37968j || c2411e.equals(this.f37965g)) {
            return;
        }
        this.f37965g = c2411e;
        this.f37960b.a(c2411e);
    }

    public C2411e g() {
        c cVar;
        if (this.f37968j) {
            return (C2411e) AbstractC2240a.e(this.f37965g);
        }
        this.f37968j = true;
        d dVar = this.f37964f;
        if (dVar != null) {
            dVar.a();
        }
        if (N.f33109a >= 23 && (cVar = this.f37962d) != null) {
            b.a(this.f37959a, cVar, this.f37961c);
        }
        C2411e c2411eF = C2411e.f(this.f37959a, this.f37963e != null ? this.f37959a.registerReceiver(this.f37963e, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, this.f37961c) : null, this.f37967i, this.f37966h);
        this.f37965g = c2411eF;
        return c2411eF;
    }

    public void h(C2197d c2197d) {
        this.f37967i = c2197d;
        f(C2411e.g(this.f37959a, c2197d, this.f37966h));
    }

    public void i(AudioDeviceInfo audioDeviceInfo) {
        C2416j c2416j = this.f37966h;
        if (N.c(audioDeviceInfo, c2416j == null ? null : c2416j.f37974a)) {
            return;
        }
        C2416j c2416j2 = audioDeviceInfo != null ? new C2416j(audioDeviceInfo) : null;
        this.f37966h = c2416j2;
        f(C2411e.g(this.f37959a, this.f37967i, c2416j2));
    }

    public void j() {
        c cVar;
        if (this.f37968j) {
            this.f37965g = null;
            if (N.f33109a >= 23 && (cVar = this.f37962d) != null) {
                b.b(this.f37959a, cVar);
            }
            BroadcastReceiver broadcastReceiver = this.f37963e;
            if (broadcastReceiver != null) {
                this.f37959a.unregisterReceiver(broadcastReceiver);
            }
            d dVar = this.f37964f;
            if (dVar != null) {
                dVar.b();
            }
            this.f37968j = false;
        }
    }
}
