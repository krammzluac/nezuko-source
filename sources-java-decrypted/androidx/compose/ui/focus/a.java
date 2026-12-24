package androidx.compose.ui.focus;

import d0.h;
import e1.f;
import g1.c1;
import g1.i0;
import g1.j1;
import i7.c;
import java.util.Arrays;
import n0.n;
import n0.o;
import o7.e;
import p.d0;
import q0.b;
import q0.l;
import q0.p;
import q0.q;
import q0.r;
import r.j0;
import r.x0;
import v4.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final boolean A(q qVar, q qVar2, int i9, c cVar) {
        if (qVar.C != p.f7369t) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.".toString());
        }
        Object[] objArrCopyOf = new q[16];
        n nVar = qVar.f6639s;
        if (!nVar.B) {
            throw new IllegalStateException("Check failed.".toString());
        }
        h hVar = new h();
        hVar.f3807s = new n[16];
        hVar.f3809u = 0;
        n nVar2 = nVar.f6643w;
        if (nVar2 == null) {
            g1.h.b(hVar, nVar);
        } else {
            hVar.b(nVar2);
        }
        int i10 = 0;
        while (hVar.k()) {
            n nVar3 = (n) hVar.m(hVar.f3809u - 1);
            if ((nVar3.f6641u & 1024) == 0) {
                g1.h.b(hVar, nVar3);
            } else {
                while (nVar3 != null) {
                    if ((nVar3.f6640t & 1024) != 0) {
                        if (!(nVar3 instanceof q)) {
                            break;
                        }
                        q qVar3 = (q) nVar3;
                        int i11 = i10 + 1;
                        if (objArrCopyOf.length < i11) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i11, objArrCopyOf.length * 2));
                            d.l(objArrCopyOf, "copyOf(this, newSize)");
                        }
                        objArrCopyOf[i10] = qVar3;
                        i10 = i11;
                        break;
                    }
                    nVar3 = nVar3.f6643w;
                }
            }
        }
        r rVar = r.f7373a;
        d.m(objArrCopyOf, "<this>");
        Arrays.sort(objArrCopyOf, 0, i10, rVar);
        if (b.a(i9, 1)) {
            int i12 = new e(0, i10 - 1, 1).f6870t;
            if (i12 >= 0) {
                boolean z = false;
                int i13 = 0;
                while (true) {
                    if (z) {
                        q qVar4 = (q) objArrCopyOf[i13];
                        if (t(qVar4) && l(qVar4, cVar)) {
                            return true;
                        }
                    }
                    if (d.c(objArrCopyOf[i13], qVar2)) {
                        z = true;
                    }
                    if (i13 == i12) {
                        break;
                    }
                    i13++;
                }
            }
        } else {
            if (!b.a(i9, 2)) {
                throw new IllegalStateException("This function should only be used for 1-D focus search".toString());
            }
            int i14 = new e(0, i10 - 1, 1).f6870t;
            if (i14 >= 0) {
                boolean z8 = false;
                while (true) {
                    if (z8) {
                        q qVar5 = (q) objArrCopyOf[i14];
                        if (t(qVar5) && a(qVar5, cVar)) {
                            return true;
                        }
                    }
                    if (d.c(objArrCopyOf[i14], qVar2)) {
                        z8 = true;
                    }
                    if (i14 == 0) {
                        break;
                    }
                    i14--;
                }
            }
        }
        if (!b.a(i9, 1) && qVar.n().f7354a) {
            n nVarN = g1.h.n(qVar, 1024);
            if (!(nVarN instanceof q)) {
                nVarN = null;
            }
            if (((q) nVarN) != null) {
                return ((Boolean) cVar.invoke(qVar)).booleanValue();
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0031  */
    /* JADX WARN: Code duplicated, block: B:14:0x0043  */
    /* JADX WARN: Code duplicated, block: B:19:0x0053 A[LOOP:1: B:13:0x0041->B:19:0x0053, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:29:0x007a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0095  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00af A[LOOP:2: B:20:0x0056->B:43:0x00af, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0023 A[EDGE_INSN: B:48:0x0023->B:6:0x0023 BREAK  A[LOOP:0: B:8:0x002a->B:51:0x002a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0049 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x004d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x002a A[EDGE_INSN: B:53:0x002a->B:51:0x002a BREAK  A[LOOP:1: B:13:0x0041->B:19:0x0053], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x006f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003e -> B:6:0x0023). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:49:0x0049
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final boolean B(q0.q r6, q0.q r7, int r8, i7.c r9) {
        /*
            d0.h r0 = new d0.h
            r1 = 16
            q0.q[] r2 = new q0.q[r1]
            r0.<init>()
            r0.f3807s = r2
            r2 = 0
            r0.f3809u = r2
            n0.n r6 = r6.f6639s
            boolean r3 = r6.B
            if (r3 == 0) goto Lb4
            d0.h r3 = new d0.h
            n0.n[] r1 = new n0.n[r1]
            r3.<init>()
            r3.f3807s = r1
            r3.f3809u = r2
            n0.n r1 = r6.f6643w
            if (r1 != 0) goto L27
        L23:
            g1.h.b(r3, r6)
            goto L2a
        L27:
            r3.b(r1)
        L2a:
            boolean r6 = r3.k()
            r1 = 1
            if (r6 == 0) goto L56
            int r6 = r3.f3809u
            int r6 = r6 - r1
            java.lang.Object r6 = r3.m(r6)
            n0.n r6 = (n0.n) r6
            int r1 = r6.f6641u
            r1 = r1 & 1024(0x400, float:1.435E-42)
            if (r1 != 0) goto L41
            goto L23
        L41:
            if (r6 == 0) goto L2a
            int r1 = r6.f6640t
            r1 = r1 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L53
            boolean r1 = r6 instanceof q0.q
            if (r1 == 0) goto L2a
            q0.q r6 = (q0.q) r6
            r0.b(r6)
            goto L2a
        L53:
            n0.n r6 = r6.f6643w
            goto L41
        L56:
            boolean r6 = r0.k()
            if (r6 == 0) goto Lb3
            r0.d r6 = j(r7)
            q0.q r6 = g(r0, r6, r8)
            if (r6 != 0) goto L67
            return r2
        L67:
            q0.i r3 = r6.n()
            boolean r3 = r3.f7354a
            if (r3 == 0) goto L7a
            java.lang.Object r6 = r9.invoke(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            return r6
        L7a:
            q0.i r3 = r6.n()
            q0.f r3 = r3.f7363j
            q0.b r4 = new q0.b
            r4.<init>(r8)
            java.lang.Object r3 = r3.invoke(r4)
            r4 = r3
            q0.l r4 = (q0.l) r4
            q0.l r5 = q0.l.f7365b
            boolean r4 = v4.d.c(r4, r5)
            if (r4 != 0) goto L95
            goto L96
        L95:
            r3 = 0
        L96:
            q0.l r3 = (q0.l) r3
            if (r3 == 0) goto La8
            q0.l r6 = q0.l.f7366c
            boolean r6 = v4.d.c(r3, r6)
            if (r6 == 0) goto La3
            goto La7
        La3:
            boolean r2 = r3.a(r9)
        La7:
            return r2
        La8:
            boolean r3 = n(r6, r7, r8, r9)
            if (r3 == 0) goto Laf
            return r1
        Laf:
            r0.l(r6)
            goto L56
        Lb3:
            return r2
        Lb4:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Check failed."
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.a.B(q0.q, q0.q, int, i7.c):boolean");
    }

    public static final Boolean C(q qVar, int i9, d0 d0Var) {
        boolean zH;
        int iOrdinal = qVar.C.ordinal();
        if (iOrdinal == 0) {
            zH = h(qVar, i9, d0Var);
        } else if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return qVar.n().f7354a ? (Boolean) d0Var.invoke(qVar) : Boolean.FALSE;
                }
                throw new androidx.fragment.app.q();
            }
            zH = h(qVar, i9, d0Var);
        } else {
            q qVarO = o(qVar);
            if (qVarO == null) {
                throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
            }
            int iOrdinal2 = qVarO.C.ordinal();
            if (iOrdinal2 != 0) {
                if (iOrdinal2 == 1) {
                    Boolean boolC = C(qVarO, i9, d0Var);
                    if (!d.c(boolC, Boolean.FALSE)) {
                        return boolC;
                    }
                    Object objInvoke = qVarO.n().f7364k.invoke(new b(i9));
                    if (d.c((l) objInvoke, l.f7365b)) {
                        objInvoke = null;
                    }
                    l lVar = (l) objInvoke;
                    if (lVar != null) {
                        if (d.c(lVar, l.f7366c)) {
                            return null;
                        }
                        return Boolean.valueOf(lVar.a(d0Var));
                    }
                    if (qVarO.C != p.f7369t) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    qVarO = f(qVarO);
                    if (qVarO == null) {
                        throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                    }
                } else if (iOrdinal2 != 2) {
                    if (iOrdinal2 != 3) {
                        throw new androidx.fragment.app.q();
                    }
                    throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                }
            }
            zH = n(qVar, qVarO, i9, d0Var);
        }
        return Boolean.valueOf(zH);
    }

    public static final boolean a(q qVar, c cVar) {
        int iOrdinal = qVar.C.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                q qVarO = o(qVar);
                if (qVarO == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                }
                int iOrdinal2 = qVarO.C.ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 != 1) {
                        if (iOrdinal2 != 2) {
                            if (iOrdinal2 != 3) {
                                throw new androidx.fragment.app.q();
                            }
                            throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                        }
                    } else if (!a(qVarO, cVar) && !m(qVar, qVarO, 2, cVar) && (!qVarO.n().f7354a || !((Boolean) cVar.invoke(qVarO)).booleanValue())) {
                        return false;
                    }
                }
                return m(qVar, qVarO, 2, cVar);
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new androidx.fragment.app.q();
                }
                if (!v(qVar, cVar) && (!qVar.n().f7354a || !((Boolean) cVar.invoke(qVar)).booleanValue())) {
                    return false;
                }
            }
            return true;
        }
        return v(qVar, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:34:0x006f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0075  */
    /* JADX WARN: Code duplicated, block: B:37:0x0079  */
    /* JADX WARN: Code duplicated, block: B:39:0x007f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:42:0x008a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0098  */
    /* JADX WARN: Code duplicated, block: B:46:0x009a  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cc  */
    public static final boolean b(r0.d dVar, r0.d dVar2, r0.d dVar3, int i9) {
        float f9;
        float fMax;
        float f10;
        if (!c(i9, dVar3, dVar) && c(i9, dVar2, dVar)) {
            boolean zA = b.a(i9, 3);
            float f11 = dVar3.f7790b;
            float f12 = dVar3.f7792d;
            float f13 = dVar3.f7789a;
            float f14 = dVar3.f7791c;
            float f15 = dVar.f7792d;
            float f16 = dVar.f7790b;
            float f17 = dVar.f7791c;
            float f18 = dVar.f7789a;
            if (zA) {
                if (f18 >= f14) {
                    if (!b.a(i9, 3) && !b.a(i9, 4)) {
                        if (b.a(i9, 3)) {
                            f9 = f18 - dVar2.f7791c;
                        } else if (b.a(i9, 4)) {
                            f9 = dVar2.f7789a - f17;
                        } else if (b.a(i9, 5)) {
                            f9 = f16 - dVar2.f7792d;
                        } else {
                            if (b.a(i9, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f9 = dVar2.f7790b - f15;
                        }
                        fMax = Math.max(0.0f, f9);
                        if (b.a(i9, 3)) {
                            f10 = f18 - f13;
                        } else if (b.a(i9, 4)) {
                            f10 = f14 - f17;
                        } else if (b.a(i9, 5)) {
                            f10 = f16 - f11;
                        } else {
                            if (b.a(i9, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f10 = f12 - f15;
                        }
                        if (fMax < Math.max(1.0f, f10)) {
                        }
                    }
                }
            } else if (b.a(i9, 4)) {
                if (f17 <= f13) {
                    if (!b.a(i9, 3)) {
                        if (b.a(i9, 3)) {
                            f9 = f18 - dVar2.f7791c;
                        } else if (b.a(i9, 4)) {
                            f9 = dVar2.f7789a - f17;
                        } else if (b.a(i9, 5)) {
                            f9 = f16 - dVar2.f7792d;
                        } else {
                            if (b.a(i9, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f9 = dVar2.f7790b - f15;
                        }
                        fMax = Math.max(0.0f, f9);
                        if (b.a(i9, 3)) {
                            f10 = f18 - f13;
                        } else if (b.a(i9, 4)) {
                            f10 = f14 - f17;
                        } else if (b.a(i9, 5)) {
                            f10 = f16 - f11;
                        } else {
                            if (b.a(i9, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f10 = f12 - f15;
                        }
                        if (fMax < Math.max(1.0f, f10)) {
                        }
                    }
                }
            } else if (b.a(i9, 5)) {
                if (f16 >= f12) {
                    if (!b.a(i9, 3)) {
                        if (b.a(i9, 3)) {
                            f9 = f18 - dVar2.f7791c;
                        } else if (b.a(i9, 4)) {
                            f9 = dVar2.f7789a - f17;
                        } else if (b.a(i9, 5)) {
                            f9 = f16 - dVar2.f7792d;
                        } else {
                            if (b.a(i9, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f9 = dVar2.f7790b - f15;
                        }
                        fMax = Math.max(0.0f, f9);
                        if (b.a(i9, 3)) {
                            f10 = f18 - f13;
                        } else if (b.a(i9, 4)) {
                            f10 = f14 - f17;
                        } else if (b.a(i9, 5)) {
                            f10 = f16 - f11;
                        } else {
                            if (b.a(i9, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f10 = f12 - f15;
                        }
                        if (fMax < Math.max(1.0f, f10)) {
                        }
                    }
                }
            } else {
                if (!b.a(i9, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                }
                if (f15 <= f11) {
                    if (!b.a(i9, 3)) {
                        if (b.a(i9, 3)) {
                            f9 = f18 - dVar2.f7791c;
                        } else if (b.a(i9, 4)) {
                            f9 = dVar2.f7789a - f17;
                        } else if (b.a(i9, 5)) {
                            f9 = f16 - dVar2.f7792d;
                        } else {
                            if (b.a(i9, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f9 = dVar2.f7790b - f15;
                        }
                        fMax = Math.max(0.0f, f9);
                        if (b.a(i9, 3)) {
                            f10 = f18 - f13;
                        } else if (b.a(i9, 4)) {
                            f10 = f14 - f17;
                        } else if (b.a(i9, 5)) {
                            f10 = f16 - f11;
                        } else {
                            if (b.a(i9, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                            }
                            f10 = f12 - f15;
                        }
                        if (fMax < Math.max(1.0f, f10)) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final boolean c(int i9, r0.d dVar, r0.d dVar2) {
        if (b.a(i9, 3) || b.a(i9, 4)) {
            if (dVar.f7792d <= dVar2.f7790b || dVar.f7790b >= dVar2.f7792d) {
                return false;
            }
        } else {
            if (!b.a(i9, 5) && !b.a(i9, 6)) {
                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            }
            if (dVar.f7791c <= dVar2.f7789a || dVar.f7789a >= dVar2.f7791c) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x003d  */
    public static final boolean d(q qVar, boolean z, boolean z8) {
        d.m(qVar, "<this>");
        int iOrdinal = qVar.C.ordinal();
        p pVar = p.f7371v;
        if (iOrdinal == 0) {
            qVar.C = pVar;
            if (z8) {
                x(qVar);
            }
        } else if (iOrdinal == 1) {
            q qVarO = o(qVar);
            if (qVarO != null && !d(qVarO, z, z8)) {
                return false;
            }
            qVar.C = pVar;
            if (z8) {
                x(qVar);
            }
        } else {
            if (iOrdinal == 2) {
                if (!z) {
                    return z;
                }
                qVar.C = pVar;
                if (!z8) {
                    return z;
                }
                x(qVar);
                return z;
            }
            if (iOrdinal != 3) {
                throw new androidx.fragment.app.q();
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:12:0x0037  */
    /* JADX WARN: Code duplicated, block: B:14:0x003a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    /* JADX WARN: Code duplicated, block: B:44:0x001a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0096 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0035 -> B:6:0x001a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0038 -> B:6:0x001a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final void e(g1.n r6, d0.h r7) {
        /*
            n0.n r6 = (n0.n) r6
            n0.n r6 = r6.f6639s
            boolean r0 = r6.B
            if (r0 == 0) goto L9a
            d0.h r0 = new d0.h
            r1 = 16
            n0.n[] r1 = new n0.n[r1]
            r0.<init>()
            r0.f3807s = r1
            r1 = 0
            r0.f3809u = r1
            n0.n r2 = r6.f6643w
            if (r2 != 0) goto L1e
        L1a:
            g1.h.b(r0, r6)
            goto L21
        L1e:
            r0.b(r2)
        L21:
            boolean r6 = r0.k()
            if (r6 == 0) goto L99
            int r6 = r0.f3809u
            int r6 = r6 + (-1)
            java.lang.Object r6 = r0.m(r6)
            n0.n r6 = (n0.n) r6
            int r2 = r6.f6641u
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L1a
            r2 = r6
        L38:
            if (r2 == 0) goto L1a
            int r3 = r2.f6640t
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L96
            boolean r3 = r2 instanceof q0.q
            if (r3 == 0) goto L96
            r3 = r2
            q0.q r3 = (q0.q) r3
            boolean r4 = r3.B
            if (r4 != 0) goto L4c
            goto L21
        L4c:
            q0.i r4 = r3.n()
            boolean r4 = r4.f7354a
            if (r4 == 0) goto L58
            r7.b(r3)
            goto L21
        L58:
            q0.i r3 = r3.n()
            q0.f r3 = r3.f7363j
            q0.b r4 = new q0.b
            r5 = 7
            r4.<init>(r5)
            java.lang.Object r3 = r3.invoke(r4)
            r4 = r3
            q0.l r4 = (q0.l) r4
            q0.l r5 = q0.l.f7365b
            boolean r4 = v4.d.c(r4, r5)
            if (r4 != 0) goto L74
            goto L75
        L74:
            r3 = 0
        L75:
            q0.l r3 = (q0.l) r3
            if (r3 == 0) goto L96
            q0.l r6 = q0.l.f7366c
            boolean r6 = v4.d.c(r3, r6)
            if (r6 != 0) goto L21
            d0.h r6 = r3.f7367a
            int r2 = r6.f3809u
            if (r2 <= 0) goto L21
            java.lang.Object[] r6 = r6.f3807s
            r3 = 0
        L8a:
            r4 = r6[r3]
            q0.m r4 = (q0.m) r4
            e(r4, r7)
            int r3 = r3 + 1
            if (r3 < r2) goto L8a
            goto L21
        L96:
            n0.n r2 = r2.f6643w
            goto L38
        L99:
            return
        L9a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Check failed."
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.a.e(g1.n, d0.h):void");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0043  */
    /* JADX WARN: Code duplicated, block: B:38:0x0036 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0050 -> B:17:0x0036). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final q0.q f(q0.q r4) {
        /*
            java.lang.String r0 = "<this>"
            v4.d.m(r4, r0)
            q0.p r0 = r4.C
            int r0 = r0.ordinal()
            if (r0 == 0) goto L78
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L1e
            r2 = 2
            if (r0 == r2) goto L78
            r4 = 3
            if (r0 != r4) goto L18
            return r1
        L18:
            androidx.fragment.app.q r4 = new androidx.fragment.app.q
            r4.<init>()
            throw r4
        L1e:
            n0.n r4 = r4.f6639s
            boolean r0 = r4.B
            if (r0 == 0) goto L6c
            d0.h r0 = new d0.h
            r3 = 16
            n0.n[] r3 = new n0.n[r3]
            r0.<init>()
            r0.f3807s = r3
            r3 = 0
            r0.f3809u = r3
            n0.n r3 = r4.f6643w
            if (r3 != 0) goto L3a
        L36:
            g1.h.b(r0, r4)
            goto L3d
        L3a:
            r0.b(r3)
        L3d:
            boolean r4 = r0.k()
            if (r4 == 0) goto L6b
            int r4 = r0.f3809u
            int r4 = r4 - r2
            java.lang.Object r4 = r0.m(r4)
            n0.n r4 = (n0.n) r4
            int r3 = r4.f6641u
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 != 0) goto L53
            goto L36
        L53:
            if (r4 == 0) goto L3d
            int r3 = r4.f6640t
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L68
            boolean r3 = r4 instanceof q0.q
            if (r3 == 0) goto L3d
            q0.q r4 = (q0.q) r4
            q0.q r4 = f(r4)
            if (r4 == 0) goto L3d
            return r4
        L68:
            n0.n r4 = r4.f6643w
            goto L53
        L6b:
            return r1
        L6c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
        L78:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.a.f(q0.q):q0.q");
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    /* JADX WARN: Code duplicated, block: B:21:0x0056  */
    public static final q g(h hVar, r0.d dVar, int i9) {
        float fB;
        r0.d dVarE;
        float fC;
        int i10;
        q qVar;
        Object[] objArr;
        int i11;
        q qVar2;
        r0.d dVarJ;
        if (!b.a(i9, 3)) {
            if (b.a(i9, 4)) {
                fC = -(dVar.c() + 1);
            } else {
                if (b.a(i9, 5)) {
                    fB = dVar.b() + 1;
                } else {
                    if (!b.a(i9, 6)) {
                        throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                    }
                    fB = -(dVar.b() + 1);
                }
                dVarE = dVar.e(0.0f, fB);
            }
            i10 = hVar.f3809u;
            qVar = null;
            if (i10 > 0) {
                objArr = hVar.f3807s;
                i11 = 0;
                do {
                    qVar2 = (q) objArr[i11];
                    if (t(qVar2)) {
                        dVarJ = j(qVar2);
                        if (r(i9, dVarJ, dVar) && (!r(i9, dVarE, dVar) || b(dVar, dVarJ, dVarE, i9) || (!b(dVar, dVarE, dVarJ, i9) && s(i9, dVar, dVarJ) < s(i9, dVar, dVarE)))) {
                            qVar = qVar2;
                            dVarE = dVarJ;
                        }
                    }
                    i11++;
                } while (i11 < i10);
            }
            return qVar;
        }
        fC = dVar.c() + 1;
        dVarE = dVar.e(fC, 0.0f);
        i10 = hVar.f3809u;
        qVar = null;
        if (i10 > 0) {
            objArr = hVar.f3807s;
            i11 = 0;
            do {
                qVar2 = (q) objArr[i11];
                if (t(qVar2)) {
                    dVarJ = j(qVar2);
                    if (r(i9, dVarJ, dVar)) {
                        qVar = qVar2;
                        dVarE = dVarJ;
                    }
                }
                i11++;
            } while (i11 < i10);
        }
        return qVar;
    }

    public static final boolean h(q qVar, int i9, c cVar) {
        r0.d dVar;
        d.m(qVar, "$this$findChildCorrespondingToFocusEnter");
        Object objInvoke = qVar.n().f7363j.invoke(new b(i9));
        if (d.c((l) objInvoke, l.f7365b)) {
            objInvoke = null;
        }
        l lVar = (l) objInvoke;
        if (lVar != null) {
            if (d.c(lVar, l.f7366c)) {
                return false;
            }
            return lVar.a(cVar);
        }
        h hVar = new h();
        hVar.f3807s = new q[16];
        hVar.f3809u = 0;
        e(qVar, hVar);
        if (hVar.f3809u <= 1) {
            q qVar2 = (q) (hVar.j() ? null : hVar.f3807s[0]);
            if (qVar2 != null) {
                return ((Boolean) cVar.invoke(qVar2)).booleanValue();
            }
            return false;
        }
        if (b.a(i9, 7)) {
            i9 = 4;
        }
        if (b.a(i9, 4) || b.a(i9, 6)) {
            r0.d dVarJ = j(qVar);
            float f9 = dVarJ.f7790b;
            float f10 = dVarJ.f7789a;
            dVar = new r0.d(f10, f9, f10, f9);
        } else {
            if (!b.a(i9, 3) && !b.a(i9, 5)) {
                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            }
            r0.d dVarJ2 = j(qVar);
            float f11 = dVarJ2.f7792d;
            float f12 = dVarJ2.f7791c;
            dVar = new r0.d(f12, f11, f12, f11);
        }
        q qVarG = g(hVar, dVar, i9);
        if (qVarG != null) {
            return ((Boolean) cVar.invoke(qVarG)).booleanValue();
        }
        return false;
    }

    public static final o i(o oVar, c cVar) {
        d.m(oVar, "<this>");
        return oVar.c(new FocusPropertiesElement(cVar));
    }

    public static final r0.d j(q qVar) {
        r0.d dVarW;
        d.m(qVar, "<this>");
        c1 c1Var = qVar.f6645y;
        return (c1Var == null || (dVarW = ((c1) androidx.compose.ui.layout.a.e(c1Var)).w(c1Var, false)) == null) ? r0.d.f7788e : dVarW;
    }

    public static final o k(o oVar, l lVar) {
        d.m(oVar, "<this>");
        d.m(lVar, "focusRequester");
        return oVar.c(new FocusRequesterElement(lVar));
    }

    public static final boolean l(q qVar, c cVar) {
        int iOrdinal = qVar.C.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                q qVarO = o(qVar);
                if (qVarO != null) {
                    return l(qVarO, cVar) || m(qVar, qVarO, 1, cVar);
                }
                throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new androidx.fragment.app.q();
                }
                if (qVar.n().f7354a) {
                    return ((Boolean) cVar.invoke(qVar)).booleanValue();
                }
            }
        }
        return w(qVar, cVar);
    }

    public static final boolean m(q qVar, q qVar2, int i9, c cVar) {
        if (A(qVar, qVar2, i9, cVar)) {
            return true;
        }
        a2.a.v(qVar.g(f.f4099a));
        return false;
    }

    public static final boolean n(q qVar, q qVar2, int i9, c cVar) {
        if (B(qVar, qVar2, i9, cVar)) {
            return true;
        }
        a2.a.v(qVar.g(f.f4099a));
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0021 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x003c -> B:8:0x0021). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final q0.q o(q0.q r4) {
        /*
            java.lang.String r0 = "<this>"
            v4.d.m(r4, r0)
            n0.n r4 = r4.f6639s
            boolean r0 = r4.B
            r1 = 0
            if (r0 != 0) goto Ld
            return r1
        Ld:
            if (r0 == 0) goto L60
            d0.h r0 = new d0.h
            r2 = 16
            n0.n[] r2 = new n0.n[r2]
            r0.<init>()
            r0.f3807s = r2
            r2 = 0
            r0.f3809u = r2
            n0.n r2 = r4.f6643w
            if (r2 != 0) goto L25
        L21:
            g1.h.b(r0, r4)
            goto L28
        L25:
            r0.b(r2)
        L28:
            boolean r4 = r0.k()
            if (r4 == 0) goto L5f
            int r4 = r0.f3809u
            r2 = 1
            int r4 = r4 - r2
            java.lang.Object r4 = r0.m(r4)
            n0.n r4 = (n0.n) r4
            int r3 = r4.f6641u
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 != 0) goto L3f
            goto L21
        L3f:
            if (r4 == 0) goto L28
            int r3 = r4.f6640t
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L5c
            boolean r3 = r4 instanceof q0.q
            if (r3 == 0) goto L28
            q0.q r4 = (q0.q) r4
            q0.p r3 = r4.C
            int r3 = r3.ordinal()
            if (r3 == 0) goto L5b
            if (r3 == r2) goto L5b
            r2 = 2
            if (r3 == r2) goto L5b
            goto L28
        L5b:
            return r4
        L5c:
            n0.n r4 = r4.f6643w
            goto L3f
        L5f:
            return r1
        L60:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.a.o(q0.q):q0.q");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002c  */
    /* JADX WARN: Code duplicated, block: B:31:0x001f A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003a -> B:6:0x001f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final q0.p p(q0.c r3) {
        /*
            java.lang.String r0 = "<this>"
            v4.d.m(r3, r0)
            n0.n r3 = (n0.n) r3
            n0.n r3 = r3.f6639s
            boolean r0 = r3.B
            if (r0 == 0) goto L60
            d0.h r0 = new d0.h
            r1 = 16
            n0.n[] r1 = new n0.n[r1]
            r0.<init>()
            r0.f3807s = r1
            r1 = 0
            r0.f3809u = r1
            n0.n r1 = r3.f6643w
            if (r1 != 0) goto L23
        L1f:
            g1.h.b(r0, r3)
            goto L26
        L23:
            r0.b(r1)
        L26:
            boolean r3 = r0.k()
            if (r3 == 0) goto L5d
            int r3 = r0.f3809u
            r1 = 1
            int r3 = r3 - r1
            java.lang.Object r3 = r0.m(r3)
            n0.n r3 = (n0.n) r3
            int r2 = r3.f6641u
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 != 0) goto L3d
            goto L1f
        L3d:
            if (r3 == 0) goto L26
            int r2 = r3.f6640t
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L5a
            boolean r2 = r3 instanceof q0.q
            if (r2 == 0) goto L26
            q0.q r3 = (q0.q) r3
            q0.p r3 = r3.C
            int r2 = r3.ordinal()
            if (r2 == 0) goto L59
            if (r2 == r1) goto L59
            r1 = 2
            if (r2 == r1) goto L59
            goto L26
        L59:
            return r3
        L5a:
            n0.n r3 = r3.f6643w
            goto L3d
        L5d:
            q0.p r3 = q0.p.f7371v
            return r3
        L60:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.a.p(q0.c):q0.p");
    }

    public static final void q(q qVar) {
        g1.h.o(qVar, new j0(6, qVar));
        int iOrdinal = qVar.C.ordinal();
        if (iOrdinal == 1 || iOrdinal == 3) {
            qVar.C = p.f7368s;
        }
    }

    public static final boolean r(int i9, r0.d dVar, r0.d dVar2) {
        boolean zA = b.a(i9, 3);
        float f9 = dVar.f7789a;
        float f10 = dVar.f7791c;
        float f11 = dVar2.f7789a;
        float f12 = dVar2.f7791c;
        if (zA) {
            if ((f12 <= f10 && f11 < f10) || f11 <= f9) {
                return false;
            }
        } else if (!b.a(i9, 4)) {
            boolean zA2 = b.a(i9, 5);
            float f13 = dVar.f7790b;
            float f14 = dVar.f7792d;
            float f15 = dVar2.f7790b;
            float f16 = dVar2.f7792d;
            if (zA2) {
                if ((f16 <= f14 && f15 < f14) || f15 <= f13) {
                    return false;
                }
            } else {
                if (!b.a(i9, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                }
                if ((f15 >= f13 && f16 > f13) || f16 >= f14) {
                    return false;
                }
            }
        } else if ((f11 >= f9 && f12 > f9) || f12 >= f10) {
            return false;
        }
        return true;
    }

    public static final long s(int i9, r0.d dVar, r0.d dVar2) {
        float f9;
        float f10;
        float fB;
        boolean zA = b.a(i9, 3);
        float f11 = dVar.f7790b;
        float f12 = dVar.f7789a;
        float f13 = dVar2.f7790b;
        float f14 = dVar2.f7789a;
        if (zA) {
            f9 = f12 - dVar2.f7791c;
        } else if (b.a(i9, 4)) {
            f9 = f14 - dVar.f7791c;
        } else if (b.a(i9, 5)) {
            f9 = f11 - dVar2.f7792d;
        } else {
            if (!b.a(i9, 6)) {
                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            }
            f9 = f13 - dVar.f7792d;
        }
        long jAbs = (long) Math.abs(Math.max(0.0f, f9));
        if (b.a(i9, 3) || b.a(i9, 4)) {
            float fB2 = dVar.b();
            float f15 = 2;
            f10 = (fB2 / f15) + f11;
            fB = (dVar2.b() / f15) + f13;
        } else {
            if (!b.a(i9, 5) && !b.a(i9, 6)) {
                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            }
            float fC = dVar.c();
            float f16 = 2;
            f10 = (fC / f16) + f12;
            fB = (dVar2.c() / f16) + f14;
        }
        long jAbs2 = (long) Math.abs(f10 - fB);
        return (jAbs2 * jAbs2) + (((long) 13) * jAbs * jAbs);
    }

    public static final boolean t(q qVar) {
        i0 i0Var;
        d.m(qVar, "<this>");
        c1 c1Var = qVar.f6645y;
        return (c1Var == null || (i0Var = c1Var.f4491y) == null || !i0Var.K || c1Var == null || i0Var == null || !i0Var.u()) ? false : true;
    }

    public static final o u(o oVar, x0 x0Var) {
        d.m(oVar, "<this>");
        return oVar.c(new FocusChangedElement(x0Var));
    }

    public static final boolean v(q qVar, c cVar) {
        Object[] objArrCopyOf = new q[16];
        n nVar = qVar.f6639s;
        if (!nVar.B) {
            throw new IllegalStateException("Check failed.".toString());
        }
        h hVar = new h();
        hVar.f3807s = new n[16];
        hVar.f3809u = 0;
        n nVar2 = nVar.f6643w;
        if (nVar2 == null) {
            g1.h.b(hVar, nVar);
        } else {
            hVar.b(nVar2);
        }
        int i9 = 0;
        while (hVar.k()) {
            n nVar3 = (n) hVar.m(hVar.f3809u - 1);
            if ((nVar3.f6641u & 1024) == 0) {
                g1.h.b(hVar, nVar3);
            } else {
                while (nVar3 != null) {
                    if ((nVar3.f6640t & 1024) != 0) {
                        if (!(nVar3 instanceof q)) {
                            break;
                        }
                        q qVar2 = (q) nVar3;
                        int i10 = i9 + 1;
                        if (objArrCopyOf.length < i10) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i10, objArrCopyOf.length * 2));
                            d.l(objArrCopyOf, "copyOf(this, newSize)");
                        }
                        objArrCopyOf[i9] = qVar2;
                        i9 = i10;
                        break;
                    }
                    nVar3 = nVar3.f6643w;
                }
            }
        }
        r rVar = r.f7373a;
        d.m(objArrCopyOf, "<this>");
        Arrays.sort(objArrCopyOf, 0, i9, rVar);
        if (i9 > 0) {
            int i11 = i9 - 1;
            do {
                q qVar3 = (q) objArrCopyOf[i11];
                if (t(qVar3) && a(qVar3, cVar)) {
                    return true;
                }
                i11--;
            } while (i11 >= 0);
        }
        return false;
    }

    public static final boolean w(q qVar, c cVar) {
        Object[] objArrCopyOf = new q[16];
        n nVar = qVar.f6639s;
        if (!nVar.B) {
            throw new IllegalStateException("Check failed.".toString());
        }
        h hVar = new h();
        hVar.f3807s = new n[16];
        hVar.f3809u = 0;
        n nVar2 = nVar.f6643w;
        if (nVar2 == null) {
            g1.h.b(hVar, nVar);
        } else {
            hVar.b(nVar2);
        }
        int i9 = 0;
        while (hVar.k()) {
            n nVar3 = (n) hVar.m(hVar.f3809u - 1);
            if ((nVar3.f6641u & 1024) == 0) {
                g1.h.b(hVar, nVar3);
            } else {
                while (nVar3 != null) {
                    if ((nVar3.f6640t & 1024) != 0) {
                        if (!(nVar3 instanceof q)) {
                            break;
                        }
                        q qVar2 = (q) nVar3;
                        int i10 = i9 + 1;
                        if (objArrCopyOf.length < i10) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i10, objArrCopyOf.length * 2));
                            d.l(objArrCopyOf, "copyOf(this, newSize)");
                        }
                        objArrCopyOf[i9] = qVar2;
                        i9 = i10;
                        break;
                    }
                    nVar3 = nVar3.f6643w;
                }
            }
        }
        r rVar = r.f7373a;
        d.m(objArrCopyOf, "<this>");
        Arrays.sort(objArrCopyOf, 0, i9, rVar);
        if (i9 <= 0) {
            return false;
        }
        int i11 = 0;
        do {
            q qVar3 = (q) objArrCopyOf[i11];
            if (t(qVar3) && l(qVar3, cVar)) {
                return true;
            }
            i11++;
        } while (i11 < i9);
        return false;
    }

    public static final void x(q qVar) {
        g1.x0 x0Var;
        d.m(qVar, "<this>");
        n nVar = qVar.f6639s;
        if (!nVar.B) {
            throw new IllegalStateException("Check failed.".toString());
        }
        n nVar2 = nVar.f6642v;
        i0 i0VarQ = g1.h.q(qVar);
        while (i0VarQ != null) {
            if ((i0VarQ.P.f4611e.f6641u & 5120) != 0) {
                while (nVar2 != null) {
                    int i9 = nVar2.f6640t;
                    if ((i9 & 5120) != 0) {
                        if ((i9 & 1024) != 0) {
                            return;
                        }
                        if (!(nVar2 instanceof q0.c)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        q0.c cVar = (q0.c) nVar2;
                        cVar.c(p(cVar));
                    }
                    nVar2 = nVar2.f6642v;
                }
            }
            i0VarQ = i0VarQ.k();
            nVar2 = (i0VarQ == null || (x0Var = i0VarQ.P) == null) ? null : x0Var.f4610d;
        }
    }

    public static final boolean y(q qVar) {
        i0 i0Var;
        j1 j1Var;
        d.m(qVar, "<this>");
        if (!qVar.f6639s.B) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!qVar.n().f7354a) {
            return h(qVar, 7, q0.f.f7348x);
        }
        int iOrdinal = qVar.C.ordinal();
        boolean z = true;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                q qVarO = o(qVar);
                if (qVarO == null || d(qVarO, false, true)) {
                    q(qVar);
                } else {
                    z = false;
                }
                if (z) {
                    x(qVar);
                }
                return z;
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new androidx.fragment.app.q();
                }
                n nVarN = g1.h.n(qVar, 1024);
                if (!(nVarN instanceof q)) {
                    nVarN = null;
                }
                q qVar2 = (q) nVarN;
                if (qVar2 != null) {
                    return z(qVar2, qVar);
                }
                c1 c1Var = qVar.f6645y;
                if (c1Var == null || (i0Var = c1Var.f4491y) == null || (j1Var = i0Var.z) == null) {
                    throw new IllegalStateException("Owner not initialized.".toString());
                }
                if (j1Var.requestFocus()) {
                    q(qVar);
                } else {
                    z = false;
                }
                if (z) {
                    x(qVar);
                }
                return z;
            }
        }
        x(qVar);
        return true;
    }

    public static final boolean z(q qVar, q qVar2) {
        i0 i0Var;
        j1 j1Var;
        n nVarN = g1.h.n(qVar2, 1024);
        if (!(nVarN instanceof q)) {
            nVarN = null;
        }
        if (!d.c((q) nVarN, qVar)) {
            throw new IllegalStateException("Non child node cannot request focus.".toString());
        }
        int iOrdinal = qVar.C.ordinal();
        p pVar = p.f7369t;
        boolean z = true;
        if (iOrdinal == 0) {
            q(qVar2);
            qVar.C = pVar;
            x(qVar2);
            x(qVar);
            return true;
        }
        if (iOrdinal == 1) {
            if (o(qVar) == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            q qVarO = o(qVar);
            if (qVarO == null || d(qVarO, false, true)) {
                q(qVar2);
            } else {
                z = false;
            }
            if (!z) {
                return z;
            }
            x(qVar2);
            return z;
        }
        if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                throw new androidx.fragment.app.q();
            }
            n nVarN2 = g1.h.n(qVar, 1024);
            q qVar3 = (q) (nVarN2 instanceof q ? nVarN2 : null);
            if (qVar3 == null) {
                c1 c1Var = qVar.f6645y;
                if (c1Var == null || (i0Var = c1Var.f4491y) == null || (j1Var = i0Var.z) == null) {
                    throw new IllegalStateException("Owner not initialized.".toString());
                }
                if (j1Var.requestFocus()) {
                    qVar.C = p.f7368s;
                    x(qVar);
                    return z(qVar, qVar2);
                }
            }
            if (qVar3 != null && z(qVar3, qVar)) {
                boolean z8 = z(qVar, qVar2);
                if (qVar.C == pVar) {
                    return z8;
                }
                throw new IllegalStateException("Check failed.".toString());
            }
        }
        return false;
    }
}
