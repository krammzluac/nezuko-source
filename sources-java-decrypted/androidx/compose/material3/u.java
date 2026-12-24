package androidx.compose.material3;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w.a f821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w.a f822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w.a f823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w.a f824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w.a f825e;

    public u() {
        w.e eVar = t.f816a;
        w.e eVar2 = t.f817b;
        w.e eVar3 = t.f818c;
        w.e eVar4 = t.f819d;
        w.e eVar5 = t.f820e;
        v4.d.m(eVar, "extraSmall");
        v4.d.m(eVar2, "small");
        v4.d.m(eVar3, "medium");
        v4.d.m(eVar4, "large");
        v4.d.m(eVar5, "extraLarge");
        this.f821a = eVar;
        this.f822b = eVar2;
        this.f823c = eVar3;
        this.f824d = eVar4;
        this.f825e = eVar5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return v4.d.c(this.f821a, uVar.f821a) && v4.d.c(this.f822b, uVar.f822b) && v4.d.c(this.f823c, uVar.f823c) && v4.d.c(this.f824d, uVar.f824d) && v4.d.c(this.f825e, uVar.f825e);
    }

    public final int hashCode() {
        return this.f825e.hashCode() + ((this.f824d.hashCode() + ((this.f823c.hashCode() + ((this.f822b.hashCode() + (this.f821a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.f821a + ", small=" + this.f822b + ", medium=" + this.f823c + ", large=" + this.f824d + ", extraLarge=" + this.f825e + ')';
    }
}
