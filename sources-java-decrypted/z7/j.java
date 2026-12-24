package z7;

import java.util.concurrent.atomic.AtomicReferenceArray;
import x7.v;

/* JADX INFO: loaded from: classes.dex */
public final class j extends v {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final AtomicReferenceArray f11127w;

    public j(long j5, j jVar, int i9) {
        super(j5, jVar, i9);
        this.f11127w = new AtomicReferenceArray(i.f11126f);
    }

    @Override // x7.v
    public final int f() {
        return i.f11126f;
    }

    @Override // x7.v
    public final void g(int i9, c7.j jVar) {
        this.f11127w.set(i9, i.f11125e);
        h();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f10677u + ", hashCode=" + hashCode() + ']';
    }
}
