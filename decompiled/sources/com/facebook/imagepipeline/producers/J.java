package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.database.Cursor;
import android.graphics.Rect;
import android.media.ExifInterface;
import android.net.Uri;
import android.provider.MediaStore;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class J extends L implements u0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Class f19723d = J.class;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f19724e = {"_id", "_data"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String[] f19725f = {"_data"};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Rect f19726g = new Rect(0, 0, 512, 384);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Rect f19727h = new Rect(0, 0, 96, 96);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ContentResolver f19728c;

    public J(Executor executor, p324y3.i iVar, ContentResolver contentResolver) {
        super(executor, iVar);
        this.f19728c = contentResolver;
    }

    private com.facebook.imagepipeline.image.h g(Uri uri, p075f4.g gVar) {
        Cursor cursorQuery;
        com.facebook.imagepipeline.image.h hVarJ;
        if (gVar == null || (cursorQuery = this.f19728c.query(uri, f19724e, null, null, null)) == null) {
            return null;
        }
        try {
            if (!cursorQuery.moveToFirst() || (hVarJ = j(gVar, cursorQuery.getLong(cursorQuery.getColumnIndex("_id")))) == null) {
                return null;
            }
            int columnIndex = cursorQuery.getColumnIndex("_data");
            if (columnIndex >= 0) {
                hVarJ.q1(i(cursorQuery.getString(columnIndex)));
            }
            return hVarJ;
        } finally {
            cursorQuery.close();
        }
    }

    private static int h(String str) {
        if (str == null) {
            return -1;
        }
        return (int) new File(str).length();
    }

    private static int i(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return p260t4.f.a(new ExifInterface(str).getAttributeInt("Orientation", 1));
        } catch (IOException e10) {
            p298w3.a.l(f19723d, e10, "Unable to retrieve thumbnail rotation for %s", str);
            return 0;
        }
    }

    private com.facebook.imagepipeline.image.h j(p075f4.g gVar, long j10) {
        Cursor cursorQueryMiniThumbnail;
        int columnIndex;
        int iK = k(gVar);
        if (iK == 0 || (cursorQueryMiniThumbnail = MediaStore.Images.Thumbnails.queryMiniThumbnail(this.f19728c, j10, iK, f19725f)) == null) {
            return null;
        }
        try {
            if (cursorQueryMiniThumbnail.moveToFirst() && (columnIndex = cursorQueryMiniThumbnail.getColumnIndex("_data")) >= 0) {
                String str = (String) p285v3.k.g(cursorQueryMiniThumbnail.getString(columnIndex));
                if (new File(str).exists()) {
                    return e(new FileInputStream(str), h(str));
                }
            }
            return null;
        } finally {
            cursorQueryMiniThumbnail.close();
        }
    }

    private static int k(p075f4.g gVar) {
        Rect rect = f19727h;
        if (v0.b(rect.width(), rect.height(), gVar)) {
            return 3;
        }
        Rect rect2 = f19726g;
        return v0.b(rect2.width(), rect2.height(), gVar) ? 1 : 0;
    }

    @Override // com.facebook.imagepipeline.producers.u0
    public boolean b(p075f4.g gVar) {
        Rect rect = f19726g;
        return v0.b(rect.width(), rect.height(), gVar);
    }

    @Override // com.facebook.imagepipeline.producers.L
    protected com.facebook.imagepipeline.image.h d(com.facebook.imagepipeline.request.b bVar) {
        Uri sourceUri = bVar.getSourceUri();
        if (D3.f.j(sourceUri)) {
            return g(sourceUri, bVar.getResizeOptions());
        }
        return null;
    }

    @Override // com.facebook.imagepipeline.producers.L
    protected String f() {
        return "LocalContentUriThumbnailFetchProducer";
    }
}
