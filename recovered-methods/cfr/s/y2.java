/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  c7.e
 *  i8.d
 *  p.v
 *  q.g1
 *  q.h1
 *  q.m0
 *  q.m1
 *  q.n
 *  q.q
 *  v4.d
 */
package s;

import c7.e;
import p.v;
import q.g1;
import q.h1;
import q.m0;
import q.m1;
import q.n;
import q.q;
import r.j0;
import v4.d;

public final class y2 {
    public static final n e = new n(0.0f);
    public static final m1 f;
    public long a;
    public n b;
    public boolean c;
    public float d;

    static {
        q q2 = null;
        m0 m02 = i8.d.Y((float)0.0f, null, (int)7);
        g1 g12 = h1.a;
        v4.d.m((Object)g12, (String)"converter");
        Object object = m02.c;
        if (object != null) {
            q2 = (q)g12.a.invoke(object);
        }
        f = new m1(m02.a, m02.b, q2);
    }

    /*
     * Exception decompiling
     */
    public final Object a(v var1_1, j0 var2_2, e var3_7) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 12[TRYBLOCK] [12 : 456->471)] java.lang.Throwable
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
}
