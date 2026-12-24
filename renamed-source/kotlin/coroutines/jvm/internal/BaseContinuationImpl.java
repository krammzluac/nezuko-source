// [reconstructed] Original obfuscated name: e7.a
// [reconstructed] Recovered name: kotlin.coroutines.jvm.internal.BaseContinuationImpl (confidence: Tinggi)
// [reconstructed] Evidence: string `create(Continuation) has not been overridden`, `Debug metadata version mismatch. Expected: 1`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package kotlin.coroutines.jvm.internal;

import j.h3;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import recovered.w4.FirebaseAnalyticsAndroidXDrawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseContinuationImpl implements kotlin.coroutines.Continuation, d, Serializable {
    private final kotlin.coroutines.Continuation completion;

    public BaseContinuationImpl(kotlin.coroutines.Continuation eVar) {
        this.completion = eVar;
    }

    public kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation eVar) {
        recovered.v4.DiDalamnyaXLong.m(eVar, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // e7.d
    public d getCallerFrame() {
        kotlin.coroutines.Continuation eVar = this.completion;
        if (eVar instanceof d) {
            return (d) eVar;
        }
        return null;
    }

    public final kotlin.coroutines.Continuation getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int iIntValue;
        String strC;
        e eVar = (e) getClass().getAnnotation(e.class);
        String str = null;
        if (eVar == null) {
            return null;
        }
        int iV = eVar.v();
        if (iV > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + iV + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i9 = iIntValue >= 0 ? eVar.l()[iIntValue] : -1;
        h3 h3Var = f.f4215b;
        h3 h3Var2 = f.f4214a;
        if (h3Var == null) {
            try {
                h3 h3Var3 = new h3(Class.class.getDeclaredMethod("getModule", new Class[0]), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", new Class[0]));
                f.f4215b = h3Var3;
                h3Var = h3Var3;
            } catch (Exception unused2) {
                f.f4215b = h3Var2;
                h3Var = h3Var2;
            }
        }
        if (h3Var != h3Var2) {
            Method method = h3Var.f5367a;
            Object objInvoke = method != null ? methorecovered.d.AndroidxAppcompatAppAlertDialognvoke(getClass(), new Object[0]) : null;
            if (objInvoke != null) {
                Method method2 = h3Var.f5368b;
                Object objInvoke2 = method2 != null ? method2.invoke(objInvoke, new Object[0]) : null;
                if (objInvoke2 != null) {
                    Method method3 = h3Var.f5369c;
                    Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, new Object[0]) : null;
                    if (objInvoke3 instanceof String) {
                        str = (String) objInvoke3;
                    }
                }
            }
        }
        if (str == null) {
            strC = eVar.c();
        } else {
            strC = str + '/' + eVar.c();
        }
        return new StackTraceElement(strC, eVar.m(), eVar.f(), i9);
    }

    public abstract Object invokeSuspend(Object obj);

    public void releaseIntercepted() {
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        kotlin.coroutines.Continuation eVar = this;
        while (true) {
            a aVar = (a) eVar;
            kotlin.coroutines.Continuation eVar2 = aVar.completion;
            recovered.v4.DiDalamnyaXLong.j(eVar2);
            try {
                obj = aVar.invokeSuspend(obj);
                if (obj == kotlin.coroutines.intrinsics.CoroutineSingletons.f4017s) {
                    return;
                }
            } catch (Throwable th) {
                obj = c6.i(th);
            }
            aVar.releaseIntercepted();
            if (!(eVar2 instanceof a)) {
                eVar2.resumeWith(obj);
                return;
            }
            eVar = eVar2;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public kotlin.coroutines.Continuation create(Object obj, kotlin.coroutines.Continuation eVar) {
        recovered.v4.DiDalamnyaXLong.m(eVar, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }
}
