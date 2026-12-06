package kotlin.properties;

import Pb.i;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements c {
    private Object value;

    public a(Object obj) {
        this.value = obj;
    }

    protected abstract void afterChange(i iVar, Object obj, Object obj2);

    protected boolean beforeChange(i property, Object obj, Object obj2) {
        q.g(property, "property");
        return true;
    }

    @Override // kotlin.properties.c, kotlin.properties.b
    public Object getValue(Object obj, i property) {
        q.g(property, "property");
        return this.value;
    }

    @Override // kotlin.properties.c
    public void setValue(Object obj, i property, Object obj2) {
        q.g(property, "property");
        Object obj3 = this.value;
        if (beforeChange(property, obj3, obj2)) {
            this.value = obj2;
            afterChange(property, obj3, obj2);
        }
    }

    public String toString() {
        return "ObservableProperty(value=" + this.value + ')';
    }
}
