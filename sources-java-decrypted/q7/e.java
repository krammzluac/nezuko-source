package q7;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Iterator, k7.a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Iterator f7467t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Object f7469v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ g f7470w;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7466s = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f7468u = -1;

    public e(f fVar) {
        this.f7470w = fVar;
        this.f7467t = fVar.f7471a.iterator();
    }

    public final void a() {
        int i9;
        Object next;
        g gVar;
        do {
            Iterator it = this.f7467t;
            if (it.hasNext()) {
                next = it.next();
                gVar = this.f7470w;
            } else {
                i9 = 0;
            }
            this.f7468u = i9;
        } while (((Boolean) ((f) gVar).f7473c.invoke(next)).booleanValue() != ((f) gVar).f7472b);
        this.f7469v = next;
        i9 = 1;
        this.f7468u = i9;
    }

    public final void b() {
        Iterator it = this.f7467t;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((m) this.f7470w).f7481c.invoke(next)).booleanValue()) {
                this.f7468u = 1;
                this.f7469v = next;
                return;
            }
        }
        this.f7468u = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f7466s) {
            case 0:
                if (this.f7468u == -1) {
                    a();
                }
                return this.f7468u == 1;
            default:
                if (this.f7468u == -1) {
                    b();
                }
                return this.f7468u == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f7466s) {
            case 0:
                if (this.f7468u == -1) {
                    a();
                }
                if (this.f7468u == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f7469v;
                this.f7469v = null;
                this.f7468u = -1;
                return obj;
            default:
                if (this.f7468u == -1) {
                    b();
                }
                if (this.f7468u == 0) {
                    throw new NoSuchElementException();
                }
                Object obj2 = this.f7469v;
                this.f7469v = null;
                this.f7468u = -1;
                return obj2;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f7466s) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public e(m mVar) {
        this.f7470w = mVar;
        this.f7467t = ((g) mVar.f7480b).iterator();
    }
}
