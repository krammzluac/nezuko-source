/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  c7.e
 *  e7.i
 *  i7.a
 *  i7.c
 *  i7.e
 *  l0.f
 *  u7.g
 *  v7.f
 *  y6.l
 */
package c0;

import e7.i;
import i7.a;
import i7.c;
import i7.e;
import java.util.Set;
import l0.f;
import u7.g;
import y6.l;

public final class q2
extends i
implements e {
    public Set s;
    public c t;
    public g u;
    public f v;
    public Object w;
    public int x;
    public Object y;
    public final a z;

    public q2(a a2, c7.e e2) {
        this.z = a2;
        super(2, e2);
    }

    public final c7.e create(Object object, c7.e object2) {
        object2 = new q2(this.z, (c7.e)object2);
        object2.y = object;
        return object2;
    }

    public final Object invoke(Object object, Object object2) {
        return ((q2)this.create((v7.f)object, (c7.e)object2)).invokeSuspend(l.a);
    }

    /*
     * Exception decompiling
     */
    public final Object invokeSuspend(Object var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 1[TRYBLOCK] [1 : 137->141)] java.lang.Throwable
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
