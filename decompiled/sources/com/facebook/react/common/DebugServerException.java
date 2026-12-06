package com.facebook.react.common;

import Rb.j;
import Rb.m;
import android.net.Uri;
import com.revenuecat.purchases.common.Constants;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;
import p298w3.a;
import p306wb.AbstractC2392i;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class DebugServerException extends RuntimeException {
    public static final Companion Companion = new Companion(null);
    private static final String GENERIC_ERROR_MESSAGE = "\n\nTry the following to fix the issue:\n\\u2022 Ensure that Metro is running\n\\u2022 Ensure that your device/emulator is connected to your machine and has USB debugging enabled - run 'adb devices' to see a list of connected devices\n\\u2022 Ensure Airplane Mode is disabled\n\\u2022 If you're on a physical device connected to the same machine, run 'adb reverse tcp:<PORT> tcp:<PORT> to forward requests from your device\n\\u2022 If your device is on the same Wi-Fi network, set 'Debug server host & port for device' in 'Dev settings' to your machine's IP address and the port of the local dev server - e.g. 10.0.1.1:<PORT>\n\n";
    private final String originalMessage;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String shortenFileName(String str) {
            List listK;
            List listH = new j("/").h(str, 0);
            if (listH.isEmpty()) {
                listK = AbstractC2399p.k();
            } else {
                ListIterator listIterator = listH.listIterator(listH.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        listK = AbstractC2399p.z0(listH, listIterator.nextIndex() + 1);
                    }
                }
                listK = AbstractC2399p.k();
            }
            return (String) AbstractC2392i.Y((String[]) listK.toArray(new String[0]));
        }

        public final DebugServerException makeGeneric(String url, String reason, Throwable th) {
            q.g(url, "url");
            q.g(reason, "reason");
            return makeGeneric(url, reason, "", th);
        }

        public final DebugServerException parse(String str, String str2) {
            if (str2 != null && str2.length() != 0) {
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    String string = jSONObject.getString("filename");
                    String string2 = jSONObject.getString("message");
                    q.f(string2, "getString(...)");
                    q.d(string);
                    return new DebugServerException(string2, shortenFileName(string), jSONObject.getInt("lineNumber"), jSONObject.getInt("column"), null);
                } catch (JSONException e10) {
                    a.J(ReactConstants.TAG, "Could not parse DebugServerException from: " + str2, e10);
                }
            }
            return null;
        }

        private Companion() {
        }

        public final DebugServerException makeGeneric(String url, String reason, String extra, Throwable th) {
            q.g(url, "url");
            q.g(reason, "reason");
            q.g(extra, "extra");
            return new DebugServerException(reason + m.E(DebugServerException.GENERIC_ERROR_MESSAGE, "<PORT>", String.valueOf(Uri.parse(url).getPort()), false, 4, null) + extra, th);
        }
    }

    public /* synthetic */ DebugServerException(String str, String str2, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i10, i11);
    }

    public static final DebugServerException makeGeneric(String str, String str2, String str3, Throwable th) {
        return Companion.makeGeneric(str, str2, str3, th);
    }

    public static final DebugServerException parse(String str, String str2) {
        return Companion.parse(str, str2);
    }

    public final String getOriginalMessage() {
        return this.originalMessage;
    }

    private DebugServerException(String str, String str2, int i10, int i11) {
        super(str + "\n  at " + str2 + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + i10 + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + i11);
        this.originalMessage = str;
    }

    public static final DebugServerException makeGeneric(String str, String str2, Throwable th) {
        return Companion.makeGeneric(str, str2, th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DebugServerException(String description) {
        super(description);
        q.g(description, "description");
        this.originalMessage = description;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DebugServerException(String detailMessage, Throwable th) {
        super(detailMessage, th);
        q.g(detailMessage, "detailMessage");
        this.originalMessage = detailMessage;
    }
}
