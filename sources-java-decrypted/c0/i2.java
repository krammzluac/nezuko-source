package c0;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class i2 implements Iterable, k7.a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f2511t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f2513v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f2514w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f2515x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f2516y;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int[] f2510s = new int[0];

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Object[] f2512u = new Object[0];
    public ArrayList z = new ArrayList();

    public final int b(d dVar) {
        v4.d.m(dVar, "anchor");
        if (!(!this.f2515x)) {
            e0.q("Use active SlotWriter to determine anchor location instead".toString());
            throw null;
        }
        if (dVar.a()) {
            return dVar.f2428a;
        }
        throw new IllegalArgumentException("Anchor refers to a group that was removed".toString());
    }

    public final boolean d(int i9, d dVar) {
        if (!(!this.f2515x)) {
            e0.q("Writer is active".toString());
            throw null;
        }
        if (i9 < 0 || i9 >= this.f2511t) {
            e0.q("Invalid group index".toString());
            throw null;
        }
        if (h(dVar)) {
            int iF = e0.f(this.f2510s, i9) + i9;
            int i10 = dVar.f2428a;
            if (i9 <= i10 && i10 < iF) {
                return true;
            }
        }
        return false;
    }

    public final h2 f() {
        if (this.f2515x) {
            throw new IllegalStateException("Cannot read while a writer is pending".toString());
        }
        this.f2514w++;
        return new h2(this);
    }

    public final l2 g() {
        if (!(!this.f2515x)) {
            e0.q("Cannot start a writer when another writer is pending".toString());
            throw null;
        }
        if (this.f2514w > 0) {
            e0.q("Cannot start a writer when a reader is pending".toString());
            throw null;
        }
        this.f2515x = true;
        this.f2516y++;
        return new l2(this);
    }

    public final boolean h(d dVar) {
        int iF;
        return dVar.a() && (iF = e0.F(this.z, dVar.f2428a, this.f2511t)) >= 0 && v4.d.c(this.z.get(iF), dVar);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new z0(0, this.f2511t, this);
    }
}
