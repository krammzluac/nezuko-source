package y5;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class g extends AbstractMap implements Serializable {
    public static final Object B = null;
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

    static {
        B = new Object();
    }

    public static g a() {
        g r8 = new g();
        r8.f10862w = v4.d.w(3, 1);
        return r8;
    }

    public final Map b() {
        Object r8 = this.f10858s;
        if ((r8 instanceof Map) == true) goto L5;
        return null;
    L5:
        return (Map) r8;
    }

    public final int c() {
        return (1 << (this.f10862w & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (f() == false) goto L5;
        return;
    L5:
        this.f10862w += 32;
        Map r8 = b();
        if (r8 == null) goto L9;
        this.f10862w = v4.d.w(size(), 3);
        r8.clear();
        this.f10858s = null;
    L8:
        this.f10863x = 0;
        return;
    L9:
        Arrays.fill(i(), 0, this.f10863x, null);
        Arrays.fill(j(), 0, this.f10863x, null);
        Object r9 = this.f10858s;
        Objects.requireNonNull(r9);
        if ((r9 instanceof byte[]) == false) goto L13;
        Arrays.fill((byte[]) r9, (byte) 0);
    L16:
        Arrays.fill(h(), 0, this.f10863x, 0);
        goto L8
    L13:
        if ((r9 instanceof short[]) == false) goto L15;
        Arrays.fill((short[]) r9, 0);
        goto L16
    L15:
        Arrays.fill((int[]) r9, 0);
        goto L16
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object r8) {
        Map r9 = b();
        if (r9 == null) goto L6;
        return r9.containsKey(r8);
    L6:
        if (d(r8) == (-1)) goto L8;
        return true;
    L8:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object r8) {
        Map r9 = b();
        if (r9 != null) goto L5;
        int r10 = 0;
    L8:
        if (r10 >= this.f10863x) goto L14;
        if (i8.d.w(r8, j()[r10]) == true) goto L11;
        r10 = r10 + 1;
        goto L8
    L11:
        return true;
    L14:
        return false;
    L5:
        return r9.containsValue(r8);
    }

    public final int d(Object r8) {
        if (f() == false) goto L5;
        return -1;
    L5:
        int r9 = q4.a.C0(r8);
        int r10 = c();
        Object r11 = this.f10858s;
        Objects.requireNonNull(r11);
        int r12 = q4.a.D0(r9 & r10, r11);
        if (r12 != 0) goto L8;
        return -1;
    L8:
        int r13 = ~r10;
        int r14 = r9 & r13;
    L9:
        int r15 = r12 - 1;
        int r16 = h()[r15];
        if ((r16 & r13) == r14) goto L12;
    L14:
        r12 = r16 & r10;
        if (r12 != 0) goto L9;
        return -1;
    L12:
        if (i8.d.w(r8, i()[r15]) == false) goto L14;
        return r15;
    }

    public final void e(int r11, int r12) {
        Object r8 = this.f10858s;
        Objects.requireNonNull(r8);
        int[] r9 = h();
        Object[] r10 = i();
        Object[] r13 = j();
        int r14 = size();
        int r15 = r14 - 1;
        if (r11 >= r15) goto L11;
        Object r16 = r10[r15];
        r10[r11] = r16;
        r13[r11] = r13[r15];
        r10[r15] = null;
        r13[r15] = null;
        r9[r11] = r9[r15];
        r9[r15] = 0;
        int r17 = q4.a.C0(r16) & r12;
        int r18 = q4.a.D0(r17, r8);
        if (r18 != r14) goto L7;
        q4.a.E0(r17, r11 + 1, r8);
        return;
    L7:
        int r19 = r18 - 1;
        int r20 = r9[r19];
        int r21 = r20 & r12;
        if (r21 == r14) goto L9;
        r18 = r21;
        goto L7
    L9:
        r9[r19] = q4.a.g0(r20, r11 + 1, r12);
        return;
    L11:
        r10[r11] = null;
        r13[r11] = null;
        r9[r11] = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        c r8 = this.z;
        if (r8 != null) goto L6;
        c r9 = new c(this, 0);
        this.z = r9;
        return r9;
    L6:
        return r8;
    }

    public final boolean f() {
        if (this.f10858s != null) goto L5;
        return true;
    L5:
        return false;
    }

    public final Object g(Object r10) {
        boolean r8 = f();
        Object r9 = B;
        if (r8 == false) goto L5;
        return r9;
    L5:
        int r11 = c();
        Object r12 = this.f10858s;
        Objects.requireNonNull(r12);
        int r13 = q4.a.r0(r10, null, r11, r12, h(), i(), null);
        if (r13 != (-1)) goto L8;
        return r9;
    L8:
        Object r14 = j()[r13];
        e(r13, r11);
        this.f10863x--;
        this.f10862w += 32;
        return r14;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object r8) {
        Map r9 = b();
        if (r9 != null) goto L5;
        int r10 = d(r8);
        if (r10 != (-1)) goto L11;
        return null;
    L11:
        return j()[r10];
    L5:
        return r9.get(r8);
    }

    public final int[] h() {
        int[] r8 = this.f10859t;
        Objects.requireNonNull(r8);
        return r8;
    }

    public final Object[] i() {
        Object[] r8 = this.f10860u;
        Objects.requireNonNull(r8);
        return r8;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        if (size() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final Object[] j() {
        Object[] r8 = this.f10861v;
        Objects.requireNonNull(r8);
        return r8;
    }

    public final int k(int r9, int r10, int r11, int r12) {
        Object r8 = q4.a.L(r10);
        int r13 = r10 - 1;
        if (r12 == 0) goto L5;
        q4.a.E0(r11 & r13, r12 + 1, r8);
    L5:
        Object r14 = this.f10858s;
        Objects.requireNonNull(r14);
        int[] r15 = h();
        int r16 = 0;
    L6:
        if (r16 > r9) goto L11;
        int r17 = q4.a.D0(r16, r14);
    L8:
        if (r17 == 0) goto L10;
        int r18 = r17 - 1;
        int r19 = r15[r18];
        int r20 = ((~r9) & r19) | r16;
        int r21 = r20 & r13;
        int r22 = q4.a.D0(r21, r8);
        q4.a.E0(r21, r17, r8);
        r15[r18] = q4.a.g0(r20, r22, r13);
        r17 = r19 & r9;
        goto L8
    L10:
        r16 = r16 + 1;
        goto L6
    L11:
        this.f10858s = r8;
        this.f10862w = q4.a.g0(this.f10862w, 32 - Integer.numberOfLeadingZeros(r13), 31);
        return r13;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        c r8 = this.f10864y;
        if (r8 != null) goto L6;
        c r9 = new c(this, 1);
        this.f10864y = r9;
        return r9;
    L6:
        return r8;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0104 -> B:41:0x00ea). Please report as a decompilation issue!!! */
    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object r21, Object r22) {
        if (f() == true) goto L5;
    L15:
        Map r8 = b();
        if (r8 != null) goto L18;
        int[] r9 = h();
        Object[] r10 = i();
        Object[] r11 = j();
        int r12 = this.f10863x;
        int r13 = r12 + 1;
        int r14 = q4.a.C0(r21);
        int r15 = c();
        int r16 = r14 & r15;
        Object r17 = this.f10858s;
        Objects.requireNonNull(r17);
        int r18 = q4.a.D0(r16, r17);
        if (r18 != 0) goto L28;
        if (r13 <= r15) goto L27;
        if (r15 >= 32) goto L24;
        int r19 = 4;
    L25:
        int r20 = (r15 + 1) * r19;
    L26:
        r15 = k(r15, r20, r14, r12);
    L56:
        int r23 = h().length;
        if (r13 <= r23) goto L61;
        int r24 = Math.min(1073741823, (Math.max(1, r23 >>> 1) + r23) | 1);
        if (r24 == r23) goto L61;
        this.f10859t = Arrays.copyOf(h(), r24);
        this.f10860u = Arrays.copyOf(i(), r24);
        this.f10861v = Arrays.copyOf(j(), r24);
    L61:
        h()[r12] = q4.a.g0(r14, 0, r15);
        i()[r12] = r21;
        j()[r12] = r22;
        this.f10863x = r13;
        this.f10862w += 32;
        return null;
    L24:
        r19 = 2;
        goto L25
    L27:
        Object r25 = this.f10858s;
        Objects.requireNonNull(r25);
        q4.a.E0(r16, r13, r25);
        goto L56
    L28:
        int r110 = ~r15;
        int r26 = r14 & r110;
        int r111 = 0;
    L29:
        int r112 = r18 - 1;
        int r27 = r9[r112];
        if ((r27 & r110) == r26) goto L32;
    L35:
        int r28 = r27 & r15;
        int r113 = r26;
        int r29 = r111 + 1;
        if (r28 == 0) goto L38;
        r111 = r29;
        r18 = r28;
        r26 = r113;
        goto L29
    L38:
        if (r29 < 9) goto L50;
        LinkedHashMap r30 = new LinkedHashMap(c() + 1, 1.0f);
        if (isEmpty() == false) goto L42;
    L41:
        int r114 = -1;
    L43:
        if (r114 < 0) goto L47;
        r30.put(i()[r114], j()[r114]);
        int r31 = r114 + 1;
        if (r31 >= this.f10863x) goto L41;
        r114 = r31;
        goto L43
    L47:
        this.f10858s = r30;
        this.f10859t = null;
        this.f10860u = null;
        this.f10861v = null;
        this.f10862w += 32;
        return r30.put(r21, r22);
    L42:
        r114 = 0;
        goto L43
    L50:
        if (r13 <= r15) goto L55;
        if (r15 >= 32) goto L53;
        int r32 = 4;
    L54:
        r20 = (r15 + 1) * r32;
        goto L26
    L53:
        r32 = 2;
        goto L54
    L55:
        r9[r112] = q4.a.g0(r27, r13, r15);
        goto L56
    L32:
        if (i8.d.w(r21, r10[r112]) == false) goto L35;
        Object r33 = r11[r112];
        r11[r112] = r22;
        return r33;
    L18:
        return r8.put(r21, r22);
    L5:
        if (f() == false) goto L14;
        int r34 = this.f10862w;
        int r35 = Math.max(r34 + 1, 2);
        int r36 = Integer.highestOneBit(r35);
        if (r35 <= ((int) (1.0d * ((double) r36)))) goto L12;
        int r37 = r36 << 1;
        if (r37 <= 0) goto L11;
        r36 = r37;
        goto L12
    L11:
        r36 = 1073741824;
    L12:
        int r38 = Math.max(4, r36);
        this.f10858s = q4.a.L(r38);
        this.f10862w = q4.a.g0(this.f10862w, 32 - Integer.numberOfLeadingZeros(r38 - 1), 31);
        this.f10859t = new int[r34];
        this.f10860u = new Object[r34];
        this.f10861v = new Object[r34];
        goto L15
    L14:
        throw new IllegalStateException("Arrays already allocated");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object r8) {
        Map r9 = b();
        if (r9 != null) goto L5;
        Object r10 = g(r8);
        if (r10 != B) goto L10;
        return null;
    L10:
        return r10;
    L5:
        return r9.remove(r8);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map r8 = b();
        if (r8 == null) goto L6;
        return r8.size();
    L6:
        return this.f10863x;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        f r8 = this.A;
        if (r8 != null) goto L6;
        f r9 = new f(this);
        this.A = r9;
        return r9;
    L6:
        return r8;
    }
}
