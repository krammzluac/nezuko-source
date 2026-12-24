/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.emoji2.text.r
 *  c7.e
 *  c7.j
 *  d7.a
 *  i7.c
 *  s7.e
 *  s7.h
 *  u7.a
 *  v4.d
 *  v7.a0
 *  v7.c0
 *  v7.d0
 *  v7.e
 *  v7.f
 *  v7.v
 *  v7.y
 *  v7.z
 *  w7.b
 *  w7.c
 *  w7.d
 *  w7.q
 *  y6.l
 */
package v7;

import androidx.emoji2.text.r;
import c7.j;
import java.util.Arrays;
import s7.h;
import u7.a;
import v7.a0;
import v7.c0;
import v7.d0;
import v7.e;
import v7.f;
import v7.v;
import v7.y;
import v7.z;
import w7.b;
import w7.c;
import w7.d;
import w7.q;
import y6.l;

public class b0
extends b
implements v,
e,
q {
    public long A;
    public long B;
    public int C;
    public int D;
    public final int w;
    public final int x;
    public final a y;
    public Object[] z;

    public b0(int n, int n2, a a2) {
        this.w = n;
        this.x = n2;
        this.y = a2;
    }

    /*
     * Exception decompiling
     */
    public static d7.a m(b0 var0, f var1_1, c7.e var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 1[TRYBLOCK] [1 : 194->199)] java.lang.Throwable
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doClass(Driver.java:84)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:78)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public final void a() {
        synchronized (this) {
            this.v(this.q() + (long)this.C, this.B, this.q() + (long)this.C, this.q() + (long)this.C + (long)this.D);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final boolean b(Object eArray) {
        int n;
        boolean bl;
        c7.e e2;
        block6: {
            block5: {
                e2 = c.a;
                // MONITORENTER : this
                bl = this.s(eArray);
                n = 0;
                if (!bl) break block5;
                eArray = this.p((c7.e[])e2);
                bl = true;
                break block6;
            }
            bl = false;
            eArray = e2;
        }
        // MONITOREXIT : this
        int n2 = eArray.length;
        while (n < n2) {
            e2 = eArray[n];
            if (e2 != null) {
                e2.resumeWith((Object)l.a);
            }
            ++n;
        }
        return bl;
    }

    public final Object c(f f2, c7.e e2) {
        return b0.m(this, f2, e2);
    }

    public final e d(j j2, int n, a a2) {
        return c0.d((y)this, (j)j2, (int)n, (a)a2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final Object e(Object object, c7.e e22) {
        h h2;
        block9: {
            c7.e[] eArray;
            block8: {
                if (this.b(object)) {
                    return l.a;
                }
                h2 = new h(1, v4.d.N((c7.e)e22));
                h2.q();
                eArray = c.a;
                // MONITORENTER : this
                if (!this.s(object)) break block8;
                h2.resumeWith((Object)l.a);
                object = this.p(eArray);
                e22 = null;
                break block9;
            }
            long l2 = this.q();
            e22 = new z(this, (long)(this.C + this.D) + l2, object, h2);
            this.o(e22);
            ++this.D;
            object = eArray;
            if (this.x == 0) {
                object = this.p(eArray);
            }
        }
        // MONITOREXIT : this
        if (e22 != null) {
            h2.n((i7.c)new s7.e(1, (Object)e22));
        }
        for (c7.e e22 : object) {
            if (e22 == null) continue;
            e22.resumeWith((Object)l.a);
        }
        object = h2.p();
        if (object != (e22 = d7.a.s)) {
            object = l.a;
        }
        if (object != e22) return l.a;
        return object;
    }

    public final d g() {
        Object object = new Object();
        ((d0)object).a = -1L;
        return object;
    }

    public final d[] h() {
        return new d0[2];
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object k(d0 object, a0 a02) {
        h h2;
        h2 = new h(1, v4.d.N((c7.e)h2));
        h2.q();
        synchronized (this) {
            if (this.t((d0)object) < 0L) {
                ((d0)object).b = h2;
            } else {
                h2.resumeWith((Object)l.a);
            }
        }
        object = h2.p();
        if (object == d7.a.s) {
            return object;
        }
        return l.a;
    }

    public final void l() {
        if (this.x == 0 && this.D <= 1) {
            return;
        }
        Object[] objectArray = this.z;
        v4.d.j((Object)objectArray);
        while (this.D > 0) {
            long l2 = this.q();
            int n = this.C;
            int n2 = this.D;
            if (objectArray[objectArray.length - 1 & (n = (int)(l2 + (long)(n + n2) - 1L))] != c0.a) break;
            this.D = n2 - 1;
            c0.c((Object[])objectArray, (long)(this.q() + (long)(this.C + this.D)), null);
        }
    }

    public final void n() {
        Object[] objectArray = this.z;
        v4.d.j((Object)objectArray);
        c0.c((Object[])objectArray, (long)this.q(), null);
        --this.C;
        long l2 = this.q() + 1L;
        if (this.A < l2) {
            this.A = l2;
        }
        if (this.B < l2) {
            if (this.t != 0 && (objectArray = this.s) != null) {
                for (Object object : objectArray) {
                    if (object == null) continue;
                    object = (d0)object;
                    long l3 = ((d0)object).a;
                    if (l3 < 0L || l3 >= l2) continue;
                    ((d0)object).a = l2;
                }
            }
            this.B = l2;
        }
    }

    public final void o(Object object) {
        Object[] objectArray;
        int n = this.C + this.D;
        Object[] objectArray2 = this.z;
        if (objectArray2 == null) {
            objectArray = this.r(0, 2, null);
        } else {
            objectArray = objectArray2;
            if (n >= objectArray2.length) {
                objectArray = this.r(n, objectArray2.length * 2, objectArray2);
            }
        }
        c0.c((Object[])objectArray, (long)(this.q() + (long)n), (Object)object);
    }

    public final c7.e[] p(c7.e[] eArray) {
        int n = eArray.length;
        c7.e[] eArray2 = eArray;
        if (this.t != 0) {
            d[] dArray = this.s;
            eArray2 = eArray;
            if (dArray != null) {
                int n2 = dArray.length;
                int n3 = 0;
                while (true) {
                    eArray2 = eArray;
                    if (n3 >= n2) break;
                    d d2 = dArray[n3];
                    int n4 = n;
                    eArray2 = eArray;
                    if (d2 != null) {
                        d0 d02 = (d0)d2;
                        d2 = d02.b;
                        if (d2 == null) {
                            n4 = n;
                            eArray2 = eArray;
                        } else {
                            n4 = n;
                            eArray2 = eArray;
                            if (this.t(d02) >= 0L) {
                                eArray2 = eArray;
                                if (n >= eArray.length) {
                                    eArray2 = Arrays.copyOf(eArray, Math.max(2, eArray.length * 2));
                                    v4.d.l((Object)eArray2, (String)"copyOf(this, newSize)");
                                }
                                eArray2[n] = d2;
                                d02.b = null;
                                n4 = n + 1;
                            }
                        }
                    }
                    ++n3;
                    n = n4;
                    eArray = eArray2;
                }
            }
        }
        return eArray2;
    }

    public final long q() {
        return Math.min(this.B, this.A);
    }

    public final Object[] r(int n, int n2, Object[] objectArray) {
        if (n2 > 0) {
            Object[] objectArray2 = new Object[n2];
            this.z = objectArray2;
            if (objectArray == null) {
                return objectArray2;
            }
            long l2 = this.q();
            for (n2 = 0; n2 < n; ++n2) {
                long l3 = (long)n2 + l2;
                c0.c((Object[])objectArray2, (long)l3, (Object)objectArray[(int)l3 & objectArray.length - 1]);
            }
            return objectArray2;
        }
        throw new IllegalStateException("Buffer size overflow".toString());
    }

    public final boolean s(Object object) {
        long l2;
        long l3;
        long l4;
        int n = this.t;
        int n2 = this.w;
        if (n == 0) {
            if (n2 != 0) {
                this.o(object);
                this.C = n = this.C + 1;
                if (n > n2) {
                    this.n();
                }
                this.B = this.q() + (long)this.C;
            }
            return true;
        }
        int n3 = this.C;
        n = this.x;
        if (n3 >= n && this.B <= this.A) {
            n3 = this.y.ordinal();
            if (n3 != 0) {
                if (n3 == 2) {
                    return true;
                }
            } else {
                return false;
            }
        }
        this.o(object);
        this.C = n3 = this.C + 1;
        if (n3 > n) {
            this.n();
        }
        if ((int)((l4 = this.q()) + (l3 = (long)this.C) - (l2 = this.A)) > n2) {
            this.v(l2 + 1L, this.B, this.q() + (long)this.C, this.q() + (long)this.C + (long)this.D);
        }
        return true;
    }

    public final long t(d0 d02) {
        long l2 = d02.a;
        if (l2 < this.q() + (long)this.C) {
            return l2;
        }
        if (this.x > 0) {
            return -1L;
        }
        if (l2 > this.q()) {
            return -1L;
        }
        if (this.D == 0) {
            return -1L;
        }
        return l2;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object u(d0 object) {
        void var9_8;
        c7.e[] eArray = c.a;
        synchronized (this) {
            long l2 = this.t((d0)object);
            if (l2 < 0L) {
                r r2 = c0.a;
            } else {
                void var8_14;
                Object object2;
                long l3 = object.a;
                Object[] objectArray = this.z;
                v4.d.j((Object)objectArray);
                Object object3 = object2 = objectArray[(int)l2 & objectArray.length - 1];
                if (object2 instanceof z) {
                    Object object4 = ((z)object2).u;
                }
                object.a = l2 + 1L;
                c7.e[] eArray2 = this.w(l3);
                void var1_3 = var8_14;
            }
        }
        int n = ((void)var9_8).length;
        int n2 = 0;
        void var1_4;
        while (n2 < n) {
            void var8_16 = var9_8[n2];
            if (var8_16 != null) {
                var8_16.resumeWith((Object)l.a);
            }
            ++n2;
        }
        return var1_4;
    }

    public final void v(long l2, long l3, long l4, long l5) {
        long l6 = Math.min(l3, l2);
        for (long k = this.q(); k < l6; ++k) {
            Object[] objectArray = this.z;
            v4.d.j((Object)objectArray);
            c0.c((Object[])objectArray, (long)k, null);
        }
        this.A = l2;
        this.B = l3;
        this.C = (int)(l4 - l6);
        this.D = (int)(l5 - l4);
    }

    /*
     * Exception decompiling
     */
    public final c7.e[] w(long var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Statement already marked as first in another block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.markFirstStatementInBlock(Op03SimpleStatement.java:461)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Misc.markWholeBlock(Misc.java:251)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.considerAsSimpleIf(ConditionalRewriter.java:673)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.identifyNonjumpingConditionals(ConditionalRewriter.java:56)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:760)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doClass(Driver.java:84)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:78)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }
}
