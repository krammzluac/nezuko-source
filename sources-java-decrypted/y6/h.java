package y6;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class h implements c, Serializable {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f10889u = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "t");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile i7.a f10890s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile Object f10891t;

    @Override // y6.c
    public final Object getValue() {
        Object obj = this.f10891t;
        k kVar = k.f10896a;
        if (obj != kVar) {
            return obj;
        }
        i7.a aVar = this.f10890s;
        if (aVar != null) {
            Object objInvoke = aVar.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10889u;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, kVar, objInvoke)) {
                if (atomicReferenceFieldUpdater.get(this) != kVar) {
                }
            }
            this.f10890s = null;
            return objInvoke;
        }
        return this.f10891t;
    }

    public final String toString() {
        return this.f10891t != k.f10896a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
