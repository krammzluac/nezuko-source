package j7;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends b implements f, p7.c {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f5707y;
    public final int z;

    public g(int i9, Class cls, String str, String str2, int i10) {
        super(a.f5697s, cls, str, str2, (i10 & 1) == 1);
        this.f5707y = i9;
        this.z = i10 >> 1;
    }

    @Override // j7.b
    public final p7.a a() {
        t.f5716a.getClass();
        return this;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            return this.f5701v.equals(gVar.f5701v) && this.f5702w.equals(gVar.f5702w) && this.z == gVar.z && this.f5707y == gVar.f5707y && v4.d.c(this.f5699t, gVar.f5699t) && v4.d.c(b(), gVar.b());
        }
        if (!(obj instanceof p7.c)) {
            return false;
        }
        p7.a aVar = this.f5698s;
        if (aVar == null) {
            a();
            this.f5698s = this;
            aVar = this;
        }
        return obj.equals(aVar);
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final int hashCode() {
        return this.f5702w.hashCode() + ((this.f5701v.hashCode() + (b() == null ? 0 : b().hashCode() * 31)) * 31);
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final String toString() {
        p7.a aVar = this.f5698s;
        if (aVar == null) {
            a();
            this.f5698s = this;
            aVar = this;
        }
        if (aVar != this) {
            return aVar.toString();
        }
        String str = this.f5701v;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : a2.a.o("function ", str, " (Kotlin reflection is not available)");
    }

    @Override // j7.f
    public final int getArity() {
        return this.f5707y;
    }
}
