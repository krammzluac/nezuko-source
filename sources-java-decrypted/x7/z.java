package x7;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import s7.m0;
import s7.n0;

/* JADX INFO: loaded from: classes.dex */
public class z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f10684b = AtomicIntegerFieldUpdater.newUpdater(z.class, "_size");
    private volatile int _size;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m0[] f10685a;

    public final void a(m0 m0Var) {
        m0Var.e((n0) this);
        m0[] m0VarArr = this.f10685a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f10684b;
        if (m0VarArr == null) {
            m0VarArr = new m0[4];
            this.f10685a = m0VarArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= m0VarArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(m0VarArr, atomicIntegerFieldUpdater.get(this) * 2);
            v4.d.l(objArrCopyOf, "copyOf(this, newSize)");
            m0VarArr = (m0[]) objArrCopyOf;
            this.f10685a = m0VarArr;
        }
        int i9 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i9 + 1);
        m0VarArr[i9] = m0Var;
        m0Var.f8639t = i9;
        e(i9);
    }

    public final m0 b() {
        m0 m0Var;
        synchronized (this) {
            m0[] m0VarArr = this.f10685a;
            m0Var = m0VarArr != null ? m0VarArr[0] : null;
        }
        return m0Var;
    }

    public final void c(m0 m0Var) {
        synchronized (this) {
            if (m0Var.b() != null) {
                d(m0Var.f8639t);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x0075 A[LOOP:0: B:9:0x003a->B:21:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x007a A[EDGE_INSN: B:24:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007a A[EDGE_INSN: B:25:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    public final m0 d(int i9) {
        int i10;
        int i11;
        Object[] objArr;
        int i12;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.f10685a;
        v4.d.j(objArr2);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f10684b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i9 < atomicIntegerFieldUpdater.get(this)) {
            f(i9, atomicIntegerFieldUpdater.get(this));
            int i13 = (i9 - 1) / 2;
            if (i9 > 0) {
                m0 m0Var = objArr2[i9];
                v4.d.j(m0Var);
                Object obj2 = objArr2[i13];
                v4.d.j(obj2);
                if (m0Var.compareTo(obj2) < 0) {
                    f(i9, i13);
                    e(i13);
                } else {
                    while (true) {
                        i10 = i9 * 2;
                        i11 = i10 + 1;
                        if (i11 >= atomicIntegerFieldUpdater.get(this)) {
                            break;
                        }
                        objArr = this.f10685a;
                        v4.d.j(objArr);
                        i12 = i10 + 2;
                        if (i12 < atomicIntegerFieldUpdater.get(this)) {
                            comparable3 = objArr[i12];
                            v4.d.j(comparable3);
                            obj = objArr[i11];
                            v4.d.j(obj);
                            if (comparable3.compareTo(obj) >= 0) {
                                i12 = i11;
                            }
                        } else {
                            i12 = i11;
                        }
                        comparable = objArr[i9];
                        v4.d.j(comparable);
                        comparable2 = objArr[i12];
                        v4.d.j(comparable2);
                        if (comparable.compareTo(comparable2) <= 0) {
                            break;
                        }
                        f(i9, i12);
                        i9 = i12;
                    }
                }
            } else {
                while (true) {
                    i10 = i9 * 2;
                    i11 = i10 + 1;
                    if (i11 >= atomicIntegerFieldUpdater.get(this)) {
                        break;
                        break;
                    }
                    objArr = this.f10685a;
                    v4.d.j(objArr);
                    i12 = i10 + 2;
                    if (i12 < atomicIntegerFieldUpdater.get(this)) {
                        comparable3 = objArr[i12];
                        v4.d.j(comparable3);
                        obj = objArr[i11];
                        v4.d.j(obj);
                        if (comparable3.compareTo(obj) >= 0) {
                            i12 = i11;
                        }
                    } else {
                        i12 = i11;
                    }
                    comparable = objArr[i9];
                    v4.d.j(comparable);
                    comparable2 = objArr[i12];
                    v4.d.j(comparable2);
                    if (comparable.compareTo(comparable2) <= 0) {
                        break;
                        break;
                    }
                    f(i9, i12);
                    i9 = i12;
                }
            }
        }
        m0 m0Var2 = objArr2[atomicIntegerFieldUpdater.get(this)];
        v4.d.j(m0Var2);
        m0Var2.e(null);
        m0Var2.f8639t = -1;
        objArr2[atomicIntegerFieldUpdater.get(this)] = null;
        return m0Var2;
    }

    public final void e(int i9) {
        while (i9 > 0) {
            Object[] objArr = this.f10685a;
            v4.d.j(objArr);
            int i10 = (i9 - 1) / 2;
            m0 m0Var = objArr[i10];
            v4.d.j(m0Var);
            Object obj = objArr[i9];
            v4.d.j(obj);
            if (m0Var.compareTo(obj) <= 0) {
                return;
            }
            f(i9, i10);
            i9 = i10;
        }
    }

    public final void f(int i9, int i10) {
        m0[] m0VarArr = this.f10685a;
        v4.d.j(m0VarArr);
        m0 m0Var = m0VarArr[i10];
        v4.d.j(m0Var);
        m0 m0Var2 = m0VarArr[i9];
        v4.d.j(m0Var2);
        m0VarArr[i9] = m0Var;
        m0VarArr[i10] = m0Var2;
        m0Var.f8639t = i9;
        m0Var2.f8639t = i10;
    }
}
