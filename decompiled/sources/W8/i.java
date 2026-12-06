package W8;

import Rb.m;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.o;

/* JADX INFO: loaded from: classes2.dex */
public enum i {
    IOS_PUSH("iOSPush"),
    ANDROID_PUSH("AndroidPush"),
    FIREOS_PUSH("FireOSPush"),
    CHROME_EXTENSION("ChromeExtensionPush"),
    CHROME_PUSH("ChromePush"),
    WINDOWS_PUSH("WindowsPush"),
    SAFARI_PUSH("SafariPush"),
    SAFARI_PUSH_LEGACY("SafariLegacyPush"),
    FIREFOX_PUSH("FirefoxPush"),
    MACOS_PUSH("macOSPush"),
    EMAIL("Email"),
    HUAWEI_PUSH("HuaweiPush"),
    SMS("SMS");

    private final String value;
    private static final /* synthetic */ EnumEntries $ENTRIES = Cb.a.a(a());
    public static final a Companion = new a(null);

    public static final class a {

        /* JADX INFO: renamed from: W8.i$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0185a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f9073a;

            static {
                int[] iArr = new int[Q7.a.EnumC0135a.values().length];
                try {
                    iArr[Q7.a.EnumC0135a.Android.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Q7.a.EnumC0135a.Fire.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Q7.a.EnumC0135a.Huawei.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f9073a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final i a(Q7.a.EnumC0135a type) {
            q.g(type, "type");
            int i10 = C0185a.f9073a[type.ordinal()];
            if (i10 == 1) {
                return i.ANDROID_PUSH;
            }
            if (i10 == 2) {
                return i.FIREOS_PUSH;
            }
            if (i10 == 3) {
                return i.HUAWEI_PUSH;
            }
            throw new o();
        }

        public final i b(String type) {
            q.g(type, "type");
            for (i iVar : i.values()) {
                if (m.x(iVar.b(), type, true)) {
                    return iVar;
                }
            }
            return null;
        }

        private a() {
        }
    }

    i(String str) {
        this.value = str;
    }

    public final String b() {
        return this.value;
    }
}
