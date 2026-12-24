/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  i8.d
 *  q4.a
 *  v4.d
 *  y5.c
 *  y5.f
 */
package y5;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import q4.a;
import v4.d;
import y5.c;
import y5.f;

public final class g
extends AbstractMap
implements Serializable {
    public static final Object B = new Object();
    public transient f A;
    public transient Object s;
    public transient int[] t;
    public transient Object[] u;
    public transient Object[] v;
    public transient int w;
    public transient int x;
    public transient c y;
    public transient c z;

    public static g a() {
        AbstractMap abstractMap = new AbstractMap();
        ((g)abstractMap).w = d.w((int)3, (int)1);
        return abstractMap;
    }

    public final Map b() {
        Object object = this.s;
        if (object instanceof Map) {
            return (Map)object;
        }
        return null;
    }

    public final int c() {
        return (1 << (this.w & 0x1F)) - 1;
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public final void clear() {
        if (this.f()) {
            return;
        }
        this.w += 32;
        Object object = this.b();
        if (object != null) {
            this.w = d.w((int)this.size(), (int)3);
            object.clear();
            this.s = null;
        } else {
            Arrays.fill(this.i(), 0, this.x, null);
            Arrays.fill(this.j(), 0, this.x, null);
            object = this.s;
            Objects.requireNonNull(object);
            if (object instanceof byte[]) {
                Arrays.fill((byte[])object, (byte)0);
            } else if (object instanceof short[]) {
                Arrays.fill((short[])object, (short)0);
            } else {
                Arrays.fill((int[])object, 0);
            }
            Arrays.fill(this.h(), 0, this.x, 0);
        }
        this.x = 0;
    }

    @Override
    public final boolean containsKey(Object object) {
        Map map = this.b();
        boolean bl = map != null ? map.containsKey(object) : this.d(object) != -1;
        return bl;
    }

    @Override
    public final boolean containsValue(Object object) {
        Map map = this.b();
        if (map != null) {
            return map.containsValue(object);
        }
        for (int i = 0; i < this.x; ++i) {
            if (!i8.d.w((Object)object, (Object)this.j()[i])) continue;
            return true;
        }
        return false;
    }

    public final int d(Object object) {
        int n;
        if (this.f()) {
            return -1;
        }
        int n2 = a.C0((Object)object);
        int n3 = this.c();
        Object object2 = this.s;
        Objects.requireNonNull(object2);
        int n4 = a.D0((int)(n2 & n3), (Object)object2);
        if (n4 == 0) {
            return -1;
        }
        int n5 = ~n3;
        do {
            if (((n = this.h()[--n4]) & n5) == (n2 & n5) && i8.d.w((Object)object, (Object)this.i()[n4])) {
                return n4;
            }
            n4 = n &= n3;
        } while (n != 0);
        return -1;
    }

    public final void e(int n, int n2) {
        Object object = this.s;
        Objects.requireNonNull(object);
        int[] nArray = this.h();
        Object[] objectArray = this.i();
        Object[] objectArray2 = this.j();
        int n3 = this.size();
        int n4 = n3 - 1;
        if (n < n4) {
            int n5;
            Object object2;
            objectArray[n] = object2 = objectArray[n4];
            objectArray2[n] = objectArray2[n4];
            objectArray[n4] = null;
            objectArray2[n4] = null;
            nArray[n] = nArray[n4];
            nArray[n4] = 0;
            int n6 = a.C0((Object)object2) & n2;
            n4 = n5 = a.D0((int)n6, (Object)object);
            if (n5 == n3) {
                a.E0((int)n6, (int)(n + 1), (Object)object);
            } else {
                while ((n4 = (n6 = nArray[n5 = n4 - 1]) & n2) != n3) {
                }
                nArray[n5] = a.g0((int)n6, (int)(n + 1), (int)n2);
            }
        } else {
            objectArray[n] = null;
            objectArray2[n] = null;
            nArray[n] = 0;
        }
    }

    @Override
    public final Set entrySet() {
        c c2;
        c c3 = c2 = this.z;
        if (c2 == null) {
            this.z = c3 = new c((AbstractMap)this, 0);
        }
        return c3;
    }

    public final boolean f() {
        boolean bl = this.s == null;
        return bl;
    }

    public final Object g(Object object) {
        boolean bl = this.f();
        Object object2 = B;
        if (bl) {
            return object2;
        }
        int n = this.c();
        Object object3 = this.s;
        Objects.requireNonNull(object3);
        int n2 = a.r0((Object)object, null, (int)n, (Object)object3, (int[])this.h(), (Object[])this.i(), null);
        if (n2 == -1) {
            return object2;
        }
        object = this.j()[n2];
        this.e(n2, n);
        --this.x;
        this.w += 32;
        return object;
    }

    @Override
    public final Object get(Object object) {
        Map map = this.b();
        if (map != null) {
            return map.get(object);
        }
        int n = this.d(object);
        if (n == -1) {
            return null;
        }
        return this.j()[n];
    }

    public final int[] h() {
        int[] nArray = this.t;
        Objects.requireNonNull(nArray);
        return nArray;
    }

    public final Object[] i() {
        Object[] objectArray = this.u;
        Objects.requireNonNull(objectArray);
        return objectArray;
    }

    @Override
    public final boolean isEmpty() {
        boolean bl = this.size() == 0;
        return bl;
    }

    public final Object[] j() {
        Object[] objectArray = this.v;
        Objects.requireNonNull(objectArray);
        return objectArray;
    }

    public final int k(int n, int n2, int n3, int n4) {
        Object object = a.L((int)n2);
        int n5 = n2 - 1;
        if (n4 != 0) {
            a.E0((int)(n3 & n5), (int)(n4 + 1), (Object)object);
        }
        Object object2 = this.s;
        Objects.requireNonNull(object2);
        int[] nArray = this.h();
        for (n2 = 0; n2 <= n; ++n2) {
            n3 = a.D0((int)n2, (Object)object2);
            while (n3 != 0) {
                n4 = n3 - 1;
                int n6 = nArray[n4];
                int n7 = ~n & n6 | n2;
                int n8 = n7 & n5;
                int n9 = a.D0((int)n8, (Object)object);
                a.E0((int)n8, (int)n3, (Object)object);
                nArray[n4] = a.g0((int)n7, (int)n9, (int)n5);
                n3 = n6 & n;
            }
        }
        this.s = object;
        n = Integer.numberOfLeadingZeros(n5);
        this.w = a.g0((int)this.w, (int)(32 - n), (int)31);
        return n5;
    }

    @Override
    public final Set keySet() {
        c c2;
        c c3 = c2 = this.y;
        if (c2 == null) {
            this.y = c3 = new c((AbstractMap)this, 1);
        }
        return c3;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object put(Object var1_1, Object var2_2) {
        if (this.f()) {
            if (this.f()) {
                var5_3 = this.w;
                var6_4 = Math.max(var5_3 + 1, 2);
                var3_6 = var4_5 = Integer.highestOneBit(var6_4);
                if (var6_4 > (int)(1.0 * (double)var4_5) && (var3_6 = var4_5 << 1) <= 0) {
                    var3_6 = 0x40000000;
                }
                var3_6 = Math.max(4, var3_6);
                this.s = a.L((int)var3_6);
                var3_6 = Integer.numberOfLeadingZeros(var3_6 - 1);
                this.w = a.g0((int)this.w, (int)(32 - var3_6), (int)31);
                this.t = new int[var5_3];
                this.u = new Object[var5_3];
                this.v = new Object[var5_3];
            } else {
                throw new IllegalStateException("Arrays already allocated");
            }
        }
        if ((var13_7 = this.b()) != null) {
            return var13_7.put(var1_1, var2_2);
        }
        var14_8 = this.h();
        var16_9 = this.i();
        var13_7 = this.j();
        var7_10 = this.x;
        var8_11 = var7_10 + 1;
        var9_12 = a.C0((Object)var1_1);
        var6_4 = this.c();
        var3_6 = var9_12 & var6_4;
        var15_13 = this.s;
        Objects.requireNonNull(var15_13);
        var5_3 = a.D0((int)var3_6, (Object)var15_13);
        if (var5_3 == 0) {
            if (var8_11 > var6_4) {
                var3_6 = var6_4 < 32 ? 4 : 2;
                var3_6 = (var6_4 + 1) * var3_6;
lbl35:
                // 2 sources

                while (true) {
                    var3_6 = this.k(var6_4, var3_6, var9_12, var7_10);
                    break;
                }
            } else {
                var13_7 = this.s;
                Objects.requireNonNull(var13_7);
                a.E0((int)var3_6, (int)var8_11, (Object)var13_7);
                var3_6 = var6_4;
            }
        } else {
            var10_14 = ~var6_4;
            var3_6 = var9_12 & var10_14;
            var4_5 = 0;
            do {
                if (((var11_15 = var14_8[var12_16 = var5_3 - 1]) & var10_14) == var3_6 && i8.d.w((Object)var1_1, (Object)var16_9[var12_16])) {
                    var1_1 = var13_7[var12_16];
                    var13_7[var12_16] = var2_2;
                    return var1_1;
                }
                var5_3 = var11_15 & var6_4;
                ++var4_5;
            } while (var5_3 != 0);
            if (var4_5 >= 9) {
                var13_7 = new LinkedHashMap<K, V>(this.c() + 1, 1.0f);
                if (this.isEmpty()) {
                    while (true) {
                        var3_6 = -1;
                        break;
                    }
                } else {
                    var3_6 = 0;
                }
                while (var3_6 >= 0) {
                    var13_7.put(this.i()[var3_6], this.j()[var3_6]);
                    if (++var3_6 >= this.x) ** continue;
                }
                this.s = var13_7;
                this.t = null;
                this.u = null;
                this.v = null;
                this.w += 32;
                return var13_7.put(var1_1, var2_2);
            }
            if (var8_11 > var6_4) {
                var3_6 = var6_4 < 32 ? 4 : 2;
                var3_6 = (var6_4 + 1) * var3_6;
                ** continue;
            }
            var14_8[var12_16] = a.g0((int)var11_15, (int)var8_11, (int)var6_4);
            var3_6 = var6_4;
        }
        var5_3 = this.h().length;
        if (var8_11 > var5_3 && (var4_5 = Math.min(0x3FFFFFFF, Math.max(1, var5_3 >>> 1) + var5_3 | 1)) != var5_3) {
            this.t = Arrays.copyOf(this.h(), var4_5);
            this.u = Arrays.copyOf(this.i(), var4_5);
            this.v = Arrays.copyOf(this.j(), var4_5);
        }
        this.h()[var7_10] = var3_6 = a.g0((int)var9_12, (int)0, (int)var3_6);
        this.i()[var7_10] = var1_1;
        this.j()[var7_10] = var2_2;
        this.x = var8_11;
        this.w += 32;
        return null;
    }

    @Override
    public final Object remove(Object object) {
        Object object2 = this.b();
        if (object2 != null) {
            return object2.remove(object);
        }
        object = object2 = this.g(object);
        if (object2 == B) {
            object = null;
        }
        return object;
    }

    @Override
    public final int size() {
        Map map = this.b();
        int n = map != null ? map.size() : this.x;
        return n;
    }

    @Override
    public final Collection values() {
        f f2;
        f f3 = f2 = this.A;
        if (f2 == null) {
            this.A = f3 = new f(this);
        }
        return f3;
    }
}
