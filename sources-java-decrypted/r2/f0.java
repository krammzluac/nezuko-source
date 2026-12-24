package r2;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f7846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7848d;

    public f0(int i9, Class cls, int i10, int i11) {
        this.f7845a = i9;
        this.f7846b = cls;
        this.f7848d = i10;
        this.f7847c = i11;
    }

    public final Object a(View view) {
        if (Build.VERSION.SDK_INT < this.f7847c) {
            Object tag = view.getTag(this.f7845a);
            if (this.f7846b.isInstance(tag)) {
                return tag;
            }
            return null;
        }
        int i9 = ((d0) this).f7833e;
        switch (i9) {
            case 0:
                switch (i9) {
                    case 0:
                        return Boolean.valueOf(r0.d(view));
                    default:
                        return Boolean.valueOf(r0.c(view));
                }
            case 1:
                switch (i9) {
                    case 1:
                        return r0.b(view);
                    default:
                        return t0.a(view);
                }
            case 2:
                switch (i9) {
                    case 1:
                        return r0.b(view);
                    default:
                        return t0.a(view);
                }
            default:
                switch (i9) {
                    case 0:
                        return Boolean.valueOf(r0.d(view));
                    default:
                        return Boolean.valueOf(r0.c(view));
                }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0088  */
    /* JADX WARN: Failed to find 'out' block for switch in B:23:0x0065. Please report as an issue. */
    public final void b(View view, Object obj) {
        boolean zEquals;
        boolean z;
        if (Build.VERSION.SDK_INT >= this.f7847c) {
            int i9 = ((d0) this).f7833e;
            switch (i9) {
                case 0:
                    Boolean bool = (Boolean) obj;
                    switch (i9) {
                        case 0:
                            r0.i(view, bool.booleanValue());
                            break;
                        default:
                            r0.g(view, bool.booleanValue());
                            break;
                    }
                    break;
                case 1:
                    CharSequence charSequence = (CharSequence) obj;
                    switch (i9) {
                        case 1:
                            r0.h(view, charSequence);
                            break;
                        default:
                            t0.b(view, charSequence);
                            break;
                    }
                    break;
                case 2:
                    CharSequence charSequence2 = (CharSequence) obj;
                    switch (i9) {
                        case 1:
                            r0.h(view, charSequence2);
                            break;
                        default:
                            t0.b(view, charSequence2);
                            break;
                    }
                    break;
                default:
                    Boolean bool2 = (Boolean) obj;
                    switch (i9) {
                        case 0:
                            r0.i(view, bool2.booleanValue());
                            break;
                        default:
                            r0.g(view, bool2.booleanValue());
                            break;
                    }
                    break;
            }
        }
        Object objA = a(view);
        boolean z8 = false;
        int i10 = ((d0) this).f7833e;
        switch (i10) {
            case 0:
                Boolean bool3 = (Boolean) objA;
                Boolean bool4 = (Boolean) obj;
                switch (i10) {
                    case 0:
                        if ((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue())) {
                            z8 = true;
                        }
                        break;
                    default:
                        if ((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue())) {
                            z8 = true;
                        }
                        break;
                }
                z = !z8;
                break;
            case 1:
                CharSequence charSequence3 = (CharSequence) objA;
                CharSequence charSequence4 = (CharSequence) obj;
                switch (i10) {
                    case 1:
                        zEquals = TextUtils.equals(charSequence3, charSequence4);
                        break;
                    default:
                        zEquals = TextUtils.equals(charSequence3, charSequence4);
                        break;
                }
                z = !zEquals;
                break;
            case 2:
                CharSequence charSequence5 = (CharSequence) objA;
                CharSequence charSequence6 = (CharSequence) obj;
                switch (i10) {
                    case 1:
                        zEquals = TextUtils.equals(charSequence5, charSequence6);
                        break;
                    default:
                        zEquals = TextUtils.equals(charSequence5, charSequence6);
                        break;
                }
                z = !zEquals;
                break;
            default:
                Boolean bool5 = (Boolean) objA;
                Boolean bool6 = (Boolean) obj;
                switch (i10) {
                    case 0:
                        if ((bool5 != null && bool5.booleanValue()) == (bool6 != null && bool6.booleanValue())) {
                            z8 = true;
                        }
                        break;
                    default:
                        if ((bool5 != null && bool5.booleanValue()) == (bool6 != null && bool6.booleanValue())) {
                            z8 = true;
                        }
                        break;
                }
                z = !z8;
                break;
        }
        if (z) {
            View.AccessibilityDelegate accessibilityDelegateC = y0.c(view);
            c cVar = accessibilityDelegateC == null ? null : accessibilityDelegateC instanceof a ? ((a) accessibilityDelegateC).f7813a : new c(accessibilityDelegateC);
            if (cVar == null) {
                cVar = new c();
            }
            y0.p(view, cVar);
            view.setTag(this.f7845a, obj);
            y0.i(view, this.f7848d);
        }
    }
}
