package androidx.activity;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.c0;
import androidx.compose.ui.platform.c2;
import androidx.compose.ui.platform.d2;
import androidx.compose.ui.platform.g0;
import androidx.compose.ui.platform.j1;
import androidx.lifecycle.h0;
import com.google.android.gms.internal.measurement.r4;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.nezukosamp.game.ui.UI;
import com.nezukosamp.game.ui.widgets.adapter.DialogAdapter;
import com.nvidia.devtech.NvEventQueueActivity;
import com.wardrumstudios.utils.WarMedia;
import g1.h1;
import j.d4;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import k1.y;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f536s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f537t;

    public /* synthetic */ b(int r8, Object r9) {
        this.f536s = r8;
        this.f537t = r9;
    }

    /* JADX WARN: Not found block with instruction: 0x03f1: MOVE (r3v18 ?? I:??[OBJECT, ARRAY]) A[DONT_GENERATE, REMOVE] (LINE:1010) */
    @Override // java.lang.Runnable
    public final void run() {
        /*  JADX ERROR: Simple mode code generation failed
            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x04e2: IGET (r4v50 'r107' long) = 
              (wrap k1.y:0x04e0: CHECK_CAST (k1.y) (wrap java.lang.Object:0x04dc: INVOKE (r26v0 ?? I:??[OBJECT, ARRAY]), (wrap i1.q:0x04da: SGET  A[WRAPPED] (LINE:1243) i1.n.t i1.q) VIRTUAL call: i1.f.d(i1.q):java.lang.Object A[MD:(i1.q):java.lang.Object (m), WRAPPED] (LINE:1245)))
             A[DECLARE_VAR] (LINE:1251) k1.y.a long in method: androidx.activity.b.run():void, file: classes.dex
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:348)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r26v0 ??
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            */
        /*
            Method dump skipped, instruction units count: 2186
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.activity.b.run():void");
    }
}
