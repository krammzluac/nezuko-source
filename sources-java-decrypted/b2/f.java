package b2;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class f implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f2270d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2272f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2273g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f2267a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2268b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2269c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2271e = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2274h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f2275i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2276j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f2277k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f2278l = new ArrayList();

    public f(p pVar) {
        this.f2270d = pVar;
    }

    @Override // b2.d
    public final void a(d dVar) {
        ArrayList<f> arrayList = this.f2278l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((f) it.next()).f2276j) {
                return;
            }
        }
        this.f2269c = true;
        p pVar = this.f2267a;
        if (pVar != null) {
            pVar.a(this);
        }
        if (this.f2268b) {
            this.f2270d.a(this);
            return;
        }
        f fVar = null;
        int i9 = 0;
        for (f fVar2 : arrayList) {
            if (!(fVar2 instanceof g)) {
                i9++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i9 == 1 && fVar.f2276j) {
            g gVar = this.f2275i;
            if (gVar != null) {
                if (!gVar.f2276j) {
                    return;
                } else {
                    this.f2272f = this.f2274h * gVar.f2273g;
                }
            }
            d(fVar.f2273g + this.f2272f);
        }
        p pVar2 = this.f2267a;
        if (pVar2 != null) {
            pVar2.a(this);
        }
    }

    public final void b(d dVar) {
        this.f2277k.add(dVar);
        if (this.f2276j) {
            dVar.a(dVar);
        }
    }

    public final void c() {
        this.f2278l.clear();
        this.f2277k.clear();
        this.f2276j = false;
        this.f2273g = 0;
        this.f2269c = false;
        this.f2268b = false;
    }

    public void d(int i9) {
        if (this.f2276j) {
            return;
        }
        this.f2276j = true;
        this.f2273g = i9;
        for (d dVar : this.f2277k) {
            dVar.a(dVar);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f2270d.f2301b.f180g0);
        sb.append(":");
        sb.append(a2.a.D(this.f2271e));
        sb.append("(");
        sb.append(this.f2276j ? Integer.valueOf(this.f2273g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f2278l.size());
        sb.append(":d=");
        sb.append(this.f2277k.size());
        sb.append(">");
        return sb.toString();
    }
}
