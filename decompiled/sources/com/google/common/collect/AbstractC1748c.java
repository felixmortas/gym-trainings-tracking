package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.common.collect.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC1748c extends AbstractC1749d implements E {
    private static final long serialVersionUID = 6588350623831699109L;

    protected AbstractC1748c(Map map) {
        super(map);
    }

    @Override // com.google.common.collect.AbstractC1749d
    Collection A(Collection collection) {
        return Collections.unmodifiableList((List) collection);
    }

    @Override // com.google.common.collect.AbstractC1749d
    Collection B(Object obj, Collection collection) {
        return C(obj, (List) collection, null);
    }

    @Override // com.google.common.collect.AbstractC1749d, com.google.common.collect.I
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public List get(Object obj) {
        return (List) super.get(obj);
    }

    @Override // com.google.common.collect.AbstractC1751f, com.google.common.collect.I
    public Map asMap() {
        return super.asMap();
    }

    @Override // com.google.common.collect.AbstractC1751f
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.AbstractC1749d, com.google.common.collect.I
    public boolean put(Object obj, Object obj2) {
        return super.put(obj, obj2);
    }
}
