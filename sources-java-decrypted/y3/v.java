package y3;

/* JADX INFO: loaded from: classes.dex */
public final class v extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w f10810a;

    @Override // y3.q
    public final void b(r rVar) {
        w wVar = this.f10810a;
        int i9 = wVar.R - 1;
        wVar.R = i9;
        if (i9 == 0) {
            wVar.S = false;
            wVar.n();
        }
        rVar.w(this);
    }

    @Override // y3.s, y3.q
    public final void d(r rVar) {
        w wVar = this.f10810a;
        if (wVar.S) {
            return;
        }
        wVar.G();
        wVar.S = true;
    }
}
