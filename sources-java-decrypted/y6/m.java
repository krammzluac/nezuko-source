package y6;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class m implements c, Serializable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public i7.a f10898s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Object f10899t;

    @Override // y6.c
    public final Object getValue() {
        if (this.f10899t == k.f10896a) {
            i7.a aVar = this.f10898s;
            v4.d.j(aVar);
            this.f10899t = aVar.invoke();
            this.f10898s = null;
        }
        return this.f10899t;
    }

    public final String toString() {
        return this.f10899t != k.f10896a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
