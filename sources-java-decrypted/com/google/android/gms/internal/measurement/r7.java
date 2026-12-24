package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class r7 implements Iterator {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3125s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3126t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Iterator f3127u;

    public r7(q7 q7Var) {
    }

    public final Iterator a() {
        this.f3127u.getClass();
        return this.f3127u;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        throw null;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        this.f3126t = true;
        this.f3125s++;
        throw null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f3126t) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f3126t = false;
        int i9 = q7.f3108s;
        throw null;
    }
}
