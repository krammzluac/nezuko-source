package l;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d extends f implements Iterator {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c f6136s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f6137t = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ g f6138u;

    public d(g gVar) {
        this.f6138u = gVar;
    }

    @Override // l.f
    public final void a(c cVar) {
        c cVar2 = this.f6136s;
        if (cVar == cVar2) {
            c cVar3 = cVar2.f6135v;
            this.f6136s = cVar3;
            this.f6137t = cVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f6137t) {
            return this.f6138u.f6141s != null;
        }
        c cVar = this.f6136s;
        return (cVar == null || cVar.f6134u == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        c cVar;
        if (this.f6137t) {
            this.f6137t = false;
            cVar = this.f6138u.f6141s;
        } else {
            c cVar2 = this.f6136s;
            cVar = cVar2 != null ? cVar2.f6134u : null;
        }
        this.f6136s = cVar;
        return this.f6136s;
    }
}
