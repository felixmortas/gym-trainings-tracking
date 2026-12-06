package p023b8;

import Rb.m;
import io.sentry.protocol.Browser;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public enum k {
    IN_APP_WEBVIEW("webview"),
    BROWSER(Browser.TYPE),
    REPLACE_CONTENT("replacement");

    private final String text;
    private static final /* synthetic */ EnumEntries $ENTRIES = Cb.a.a(a());
    public static final a Companion = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final k a(String str) {
            for (k kVar : k.values()) {
                if (m.x(kVar.text, str, true)) {
                    return kVar;
                }
            }
            return null;
        }

        private a() {
        }
    }

    k(String str) {
        this.text = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.text;
    }
}
