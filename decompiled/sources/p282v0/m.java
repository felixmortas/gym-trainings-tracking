package p282v0;

import D0.c;
import D0.f;
import E0.C0743i;
import E0.j;
import E0.w;
import F0.b;
import M0.h;
import M0.i;
import Q0.E;
import Q0.k;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.t0;
import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;
import java.util.ArrayList;
import p191o0.q;
import p308x0.InterfaceC2429x;
import p308x0.InterfaceC2430y;
import p308x0.M;
import p308x0.W;

/* JADX INFO: loaded from: classes.dex */
public class m implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f36329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0743i f36330b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f36333e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f36335g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f36336h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f36331c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f36332d = HTTPTimeoutManager.SUPPORTED_FALLBACK_TIMEOUT_MS;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private w f36334f = w.f1851a;

    public m(Context context) {
        this.f36329a = context;
        this.f36330b = new C0743i(context);
    }

    @Override // p282v0.E
    public t0[] a(Handler handler, E e10, InterfaceC2429x interfaceC2429x, h hVar, b bVar) {
        Handler handler2;
        ArrayList arrayList = new ArrayList();
        i(this.f36329a, this.f36331c, this.f36334f, this.f36333e, handler, e10, this.f36332d, arrayList);
        InterfaceC2430y interfaceC2430yC = c(this.f36329a, this.f36335g, this.f36336h);
        if (interfaceC2430yC != null) {
            handler2 = handler;
            b(this.f36329a, this.f36331c, this.f36334f, this.f36333e, interfaceC2430yC, handler2, interfaceC2429x, arrayList);
        } else {
            handler2 = handler;
        }
        h(this.f36329a, hVar, handler2.getLooper(), this.f36331c, arrayList);
        f(this.f36329a, bVar, handler2.getLooper(), this.f36331c, arrayList);
        d(this.f36329a, this.f36331c, arrayList);
        e(arrayList);
        g(this.f36329a, handler2, this.f36331c, arrayList);
        return (t0[]) arrayList.toArray(new t0[0]);
    }

    protected void b(Context context, int i10, w wVar, boolean z10, InterfaceC2430y interfaceC2430y, Handler handler, InterfaceC2429x interfaceC2429x, ArrayList arrayList) {
        int i11;
        int i12;
        int i13;
        arrayList.add(new W(context, k(), wVar, z10, handler, interfaceC2429x, interfaceC2430y));
        if (i10 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i10 == 2) {
            size--;
        }
        try {
            try {
                i11 = size + 1;
                try {
                    arrayList.add(size, (t0) Class.forName("androidx.media3.decoder.midi.MidiRenderer").getConstructor(Context.class).newInstance(context));
                    q.f("DefaultRenderersFactory", "Loaded MidiRenderer.");
                } catch (ClassNotFoundException unused) {
                    size = i11;
                    i11 = size;
                }
            } catch (ClassNotFoundException unused2) {
            }
            try {
                try {
                    i12 = i11 + 1;
                    try {
                        arrayList.add(i11, (t0) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, InterfaceC2429x.class, InterfaceC2430y.class).newInstance(handler, interfaceC2429x, interfaceC2430y));
                        q.f("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                    } catch (ClassNotFoundException unused3) {
                        i11 = i12;
                        i12 = i11;
                    }
                } catch (ClassNotFoundException unused4) {
                }
                try {
                    try {
                        i13 = i12 + 1;
                        try {
                            arrayList.add(i12, (t0) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, InterfaceC2429x.class, InterfaceC2430y.class).newInstance(handler, interfaceC2429x, interfaceC2430y));
                            q.f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                        } catch (ClassNotFoundException unused5) {
                            i12 = i13;
                            i13 = i12;
                        }
                    } catch (ClassNotFoundException unused6) {
                    }
                    try {
                        arrayList.add(i13, (t0) Class.forName("androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, InterfaceC2429x.class, InterfaceC2430y.class).newInstance(handler, interfaceC2429x, interfaceC2430y));
                        q.f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                    } catch (ClassNotFoundException unused7) {
                    } catch (Exception e10) {
                        throw new RuntimeException("Error instantiating FFmpeg extension", e10);
                    }
                } catch (Exception e11) {
                    throw new RuntimeException("Error instantiating FLAC extension", e11);
                }
            } catch (Exception e12) {
                throw new RuntimeException("Error instantiating Opus extension", e12);
            }
        } catch (Exception e13) {
            throw new RuntimeException("Error instantiating MIDI extension", e13);
        }
    }

    protected InterfaceC2430y c(Context context, boolean z10, boolean z11) {
        return new M.f(context).k(z10).j(z11).i();
    }

    protected void d(Context context, int i10, ArrayList arrayList) {
        arrayList.add(new R0.b());
    }

    protected void e(ArrayList arrayList) {
        arrayList.add(new f(c.a.f1499a, null));
    }

    protected void f(Context context, b bVar, Looper looper, int i10, ArrayList arrayList) {
        arrayList.add(new F0.c(bVar, looper));
    }

    protected void h(Context context, h hVar, Looper looper, int i10, ArrayList arrayList) {
        arrayList.add(new i(hVar, looper));
    }

    protected void i(Context context, int i10, w wVar, boolean z10, Handler handler, E e10, long j10, ArrayList arrayList) {
        String str;
        int i11;
        int i12;
        Class cls = Integer.TYPE;
        Class cls2 = Long.TYPE;
        arrayList.add(new k(context, k(), wVar, j10, z10, handler, e10, 50));
        if (i10 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i10 == 2) {
            size--;
        }
        try {
            try {
                i11 = size + 1;
                try {
                    arrayList.add(size, (t0) Class.forName("androidx.media3.decoder.vp9.LibvpxVideoRenderer").getConstructor(cls2, Handler.class, E.class, cls).newInstance(Long.valueOf(j10), handler, e10, 50));
                    str = "DefaultRenderersFactory";
                    try {
                        q.f(str, "Loaded LibvpxVideoRenderer.");
                    } catch (ClassNotFoundException unused) {
                        size = i11;
                        i11 = size;
                    }
                } catch (ClassNotFoundException unused2) {
                    str = "DefaultRenderersFactory";
                }
            } catch (Exception e11) {
                throw new RuntimeException("Error instantiating VP9 extension", e11);
            }
        } catch (ClassNotFoundException unused3) {
            str = "DefaultRenderersFactory";
        }
        try {
            try {
                i12 = i11 + 1;
                try {
                    arrayList.add(i11, (t0) Class.forName("androidx.media3.decoder.av1.Libgav1VideoRenderer").getConstructor(cls2, Handler.class, E.class, cls).newInstance(Long.valueOf(j10), handler, e10, 50));
                    q.f(str, "Loaded Libgav1VideoRenderer.");
                } catch (ClassNotFoundException unused4) {
                    i11 = i12;
                    i12 = i11;
                }
            } catch (ClassNotFoundException unused5) {
            }
            try {
                arrayList.add(i12, (t0) Class.forName("androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer").getConstructor(cls2, Handler.class, E.class, cls).newInstance(Long.valueOf(j10), handler, e10, 50));
                q.f(str, "Loaded FfmpegVideoRenderer.");
            } catch (ClassNotFoundException unused6) {
            } catch (Exception e12) {
                throw new RuntimeException("Error instantiating FFmpeg extension", e12);
            }
        } catch (Exception e13) {
            throw new RuntimeException("Error instantiating AV1 extension", e13);
        }
    }

    public final m j() {
        this.f36330b.b();
        return this;
    }

    protected j.b k() {
        return this.f36330b;
    }

    public final m l(boolean z10) {
        this.f36333e = z10;
        return this;
    }

    public final m m(int i10) {
        this.f36331c = i10;
        return this;
    }

    protected void g(Context context, Handler handler, int i10, ArrayList arrayList) {
    }
}
