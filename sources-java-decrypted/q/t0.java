package q;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class t0 extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7296s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ i7.c f7297t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t0(i7.c cVar, int i9) {
        super(1);
        this.f7296s = i9;
        this.f7297t = cVar;
    }

    private l0.g a(Object obj) {
        int i9;
        l0.m mVar = (l0.m) obj;
        v4.d.m(mVar, "invalid");
        synchronized (l0.o.f6211b) {
            i9 = l0.o.f6213d;
            l0.o.f6213d = i9 + 1;
        }
        return new l0.g(i9, mVar, this.f7297t);
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        Object objI;
        Throwable th;
        switch (this.f7296s) {
            case 0:
                return this.f7297t.invoke(Long.valueOf(((Number) obj).longValue()));
            case 1:
            default:
                Throwable th2 = (Throwable) obj;
                try {
                    th = (Throwable) this.f7297t.invoke(th2);
                    boolean zC = v4.d.c(th2.getMessage(), th.getMessage());
                    objI = th;
                    if (!zC && !v4.d.c(th.getMessage(), th2.toString())) {
                        objI = th;
                        objI = null;
                    }
                } catch (Throwable th3) {
                    objI = c6.i(th3);
                }
                objI = th;
                return (Throwable) (objI instanceof y6.f ? null : objI);
            case 2:
                return a(obj);
            case 3:
                l0.m mVar = (l0.m) obj;
                v4.d.m(mVar, "invalid");
                l0.i iVar = (l0.i) this.f7297t.invoke(mVar);
                synchronized (l0.o.f6211b) {
                    l0.o.f6212c = l0.o.f6212c.h(iVar.d());
                }
                return iVar;
        }
    }
}
