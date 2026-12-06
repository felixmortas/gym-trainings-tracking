package com.facebook.react.modules.i18nmanager;

import K.p;
import Rb.m;
import android.content.Context;
import android.content.SharedPreferences;
import com.amazon.a.a.o.b;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class I18nUtil {
    private static final String KEY_FOR_PERFS_MAKE_RTL_FLIP_LEFT_AND_RIGHT_STYLES = "RCTI18nUtil_makeRTLFlipLeftAndRightStyles";
    private static final String KEY_FOR_PREFS_ALLOWRTL = "RCTI18nUtil_allowRTL";
    private static final String KEY_FOR_PREFS_FORCERTL = "RCTI18nUtil_forceRTL";
    private static final String SHARED_PREFS_NAME = "com.facebook.react.modules.i18nmanager.I18nUtil";
    public static final Companion Companion = new Companion(null);
    private static final I18nUtil instance = new I18nUtil();

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final I18nUtil DEPRECATED$getInstance() {
            return getInstance();
        }

        public final I18nUtil getInstance() {
            return I18nUtil.instance;
        }

        private Companion() {
        }
    }

    private I18nUtil() {
    }

    private final boolean applicationHasRtlSupport(Context context) {
        return (context.getApplicationInfo().flags & 4194304) != 0;
    }

    public static final I18nUtil getInstance() {
        return Companion.getInstance();
    }

    private final boolean isDevicePreferredLanguageRTL() {
        return p.a(Locale.getDefault()) == 1;
    }

    private final boolean isPrefSet(Context context, String str, boolean z10) {
        return context.getSharedPreferences(SHARED_PREFS_NAME, 0).getBoolean(str, z10);
    }

    private final boolean isRTLAllowed(Context context) {
        return isPrefSet(context, KEY_FOR_PREFS_ALLOWRTL, true);
    }

    private final boolean isRTLForced(Context context) {
        return isPrefSet(context, KEY_FOR_PREFS_FORCERTL, false) || m.x(System.getProperty("FORCE_RTL_FOR_TESTING", "false"), b.af, true);
    }

    private final void setPref(Context context, String str, boolean z10) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(SHARED_PREFS_NAME, 0).edit();
        editorEdit.putBoolean(str, z10);
        editorEdit.apply();
    }

    public final void allowRTL(Context context, boolean z10) {
        q.g(context, "context");
        setPref(context, KEY_FOR_PREFS_ALLOWRTL, z10);
    }

    public final boolean doLeftAndRightSwapInRTL(Context context) {
        q.g(context, "context");
        return isPrefSet(context, KEY_FOR_PERFS_MAKE_RTL_FLIP_LEFT_AND_RIGHT_STYLES, true);
    }

    public final void forceRTL(Context context, boolean z10) {
        q.g(context, "context");
        setPref(context, KEY_FOR_PREFS_FORCERTL, z10);
    }

    public final boolean isRTL(Context context) {
        q.g(context, "context");
        if (!applicationHasRtlSupport(context)) {
            return false;
        }
        if (isRTLForced(context)) {
            return true;
        }
        return isRTLAllowed(context) && isDevicePreferredLanguageRTL();
    }

    public final void swapLeftAndRightInRTL(Context context, boolean z10) {
        q.g(context, "context");
        setPref(context, KEY_FOR_PERFS_MAKE_RTL_FLIP_LEFT_AND_RIGHT_STYLES, z10);
    }
}
