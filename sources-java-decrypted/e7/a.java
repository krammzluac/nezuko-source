package e7;

import j.h3;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements c7.e, d, Serializable {
    private final c7.e completion;

    public a(c7.e eVar) {
        this.completion = eVar;
    }

    public c7.e create(c7.e eVar) {
        v4.d.m(eVar, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // e7.d
    public d getCallerFrame() {
        c7.e eVar = this.completion;
        if (eVar instanceof d) {
            return (d) eVar;
        }
        return null;
    }

    public final c7.e getCompletion() {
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
            Object objInvoke = method != null ? method.invoke(getClass(), new Object[0]) : null;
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

    @Override // c7.e
    public final void resumeWith(Object obj) {
        c7.e eVar = this;
        while (true) {
            a aVar = (a) eVar;
            c7.e eVar2 = aVar.completion;
            v4.d.j(eVar2);
            try {
                obj = aVar.invokeSuspend(obj);
                if (obj == d7.a.f4017s) {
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

    public c7.e create(Object obj, c7.e eVar) {
        v4.d.m(eVar, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }
}
