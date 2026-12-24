package y5;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class m extends q {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f10872s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f10873t;

    public m(Object obj) {
        this.f10873t = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f10872s;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f10872s) {
            throw new NoSuchElementException();
        }
        this.f10872s = true;
        return this.f10873t;
    }
}
