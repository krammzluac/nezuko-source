package j7;

/* JADX INFO: loaded from: classes.dex */
public abstract class n extends b implements p7.e {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f5710y;

    public n(Object obj, Class cls, String str, String str2) {
        super(obj, cls, str, str2, true);
        this.f5710y = false;
    }

    public final p7.a c() {
        if (this.f5710y) {
            return this;
        }
        p7.a aVar = this.f5698s;
        if (aVar != null) {
            return aVar;
        }
        p7.a aVarA = a();
        this.f5698s = aVarA;
        return aVarA;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            return b().equals(nVar.b()) && this.f5701v.equals(nVar.f5701v) && this.f5702w.equals(nVar.f5702w) && v4.d.c(this.f5699t, nVar.f5699t);
        }
        if (obj instanceof p7.e) {
            return obj.equals(c());
        }
        return false;
    }

    public final int hashCode() {
        return this.f5702w.hashCode() + ((this.f5701v.hashCode() + (b().hashCode() * 31)) * 31);
    }

    public final String toString() {
        p7.a aVarC = c();
        return aVarC != this ? aVarC.toString() : a2.a.q(new StringBuilder("property "), this.f5701v, " (Kotlin reflection is not available)");
    }
}
