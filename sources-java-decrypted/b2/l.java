package b2;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f2282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f2283b;

    public static long a(f fVar, long j5) {
        p pVar = fVar.f2270d;
        if (pVar instanceof j) {
            return j5;
        }
        ArrayList arrayList = fVar.f2277k;
        int size = arrayList.size();
        long jMin = j5;
        for (int i9 = 0; i9 < size; i9++) {
            d dVar = (d) arrayList.get(i9);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f2270d != pVar) {
                    jMin = Math.min(jMin, a(fVar2, ((long) fVar2.f2272f) + j5));
                }
            }
        }
        if (fVar != pVar.f2308i) {
            return jMin;
        }
        long j9 = pVar.j();
        f fVar3 = pVar.f2307h;
        long j10 = j5 - j9;
        return Math.min(Math.min(jMin, a(fVar3, j10)), j10 - ((long) fVar3.f2272f));
    }

    public static long b(f fVar, long j5) {
        p pVar = fVar.f2270d;
        if (pVar instanceof j) {
            return j5;
        }
        ArrayList arrayList = fVar.f2277k;
        int size = arrayList.size();
        long jMax = j5;
        for (int i9 = 0; i9 < size; i9++) {
            d dVar = (d) arrayList.get(i9);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f2270d != pVar) {
                    jMax = Math.max(jMax, b(fVar2, ((long) fVar2.f2272f) + j5));
                }
            }
        }
        if (fVar != pVar.f2307h) {
            return jMax;
        }
        long j9 = pVar.j();
        f fVar3 = pVar.f2308i;
        long j10 = j5 + j9;
        return Math.max(Math.max(jMax, b(fVar3, j10)), j10 - ((long) fVar3.f2272f));
    }
}
