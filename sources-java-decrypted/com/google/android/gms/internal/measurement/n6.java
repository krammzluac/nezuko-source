package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class n6 extends k5 implements p6, RandomAccess {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final List f3058t;

    static {
        new n6();
    }

    public n6() {
        super(false);
        this.f3058t = Collections.emptyList();
    }

    @Override // com.google.android.gms.internal.measurement.p6
    public final p6 a() {
        return this.f2985s ? new v7(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i9, Object obj) {
        b();
        this.f3058t.add(i9, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.k5, java.util.AbstractList, java.util.List
    public final boolean addAll(int i9, Collection collection) {
        b();
        if (collection instanceof p6) {
            collection = ((p6) collection).i();
        }
        boolean zAddAll = this.f3058t.addAll(i9, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.android.gms.internal.measurement.k6
    public final k6 c(int i9) {
        List list = this.f3058t;
        if (i9 < list.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i9);
        arrayList.addAll(list);
        return new n6(arrayList);
    }

    @Override // com.google.android.gms.internal.measurement.k5, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        b();
        this.f3058t.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.p6
    public final void e(p5 p5Var) {
        b();
        this.f3058t.add(p5Var);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i9) {
        String str;
        List list = this.f3058t;
        Object obj = list.get(i9);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof p5)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, e6.f2811a);
            q0 q0Var = c8.f2780a;
            int length = bArr.length;
            c8.f2780a.getClass();
            if (q0.g(0, bArr, length)) {
                list.set(i9, str2);
            }
            return str2;
        }
        p5 p5Var = (p5) obj;
        p5Var.getClass();
        Charset charset = e6.f2811a;
        if (p5Var.o() == 0) {
            str = "";
        } else {
            q5 q5Var = (q5) p5Var;
            str = new String(q5Var.f3106v, q5Var.p(), q5Var.o(), charset);
        }
        q5 q5Var2 = (q5) p5Var;
        int iP = q5Var2.p();
        int iO = q5Var2.o() + iP;
        c8.f2780a.getClass();
        if (q0.g(iP, q5Var2.f3106v, iO)) {
            list.set(i9, str);
        }
        return str;
    }

    @Override // com.google.android.gms.internal.measurement.p6
    public final List i() {
        return Collections.unmodifiableList(this.f3058t);
    }

    @Override // com.google.android.gms.internal.measurement.p6
    public final Object j(int i9) {
        return this.f3058t.get(i9);
    }

    @Override // com.google.android.gms.internal.measurement.k5, java.util.AbstractList, java.util.List
    public final Object remove(int i9) {
        b();
        Object objRemove = this.f3058t.remove(i9);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (!(objRemove instanceof p5)) {
            return new String((byte[]) objRemove, e6.f2811a);
        }
        p5 p5Var = (p5) objRemove;
        p5Var.getClass();
        Charset charset = e6.f2811a;
        if (p5Var.o() == 0) {
            return "";
        }
        q5 q5Var = (q5) p5Var;
        return new String(q5Var.f3106v, q5Var.p(), q5Var.o(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i9, Object obj) {
        b();
        Object obj2 = this.f3058t.set(i9, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof p5)) {
            return new String((byte[]) obj2, e6.f2811a);
        }
        p5 p5Var = (p5) obj2;
        p5Var.getClass();
        Charset charset = e6.f2811a;
        if (p5Var.o() == 0) {
            return "";
        }
        q5 q5Var = (q5) p5Var;
        return new String(q5Var.f3106v, q5Var.p(), q5Var.o(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3058t.size();
    }

    public n6(int i9) {
        this(new ArrayList(i9));
    }

    @Override // com.google.android.gms.internal.measurement.k5, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f3058t.size(), collection);
    }

    public n6(ArrayList arrayList) {
        super(true);
        this.f3058t = arrayList;
    }
}
