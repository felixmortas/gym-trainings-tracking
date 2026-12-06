package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.ContactsContract;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class I extends L {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f19720d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f19721e = {"_id", "_data"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ContentResolver f19722c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(Executor executor, p324y3.i pooledByteBufferFactory, ContentResolver contentResolver) {
        super(executor, pooledByteBufferFactory);
        kotlin.jvm.internal.q.g(executor, "executor");
        kotlin.jvm.internal.q.g(pooledByteBufferFactory, "pooledByteBufferFactory");
        kotlin.jvm.internal.q.g(contentResolver, "contentResolver");
        this.f19722c = contentResolver;
    }

    private final com.facebook.imagepipeline.image.h g(Uri uri) throws IOException {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.f19722c.openFileDescriptor(uri, "r");
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                throw new IllegalStateException("Required value was null.");
            }
            com.facebook.imagepipeline.image.h hVarE = e(new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()), (int) parcelFileDescriptorOpenFileDescriptor.getStatSize());
            kotlin.jvm.internal.q.f(hVarE, "getEncodedImage(...)");
            parcelFileDescriptorOpenFileDescriptor.close();
            return hVarE;
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    @Override // com.facebook.imagepipeline.producers.L
    protected com.facebook.imagepipeline.image.h d(com.facebook.imagepipeline.request.b imageRequest) throws IOException {
        com.facebook.imagepipeline.image.h hVarG;
        InputStream inputStreamCreateInputStream;
        kotlin.jvm.internal.q.g(imageRequest, "imageRequest");
        Uri sourceUri = imageRequest.getSourceUri();
        kotlin.jvm.internal.q.f(sourceUri, "getSourceUri(...)");
        if (!D3.f.k(sourceUri)) {
            if (D3.f.j(sourceUri) && (hVarG = g(sourceUri)) != null) {
                return hVarG;
            }
            InputStream inputStreamOpenInputStream = this.f19722c.openInputStream(sourceUri);
            if (inputStreamOpenInputStream != null) {
                return e(inputStreamOpenInputStream, -1);
            }
            throw new IllegalStateException("Required value was null.");
        }
        String string = sourceUri.toString();
        kotlin.jvm.internal.q.f(string, "toString(...)");
        if (Rb.m.w(string, "/photo", false, 2, null)) {
            inputStreamCreateInputStream = this.f19722c.openInputStream(sourceUri);
        } else {
            String string2 = sourceUri.toString();
            kotlin.jvm.internal.q.f(string2, "toString(...)");
            if (Rb.m.w(string2, "/display_photo", false, 2, null)) {
                try {
                    AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.f19722c.openAssetFileDescriptor(sourceUri, "r");
                    if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    inputStreamCreateInputStream = assetFileDescriptorOpenAssetFileDescriptor.createInputStream();
                } catch (IOException unused) {
                    throw new IOException("Contact photo does not exist: " + sourceUri);
                }
            } else {
                InputStream inputStreamOpenContactPhotoInputStream = ContactsContract.Contacts.openContactPhotoInputStream(this.f19722c, sourceUri);
                if (inputStreamOpenContactPhotoInputStream == null) {
                    throw new IOException("Contact photo does not exist: " + sourceUri);
                }
                inputStreamCreateInputStream = inputStreamOpenContactPhotoInputStream;
            }
        }
        if (inputStreamCreateInputStream != null) {
            return e(inputStreamCreateInputStream, -1);
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // com.facebook.imagepipeline.producers.L
    protected String f() {
        return "LocalContentUriFetchProducer";
    }
}
