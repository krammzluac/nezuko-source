package y5;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements Iterator {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f10850s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f10851t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f10852u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ g f10853v;

    public d(g gVar) {
        this.f10853v = gVar;
        this.f10850s = gVar.f10862w;
        this.f10851t = gVar.isEmpty() ? -1 : 0;
        this.f10852u = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10851t >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object eVar;
        g gVar = this.f10853v;
        if (gVar.f10862w != this.f10850s) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i9 = this.f10851t;
        this.f10852u = i9;
        b bVar = (b) this;
        int i10 = bVar.f10846w;
        g gVar2 = bVar.f10847x;
        switch (i10) {
            case 0:
                eVar = gVar2.i()[i9];
                break;
            case 1:
                eVar = new e(gVar2, i9);
                break;
            default:
                eVar = gVar2.j()[i9];
                break;
        }
        int i11 = this.f10851t + 1;
        if (i11 >= gVar.f10863x) {
            i11 = -1;
        }
        this.f10851t = i11;
        return eVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        g gVar = this.f10853v;
        int i9 = gVar.f10862w;
        int i10 = this.f10850s;
        if (i9 != i10) {
            throw new ConcurrentModificationException();
        }
        int i11 = this.f10852u;
        if (!(i11 >= 0)) {
            throw new IllegalStateException("no calls to next() since the last call to remove()");
        }
        this.f10850s = i10 + 32;
        gVar.remove(gVar.i()[i11]);
        this.f10851t--;
        this.f10852u = -1;
    }
}
