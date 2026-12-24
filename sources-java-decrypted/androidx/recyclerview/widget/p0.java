package androidx.recyclerview.widget;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class p0 implements r1, s2.w {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1839s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Object f1840t;

    public /* synthetic */ p0() {
        this.f1839s = 3;
        this.f1840t = Build.VERSION.SDK_INT >= 26 ? new s2.m(this) : new s2.l(this);
    }

    public static p0 i(float f9, float f10, float f11) {
        return new p0(2, AccessibilityNodeInfo.RangeInfo.obtain(1, f9, f10, f11));
    }

    public d.m a() {
        d.m mVar = new d.m(((d.i) this.f1840t).f3665a, this.f1839s);
        d.i iVar = (d.i) this.f1840t;
        View view = iVar.f3669e;
        d.l lVar = mVar.f3728x;
        int i9 = 0;
        if (view != null) {
            lVar.C = view;
        } else {
            CharSequence charSequence = iVar.f3668d;
            if (charSequence != null) {
                lVar.f3701e = charSequence;
                TextView textView = lVar.A;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = iVar.f3667c;
            if (drawable != null) {
                lVar.f3721y = drawable;
                lVar.f3720x = 0;
                ImageView imageView = lVar.z;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    lVar.z.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = iVar.f3670f;
        if (charSequence2 != null) {
            lVar.f3702f = charSequence2;
            TextView textView2 = lVar.B;
            if (textView2 != null) {
                textView2.setText(charSequence2);
            }
        }
        CharSequence charSequence3 = iVar.f3671g;
        if (charSequence3 != null) {
            lVar.d(-1, charSequence3, iVar.f3672h);
        }
        CharSequence charSequence4 = iVar.f3673i;
        if (charSequence4 != null) {
            lVar.d(-2, charSequence4, iVar.f3674j);
        }
        if (iVar.f3677m != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) iVar.f3666b.inflate(lVar.G, (ViewGroup) null);
            int i10 = iVar.f3680p ? lVar.H : lVar.I;
            ListAdapter kVar = iVar.f3677m;
            if (kVar == null) {
                kVar = new d.k(iVar.f3665a, i10, R.id.text1, null);
            }
            lVar.D = kVar;
            lVar.E = iVar.f3681q;
            if (iVar.f3678n != null) {
                alertController$RecycleListView.setOnItemClickListener(new d.h(iVar, i9, lVar));
            }
            if (iVar.f3680p) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            lVar.f3703g = alertController$RecycleListView;
        }
        View view2 = iVar.f3679o;
        if (view2 != null) {
            lVar.f3704h = view2;
            lVar.f3705i = 0;
            lVar.f3706j = false;
        }
        mVar.setCancelable(((d.i) this.f1840t).f3675k);
        if (((d.i) this.f1840t).f3675k) {
            mVar.setCanceledOnTouchOutside(true);
        }
        ((d.i) this.f1840t).getClass();
        mVar.setOnCancelListener(null);
        ((d.i) this.f1840t).getClass();
        mVar.setOnDismissListener(null);
        DialogInterface.OnKeyListener onKeyListener = ((d.i) this.f1840t).f3676l;
        if (onKeyListener != null) {
            mVar.setOnKeyListener(onKeyListener);
        }
        return mVar;
    }

    @Override // s2.w
    public boolean b(View view) {
        ((BottomSheetBehavior) this.f1840t).z(this.f1839s);
        return true;
    }

    public s2.k c(int i9) {
        return null;
    }

    public s2.k d(int i9) {
        return null;
    }

    public int e(View view) {
        int i9 = this.f1839s;
        Object obj = this.f1840t;
        switch (i9) {
            case 0:
                s0 s0Var = (s0) view.getLayoutParams();
                ((r0) obj).getClass();
                return view.getRight() + ((s0) view.getLayoutParams()).f1906b.right + ((ViewGroup.MarginLayoutParams) s0Var).rightMargin;
            default:
                s0 s0Var2 = (s0) view.getLayoutParams();
                ((r0) obj).getClass();
                return view.getBottom() + ((s0) view.getLayoutParams()).f1906b.bottom + ((ViewGroup.MarginLayoutParams) s0Var2).bottomMargin;
        }
    }

    public int f(View view) {
        int i9 = this.f1839s;
        Object obj = this.f1840t;
        switch (i9) {
            case 0:
                s0 s0Var = (s0) view.getLayoutParams();
                ((r0) obj).getClass();
                return (view.getLeft() - ((s0) view.getLayoutParams()).f1906b.left) - ((ViewGroup.MarginLayoutParams) s0Var).leftMargin;
            default:
                s0 s0Var2 = (s0) view.getLayoutParams();
                ((r0) obj).getClass();
                return (view.getTop() - ((s0) view.getLayoutParams()).f1906b.top) - ((ViewGroup.MarginLayoutParams) s0Var2).topMargin;
        }
    }

    public Object g() {
        switch (this.f1839s) {
            case 0:
                break;
        }
        return this.f1840t;
    }

    public boolean h() {
        return this.f1839s < ((List) this.f1840t).size();
    }

    public boolean j(int i9, int i10, Bundle bundle) {
        return false;
    }

    public void k(String str) {
        ((d.i) this.f1840t).f3670f = str;
    }

    public void l(String str, DialogInterface.OnClickListener onClickListener) {
        d.i iVar = (d.i) this.f1840t;
        iVar.f3673i = str;
        iVar.f3674j = onClickListener;
    }

    public void m(String str, DialogInterface.OnClickListener onClickListener) {
        d.i iVar = (d.i) this.f1840t;
        iVar.f3671g = str;
        iVar.f3672h = onClickListener;
    }

    public void n(CharSequence charSequence) {
        ((d.i) this.f1840t).f3668d = charSequence;
    }

    public void o() {
        a().show();
    }

    public float p(p0 p0Var) {
        v4.d.m(p0Var, "a");
        int i9 = this.f1839s;
        float fFloatValue = 0.0f;
        for (int i10 = 0; i10 < i9; i10++) {
            fFloatValue += ((Float[]) p0Var.f1840t)[i10].floatValue() * ((Float[]) this.f1840t)[i10].floatValue();
        }
        return fFloatValue;
    }

    public p0(int i9) {
        this.f1839s = i9;
        Float[] fArr = new Float[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            fArr[i10] = Float.valueOf(0.0f);
        }
        this.f1840t = fArr;
    }

    public /* synthetic */ p0(int i9, Object obj) {
        this.f1839s = i9;
        this.f1840t = obj;
    }

    public p0(Context context) {
        int iM = d.m.m(context, 0);
        this.f1840t = new d.i(new ContextThemeWrapper(context, d.m.m(context, iM)));
        this.f1839s = iM;
    }

    public p0(g0.n nVar, int i9) {
        v4.d.m(nVar, "node");
        this.f1840t = nVar;
        this.f1839s = i9;
    }
}
