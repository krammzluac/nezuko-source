package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class n5 implements Iterator {
    @Override // java.util.Iterator
    public final Object next() {
        m5 m5Var = (m5) this;
        int i9 = m5Var.f3027s;
        if (i9 >= m5Var.f3028t) {
            throw new NoSuchElementException();
        }
        m5Var.f3027s = i9 + 1;
        return Byte.valueOf(m5Var.f3029u.n(i9));
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
