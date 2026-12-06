package com.revenuecat.purchases.utils;

import com.revenuecat.purchases.paywalls.components.properties.ThemeVideoUrls;
import com.revenuecat.purchases.paywalls.components.properties.VideoUrls;
import java.net.URL;
import java.util.List;
import p293vb.q;
import p293vb.w;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class OfferingVideoPredownloaderKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final List<q> checkedUrls(ThemeVideoUrls themeVideoUrls) {
        URL urlLowRes;
        URL url;
        q qVarA = w.a(themeVideoUrls.getLight().getUrl(), themeVideoUrls.getLight().getChecksum());
        VideoUrls dark = themeVideoUrls.getDark();
        q qVarA2 = null;
        q qVarA3 = (dark == null || (url = dark.getUrl()) == null) ? null : w.a(url, themeVideoUrls.getDark().getChecksum());
        URL urlLowRes2 = themeVideoUrls.getLight().getUrlLowRes();
        q qVarA4 = urlLowRes2 != null ? w.a(urlLowRes2, themeVideoUrls.getLight().getChecksumLowRes()) : null;
        VideoUrls dark2 = themeVideoUrls.getDark();
        if (dark2 != null && (urlLowRes = dark2.getUrlLowRes()) != null) {
            qVarA2 = w.a(urlLowRes, themeVideoUrls.getDark().getChecksumLowRes());
        }
        return AbstractC2399p.o(qVarA, qVarA3, qVarA4, qVarA2);
    }
}
