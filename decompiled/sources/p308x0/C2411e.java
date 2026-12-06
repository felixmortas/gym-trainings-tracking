package p308x0;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.media.AudioTrack;
import android.net.Uri;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import com.google.common.collect.AbstractC1768x;
import com.google.common.collect.AbstractC1770z;
import com.google.common.collect.B;
import com.google.common.collect.c0;
import com.google.common.primitives.f;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p152l0.C2197d;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: renamed from: x0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2411e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2411e f37950c = new C2411e(AbstractC1768x.x(C0655e.f37955d));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AbstractC1768x f37951d = AbstractC1768x.z(2, 5, 6);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final AbstractC1770z f37952e = new AbstractC1770z.a().f(5, 6).f(17, 6).f(7, 6).f(30, 10).f(18, 6).f(6, 8).f(8, 8).f(14, 8).c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray f37953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f37954b;

    /* JADX INFO: renamed from: x0.e$b */
    private static final class b {
        private static B a() {
            B.a aVarI = new B.a().i(8, 7);
            int i10 = N.f33109a;
            if (i10 >= 31) {
                aVarI.i(26, 27);
            }
            if (i10 >= 33) {
                aVarI.a(30);
            }
            return aVarI.l();
        }

        public static boolean b(AudioManager audioManager, C2416j c2416j) {
            AudioDeviceInfo[] devices = c2416j == null ? ((AudioManager) AbstractC2240a.e(audioManager)).getDevices(2) : new AudioDeviceInfo[]{c2416j.f37974a};
            B bA = a();
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                if (bA.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: x0.e$c */
    private static final class c {
        public static AbstractC1768x a(C2197d c2197d) {
            AbstractC1768x.a aVarN = AbstractC1768x.n();
            c0 it = C2411e.f37952e.keySet().iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int iIntValue = num.intValue();
                if (N.f33109a >= N.L(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), c2197d.a().f31300a)) {
                    aVarN.a(num);
                }
            }
            aVarN.a(2);
            return aVarN.k();
        }

        public static int b(int i10, int i11, C2197d c2197d) {
            for (int i12 = 10; i12 > 0; i12--) {
                int iO = N.O(i12);
                if (iO != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i10).setSampleRate(i11).setChannelMask(iO).build(), c2197d.a().f31300a)) {
                    return i12;
                }
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: x0.e$d */
    private static final class d {
        public static C2411e a(AudioManager audioManager, C2197d c2197d) {
            return new C2411e(C2411e.c(audioManager.getDirectProfilesForAttributes(c2197d.a().f31300a)));
        }

        public static C2416j b(AudioManager audioManager, C2197d c2197d) {
            try {
                List audioDevicesForAttributes = ((AudioManager) AbstractC2240a.e(audioManager)).getAudioDevicesForAttributes(c2197d.a().f31300a);
                if (audioDevicesForAttributes.isEmpty()) {
                    return null;
                }
                return new C2416j((AudioDeviceInfo) audioDevicesForAttributes.get(0));
            } catch (RuntimeException unused) {
                return null;
            }
        }
    }

    private static boolean b() {
        String str = N.f33111c;
        return "Amazon".equals(str) || "Xiaomi".equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AbstractC1768x c(List list) {
        HashMap map = new HashMap();
        map.put(2, new HashSet(f.c(12)));
        for (int i10 = 0; i10 < list.size(); i10++) {
            AudioProfile audioProfileA = AbstractC2407a.a(list.get(i10));
            if (audioProfileA.getEncapsulationType() != 1) {
                int format = audioProfileA.getFormat();
                if (N.M0(format) || f37952e.containsKey(Integer.valueOf(format))) {
                    if (map.containsKey(Integer.valueOf(format))) {
                        ((Set) AbstractC2240a.e((Set) map.get(Integer.valueOf(format)))).addAll(f.c(audioProfileA.getChannelMasks()));
                    } else {
                        map.put(Integer.valueOf(format), new HashSet(f.c(audioProfileA.getChannelMasks())));
                    }
                }
            }
        }
        AbstractC1768x.a aVarN = AbstractC1768x.n();
        for (Map.Entry entry : map.entrySet()) {
            aVarN.a(new C0655e(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
        }
        return aVarN.k();
    }

    private static AbstractC1768x d(int[] iArr, int i10) {
        AbstractC1768x.a aVarN = AbstractC1768x.n();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i11 : iArr) {
            aVarN.a(new C0655e(i11, i10));
        }
        return aVarN.k();
    }

    public static C2411e e(Context context, C2197d c2197d, AudioDeviceInfo audioDeviceInfo) {
        return g(context, c2197d, (N.f33109a < 23 || audioDeviceInfo == null) ? null : new C2416j(audioDeviceInfo));
    }

    static C2411e f(Context context, Intent intent, C2197d c2197d, C2416j c2416j) {
        AudioManager audioManager = (AudioManager) AbstractC2240a.e(context.getSystemService("audio"));
        if (c2416j == null) {
            c2416j = N.f33109a >= 33 ? d.b(audioManager, c2197d) : null;
        }
        int i10 = N.f33109a;
        if (i10 >= 33 && (N.Q0(context) || N.J0(context))) {
            return d.a(audioManager, c2197d);
        }
        if (i10 >= 23 && b.b(audioManager, c2416j)) {
            return f37950c;
        }
        B.a aVar = new B.a();
        aVar.a(2);
        if (i10 >= 29 && (N.Q0(context) || N.J0(context))) {
            aVar.j(c.a(c2197d));
            return new C2411e(d(f.m(aVar.l()), 10));
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z10 = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if ((z10 || b()) && Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            aVar.j(f37951d);
        }
        if (intent == null || z10 || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new C2411e(d(f.m(aVar.l()), 10));
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            aVar.j(f.c(intArrayExtra));
        }
        return new C2411e(d(f.m(aVar.l()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)));
    }

    static C2411e g(Context context, C2197d c2197d, C2416j c2416j) {
        return f(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), c2197d, c2416j);
    }

    private static int h(int i10) {
        int i11 = N.f33109a;
        if (i11 <= 28) {
            if (i10 == 7) {
                i10 = 8;
            } else if (i10 == 3 || i10 == 4 || i10 == 5) {
                i10 = 6;
            }
        }
        if (i11 <= 26 && "fugu".equals(N.f33110b) && i10 == 1) {
            i10 = 2;
        }
        return N.O(i10);
    }

    static Uri j() {
        if (b()) {
            return Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2411e)) {
            return false;
        }
        C2411e c2411e = (C2411e) obj;
        return N.t(this.f37953a, c2411e.f37953a) && this.f37954b == c2411e.f37954b;
    }

    public int hashCode() {
        return this.f37954b + (N.u(this.f37953a) * 31);
    }

    public Pair i(C2212t c2212t, C2197d c2197d) {
        int iF = p152l0.B.f((String) AbstractC2240a.e(c2212t.f31420n), c2212t.f31416j);
        if (!f37952e.containsKey(Integer.valueOf(iF))) {
            return null;
        }
        if (iF == 18 && !l(18)) {
            iF = 6;
        } else if ((iF == 8 && !l(8)) || (iF == 30 && !l(30))) {
            iF = 7;
        }
        if (!l(iF)) {
            return null;
        }
        C0655e c0655e = (C0655e) AbstractC2240a.e((C0655e) this.f37953a.get(iF));
        int iB = c2212t.f31396B;
        if (iB == -1 || iF == 18) {
            int i10 = c2212t.f31397C;
            if (i10 == -1) {
                i10 = 48000;
            }
            iB = c0655e.b(i10, c2197d);
        } else if (!c2212t.f31420n.equals("audio/vnd.dts.uhd;profile=p2") || N.f33109a >= 33) {
            if (!c0655e.c(iB)) {
                return null;
            }
        } else if (iB > 10) {
            return null;
        }
        int iH = h(iB);
        if (iH == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iF), Integer.valueOf(iH));
    }

    public boolean k(C2212t c2212t, C2197d c2197d) {
        return i(c2212t, c2197d) != null;
    }

    public boolean l(int i10) {
        return N.r(this.f37953a, i10);
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f37954b + ", audioProfiles=" + this.f37953a + "]";
    }

    private C2411e(List list) {
        this.f37953a = new SparseArray();
        for (int i10 = 0; i10 < list.size(); i10++) {
            C0655e c0655e = (C0655e) list.get(i10);
            this.f37953a.put(c0655e.f37956a, c0655e);
        }
        int iMax = 0;
        for (int i11 = 0; i11 < this.f37953a.size(); i11++) {
            iMax = Math.max(iMax, ((C0655e) this.f37953a.valueAt(i11)).f37957b);
        }
        this.f37954b = iMax;
    }

    /* JADX INFO: renamed from: x0.e$e, reason: collision with other inner class name */
    private static final class C0655e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final C0655e f37955d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f37956a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f37957b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final B f37958c;

        static {
            f37955d = N.f33109a >= 33 ? new C0655e(2, a(10)) : new C0655e(2, 10);
        }

        public C0655e(int i10, Set set) {
            this.f37956a = i10;
            B bQ = B.q(set);
            this.f37958c = bQ;
            c0 it = bQ.iterator();
            int iMax = 0;
            while (it.hasNext()) {
                iMax = Math.max(iMax, Integer.bitCount(((Integer) it.next()).intValue()));
            }
            this.f37957b = iMax;
        }

        private static B a(int i10) {
            B.a aVar = new B.a();
            for (int i11 = 1; i11 <= i10; i11++) {
                aVar.a(Integer.valueOf(N.O(i11)));
            }
            return aVar.l();
        }

        public int b(int i10, C2197d c2197d) {
            if (this.f37958c != null) {
                return this.f37957b;
            }
            return N.f33109a >= 29 ? c.b(this.f37956a, i10, c2197d) : ((Integer) AbstractC2240a.e((Integer) C2411e.f37952e.getOrDefault(Integer.valueOf(this.f37956a), 0))).intValue();
        }

        public boolean c(int i10) {
            if (this.f37958c == null) {
                return i10 <= this.f37957b;
            }
            int iO = N.O(i10);
            if (iO == 0) {
                return false;
            }
            return this.f37958c.contains(Integer.valueOf(iO));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0655e)) {
                return false;
            }
            C0655e c0655e = (C0655e) obj;
            return this.f37956a == c0655e.f37956a && this.f37957b == c0655e.f37957b && N.c(this.f37958c, c0655e.f37958c);
        }

        public int hashCode() {
            int i10 = ((this.f37956a * 31) + this.f37957b) * 31;
            B b10 = this.f37958c;
            return i10 + (b10 == null ? 0 : b10.hashCode());
        }

        public String toString() {
            return "AudioProfile[format=" + this.f37956a + ", maxChannelCount=" + this.f37957b + ", channelMasks=" + this.f37958c + "]";
        }

        public C0655e(int i10, int i11) {
            this.f37956a = i10;
            this.f37957b = i11;
            this.f37958c = null;
        }
    }
}
