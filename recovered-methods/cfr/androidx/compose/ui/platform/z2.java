/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.content.ContentResolver
 *  android.content.Context
 *  android.net.Uri
 *  androidx.compose.ui.platform.a3
 *  c7.e
 *  e7.i
 *  i7.e
 *  u7.b
 *  u7.g
 *  v7.f
 *  y6.l
 */
package androidx.compose.ui.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import androidx.compose.ui.platform.a3;
import c7.e;
import e7.i;
import u7.b;
import u7.g;
import v7.f;
import y6.l;

public final class z2
extends i
implements i7.e {
    public b s;
    public int t;
    public Object u;
    public final ContentResolver v;
    public final Uri w;
    public final a3 x;
    public final g y;
    public final Context z;

    public z2(ContentResolver contentResolver, Uri uri, a3 a32, g g2, Context context, e e2) {
        this.v = contentResolver;
        this.w = uri;
        this.x = a32;
        this.y = g2;
        this.z = context;
        super(2, e2);
    }

    public final e create(Object object, e object2) {
        object2 = new z2(this.v, this.w, this.x, this.y, this.z, (e)object2);
        object2.u = object;
        return object2;
    }

    public final Object invoke(Object object, Object object2) {
        return ((z2)this.create((f)object, (e)object2)).invokeSuspend(l.a);
    }

    /*
     * Exception decompiling
     */
    public final Object invokeSuspend(Object var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 1[TRYBLOCK] [1 : 81->85)] java.lang.Throwable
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
