package j;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import com.nezukosamp.game.R;

/* JADX INFO: loaded from: classes.dex */
public final class z3 implements q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Toolbar f5594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f5596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f5597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f5598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable f5599f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f5600g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f5601h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CharSequence f5602i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CharSequence f5603j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Window.Callback f5604k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f5605l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public m f5606m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f5607n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Drawable f5608o;

    public z3(Toolbar toolbar, boolean z) {
        Drawable drawable;
        this.f5607n = 0;
        this.f5594a = toolbar;
        this.f5601h = toolbar.getTitle();
        this.f5602i = toolbar.getSubtitle();
        this.f5600g = this.f5601h != null;
        this.f5599f = toolbar.getNavigationIcon();
        d.e eVarY = d.e.y(toolbar.getContext(), null, c.a.f2353a, R.attr.actionBarStyle);
        int i9 = 15;
        this.f5608o = eVarY.m(15);
        if (z) {
            CharSequence charSequenceU = eVarY.u(27);
            if (!TextUtils.isEmpty(charSequenceU)) {
                this.f5600g = true;
                this.f5601h = charSequenceU;
                if ((this.f5595b & 8) != 0) {
                    Toolbar toolbar2 = this.f5594a;
                    toolbar2.setTitle(charSequenceU);
                    if (this.f5600g) {
                        r2.y0.q(toolbar2.getRootView(), charSequenceU);
                    }
                }
            }
            CharSequence charSequenceU2 = eVarY.u(25);
            if (!TextUtils.isEmpty(charSequenceU2)) {
                this.f5602i = charSequenceU2;
                if ((this.f5595b & 8) != 0) {
                    toolbar.setSubtitle(charSequenceU2);
                }
            }
            Drawable drawableM = eVarY.m(20);
            if (drawableM != null) {
                this.f5598e = drawableM;
                c();
            }
            Drawable drawableM2 = eVarY.m(17);
            if (drawableM2 != null) {
                this.f5597d = drawableM2;
                c();
            }
            if (this.f5599f == null && (drawable = this.f5608o) != null) {
                this.f5599f = drawable;
                int i10 = this.f5595b & 4;
                Toolbar toolbar3 = this.f5594a;
                if (i10 != 0) {
                    toolbar3.setNavigationIcon(drawable);
                } else {
                    toolbar3.setNavigationIcon((Drawable) null);
                }
            }
            a(eVarY.q(10, 0));
            int iS = eVarY.s(9, 0);
            if (iS != 0) {
                View viewInflate = LayoutInflater.from(toolbar.getContext()).inflate(iS, (ViewGroup) toolbar, false);
                View view = this.f5596c;
                if (view != null && (this.f5595b & 16) != 0) {
                    toolbar.removeView(view);
                }
                this.f5596c = viewInflate;
                if (viewInflate != null && (this.f5595b & 16) != 0) {
                    toolbar.addView(viewInflate);
                }
                a(this.f5595b | 16);
            }
            int layoutDimension = ((TypedArray) eVarY.f3640u).getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                layoutParams.height = layoutDimension;
                toolbar.setLayoutParams(layoutParams);
            }
            int iK = eVarY.k(7, -1);
            int iK2 = eVarY.k(3, -1);
            if (iK >= 0 || iK2 >= 0) {
                int iMax = Math.max(iK, 0);
                int iMax2 = Math.max(iK2, 0);
                toolbar.d();
                toolbar.L.a(iMax, iMax2);
            }
            int iS2 = eVarY.s(28, 0);
            if (iS2 != 0) {
                Context context = toolbar.getContext();
                toolbar.D = iS2;
                f1 f1Var = toolbar.f695t;
                if (f1Var != null) {
                    f1Var.setTextAppearance(context, iS2);
                }
            }
            int iS3 = eVarY.s(26, 0);
            if (iS3 != 0) {
                Context context2 = toolbar.getContext();
                toolbar.E = iS3;
                f1 f1Var2 = toolbar.f696u;
                if (f1Var2 != null) {
                    f1Var2.setTextAppearance(context2, iS3);
                }
            }
            int iS4 = eVarY.s(22, 0);
            if (iS4 != 0) {
                toolbar.setPopupTheme(iS4);
            }
        } else {
            if (toolbar.getNavigationIcon() != null) {
                this.f5608o = toolbar.getNavigationIcon();
            } else {
                i9 = 11;
            }
            this.f5595b = i9;
        }
        eVarY.z();
        if (R.string.abc_action_bar_up_description != this.f5607n) {
            this.f5607n = R.string.abc_action_bar_up_description;
            if (TextUtils.isEmpty(toolbar.getNavigationContentDescription())) {
                int i11 = this.f5607n;
                this.f5603j = i11 != 0 ? toolbar.getContext().getString(i11) : null;
                b();
            }
        }
        this.f5603j = toolbar.getNavigationContentDescription();
        toolbar.setNavigationOnClickListener(new c(this));
    }

    public final void a(int i9) {
        View view;
        int i10 = this.f5595b ^ i9;
        this.f5595b = i9;
        if (i10 != 0) {
            if ((i10 & 4) != 0) {
                if ((i9 & 4) != 0) {
                    b();
                }
                int i11 = this.f5595b & 4;
                Toolbar toolbar = this.f5594a;
                if (i11 != 0) {
                    Drawable drawable = this.f5599f;
                    if (drawable == null) {
                        drawable = this.f5608o;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i10 & 3) != 0) {
                c();
            }
            int i12 = i10 & 8;
            Toolbar toolbar2 = this.f5594a;
            if (i12 != 0) {
                if ((i9 & 8) != 0) {
                    toolbar2.setTitle(this.f5601h);
                    toolbar2.setSubtitle(this.f5602i);
                } else {
                    toolbar2.setTitle((CharSequence) null);
                    toolbar2.setSubtitle((CharSequence) null);
                }
            }
            if ((i10 & 16) == 0 || (view = this.f5596c) == null) {
                return;
            }
            if ((i9 & 16) != 0) {
                toolbar2.addView(view);
            } else {
                toolbar2.removeView(view);
            }
        }
    }

    public final void b() {
        if ((this.f5595b & 4) != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(this.f5603j);
            Toolbar toolbar = this.f5594a;
            if (zIsEmpty) {
                toolbar.setNavigationContentDescription(this.f5607n);
            } else {
                toolbar.setNavigationContentDescription(this.f5603j);
            }
        }
    }

    public final void c() {
        Drawable drawable;
        int i9 = this.f5595b;
        if ((i9 & 2) == 0) {
            drawable = null;
        } else if ((i9 & 1) == 0 || (drawable = this.f5598e) == null) {
            drawable = this.f5597d;
        }
        this.f5594a.setLogo(drawable);
    }
}
