package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Iterator {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Iterator f2785s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Iterator f2786t;

    public d(Iterator it, Iterator it2) {
        this.f2785s = it;
        this.f2786t = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f2785s.hasNext()) {
            return true;
        }
        return this.f2786t.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        Iterator it = this.f2785s;
        if (it.hasNext()) {
            return new p(((Integer) it.next()).toString());
        }
        Iterator it2 = this.f2786t;
        if (it2.hasNext()) {
            return new p((String) it2.next());
        }
        throw new NoSuchElementException();
    }
}
