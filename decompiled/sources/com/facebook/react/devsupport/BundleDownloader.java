package com.facebook.react.devsupport;

import Cc.C0714e;
import Cc.InterfaceC0716g;
import Cc.V;
import com.facebook.react.common.DebugServerException;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.devsupport.interfaces.DevBundleDownloadListener;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import nc.InterfaceC2235e;
import nc.InterfaceC2236f;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class BundleDownloader {
    private static final int FILES_CHANGED_COUNT_NOT_BUILT_BY_BUNDLER = -2;
    private static final String TAG = "BundleDownloader";
    private final nc.z mClient;
    private InterfaceC2235e mDownloadBundleFromURLCall;

    public static class BundleInfo {
        private int mFilesChangedCount;
        private String mUrl;

        public static BundleInfo fromJSONString(String str) {
            if (str == null) {
                return null;
            }
            BundleInfo bundleInfo = new BundleInfo();
            try {
                JSONObject jSONObject = new JSONObject(str);
                bundleInfo.mUrl = jSONObject.getString("url");
                bundleInfo.mFilesChangedCount = jSONObject.getInt("filesChangedCount");
                return bundleInfo;
            } catch (JSONException e10) {
                p298w3.a.n(BundleDownloader.TAG, "Invalid bundle info: ", e10);
                return null;
            }
        }

        public int getFilesChangedCount() {
            return this.mFilesChangedCount;
        }

        public String getUrl() {
            String str = this.mUrl;
            return str != null ? str : "unknown";
        }

        public String toJSONString() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", this.mUrl);
                jSONObject.put("filesChangedCount", this.mFilesChangedCount);
                return jSONObject.toString();
            } catch (JSONException e10) {
                p298w3.a.n(BundleDownloader.TAG, "Can't serialize bundle info: ", e10);
                return null;
            }
        }
    }

    public BundleDownloader(nc.z zVar) {
        this.mClient = zVar;
    }

    private static void populateBundleInfo(String str, nc.t tVar, BundleInfo bundleInfo) {
        bundleInfo.mUrl = str;
        String strB = tVar.b("X-Metro-Files-Changed-Count");
        if (strB != null) {
            try {
                bundleInfo.mFilesChangedCount = Integer.parseInt(strB);
            } catch (NumberFormatException unused) {
                bundleInfo.mFilesChangedCount = FILES_CHANGED_COUNT_NOT_BUILT_BY_BUNDLER;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processBundleResult(String str, int i10, nc.t tVar, InterfaceC0716g interfaceC0716g, File file, BundleInfo bundleInfo, DevBundleDownloadListener devBundleDownloadListener) throws IOException {
        if (i10 != 200) {
            String strC1 = interfaceC0716g.c1();
            DebugServerException debugServerException = DebugServerException.parse(str, strC1);
            if (debugServerException != null) {
                devBundleDownloadListener.onFailure(debugServerException);
                return;
            }
            devBundleDownloadListener.onFailure(new DebugServerException("The development server returned response error code: " + i10 + "\n\nURL: " + str + "\n\nBody:\n" + strC1));
            return;
        }
        if (bundleInfo != null) {
            populateBundleInfo(str, tVar, bundleInfo);
        }
        File file2 = new File(file.getPath() + ".tmp");
        if (!storePlainJSInFile(interfaceC0716g, file2) || file2.renameTo(file)) {
            devBundleDownloadListener.onSuccess();
            return;
        }
        throw new IOException("Couldn't rename " + file2 + " to " + file);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processMultipartResponse(final String str, final nc.D d10, String str2, final File file, final BundleInfo bundleInfo, final DevBundleDownloadListener devBundleDownloadListener) {
        if (new MultipartStreamReader(d10.a().source(), str2).readAllParts(new MultipartStreamReader.ChunkListener() { // from class: com.facebook.react.devsupport.BundleDownloader.2
            @Override // com.facebook.react.devsupport.MultipartStreamReader.ChunkListener
            public void onChunkComplete(Map<String, String> map, C0714e c0714e, boolean z10) throws IOException {
                if (z10) {
                    int iJ = d10.j();
                    if (map.containsKey("X-Http-Status")) {
                        iJ = Integer.parseInt(map.get("X-Http-Status"));
                    }
                    BundleDownloader.this.processBundleResult(str, iJ, nc.t.g(map), c0714e, file, bundleInfo, devBundleDownloadListener);
                    return;
                }
                if (map.containsKey("Content-Type") && map.get("Content-Type").equals("application/json")) {
                    try {
                        JSONObject jSONObject = new JSONObject(c0714e.c1());
                        devBundleDownloadListener.onProgress(jSONObject.has("status") ? jSONObject.getString("status") : "Bundling", jSONObject.has("done") ? Integer.valueOf(jSONObject.getInt("done")) : null, jSONObject.has("total") ? Integer.valueOf(jSONObject.getInt("total")) : null);
                    } catch (JSONException e10) {
                        p298w3.a.m(ReactConstants.TAG, "Error parsing progress JSON. " + e10.toString());
                    }
                }
            }

            @Override // com.facebook.react.devsupport.MultipartStreamReader.ChunkListener
            public void onChunkProgress(Map<String, String> map, long j10, long j11) {
                if ("application/javascript".equals(map.get("Content-Type"))) {
                    devBundleDownloadListener.onProgress("Downloading", Integer.valueOf((int) (j10 / 1024)), Integer.valueOf((int) (j11 / 1024)));
                }
            }
        })) {
            return;
        }
        devBundleDownloadListener.onFailure(new DebugServerException("Error while reading multipart response.\n\nResponse code: " + d10.j() + "\n\nURL: " + str.toString() + "\n\n"));
    }

    private static boolean storePlainJSInFile(InterfaceC0716g interfaceC0716g, File file) throws Throwable {
        V vF;
        try {
            vF = Cc.H.f(file);
            try {
                interfaceC0716g.W(vF);
                if (vF == null) {
                    return true;
                }
                vF.close();
                return true;
            } catch (Throwable th) {
                th = th;
                if (vF != null) {
                    vF.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            vF = null;
        }
    }

    public void downloadBundleFromURL(DevBundleDownloadListener devBundleDownloadListener, File file, String str, BundleInfo bundleInfo) {
        downloadBundleFromURL(devBundleDownloadListener, file, str, bundleInfo, new nc.B.a());
    }

    public void downloadBundleFromURL(final DevBundleDownloadListener devBundleDownloadListener, final File file, String str, final BundleInfo bundleInfo, nc.B.a aVar) {
        InterfaceC2235e interfaceC2235e = (InterfaceC2235e) p273u4.a.c(this.mClient.a(aVar.m(str).a("Accept", "multipart/mixed").b()));
        this.mDownloadBundleFromURLCall = interfaceC2235e;
        interfaceC2235e.Y(new InterfaceC2236f() { // from class: com.facebook.react.devsupport.BundleDownloader.1
            @Override // nc.InterfaceC2236f
            public void onFailure(InterfaceC2235e interfaceC2235e2, IOException iOException) {
                if (BundleDownloader.this.mDownloadBundleFromURLCall == null || BundleDownloader.this.mDownloadBundleFromURLCall.f0()) {
                    BundleDownloader.this.mDownloadBundleFromURLCall = null;
                    return;
                }
                BundleDownloader.this.mDownloadBundleFromURLCall = null;
                String string = interfaceC2235e2.i().l().toString();
                devBundleDownloadListener.onFailure(DebugServerException.makeGeneric(string, "Could not connect to development server.", "URL: " + string, iOException));
            }

            /* JADX WARN: Code duplicated, block: B:49:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:61:? A[SYNTHETIC] */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r9v1 */
            /* JADX WARN: Type inference failed for: r9v17, types: [nc.D] */
            /* JADX WARN: Type inference failed for: r9v18, types: [nc.D] */
            /* JADX WARN: Type inference failed for: r9v19 */
            /* JADX WARN: Type inference failed for: r9v2, types: [nc.D] */
            /* JADX WARN: Type inference failed for: r9v20 */
            /* JADX WARN: Type inference failed for: r9v21 */
            /* JADX WARN: Type inference failed for: r9v22 */
            /* JADX WARN: Type inference failed for: r9v5, types: [nc.e] */
            /* JADX WARN: Type inference failed for: r9v6 */
            @Override // nc.InterfaceC2236f
            public void onResponse(InterfaceC2235e interfaceC2235e2, nc.D d10) throws Throwable {
                ?? r10;
                Throwable th;
                ?? r11;
                try {
                    r10 = BundleDownloader.this.mDownloadBundleFromURLCall;
                    try {
                        if (r10 == 0 || BundleDownloader.this.mDownloadBundleFromURLCall.f0()) {
                            BundleDownloader.this.mDownloadBundleFromURLCall = null;
                            if (d10 != null) {
                                d10.close();
                                return;
                            }
                            return;
                        }
                        BundleDownloader.this.mDownloadBundleFromURLCall = null;
                        String string = d10.j0().l().toString();
                        Matcher matcher = Pattern.compile("multipart/mixed;.*boundary=\"([^\"]+)\"").matcher(d10.v("content-type"));
                        if (matcher.find()) {
                            try {
                                BundleDownloader.this.processMultipartResponse(string, d10, matcher.group(1), file, bundleInfo, devBundleDownloadListener);
                                r11 = d10;
                            } catch (Throwable th2) {
                                th = th2;
                                r10 = d10;
                                th = th;
                                if (r10 != 0) {
                                    throw th;
                                }
                                try {
                                    r10.close();
                                    throw th;
                                } catch (Throwable th3) {
                                    th.addSuppressed(th3);
                                    throw th;
                                }
                            }
                        } else {
                            r10 = d10;
                            nc.E eA = r10.a();
                            try {
                                BundleDownloader.this.processBundleResult(string, r10.j(), r10.X(), r10.a().source(), file, bundleInfo, devBundleDownloadListener);
                                r11 = r10;
                                if (eA != null) {
                                    eA.close();
                                    r11 = r10;
                                }
                            } catch (Throwable th4) {
                                if (eA == null) {
                                    throw th4;
                                }
                                try {
                                    eA.close();
                                    throw th4;
                                } catch (Throwable th5) {
                                    th4.addSuppressed(th5);
                                    throw th4;
                                }
                            }
                        }
                        r11.close();
                    } catch (Throwable th6) {
                        th = th6;
                        th = th;
                        if (r10 != 0) {
                            throw th;
                        }
                        r10.close();
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    r10 = d10;
                }
            }
        });
    }
}
