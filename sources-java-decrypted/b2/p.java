package b2;

/* JADX INFO: loaded from: classes.dex */
public abstract class p implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a2.e f2301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f2302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2303d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f2304e = new g(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2305f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2306g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f2307h = new f(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f f2308i = new f(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2309j = 1;

    public p(a2.e eVar) {
        this.f2301b = eVar;
    }

    public static void b(f fVar, f fVar2, int i9) {
        fVar.f2278l.add(fVar2);
        fVar.f2272f = i9;
        fVar2.f2277k.add(fVar);
    }

    public static f h(a2.d dVar) {
        p pVar;
        p pVar2;
        a2.d dVar2 = dVar.f163f;
        if (dVar2 == null) {
            return null;
        }
        int iE = q.i.e(dVar2.f162e);
        a2.e eVar = dVar2.f161d;
        if (iE == 1) {
            pVar = eVar.f173d;
        } else {
            if (iE != 2) {
                if (iE == 3) {
                    pVar2 = eVar.f173d;
                } else {
                    if (iE != 4) {
                        if (iE != 5) {
                            return null;
                        }
                        return eVar.f175e.f2284k;
                    }
                    pVar2 = eVar.f175e;
                }
                return pVar2.f2308i;
            }
            pVar = eVar.f175e;
        }
        return pVar.f2307h;
    }

    public static f i(a2.d dVar, int i9) {
        a2.d dVar2 = dVar.f163f;
        if (dVar2 == null) {
            return null;
        }
        a2.e eVar = dVar2.f161d;
        p pVar = i9 == 0 ? eVar.f173d : eVar.f175e;
        int iE = q.i.e(dVar2.f162e);
        if (iE == 1 || iE == 2) {
            return pVar.f2307h;
        }
        if (iE == 3 || iE == 4) {
            return pVar.f2308i;
        }
        return null;
    }

    public final void c(f fVar, f fVar2, int i9, g gVar) {
        fVar.f2278l.add(fVar2);
        fVar.f2278l.add(this.f2304e);
        fVar.f2274h = i9;
        fVar.f2275i = gVar;
        fVar2.f2277k.add(fVar);
        gVar.f2277k.add(fVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i9, int i10) {
        int iMax;
        if (i10 == 0) {
            a2.e eVar = this.f2301b;
            int i11 = eVar.f202u;
            iMax = Math.max(eVar.f201t, i9);
            if (i11 > 0) {
                iMax = Math.min(i11, i9);
            }
            if (iMax == i9) {
                return i9;
            }
        } else {
            a2.e eVar2 = this.f2301b;
            int i12 = eVar2.f205x;
            iMax = Math.max(eVar2.f204w, i9);
            if (i12 > 0) {
                iMax = Math.min(i12, i9);
            }
            if (iMax == i9) {
                return i9;
            }
        }
        return iMax;
    }

    public long j() {
        g gVar = this.f2304e;
        if (gVar.f2276j) {
            return gVar.f2273g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Code duplicated, block: B:28:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    public final void l(a2.d dVar, a2.d dVar2, int i9) {
        int iG;
        g gVar;
        float f9;
        float f10;
        f fVarH = h(dVar);
        f fVarH2 = h(dVar2);
        if (fVarH.f2276j && fVarH2.f2276j) {
            int iE = dVar.e() + fVarH.f2273g;
            int iE2 = fVarH2.f2273g - dVar2.e();
            int i10 = iE2 - iE;
            g gVar2 = this.f2304e;
            if (!gVar2.f2276j && this.f2303d == 3) {
                int i11 = this.f2300a;
                if (i11 == 0) {
                    iG = g(i10, i9);
                } else if (i11 == 1) {
                    iG = Math.min(g(gVar2.f2279m, i9), i10);
                } else if (i11 == 2) {
                    a2.e eVar = this.f2301b;
                    a2.e eVar2 = eVar.S;
                    if (eVar2 != null) {
                        g gVar3 = (i9 == 0 ? eVar2.f173d : eVar2.f175e).f2304e;
                        if (gVar3.f2276j) {
                            iG = g((int) ((gVar3.f2273g * (i9 == 0 ? eVar.f203v : eVar.f206y)) + 0.5f), i9);
                        }
                    }
                } else if (i11 == 3) {
                    a2.e eVar3 = this.f2301b;
                    p pVar = eVar3.f173d;
                    if (pVar.f2303d == 3 && pVar.f2300a == 3) {
                        m mVar = eVar3.f175e;
                        if (mVar.f2303d != 3 || mVar.f2300a != 3) {
                            if (i9 == 0) {
                                pVar = eVar3.f175e;
                            }
                            gVar = pVar.f2304e;
                            if (gVar.f2276j) {
                                f9 = eVar3.V;
                                f10 = gVar.f2273g;
                                if (i9 == 1) {
                                    iG = (int) ((f10 / f9) + 0.5f);
                                } else {
                                    iG = (int) ((f9 * f10) + 0.5f);
                                }
                            }
                        }
                    } else {
                        if (i9 == 0) {
                            pVar = eVar3.f175e;
                        }
                        gVar = pVar.f2304e;
                        if (gVar.f2276j) {
                            f9 = eVar3.V;
                            f10 = gVar.f2273g;
                            if (i9 == 1) {
                                iG = (int) ((f10 / f9) + 0.5f);
                            } else {
                                iG = (int) ((f9 * f10) + 0.5f);
                            }
                        }
                    }
                }
                gVar2.d(iG);
            }
            if (gVar2.f2276j) {
                int i12 = gVar2.f2273g;
                f fVar = this.f2308i;
                f fVar2 = this.f2307h;
                if (i12 == i10) {
                    fVar2.d(iE);
                    fVar.d(iE2);
                    return;
                }
                a2.e eVar4 = this.f2301b;
                float f11 = i9 == 0 ? eVar4.f172c0 : eVar4.f174d0;
                if (fVarH == fVarH2) {
                    iE = fVarH.f2273g;
                    iE2 = fVarH2.f2273g;
                    f11 = 0.5f;
                }
                fVar2.d((int) ((((iE2 - iE) - i12) * f11) + iE + 0.5f));
                fVar.d(fVar2.f2273g + gVar2.f2273g);
            }
        }
    }
}
