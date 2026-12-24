package d2;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends View {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int[] f3820s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3821t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Context f3822u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public a2.k f3823v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f3824w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f3825x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public HashMap f3826y;

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3820s = new int[32];
        this.f3826y = new HashMap();
        this.f3822u = context;
        g(attributeSet);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005b  */
    public final void a(String str) {
        Context context;
        int identifier;
        HashMap map;
        if (str == null || str.length() == 0 || (context = this.f3822u) == null) {
            return;
        }
        String strTrim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (!isInEditMode() || constraintLayout == null) {
            identifier = 0;
        } else {
            Object obj = ((strTrim instanceof String) && (map = constraintLayout.E) != null && map.containsKey(strTrim)) ? constraintLayout.E.get(strTrim) : null;
            if (obj instanceof Integer) {
                identifier = ((Integer) obj).intValue();
            } else {
                identifier = 0;
            }
        }
        if (identifier == 0 && constraintLayout != null) {
            identifier = f(constraintLayout, strTrim);
        }
        if (identifier == 0) {
            try {
                identifier = o.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
            }
        }
        if (identifier == 0) {
            identifier = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
        }
        if (identifier != 0) {
            this.f3826y.put(Integer.valueOf(identifier), strTrim);
            b(identifier);
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(strTrim).length() + 23);
        sb.append("Could not find id of \"");
        sb.append(strTrim);
        sb.append("\"");
        Log.w("ConstraintHelper", sb.toString());
    }

    public final void b(int i9) {
        if (i9 == getId()) {
            return;
        }
        int i10 = this.f3821t + 1;
        int[] iArr = this.f3820s;
        if (i10 > iArr.length) {
            this.f3820s = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f3820s;
        int i11 = this.f3821t;
        iArr2[i11] = i9;
        this.f3821t = i11 + 1;
    }

    public final void c(String str) {
        if (str == null || str.length() == 0 || this.f3822u == null) {
            return;
        }
        String strTrim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = constraintLayout.getChildAt(i9);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof d) && strTrim.equals(((d) layoutParams).X)) {
                if (childAt.getId() == -1) {
                    String simpleName = childAt.getClass().getSimpleName();
                    StringBuilder sb = new StringBuilder(simpleName.length() + 42);
                    sb.append("to use ConstraintTag view ");
                    sb.append(simpleName);
                    sb.append(" must have an ID");
                    Log.w("ConstraintHelper", sb.toString());
                } else {
                    b(childAt.getId());
                }
            }
        }
    }

    public final void d(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i9 = 0; i9 < this.f3821t; i9++) {
            View view = (View) constraintLayout.f1166s.get(this.f3820s[i9]);
            if (view != null) {
                view.setVisibility(visibility);
                if (elevation > 0.0f) {
                    view.setTranslationZ(view.getTranslationZ() + elevation);
                }
            }
        }
    }

    public void e(ConstraintLayout constraintLayout) {
    }

    public final int f(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str == null || constraintLayout == null || (resources = this.f3822u.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = constraintLayout.getChildAt(i9);
            if (childAt.getId() != -1) {
                try {
                    resourceEntryName = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    resourceEntryName = null;
                }
                if (str.equals(resourceEntryName)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    public void g(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p.f3968b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i9 = 0; i9 < indexCount; i9++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i9);
                if (index == 35) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f3824w = string;
                    setIds(string);
                } else if (index == 36) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f3825x = string2;
                    setReferenceTags(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f3820s, this.f3821t);
    }

    public abstract void h(a2.e eVar, boolean z);

    public final void i() {
        if (this.f3823v == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof d) {
            ((d) layoutParams).f3857o0 = this.f3823v;
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f3824w;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f3825x;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i9, int i10) {
        setMeasuredDimension(0, 0);
    }

    public void setIds(String str) {
        this.f3824w = str;
        if (str == null) {
            return;
        }
        int i9 = 0;
        this.f3821t = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i9);
            if (iIndexOf == -1) {
                a(str.substring(i9));
                return;
            } else {
                a(str.substring(i9, iIndexOf));
                i9 = iIndexOf + 1;
            }
        }
    }

    public void setReferenceTags(String str) {
        this.f3825x = str;
        if (str == null) {
            return;
        }
        int i9 = 0;
        this.f3821t = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i9);
            if (iIndexOf == -1) {
                c(str.substring(i9));
                return;
            } else {
                c(str.substring(i9, iIndexOf));
                i9 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f3824w = null;
        this.f3821t = 0;
        for (int i9 : iArr) {
            b(i9);
        }
    }

    @Override // android.view.View
    public final void setTag(int i9, Object obj) {
        super.setTag(i9, obj);
        if (obj == null && this.f3824w == null) {
            b(i9);
        }
    }
}
