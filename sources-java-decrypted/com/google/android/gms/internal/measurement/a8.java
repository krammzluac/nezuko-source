package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class a8 implements Iterator {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f2758s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Iterator f2759t;

    public a8(v7 v7Var) {
        this.f2759t = v7Var.f3186s.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f2758s) {
            case 0:
                break;
        }
        return this.f2759t.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        switch (this.f2758s) {
            case 0:
                break;
        }
        return (String) this.f2759t.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f2758s) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException("Remove not supported");
        }
    }

    public a8(w4.u uVar) {
        this.f2759t = uVar.f10204s.keySet().iterator();
    }
}
