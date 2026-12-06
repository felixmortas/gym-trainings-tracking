package com.facebook.react.modules.network;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import nc.m;
import nc.n;
import nc.t;
import nc.u;

/* JADX INFO: loaded from: classes.dex */
public class ReactCookieJarContainer implements CookieJarContainer {
    private n cookieJar = null;

    @Override // com.facebook.react.modules.network.CookieJarContainer, nc.n
    public List<m> loadForRequest(u uVar) {
        n nVar = this.cookieJar;
        if (nVar == null) {
            return Collections.EMPTY_LIST;
        }
        List<m> listLoadForRequest = nVar.loadForRequest(uVar);
        ArrayList arrayList = new ArrayList();
        for (m mVar : listLoadForRequest) {
            try {
                new t.a().a(mVar.e(), mVar.g());
                arrayList.add(mVar);
            } catch (IllegalArgumentException unused) {
            }
        }
        return arrayList;
    }

    @Override // com.facebook.react.modules.network.CookieJarContainer
    public void removeCookieJar() {
        this.cookieJar = null;
    }

    @Override // com.facebook.react.modules.network.CookieJarContainer, nc.n
    public void saveFromResponse(u uVar, List<m> list) {
        n nVar = this.cookieJar;
        if (nVar != null) {
            nVar.saveFromResponse(uVar, list);
        }
    }

    @Override // com.facebook.react.modules.network.CookieJarContainer
    public void setCookieJar(n nVar) {
        this.cookieJar = nVar;
    }
}
