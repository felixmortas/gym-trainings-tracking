package com.brentvatne.exoplayer;

import android.app.Activity;
import android.app.PendingIntent;
import android.app.PictureInPictureParams;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Process;
import android.util.Rational;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.AbstractC1203g;
import androidx.media3.exoplayer.ExoPlayer;
import com.facebook.react.uimanager.ThemedReactContext;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.util.ArrayList;
import p306wb.AbstractC2399p;

/* JADX INFO: renamed from: com.brentvatne.exoplayer.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1377z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1377z f18943a = new C1377z();

    private C1377z() {
    }

    public static final Runnable d(ThemedReactContext context, final X view) {
        kotlin.jvm.internal.q.g(context, "context");
        kotlin.jvm.internal.q.g(view, "view");
        final ComponentActivity componentActivityA = A.a(context);
        final L.a aVar = new L.a() { // from class: com.brentvatne.exoplayer.x
            @Override // L.a
            public final void accept(Object obj) {
                C1377z.e(view, componentActivityA, (androidx.core.app.t) obj);
            }
        };
        final Runnable runnable = new Runnable() { // from class: com.brentvatne.exoplayer.y
            @Override // java.lang.Runnable
            public final void run() {
                C1377z.f(view);
            }
        };
        componentActivityA.addOnPictureInPictureModeChangedListener(aVar);
        if (Build.VERSION.SDK_INT < 31) {
            componentActivityA.addOnUserLeaveHintListener(runnable);
        }
        return new Runnable() { // from class: com.brentvatne.exoplayer.w
            @Override // java.lang.Runnable
            public final void run() {
                C1377z.g(componentActivityA, aVar, runnable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(X x10, ComponentActivity componentActivity, androidx.core.app.t info) {
        kotlin.jvm.internal.q.g(info, "info");
        x10.setIsInPictureInPicture(info.a());
        if (info.a() || componentActivity.getLifecycle().b() != AbstractC1203g.b.CREATED || x10.f18844l0) {
            return;
        }
        x10.setPausedModifier(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(X x10) {
        if (x10.f18861u) {
            x10.c1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(ComponentActivity componentActivity, L.a aVar, Runnable runnable) {
        componentActivity.removeOnPictureInPictureModeChangedListener(aVar);
        componentActivity.removeOnUserLeaveHintListener(runnable);
    }

    public static final void h(ThemedReactContext context, PictureInPictureParams.Builder builder, boolean z10) {
        kotlin.jvm.internal.q.g(context, "context");
        if (builder == null || Build.VERSION.SDK_INT < 31) {
            return;
        }
        builder.setAutoEnterEnabled(z10);
        C1377z c1377z = f18943a;
        PictureInPictureParams pictureInPictureParamsBuild = builder.build();
        kotlin.jvm.internal.q.f(pictureInPictureParamsBuild, "build(...)");
        c1377z.t(context, pictureInPictureParamsBuild);
    }

    public static final void i(ThemedReactContext context, PictureInPictureParams.Builder builder, p245s2.c receiver, boolean z10) {
        kotlin.jvm.internal.q.g(context, "context");
        kotlin.jvm.internal.q.g(receiver, "receiver");
        if (builder == null || Build.VERSION.SDK_INT < 26) {
            return;
        }
        builder.setActions(q(context, z10, receiver));
        C1377z c1377z = f18943a;
        PictureInPictureParams pictureInPictureParamsBuild = builder.build();
        kotlin.jvm.internal.q.f(pictureInPictureParamsBuild, "build(...)");
        c1377z.t(context, pictureInPictureParamsBuild);
    }

    public static final void j(ThemedReactContext context, PictureInPictureParams.Builder builder, C1364l playerView) {
        kotlin.jvm.internal.q.g(context, "context");
        kotlin.jvm.internal.q.g(playerView, "playerView");
        if (builder == null || Build.VERSION.SDK_INT < 26) {
            return;
        }
        builder.setSourceRectHint(l(playerView));
        C1377z c1377z = f18943a;
        PictureInPictureParams pictureInPictureParamsBuild = builder.build();
        kotlin.jvm.internal.q.f(pictureInPictureParamsBuild, "build(...)");
        c1377z.t(context, pictureInPictureParamsBuild);
    }

    public static final Rational k(ExoPlayer player) {
        kotlin.jvm.internal.q.g(player, "player");
        Rational rational = new Rational(player.S().f31248a, player.S().f31249b);
        Rational rational2 = new Rational(239, 100);
        Rational rational3 = new Rational(100, 239);
        if (rational.floatValue() > rational2.floatValue()) {
            return rational2;
        }
        return rational.floatValue() < rational3.floatValue() ? rational3 : rational;
    }

    private static final Rect l(C1364l c1364l) {
        Rect rect = new Rect();
        c1364l.getGlobalVisibleRect(rect);
        int[] iArr = new int[2];
        c1364l.getLocationOnScreen(iArr);
        int i10 = rect.bottom - rect.top;
        int i11 = iArr[1];
        rect.top = i11;
        rect.bottom = i11 + i10;
        return rect;
    }

    private final boolean m() {
        return true;
    }

    private final boolean n(ThemedReactContext themedReactContext) throws PackageManager.NameNotFoundException {
        ComponentActivity componentActivityA = A.a(themedReactContext);
        if (componentActivityA == null) {
            return false;
        }
        ActivityInfo activityInfo = componentActivityA.getPackageManager().getActivityInfo(componentActivityA.getComponentName(), CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
        kotlin.jvm.internal.q.f(activityInfo, "getActivityInfo(...)");
        return ((activityInfo.flags & 4194304) != 0) && componentActivityA.getPackageManager().hasSystemFeature("android.software.picture_in_picture");
    }

    private final boolean o(ThemedReactContext themedReactContext) {
        Activity currentActivity = themedReactContext.getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            return androidx.core.app.f.b(currentActivity, "android:picture_in_picture", Process.myUid(), currentActivity.getPackageName()) == 0;
        }
        return i10 < 26;
    }

    public static final void p(ThemedReactContext context, PictureInPictureParams pictureInPictureParams) {
        kotlin.jvm.internal.q.g(context, "context");
        C1377z c1377z = f18943a;
        if (c1377z.r(context)) {
            if (!c1377z.s() || pictureInPictureParams == null) {
                try {
                    A.a(context).enterPictureInPictureMode();
                    return;
                } catch (IllegalStateException e10) {
                    p219q2.a.b("PictureInPictureUtil", e10.toString());
                    return;
                }
            }
            try {
                A.a(context).enterPictureInPictureMode(pictureInPictureParams);
            } catch (IllegalStateException e11) {
                p219q2.a.b("PictureInPictureUtil", e11.toString());
            }
        }
    }

    public static final ArrayList q(ThemedReactContext context, boolean z10, p245s2.c receiver) {
        kotlin.jvm.internal.q.g(context, "context");
        kotlin.jvm.internal.q.g(receiver, "receiver");
        PendingIntent pendingIntentA = receiver.a(z10);
        Icon iconCreateWithResource = Icon.createWithResource(context, z10 ? C1.v.f1217c : C1.v.f1216b);
        kotlin.jvm.internal.q.f(iconCreateWithResource, "createWithResource(...)");
        String str = z10 ? "play" : "pause";
        r.a();
        return AbstractC2399p.g(AbstractC1369q.a(iconCreateWithResource, str, str, pendingIntentA));
    }

    private final boolean r(ThemedReactContext themedReactContext) {
        return m() && n(themedReactContext) && o(themedReactContext);
    }

    private final boolean s() {
        return Build.VERSION.SDK_INT >= 26;
    }

    private final void t(ThemedReactContext themedReactContext, PictureInPictureParams pictureInPictureParams) {
        if (s() && r(themedReactContext)) {
            try {
                A.a(themedReactContext).setPictureInPictureParams(pictureInPictureParams);
            } catch (IllegalStateException e10) {
                p219q2.a.b("PictureInPictureUtil", e10.toString());
            }
        }
    }
}
