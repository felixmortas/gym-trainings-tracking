package p081fa;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface h {
    g a();

    h b(String str);

    h setDescription(String str);

    default h c(List list) {
        return this;
    }
}
