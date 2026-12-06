package io.sentry.react;

import android.content.Context;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class RNSentryJsonUtils {
    private RNSentryJsonUtils() {
        throw new AssertionError("Utility class should not be instantiated");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static JSONObject getOptionsFromConfigurationFile(Context context, String str, ILogger iLogger) {
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen));
                try {
                    StringBuilder sb2 = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb2.append(line);
                        if (inputStreamOpen != null) {
                            try {
                                inputStreamOpen.close();
                            } catch (Throwable th) {
                                th.addSuppressed(th);
                            }
                        }
                        throw th;
                    }
                    JSONObject jSONObject = new JSONObject(sb2.toString());
                    bufferedReader.close();
                    if (inputStreamOpen == null) {
                        return jSONObject;
                    }
                    inputStreamOpen.close();
                    return jSONObject;
                } catch (Throwable th2) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                throw th4;
            }
        } catch (Exception e10) {
            iLogger.log(SentryLevel.ERROR, "Failed to read configuration file. Please make sure " + str + " exists in the root of your project.", e10);
            return null;
        }
    }
}
