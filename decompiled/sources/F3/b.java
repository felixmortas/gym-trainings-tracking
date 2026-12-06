package F3;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements e {
    @Override // F3.e
    public void onFailure(c cVar) {
        try {
            onFailureImpl(cVar);
        } finally {
            cVar.close();
        }
    }

    protected abstract void onFailureImpl(c cVar);

    @Override // F3.e
    public void onNewResult(c cVar) {
        boolean zIsFinished = cVar.isFinished();
        try {
            onNewResultImpl(cVar);
        } finally {
            if (zIsFinished) {
                cVar.close();
            }
        }
    }

    protected abstract void onNewResultImpl(c cVar);

    @Override // F3.e
    public void onCancellation(c cVar) {
    }

    @Override // F3.e
    public void onProgressUpdate(c cVar) {
    }
}
