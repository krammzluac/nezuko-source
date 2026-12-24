package d4;

import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public final class d extends FutureTask implements Comparable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final g4.c f3985s;

    public d(g4.c cVar) {
        super(cVar, null);
        this.f3985s = cVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        d dVar = (d) obj;
        g4.c cVar = this.f3985s;
        cVar.getClass();
        dVar.f3985s.getClass();
        return cVar.f4642s - dVar.f3985s.f4642s;
    }
}
