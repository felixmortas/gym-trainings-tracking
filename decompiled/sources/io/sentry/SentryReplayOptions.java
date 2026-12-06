package io.sentry;

import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;
import io.sentry.protocol.SdkVersion;
import io.sentry.util.IntegrationUtils;
import io.sentry.util.SampleRateUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class SentryReplayOptions extends SentryMaskingOptions {
    private static final String CUSTOM_MASKING_INTEGRATION_NAME = "ReplayCustomMasking";
    private static final List<String> DEFAULT_HEADERS = Collections.unmodifiableList(Arrays.asList("Content-Type", "Content-Length", "Accept"));
    public static final int MAX_NETWORK_BODY_SIZE = 153600;
    private BeforeErrorSamplingCallback beforeErrorSampling;
    private volatile boolean customMaskingTracked;
    private boolean debug;
    private long errorReplayDuration;
    private int frameRate;
    private boolean networkCaptureBodies;
    private List<String> networkDetailAllowUrls;
    private List<String> networkDetailDenyUrls;
    private List<String> networkRequestHeaders;
    private List<String> networkResponseHeaders;
    private Double onErrorSampleRate;
    private SentryReplayQuality quality;
    private ScreenshotStrategyType screenshotStrategy;
    private SdkVersion sdkVersion;
    private long sessionDuration;
    private Double sessionSampleRate;
    private long sessionSegmentDuration;
    private boolean trackConfiguration;

    public interface BeforeErrorSamplingCallback {
        boolean execute(SentryEvent sentryEvent, Hint hint);
    }

    public enum SentryReplayQuality {
        LOW(0.8f, 50000, 10),
        MEDIUM(1.0f, 75000, 30),
        HIGH(1.0f, 100000, 50);

        public final int bitRate;
        public final int screenshotQuality;
        public final float sizeScale;

        SentryReplayQuality(float f10, int i10, int i11) {
            this.sizeScale = f10;
            this.bitRate = i10;
            this.screenshotQuality = i11;
        }

        public String serializedName() {
            return name().toLowerCase(Locale.ROOT);
        }
    }

    public SentryReplayOptions(boolean z10, SdkVersion sdkVersion) {
        this.customMaskingTracked = false;
        this.quality = SentryReplayQuality.MEDIUM;
        this.frameRate = 1;
        this.errorReplayDuration = 30000L;
        this.sessionSegmentDuration = HTTPTimeoutManager.SUPPORTED_FALLBACK_TIMEOUT_MS;
        this.sessionDuration = 3600000L;
        this.trackConfiguration = true;
        this.debug = false;
        this.screenshotStrategy = ScreenshotStrategyType.PIXEL_COPY;
        List<String> list = Collections.EMPTY_LIST;
        this.networkDetailAllowUrls = list;
        this.networkDetailDenyUrls = list;
        this.networkCaptureBodies = true;
        List<String> list2 = DEFAULT_HEADERS;
        this.networkRequestHeaders = list2;
        this.networkResponseHeaders = list2;
        if (z10) {
            return;
        }
        this.maskViewClasses.add(SentryMaskingOptions.TEXT_VIEW_CLASS_NAME);
        this.maskViewClasses.add(SentryMaskingOptions.IMAGE_VIEW_CLASS_NAME);
        this.maskViewClasses.add(SentryMaskingOptions.WEB_VIEW_CLASS_NAME);
        this.maskViewClasses.add(SentryMaskingOptions.VIDEO_VIEW_CLASS_NAME);
        this.maskViewClasses.add(SentryMaskingOptions.CAMERAX_PREVIEW_VIEW_CLASS_NAME);
        this.maskViewClasses.add(SentryMaskingOptions.ANDROIDX_MEDIA_VIEW_CLASS_NAME);
        this.maskViewClasses.add(SentryMaskingOptions.EXOPLAYER_CLASS_NAME);
        this.maskViewClasses.add(SentryMaskingOptions.EXOPLAYER_STYLED_CLASS_NAME);
        this.sdkVersion = sdkVersion;
    }

    public static List<String> getNetworkDetailsDefaultHeaders() {
        return DEFAULT_HEADERS;
    }

    private static List<String> mergeHeaders(List<String> list, List<String> list2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(list);
        linkedHashSet.addAll(list2);
        return Collections.unmodifiableList(new ArrayList(linkedHashSet));
    }

    @Override // io.sentry.SentryMaskingOptions
    public void addMaskViewClass(String str) {
        trackCustomMasking();
        super.addMaskViewClass(str);
    }

    @Override // io.sentry.SentryMaskingOptions
    public void addUnmaskViewClass(String str) {
        trackCustomMasking();
        super.addUnmaskViewClass(str);
    }

    public BeforeErrorSamplingCallback getBeforeErrorSampling() {
        return this.beforeErrorSampling;
    }

    public long getErrorReplayDuration() {
        return this.errorReplayDuration;
    }

    public int getFrameRate() {
        return this.frameRate;
    }

    public List<String> getNetworkDetailAllowUrls() {
        return this.networkDetailAllowUrls;
    }

    public List<String> getNetworkDetailDenyUrls() {
        return this.networkDetailDenyUrls;
    }

    public List<String> getNetworkRequestHeaders() {
        return this.networkRequestHeaders;
    }

    public List<String> getNetworkResponseHeaders() {
        return this.networkResponseHeaders;
    }

    public Double getOnErrorSampleRate() {
        return this.onErrorSampleRate;
    }

    public SentryReplayQuality getQuality() {
        return this.quality;
    }

    public ScreenshotStrategyType getScreenshotStrategy() {
        return this.screenshotStrategy;
    }

    public SdkVersion getSdkVersion() {
        return this.sdkVersion;
    }

    public long getSessionDuration() {
        return this.sessionDuration;
    }

    public Double getSessionSampleRate() {
        return this.sessionSampleRate;
    }

    public long getSessionSegmentDuration() {
        return this.sessionSegmentDuration;
    }

    public boolean isDebug() {
        return this.debug;
    }

    public boolean isNetworkCaptureBodies() {
        return this.networkCaptureBodies;
    }

    public boolean isSessionReplayEnabled() {
        return getSessionSampleRate() != null && getSessionSampleRate().doubleValue() > 0.0d;
    }

    public boolean isSessionReplayForErrorsEnabled() {
        return getOnErrorSampleRate() != null && getOnErrorSampleRate().doubleValue() > 0.0d;
    }

    public boolean isTrackConfiguration() {
        return this.trackConfiguration;
    }

    public void setBeforeErrorSampling(BeforeErrorSamplingCallback beforeErrorSamplingCallback) {
        this.beforeErrorSampling = beforeErrorSamplingCallback;
    }

    public void setDebug(boolean z10) {
        this.debug = z10;
    }

    @Override // io.sentry.SentryMaskingOptions
    public void setMaskAllImages(boolean z10) {
        if (!z10) {
            trackCustomMasking();
        }
        super.setMaskAllImages(z10);
    }

    @Override // io.sentry.SentryMaskingOptions
    public void setMaskAllText(boolean z10) {
        if (!z10) {
            trackCustomMasking();
        }
        super.setMaskAllText(z10);
    }

    public void setNetworkCaptureBodies(boolean z10) {
        this.networkCaptureBodies = z10;
    }

    public void setNetworkDetailAllowUrls(List<String> list) {
        this.networkDetailAllowUrls = Collections.unmodifiableList(new ArrayList(list));
    }

    public void setNetworkDetailDenyUrls(List<String> list) {
        this.networkDetailDenyUrls = Collections.unmodifiableList(new ArrayList(list));
    }

    public void setNetworkRequestHeaders(List<String> list) {
        this.networkRequestHeaders = mergeHeaders(DEFAULT_HEADERS, list);
    }

    public void setNetworkResponseHeaders(List<String> list) {
        this.networkResponseHeaders = mergeHeaders(DEFAULT_HEADERS, list);
    }

    public void setOnErrorSampleRate(Double d10) {
        if (SampleRateUtils.isValidSampleRate(d10)) {
            this.onErrorSampleRate = d10;
            return;
        }
        throw new IllegalArgumentException("The value " + d10 + " is not valid. Use null to disable or values >= 0.0 and <= 1.0.");
    }

    public void setQuality(SentryReplayQuality sentryReplayQuality) {
        this.quality = sentryReplayQuality;
    }

    public void setScreenshotStrategy(ScreenshotStrategyType screenshotStrategyType) {
        this.screenshotStrategy = screenshotStrategyType;
    }

    public void setSdkVersion(SdkVersion sdkVersion) {
        this.sdkVersion = sdkVersion;
    }

    public void setSessionSampleRate(Double d10) {
        if (SampleRateUtils.isValidSampleRate(d10)) {
            this.sessionSampleRate = d10;
            return;
        }
        throw new IllegalArgumentException("The value " + d10 + " is not valid. Use null to disable or values >= 0.0 and <= 1.0.");
    }

    public void setTrackConfiguration(boolean z10) {
        this.trackConfiguration = z10;
    }

    @Override // io.sentry.SentryMaskingOptions
    public void trackCustomMasking() {
        if (this.customMaskingTracked) {
            return;
        }
        this.customMaskingTracked = true;
        IntegrationUtils.addIntegrationToSdkVersion(CUSTOM_MASKING_INTEGRATION_NAME);
    }

    public SentryReplayOptions(Double d10, Double d11, SdkVersion sdkVersion) {
        this(false, sdkVersion);
        this.sessionSampleRate = d10;
        this.onErrorSampleRate = d11;
        this.sdkVersion = sdkVersion;
    }
}
