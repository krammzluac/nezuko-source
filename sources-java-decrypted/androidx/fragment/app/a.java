package androidx.fragment.app;

import android.util.Log;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1286g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1287h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f1288i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1289j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f1290k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1291l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f1292m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList f1293n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList f1294o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1295p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final k0 f1296q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1297r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1298s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f1299t;

    public a(a aVar) {
        aVar.f1296q.E();
        t tVar = aVar.f1296q.f1390t;
        if (tVar != null) {
            tVar.A.getClassLoader();
        }
        this.f1280a = new ArrayList();
        this.f1287h = true;
        this.f1295p = false;
        for (s0 s0Var : aVar.f1280a) {
            ArrayList arrayList = this.f1280a;
            s0 s0Var2 = new s0();
            s0Var2.f1473a = s0Var.f1473a;
            s0Var2.f1474b = s0Var.f1474b;
            s0Var2.f1475c = s0Var.f1475c;
            s0Var2.f1476d = s0Var.f1476d;
            s0Var2.f1477e = s0Var.f1477e;
            s0Var2.f1478f = s0Var.f1478f;
            s0Var2.f1479g = s0Var.f1479g;
            s0Var2.f1480h = s0Var.f1480h;
            s0Var2.f1481i = s0Var.f1481i;
            arrayList.add(s0Var2);
        }
        this.f1281b = aVar.f1281b;
        this.f1282c = aVar.f1282c;
        this.f1283d = aVar.f1283d;
        this.f1284e = aVar.f1284e;
        this.f1285f = aVar.f1285f;
        this.f1286g = aVar.f1286g;
        this.f1287h = aVar.f1287h;
        this.f1288i = aVar.f1288i;
        this.f1291l = aVar.f1291l;
        this.f1292m = aVar.f1292m;
        this.f1289j = aVar.f1289j;
        this.f1290k = aVar.f1290k;
        if (aVar.f1293n != null) {
            ArrayList arrayList2 = new ArrayList();
            this.f1293n = arrayList2;
            arrayList2.addAll(aVar.f1293n);
        }
        if (aVar.f1294o != null) {
            ArrayList arrayList3 = new ArrayList();
            this.f1294o = arrayList3;
            arrayList3.addAll(aVar.f1294o);
        }
        this.f1295p = aVar.f1295p;
        this.f1298s = -1;
        this.f1299t = false;
        this.f1296q = aVar.f1296q;
        this.f1297r = aVar.f1297r;
        this.f1298s = aVar.f1298s;
        this.f1299t = aVar.f1299t;
    }

    @Override // androidx.fragment.app.h0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f1286g) {
            return true;
        }
        k0 k0Var = this.f1296q;
        if (k0Var.f1374d == null) {
            k0Var.f1374d = new ArrayList();
        }
        k0Var.f1374d.add(this);
        return true;
    }

    public final void b(s0 s0Var) {
        this.f1280a.add(s0Var);
        s0Var.f1476d = this.f1281b;
        s0Var.f1477e = this.f1282c;
        s0Var.f1478f = this.f1283d;
        s0Var.f1479g = this.f1284e;
    }

    public final void c(int i9) {
        if (this.f1286g) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i9);
            }
            int size = this.f1280a.size();
            for (int i10 = 0; i10 < size; i10++) {
                s0 s0Var = (s0) this.f1280a.get(i10);
                r rVar = s0Var.f1474b;
                if (rVar != null) {
                    rVar.J += i9;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "Bump nesting of " + s0Var.f1474b + " to " + s0Var.f1474b.J);
                    }
                }
            }
        }
    }

    public final int d(boolean z) {
        if (this.f1297r) {
            throw new IllegalStateException("commit already called");
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new c1());
            f("  ", printWriter, true);
            printWriter.close();
        }
        this.f1297r = true;
        boolean z8 = this.f1286g;
        k0 k0Var = this.f1296q;
        this.f1298s = z8 ? k0Var.f1379i.getAndIncrement() : -1;
        k0Var.v(this, z);
        return this.f1298s;
    }

    public final void e(int i9, r rVar, String str, int i10) {
        String str2 = rVar.f1451d0;
        if (str2 != null) {
            e3.c.d(rVar, str2);
        }
        Class<?> cls = rVar.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = rVar.Q;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + rVar + ": was " + rVar.Q + " now " + str);
            }
            rVar.Q = str;
        }
        if (i9 != 0) {
            if (i9 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + rVar + " with tag " + str + " to container view with no id");
            }
            int i11 = rVar.O;
            if (i11 != 0 && i11 != i9) {
                throw new IllegalStateException("Can't change container ID of fragment " + rVar + ": was " + rVar.O + " now " + i9);
            }
            rVar.O = i9;
            rVar.P = i9;
        }
        b(new s0(i10, rVar));
        rVar.K = this.f1296q;
    }

    public final void f(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f1288i);
            printWriter.print(" mIndex=");
            printWriter.print(this.f1298s);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f1297r);
            if (this.f1285f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f1285f));
            }
            if (this.f1281b != 0 || this.f1282c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1281b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1282c));
            }
            if (this.f1283d != 0 || this.f1284e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1283d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1284e));
            }
            if (this.f1289j != 0 || this.f1290k != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f1289j));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f1290k);
            }
            if (this.f1291l != 0 || this.f1292m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f1291l));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f1292m);
            }
        }
        if (this.f1280a.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f1280a.size();
        for (int i9 = 0; i9 < size; i9++) {
            s0 s0Var = (s0) this.f1280a.get(i9);
            switch (s0Var.f1473a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case NezukoMenu.$stable /* 8 */:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + s0Var.f1473a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i9);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(s0Var.f1474b);
            if (z) {
                if (s0Var.f1476d != 0 || s0Var.f1477e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(s0Var.f1476d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(s0Var.f1477e));
                }
                if (s0Var.f1478f != 0 || s0Var.f1479g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(s0Var.f1478f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(s0Var.f1479g));
                }
            }
        }
    }

    public final void g(r rVar) {
        k0 k0Var;
        if (rVar == null || (k0Var = rVar.K) == null || k0Var == this.f1296q) {
            b(new s0(8, rVar));
            return;
        }
        throw new IllegalStateException("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment " + rVar.toString() + " is already attached to a FragmentManager.");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f1298s >= 0) {
            sb.append(" #");
            sb.append(this.f1298s);
        }
        if (this.f1288i != null) {
            sb.append(" ");
            sb.append(this.f1288i);
        }
        sb.append("}");
        return sb.toString();
    }

    public a(k0 k0Var) {
        k0Var.E();
        t tVar = k0Var.f1390t;
        if (tVar != null) {
            tVar.A.getClassLoader();
        }
        this.f1280a = new ArrayList();
        this.f1287h = true;
        this.f1295p = false;
        this.f1298s = -1;
        this.f1299t = false;
        this.f1296q = k0Var;
    }
}
