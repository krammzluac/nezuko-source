package r7;

import c7.j;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class h extends j7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8003s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ boolean f8004t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f8005u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(Object obj, boolean z, int i9) {
        super(2);
        this.f8003s = i9;
        this.f8005u = obj;
        this.f8004t = z;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00c9 A[LOOP:0: B:38:0x0093->B:49:0x00c9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x0101 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0103 A[LOOP:2: B:52:0x00cf->B:63:0x0103, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x0106  */
    /* JADX WARN: Code duplicated, block: B:73:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0106 A[SYNTHETIC] */
    public final y6.e a(int i9, CharSequence charSequence) {
        Object next;
        String str;
        y6.e eVar;
        String str2;
        Object next2;
        String str3;
        String str4;
        Object obj;
        int i10 = this.f8003s;
        Object obj2 = this.f8005u;
        switch (i10) {
            case 0:
                v4.d.m(charSequence, "$this$$receiver");
                int iI0 = i.I0(i9, charSequence, this.f8004t, (char[]) obj2);
                if (iI0 < 0) {
                    return null;
                }
                return new y6.e(Integer.valueOf(iI0), 1);
            default:
                v4.d.m(charSequence, "$this$$receiver");
                List list = (List) obj2;
                boolean z = this.f8004t;
                if (z || list.size() != 1) {
                    if (i9 < 0) {
                        i9 = 0;
                    }
                    boolean z8 = charSequence instanceof String;
                    int i11 = new o7.e(i9, charSequence.length(), 1).f6870t;
                    if (z8) {
                        if (i9 > i11) {
                            eVar = null;
                        } else {
                            while (true) {
                                Iterator it = list.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                        str4 = (String) next2;
                                    } else {
                                        next2 = null;
                                    }
                                    str3 = (String) next2;
                                    if (str3 != null) {
                                        eVar = new y6.e(Integer.valueOf(i9), str3);
                                    } else if (i9 != i11) {
                                        i9++;
                                    } else {
                                        eVar = null;
                                    }
                                } while (!i.M0(0, i9, str4.length(), str4, (String) charSequence, z));
                                str3 = (String) next2;
                                if (str3 != null) {
                                    eVar = new y6.e(Integer.valueOf(i9), str3);
                                } else if (i9 != i11) {
                                    i9++;
                                } else {
                                    eVar = null;
                                }
                            }
                        }
                    } else if (i9 > i11) {
                        eVar = null;
                    } else {
                        while (true) {
                            Iterator it2 = list.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    str2 = (String) next;
                                } else {
                                    next = null;
                                }
                                str = (String) next;
                                if (str != null) {
                                    eVar = new y6.e(Integer.valueOf(i9), str);
                                } else if (i9 != i11) {
                                    i9++;
                                } else {
                                    eVar = null;
                                }
                            } while (!i.N0(str2, 0, charSequence, i9, str2.length(), z));
                            str = (String) next;
                            if (str != null) {
                                eVar = new y6.e(Integer.valueOf(i9), str);
                            } else if (i9 != i11) {
                                i9++;
                            } else {
                                eVar = null;
                            }
                        }
                    }
                } else {
                    List list2 = list;
                    if (list2 instanceof List) {
                        List list3 = list2;
                        int size = list3.size();
                        if (size == 0) {
                            throw new NoSuchElementException("List is empty.");
                        }
                        if (size != 1) {
                            throw new IllegalArgumentException("List has more than one element.");
                        }
                        obj = list3.get(0);
                    } else {
                        Iterator it3 = list2.iterator();
                        if (!it3.hasNext()) {
                            throw new NoSuchElementException("Collection is empty.");
                        }
                        Object next3 = it3.next();
                        if (it3.hasNext()) {
                            throw new IllegalArgumentException("Collection has more than one element.");
                        }
                        obj = next3;
                    }
                    String str5 = (String) obj;
                    int iH0 = i.H0(charSequence, str5, i9, false, 4);
                    if (iH0 < 0) {
                        eVar = null;
                    } else {
                        eVar = new y6.e(Integer.valueOf(iH0), str5);
                    }
                }
                if (eVar == null) {
                    return null;
                }
                return new y6.e(eVar.f10885s, Integer.valueOf(((String) eVar.f10886t).length()));
        }
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f8003s) {
            case 0:
                return a(((Number) obj2).intValue(), (CharSequence) obj);
            case 1:
                return a(((Number) obj2).intValue(), (CharSequence) obj);
            default:
                return ((j) obj).H((c7.h) obj2);
        }
    }
}
