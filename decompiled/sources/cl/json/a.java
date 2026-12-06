package cl.json;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.Spacing;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import p087g2.g;
import p087g2.h;
import p087g2.i;
import p087g2.j;
import p087g2.k;
import p087g2.l;
import p087g2.m;
import p087g2.n;
import p087g2.p;
import p087g2.r;
import p087g2.s;
import p087g2.t;
import p087g2.u;
import p087g2.v;
import p087g2.w;

/* JADX INFO: loaded from: classes.dex */
public class a implements ActivityEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static ReactApplicationContext f17222a;

    /* JADX INFO: renamed from: cl.json.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0318a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17223a;

        static {
            int[] iArr = new int[b.values().length];
            f17223a = iArr;
            try {
                iArr[b.generic.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17223a[b.facebook.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17223a[b.facebookstories.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17223a[b.pagesmanager.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17223a[b.twitter.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f17223a[b.whatsapp.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f17223a[b.whatsappbusiness.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f17223a[b.instagram.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f17223a[b.instagramstories.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f17223a[b.googleplus.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f17223a[b.email.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f17223a[b.pinterest.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f17223a[b.sms.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f17223a[b.snapchat.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f17223a[b.messenger.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f17223a[b.linkedin.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f17223a[b.telegram.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f17223a[b.viber.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f17223a[b.discord.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
        }
    }

    private enum b {
        facebook,
        facebookstories,
        generic,
        pagesmanager,
        twitter,
        whatsapp,
        whatsappbusiness,
        instagram,
        instagramstories,
        googleplus,
        email,
        pinterest,
        messenger,
        snapchat,
        sms,
        linkedin,
        telegram,
        viber,
        discord;

        public static n b(String str, ReactApplicationContext reactApplicationContext) {
            switch (C0318a.f17223a[valueOf(str).ordinal()]) {
                case 1:
                    return new p087g2.f(reactApplicationContext);
                case 2:
                    return new p087g2.d(reactApplicationContext);
                case 3:
                    return new p087g2.e(reactApplicationContext);
                case 4:
                    return new p087g2.c(reactApplicationContext);
                case 5:
                    return new t(reactApplicationContext);
                case 6:
                    return new w(reactApplicationContext);
                case 7:
                    return new v(reactApplicationContext);
                case 8:
                    return new h(reactApplicationContext);
                case Spacing.BLOCK /* 9 */:
                    return new i(reactApplicationContext);
                case Spacing.BLOCK_END /* 10 */:
                    return new g(reactApplicationContext);
                case Spacing.BLOCK_START /* 11 */:
                    return new p087g2.b(reactApplicationContext);
                case 12:
                    return new l(reactApplicationContext);
                case 13:
                    return new m(reactApplicationContext);
                case 14:
                    return new p(reactApplicationContext);
                case SentryLockReason.ANY /* 15 */:
                    return new k(reactApplicationContext);
                case 16:
                    return new j(reactApplicationContext);
                case 17:
                    return new s(reactApplicationContext);
                case 18:
                    return new u(reactApplicationContext);
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    return new p087g2.a(reactApplicationContext);
                default:
                    return null;
            }
        }
    }

    public a(ReactApplicationContext reactApplicationContext) {
        f17222a = reactApplicationContext;
        reactApplicationContext.addActivityEventListener(this);
    }

    public Map a() {
        HashMap map = new HashMap();
        for (b bVar : b.values()) {
            map.put(bVar.toString().toUpperCase(Locale.ROOT), bVar.toString());
        }
        return map;
    }

    public void b(String str, Promise promise) {
        try {
            String scheme = Uri.parse(str).getScheme();
            if (scheme == null || !scheme.equals("data")) {
                promise.resolve(Boolean.FALSE);
            } else {
                promise.resolve(Boolean.TRUE);
            }
        } catch (Exception e10) {
            Log.e(NativeRNShareSpec.NAME, e10.getMessage());
            e10.printStackTrace(System.out);
            promise.reject(e10.getMessage());
        }
    }

    public void c(String str, Promise promise) {
        try {
            promise.resolve(Boolean.valueOf(n.k(str, f17222a)));
        } catch (Exception e10) {
            Log.e(NativeRNShareSpec.NAME, e10.getMessage());
            promise.reject(e10.getMessage());
        }
    }

    public void d(int i10, int i11, Intent intent) {
        if (i10 == 16845) {
            if (i11 == 0) {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putBoolean(com.amazon.device.simplesignin.a.a.a.f18389s, false);
                writableMapCreateMap.putString("message", "CANCELED");
                r.b(writableMapCreateMap);
                return;
            }
            if (i11 == -1) {
                WritableMap writableMapCreateMap2 = Arguments.createMap();
                writableMapCreateMap2.putBoolean(com.amazon.device.simplesignin.a.a.a.f18389s, true);
                r.b(writableMapCreateMap2);
            }
        }
    }

    public void e(ReadableMap readableMap, Promise promise) {
        r.e(promise);
        try {
            new p087g2.f(f17222a).l(readableMap);
        } catch (ActivityNotFoundException e10) {
            Log.e(NativeRNShareSpec.NAME, e10.getMessage());
            e10.printStackTrace(System.out);
            r.a("not_available");
        } catch (Exception e11) {
            Log.e(NativeRNShareSpec.NAME, e11.getMessage());
            e11.printStackTrace(System.out);
            r.a(e11.getMessage());
        }
    }

    public void f(ReadableMap readableMap, Promise promise) {
        r.e(promise);
        if (!n.j("social", readableMap)) {
            r.a("key 'social' missing in options");
            return;
        }
        try {
            n nVarB = b.b(readableMap.getString("social"), f17222a);
            if (nVarB == null) {
                throw new ActivityNotFoundException("Invalid share activity");
            }
            nVarB.l(readableMap);
        } catch (ActivityNotFoundException e10) {
            Log.e(NativeRNShareSpec.NAME, e10.getMessage());
            e10.printStackTrace(System.out);
            r.a(e10.getMessage());
        } catch (Exception e11) {
            Log.e(NativeRNShareSpec.NAME, e11.getMessage());
            e11.printStackTrace(System.out);
            r.a(e11.getMessage());
        }
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int i10, int i11, Intent intent) {
        d(i10, i11, intent);
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onNewIntent(Intent intent) {
    }
}
