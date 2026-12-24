package androidx.fragment.app;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j0 implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k0 f1369c;

    public /* synthetic */ j0(k0 k0Var, String str, int i9) {
        this.f1367a = i9;
        this.f1369c = k0Var;
        this.f1368b = str;
    }

    @Override // androidx.fragment.app.h0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        int i9;
        Object next;
        StringBuilder sb;
        int i10;
        int i11 = this.f1367a;
        String str = this.f1368b;
        k0 k0Var = this.f1369c;
        switch (i11) {
            case 0:
                c cVar = (c) k0Var.f1380j.remove(str);
                if (cVar == null) {
                    return false;
                }
                HashMap map = new HashMap();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    a aVar = (a) it.next();
                    if (aVar.f1299t) {
                        Iterator it2 = aVar.f1280a.iterator();
                        while (it2.hasNext()) {
                            r rVar = ((s0) it2.next()).f1474b;
                            if (rVar != null) {
                                map.put(rVar.f1463w, rVar);
                            }
                        }
                    }
                }
                List<String> list = cVar.f1315s;
                HashMap map2 = new HashMap(list.size());
                for (String str2 : list) {
                    r rVar2 = (r) map.get(str2);
                    if (rVar2 != null) {
                        map2.put(rVar2.f1463w, rVar2);
                    } else {
                        q0 q0VarR = k0Var.f1373c.r(str2, null);
                        if (q0VarR != null) {
                            r rVarA = q0VarR.a(k0Var.E(), k0Var.f1390t.A.getClassLoader());
                            map2.put(rVarA.f1463w, rVarA);
                        }
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (b bVar : cVar.f1316t) {
                    bVar.getClass();
                    a aVar2 = new a(k0Var);
                    bVar.a(aVar2);
                    int i12 = 0;
                    while (true) {
                        ArrayList arrayList4 = bVar.f1303t;
                        if (i12 < arrayList4.size()) {
                            String str3 = (String) arrayList4.get(i12);
                            if (str3 != null) {
                                r rVar3 = (r) map2.get(str3);
                                if (rVar3 == null) {
                                    throw new IllegalStateException("Restoring FragmentTransaction " + bVar.f1307x + " failed due to missing saved state for Fragment (" + str3 + ")");
                                }
                                ((s0) aVar2.f1280a.get(i12)).f1474b = rVar3;
                            }
                            i12++;
                        }
                    }
                    arrayList3.add(aVar2);
                }
                Iterator it3 = arrayList3.iterator();
                boolean z = false;
                while (it3.hasNext()) {
                    ((a) it3.next()).a(arrayList, arrayList2);
                    z = true;
                }
                return z;
            default:
                int iA = k0Var.A(-1, true, str);
                if (iA < 0) {
                    return false;
                }
                for (int i13 = iA; i13 < k0Var.f1374d.size(); i13++) {
                    a aVar3 = (a) k0Var.f1374d.get(i13);
                    if (!aVar3.f1295p) {
                        k0Var.b0(new IllegalArgumentException("saveBackStack(\"" + str + "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found " + aVar3 + " that did not use setReorderingAllowed(true)."));
                        throw null;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i14 = iA; i14 < k0Var.f1374d.size(); i14++) {
                    a aVar4 = (a) k0Var.f1374d.get(i14);
                    HashSet hashSet2 = new HashSet();
                    HashSet hashSet3 = new HashSet();
                    for (s0 s0Var : aVar4.f1280a) {
                        r rVar4 = s0Var.f1474b;
                        if (rVar4 != null) {
                            if (!s0Var.f1475c || (i10 = s0Var.f1473a) == 1 || i10 == 2 || i10 == 8) {
                                hashSet.add(rVar4);
                                hashSet2.add(rVar4);
                            }
                            int i15 = s0Var.f1473a;
                            if (i15 == 1 || i15 == 2) {
                                hashSet3.add(rVar4);
                            }
                        }
                    }
                    hashSet2.removeAll(hashSet3);
                    if (!hashSet2.isEmpty()) {
                        StringBuilder sb2 = new StringBuilder("saveBackStack(\"");
                        sb2.append(str);
                        sb2.append("\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment");
                        if (hashSet2.size() == 1) {
                            sb = new StringBuilder(" ");
                            next = hashSet2.iterator().next();
                        } else {
                            sb = new StringBuilder("s ");
                            next = hashSet2;
                        }
                        sb.append(next);
                        sb2.append(sb.toString());
                        sb2.append(" in ");
                        sb2.append(aVar4);
                        sb2.append(" that were previously added to the FragmentManager through a separate FragmentTransaction.");
                        k0Var.b0(new IllegalArgumentException(sb2.toString()));
                        throw null;
                    }
                }
                ArrayDeque arrayDeque = new ArrayDeque(hashSet);
                while (!arrayDeque.isEmpty()) {
                    r rVar5 = (r) arrayDeque.removeFirst();
                    if (rVar5.T) {
                        StringBuilder sb3 = new StringBuilder("saveBackStack(\"");
                        sb3.append(str);
                        sb3.append("\") must not contain retained fragments. Found ");
                        sb3.append(hashSet.contains(rVar5) ? "direct reference to retained " : "retained child ");
                        sb3.append("fragment ");
                        sb3.append(rVar5);
                        k0Var.b0(new IllegalArgumentException(sb3.toString()));
                        throw null;
                    }
                    for (r rVar6 : rVar5.M.f1373c.k()) {
                        if (rVar6 != null) {
                            arrayDeque.addLast(rVar6);
                        }
                    }
                }
                ArrayList arrayList5 = new ArrayList();
                Iterator it4 = hashSet.iterator();
                while (it4.hasNext()) {
                    arrayList5.add(((r) it4.next()).f1463w);
                }
                ArrayList arrayList6 = new ArrayList(k0Var.f1374d.size() - iA);
                for (int i16 = iA; i16 < k0Var.f1374d.size(); i16++) {
                    arrayList6.add(null);
                }
                c cVar2 = new c(arrayList5, arrayList6);
                int i17 = 1;
                int size = k0Var.f1374d.size() - 1;
                while (size >= iA) {
                    a aVar5 = (a) k0Var.f1374d.remove(size);
                    a aVar6 = new a(aVar5);
                    int size2 = aVar6.f1280a.size() - i17;
                    while (size2 >= 0) {
                        s0 s0Var2 = (s0) aVar6.f1280a.get(size2);
                        if (!s0Var2.f1475c) {
                            i9 = -1;
                        } else if (s0Var2.f1473a == 8) {
                            s0Var2.f1475c = false;
                            aVar6.f1280a.remove(size2 - 1);
                            size2--;
                            i9 = -1;
                        } else {
                            int i18 = s0Var2.f1474b.P;
                            s0Var2.f1473a = 2;
                            s0Var2.f1475c = false;
                            for (int i19 = size2 - 1; i19 >= 0; i19--) {
                                s0 s0Var3 = (s0) aVar6.f1280a.get(i19);
                                if (s0Var3.f1475c && s0Var3.f1474b.P == i18) {
                                    aVar6.f1280a.remove(i19);
                                    size2--;
                                }
                            }
                            i9 = -1;
                        }
                        size2 += i9;
                    }
                    arrayList6.set(size - iA, new b(aVar6));
                    aVar5.f1299t = true;
                    arrayList.add(aVar5);
                    arrayList2.add(Boolean.TRUE);
                    size--;
                    i17 = 1;
                }
                k0Var.f1380j.put(str, cVar2);
                return true;
        }
    }
}
