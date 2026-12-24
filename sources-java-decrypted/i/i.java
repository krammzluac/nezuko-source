package i;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.nezukosamp.game.R;
import j.m2;
import j.n2;
import j.q2;
import j.x1;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public final class i extends x implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public final e B;
    public final f C;
    public View G;
    public View H;
    public int I;
    public boolean J;
    public boolean K;
    public int L;
    public int M;
    public boolean O;
    public b0 P;
    public ViewTreeObserver Q;
    public PopupWindow.OnDismissListener R;
    public boolean S;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Context f5056t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f5057u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f5058v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f5059w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f5060x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Handler f5061y;
    public final ArrayList z = new ArrayList();
    public final ArrayList A = new ArrayList();
    public final d.g0 D = new d.g0(2, this);
    public int E = 0;
    public int F = 0;
    public boolean N = false;

    public i(Context context, View view, int i9, int i10, boolean z) {
        int i11 = 0;
        this.B = new e(i11, this);
        this.C = new f(i11, this);
        this.f5056t = context;
        this.G = view;
        this.f5058v = i9;
        this.f5059w = i10;
        this.f5060x = z;
        WeakHashMap weakHashMap = y0.f7923a;
        this.I = r2.i0.d(view) != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f5057u = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f5061y = new Handler();
    }

    @Override // i.c0
    public final void a(o oVar, boolean z) {
        int i9;
        ArrayList arrayList = this.A;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            } else if (oVar == ((h) arrayList.get(i10)).f5048b) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 < 0) {
            return;
        }
        int i11 = i10 + 1;
        if (i11 < arrayList.size()) {
            ((h) arrayList.get(i11)).f5048b.c(false);
        }
        h hVar = (h) arrayList.remove(i10);
        hVar.f5048b.r(this);
        boolean z8 = this.S;
        q2 q2Var = hVar.f5047a;
        if (z8) {
            if (Build.VERSION.SDK_INT >= 23) {
                m2.b(q2Var.R, null);
            } else {
                q2Var.getClass();
            }
            q2Var.R.setAnimationStyle(0);
        }
        q2Var.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            i9 = ((h) arrayList.get(size2 - 1)).f5049c;
        } else {
            View view = this.G;
            WeakHashMap weakHashMap = y0.f7923a;
            i9 = r2.i0.d(view) == 1 ? 0 : 1;
        }
        this.I = i9;
        if (size2 != 0) {
            if (z) {
                ((h) arrayList.get(0)).f5048b.c(false);
                return;
            }
            return;
        }
        dismiss();
        b0 b0Var = this.P;
        if (b0Var != null) {
            b0Var.a(oVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.Q;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.Q.removeGlobalOnLayoutListener(this.B);
            }
            this.Q = null;
        }
        this.H.removeOnAttachStateChangeListener(this.C);
        this.R.onDismiss();
    }

    @Override // i.g0
    public final boolean b() {
        ArrayList arrayList = this.A;
        return arrayList.size() > 0 && ((h) arrayList.get(0)).f5047a.R.isShowing();
    }

    @Override // i.c0
    public final boolean d() {
        return false;
    }

    @Override // i.g0
    public final void dismiss() {
        ArrayList arrayList = this.A;
        int size = arrayList.size();
        if (size > 0) {
            h[] hVarArr = (h[]) arrayList.toArray(new h[size]);
            for (int i9 = size - 1; i9 >= 0; i9--) {
                h hVar = hVarArr[i9];
                if (hVar.f5047a.R.isShowing()) {
                    hVar.f5047a.dismiss();
                }
            }
        }
    }

    @Override // i.c0
    public final void f(b0 b0Var) {
        this.P = b0Var;
    }

    @Override // i.c0
    public final void h() {
        Iterator it = this.A.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((h) it.next()).f5047a.f5382u.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((l) adapter).notifyDataSetChanged();
        }
    }

    @Override // i.g0
    public final x1 i() {
        ArrayList arrayList = this.A;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((h) arrayList.get(arrayList.size() - 1)).f5047a.f5382u;
    }

    @Override // i.c0
    public final boolean j(i0 i0Var) {
        for (h hVar : this.A) {
            if (i0Var == hVar.f5048b) {
                hVar.f5047a.f5382u.requestFocus();
                return true;
            }
        }
        if (!i0Var.hasVisibleItems()) {
            return false;
        }
        l(i0Var);
        b0 b0Var = this.P;
        if (b0Var != null) {
            b0Var.d(i0Var);
        }
        return true;
    }

    @Override // i.g0
    public final void k() {
        if (b()) {
            return;
        }
        ArrayList arrayList = this.z;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            v((o) it.next());
        }
        arrayList.clear();
        View view = this.G;
        this.H = view;
        if (view != null) {
            boolean z = this.Q == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.Q = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.B);
            }
            this.H.addOnAttachStateChangeListener(this.C);
        }
    }

    @Override // i.x
    public final void l(o oVar) {
        oVar.b(this, this.f5056t);
        if (b()) {
            v(oVar);
        } else {
            this.z.add(oVar);
        }
    }

    @Override // i.x
    public final void n(View view) {
        if (this.G != view) {
            this.G = view;
            int i9 = this.E;
            WeakHashMap weakHashMap = y0.f7923a;
            this.F = Gravity.getAbsoluteGravity(i9, r2.i0.d(view));
        }
    }

    @Override // i.x
    public final void o(boolean z) {
        this.N = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        h hVar;
        ArrayList arrayList = this.A;
        int size = arrayList.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                hVar = null;
                break;
            }
            hVar = (h) arrayList.get(i9);
            if (!hVar.f5047a.R.isShowing()) {
                break;
            } else {
                i9++;
            }
        }
        if (hVar != null) {
            hVar.f5048b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i9, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i9 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // i.x
    public final void p(int i9) {
        if (this.E != i9) {
            this.E = i9;
            View view = this.G;
            WeakHashMap weakHashMap = y0.f7923a;
            this.F = Gravity.getAbsoluteGravity(i9, r2.i0.d(view));
        }
    }

    @Override // i.x
    public final void q(int i9) {
        this.J = true;
        this.L = i9;
    }

    @Override // i.x
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.R = onDismissListener;
    }

    @Override // i.x
    public final void s(boolean z) {
        this.O = z;
    }

    @Override // i.x
    public final void t(int i9) {
        this.K = true;
        this.M = i9;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x00f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:53:0x0108  */
    /* JADX WARN: Code duplicated, block: B:56:0x0112  */
    /* JADX WARN: Code duplicated, block: B:67:0x0155  */
    /* JADX WARN: Code duplicated, block: B:68:0x0157  */
    /* JADX WARN: Code duplicated, block: B:71:0x015f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0164  */
    /* JADX WARN: Code duplicated, block: B:74:0x0177  */
    /* JADX WARN: Code duplicated, block: B:75:0x018d  */
    /* JADX WARN: Code duplicated, block: B:79:0x019e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a6 A[PHI: r5
      0x01a6: PHI (r5v14 int) = (r5v5 int), (r5v15 int) binds: [B:83:0x01a8, B:81:0x01a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x01a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:88:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d4  */
    public final void v(o oVar) {
        h hVar;
        View childAt;
        Rect rect;
        Rect rect2;
        int i9;
        j.e0 e0Var;
        int i10;
        int i11;
        boolean z;
        int[] iArr;
        int[] iArr2;
        char c9;
        int i12;
        int i13;
        int width;
        Method method;
        MenuItem item;
        l lVar;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.f5056t;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        l lVar2 = new l(oVar, layoutInflaterFrom, this.f5060x, R.layout.abc_cascading_menu_item_layout);
        if (!b() && this.N) {
            lVar2.f5072u = true;
        } else if (b()) {
            lVar2.f5072u = x.u(oVar);
        }
        int iM = x.m(lVar2, context, this.f5057u);
        q2 q2Var = new q2(context, null, this.f5058v, this.f5059w);
        q2Var.V = this.D;
        q2Var.H = this;
        q2Var.R.setOnDismissListener(this);
        q2Var.G = this.G;
        q2Var.D = this.F;
        q2Var.Q = true;
        q2Var.R.setFocusable(true);
        q2Var.R.setInputMethodMode(2);
        q2Var.o(lVar2);
        q2Var.r(iM);
        q2Var.D = this.F;
        ArrayList arrayList = this.A;
        if (arrayList.size() > 0) {
            hVar = (h) arrayList.get(arrayList.size() - 1);
            o oVar2 = hVar.f5048b;
            int size = oVar2.f5082f.size();
            int i14 = 0;
            while (true) {
                if (i14 >= size) {
                    item = null;
                    break;
                }
                item = oVar2.getItem(i14);
                if (item.hasSubMenu() && oVar == item.getSubMenu()) {
                    break;
                } else {
                    i14++;
                }
            }
            if (item == null) {
                childAt = null;
            } else {
                x1 x1Var = hVar.f5047a.f5382u;
                ListAdapter adapter = x1Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    lVar = (l) headerViewListAdapter.getWrappedAdapter();
                } else {
                    lVar = (l) adapter;
                    headersCount = 0;
                }
                int count = lVar.getCount();
                int i15 = 0;
                while (true) {
                    if (i15 >= count) {
                        i15 = -1;
                        break;
                    } else if (item == lVar.getItem(i15)) {
                        break;
                    } else {
                        i15++;
                    }
                }
                if (i15 != -1 && (firstVisiblePosition = (i15 + headersCount) - x1Var.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < x1Var.getChildCount()) {
                    childAt = x1Var.getChildAt(firstVisiblePosition);
                }
            }
            if (childAt != null) {
                i9 = Build.VERSION.SDK_INT;
                e0Var = q2Var.R;
                if (i9 <= 28) {
                    method = q2.W;
                    if (method != null) {
                        try {
                            method.invoke(e0Var, Boolean.FALSE);
                        } catch (Exception unused) {
                            Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                        }
                    }
                } else {
                    n2.a(e0Var, false);
                }
                i10 = Build.VERSION.SDK_INT;
                if (i10 >= 23) {
                    m2.a(q2Var.R, null);
                }
                x1 x1Var2 = ((h) arrayList.get(arrayList.size() - 1)).f5047a.f5382u;
                int[] iArr3 = new int[2];
                x1Var2.getLocationOnScreen(iArr3);
                Rect rect3 = new Rect();
                this.H.getWindowVisibleDisplayFrame(rect3);
                i11 = (this.I == 1 ? iArr3[0] - iM >= 0 : (x1Var2.getWidth() + iArr3[0]) + iM > rect3.right) ? 0 : 1;
                if (i11 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                this.I = i11;
                if (i10 >= 26) {
                    q2Var.G = childAt;
                    i13 = 0;
                    i12 = 0;
                } else {
                    iArr = new int[2];
                    this.G.getLocationOnScreen(iArr);
                    iArr2 = new int[2];
                    childAt.getLocationOnScreen(iArr2);
                    if ((this.F & 7) == 5) {
                        c9 = 0;
                        iArr[0] = this.G.getWidth() + iArr[0];
                        iArr2[0] = childAt.getWidth() + iArr2[0];
                    } else {
                        c9 = 0;
                    }
                    i12 = iArr2[c9] - iArr[c9];
                    i13 = iArr2[1] - iArr[1];
                }
                if ((this.F & 5) == 5) {
                    if (z) {
                        width = i12 + iM;
                    } else {
                        iM = childAt.getWidth();
                        width = i12 - iM;
                    }
                } else if (z) {
                    width = i12 + childAt.getWidth();
                } else {
                    width = i12 - iM;
                }
                q2Var.f5385x = width;
                q2Var.C = true;
                q2Var.B = true;
                q2Var.n(i13);
            } else {
                if (this.J) {
                    q2Var.f5385x = this.L;
                }
                if (this.K) {
                    q2Var.n(this.M);
                }
                rect = this.f5139s;
                if (rect != null) {
                    rect2 = new Rect(rect);
                } else {
                    rect2 = null;
                }
                q2Var.P = rect2;
            }
            arrayList.add(new h(q2Var, oVar, this.I));
            q2Var.k();
            x1 x1Var3 = q2Var.f5382u;
            x1Var3.setOnKeyListener(this);
            if (hVar == null || !this.O || oVar.f5089m == null) {
                return;
            }
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) x1Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(oVar.f5089m);
            x1Var3.addHeaderView(frameLayout, null, false);
            q2Var.k();
            return;
        }
        hVar = null;
        childAt = null;
        if (childAt != null) {
            i9 = Build.VERSION.SDK_INT;
            e0Var = q2Var.R;
            if (i9 <= 28) {
                method = q2.W;
                if (method != null) {
                    method.invoke(e0Var, Boolean.FALSE);
                }
            } else {
                n2.a(e0Var, false);
            }
            i10 = Build.VERSION.SDK_INT;
            if (i10 >= 23) {
                m2.a(q2Var.R, null);
            }
            x1 x1Var4 = ((h) arrayList.get(arrayList.size() - 1)).f5047a.f5382u;
            int[] iArr4 = new int[2];
            x1Var4.getLocationOnScreen(iArr4);
            Rect rect4 = new Rect();
            this.H.getWindowVisibleDisplayFrame(rect4);
            if (this.I == 1) {
            }
            if (i11 == 1) {
                z = true;
            } else {
                z = false;
            }
            this.I = i11;
            if (i10 >= 26) {
                q2Var.G = childAt;
                i13 = 0;
                i12 = 0;
            } else {
                iArr = new int[2];
                this.G.getLocationOnScreen(iArr);
                iArr2 = new int[2];
                childAt.getLocationOnScreen(iArr2);
                if ((this.F & 7) == 5) {
                    c9 = 0;
                    iArr[0] = this.G.getWidth() + iArr[0];
                    iArr2[0] = childAt.getWidth() + iArr2[0];
                } else {
                    c9 = 0;
                }
                i12 = iArr2[c9] - iArr[c9];
                i13 = iArr2[1] - iArr[1];
            }
            if ((this.F & 5) == 5) {
                if (z) {
                    width = i12 + iM;
                } else {
                    iM = childAt.getWidth();
                    width = i12 - iM;
                }
            } else if (z) {
                width = i12 + childAt.getWidth();
            } else {
                width = i12 - iM;
            }
            q2Var.f5385x = width;
            q2Var.C = true;
            q2Var.B = true;
            q2Var.n(i13);
        } else {
            if (this.J) {
                q2Var.f5385x = this.L;
            }
            if (this.K) {
                q2Var.n(this.M);
            }
            rect = this.f5139s;
            if (rect != null) {
                rect2 = new Rect(rect);
            } else {
                rect2 = null;
            }
            q2Var.P = rect2;
        }
        arrayList.add(new h(q2Var, oVar, this.I));
        q2Var.k();
        x1 x1Var5 = q2Var.f5382u;
        x1Var5.setOnKeyListener(this);
        if (hVar == null) {
        }
    }
}
