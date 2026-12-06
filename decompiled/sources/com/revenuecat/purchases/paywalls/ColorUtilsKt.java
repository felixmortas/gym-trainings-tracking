package com.revenuecat.purchases.paywalls;

import Rb.AbstractC0864a;
import Rb.h;
import Rb.j;
import Rb.m;
import android.graphics.Color;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class ColorUtilsKt {
    private static final j rgbaColorRegex = new j("^#([A-Fa-f0-9]{2})([A-Fa-f0-9]{2})([A-Fa-f0-9]{2})([A-Fa-f0-9]{2})?$");

    public static final int colorInt(int i10, int i11, int i12, int i13) {
        return (i10 << 24) | (i11 << 16) | (i12 << 8) | i13;
    }

    public static final int parseRGBAColor(String stringRepresentation) {
        q.g(stringRepresentation, "stringRepresentation");
        h hVarC = rgbaColorRegex.c(stringRepresentation);
        if (hVarC == null) {
            return Color.parseColor(stringRepresentation);
        }
        h.b bVarA = hVarC.a();
        String str = (String) bVarA.a().b().get(1);
        String str2 = (String) bVarA.a().b().get(2);
        String str3 = (String) bVarA.a().b().get(3);
        Object objF0 = AbstractC2399p.f0(hVarC.b(), 4);
        String str4 = (String) objF0;
        if (str4 == null || m.b0(str4)) {
            objF0 = null;
        }
        String str5 = (String) objF0;
        if (str5 == null) {
            str5 = "FF";
        }
        return colorInt(Integer.parseInt(str5, AbstractC0864a.a(16)), Integer.parseInt(str, AbstractC0864a.a(16)), Integer.parseInt(str2, AbstractC0864a.a(16)), Integer.parseInt(str3, AbstractC0864a.a(16)));
    }
}
