package b1;

import android.view.View;
import java.util.ArrayDeque;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public final class d implements s2.w {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2160s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object f2161t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Object f2162u;

    public d() {
        this.f2161t = new Object();
    }

    public final boolean a(long j5) {
        Object obj;
        List list = ((t) this.f2162u).f2230a;
        int size = list.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i9);
            if (p.a(((u) obj).f2232a, j5)) {
                break;
            }
            i9++;
        }
        u uVar = (u) obj;
        if (uVar != null) {
            return uVar.f2239h;
        }
        return false;
    }

    @Override // s2.w
    public final boolean b(View view) {
        a2.a.v(this.f2161t);
        throw null;
    }

    public final void c(x4.e eVar) {
        synchronized (this.f2161t) {
            try {
                if (((Queue) this.f2162u) == null) {
                    this.f2162u = new ArrayDeque();
                }
                ((Queue) this.f2162u).add(eVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(x4.h hVar) {
        x4.f fVar;
        synchronized (this.f2161t) {
            if (((Queue) this.f2162u) != null && !this.f2160s) {
                this.f2160s = true;
                while (true) {
                    synchronized (this.f2161t) {
                        try {
                            fVar = (x4.f) ((Queue) this.f2162u).poll();
                            if (fVar == null) {
                                this.f2160s = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    ((x4.e) fVar).a(hVar);
                }
            }
        }
    }

    public d(int i9) {
        this.f2162u = "com.google.android.gms";
        this.f2161t = "com.google.android.gms.measurement.START";
        this.f2160s = false;
    }

    public d(LinkedHashMap linkedHashMap, t tVar) {
        this.f2161t = linkedHashMap;
        this.f2162u = tVar;
    }
}
