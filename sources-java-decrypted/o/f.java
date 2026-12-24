package o;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f6782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6786e;

    public f(int i9) {
        if (i9 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f6784c = i9;
        this.f6782a = new LinkedHashMap(0, 0.75f, true);
    }

    public Object a(Object obj) {
        return null;
    }

    public final Object b(Object obj) {
        Object objPut;
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                Object obj2 = this.f6782a.get(obj);
                if (obj2 != null) {
                    this.f6785d++;
                    return obj2;
                }
                this.f6786e++;
                Object objA = a(obj);
                if (objA == null) {
                    return null;
                }
                synchronized (this) {
                    try {
                        objPut = this.f6782a.put(obj, objA);
                        if (objPut != null) {
                            this.f6782a.put(obj, objPut);
                        } else {
                            this.f6783b++;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (objPut != null) {
                    return objPut;
                }
                d(this.f6784c);
                return objA;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Object c(Object obj, Object obj2) {
        Object objPut;
        if (obj == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.f6783b++;
                objPut = this.f6782a.put(obj, obj2);
                if (objPut != null) {
                    this.f6783b--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        d(this.f6784c);
        return objPut;
    }

    public final void d(int i9) {
        while (true) {
            synchronized (this) {
                try {
                    if (this.f6783b < 0 || (this.f6782a.isEmpty() && this.f6783b != 0)) {
                        break;
                    }
                    if (this.f6783b > i9 && !this.f6782a.isEmpty()) {
                        Map.Entry entry = (Map.Entry) this.f6782a.entrySet().iterator().next();
                        Object key = entry.getKey();
                        entry.getValue();
                        this.f6782a.remove(key);
                        this.f6783b--;
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
    }

    public final synchronized String toString() {
        int i9;
        int i10;
        try {
            i9 = this.f6785d;
            i10 = this.f6786e + i9;
        } catch (Throwable th) {
            throw th;
        }
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f6784c), Integer.valueOf(this.f6785d), Integer.valueOf(this.f6786e), Integer.valueOf(i10 != 0 ? (i9 * 100) / i10 : 0));
    }
}
