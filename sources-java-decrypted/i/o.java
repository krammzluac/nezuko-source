package i;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import r2.a1;
import r2.b1;

/* JADX INFO: loaded from: classes.dex */
public class o implements m2.a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f5076y = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f5078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m f5081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f5082f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f5083g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5084h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f5085i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f5086j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5087k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f5089m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Drawable f5090n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f5091o;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public q f5098v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f5100x;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5088l = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f5092p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f5093q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f5094r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f5095s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ArrayList f5096t = new ArrayList();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final CopyOnWriteArrayList f5097u = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f5099w = false;

    public o(Context context) {
        Resources resources;
        int identifier;
        boolean z = false;
        this.f5077a = context;
        Resources resources2 = context.getResources();
        this.f5078b = resources2;
        this.f5082f = new ArrayList();
        this.f5083g = new ArrayList();
        this.f5084h = true;
        this.f5085i = new ArrayList();
        this.f5086j = new ArrayList();
        this.f5087k = true;
        if (resources2.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = b1.f7827a;
            if (Build.VERSION.SDK_INT < 28 ? !((identifier = (resources = context.getResources()).getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android")) == 0 || !resources.getBoolean(identifier)) : a1.b(viewConfiguration)) {
                z = true;
            }
        }
        this.f5080d = z;
    }

    public final q a(int i9, int i10, int i11, CharSequence charSequence) {
        int i12;
        int i13 = ((-65536) & i11) >> 16;
        if (i13 < 0 || i13 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i14 = (f5076y[i13] << 16) | (65535 & i11);
        q qVar = new q(this, i9, i10, i11, i14, charSequence, this.f5088l);
        ArrayList arrayList = this.f5082f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((q) arrayList.get(size)).f5107d <= i14) {
                i12 = size + 1;
                arrayList.add(i12, qVar);
                p(true);
                return qVar;
            }
        }
        i12 = 0;
        arrayList.add(i12, qVar);
        p(true);
        return qVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i9) {
        return a(0, 0, 0, this.f5078b.getString(i9));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i9, int i10, int i11, ComponentName componentName, Intent[] intentArr, Intent intent, int i12, MenuItem[] menuItemArr) {
        int i13;
        PackageManager packageManager = this.f5077a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i12 & 1) == 0) {
            removeGroup(i9);
        }
        for (int i14 = 0; i14 < size; i14++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i14);
            int i15 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i15 < 0 ? intent : intentArr[i15]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            q qVarA = a(i9, i10, i11, resolveInfo.loadLabel(packageManager));
            qVarA.setIcon(resolveInfo.loadIcon(packageManager));
            qVarA.f5110g = intent2;
            if (menuItemArr != null && (i13 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i13] = qVarA;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i9) {
        return addSubMenu(0, 0, 0, this.f5078b.getString(i9));
    }

    public final void b(c0 c0Var, Context context) {
        this.f5097u.add(new WeakReference(c0Var));
        c0Var.e(context, this);
        this.f5087k = true;
    }

    public final void c(boolean z) {
        if (this.f5095s) {
            return;
        }
        this.f5095s = true;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f5097u;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            c0 c0Var = (c0) weakReference.get();
            if (c0Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                c0Var.a(this, z);
            }
        }
        this.f5095s = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        q qVar = this.f5098v;
        if (qVar != null) {
            d(qVar);
        }
        this.f5082f.clear();
        p(true);
    }

    public final void clearHeader() {
        this.f5090n = null;
        this.f5089m = null;
        this.f5091o = null;
        p(false);
    }

    @Override // android.view.Menu
    public final void close() {
        c(true);
    }

    public boolean d(q qVar) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f5097u;
        boolean zC = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f5098v == qVar) {
            w();
            for (WeakReference weakReference : copyOnWriteArrayList) {
                c0 c0Var = (c0) weakReference.get();
                if (c0Var != null) {
                    zC = c0Var.c(qVar);
                    if (zC) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            v();
            if (zC) {
                this.f5098v = null;
            }
        }
        return zC;
    }

    public boolean e(o oVar, MenuItem menuItem) {
        m mVar = this.f5081e;
        return mVar != null && mVar.m(oVar, menuItem);
    }

    public boolean f(q qVar) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f5097u;
        boolean zG = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        w();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            c0 c0Var = (c0) weakReference.get();
            if (c0Var != null) {
                zG = c0Var.g(qVar);
                if (zG) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        v();
        if (zG) {
            this.f5098v = qVar;
        }
        return zG;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i9) {
        MenuItem menuItemFindItem;
        ArrayList arrayList = this.f5082f;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            q qVar = (q) arrayList.get(i10);
            if (qVar.f5104a == i9) {
                return qVar;
            }
            if (qVar.hasSubMenu() && (menuItemFindItem = qVar.f5118o.findItem(i9)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public final q g(int i9, KeyEvent keyEvent) {
        ArrayList arrayList = this.f5096t;
        arrayList.clear();
        h(arrayList, i9, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (q) arrayList.get(0);
        }
        boolean zN = n();
        for (int i10 = 0; i10 < size; i10++) {
            q qVar = (q) arrayList.get(i10);
            char c9 = zN ? qVar.f5113j : qVar.f5111h;
            char[] cArr = keyData.meta;
            if ((c9 == cArr[0] && (metaState & 2) == 0) || ((c9 == cArr[2] && (metaState & 2) != 0) || (zN && c9 == '\b' && i9 == 67))) {
                return qVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i9) {
        return (MenuItem) this.f5082f.get(i9);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0069  */
    public final void h(ArrayList arrayList, int i9, KeyEvent keyEvent) {
        boolean zN = n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i9 == 67) {
            ArrayList arrayList2 = this.f5082f;
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                q qVar = (q) arrayList2.get(i10);
                if (qVar.hasSubMenu()) {
                    qVar.f5118o.h(arrayList, i9, keyEvent);
                }
                char c9 = zN ? qVar.f5113j : qVar.f5111h;
                if ((modifiers & 69647) == ((zN ? qVar.f5114k : qVar.f5112i) & 69647) && c9 != 0) {
                    char[] cArr = keyData.meta;
                    if (c9 != cArr[0] && c9 != cArr[2]) {
                        if (zN && c9 == '\b') {
                            if (i9 == 67) {
                            }
                        }
                    }
                    if (qVar.isEnabled()) {
                        arrayList.add(qVar);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.f5100x) {
            return true;
        }
        ArrayList arrayList = this.f5082f;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            if (((q) arrayList.get(i9)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i() {
        ArrayList arrayListL = l();
        if (this.f5087k) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f5097u;
            boolean zD = false;
            for (WeakReference weakReference : copyOnWriteArrayList) {
                c0 c0Var = (c0) weakReference.get();
                if (c0Var == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zD |= c0Var.d();
                }
            }
            ArrayList arrayList = this.f5085i;
            ArrayList arrayList2 = this.f5086j;
            arrayList.clear();
            arrayList2.clear();
            if (zD) {
                int size = arrayListL.size();
                for (int i9 = 0; i9 < size; i9++) {
                    q qVar = (q) arrayListL.get(i9);
                    if (qVar.f()) {
                        arrayList.add(qVar);
                    } else {
                        arrayList2.add(qVar);
                    }
                }
            } else {
                arrayList2.addAll(l());
            }
            this.f5087k = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i9, KeyEvent keyEvent) {
        return g(i9, keyEvent) != null;
    }

    public String j() {
        return "android:menu:actionviewstates";
    }

    public o k() {
        return this;
    }

    public final ArrayList l() {
        boolean z = this.f5084h;
        ArrayList arrayList = this.f5083g;
        if (!z) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f5082f;
        int size = arrayList2.size();
        for (int i9 = 0; i9 < size; i9++) {
            q qVar = (q) arrayList2.get(i9);
            if (qVar.isVisible()) {
                arrayList.add(qVar);
            }
        }
        this.f5084h = false;
        this.f5087k = true;
        return arrayList;
    }

    public boolean m() {
        return this.f5099w;
    }

    public boolean n() {
        return this.f5079c;
    }

    public boolean o() {
        return this.f5080d;
    }

    public final void p(boolean z) {
        if (this.f5092p) {
            this.f5093q = true;
            if (z) {
                this.f5094r = true;
                return;
            }
            return;
        }
        if (z) {
            this.f5084h = true;
            this.f5087k = true;
        }
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f5097u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        w();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            c0 c0Var = (c0) weakReference.get();
            if (c0Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                c0Var.h();
            }
        }
        v();
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i9, int i10) {
        return q(findItem(i9), null, i10);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i9, KeyEvent keyEvent, int i10) {
        q qVarG = g(i9, keyEvent);
        boolean zQ = qVarG != null ? q(qVarG, null, i10) : false;
        if ((i10 & 2) != 0) {
            c(true);
        }
        return zQ;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0018  */
    /* JADX WARN: Code duplicated, block: B:32:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x005f A[PHI: r1
      0x005f: PHI (r1v12 boolean) = (r1v10 boolean), (r1v9 boolean), (r1v13 boolean) binds: [B:68:0x00ce, B:43:0x006f, B:36:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:45:0x0072  */
    /* JADX WARN: Code duplicated, block: B:47:0x0076  */
    /* JADX WARN: Code duplicated, block: B:50:0x007f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00ae A[SYNTHETIC] */
    public final boolean q(MenuItem menuItem, c0 c0Var, int i9) {
        r rVar;
        boolean zExpandActionView;
        r rVar2;
        boolean z;
        i0 i0Var;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList;
        c0 c0Var2;
        q qVar = (q) menuItem;
        boolean zJ = false;
        if (qVar == null || !qVar.isEnabled()) {
            return false;
        }
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = qVar.f5119p;
        if (onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(qVar)) {
            o oVar = qVar.f5117n;
            if (oVar.e(oVar, qVar)) {
                zExpandActionView = true;
            } else {
                Intent intent = qVar.f5110g;
                if (intent != null) {
                    try {
                        oVar.f5077a.startActivity(intent);
                    } catch (ActivityNotFoundException e9) {
                        Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e9);
                        rVar = qVar.A;
                        if (rVar == null) {
                        }
                        zExpandActionView = false;
                        rVar2 = qVar.A;
                        if (rVar2 == null) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (qVar.e()) {
                            zExpandActionView |= qVar.expandActionView();
                            if (zExpandActionView) {
                                c(true);
                            }
                        } else if (qVar.hasSubMenu()) {
                            if ((i9 & 4) == 0) {
                                c(false);
                            }
                            if (!qVar.hasSubMenu()) {
                                i0 i0Var2 = new i0(this.f5077a, this, qVar);
                                qVar.f5118o = i0Var2;
                                i0Var2.setHeaderTitle(qVar.f5108e);
                            }
                            i0Var = qVar.f5118o;
                            if (z) {
                                rVar2.f5130b.getClass();
                                rVar2.f5129a.onPrepareSubMenu(i0Var);
                            }
                            copyOnWriteArrayList = this.f5097u;
                            if (!copyOnWriteArrayList.isEmpty()) {
                                if (c0Var != null) {
                                }
                                for (WeakReference weakReference : copyOnWriteArrayList) {
                                    c0Var2 = (c0) weakReference.get();
                                    if (c0Var2 == null) {
                                        copyOnWriteArrayList.remove(weakReference);
                                    } else if (!zJ) {
                                        zJ = c0Var2.j(i0Var);
                                    }
                                }
                            }
                            zExpandActionView |= zJ;
                            if (!zExpandActionView) {
                                c(true);
                            }
                        } else {
                            if ((i9 & 4) == 0) {
                                c(false);
                            }
                            if (!qVar.hasSubMenu()) {
                                i0 i0Var3 = new i0(this.f5077a, this, qVar);
                                qVar.f5118o = i0Var3;
                                i0Var3.setHeaderTitle(qVar.f5108e);
                            }
                            i0Var = qVar.f5118o;
                            if (z) {
                                rVar2.f5130b.getClass();
                                rVar2.f5129a.onPrepareSubMenu(i0Var);
                            }
                            copyOnWriteArrayList = this.f5097u;
                            if (!copyOnWriteArrayList.isEmpty()) {
                                zJ = c0Var != null ? c0Var.j(i0Var) : false;
                                while (r8.hasNext()) {
                                    c0Var2 = (c0) weakReference.get();
                                    if (c0Var2 == null) {
                                        copyOnWriteArrayList.remove(weakReference);
                                    } else if (!zJ) {
                                        zJ = c0Var2.j(i0Var);
                                    }
                                }
                            }
                            zExpandActionView |= zJ;
                            if (!zExpandActionView) {
                                c(true);
                            }
                        }
                        return zExpandActionView;
                    }
                    zExpandActionView = true;
                } else {
                    rVar = qVar.A;
                    if (rVar == null && rVar.f5129a.onPerformDefaultAction()) {
                        zExpandActionView = true;
                    } else {
                        zExpandActionView = false;
                    }
                }
            }
        } else {
            zExpandActionView = true;
        }
        rVar2 = qVar.A;
        if (rVar2 == null && rVar2.f5129a.hasSubMenu()) {
            z = true;
        } else {
            z = false;
        }
        if (qVar.e()) {
            zExpandActionView |= qVar.expandActionView();
            if (zExpandActionView) {
                c(true);
            }
        } else if (qVar.hasSubMenu() || z) {
            if ((i9 & 4) == 0) {
                c(false);
            }
            if (!qVar.hasSubMenu()) {
                i0 i0Var4 = new i0(this.f5077a, this, qVar);
                qVar.f5118o = i0Var4;
                i0Var4.setHeaderTitle(qVar.f5108e);
            }
            i0Var = qVar.f5118o;
            if (z) {
                rVar2.f5130b.getClass();
                rVar2.f5129a.onPrepareSubMenu(i0Var);
            }
            copyOnWriteArrayList = this.f5097u;
            if (!copyOnWriteArrayList.isEmpty()) {
                if (c0Var != null) {
                }
                while (r8.hasNext()) {
                    c0Var2 = (c0) weakReference.get();
                    if (c0Var2 == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else if (!zJ) {
                        zJ = c0Var2.j(i0Var);
                    }
                }
            }
            zExpandActionView |= zJ;
            if (!zExpandActionView) {
                c(true);
            }
        } else if ((i9 & 1) == 0) {
            c(true);
        }
        return zExpandActionView;
    }

    public final void r(c0 c0Var) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f5097u;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            c0 c0Var2 = (c0) weakReference.get();
            if (c0Var2 == null || c0Var2 == c0Var) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i9) {
        ArrayList arrayList = this.f5082f;
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                i11 = -1;
                break;
            } else if (((q) arrayList.get(i11)).f5105b == i9) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 >= 0) {
            int size2 = arrayList.size() - i11;
            while (true) {
                int i12 = i10 + 1;
                if (i10 >= size2 || ((q) arrayList.get(i11)).f5105b != i9) {
                    break;
                }
                if (i11 >= 0) {
                    ArrayList arrayList2 = this.f5082f;
                    if (i11 < arrayList2.size()) {
                        arrayList2.remove(i11);
                    }
                }
                i10 = i12;
            }
            p(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i9) {
        ArrayList arrayList = this.f5082f;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            } else if (((q) arrayList.get(i10)).f5104a == i9) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 >= 0) {
            ArrayList arrayList2 = this.f5082f;
            if (i10 >= arrayList2.size()) {
                return;
            }
            arrayList2.remove(i10);
            p(true);
        }
    }

    public final void s(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(j());
        int size = this.f5082f.size();
        for (int i9 = 0; i9 < size; i9++) {
            MenuItem item = getItem(i9);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((i0) item.getSubMenu()).s(bundle);
            }
        }
        int i10 = bundle.getInt("android:menu:expandedactionview");
        if (i10 <= 0 || (menuItemFindItem = findItem(i10)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i9, boolean z, boolean z8) {
        ArrayList arrayList = this.f5082f;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            q qVar = (q) arrayList.get(i10);
            if (qVar.f5105b == i9) {
                qVar.f5127x = (qVar.f5127x & (-5)) | (z8 ? 4 : 0);
                qVar.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.f5099w = z;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i9, boolean z) {
        ArrayList arrayList = this.f5082f;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            q qVar = (q) arrayList.get(i10);
            if (qVar.f5105b == i9) {
                qVar.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i9, boolean z) {
        ArrayList arrayList = this.f5082f;
        int size = arrayList.size();
        boolean z8 = false;
        for (int i10 = 0; i10 < size; i10++) {
            q qVar = (q) arrayList.get(i10);
            if (qVar.f5105b == i9) {
                int i11 = qVar.f5127x;
                int i12 = (i11 & (-9)) | (z ? 0 : 8);
                qVar.f5127x = i12;
                if (i11 != i12) {
                    z8 = true;
                }
            }
        }
        if (z8) {
            p(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f5079c = z;
        p(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f5082f.size();
    }

    public final void t(Bundle bundle) {
        int size = this.f5082f.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i9 = 0; i9 < size; i9++) {
            MenuItem item = getItem(i9);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((i0) item.getSubMenu()).t(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(j(), sparseArray);
        }
    }

    public final void u(int i9, CharSequence charSequence, int i10, Drawable drawable, View view) {
        Resources resources = this.f5078b;
        if (view != null) {
            this.f5091o = view;
            this.f5089m = null;
            this.f5090n = null;
        } else {
            if (i9 > 0) {
                this.f5089m = resources.getText(i9);
            } else if (charSequence != null) {
                this.f5089m = charSequence;
            }
            if (i10 > 0) {
                Context context = this.f5077a;
                Object obj = i2.h.f5223a;
                this.f5090n = i2.c.b(context, i10);
            } else if (drawable != null) {
                this.f5090n = drawable;
            }
            this.f5091o = null;
        }
        p(false);
    }

    public final void v() {
        this.f5092p = false;
        if (this.f5093q) {
            this.f5093q = false;
            p(this.f5094r);
        }
    }

    public final void w() {
        if (this.f5092p) {
            return;
        }
        this.f5092p = true;
        this.f5093q = false;
        this.f5094r = false;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i9, int i10, int i11, int i12) {
        return a(i9, i10, i11, this.f5078b.getString(i12));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i9, int i10, int i11, int i12) {
        return addSubMenu(i9, i10, i11, this.f5078b.getString(i12));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i9, int i10, int i11, CharSequence charSequence) {
        return a(i9, i10, i11, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i9, int i10, int i11, CharSequence charSequence) {
        q qVarA = a(i9, i10, i11, charSequence);
        i0 i0Var = new i0(this.f5077a, this, qVarA);
        qVarA.f5118o = i0Var;
        i0Var.setHeaderTitle(qVarA.f5108e);
        return i0Var;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }
}
