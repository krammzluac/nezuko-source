package q7;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f7462a;

    public a(z6.n nVar) {
        this.f7462a = new AtomicReference(nVar);
    }

    @Override // q7.g
    public final Iterator iterator() {
        g gVar = (g) this.f7462a.getAndSet(null);
        if (gVar != null) {
            return gVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
