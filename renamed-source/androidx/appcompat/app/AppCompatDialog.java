// [reconstructed] Original obfuscated name: d.m
// [reconstructed] Recovered name: androidx.appcompat.app.AppCompatDialog (confidence: Tinggi)
// [reconstructed] Evidence: extends ComponentDialog, `getDelegate()`, `setContentView` overload; dibuat `p0Var.a()`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.nezukosamp.game.R;
import j.b2;
import java.util.WeakHashMap;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public final class AppCompatDialog extends androidx.activity.o implements DialogInterface, q {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public c0 f3726v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final d0 f3727w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final l f3728x;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v1, types: [d.d0] */
    public AppCompatDialog(Context context, int i9) {
        int iM = m(context, i9);
        super(context, i(context, iM));
        this.f3727w = new r2.l() { // from class: d.d0
            @Override // r2.l
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.f3636s.s(keyEvent);
            }
        };
        r rVarH = h();
        ((c0) rVarH).f3617e0 = i(context, iM);
        rVarH.d();
        this.f3728x = new l(getContext(), this, getWindow());
    }

    public static int i(Context context, int i9) {
        if (i9 != 0) {
            return i9;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    public static int AppCompatDialog(Context context, int i9) {
        if (((i9 >>> 24) & 255) >= 1) {
            return i9;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // androidx.activity.o, android.app.Dialog
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c0 c0Var = (c0) h();
        c0Var.v();
        ((ViewGroup) c0Var.L.findViewById(android.R.id.content)).addView(view, layoutParams);
        c0Var.f3632x.a(c0Var.f3631w.getCallback());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final void dismiss() {
        super.dismiss();
        h().e();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.u(this.f3727w, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final View findViewById(int i9) {
        c0 c0Var = (c0) h();
        c0Var.v();
        return c0Var.f3631recovered.w.RoundedCornerShapeFactoryindViewById(i9);
    }

    public final r h() {
        if (this.f3726v == null) {
            o.c cVar = r.f3766s;
            this.f3726v = new c0(getContext(), getWindow(), this, this);
        }
        return this.f3726v;
    }

    @Override // android.app.Dialog
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final void invalidateOptionsMenu() {
        h().c();
    }

    public final void k(Bundle bundle) {
        h().a();
        super.onCreate(bundle);
        h().d();
    }

    @Override // androidx.activity.o, android.app.Dialog
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final void onStop() {
        super.onStop();
        c0 c0Var = (c0) h();
        c0Var.z();
        b bVar = c0Var.z;
        if (bVar != null) {
            bVar.m(false);
        }
    }

    @Override // androidx.activity.o, android.app.Dialog
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final void setContentView(int i9) {
        h().h(i9);
    }

    @Override // androidx.activity.o, android.app.Dialog
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final void setContentView(View view) {
        h().i(view);
    }

    /* JADX WARN: Code duplicated, block: B:124:0x02d3 A[PHI: r4
      0x02d3: PHI (r4v5 android.view.View) = (r4v4 android.view.View), (r4v13 android.view.View) binds: [B:123:0x02d1, B:120:0x02c7] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.activity.o, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i9;
        View view;
        View viewFindViewById;
        ListAdapter listAdapter;
        View view2;
        View view3;
        f fVar;
        View viewFindViewById2;
        Button button;
        k(bundle);
        l lVar = this.f3728x;
        lVar.f3698b.setContentView(lVar.F);
        Window window = lVar.f3699c;
        View viewFindViewById3 = windorecovered.w.RoundedCornerShapeFactoryindViewById(R.iandroidx.appcompat.app.AppCompatActivityarentPanel);
        View viewFindViewById4 = viewFindViewById3.findViewById(R.id.topPanel);
        View viewFindViewById5 = viewFindViewById3.findViewById(R.id.contentPanel);
        View viewFindViewById6 = viewFindViewById3.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(R.id.customPanel);
        View viewInflate = lVar.f3704h;
        int i10 = 0;
        Context context = lVar.f3697a;
        if (viewInflate == null) {
            viewInflate = lVar.f3705i != 0 ? LayoutInflater.from(context).inflate(lVar.f3705i, viewGroup, false) : null;
        }
        boolean z = viewInflate != null;
        if (!z || !l.a(viewInflate)) {
            window.setFlags(131072, 131072);
        }
        if (z) {
            FrameLayout frameLayout = (FrameLayout) windorecovered.w.RoundedCornerShapeFactoryindViewById(R.id.custom);
            frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
            if (lVar.f3706j) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (lVar.f3703g != null) {
                ((LinearLayout.LayoutParams) ((b2) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View viewFindViewById7 = viewGroup.findViewById(R.id.topPanel);
        View viewFindViewById8 = viewGroup.findViewById(R.id.contentPanel);
        View viewFindViewById9 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup viewGroupC = l.c(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupC2 = l.c(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupC3 = l.c(viewFindViewById9, viewFindViewById6);
        NestedScrollView nestedScrollView = (NestedScrollView) windorecovered.w.RoundedCornerShapeFactoryindViewById(R.id.scrollView);
        lVar.f3719w = nestedScrollView;
        nestedScrollView.setFocusable(false);
        lVar.f3719w.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupC2.findViewById(android.R.iandroidx.appcompat.app.AppCompatDialogessage);
        lVar.B = textView;
        if (textView != null) {
            CharSequence charSequence = lVar.f3702f;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setVisibility(8);
                lVar.f3719w.removeView(lVar.B);
                if (lVar.f3703g != null) {
                    ViewGroup viewGroup2 = (ViewGroup) lVar.f3719w.getParent();
                    int iIndexOfChild = viewGroup2.indexOfChild(lVar.f3719w);
                    viewGroup2.removeViewAt(iIndexOfChild);
                    viewGroup2.addView(lVar.f3703g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    viewGroupC2.setVisibility(8);
                }
            }
        }
        Button button2 = (Button) viewGroupC3.findViewById(android.R.id.button1);
        lVar.f3707k = button2;
        d dVar = lVar.L;
        button2.setOnClickListener(dVar);
        boolean zIsEmpty = TextUtils.isEmpty(lVar.f3708l);
        int i11 = lVar.f3700d;
        if (zIsEmpty && lVar.f3710n == null) {
            lVar.f3707k.setVisibility(8);
            i9 = 0;
        } else {
            lVar.f3707k.setText(lVar.f3708l);
            Drawable drawable = lVar.f3710n;
            if (drawable != null) {
                drawable.setBounds(0, 0, i11, i11);
                lVar.f3707k.setCompoundDrawables(lVar.f3710n, null, null, null);
            }
            lVar.f3707k.setVisibility(0);
            i9 = 1;
        }
        Button button3 = (Button) viewGroupC3.findViewById(android.R.id.button2);
        lVar.f3711o = button3;
        button3.setOnClickListener(dVar);
        if (TextUtils.isEmpty(lVar.f3712p) && lVar.f3714r == null) {
            lVar.f3711o.setVisibility(8);
        } else {
            lVar.f3711o.setText(lVar.f3712p);
            Drawable drawable2 = lVar.f3714r;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, i11, i11);
                lVar.f3711o.setCompoundDrawables(lVar.f3714r, null, null, null);
            }
            lVar.f3711o.setVisibility(0);
            i9 |= 2;
        }
        Button button4 = (Button) viewGroupC3.findViewById(android.R.id.button3);
        lVar.f3715s = button4;
        button4.setOnClickListener(dVar);
        if (TextUtils.isEmpty(lVar.f3716t) && lVar.f3718v == null) {
            lVar.f3715s.setVisibility(8);
            view = null;
        } else {
            lVar.f3715s.setText(lVar.f3716t);
            Drawable drawable3 = lVar.f3718v;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, i11, i11);
                view = null;
                lVar.f3715s.setCompoundDrawables(lVar.f3718v, null, null, null);
            } else {
                view = null;
            }
            lVar.f3715s.setVisibility(0);
            i9 |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i9 == 1) {
                button = lVar.f3707k;
            } else if (i9 == 2) {
                button = lVar.f3711o;
            } else if (i9 == 4) {
                button = lVar.f3715s;
            }
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
            layoutParams.gravity = 1;
            layoutParamrecovered.s.TapGestureDetectorKteight = 0.5f;
            button.setLayoutParams(layoutParams);
        }
        if (i9 == 0) {
            viewGroupC3.setVisibility(8);
        }
        if (lVar.C != null) {
            viewGroupC.addView(lVar.C, 0, new ViewGroup.LayoutParams(-1, -2));
            windorecovered.w.RoundedCornerShapeFactoryindViewById(R.id.title_template).setVisibility(8);
        } else {
            lVar.z = (ImageView) windorecovered.w.RoundedCornerShapeFactoryindViewById(android.R.irecovered.d.AndroidxAppcompatAppAlertDialogcon);
            if ((!TextUtils.isEmpty(lVar.f3701e)) && lVar.J) {
                TextView textView2 = (TextView) windorecovered.w.RoundedCornerShapeFactoryindViewById(R.id.alertTitle);
                lVar.A = textView2;
                textView2.setText(lVar.f3701e);
                int i12 = lVar.f3720x;
                if (i12 != 0) {
                    lVar.z.setImageResource(i12);
                } else {
                    Drawable drawable4 = lVar.f3721y;
                    if (drawable4 != null) {
                        lVar.z.setImageDrawable(drawable4);
                    } else {
                        lVar.A.setPadding(lVar.z.getPaddingLeft(), lVar.z.getPaddingTop(), lVar.z.getPaddingRight(), lVar.z.getPaddingBottom());
                        lVar.z.setVisibility(8);
                    }
                }
            } else {
                windorecovered.w.RoundedCornerShapeFactoryindViewById(R.id.title_template).setVisibility(8);
                lVar.z.setVisibility(8);
                viewGroupC.setVisibility(8);
            }
        }
        boolean z8 = viewGroup.getVisibility() != 8;
        int i13 = (viewGroupC == null || viewGroupC.getVisibility() == 8) ? 0 : 1;
        boolean z9 = viewGroupC3.getVisibility() != 8;
        if (!z9 && (viewFindViewById2 = viewGroupC2.findViewById(R.id.textSpacerNoButtons)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (i13 != 0) {
            NestedScrollView nestedScrollView2 = lVar.f3719w;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            viewFindViewById = (lVar.f3702f == null && lVar.f3703g == null) ? view : viewGroupC.findViewById(R.id.titleDividerNoCustom);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
        } else {
            viewFindViewById = viewGroupC2.findViewById(R.id.textSpacerNoTitle);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = lVar.f3703g;
        if (alertController$RecycleListView instanceof AlertController$RecycleListView) {
            alertController$RecycleListView.getClass();
            if (!z9 || i13 == 0) {
                alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i13 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListVierecovered.w.RoundedCornerShapeFactory608s, alertController$RecycleListView.getPaddingRight(), z9 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListVierecovered.w.RoundedCornerShapeFactory609t);
            }
        }
        if (!z8) {
            View view4 = lVar.f3703g;
            if (view4 == null) {
                view4 = lVar.f3719w;
            }
            if (view4 != null) {
                int i14 = (z9 ? 2 : 0) | i13;
                View viewFindViewById10 = windorecovered.w.RoundedCornerShapeFactoryindViewById(R.id.scrollIndicatorUp);
                View viewFindViewById11 = windorecovered.w.RoundedCornerShapeFactoryindViewById(R.id.scrollIndicatorDown);
                int i15 = Build.VERSION.SDK_INT;
                if (i15 >= 23) {
                    WeakHashMap weakHashMap = y0.f7923a;
                    if (i15 >= 23) {
                        r2.o0.d(view4, i14, 3);
                    }
                    if (viewFindViewById10 != null) {
                        viewGroupC2.removeView(viewFindViewById10);
                    }
                    if (viewFindViewById11 != null) {
                        viewGroupC2.removeView(viewFindViewById11);
                    }
                } else {
                    if (viewFindViewById10 != null && (i14 & 1) == 0) {
                        viewGroupC2.removeView(viewFindViewById10);
                        viewFindViewById10 = view;
                    }
                    if (viewFindViewById11 == null || (i14 & 2) != 0) {
                        view2 = viewFindViewById11;
                    } else {
                        viewGroupC2.removeView(viewFindViewById11);
                        view2 = view;
                    }
                    if (viewFindViewById10 != null || view2 != null) {
                        if (lVar.f3702f != null) {
                            lVar.f3719w.setOnScrollChangeListener(new e(lVar, viewFindViewById10, view2, i10));
                            view3 = lVar.f3719w;
                            fVar = new f(lVar, viewFindViewById10, view2, i10);
                        } else {
                            AlertController$RecycleListView alertController$RecycleListView2 = lVar.f3703g;
                            if (alertController$RecycleListView2 != null) {
                                alertController$RecycleListView2.setOnScrollListener(new g(viewFindViewById10, view2));
                                view3 = lVar.f3703g;
                                fVar = new f(lVar, viewFindViewById10, view2, 1);
                            } else {
                                if (viewFindViewById10 != null) {
                                    viewGroupC2.removeView(viewFindViewById10);
                                }
                                if (view2 != null) {
                                    viewGroupC2.removeView(view2);
                                }
                            }
                        }
                        view3.post(fVar);
                    }
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView3 = lVar.f3703g;
        if (alertController$RecycleListView3 == null || (listAdapter = lVar.D) == null) {
            return;
        }
        alertController$RecycleListView3.setAdapter(listAdapter);
        int i16 = lVar.E;
        if (i16 > -1) {
            alertController$RecycleListView3.setItemChecked(i16, true);
            alertController$RecycleListView3.setSelection(i16);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i9, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f3728x.f3719w;
        if (nestedScrollView == null || !nestedScrollView.j(keyEvent)) {
            return super.onKeyDown(i9, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i9, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f3728x.f3719w;
        if (nestedScrollView == null || !nestedScrollView.j(keyEvent)) {
            return super.onKeyUp(i9, keyEvent);
        }
        return true;
    }

    @Override // d.q
    public final /* bridge */ /* synthetic */ void onSupportActionModeFinished(h.c cVar) {
    }

    @Override // d.q
    public final /* bridge */ /* synthetic */ void onSupportActionModeStarted(h.c cVar) {
    }

    @Override // d.q
    public final /* bridge */ /* synthetic */ h.c onWindowStartingSupportActionMode(h.b bVar) {
        return null;
    }

    @Override // androidx.activity.o, android.app.Dialog
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        h().j(view, layoutParams);
    }

    @Override // android.app.Dialog
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final void setTitle(int i9) {
        supeandroidx.compose.foundation.BorderStrokeetTitle(i9);
        h().k(getContext().getString(i9));
    }

    public final void r(CharSequence charSequence) {
        supeandroidx.compose.foundation.BorderStrokeetTitle(charSequence);
        h().k(charSequence);
    }

    public final boolean s(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        r(charSequence);
        l lVar = this.f3728x;
        lVar.f3701e = charSequence;
        TextView textView = lVar.A;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
