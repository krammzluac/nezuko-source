package a3;

import android.os.SystemClock;
import android.view.Choreographer;
import d.g0;
import java.util.ArrayList;
import o.k;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ c f255s;

    public b(c cVar) {
        this.f255s = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0067  */
    /* JADX WARN: Code duplicated, block: B:21:0x006d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0084  */
    /* JADX WARN: Code duplicated, block: B:26:0x008a  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:36:0x0136  */
    /* JADX WARN: Code duplicated, block: B:38:0x0141  */
    /* JADX WARN: Code duplicated, block: B:41:0x015c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0173  */
    /* JADX WARN: Code duplicated, block: B:47:0x0179 A[LOOP:1: B:43:0x016b->B:47:0x0179, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x018d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0193  */
    /* JADX WARN: Code duplicated, block: B:74:0x017c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0185 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x002e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0196 A[SYNTHETIC] */
    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j5) {
        h hVar;
        long j9;
        long j10;
        float f9;
        float f10;
        i iVar;
        int i9;
        boolean z;
        ThreadLocal threadLocal;
        d dVar;
        ArrayList arrayList;
        int iIndexOf;
        int i10;
        ArrayList arrayList2;
        int size;
        float f11;
        g0 g0Var = (g0) this.f255s.f7062a;
        ((d) g0Var.f3661t).f263e = SystemClock.uptimeMillis();
        d dVar2 = (d) g0Var.f3661t;
        long j11 = dVar2.f263e;
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean z8 = false;
        int i11 = 0;
        while (true) {
            ArrayList arrayList3 = dVar2.f260b;
            if (i11 >= arrayList3.size()) {
                if (dVar2.f264f) {
                    for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                        if (arrayList3.get(size2) == null) {
                            arrayList3.remove(size2);
                        }
                    }
                    dVar2.f264f = false;
                }
                if (((d) g0Var.f3661t).f260b.size() > 0) {
                    d dVar3 = (d) g0Var.f3661t;
                    if (dVar3.f262d == null) {
                        dVar3.f262d = new c(dVar3.f261c);
                    }
                    dVar3.f262d.p();
                    return;
                }
                return;
            }
            a aVar = (a) arrayList3.get(i11);
            if (aVar == null) {
                i9 = i11;
            } else {
                k kVar = dVar2.f259a;
                Long l9 = (Long) kVar.getOrDefault(aVar, null);
                if (l9 == null) {
                    hVar = (h) aVar;
                    j9 = hVar.f282i;
                    if (j9 == 0) {
                        hVar.f282i = j11;
                        hVar.a(hVar.f275b);
                        i9 = i11;
                    } else {
                        j10 = j11 - j9;
                        hVar.f282i = j11;
                        if (hVar.f288o) {
                            f11 = hVar.f287n;
                            if (f11 != Float.MAX_VALUE) {
                                hVar.f286m.f297i = f11;
                                hVar.f287n = Float.MAX_VALUE;
                            }
                            hVar.f275b = (float) hVar.f286m.f297i;
                            hVar.f274a = 0.0f;
                            hVar.f288o = z8;
                            i9 = i11;
                        } else {
                            if (hVar.f287n != Float.MAX_VALUE) {
                                i iVar2 = hVar.f286m;
                                double d9 = iVar2.f297i;
                                long j12 = j10 / 2;
                                f fVarA = iVar2.a(hVar.f275b, hVar.f274a, j12);
                                i iVar3 = hVar.f286m;
                                iVar3.f297i = hVar.f287n;
                                hVar.f287n = Float.MAX_VALUE;
                                f fVarA2 = iVar3.a(fVarA.f266a, fVarA.f267b, j12);
                                hVar.f275b = fVarA2.f266a;
                                hVar.f274a = fVarA2.f267b;
                                f9 = 0.0f;
                            } else {
                                f9 = 0.0f;
                                f fVarA3 = hVar.f286m.a(hVar.f275b, hVar.f274a, j10);
                                hVar.f275b = fVarA3.f266a;
                                hVar.f274a = fVarA3.f267b;
                            }
                            float fMax = Math.max(hVar.f275b, hVar.f281h);
                            hVar.f275b = fMax;
                            float fMin = Math.min(fMax, hVar.f280g);
                            hVar.f275b = fMin;
                            f10 = hVar.f274a;
                            iVar = hVar.f286m;
                            iVar.getClass();
                            i9 = i11;
                            if (Math.abs(f10) < iVar.f293e) {
                            }
                            z = false;
                            float fMin2 = Math.min(hVar.f275b, hVar.f280g);
                            hVar.f275b = fMin2;
                            float fMax2 = Math.max(fMin2, hVar.f281h);
                            hVar.f275b = fMax2;
                            hVar.a(fMax2);
                            if (z) {
                                hVar.f279f = false;
                                threadLocal = d.f258g;
                                if (threadLocal.get() == null) {
                                    threadLocal.set(new d());
                                }
                                dVar = (d) threadLocal.get();
                                dVar.f259a.remove(hVar);
                                arrayList = dVar.f260b;
                                iIndexOf = arrayList.indexOf(hVar);
                                if (iIndexOf >= 0) {
                                    arrayList.set(iIndexOf, null);
                                    dVar.f264f = true;
                                }
                                hVar.f282i = 0L;
                                hVar.f276c = false;
                                i10 = 0;
                                while (true) {
                                    arrayList2 = hVar.f284k;
                                    if (i10 < arrayList2.size()) {
                                        for (size = arrayList2.size() - 1; size >= 0; size--) {
                                            if (arrayList2.get(size) == null) {
                                                arrayList2.remove(size);
                                            }
                                        }
                                        break;
                                        break;
                                    }
                                    if (arrayList2.get(i10) == null) {
                                        a2.a.v(arrayList2.get(i10));
                                        throw null;
                                    }
                                    i10++;
                                }
                            } else {
                                continue;
                            }
                        }
                        z = true;
                        float fMin3 = Math.min(hVar.f275b, hVar.f280g);
                        hVar.f275b = fMin3;
                        float fMax3 = Math.max(fMin3, hVar.f281h);
                        hVar.f275b = fMax3;
                        hVar.a(fMax3);
                        if (z) {
                            hVar.f279f = false;
                            threadLocal = d.f258g;
                            if (threadLocal.get() == null) {
                                threadLocal.set(new d());
                            }
                            dVar = (d) threadLocal.get();
                            dVar.f259a.remove(hVar);
                            arrayList = dVar.f260b;
                            iIndexOf = arrayList.indexOf(hVar);
                            if (iIndexOf >= 0) {
                                arrayList.set(iIndexOf, null);
                                dVar.f264f = true;
                            }
                            hVar.f282i = 0L;
                            hVar.f276c = false;
                            i10 = 0;
                            while (true) {
                                arrayList2 = hVar.f284k;
                                if (i10 < arrayList2.size()) {
                                    while (size >= 0) {
                                        if (arrayList2.get(size) == null) {
                                            arrayList2.remove(size);
                                        }
                                    }
                                    break;
                                    break;
                                }
                                if (arrayList2.get(i10) == null) {
                                    a2.a.v(arrayList2.get(i10));
                                    throw null;
                                }
                                i10++;
                            }
                        } else {
                            continue;
                        }
                    }
                } else if (l9.longValue() < jUptimeMillis) {
                    kVar.remove(aVar);
                    hVar = (h) aVar;
                    j9 = hVar.f282i;
                    if (j9 == 0) {
                        hVar.f282i = j11;
                        hVar.a(hVar.f275b);
                        i9 = i11;
                    } else {
                        j10 = j11 - j9;
                        hVar.f282i = j11;
                        if (hVar.f288o) {
                            f11 = hVar.f287n;
                            if (f11 != Float.MAX_VALUE) {
                                hVar.f286m.f297i = f11;
                                hVar.f287n = Float.MAX_VALUE;
                            }
                            hVar.f275b = (float) hVar.f286m.f297i;
                            hVar.f274a = 0.0f;
                            hVar.f288o = z8;
                            i9 = i11;
                        } else {
                            if (hVar.f287n != Float.MAX_VALUE) {
                                i iVar4 = hVar.f286m;
                                double d10 = iVar4.f297i;
                                long j13 = j10 / 2;
                                f fVarA4 = iVar4.a(hVar.f275b, hVar.f274a, j13);
                                i iVar5 = hVar.f286m;
                                iVar5.f297i = hVar.f287n;
                                hVar.f287n = Float.MAX_VALUE;
                                f fVarA5 = iVar5.a(fVarA4.f266a, fVarA4.f267b, j13);
                                hVar.f275b = fVarA5.f266a;
                                hVar.f274a = fVarA5.f267b;
                                f9 = 0.0f;
                            } else {
                                f9 = 0.0f;
                                f fVarA6 = hVar.f286m.a(hVar.f275b, hVar.f274a, j10);
                                hVar.f275b = fVarA6.f266a;
                                hVar.f274a = fVarA6.f267b;
                            }
                            float fMax4 = Math.max(hVar.f275b, hVar.f281h);
                            hVar.f275b = fMax4;
                            float fMin4 = Math.min(fMax4, hVar.f280g);
                            hVar.f275b = fMin4;
                            f10 = hVar.f274a;
                            iVar = hVar.f286m;
                            iVar.getClass();
                            i9 = i11;
                            if (Math.abs(f10) < iVar.f293e || Math.abs(fMin4 - ((float) iVar.f297i)) >= iVar.f292d) {
                                z = false;
                            } else {
                                hVar.f275b = (float) hVar.f286m.f297i;
                                hVar.f274a = f9;
                            }
                            float fMin5 = Math.min(hVar.f275b, hVar.f280g);
                            hVar.f275b = fMin5;
                            float fMax5 = Math.max(fMin5, hVar.f281h);
                            hVar.f275b = fMax5;
                            hVar.a(fMax5);
                            if (z) {
                                hVar.f279f = false;
                                threadLocal = d.f258g;
                                if (threadLocal.get() == null) {
                                    threadLocal.set(new d());
                                }
                                dVar = (d) threadLocal.get();
                                dVar.f259a.remove(hVar);
                                arrayList = dVar.f260b;
                                iIndexOf = arrayList.indexOf(hVar);
                                if (iIndexOf >= 0) {
                                    arrayList.set(iIndexOf, null);
                                    dVar.f264f = true;
                                }
                                hVar.f282i = 0L;
                                hVar.f276c = false;
                                i10 = 0;
                                while (true) {
                                    arrayList2 = hVar.f284k;
                                    if (i10 < arrayList2.size()) {
                                        while (size >= 0) {
                                            if (arrayList2.get(size) == null) {
                                                arrayList2.remove(size);
                                            }
                                        }
                                        break;
                                    }
                                    if (arrayList2.get(i10) == null) {
                                        a2.a.v(arrayList2.get(i10));
                                        throw null;
                                    }
                                    i10++;
                                }
                            } else {
                                continue;
                            }
                        }
                        z = true;
                        float fMin6 = Math.min(hVar.f275b, hVar.f280g);
                        hVar.f275b = fMin6;
                        float fMax6 = Math.max(fMin6, hVar.f281h);
                        hVar.f275b = fMax6;
                        hVar.a(fMax6);
                        if (z) {
                            hVar.f279f = false;
                            threadLocal = d.f258g;
                            if (threadLocal.get() == null) {
                                threadLocal.set(new d());
                            }
                            dVar = (d) threadLocal.get();
                            dVar.f259a.remove(hVar);
                            arrayList = dVar.f260b;
                            iIndexOf = arrayList.indexOf(hVar);
                            if (iIndexOf >= 0) {
                                arrayList.set(iIndexOf, null);
                                dVar.f264f = true;
                            }
                            hVar.f282i = 0L;
                            hVar.f276c = false;
                            i10 = 0;
                            while (true) {
                                arrayList2 = hVar.f284k;
                                if (i10 < arrayList2.size()) {
                                    while (size >= 0) {
                                        if (arrayList2.get(size) == null) {
                                            arrayList2.remove(size);
                                        }
                                    }
                                    break;
                                    break;
                                }
                                if (arrayList2.get(i10) == null) {
                                    a2.a.v(arrayList2.get(i10));
                                    throw null;
                                }
                                i10++;
                            }
                        } else {
                            continue;
                        }
                    }
                } else {
                    i9 = i11;
                }
            }
            i11 = i9 + 1;
            z8 = false;
        }
    }
}
