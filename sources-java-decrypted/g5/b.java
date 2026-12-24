package g5;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import com.nezukosamp.game.R;
import j.t;
import j2.i;
import j2.p;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import m5.k;
import n5.c;
import org.xmlpull.v1.XmlPullParserException;
import s4.h;
import v4.d;
import w4.c6;
import z3.e;
import z3.f;

/* JADX INFO: loaded from: classes.dex */
public final class b extends t {
    public static final int[] Q = {R.attr.state_indeterminate};
    public static final int[] R = {R.attr.state_error};
    public static final int[][] S = {new int[]{android.R.attr.state_enabled, R.attr.state_error}, new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public static final int T = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    public boolean A;
    public boolean B;
    public CharSequence C;
    public Drawable D;
    public Drawable E;
    public boolean F;
    public ColorStateList G;
    public ColorStateList H;
    public PorterDuff.Mode I;
    public int J;
    public int[] K;
    public boolean L;
    public CharSequence M;
    public CompoundButton.OnCheckedChangeListener N;
    public final f O;
    public final c P;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final LinkedHashSet f4657w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final LinkedHashSet f4658x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ColorStateList f4659y;
    public boolean z;

    public b(Context context, AttributeSet attributeSet) throws Throwable {
        f fVar;
        int next;
        super(w5.a.a(context, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet, R.attr.checkboxStyle);
        this.f4657w = new LinkedHashSet();
        this.f4658x = new LinkedHashSet();
        Context context2 = getContext();
        if (Build.VERSION.SDK_INT >= 24) {
            fVar = new f(context2);
            Resources resources = context2.getResources();
            Resources.Theme theme = context2.getTheme();
            ThreadLocal threadLocal = p.f5652a;
            Drawable drawableA = i.a(resources, R.drawable.mtrl_checkbox_button_checked_unchecked, theme);
            fVar.f11016s = drawableA;
            drawableA.setCallback(fVar.f11014x);
            new e(fVar.f11016s.getConstantState());
        } else {
            int i9 = f.f11009y;
            try {
                XmlResourceParser xml = context2.getResources().getXml(R.drawable.mtrl_checkbox_button_checked_unchecked);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                Resources resources2 = context2.getResources();
                Resources.Theme theme2 = context2.getTheme();
                f fVar2 = new f(context2);
                fVar2.inflate(resources2, xml, attributeSetAsAttributeSet, theme2);
                fVar = fVar2;
            } catch (IOException e9) {
                e = e9;
                Log.e("AnimatedVDCompat", "parser error", e);
                fVar = null;
            } catch (XmlPullParserException e10) {
                e = e10;
                Log.e("AnimatedVDCompat", "parser error", e);
                fVar = null;
            }
        }
        this.O = fVar;
        this.P = new c(this, 2);
        Context context3 = getContext();
        this.D = h.C(this);
        this.G = getSuperButtonTintList();
        setSupportButtonTintList(null);
        int[] iArr = y4.a.f10835q;
        k.a(context3, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox);
        k.b(context3, attributeSet, iArr, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        d.e eVar = new d.e(context3, context3.obtainStyledAttributes(attributeSet, iArr, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox));
        this.E = eVar.m(2);
        if (this.D != null && d.g0(context3, R.attr.isMaterial3Theme, false)) {
            int iS = eVar.s(0, 0);
            int iS2 = eVar.s(1, 0);
            if (iS == T && iS2 == 0) {
                super.setButtonDrawable((Drawable) null);
                this.D = j7.h.n(context3, R.drawable.mtrl_checkbox_button);
                this.F = true;
                if (this.E == null) {
                    this.E = j7.h.n(context3, R.drawable.mtrl_checkbox_button_icon);
                }
            }
        }
        this.H = c6.m(context3, eVar, 3);
        this.I = d.Z(eVar.q(4, -1), PorterDuff.Mode.SRC_IN);
        this.z = eVar.i(10, false);
        this.A = eVar.i(6, true);
        this.B = eVar.i(9, false);
        this.C = eVar.u(8);
        if (eVar.v(7)) {
            setCheckedState(eVar.q(7, 0));
        }
        eVar.z();
        a();
    }

    private String getButtonStateDescription() {
        Resources resources;
        int i9;
        int i10 = this.J;
        if (i10 == 1) {
            resources = getResources();
            i9 = R.string.mtrl_checkbox_state_description_checked;
        } else if (i10 == 0) {
            resources = getResources();
            i9 = R.string.mtrl_checkbox_state_description_unchecked;
        } else {
            resources = getResources();
            i9 = R.string.mtrl_checkbox_state_description_indeterminate;
        }
        return resources.getString(i9);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f4659y == null) {
            int iA = i8.d.A(this, R.attr.colorControlActivated);
            int iA2 = i8.d.A(this, R.attr.colorError);
            int iA3 = i8.d.A(this, R.attr.colorSurface);
            int iA4 = i8.d.A(this, R.attr.colorOnSurface);
            this.f4659y = new ColorStateList(S, new int[]{i8.d.J(1.0f, iA3, iA2), i8.d.J(1.0f, iA3, iA), i8.d.J(0.54f, iA3, iA4), i8.d.J(0.38f, iA3, iA4), i8.d.J(0.38f, iA3, iA4)});
        }
        return this.f4659y;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.G;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    public final void a() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        j.d dVar;
        Drawable drawable = this.D;
        ColorStateList colorStateList3 = this.G;
        PorterDuff.Mode modeB = v2.c.b(this);
        int i9 = Build.VERSION.SDK_INT;
        this.D = c6.j(drawable, colorStateList3, modeB, i9 < 23);
        this.E = c6.j(this.E, this.H, this.I, i9 < 23);
        if (this.F) {
            f fVar = this.O;
            if (fVar != null) {
                Drawable drawable2 = fVar.f11016s;
                c cVar = this.P;
                if (drawable2 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable2;
                    if (cVar.f11003a == null) {
                        cVar.f11003a = new z3.b(cVar);
                    }
                    animatedVectorDrawable.unregisterAnimationCallback(cVar.f11003a);
                }
                ArrayList arrayList = fVar.f11013w;
                z3.d dVar2 = fVar.f11010t;
                if (arrayList != null && cVar != null) {
                    arrayList.remove(cVar);
                    if (fVar.f11013w.size() == 0 && (dVar = fVar.f11012v) != null) {
                        dVar2.f11005b.removeListener(dVar);
                        fVar.f11012v = null;
                    }
                }
                Drawable drawable3 = fVar.f11016s;
                if (drawable3 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) drawable3;
                    if (cVar.f11003a == null) {
                        cVar.f11003a = new z3.b(cVar);
                    }
                    animatedVectorDrawable2.registerAnimationCallback(cVar.f11003a);
                } else if (cVar != null) {
                    if (fVar.f11013w == null) {
                        fVar.f11013w = new ArrayList();
                    }
                    if (!fVar.f11013w.contains(cVar)) {
                        fVar.f11013w.add(cVar);
                        if (fVar.f11012v == null) {
                            fVar.f11012v = new j.d(2, fVar);
                        }
                        dVar2.f11005b.addListener(fVar.f11012v);
                    }
                }
            }
            if (i9 >= 24) {
                Drawable drawable4 = this.D;
                if ((drawable4 instanceof AnimatedStateListDrawable) && fVar != null) {
                    ((AnimatedStateListDrawable) drawable4).addTransition(R.id.checked, R.id.unchecked, fVar, false);
                    ((AnimatedStateListDrawable) this.D).addTransition(R.id.indeterminate, R.id.unchecked, fVar, false);
                }
            }
        }
        Drawable drawable5 = this.D;
        if (drawable5 != null && (colorStateList2 = this.G) != null) {
            l2.b.h(drawable5, colorStateList2);
        }
        Drawable drawable6 = this.E;
        if (drawable6 != null && (colorStateList = this.H) != null) {
            l2.b.h(drawable6, colorStateList);
        }
        super.setButtonDrawable(c6.e(this.D, this.E));
        refreshDrawableState();
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.D;
    }

    public Drawable getButtonIconDrawable() {
        return this.E;
    }

    public ColorStateList getButtonIconTintList() {
        return this.H;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.I;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.G;
    }

    public int getCheckedState() {
        return this.J;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.C;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        return this.J == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.z && this.G == null && this.H == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i9) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i9 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, Q);
        }
        if (this.B) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, R);
        }
        this.K = c6.k(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawableC;
        if (!this.A || !TextUtils.isEmpty(getText()) || (drawableC = h.C(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableC.getIntrinsicWidth()) / 2) * (d.P(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableC.getBounds();
            l2.b.f(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.B) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.C));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.getSuperState());
        setCheckedState(aVar.f4656s);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        aVar.f4656s = getCheckedState();
        return aVar;
    }

    @Override // j.t, android.widget.CompoundButton
    public void setButtonDrawable(int i9) {
        setButtonDrawable(j7.h.n(getContext(), i9));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.E = drawable;
        a();
    }

    public void setButtonIconDrawableResource(int i9) {
        setButtonIconDrawable(j7.h.n(getContext(), i9));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.H == colorStateList) {
            return;
        }
        this.H = colorStateList;
        a();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.I == mode) {
            return;
        }
        this.I = mode;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.G == colorStateList) {
            return;
        }
        this.G = colorStateList;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        a();
    }

    public void setCenterIfNoTextEnabled(boolean z) {
        this.A = z;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        setCheckedState(z ? 1 : 0);
    }

    public void setCheckedState(int i9) {
        AutofillManager autofillManager;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.J != i9) {
            this.J = i9;
            super.setChecked(i9 == 1);
            refreshDrawableState();
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30 && this.M == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (this.L) {
                return;
            }
            this.L = true;
            LinkedHashSet linkedHashSet = this.f4658x;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    a2.a.v(it.next());
                    throw null;
                }
            }
            if (this.J != 2 && (onCheckedChangeListener = this.N) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            if (i10 >= 26 && (autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class)) != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.L = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.C = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i9) {
        setErrorAccessibilityLabel(i9 != 0 ? getResources().getText(i9) : null);
    }

    public void setErrorShown(boolean z) {
        if (this.B == z) {
            return;
        }
        this.B = z;
        refreshDrawableState();
        Iterator it = this.f4657w.iterator();
        if (it.hasNext()) {
            a2.a.v(it.next());
            throw null;
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.N = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.M = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else {
            if (Build.VERSION.SDK_INT < 30 || charSequence != null) {
                return;
            }
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.z = z;
        v2.c.c(this, z ? getMaterialThemeColorsTintList() : null);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // j.t, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.D = drawable;
        this.F = false;
        a();
    }
}
