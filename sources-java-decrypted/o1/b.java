package o1;

import j6.d;
import j7.v;
import java.util.HashMap;
import java.util.LinkedHashSet;
import z6.o;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f6823a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f6824b = new HashMap(0, 0.75f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f6825c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6828f;

    public final Object a(Object obj) {
        synchronized (this.f6823a) {
            Object obj2 = this.f6824b.get(obj);
            if (obj2 == null) {
                this.f6828f++;
                return null;
            }
            this.f6825c.remove(obj);
            this.f6825c.add(obj);
            this.f6827e++;
            return obj2;
        }
    }

    public final Object b(Object obj, Object obj2) {
        Object objPut;
        if (obj == null || obj2 == null) {
            throw null;
        }
        synchronized (this.f6823a) {
            try {
                this.f6826d = d() + 1;
                objPut = this.f6824b.put(obj, obj2);
                if (objPut != null) {
                    this.f6826d = d() - 1;
                }
                if (this.f6825c.contains(obj)) {
                    this.f6825c.remove(obj);
                }
                this.f6825c.add(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        e();
        return objPut;
    }

    public final Object c(Object obj) {
        Object objRemove;
        obj.getClass();
        synchronized (this.f6823a) {
            objRemove = this.f6824b.remove(obj);
            this.f6825c.remove(obj);
            if (objRemove != null) {
                this.f6826d = d() - 1;
            }
        }
        return objRemove;
    }

    public final int d() {
        int i9;
        synchronized (this.f6823a) {
            i9 = this.f6826d;
        }
        return i9;
    }

    public final void e() {
        Object objD0;
        Object obj;
        while (true) {
            synchronized (this.f6823a) {
                try {
                    if (d() >= 0 && (!this.f6824b.isEmpty() || d() == 0)) {
                        if (this.f6824b.isEmpty() != this.f6825c.isEmpty()) {
                            break;
                        }
                        if (d() <= 16 || this.f6824b.isEmpty()) {
                            objD0 = null;
                            obj = null;
                        } else {
                            objD0 = o.D0(this.f6825c);
                            obj = this.f6824b.get(objD0);
                            if (obj == null) {
                                throw new IllegalStateException("inconsistent state");
                            }
                            HashMap map = this.f6824b;
                            v.c(map);
                            map.remove(objD0);
                            LinkedHashSet linkedHashSet = this.f6825c;
                            v.b(linkedHashSet);
                            linkedHashSet.remove(objD0);
                            int iD = d();
                            v4.d.j(objD0);
                            this.f6826d = iD - 1;
                        }
                    } else {
                        break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (objD0 == null && obj == null) {
                return;
            }
            v4.d.j(objD0);
            v4.d.j(obj);
        }
        throw new IllegalStateException("map/keySet size inconsistency");
    }

    public final String toString() {
        String str;
        synchronized (this.f6823a) {
            try {
                int i9 = this.f6827e;
                int i10 = this.f6828f + i9;
                str = "LruCache[maxSize=16,hits=" + this.f6827e + ",misses=" + this.f6828f + ",hitRate=" + (i10 != 0 ? (i9 * 100) / i10 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
