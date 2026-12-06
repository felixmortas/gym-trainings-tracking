package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNCWebViewManagerInterface;

/* JADX INFO: loaded from: classes2.dex */
public class RNCWebViewManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNCWebViewManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNCWebViewManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    public void receiveCommand(T t10, String str, ReadableArray readableArray) {
        str.getClass();
        switch (str) {
            case "goBack":
                ((RNCWebViewManagerInterface) this.mViewManager).goBack(t10);
                break;
            case "stopLoading":
                ((RNCWebViewManagerInterface) this.mViewManager).stopLoading(t10);
                break;
            case "reload":
                ((RNCWebViewManagerInterface) this.mViewManager).reload(t10);
                break;
            case "clearCache":
                ((RNCWebViewManagerInterface) this.mViewManager).clearCache(t10, readableArray.getBoolean(0));
                break;
            case "goForward":
                ((RNCWebViewManagerInterface) this.mViewManager).goForward(t10);
                break;
            case "clearFormData":
                ((RNCWebViewManagerInterface) this.mViewManager).clearFormData(t10);
                break;
            case "loadUrl":
                ((RNCWebViewManagerInterface) this.mViewManager).loadUrl(t10, readableArray.getString(0));
                break;
            case "clearHistory":
                ((RNCWebViewManagerInterface) this.mViewManager).clearHistory(t10);
                break;
            case "requestFocus":
                ((RNCWebViewManagerInterface) this.mViewManager).requestFocus(t10);
                break;
            case "postMessage":
                ((RNCWebViewManagerInterface) this.mViewManager).postMessage(t10, readableArray.getString(0));
                break;
            case "injectJavaScript":
                ((RNCWebViewManagerInterface) this.mViewManager).injectJavaScript(t10, readableArray.getString(0));
                break;
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    public void setProperty(T t10, String str, Object obj) {
        str.getClass();
        switch (str) {
            case "allowFileAccessFromFileURLs":
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowFileAccessFromFileURLs(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "sharedCookiesEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setSharedCookiesEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "allowsPictureInPictureMediaPlayback":
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsPictureInPictureMediaPlayback(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "allowsProtectedMedia":
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsProtectedMedia(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "saveFormDataDisabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setSaveFormDataDisabled(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "textInteractionEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setTextInteractionEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "paymentRequestEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setPaymentRequestEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "injectedJavaScriptBeforeContentLoaded":
                ((RNCWebViewManagerInterface) this.mViewManager).setInjectedJavaScriptBeforeContentLoaded(t10, obj != null ? (String) obj : null);
                break;
            case "directionalLockEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setDirectionalLockEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "javaScriptEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setJavaScriptEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "messagingEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setMessagingEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "indicatorStyle":
                ((RNCWebViewManagerInterface) this.mViewManager).setIndicatorStyle(t10, (String) obj);
                break;
            case "dataDetectorTypes":
                ((RNCWebViewManagerInterface) this.mViewManager).setDataDetectorTypes(t10, (ReadableArray) obj);
                break;
            case "menuItems":
                ((RNCWebViewManagerInterface) this.mViewManager).setMenuItems(t10, (ReadableArray) obj);
                break;
            case "incognito":
                ((RNCWebViewManagerInterface) this.mViewManager).setIncognito(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "allowingReadAccessToURL":
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowingReadAccessToURL(t10, obj != null ? (String) obj : null);
                break;
            case "overScrollMode":
                ((RNCWebViewManagerInterface) this.mViewManager).setOverScrollMode(t10, obj != null ? (String) obj : null);
                break;
            case "scrollEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setScrollEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "keyboardDisplayRequiresUserAction":
                ((RNCWebViewManagerInterface) this.mViewManager).setKeyboardDisplayRequiresUserAction(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "domStorageEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setDomStorageEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "allowsLinkPreview":
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsLinkPreview(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "useSharedProcessPool":
                ((RNCWebViewManagerInterface) this.mViewManager).setUseSharedProcessPool(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "textZoom":
                ((RNCWebViewManagerInterface) this.mViewManager).setTextZoom(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "showsVerticalScrollIndicator":
                ((RNCWebViewManagerInterface) this.mViewManager).setShowsVerticalScrollIndicator(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "forceDarkOn":
                ((RNCWebViewManagerInterface) this.mViewManager).setForceDarkOn(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "minimumFontSize":
                ((RNCWebViewManagerInterface) this.mViewManager).setMinimumFontSize(t10, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "hideKeyboardAccessoryView":
                ((RNCWebViewManagerInterface) this.mViewManager).setHideKeyboardAccessoryView(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "allowUniversalAccessFromFileURLs":
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowUniversalAccessFromFileURLs(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "mediaCapturePermissionGrantType":
                ((RNCWebViewManagerInterface) this.mViewManager).setMediaCapturePermissionGrantType(t10, (String) obj);
                break;
            case "newSource":
                ((RNCWebViewManagerInterface) this.mViewManager).setNewSource(t10, (ReadableMap) obj);
                break;
            case "hasOnFileDownload":
                ((RNCWebViewManagerInterface) this.mViewManager).setHasOnFileDownload(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "cacheMode":
                ((RNCWebViewManagerInterface) this.mViewManager).setCacheMode(t10, (String) obj);
                break;
            case "pagingEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setPagingEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "contentMode":
                ((RNCWebViewManagerInterface) this.mViewManager).setContentMode(t10, (String) obj);
                break;
            case "messagingModuleName":
                ((RNCWebViewManagerInterface) this.mViewManager).setMessagingModuleName(t10, obj != null ? (String) obj : null);
                break;
            case "hasOnOpenWindowEvent":
                ((RNCWebViewManagerInterface) this.mViewManager).setHasOnOpenWindowEvent(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "javaScriptCanOpenWindowsAutomatically":
                ((RNCWebViewManagerInterface) this.mViewManager).setJavaScriptCanOpenWindowsAutomatically(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "setDisplayZoomControls":
                ((RNCWebViewManagerInterface) this.mViewManager).setSetDisplayZoomControls(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "allowsFullscreenVideo":
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsFullscreenVideo(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "nestedScrollEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setNestedScrollEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "injectedJavaScriptBeforeContentLoadedForMainFrameOnly":
                ((RNCWebViewManagerInterface) this.mViewManager).setInjectedJavaScriptBeforeContentLoadedForMainFrameOnly(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "hasOnScroll":
                ((RNCWebViewManagerInterface) this.mViewManager).setHasOnScroll(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "bounces":
                ((RNCWebViewManagerInterface) this.mViewManager).setBounces(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "setSupportMultipleWindows":
                ((RNCWebViewManagerInterface) this.mViewManager).setSetSupportMultipleWindows(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "lackPermissionToDownloadMessage":
                ((RNCWebViewManagerInterface) this.mViewManager).setLackPermissionToDownloadMessage(t10, obj != null ? (String) obj : null);
                break;
            case "injectedJavaScript":
                ((RNCWebViewManagerInterface) this.mViewManager).setInjectedJavaScript(t10, obj != null ? (String) obj : null);
                break;
            case "automaticallyAdjustContentInsets":
                ((RNCWebViewManagerInterface) this.mViewManager).setAutomaticallyAdjustContentInsets(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "userAgent":
                ((RNCWebViewManagerInterface) this.mViewManager).setUserAgent(t10, obj != null ? (String) obj : null);
                break;
            case "allowsInlineMediaPlayback":
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsInlineMediaPlayback(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "cacheEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setCacheEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "injectedJavaScriptForMainFrameOnly":
                ((RNCWebViewManagerInterface) this.mViewManager).setInjectedJavaScriptForMainFrameOnly(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "webviewDebuggingEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setWebviewDebuggingEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "injectedJavaScriptObject":
                ((RNCWebViewManagerInterface) this.mViewManager).setInjectedJavaScriptObject(t10, obj != null ? (String) obj : null);
                break;
            case "applicationNameForUserAgent":
                ((RNCWebViewManagerInterface) this.mViewManager).setApplicationNameForUserAgent(t10, obj != null ? (String) obj : null);
                break;
            case "mixedContentMode":
                ((RNCWebViewManagerInterface) this.mViewManager).setMixedContentMode(t10, (String) obj);
                break;
            case "contentInset":
                ((RNCWebViewManagerInterface) this.mViewManager).setContentInset(t10, (ReadableMap) obj);
                break;
            case "allowsBackForwardNavigationGestures":
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsBackForwardNavigationGestures(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "allowsAirPlayForMediaPlayback":
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsAirPlayForMediaPlayback(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "allowFileAccess":
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowFileAccess(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "limitsNavigationsToAppBoundDomains":
                ((RNCWebViewManagerInterface) this.mViewManager).setLimitsNavigationsToAppBoundDomains(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "setBuiltInZoomControls":
                ((RNCWebViewManagerInterface) this.mViewManager).setSetBuiltInZoomControls(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "pullToRefreshEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setPullToRefreshEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "refreshControlLightMode":
                ((RNCWebViewManagerInterface) this.mViewManager).setRefreshControlLightMode(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "fraudulentWebsiteWarningEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setFraudulentWebsiteWarningEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "geolocationEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setGeolocationEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "downloadingMessage":
                ((RNCWebViewManagerInterface) this.mViewManager).setDownloadingMessage(t10, obj != null ? (String) obj : null);
                break;
            case "basicAuthCredential":
                ((RNCWebViewManagerInterface) this.mViewManager).setBasicAuthCredential(t10, (ReadableMap) obj);
                break;
            case "enableApplePay":
                ((RNCWebViewManagerInterface) this.mViewManager).setEnableApplePay(t10, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "mediaPlaybackRequiresUserAction":
                ((RNCWebViewManagerInterface) this.mViewManager).setMediaPlaybackRequiresUserAction(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "thirdPartyCookiesEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setThirdPartyCookiesEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "autoManageStatusBarEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setAutoManageStatusBarEnabled(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "androidLayerType":
                ((RNCWebViewManagerInterface) this.mViewManager).setAndroidLayerType(t10, (String) obj);
                break;
            case "suppressMenuItems":
                ((RNCWebViewManagerInterface) this.mViewManager).setSuppressMenuItems(t10, (ReadableArray) obj);
                break;
            case "showsHorizontalScrollIndicator":
                ((RNCWebViewManagerInterface) this.mViewManager).setShowsHorizontalScrollIndicator(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "scalesPageToFit":
                ((RNCWebViewManagerInterface) this.mViewManager).setScalesPageToFit(t10, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "decelerationRate":
                ((RNCWebViewManagerInterface) this.mViewManager).setDecelerationRate(t10, obj == null ? 0.0d : ((Double) obj).doubleValue());
                break;
            case "contentInsetAdjustmentBehavior":
                ((RNCWebViewManagerInterface) this.mViewManager).setContentInsetAdjustmentBehavior(t10, (String) obj);
                break;
            default:
                super.setProperty(t10, str, obj);
                break;
        }
    }
}
