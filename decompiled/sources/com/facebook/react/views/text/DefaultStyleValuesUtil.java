package com.facebook.react.views.text;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class DefaultStyleValuesUtil {
    public static final DefaultStyleValuesUtil INSTANCE = new DefaultStyleValuesUtil();

    private DefaultStyleValuesUtil() {
    }

    private final ColorStateList getDefaultTextAttribute(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i10});
        q.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        return typedArrayObtainStyledAttributes.getColorStateList(0);
    }

    public static final ColorStateList getDefaultTextColor(Context context) {
        q.g(context, "context");
        return INSTANCE.getDefaultTextAttribute(context, R.attr.textColor);
    }

    public static final int getDefaultTextColorHighlight(Context context) {
        q.g(context, "context");
        ColorStateList defaultTextAttribute = INSTANCE.getDefaultTextAttribute(context, R.attr.textColorHighlight);
        if (defaultTextAttribute != null) {
            return defaultTextAttribute.getDefaultColor();
        }
        return 0;
    }

    public static final ColorStateList getDefaultTextColorHint(Context context) {
        q.g(context, "context");
        return INSTANCE.getDefaultTextAttribute(context, R.attr.textColorHint);
    }
}
