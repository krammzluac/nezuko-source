package r2;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewParent f7899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewParent f7900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f7901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7902d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f7903e;

    public u(View view) {
        this.f7901c = view;
    }

    public final boolean a(float f9, float f10, boolean z) {
        ViewParent viewParentF;
        if (!this.f7902d || (viewParentF = f(0)) == null) {
            return false;
        }
        try {
            return e1.a(viewParentF, this.f7901c, f9, f10, z);
        } catch (AbstractMethodError e9) {
            Log.e("ViewParentCompat", "ViewParent " + viewParentF + " does not implement interface method onNestedFling", e9);
            return false;
        }
    }

    public final boolean b(float f9, float f10) {
        ViewParent viewParentF;
        if (!this.f7902d || (viewParentF = f(0)) == null) {
            return false;
        }
        try {
            return e1.b(viewParentF, this.f7901c, f9, f10);
        } catch (AbstractMethodError e9) {
            Log.e("ViewParentCompat", "ViewParent " + viewParentF + " does not implement interface method onNestedPreFling", e9);
            return false;
        }
    }

    public final boolean c(int i9, int i10, int i11, int[] iArr, int[] iArr2) {
        ViewParent viewParentF;
        int i12;
        int i13;
        int[] iArr3;
        if (!this.f7902d || (viewParentF = f(i11)) == null) {
            return false;
        }
        if (i9 == 0 && i10 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        View view = this.f7901c;
        if (iArr2 != null) {
            view.getLocationInWindow(iArr2);
            i12 = iArr2[0];
            i13 = iArr2[1];
        } else {
            i12 = 0;
            i13 = 0;
        }
        if (iArr == null) {
            if (this.f7903e == null) {
                this.f7903e = new int[2];
            }
            iArr3 = this.f7903e;
        } else {
            iArr3 = iArr;
        }
        iArr3[0] = 0;
        iArr3[1] = 0;
        View view2 = this.f7901c;
        if (viewParentF instanceof v) {
            ((v) viewParentF).c(view2, i9, i10, iArr3, i11);
        } else if (i11 == 0) {
            try {
                e1.c(viewParentF, view2, i9, i10, iArr3);
            } catch (AbstractMethodError e9) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentF + " does not implement interface method onNestedPreScroll", e9);
            }
        }
        if (iArr2 != null) {
            view.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i12;
            iArr2[1] = iArr2[1] - i13;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    public final void d(int i9, int i10, int i11, int i12, int[] iArr, int i13, int[] iArr2) {
        e(i9, i10, i11, i12, iArr, i13, iArr2);
    }

    public final boolean e(int i9, int i10, int i11, int i12, int[] iArr, int i13, int[] iArr2) {
        ViewParent viewParentF;
        int i14;
        int i15;
        int[] iArr3;
        if (!this.f7902d || (viewParentF = f(i13)) == null) {
            return false;
        }
        if (i9 == 0 && i10 == 0 && i11 == 0 && i12 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        View view = this.f7901c;
        if (iArr != null) {
            view.getLocationInWindow(iArr);
            i14 = iArr[0];
            i15 = iArr[1];
        } else {
            i14 = 0;
            i15 = 0;
        }
        if (iArr2 == null) {
            if (this.f7903e == null) {
                this.f7903e = new int[2];
            }
            int[] iArr4 = this.f7903e;
            iArr4[0] = 0;
            iArr4[1] = 0;
            iArr3 = iArr4;
        } else {
            iArr3 = iArr2;
        }
        View view2 = this.f7901c;
        if (viewParentF instanceof w) {
            ((w) viewParentF).d(view2, i9, i10, i11, i12, i13, iArr3);
        } else {
            iArr3[0] = iArr3[0] + i11;
            iArr3[1] = iArr3[1] + i12;
            if (viewParentF instanceof v) {
                ((v) viewParentF).e(view2, i9, i10, i11, i12, i13);
            } else if (i13 == 0) {
                try {
                    e1.d(viewParentF, view2, i9, i10, i11, i12);
                } catch (AbstractMethodError e9) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentF + " does not implement interface method onNestedScroll", e9);
                }
            }
        }
        if (iArr != null) {
            view.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i14;
            iArr[1] = iArr[1] - i15;
        }
        return true;
    }

    public final ViewParent f(int i9) {
        if (i9 == 0) {
            return this.f7899a;
        }
        if (i9 != 1) {
            return null;
        }
        return this.f7900b;
    }

    public final boolean g(int i9) {
        return f(i9) != null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077 A[SYNTHETIC] */
    public final boolean h(int i9, int i10) {
        boolean zF;
        if (g(i10)) {
            return true;
        }
        if (!this.f7902d) {
            return false;
        }
        View view = this.f7901c;
        View view2 = view;
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            boolean z = parent instanceof v;
            if (z) {
                zF = ((v) parent).f(view2, view, i9, i10);
            } else {
                if (i10 == 0) {
                    try {
                        zF = e1.f(parent, view2, view, i9);
                    } catch (AbstractMethodError e9) {
                        Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e9);
                    }
                }
                if (parent instanceof View) {
                    view2 = parent;
                }
            }
            if (zF) {
                if (i10 == 0) {
                    this.f7899a = parent;
                } else if (i10 == 1) {
                    this.f7900b = parent;
                }
                if (z) {
                    ((v) parent).a(view2, view, i9, i10);
                } else if (i10 == 0) {
                    try {
                        e1.e(parent, view2, view, i9);
                    } catch (AbstractMethodError e10) {
                        Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e10);
                    }
                }
                return true;
            }
            if (parent instanceof View) {
                view2 = parent;
            }
        }
        return false;
    }

    public final void i(int i9) {
        ViewParent viewParentF = f(i9);
        if (viewParentF != null) {
            boolean z = viewParentF instanceof v;
            View view = this.f7901c;
            if (z) {
                ((v) viewParentF).b(view, i9);
            } else if (i9 == 0) {
                try {
                    e1.g(viewParentF, view);
                } catch (AbstractMethodError e9) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentF + " does not implement interface method onStopNestedScroll", e9);
                }
            }
            if (i9 == 0) {
                this.f7899a = null;
            } else {
                if (i9 != 1) {
                    return;
                }
                this.f7900b = null;
            }
        }
    }
}
