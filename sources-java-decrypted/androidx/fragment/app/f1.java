package androidx.fragment.app;

import android.util.Log;
import android.view.ViewGroup;
import com.nezukosamp.game.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f1349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f1350b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f1351c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1352d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1353e = false;

    public f1(ViewGroup viewGroup) {
        this.f1349a = viewGroup;
    }

    public static f1 f(ViewGroup viewGroup, a0 a0Var) {
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof f1) {
            return (f1) tag;
        }
        a0Var.getClass();
        i iVar = new i(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, iVar);
        return iVar;
    }

    public final void a(int i9, int i10, r0 r0Var) {
        synchronized (this.f1350b) {
            try {
                n2.d dVar = new n2.d();
                e1 e1VarD = d(r0Var.f1468c);
                if (e1VarD != null) {
                    e1VarD.c(i9, i10);
                    return;
                }
                e1 e1Var = new e1(i9, i10, r0Var, dVar);
                this.f1350b.add(e1Var);
                e1Var.f1338d.add(new d1(this, e1Var, 0));
                e1Var.f1338d.add(new d1(this, e1Var, 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void b(ArrayList arrayList, boolean z);

    public final void c() {
        if (this.f1353e) {
            return;
        }
        ViewGroup viewGroup = this.f1349a;
        WeakHashMap weakHashMap = r2.y0.f7923a;
        if (!r2.k0.b(viewGroup)) {
            e();
            this.f1352d = false;
            return;
        }
        synchronized (this.f1350b) {
            try {
                if (!this.f1350b.isEmpty()) {
                    ArrayList<e1> arrayList = new ArrayList(this.f1351c);
                    this.f1351c.clear();
                    for (e1 e1Var : arrayList) {
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + e1Var);
                        }
                        e1Var.a();
                        if (!e1Var.f1341g) {
                            this.f1351c.add(e1Var);
                        }
                    }
                    h();
                    ArrayList arrayList2 = new ArrayList(this.f1350b);
                    this.f1350b.clear();
                    this.f1351c.addAll(arrayList2);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ((e1) it.next()).d();
                    }
                    b(arrayList2, this.f1352d);
                    this.f1352d = false;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final e1 d(r rVar) {
        for (e1 e1Var : this.f1350b) {
            if (e1Var.f1337c.equals(rVar) && !e1Var.f1340f) {
                return e1Var;
            }
        }
        return null;
    }

    public final void e() {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        ViewGroup viewGroup = this.f1349a;
        WeakHashMap weakHashMap = r2.y0.f7923a;
        boolean zB = r2.k0.b(viewGroup);
        synchronized (this.f1350b) {
            try {
                h();
                Iterator it = this.f1350b.iterator();
                while (it.hasNext()) {
                    ((e1) it.next()).d();
                }
                for (e1 e1Var : new ArrayList(this.f1351c)) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("SpecialEffectsController: ");
                        sb.append(zB ? "" : "Container " + this.f1349a + " is not attached to window. ");
                        sb.append("Cancelling running operation ");
                        sb.append(e1Var);
                        Log.v("FragmentManager", sb.toString());
                    }
                    e1Var.a();
                }
                for (e1 e1Var2 : new ArrayList(this.f1350b)) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("SpecialEffectsController: ");
                        sb2.append(zB ? "" : "Container " + this.f1349a + " is not attached to window. ");
                        sb2.append("Cancelling pending operation ");
                        sb2.append(e1Var2);
                        Log.v("FragmentManager", sb2.toString());
                    }
                    e1Var2.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        synchronized (this.f1350b) {
            try {
                h();
                this.f1353e = false;
                for (int size = this.f1350b.size() - 1; size >= 0; size--) {
                    e1 e1Var = (e1) this.f1350b.get(size);
                    int iE = a2.a.e(e1Var.f1337c.X);
                    if (e1Var.f1335a == 2 && iE != 2) {
                        p pVar = e1Var.f1337c.f1448a0;
                        this.f1353e = false;
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h() {
        for (e1 e1Var : this.f1350b) {
            if (e1Var.f1336b == 2) {
                e1Var.c(a2.a.d(e1Var.f1337c.D().getVisibility()), 1);
            }
        }
    }
}
