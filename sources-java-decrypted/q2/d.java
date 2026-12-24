package q2;

import y1.e;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f7431d;

    public d() {
        super(12, 1);
        this.f7431d = new Object();
    }

    @Override // y1.e
    public final Object a() {
        Object objA;
        synchronized (this.f7431d) {
            objA = super.a();
        }
        return objA;
    }

    @Override // y1.e
    public final boolean b(Object obj) {
        boolean zB;
        synchronized (this.f7431d) {
            zB = super.b(obj);
        }
        return zB;
    }
}
