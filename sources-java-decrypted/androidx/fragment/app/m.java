package androidx.fragment.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.nezukosamp.game.R;

/* JADX INFO: loaded from: classes.dex */
public class m extends r implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public boolean A0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public Handler f1396m0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f1405v0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public Dialog f1407x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f1408y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f1409z0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final androidx.activity.f f1397n0 = new androidx.activity.f(10, this);

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final j f1398o0 = new j(this);

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final k f1399p0 = new k(this);

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f1400q0 = 0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f1401r0 = 0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f1402s0 = true;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f1403t0 = true;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f1404u0 = -1;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final d.g0 f1406w0 = new d.g0(26, this);
    public boolean B0 = false;

    @Override // androidx.fragment.app.r
    public final void A(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.A(layoutInflater, viewGroup, bundle);
        if (this.X != null || this.f1407x0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f1407x0.onRestoreInstanceState(bundle2);
    }

    public final void I(boolean z, boolean z8) {
        if (this.f1409z0) {
            return;
        }
        this.f1409z0 = true;
        this.A0 = false;
        Dialog dialog = this.f1407x0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f1407x0.dismiss();
            if (!z8) {
                if (Looper.myLooper() == this.f1396m0.getLooper()) {
                    onDismiss(this.f1407x0);
                } else {
                    this.f1396m0.post(this.f1397n0);
                }
            }
        }
        this.f1408y0 = true;
        if (this.f1404u0 >= 0) {
            k0 k0VarG = g();
            int i9 = this.f1404u0;
            if (i9 < 0) {
                throw new IllegalArgumentException(a2.a.k("Bad id: ", i9));
            }
            k0VarG.v(new i0(k0VarG, null, i9), z);
            this.f1404u0 = -1;
            return;
        }
        a aVar = new a(g());
        aVar.f1295p = true;
        k0 k0Var = this.K;
        if (k0Var != null && k0Var != aVar.f1296q) {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
        }
        aVar.b(new s0(3, this));
        if (z) {
            aVar.d(true);
        } else {
            aVar.d(false);
        }
    }

    public Dialog J() {
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new androidx.activity.o(C(), this.f1401r0);
    }

    public final Dialog K() {
        Dialog dialog = this.f1407x0;
        if (dialog != null) {
            return dialog;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    @Override // androidx.fragment.app.r
    public final i8.l a() {
        return new l(this, new o(this));
    }

    @Override // androidx.fragment.app.r
    public final void l() {
        this.V = true;
    }

    @Override // androidx.fragment.app.r
    public final void n(Context context) {
        super.n(context);
        this.f1455h0.d(this.f1406w0);
        if (this.A0) {
            return;
        }
        this.f1409z0 = false;
    }

    @Override // androidx.fragment.app.r
    public void o(Bundle bundle) {
        super.o(bundle);
        this.f1396m0 = new Handler();
        this.f1403t0 = this.P == 0;
        if (bundle != null) {
            this.f1400q0 = bundle.getInt("android:style", 0);
            this.f1401r0 = bundle.getInt("android:theme", 0);
            this.f1402s0 = bundle.getBoolean("android:cancelable", true);
            this.f1403t0 = bundle.getBoolean("android:showsDialog", this.f1403t0);
            this.f1404u0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f1408y0) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        I(true, true);
    }

    @Override // androidx.fragment.app.r
    public final void q() {
        this.V = true;
        Dialog dialog = this.f1407x0;
        if (dialog != null) {
            this.f1408y0 = true;
            dialog.setOnDismissListener(null);
            this.f1407x0.dismiss();
            if (!this.f1409z0) {
                onDismiss(this.f1407x0);
            }
            this.f1407x0 = null;
            this.B0 = false;
        }
    }

    @Override // androidx.fragment.app.r
    public final void r() {
        this.V = true;
        if (!this.A0 && !this.f1409z0) {
            this.f1409z0 = true;
        }
        d.g0 g0Var = this.f1406w0;
        androidx.lifecycle.b0 b0Var = this.f1455h0;
        b0Var.getClass();
        androidx.lifecycle.b0.a("removeObserver");
        androidx.lifecycle.a0 a0Var = (androidx.lifecycle.a0) b0Var.f1534b.d(g0Var);
        if (a0Var == null) {
            return;
        }
        a0Var.e();
        a0Var.a(false);
    }

    @Override // androidx.fragment.app.r
    public final LayoutInflater s(Bundle bundle) {
        LayoutInflater layoutInflaterS = super.s(bundle);
        boolean z = this.f1403t0;
        if (!z || this.f1405v0) {
            if (Log.isLoggable("FragmentManager", 2)) {
                String str = "getting layout inflater for DialogFragment " + this;
                StringBuilder sb = !this.f1403t0 ? new StringBuilder("mShowsDialog = false: ") : new StringBuilder("mCreatingDialog = true: ");
                sb.append(str);
                Log.d("FragmentManager", sb.toString());
            }
            return layoutInflaterS;
        }
        if (z && !this.B0) {
            try {
                this.f1405v0 = true;
                Dialog dialogJ = J();
                this.f1407x0 = dialogJ;
                if (this.f1403t0) {
                    int i9 = this.f1400q0;
                    if (i9 == 1 || i9 == 2) {
                        dialogJ.requestWindowFeature(1);
                    } else if (i9 == 3) {
                        Window window = dialogJ.getWindow();
                        if (window != null) {
                            window.addFlags(24);
                        }
                        dialogJ.requestWindowFeature(1);
                    }
                    Context contextE = e();
                    if (contextE instanceof Activity) {
                        this.f1407x0.setOwnerActivity((Activity) contextE);
                    }
                    this.f1407x0.setCancelable(this.f1402s0);
                    this.f1407x0.setOnCancelListener(this.f1398o0);
                    this.f1407x0.setOnDismissListener(this.f1399p0);
                    this.B0 = true;
                } else {
                    this.f1407x0 = null;
                }
                this.f1405v0 = false;
            } catch (Throwable th) {
                this.f1405v0 = false;
                throw th;
            }
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
        }
        Dialog dialog = this.f1407x0;
        return dialog != null ? layoutInflaterS.cloneInContext(dialog.getContext()) : layoutInflaterS;
    }

    @Override // androidx.fragment.app.r
    public void v(Bundle bundle) {
        Dialog dialog = this.f1407x0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i9 = this.f1400q0;
        if (i9 != 0) {
            bundle.putInt("android:style", i9);
        }
        int i10 = this.f1401r0;
        if (i10 != 0) {
            bundle.putInt("android:theme", i10);
        }
        boolean z = this.f1402s0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z8 = this.f1403t0;
        if (!z8) {
            bundle.putBoolean("android:showsDialog", z8);
        }
        int i11 = this.f1404u0;
        if (i11 != -1) {
            bundle.putInt("android:backStackId", i11);
        }
    }

    @Override // androidx.fragment.app.r
    public void w() {
        this.V = true;
        Dialog dialog = this.f1407x0;
        if (dialog != null) {
            this.f1408y0 = false;
            dialog.show();
            View decorView = this.f1407x0.getWindow().getDecorView();
            q4.a.w0(decorView, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            s4.h.d0(decorView, this);
        }
    }

    @Override // androidx.fragment.app.r
    public void x() {
        this.V = true;
        Dialog dialog = this.f1407x0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.r
    public final void z(Bundle bundle) {
        Bundle bundle2;
        this.V = true;
        if (this.f1407x0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f1407x0.onRestoreInstanceState(bundle2);
    }
}
