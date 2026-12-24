package j;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.nezukosamp.game.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class m implements i.c0 {
    public l A;
    public Drawable B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public int G;
    public int H;
    public boolean I;
    public h K;
    public h L;
    public j M;
    public i N;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Context f5405s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Context f5406t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public i.o f5407u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final LayoutInflater f5408v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public i.b0 f5409w;
    public i.e0 z;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f5410x = R.layout.abc_action_menu_layout;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f5411y = R.layout.abc_action_menu_item_layout;
    public final SparseBooleanArray J = new SparseBooleanArray();
    public final d.g0 O = new d.g0(4, this);

    public m(Context context) {
        this.f5405s = context;
        this.f5408v = LayoutInflater.from(context);
    }

    @Override // i.c0
    public final void a(i.o oVar, boolean z) {
        i();
        h hVar = this.L;
        if (hVar != null && hVar.b()) {
            hVar.f5031j.dismiss();
        }
        i.b0 b0Var = this.f5409w;
        if (b0Var != null) {
            b0Var.a(oVar, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b(i.q qVar, View view, ViewGroup viewGroup) {
        View actionView = qVar.getActionView();
        if (actionView == null || qVar.e()) {
            i.d0 d0Var = view instanceof i.d0 ? (i.d0) view : (i.d0) this.f5408v.inflate(this.f5411y, viewGroup, false);
            d0Var.e(qVar);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) d0Var;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.z);
            if (this.N == null) {
                this.N = new i(this);
            }
            actionMenuItemView.setPopupCallback(this.N);
            actionView = (View) d0Var;
        }
        actionView.setVisibility(qVar.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!((ActionMenuView) viewGroup).checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(ActionMenuView.m(layoutParams));
        }
        return actionView;
    }

    @Override // i.c0
    public final /* bridge */ /* synthetic */ boolean c(i.q qVar) {
        return false;
    }

    @Override // i.c0
    public final boolean d() {
        ArrayList arrayListL;
        int size;
        int i9;
        boolean z;
        i.o oVar = this.f5407u;
        if (oVar != null) {
            arrayListL = oVar.l();
            size = arrayListL.size();
        } else {
            arrayListL = null;
            size = 0;
        }
        int i10 = this.H;
        int i11 = this.G;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) this.z;
        int i12 = 0;
        boolean z8 = false;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            i9 = 2;
            z = true;
            if (i12 >= size) {
                break;
            }
            i.q qVar = (i.q) arrayListL.get(i12);
            int i15 = qVar.f5128y;
            if ((i15 & 2) == 2) {
                i13++;
            } else if ((i15 & 1) == 1) {
                i14++;
            } else {
                z8 = true;
            }
            if (this.I && qVar.C) {
                i10 = 0;
            }
            i12++;
        }
        if (this.D && (z8 || i14 + i13 > i10)) {
            i10--;
        }
        int i16 = i10 - i13;
        SparseBooleanArray sparseBooleanArray = this.J;
        sparseBooleanArray.clear();
        int i17 = 0;
        int i18 = 0;
        while (i17 < size) {
            i.q qVar2 = (i.q) arrayListL.get(i17);
            int i19 = qVar2.f5128y;
            boolean z9 = (i19 & 2) == i9;
            int i20 = qVar2.f5105b;
            if (z9) {
                View viewB = b(qVar2, null, viewGroup);
                viewB.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewB.getMeasuredWidth();
                i11 -= measuredWidth;
                if (i18 == 0) {
                    i18 = measuredWidth;
                }
                if (i20 != 0) {
                    sparseBooleanArray.put(i20, z);
                }
                qVar2.g(z);
            } else {
                if ((i19 & 1) == z) {
                    boolean z10 = sparseBooleanArray.get(i20);
                    boolean z11 = (i16 > 0 || z10) && i11 > 0;
                    if (z11) {
                        View viewB2 = b(qVar2, null, viewGroup);
                        viewB2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewB2.getMeasuredWidth();
                        i11 -= measuredWidth2;
                        if (i18 == 0) {
                            i18 = measuredWidth2;
                        }
                        z11 &= i11 + i18 > 0;
                    }
                    if (z11 && i20 != 0) {
                        sparseBooleanArray.put(i20, true);
                    } else if (z10) {
                        sparseBooleanArray.put(i20, false);
                        for (int i21 = 0; i21 < i17; i21++) {
                            i.q qVar3 = (i.q) arrayListL.get(i21);
                            if (qVar3.f5105b == i20) {
                                if (qVar3.f()) {
                                    i16++;
                                }
                                qVar3.g(false);
                            }
                        }
                    }
                    if (z11) {
                        i16--;
                    }
                    qVar2.g(z11);
                } else {
                    qVar2.g(false);
                }
                i17++;
                i9 = 2;
                z = true;
            }
            i17++;
            i9 = 2;
            z = true;
        }
        return true;
    }

    @Override // i.c0
    public final void e(Context context, i.o oVar) {
        this.f5406t = context;
        LayoutInflater.from(context);
        this.f5407u = oVar;
        Resources resources = context.getResources();
        if (!this.E) {
            this.D = true;
        }
        int i9 = 2;
        this.F = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        int i11 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i10 > 600 || ((i10 > 960 && i11 > 720) || (i10 > 720 && i11 > 960))) {
            i9 = 5;
        } else if (i10 >= 500 || ((i10 > 640 && i11 > 480) || (i10 > 480 && i11 > 640))) {
            i9 = 4;
        } else if (i10 >= 360) {
            i9 = 3;
        }
        this.H = i9;
        int measuredWidth = this.F;
        if (this.D) {
            if (this.A == null) {
                l lVar = new l(this, this.f5405s);
                this.A = lVar;
                if (this.C) {
                    lVar.setImageDrawable(this.B);
                    this.B = null;
                    this.C = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.A.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.A.getMeasuredWidth();
        } else {
            this.A = null;
        }
        this.G = measuredWidth;
        float f9 = resources.getDisplayMetrics().density;
    }

    @Override // i.c0
    public final void f(i.b0 b0Var) {
        this.f5409w = b0Var;
    }

    @Override // i.c0
    public final /* bridge */ /* synthetic */ boolean g(i.q qVar) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i.c0
    public final void h() {
        int size;
        int i9;
        ViewGroup viewGroup = (ViewGroup) this.z;
        ArrayList arrayList = null;
        if (viewGroup != null) {
            i.o oVar = this.f5407u;
            if (oVar != null) {
                oVar.i();
                ArrayList arrayListL = this.f5407u.l();
                int size2 = arrayListL.size();
                i9 = 0;
                for (int i10 = 0; i10 < size2; i10++) {
                    i.q qVar = (i.q) arrayListL.get(i10);
                    if (qVar.f()) {
                        View childAt = viewGroup.getChildAt(i9);
                        i.q itemData = childAt instanceof i.d0 ? ((i.d0) childAt).getItemData() : null;
                        View viewB = b(qVar, childAt, viewGroup);
                        if (qVar != itemData) {
                            viewB.setPressed(false);
                            viewB.jumpDrawablesToCurrentState();
                        }
                        if (viewB != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewB.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewB);
                            }
                            ((ViewGroup) this.z).addView(viewB, i9);
                        }
                        i9++;
                    }
                }
            } else {
                i9 = 0;
            }
            while (i9 < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i9) == this.A) {
                    i9++;
                } else {
                    viewGroup.removeViewAt(i9);
                }
            }
        }
        ((View) this.z).requestLayout();
        i.o oVar2 = this.f5407u;
        if (oVar2 != null) {
            oVar2.i();
            ArrayList arrayList2 = oVar2.f5085i;
            int size3 = arrayList2.size();
            for (int i11 = 0; i11 < size3; i11++) {
                i.r rVar = ((i.q) arrayList2.get(i11)).A;
            }
        }
        i.o oVar3 = this.f5407u;
        if (oVar3 != null) {
            oVar3.i();
            arrayList = oVar3.f5086j;
        }
        if (!this.D || arrayList == null || ((size = arrayList.size()) != 1 ? size <= 0 : !(!((i.q) arrayList.get(0)).C))) {
            l lVar = this.A;
            if (lVar != null) {
                Object parent = lVar.getParent();
                Object obj = this.z;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.A);
                }
            }
        } else {
            if (this.A == null) {
                this.A = new l(this, this.f5405s);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.A.getParent();
            if (viewGroup3 != this.z) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.A);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.z;
                l lVar2 = this.A;
                actionMenuView.getClass();
                o oVarL = ActionMenuView.l();
                oVarL.f5429a = true;
                actionMenuView.addView(lVar2, oVarL);
            }
        }
        ((ActionMenuView) this.z).setOverflowReserved(this.D);
    }

    public final boolean i() {
        Object obj;
        j jVar = this.M;
        if (jVar != null && (obj = this.z) != null) {
            ((View) obj).removeCallbacks(jVar);
            this.M = null;
            return true;
        }
        h hVar = this.K;
        if (hVar == null) {
            return false;
        }
        if (hVar.b()) {
            hVar.f5031j.dismiss();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i.c0
    public final boolean j(i.i0 i0Var) {
        boolean z;
        if (!i0Var.hasVisibleItems()) {
            return false;
        }
        i.i0 i0Var2 = i0Var;
        while (true) {
            i.o oVar = i0Var2.z;
            if (oVar == this.f5407u) {
                break;
            }
            i0Var2 = (i.i0) oVar;
        }
        ViewGroup viewGroup = (ViewGroup) this.z;
        View view = null;
        view = null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = viewGroup.getChildAt(i9);
                if ((childAt instanceof i.d0) && ((i.d0) childAt).getItemData() == i0Var2.A) {
                    view = childAt;
                    break;
                }
            }
        }
        if (view == null) {
            return false;
        }
        i0Var.A.getClass();
        int size = i0Var.f5082f.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                z = false;
                break;
            }
            MenuItem item = i0Var.getItem(i10);
            if (item.isVisible() && item.getIcon() != null) {
                z = true;
                break;
            }
            i10++;
        }
        h hVar = new h(this, this.f5406t, i0Var, view);
        this.L = hVar;
        hVar.f5029h = z;
        i.x xVar = hVar.f5031j;
        if (xVar != null) {
            xVar.o(z);
        }
        h hVar2 = this.L;
        if (!hVar2.b()) {
            if (hVar2.f5027f == null) {
                throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
            }
            hVar2.d(0, 0, false, false);
        }
        i.b0 b0Var = this.f5409w;
        if (b0Var != null) {
            b0Var.d(i0Var);
        }
        return true;
    }

    public final boolean k() {
        h hVar = this.K;
        return hVar != null && hVar.b();
    }

    public final boolean l() {
        i.o oVar;
        int i9 = 0;
        if (this.D && !k() && (oVar = this.f5407u) != null && this.z != null && this.M == null) {
            oVar.i();
            if (!oVar.f5086j.isEmpty()) {
                j jVar = new j(this, i9, new h(this, this.f5406t, this.f5407u, this.A));
                this.M = jVar;
                ((View) this.z).post(jVar);
                return true;
            }
        }
        return false;
    }
}
