package d;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import androidx.fragment.app.e1;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f3787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3788b;

    public z(e1 e1Var, n2.d dVar) {
        this.f3787a = e1Var;
        this.f3788b = dVar;
    }

    public final void a() {
        Object obj = this.f3787a;
        if (((BroadcastReceiver) obj) != null) {
            try {
                ((c0) this.f3788b).f3630v.unregisterReceiver((BroadcastReceiver) obj);
            } catch (IllegalArgumentException unused) {
            }
            this.f3787a = null;
        }
    }

    public final void b() {
        e1 e1Var = (e1) this.f3787a;
        n2.d dVar = (n2.d) this.f3788b;
        HashSet hashSet = e1Var.f1339e;
        if (hashSet.remove(dVar) && hashSet.isEmpty()) {
            e1Var.b();
        }
    }

    public abstract IntentFilter c();

    public abstract int d();

    public final boolean e() {
        int iE = a2.a.e(((e1) this.f3787a).f1337c.X);
        int i9 = ((e1) this.f3787a).f1335a;
        return iE == i9 || !(iE == 2 || i9 == 2);
    }

    public abstract void f();

    public final void g() {
        a();
        IntentFilter intentFilterC = c();
        if (intentFilterC == null || intentFilterC.countActions() == 0) {
            return;
        }
        if (((BroadcastReceiver) this.f3787a) == null) {
            this.f3787a = new y(this);
        }
        ((c0) this.f3788b).f3630v.registerReceiver((BroadcastReceiver) this.f3787a, intentFilterC);
    }

    public z(c0 c0Var) {
        this.f3788b = c0Var;
    }
}
