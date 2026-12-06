package R6;

import S5.AbstractC0905q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j extends Exception {
    protected j() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String str) {
        super(str);
        AbstractC0905q.g(str, "Detail message must not be empty");
    }
}
