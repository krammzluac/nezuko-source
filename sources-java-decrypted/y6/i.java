package y6;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class i implements c, Serializable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public i7.a f10892s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile Object f10893t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Object f10894u;

    public i(i7.a aVar) {
        v4.d.m(aVar, "initializer");
        this.f10892s = aVar;
        this.f10893t = k.f10896a;
        this.f10894u = this;
    }

    @Override // y6.c
    public final Object getValue() {
        Object objInvoke;
        Object obj = this.f10893t;
        k kVar = k.f10896a;
        if (obj != kVar) {
            return obj;
        }
        synchronized (this.f10894u) {
            objInvoke = this.f10893t;
            if (objInvoke == kVar) {
                i7.a aVar = this.f10892s;
                v4.d.j(aVar);
                objInvoke = aVar.invoke();
                this.f10893t = objInvoke;
                this.f10892s = null;
            }
        }
        return objInvoke;
    }

    public final String toString() {
        return this.f10893t != k.f10896a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
