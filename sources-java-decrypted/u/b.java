package u;

/* JADX INFO: loaded from: classes.dex */
public final class b implements d, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8841b;

    public b(int i9) {
        this.f8840a = i9;
        if (i9 == 1) {
            this.f8841b = 0;
            return;
        }
        if (i9 == 2) {
            this.f8841b = 0;
        } else if (i9 != 3) {
            this.f8841b = 0;
        } else {
            this.f8841b = 0;
        }
    }

    @Override // u.d, u.f
    public final float a() {
        return this.f8841b;
    }

    @Override // u.f
    public final void b(w1.b bVar, int i9, int[] iArr, int[] iArr2) {
        switch (this.f8840a) {
            case 0:
                v4.d.m(bVar, "<this>");
                v4.d.m(iArr, "sizes");
                v4.d.m(iArr2, "outPositions");
                h.a(i9, iArr, iArr2, false);
                break;
            case 1:
                v4.d.m(bVar, "<this>");
                v4.d.m(iArr, "sizes");
                v4.d.m(iArr2, "outPositions");
                h.c(i9, iArr, iArr2, false);
                break;
            case 2:
                v4.d.m(bVar, "<this>");
                v4.d.m(iArr, "sizes");
                v4.d.m(iArr2, "outPositions");
                h.d(i9, iArr, iArr2, false);
                break;
            default:
                v4.d.m(bVar, "<this>");
                v4.d.m(iArr, "sizes");
                v4.d.m(iArr2, "outPositions");
                h.e(i9, iArr, iArr2, false);
                break;
        }
    }

    @Override // u.d
    public final void c(int i9, w1.b bVar, w1.i iVar, int[] iArr, int[] iArr2) {
        w1.i iVar2 = w1.i.f9613s;
        switch (this.f8840a) {
            case 0:
                v4.d.m(bVar, "<this>");
                v4.d.m(iArr, "sizes");
                v4.d.m(iVar, "layoutDirection");
                v4.d.m(iArr2, "outPositions");
                if (iVar != iVar2) {
                    h.a(i9, iArr, iArr2, true);
                } else {
                    h.a(i9, iArr, iArr2, false);
                }
                break;
            case 1:
                v4.d.m(bVar, "<this>");
                v4.d.m(iArr, "sizes");
                v4.d.m(iVar, "layoutDirection");
                v4.d.m(iArr2, "outPositions");
                if (iVar != iVar2) {
                    h.c(i9, iArr, iArr2, true);
                } else {
                    h.c(i9, iArr, iArr2, false);
                }
                break;
            case 2:
                v4.d.m(bVar, "<this>");
                v4.d.m(iArr, "sizes");
                v4.d.m(iVar, "layoutDirection");
                v4.d.m(iArr2, "outPositions");
                if (iVar != iVar2) {
                    h.d(i9, iArr, iArr2, true);
                } else {
                    h.d(i9, iArr, iArr2, false);
                }
                break;
            default:
                v4.d.m(bVar, "<this>");
                v4.d.m(iArr, "sizes");
                v4.d.m(iVar, "layoutDirection");
                v4.d.m(iArr2, "outPositions");
                if (iVar != iVar2) {
                    h.e(i9, iArr, iArr2, true);
                } else {
                    h.e(i9, iArr, iArr2, false);
                }
                break;
        }
    }

    public final String toString() {
        switch (this.f8840a) {
            case 0:
                return "Arrangement#Center";
            case 1:
                return "Arrangement#SpaceAround";
            case 2:
                return "Arrangement#SpaceBetween";
            default:
                return "Arrangement#SpaceEvenly";
        }
    }
}
