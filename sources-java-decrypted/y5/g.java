package y5;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class g extends AbstractMap implements Serializable {
    public static final Object B = new Object();
    public transient f A;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public transient Object f10858s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public transient int[] f10859t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public transient Object[] f10860u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public transient Object[] f10861v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public transient int f10862w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public transient int f10863x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public transient c f10864y;
    public transient c z;

    public static g a() {
        g gVar = new g();
        gVar.f10862w = v4.d.w(3, 1);
        return gVar;
    }

    public final Map b() {
        Object obj = this.f10858s;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final int c() {
        return (1 << (this.f10862w & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (f()) {
            return;
        }
        this.f10862w += 32;
        Map mapB = b();
        if (mapB != null) {
            this.f10862w = v4.d.w(size(), 3);
            mapB.clear();
            this.f10858s = null;
        } else {
            Arrays.fill(i(), 0, this.f10863x, (Object) null);
            Arrays.fill(j(), 0, this.f10863x, (Object) null);
            Object obj = this.f10858s;
            Objects.requireNonNull(obj);
            if (obj instanceof byte[]) {
                Arrays.fill((byte[]) obj, (byte) 0);
            } else if (obj instanceof short[]) {
                Arrays.fill((short[]) obj, (short) 0);
            } else {
                Arrays.fill((int[]) obj, 0);
            }
            Arrays.fill(h(), 0, this.f10863x, 0);
        }
        this.f10863x = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapB = b();
        if (mapB != null) {
            return mapB.containsKey(obj);
        }
        return d(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapB = b();
        if (mapB != null) {
            return mapB.containsValue(obj);
        }
        for (int i9 = 0; i9 < this.f10863x; i9++) {
            if (i8.d.w(obj, j()[i9])) {
                return true;
            }
        }
        return false;
    }

    public final int d(Object obj) {
        if (f()) {
            return -1;
        }
        int iC0 = q4.a.C0(obj);
        int iC = c();
        Object obj2 = this.f10858s;
        Objects.requireNonNull(obj2);
        int iD0 = q4.a.D0(iC0 & iC, obj2);
        if (iD0 == 0) {
            return -1;
        }
        int i9 = ~iC;
        int i10 = iC0 & i9;
        do {
            int i11 = iD0 - 1;
            int i12 = h()[i11];
            if ((i12 & i9) == i10 && i8.d.w(obj, i()[i11])) {
                return i11;
            }
            iD0 = i12 & iC;
        } while (iD0 != 0);
        return -1;
    }

    public final void e(int i9, int i10) {
        Object obj = this.f10858s;
        Objects.requireNonNull(obj);
        int[] iArrH = h();
        Object[] objArrI = i();
        Object[] objArrJ = j();
        int size = size();
        int i11 = size - 1;
        if (i9 >= i11) {
            objArrI[i9] = null;
            objArrJ[i9] = null;
            iArrH[i9] = 0;
            return;
        }
        Object obj2 = objArrI[i11];
        objArrI[i9] = obj2;
        objArrJ[i9] = objArrJ[i11];
        objArrI[i11] = null;
        objArrJ[i11] = null;
        iArrH[i9] = iArrH[i11];
        iArrH[i11] = 0;
        int iC0 = q4.a.C0(obj2) & i10;
        int iD0 = q4.a.D0(iC0, obj);
        if (iD0 == size) {
            q4.a.E0(iC0, i9 + 1, obj);
            return;
        }
        while (true) {
            int i12 = iD0 - 1;
            int i13 = iArrH[i12];
            int i14 = i13 & i10;
            if (i14 == size) {
                iArrH[i12] = q4.a.g0(i13, i9 + 1, i10);
                return;
            }
            iD0 = i14;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        c cVar = this.z;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c(this, 0);
        this.z = cVar2;
        return cVar2;
    }

    public final boolean f() {
        return this.f10858s == null;
    }

    public final Object g(Object obj) {
        boolean zF = f();
        Object obj2 = B;
        if (zF) {
            return obj2;
        }
        int iC = c();
        Object obj3 = this.f10858s;
        Objects.requireNonNull(obj3);
        int iR0 = q4.a.r0(obj, null, iC, obj3, h(), i(), null);
        if (iR0 == -1) {
            return obj2;
        }
        Object obj4 = j()[iR0];
        e(iR0, iC);
        this.f10863x--;
        this.f10862w += 32;
        return obj4;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapB = b();
        if (mapB != null) {
            return mapB.get(obj);
        }
        int iD = d(obj);
        if (iD == -1) {
            return null;
        }
        return j()[iD];
    }

    public final int[] h() {
        int[] iArr = this.f10859t;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] i() {
        Object[] objArr = this.f10860u;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final Object[] j() {
        Object[] objArr = this.f10861v;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final int k(int i9, int i10, int i11, int i12) {
        Object objL = q4.a.L(i10);
        int i13 = i10 - 1;
        if (i12 != 0) {
            q4.a.E0(i11 & i13, i12 + 1, objL);
        }
        Object obj = this.f10858s;
        Objects.requireNonNull(obj);
        int[] iArrH = h();
        for (int i14 = 0; i14 <= i9; i14++) {
            int iD0 = q4.a.D0(i14, obj);
            while (iD0 != 0) {
                int i15 = iD0 - 1;
                int i16 = iArrH[i15];
                int i17 = ((~i9) & i16) | i14;
                int i18 = i17 & i13;
                int iD1 = q4.a.D0(i18, objL);
                q4.a.E0(i18, iD0, objL);
                iArrH[i15] = q4.a.g0(i17, iD1, i13);
                iD0 = i16 & i9;
            }
        }
        this.f10858s = objL;
        this.f10862w = q4.a.g0(this.f10862w, 32 - Integer.numberOfLeadingZeros(i13), 31);
        return i13;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        c cVar = this.f10864y;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c(this, 1);
        this.f10864y = cVar2;
        return cVar2;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:46:0x0106 A[LOOP:1: B:43:0x00ef->B:46:0x0106, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00ea A[EDGE_INSN: B:67:0x00ea->B:41:0x00ea BREAK  A[LOOP:1: B:43:0x00ef->B:46:0x0106], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0104 -> B:41:0x00ea). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // java.util.AbstractMap, java.util.Map
    public final java.lang.Object put(java.lang.Object r21, java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y5.g.put(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapB = b();
        if (mapB != null) {
            return mapB.remove(obj);
        }
        Object objG = g(obj);
        if (objG == B) {
            return null;
        }
        return objG;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapB = b();
        return mapB != null ? mapB.size() : this.f10863x;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        f fVar = this.A;
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f(this);
        this.A = fVar2;
        return fVar2;
    }
}
