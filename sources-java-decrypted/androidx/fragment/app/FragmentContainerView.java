package androidx.fragment.app;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.nezukosamp.game.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import r2.i2;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentContainerView extends FrameLayout {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ArrayList f1276s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ArrayList f1277t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public View.OnApplyWindowInsetsListener f1278u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1279v;

    public FragmentContainerView(Context context) {
        super(context);
        this.f1276s = new ArrayList();
        this.f1277t = new ArrayList();
        this.f1279v = true;
    }

    public final void a(View view) {
        if (this.f1277t.contains(view)) {
            this.f1276s.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i9, ViewGroup.LayoutParams layoutParams) {
        v4.d.m(view, "child");
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof r ? (r) tag : null) != null) {
            super.addView(view, i9, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        i2 i2VarG;
        v4.d.m(windowInsets, "insets");
        i2 i2VarG2 = i2.g(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f1278u;
        if (onApplyWindowInsetsListener != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            v4.d.l(windowInsetsOnApplyWindowInsets, "onApplyWindowInsetsListe…lyWindowInsets(v, insets)");
            i2VarG = i2.g(null, windowInsetsOnApplyWindowInsets);
        } else {
            WeakHashMap weakHashMap = r2.y0.f7923a;
            WindowInsets windowInsetsF = i2VarG2.f();
            if (windowInsetsF != null) {
                WindowInsets windowInsetsB = r2.l0.b(this, windowInsetsF);
                if (!windowInsetsB.equals(windowInsetsF)) {
                    i2VarG2 = i2.g(this, windowInsetsB);
                }
            }
            i2VarG = i2VarG2;
        }
        if (!i2VarG.f7859a.m()) {
            int childCount = getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = getChildAt(i9);
                WeakHashMap weakHashMap2 = r2.y0.f7923a;
                WindowInsets windowInsetsF2 = i2VarG.f();
                if (windowInsetsF2 != null) {
                    WindowInsets windowInsetsA = r2.l0.a(childAt, windowInsetsF2);
                    if (!windowInsetsA.equals(windowInsetsF2)) {
                        i2.g(childAt, windowInsetsA);
                    }
                }
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        v4.d.m(canvas, "canvas");
        if (this.f1279v) {
            Iterator it = this.f1276s.iterator();
            while (it.hasNext()) {
                super.drawChild(canvas, (View) it.next(), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j5) {
        v4.d.m(canvas, "canvas");
        v4.d.m(view, "child");
        if (this.f1279v) {
            ArrayList arrayList = this.f1276s;
            if ((!arrayList.isEmpty()) && arrayList.contains(view)) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j5);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        v4.d.m(view, "view");
        this.f1277t.remove(view);
        if (this.f1276s.remove(view)) {
            this.f1279v = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends r> F getFragment() {
        u uVar;
        r rVar;
        k0 supportFragmentManager;
        View view = this;
        while (true) {
            uVar = null;
            if (view == null) {
                rVar = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            rVar = tag instanceof r ? (r) tag : null;
            if (rVar != null) {
                break;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (rVar == null) {
            for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                if (context instanceof u) {
                    uVar = (u) context;
                    break;
                }
            }
            if (uVar == null) {
                throw new IllegalStateException("View " + this + " is not within a subclass of FragmentActivity.");
            }
            supportFragmentManager = uVar.getSupportFragmentManager();
        } else {
            if (rVar.L == null || !rVar.C) {
                throw new IllegalStateException("The Fragment " + rVar + " that owns View " + this + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
            }
            supportFragmentManager = rVar.d();
        }
        return (F) supportFragmentManager.B(getId());
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        v4.d.m(windowInsets, "insets");
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View childAt = getChildAt(childCount);
                v4.d.l(childAt, "view");
                a(childAt);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        v4.d.m(view, "view");
        a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i9) {
        View childAt = getChildAt(i9);
        v4.d.l(childAt, "view");
        a(childAt);
        super.removeViewAt(i9);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        v4.d.m(view, "view");
        a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i9, int i10) {
        int i11 = i9 + i10;
        for (int i12 = i9; i12 < i11; i12++) {
            View childAt = getChildAt(i12);
            v4.d.l(childAt, "view");
            a(childAt);
        }
        super.removeViews(i9, i10);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i9, int i10) {
        int i11 = i9 + i10;
        for (int i12 = i9; i12 < i11; i12++) {
            View childAt = getChildAt(i12);
            v4.d.l(childAt, "view");
            a(childAt);
        }
        super.removeViewsInLayout(i9, i10);
    }

    public final void setDrawDisappearingViewsLast(boolean z) {
        this.f1279v = z;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        v4.d.m(onApplyWindowInsetsListener, "listener");
        this.f1278u = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        v4.d.m(view, "view");
        if (view.getParent() == this) {
            this.f1277t.add(view);
        }
        super.startViewTransition(view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet) {
        String str;
        super(context, attributeSet, 0);
        v4.d.m(context, "context");
        this.f1276s = new ArrayList();
        this.f1277t = new ArrayList();
        this.f1279v = true;
        if (attributeSet != null) {
            String classAttribute = attributeSet.getClassAttribute();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d3.a.f3978b, 0, 0);
            if (classAttribute == null) {
                classAttribute = typedArrayObtainStyledAttributes.getString(0);
                str = "android:name";
            } else {
                str = "class";
            }
            typedArrayObtainStyledAttributes.recycle();
            if (classAttribute == null || isInEditMode()) {
                return;
            }
            throw new UnsupportedOperationException("FragmentContainerView must be within a FragmentActivity to use " + str + "=\"" + classAttribute + '\"');
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet, k0 k0Var) {
        View view;
        super(context, attributeSet);
        v4.d.m(context, "context");
        v4.d.m(attributeSet, "attrs");
        v4.d.m(k0Var, "fm");
        this.f1276s = new ArrayList();
        this.f1277t = new ArrayList();
        this.f1279v = true;
        String classAttribute = attributeSet.getClassAttribute();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d3.a.f3978b, 0, 0);
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(0) : classAttribute;
        String string = typedArrayObtainStyledAttributes.getString(1);
        typedArrayObtainStyledAttributes.recycle();
        int id = getId();
        r rVarB = k0Var.B(id);
        if (classAttribute != null && rVarB == null) {
            if (id == -1) {
                throw new IllegalStateException(a2.a.o("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
            }
            d0 d0VarE = k0Var.E();
            context.getClassLoader();
            r rVarA = d0VarE.a(classAttribute);
            v4.d.l(rVarA, "fm.fragmentFactory.insta…ontext.classLoader, name)");
            rVarA.t(context, attributeSet, null);
            a aVar = new a(k0Var);
            aVar.f1295p = true;
            rVarA.W = this;
            aVar.e(getId(), rVarA, string, 1);
            if (!aVar.f1286g) {
                aVar.f1287h = false;
                aVar.f1296q.y(aVar, true);
            } else {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
        }
        for (r0 r0Var : k0Var.f1373c.j()) {
            r rVar = r0Var.f1468c;
            if (rVar.P == getId() && (view = rVar.X) != null && view.getParent() == null) {
                rVar.W = this;
                r0Var.b();
            }
        }
    }
}
