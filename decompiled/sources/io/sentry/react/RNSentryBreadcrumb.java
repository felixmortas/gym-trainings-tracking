package io.sentry.react;

import com.facebook.react.bridge.ReadableMap;
import com.revenuecat.purchases.react.RNPurchasesModule;
import io.sentry.Breadcrumb;
import io.sentry.SentryLevel;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class RNSentryBreadcrumb {
    private RNSentryBreadcrumb() {
        throw new AssertionError("Utility class should not be instantiated");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x0090  */
    public static Breadcrumb fromMap(ReadableMap readableMap) {
        byte b10;
        Breadcrumb breadcrumb = new Breadcrumb();
        if (readableMap.hasKey("message")) {
            breadcrumb.setMessage(readableMap.getString("message"));
        }
        if (readableMap.hasKey("type")) {
            breadcrumb.setType(readableMap.getString("type"));
        }
        if (readableMap.hasKey("category")) {
            breadcrumb.setCategory(readableMap.getString("category"));
        }
        if (readableMap.hasKey("origin")) {
            breadcrumb.setOrigin(readableMap.getString("origin"));
        } else {
            breadcrumb.setOrigin(RNPurchasesModule.PLATFORM_NAME);
        }
        if (readableMap.hasKey("level")) {
            switch (readableMap.getString("level")) {
                case "info":
                    b10 = 4;
                    break;
                case "debug":
                    b10 = 2;
                    break;
                case "error":
                    b10 = 3;
                    break;
                case "fatal":
                    b10 = 0;
                    break;
                case "warning":
                    b10 = 1;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            if (b10 == 0) {
                breadcrumb.setLevel(SentryLevel.FATAL);
            } else if (b10 == 1) {
                breadcrumb.setLevel(SentryLevel.WARNING);
            } else if (b10 == 2) {
                breadcrumb.setLevel(SentryLevel.DEBUG);
            } else if (b10 != 3) {
                breadcrumb.setLevel(SentryLevel.INFO);
            } else {
                breadcrumb.setLevel(SentryLevel.ERROR);
            }
        }
        if (readableMap.hasKey("data")) {
            for (Map.Entry<String, Object> entry : readableMap.getMap("data").toHashMap().entrySet()) {
                if (entry.getValue() != null) {
                    breadcrumb.setData(entry.getKey(), entry.getValue());
                }
            }
        }
        return breadcrumb;
    }

    public static String getCurrentScreenFrom(ReadableMap readableMap) {
        String string = readableMap.hasKey("category") ? readableMap.getString("category") : null;
        if (string != null && "navigation".equals(string)) {
            ReadableMap map = readableMap.hasKey("data") ? readableMap.getMap("data") : null;
            if (map == null) {
                return null;
            }
            try {
                if (map.hasKey("to")) {
                    return map.getString("to");
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
