package l;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends f implements Iterator {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c f6139s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public c f6140t;

    @Override // l.f
    public final void a(c cVar) {
        c cVar2;
        c cVar3;
        c cVar4 = null;
        if (this.f6139s == cVar && cVar == this.f6140t) {
            this.f6140t = null;
            this.f6139s = null;
        }
        c cVar5 = this.f6139s;
        if (cVar5 == cVar) {
            switch (((b) this).f6131u) {
                case 0:
                    cVar3 = cVar5.f6135v;
                    break;
                default:
                    cVar3 = cVar5.f6134u;
                    break;
            }
            this.f6139s = cVar3;
        }
        c cVar6 = this.f6140t;
        if (cVar6 == cVar) {
            c cVar7 = this.f6139s;
            if (cVar6 != cVar7 && cVar7 != null) {
                switch (((b) this).f6131u) {
                    case 0:
                        cVar2 = cVar6.f6134u;
                        break;
                    default:
                        cVar2 = cVar6.f6135v;
                        break;
                }
                cVar4 = cVar2;
            }
            this.f6140t = cVar4;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6140t != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        c cVar;
        c cVar2 = this.f6140t;
        c cVar3 = this.f6139s;
        if (cVar2 != cVar3 && cVar3 != null) {
            switch (((b) this).f6131u) {
                case 0:
                    cVar = cVar2.f6134u;
                    break;
                default:
                    cVar = cVar2.f6135v;
                    break;
            }
        } else {
            cVar = null;
        }
        this.f6140t = cVar;
        return cVar2;
    }
}
