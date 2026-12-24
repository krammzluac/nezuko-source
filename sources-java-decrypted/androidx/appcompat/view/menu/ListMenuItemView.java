package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import c.a;
import com.nezukosamp.game.R;
import d.e;
import i.d0;
import i.o;
import i.q;
import java.util.WeakHashMap;
import r2.h0;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements d0, AbsListView.SelectionBoundsAdjuster {
    public LinearLayout A;
    public final Drawable B;
    public final int C;
    public final Context D;
    public boolean E;
    public final Drawable F;
    public final boolean G;
    public LayoutInflater H;
    public boolean I;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public q f613s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ImageView f614t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public RadioButton f615u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public TextView f616v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public CheckBox f617w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public TextView f618x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ImageView f619y;
    public ImageView z;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e eVarY = e.y(getContext(), attributeSet, a.f2370r, R.attr.listMenuViewStyle);
        this.B = eVarY.m(5);
        this.C = eVarY.s(1, -1);
        this.E = eVarY.i(7, false);
        this.D = context;
        this.F = eVarY.m(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.G = typedArrayObtainStyledAttributes.hasValue(0);
        eVarY.z();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.H == null) {
            this.H = LayoutInflater.from(getContext());
        }
        return this.H;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.f619y;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.z;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.z.getLayoutParams();
        rect.top = this.z.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0038  */
    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    @Override // i.d0
    public final void e(q qVar) {
        boolean z;
        int i9;
        int i10;
        String string;
        this.f613s = qVar;
        setVisibility(qVar.isVisible() ? 0 : 8);
        setTitle(qVar.f5108e);
        setCheckable(qVar.isCheckable());
        if (qVar.f5117n.o()) {
            if ((qVar.f5117n.n() ? qVar.f5113j : qVar.f5111h) != 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        qVar.f5117n.n();
        if (z) {
            q qVar2 = this.f613s;
            if (qVar2.f5117n.o()) {
                i9 = (qVar2.f5117n.n() ? qVar2.f5113j : qVar2.f5111h) == 0 ? 8 : 0;
            }
        }
        if (i9 == 0) {
            TextView textView = this.f618x;
            q qVar3 = this.f613s;
            char c9 = qVar3.f5117n.n() ? qVar3.f5113j : qVar3.f5111h;
            if (c9 == 0) {
                string = "";
            } else {
                o oVar = qVar3.f5117n;
                Resources resources = oVar.f5077a.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(oVar.f5077a).hasPermanentMenuKey()) {
                    sb.append(resources.getString(R.string.abc_prepend_shortcut_label));
                }
                int i11 = oVar.n() ? qVar3.f5114k : qVar3.f5112i;
                q.c(sb, i11, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label));
                q.c(sb, i11, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label));
                q.c(sb, i11, 2, resources.getString(R.string.abc_menu_alt_shortcut_label));
                q.c(sb, i11, 1, resources.getString(R.string.abc_menu_shift_shortcut_label));
                q.c(sb, i11, 4, resources.getString(R.string.abc_menu_sym_shortcut_label));
                q.c(sb, i11, 8, resources.getString(R.string.abc_menu_function_shortcut_label));
                if (c9 == '\b') {
                    i10 = R.string.abc_menu_delete_shortcut_label;
                } else if (c9 != '\n') {
                    if (c9 != ' ') {
                        sb.append(c9);
                    } else {
                        i10 = R.string.abc_menu_space_shortcut_label;
                    }
                    string = sb.toString();
                } else {
                    i10 = R.string.abc_menu_enter_shortcut_label;
                }
                sb.append(resources.getString(i10));
                string = sb.toString();
            }
            textView.setText(string);
        }
        if (this.f618x.getVisibility() != i9) {
            this.f618x.setVisibility(i9);
        }
        setIcon(qVar.getIcon());
        setEnabled(qVar.isEnabled());
        setSubMenuArrowVisible(qVar.hasSubMenu());
        setContentDescription(qVar.f5120q);
    }

    @Override // i.d0
    public q getItemData() {
        return this.f613s;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        WeakHashMap weakHashMap = y0.f7923a;
        h0.q(this, this.B);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f616v = textView;
        int i9 = this.C;
        if (i9 != -1) {
            textView.setTextAppearance(this.D, i9);
        }
        this.f618x = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f619y = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.F);
        }
        this.z = (ImageView) findViewById(R.id.group_divider);
        this.A = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        if (this.f614t != null && this.E) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f614t.getLayoutParams();
            int i11 = layoutParams.height;
            if (i11 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i11;
            }
        }
        super.onMeasure(i9, i10);
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        View view;
        if (!z && this.f615u == null && this.f617w == null) {
            return;
        }
        if ((this.f613s.f5127x & 4) != 0) {
            if (this.f615u == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f615u = radioButton;
                LinearLayout linearLayout = this.A;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f615u;
            view = this.f617w;
        } else {
            if (this.f617w == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f617w = checkBox;
                LinearLayout linearLayout2 = this.A;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f617w;
            view = this.f615u;
        }
        if (z) {
            compoundButton.setChecked(this.f613s.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f617w;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f615u;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if ((this.f613s.f5127x & 4) != 0) {
            if (this.f615u == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f615u = radioButton;
                LinearLayout linearLayout = this.A;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f615u;
        } else {
            if (this.f617w == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f617w = checkBox;
                LinearLayout linearLayout2 = this.A;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f617w;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.I = z;
        this.E = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.z;
        if (imageView != null) {
            imageView.setVisibility((this.G || !z) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        this.f613s.f5117n.getClass();
        boolean z = this.I;
        if (z || this.E) {
            ImageView imageView = this.f614t;
            if (imageView == null && drawable == null && !this.E) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f614t = imageView2;
                LinearLayout linearLayout = this.A;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.E) {
                this.f614t.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f614t;
            if (!z) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f614t.getVisibility() != 0) {
                this.f614t.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        int i9;
        TextView textView;
        if (charSequence != null) {
            this.f616v.setText(charSequence);
            if (this.f616v.getVisibility() == 0) {
                return;
            }
            textView = this.f616v;
            i9 = 0;
        } else {
            i9 = 8;
            if (this.f616v.getVisibility() == 8) {
                return;
            } else {
                textView = this.f616v;
            }
        }
        textView.setVisibility(i9);
    }
}
