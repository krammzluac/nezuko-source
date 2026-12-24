package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.v2;

/* JADX INFO: loaded from: classes.dex */
public final class y implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final k0 f1504s;

    public y(k0 k0Var) {
        this.f1504s = k0Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        r0 r0VarF;
        StringBuilder sb;
        String str2;
        boolean zEquals = FragmentContainerView.class.getName().equals(str);
        k0 k0Var = this.f1504s;
        if (zEquals) {
            return new FragmentContainerView(context, attributeSet, k0Var);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d3.a.f3977a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(0);
        }
        int i9 = 1;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        String string = typedArrayObtainStyledAttributes.getString(2);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue != null) {
            try {
                if (r.class.isAssignableFrom(d0.b(context.getClassLoader(), attributeValue))) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    r rVarB = resourceId != -1 ? k0Var.B(resourceId) : null;
                    if (rVarB == null && string != null) {
                        rVarB = k0Var.C(string);
                    }
                    if (rVarB == null && id != -1) {
                        rVarB = k0Var.B(id);
                    }
                    if (rVarB == null) {
                        d0 d0VarE = k0Var.E();
                        context.getClassLoader();
                        rVarB = d0VarE.a(attributeValue);
                        rVarB.F = true;
                        rVarB.O = resourceId != 0 ? resourceId : id;
                        rVarB.P = id;
                        rVarB.Q = string;
                        rVarB.G = true;
                        rVarB.K = k0Var;
                        t tVar = k0Var.f1390t;
                        rVarB.L = tVar;
                        rVarB.t(tVar.A, attributeSet, rVarB.f1460t);
                        r0VarF = k0Var.a(rVarB);
                        if (Log.isLoggable("FragmentManager", 2)) {
                            sb = new StringBuilder("Fragment ");
                            sb.append(rVarB);
                            str2 = " has been inflated via the <fragment> tag: id=0x";
                            sb.append(str2);
                            sb.append(Integer.toHexString(resourceId));
                            Log.v("FragmentManager", sb.toString());
                        }
                    } else {
                        if (rVarB.G) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        rVarB.G = true;
                        rVarB.K = k0Var;
                        t tVar2 = k0Var.f1390t;
                        rVarB.L = tVar2;
                        rVarB.t(tVar2.A, attributeSet, rVarB.f1460t);
                        r0VarF = k0Var.f(rVarB);
                        if (Log.isLoggable("FragmentManager", 2)) {
                            sb = new StringBuilder("Retained Fragment ");
                            sb.append(rVarB);
                            str2 = " has been re-attached via the <fragment> tag: id=0x";
                            sb.append(str2);
                            sb.append(Integer.toHexString(resourceId));
                            Log.v("FragmentManager", sb.toString());
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    e3.b bVar = e3.c.f4176a;
                    e3.d dVar = new e3.d(rVarB, viewGroup, 0);
                    e3.c.c(dVar);
                    e3.b bVarA = e3.c.a(rVarB);
                    if (bVarA.f4174a.contains(e3.a.f4170v) && e3.c.e(bVarA, rVarB.getClass(), e3.d.class)) {
                        e3.c.b(bVarA, dVar);
                    }
                    rVarB.W = viewGroup;
                    r0VarF.k();
                    r0VarF.j();
                    View view2 = rVarB.X;
                    if (view2 == null) {
                        throw new IllegalStateException(a2.a.o("Fragment ", attributeValue, " did not create a view."));
                    }
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (rVarB.X.getTag() == null) {
                        rVarB.X.setTag(string);
                    }
                    rVarB.X.addOnAttachStateChangeListener(new v2(this, i9, r0VarF));
                    return rVarB.X;
                }
            } catch (ClassNotFoundException unused) {
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
