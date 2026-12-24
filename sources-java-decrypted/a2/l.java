package a2;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean[] f253a = new boolean[3];

    public static void a(f fVar, y1.d dVar, e eVar) {
        eVar.f193n = -1;
        eVar.f195o = -1;
        int i9 = fVar.f196o0[0];
        int[] iArr = eVar.f196o0;
        if (i9 != 2 && iArr[0] == 4) {
            d dVar2 = eVar.H;
            int i10 = dVar2.f164g;
            int iO = fVar.o();
            d dVar3 = eVar.J;
            int i11 = iO - dVar3.f164g;
            dVar2.f166i = dVar.k(dVar2);
            dVar3.f166i = dVar.k(dVar3);
            dVar.d(dVar2.f166i, i10);
            dVar.d(dVar3.f166i, i11);
            eVar.f193n = 2;
            eVar.X = i10;
            int i12 = i11 - i10;
            eVar.T = i12;
            int i13 = eVar.f168a0;
            if (i12 < i13) {
                eVar.T = i13;
            }
        }
        if (fVar.f196o0[1] == 2 || iArr[1] != 4) {
            return;
        }
        d dVar4 = eVar.I;
        int i14 = dVar4.f164g;
        int iL = fVar.l();
        d dVar5 = eVar.K;
        int i15 = iL - dVar5.f164g;
        dVar4.f166i = dVar.k(dVar4);
        dVar5.f166i = dVar.k(dVar5);
        dVar.d(dVar4.f166i, i14);
        dVar.d(dVar5.f166i, i15);
        if (eVar.Z > 0 || eVar.f178f0 == 8) {
            d dVar6 = eVar.L;
            y1.g gVarK = dVar.k(dVar6);
            dVar6.f166i = gVarK;
            dVar.d(gVarK, eVar.Z + i14);
        }
        eVar.f195o = 2;
        eVar.Y = i14;
        int i16 = i15 - i14;
        eVar.U = i16;
        int i17 = eVar.f170b0;
        if (i16 < i17) {
            eVar.U = i17;
        }
    }

    public static final boolean b(int i9, int i10) {
        return (i9 & i10) == i10;
    }
}
