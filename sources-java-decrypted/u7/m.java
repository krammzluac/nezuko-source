package u7;

import j7.t;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import s7.v1;
import s7.z;

/* JADX INFO: loaded from: classes.dex */
public final class m extends c {
    public final a D;

    public m(int i9, a aVar, i7.c cVar) {
        String str;
        String str2;
        super(cVar, i9);
        this.D = aVar;
        if (aVar != a.f9016s) {
            if (i9 < 1) {
                throw new IllegalArgumentException(a2.a.l("Buffered channel capacity must be at least 1, but ", i9, " was specified").toString());
            }
            return;
        }
        StringBuilder sb = new StringBuilder("This implementation does not support suspension for senders, use ");
        Class cls = t.a(c.class).f5706a;
        v4.d.m(cls, "jClass");
        String simpleName = null;
        if (!cls.isAnonymousClass()) {
            if (cls.isLocalClass()) {
                String simpleName2 = cls.getSimpleName();
                Method enclosingMethod = cls.getEnclosingMethod();
                if (enclosingMethod == null) {
                    Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
                    if (enclosingConstructor != null) {
                        str2 = enclosingConstructor.getName() + '$';
                    } else {
                        simpleName = r7.i.W0(simpleName2, '$');
                    }
                } else {
                    str2 = enclosingMethod.getName() + '$';
                }
                simpleName = r7.i.X0(simpleName2, str2);
            } else {
                boolean zIsArray = cls.isArray();
                LinkedHashMap linkedHashMap = j7.d.f5705c;
                if (zIsArray) {
                    Class<?> componentType = cls.getComponentType();
                    if (componentType.isPrimitive() && (str = (String) linkedHashMap.get(componentType.getName())) != null) {
                        simpleName = str.concat("Array");
                    }
                    if (simpleName == null) {
                        simpleName = "Array";
                    }
                } else {
                    simpleName = (String) linkedHashMap.get(cls.getName());
                    if (simpleName == null) {
                        simpleName = cls.getSimpleName();
                    }
                }
            }
        }
        throw new IllegalArgumentException(a2.a.q(sb, simpleName, " instead").toString());
    }

    public final Object G(Object obj, boolean z) {
        k kVar;
        i7.c cVar;
        androidx.fragment.app.q qVarR;
        a aVar = a.f9018u;
        y6.l lVar = y6.l.f10897a;
        if (this.D == aVar) {
            Object objK = super.k(obj);
            if ((!(objK instanceof i)) || (objK instanceof h)) {
                return objK;
            }
            if (!z || (cVar = this.f9029t) == null || (qVarR = z.r(cVar, obj, null)) == null) {
                return lVar;
            }
            throw qVarR;
        }
        androidx.emoji2.text.q qVar = e.f9033d;
        k kVar2 = (k) c.f9027y.get(this);
        while (true) {
            long andIncrement = c.f9023u.getAndIncrement(this);
            long j5 = andIncrement & 1152921504606846975L;
            boolean zV = v(false, andIncrement);
            int i9 = e.f9031b;
            long j9 = i9;
            long j10 = j5 / j9;
            int i10 = (int) (j5 % j9);
            if (kVar2.f10677u != j10) {
                k kVarB = c.b(this, j10, kVar2);
                if (kVarB != null) {
                    kVar = kVarB;
                } else if (zV) {
                    return new h(s());
                }
            } else {
                kVar = kVar2;
            }
            int iE = c.e(this, kVar, i10, obj, j5, qVar, zV);
            if (iE == 0) {
                kVar.a();
                return lVar;
            }
            if (iE == 1) {
                return lVar;
            }
            if (iE == 2) {
                if (zV) {
                    kVar.h();
                    return new h(s());
                }
                v1 v1Var = qVar instanceof v1 ? (v1) qVar : null;
                if (v1Var != null) {
                    v1Var.a(kVar, i10 + i9);
                }
                n((kVar.f10677u * j9) + ((long) i10));
                return lVar;
            }
            if (iE == 3) {
                throw new IllegalStateException("unexpected".toString());
            }
            if (iE == 4) {
                if (j5 < c.f9024v.get(this)) {
                    kVar.a();
                }
                return new h(s());
            }
            if (iE == 5) {
                kVar.a();
            }
            kVar2 = kVar;
        }
    }

    @Override // u7.c, u7.q
    public final Object h(Object obj, c7.e eVar) throws Throwable {
        androidx.fragment.app.q qVarR;
        Object objG = G(obj, true);
        boolean z = objG instanceof h;
        if (!z) {
            return y6.l.f10897a;
        }
        if (z) {
        }
        i7.c cVar = this.f9029t;
        if (cVar == null || (qVarR = z.r(cVar, obj, null)) == null) {
            throw s();
        }
        i8.d.b(qVarR, s());
        throw qVarR;
    }

    @Override // u7.c, u7.q
    public final Object k(Object obj) {
        return G(obj, false);
    }

    @Override // u7.c
    public final boolean w() {
        return this.D == a.f9017t;
    }
}
