package y5;

import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class j extends k {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final transient int f10867u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final transient int f10868v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ k f10869w;

    public j(k kVar, int i9, int i10) {
        this.f10869w = kVar;
        this.f10867u = i9;
        this.f10868v = i10;
    }

    @Override // y5.h
    public final Object[] d() {
        return this.f10869w.d();
    }

    @Override // y5.h
    public final int f() {
        return this.f10869w.g() + this.f10867u + this.f10868v;
    }

    @Override // y5.h
    public final int g() {
        return this.f10869w.g() + this.f10867u;
    }

    @Override // java.util.List
    public final Object get(int i9) {
        v4.d.h(i9, this.f10868v);
        return this.f10869w.get(i9 + this.f10867u);
    }

    @Override // y5.k, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // y5.k, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // y5.k, java.util.List
    /* JADX INFO: renamed from: n */
    public final k subList(int i9, int i10) {
        v4.d.p(i9, i10, this.f10868v);
        int i11 = this.f10867u;
        return this.f10869w.subList(i9 + i11, i10 + i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10868v;
    }

    @Override // y5.k, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i9) {
        return listIterator(i9);
    }
}
