package com.facebook.react.views.modal;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import io.sentry.ProfileChunk;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class ModalHostHelper {
    public static final ModalHostHelper INSTANCE = new ModalHostHelper();
    private static final Point MIN_POINT = new Point();
    private static final Point MAX_POINT = new Point();
    private static final Point SIZE_POINT = new Point();

    private ModalHostHelper() {
    }

    public static final Point getModalHostSize(Context context) {
        q.g(context, "context");
        Object systemService = context.getSystemService("window");
        q.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        Point point = MIN_POINT;
        Point point2 = MAX_POINT;
        defaultDisplay.getCurrentSizeRange(point, point2);
        Point point3 = SIZE_POINT;
        defaultDisplay.getSize(point3);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.windowFullscreen});
        q.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int dimension = 0;
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("status_bar_height", "dimen", ProfileChunk.PLATFORM_ANDROID);
        if (z10 && identifier > 0) {
            dimension = (int) resources.getDimension(identifier);
        }
        return point3.x < point3.y ? new Point(point.x, point2.y + dimension) : new Point(point2.x, point.y + dimension);
    }
}
