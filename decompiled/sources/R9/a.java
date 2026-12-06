package R9;

import Rb.m;
import android.content.res.AssetFileDescriptor;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.media.PlaybackParams;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BridgeReactContext;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import io.sentry.SentryBaseEvent;
import java.io.File;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public class a implements AudioManager.OnAudioFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map f6505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ReactApplicationContext f6506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f6507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Double f6509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f6510f;

    /* JADX INFO: renamed from: R9.a$a, reason: collision with other inner class name */
    public static final class C0138a implements MediaPlayer.OnCompletionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f6511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Double f6512b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f6513c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Callback f6514d;

        C0138a(Double d10, a aVar, Callback callback) {
            this.f6512b = d10;
            this.f6513c = aVar;
            this.f6514d = callback;
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public synchronized void onCompletion(MediaPlayer mp) {
            try {
                q.g(mp, "mp");
                if (!mp.isLooping()) {
                    Double d10 = this.f6512b;
                    if (d10 != null) {
                        this.f6513c.l(false, d10.doubleValue());
                    }
                    if (this.f6511a) {
                        return;
                    }
                    this.f6511a = true;
                    try {
                        Callback callback = this.f6514d;
                        if (callback != null) {
                            callback.invoke(Boolean.TRUE);
                        }
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final class b implements MediaPlayer.OnErrorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f6515a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Double f6516b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f6517c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Callback f6518d;

        b(Double d10, a aVar, Callback callback) {
            this.f6516b = d10;
            this.f6517c = aVar;
            this.f6518d = callback;
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public synchronized boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
            try {
                Double d10 = this.f6516b;
                if (d10 != null) {
                    this.f6517c.l(false, d10.doubleValue());
                }
                if (this.f6515a) {
                    return true;
                }
                this.f6515a = true;
                try {
                    Callback callback = this.f6518d;
                    if (callback != null) {
                        callback.invoke(Boolean.TRUE);
                    }
                } catch (Exception unused) {
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final class c implements MediaPlayer.OnPreparedListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f6519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Callback f6520b;

        c(Callback callback) {
            this.f6520b = callback;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public synchronized void onPrepared(MediaPlayer mp) {
            q.g(mp, "mp");
            if (this.f6519a) {
                return;
            }
            this.f6519a = true;
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putDouble("duration", ((double) mp.getDuration()) * 0.001d);
            try {
                this.f6520b.invoke(null, writableMapCreateMap);
            } catch (RuntimeException unused) {
            }
        }
    }

    public static final class d implements MediaPlayer.OnErrorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f6521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Callback f6522b;

        d(Callback callback) {
            this.f6522b = callback;
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public synchronized boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
            if (this.f6521a) {
                return true;
            }
            this.f6521a = true;
            try {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putInt("what", i10);
                writableMapCreateMap.putInt(SentryBaseEvent.JsonKeys.EXTRA, i11);
                this.f6522b.invoke(writableMapCreateMap, null);
            } catch (RuntimeException unused) {
            }
            return true;
        }
    }

    public a(ReactApplicationContext context) {
        q.g(context, "context");
        this.f6505a = new LinkedHashMap();
        this.f6506b = context;
        this.f6508d = true;
    }

    private final MediaPlayer a(String str) {
        int identifier = this.f6506b.getResources().getIdentifier(str, "raw", this.f6506b.getPackageName());
        MediaPlayer mediaPlayer = new MediaPlayer();
        if (identifier != 0) {
            try {
                AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.f6506b.getResources().openRawResourceFd(identifier);
                mediaPlayer.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                assetFileDescriptorOpenRawResourceFd.close();
                return mediaPlayer;
            } catch (IOException unused) {
                return null;
            }
        }
        if (m.I(str, "http://", false, 2, null) || m.I(str, "https://", false, 2, null)) {
            mediaPlayer.setAudioStreamType(3);
            try {
                mediaPlayer.setDataSource(str);
                return mediaPlayer;
            } catch (IOException unused2) {
                return null;
            }
        }
        if (m.I(str, "asset:/", false, 2, null)) {
            try {
                AssetFileDescriptor assetFileDescriptorOpenFd = this.f6506b.getAssets().openFd(m.E(str, "asset:/", "", false, 4, null));
                q.f(assetFileDescriptorOpenFd, "openFd(...)");
                mediaPlayer.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
                assetFileDescriptorOpenFd.close();
                return mediaPlayer;
            } catch (IOException unused3) {
                return null;
            }
        }
        if (m.I(str, "file:/", false, 2, null)) {
            try {
                mediaPlayer.setDataSource(str);
                return mediaPlayer;
            } catch (IOException unused4) {
                return null;
            }
        }
        if (new File(str).exists()) {
            mediaPlayer.setAudioStreamType(3);
            try {
                mediaPlayer.setDataSource(str);
                return mediaPlayer;
            } catch (IOException unused5) {
            }
        }
        return null;
    }

    public final void b(Double d10, Callback callback) {
        q.g(callback, "callback");
        MediaPlayer mediaPlayer = (MediaPlayer) this.f6505a.get(d10);
        if (mediaPlayer == null) {
            callback.invoke(-1, Boolean.FALSE);
        } else {
            callback.invoke(Double.valueOf(((double) mediaPlayer.getCurrentPosition()) * 0.001d), Boolean.valueOf(mediaPlayer.isPlaying()));
        }
    }

    public final void c(Callback callback) {
        q.g(callback, "callback");
        try {
            Object systemService = this.f6506b.getSystemService("audio");
            q.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            AudioManager audioManager = (AudioManager) systemService;
            callback.invoke(Float.valueOf(audioManager.getStreamVolume(3) / audioManager.getStreamMaxVolume(3)));
        } catch (Exception e10) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("code", -1);
            writableMapCreateMap.putString("message", e10.getMessage());
            callback.invoke(writableMapCreateMap);
        }
    }

    public final void d(Double d10, Callback callback) {
        MediaPlayer mediaPlayer = (MediaPlayer) this.f6505a.get(d10);
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
        }
        if (callback != null) {
            callback.invoke(new Object[0]);
        }
    }

    public final void e(Double d10, Callback callback) {
        MediaPlayer mediaPlayer = (MediaPlayer) this.f6505a.get(d10);
        if (mediaPlayer == null) {
            if (d10 != null) {
                l(false, d10.doubleValue());
            }
            if (callback != null) {
                callback.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        if (mediaPlayer.isPlaying()) {
            return;
        }
        if (!this.f6508d) {
            Object systemService = this.f6506b.getSystemService("audio");
            q.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            ((AudioManager) systemService).requestAudioFocus(this, 3, 1);
            this.f6509e = d10;
        }
        mediaPlayer.setOnCompletionListener(new C0138a(d10, this, callback));
        mediaPlayer.setOnErrorListener(new b(d10, this, callback));
        mediaPlayer.start();
        if (d10 != null) {
            l(true, d10.doubleValue());
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void f(String fileName, Double d10, ReadableMap options, Callback callback) {
        q.g(fileName, "fileName");
        q.g(options, "options");
        q.g(callback, "callback");
        MediaPlayer mediaPlayerA = a(fileName);
        if (options.hasKey("speed")) {
            q.d(mediaPlayerA);
            mediaPlayerA.setPlaybackParams(mediaPlayerA.getPlaybackParams().setSpeed((float) options.getDouble("speed")));
        }
        Integer num = null;
        if (mediaPlayerA == null) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("code", -1);
            writableMapCreateMap.putString("message", "resource not found");
            callback.invoke(writableMapCreateMap, null);
            return;
        }
        if (d10 != null) {
            this.f6505a.put(d10, mediaPlayerA);
        }
        String str = this.f6507c;
        if (str != null) {
            if (str != null) {
                switch (str.hashCode()) {
                    case -1803461041:
                        if (str.equals("System")) {
                            num = 1;
                        }
                        break;
                    case 2547280:
                        if (str.equals("Ring")) {
                            num = 2;
                        }
                        break;
                    case 63343153:
                        if (str.equals("Alarm")) {
                            num = 4;
                        }
                        break;
                    case 82833682:
                        if (str.equals("Voice")) {
                            num = 0;
                        }
                        break;
                    case 772508280:
                        if (str.equals("Ambient")) {
                            num = 5;
                        }
                        break;
                    case 1943812667:
                        if (str.equals("Playback")) {
                            num = 3;
                        }
                        break;
                }
            }
            if (num != null) {
                mediaPlayerA.setAudioStreamType(num.intValue());
            }
        }
        mediaPlayerA.setOnPreparedListener(new c(callback));
        mediaPlayerA.setOnErrorListener(new d(callback));
        try {
            if (options.hasKey("loadSync") && options.getBoolean("loadSync")) {
                mediaPlayerA.prepare();
            } else {
                mediaPlayerA.prepareAsync();
            }
        } catch (Exception unused) {
        }
    }

    public final void g(double d10) {
        MediaPlayer mediaPlayer = (MediaPlayer) this.f6505a.get(Double.valueOf(d10));
        if (mediaPlayer != null) {
            mediaPlayer.reset();
            mediaPlayer.release();
            this.f6505a.remove(Double.valueOf(d10));
            if (this.f6508d || d10 != this.f6509e.doubleValue()) {
                return;
            }
            Object systemService = this.f6506b.getSystemService("audio");
            q.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            ((AudioManager) systemService).abandonAudioFocus(this);
        }
    }

    public final void h(Double d10) {
        MediaPlayer mediaPlayer = (MediaPlayer) this.f6505a.get(d10);
        if (mediaPlayer != null) {
            mediaPlayer.reset();
        }
    }

    public final void i(String str, Boolean bool) {
        this.f6507c = str;
        q.d(bool);
        this.f6508d = bool.booleanValue();
    }

    public final void j(Double d10, float f10) {
        MediaPlayer mediaPlayer = (MediaPlayer) this.f6505a.get(d10);
        if (mediaPlayer != null) {
            mediaPlayer.seekTo(Math.round(f10 * 1000));
        }
    }

    public final void k(Double d10, Boolean bool) {
        MediaPlayer mediaPlayer = (MediaPlayer) this.f6505a.get(d10);
        if (mediaPlayer != null) {
            q.d(bool);
            mediaPlayer.setLooping(bool.booleanValue());
        }
    }

    public final void l(boolean z10, double d10) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putBoolean("isPlaying", z10);
        writableMapCreateMap.putDouble("playerKey", d10);
        BridgeReactContext.RCTDeviceEventEmitter rCTDeviceEventEmitter = (BridgeReactContext.RCTDeviceEventEmitter) this.f6506b.getJSModule(BridgeReactContext.RCTDeviceEventEmitter.class);
        if (rCTDeviceEventEmitter != null) {
            rCTDeviceEventEmitter.emit("onPlayChange", writableMapCreateMap);
        }
    }

    public final void m(Double d10, Float f10) {
        MediaPlayer mediaPlayer = (MediaPlayer) this.f6505a.get(d10);
        if (mediaPlayer != null) {
            PlaybackParams playbackParams = mediaPlayer.getPlaybackParams();
            q.d(f10);
            mediaPlayer.setPlaybackParams(playbackParams.setPitch(f10.floatValue()));
        }
    }

    public final void n(Double d10, boolean z10) {
        if (((MediaPlayer) this.f6505a.get(d10)) != null) {
            Object systemService = this.f6506b.getSystemService("audio");
            q.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            AudioManager audioManager = (AudioManager) systemService;
            if (z10) {
                audioManager.setMode(3);
            } else {
                audioManager.setMode(0);
            }
            audioManager.setSpeakerphoneOn(z10);
        }
    }

    public final void o(Double d10, Float f10) {
        MediaPlayer mediaPlayer = (MediaPlayer) this.f6505a.get(d10);
        if (mediaPlayer != null) {
            PlaybackParams playbackParams = mediaPlayer.getPlaybackParams();
            q.d(f10);
            mediaPlayer.setPlaybackParams(playbackParams.setSpeed(f10.floatValue()));
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int i10) {
        MediaPlayer mediaPlayer;
        if (this.f6508d || (mediaPlayer = (MediaPlayer) this.f6505a.get(this.f6509e)) == null) {
            return;
        }
        if (i10 > 0) {
            if (this.f6510f) {
                e(this.f6509e, null);
                this.f6510f = false;
                return;
            }
            return;
        }
        boolean zIsPlaying = mediaPlayer.isPlaying();
        this.f6510f = zIsPlaying;
        if (zIsPlaying) {
            d(this.f6509e, null);
        }
    }

    public final void p(float f10) {
        Object systemService = this.f6506b.getSystemService("audio");
        q.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        audioManager.setStreamVolume(3, Math.round(audioManager.getStreamMaxVolume(3) * f10), 0);
    }

    public final void q(Double d10, Float f10, Float f11) {
        MediaPlayer mediaPlayer = (MediaPlayer) this.f6505a.get(d10);
        if (mediaPlayer != null) {
            q.d(f10);
            float fFloatValue = f10.floatValue();
            q.d(f11);
            mediaPlayer.setVolume(fFloatValue, f11.floatValue());
        }
    }

    public final void r(double d10, Callback callback) {
        q.g(callback, "callback");
        MediaPlayer mediaPlayer = (MediaPlayer) this.f6505a.get(Double.valueOf(d10));
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
            mediaPlayer.seekTo(0);
        }
        if (!this.f6508d && d10 == this.f6509e.doubleValue()) {
            Object systemService = this.f6506b.getSystemService("audio");
            q.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            ((AudioManager) systemService).abandonAudioFocus(this);
        }
        callback.invoke(new Object[0]);
    }
}
