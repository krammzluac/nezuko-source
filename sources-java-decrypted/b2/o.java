package b2;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f2294f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f2295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f2298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2299e;

    public final void a(ArrayList arrayList) {
        int size = this.f2295a.size();
        if (this.f2299e != -1 && size > 0) {
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                o oVar = (o) arrayList.get(i9);
                if (this.f2299e == oVar.f2296b) {
                    c(this.f2297c, oVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int b(y1.d dVar, int i9) {
        int iN;
        a2.d dVar2;
        ArrayList arrayList = this.f2295a;
        if (arrayList.size() == 0) {
            return 0;
        }
        a2.f fVar = (a2.f) ((a2.e) arrayList.get(0)).S;
        dVar.t();
        fVar.c(dVar, false);
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            ((a2.e) arrayList.get(i10)).c(dVar, false);
        }
        if (i9 == 0 && fVar.f215y0 > 0) {
            s4.h.f(fVar, dVar, arrayList, 0);
        }
        if (i9 == 1 && fVar.f216z0 > 0) {
            s4.h.f(fVar, dVar, arrayList, 1);
        }
        try {
            dVar.p();
        } catch (Exception e9) {
            e9.printStackTrace();
        }
        this.f2298d = new ArrayList();
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            this.f2298d.add(new n(this, (a2.e) arrayList.get(i11), dVar, i9));
        }
        if (i9 == 0) {
            iN = y1.d.n(fVar.H);
            dVar2 = fVar.J;
        } else {
            iN = y1.d.n(fVar.I);
            dVar2 = fVar.K;
        }
        int iN2 = y1.d.n(dVar2);
        dVar.t();
        return iN2 - iN;
    }

    public final void c(int i9, o oVar) {
        for (a2.e eVar : this.f2295a) {
            ArrayList arrayList = oVar.f2295a;
            if (!arrayList.contains(eVar)) {
                arrayList.add(eVar);
            }
            int i10 = oVar.f2296b;
            if (i9 == 0) {
                eVar.f192m0 = i10;
            } else {
                eVar.f194n0 = i10;
            }
        }
        this.f2299e = oVar.f2296b;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        int i9 = this.f2297c;
        if (i9 == 0) {
            str = "Horizontal";
        } else if (i9 == 1) {
            str = "Vertical";
        } else {
            str = i9 == 2 ? "Both" : "Unknown";
        }
        sb.append(str);
        sb.append(" [");
        sb.append(this.f2296b);
        sb.append("] <");
        String string = sb.toString();
        Iterator it = this.f2295a.iterator();
        while (it.hasNext()) {
            string = string + " " + ((a2.e) it.next()).f180g0;
        }
        return a2.a.n(string, " >");
    }
}
