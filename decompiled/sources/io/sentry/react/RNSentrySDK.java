package io.sentry.react;

import android.content.Context;
import com.facebook.react.bridge.WritableMap;
import io.sentry.ILogger;
import io.sentry.Sentry;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.AndroidLogger;
import io.sentry.android.core.SentryAndroidOptions;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class RNSentrySDK {
    private static final String CONFIGURATION_FILE = "sentry.options.json";
    private static final String NAME = "RNSentrySDK";
    private static final ILogger logger = new AndroidLogger(NAME);

    private RNSentrySDK() {
        throw new AssertionError("Utility class should not be instantiated");
    }

    public static /* synthetic */ void a(SentryAndroidOptions sentryAndroidOptions) {
    }

    static void init(Context context, Sentry.OptionsConfiguration<SentryAndroidOptions> optionsConfiguration, String str, ILogger iLogger) {
        try {
            JSONObject optionsFromConfigurationFile = RNSentryJsonUtils.getOptionsFromConfigurationFile(context, str, iLogger);
            if (optionsFromConfigurationFile == null) {
                RNSentryStart.startWithConfiguration(context, optionsConfiguration);
                return;
            }
            WritableMap writableMapConvertToWritable = RNSentryJsonConverter.convertToWritable(optionsFromConfigurationFile);
            if (writableMapConvertToWritable == null) {
                RNSentryStart.startWithConfiguration(context, optionsConfiguration);
            } else {
                RNSentryStart.startWithOptions(context, writableMapConvertToWritable, optionsConfiguration, iLogger);
            }
        } catch (Exception e10) {
            iLogger.log(SentryLevel.ERROR, "Failed to start Sentry with options from configuration file.", e10);
            throw new RuntimeException("Failed to initialize Sentry's React Native SDK", e10);
        }
    }

    public static void init(Context context, Sentry.OptionsConfiguration<SentryAndroidOptions> optionsConfiguration) {
        init(context, optionsConfiguration, CONFIGURATION_FILE, logger);
    }

    public static void init(Context context) {
        init(context, new Sentry.OptionsConfiguration() { // from class: io.sentry.react.r
            @Override // io.sentry.Sentry.OptionsConfiguration
            public final void configure(SentryOptions sentryOptions) {
                RNSentrySDK.a((SentryAndroidOptions) sentryOptions);
            }
        }, CONFIGURATION_FILE, logger);
    }
}
