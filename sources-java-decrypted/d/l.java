package d;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.nezukosamp.game.R;

/* JADX INFO: loaded from: classes.dex */
public final class l {
    public TextView A;
    public TextView B;
    public View C;
    public ListAdapter D;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final boolean J;
    public final j K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f3698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Window f3699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f3701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f3702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AlertController$RecycleListView f3703g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f3704h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3705i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Button f3707k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f3708l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Message f3709m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Drawable f3710n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Button f3711o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f3712p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Message f3713q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Drawable f3714r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Button f3715s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public CharSequence f3716t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Message f3717u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Drawable f3718v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public NestedScrollView f3719w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Drawable f3721y;
    public ImageView z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3706j = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f3720x = 0;
    public int E = -1;
    public final d L = new d(0, this);

    public l(Context context, m mVar, Window window) {
        this.f3697a = context;
        this.f3698b = mVar;
        this.f3699c = window;
        this.K = new j(mVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, c.a.f2357e, R.attr.alertDialogStyle, 0);
        this.F = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.getResourceId(2, 0);
        this.G = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.H = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        this.I = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.J = typedArrayObtainStyledAttributes.getBoolean(6, true);
        this.f3700d = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        mVar.h().g(1);
    }

    public static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public static void b(View view, View view2, View view3) {
        if (view2 != null) {
            view2.setVisibility(view.canScrollVertically(-1) ? 0 : 4);
        }
        if (view3 != null) {
            view3.setVisibility(view.canScrollVertically(1) ? 0 : 4);
        }
    }

    public static ViewGroup c(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    public final void d(int i9, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        Message messageObtainMessage = onClickListener != null ? this.K.obtainMessage(i9, onClickListener) : null;
        if (i9 == -3) {
            this.f3716t = charSequence;
            this.f3717u = messageObtainMessage;
            this.f3718v = null;
        } else if (i9 == -2) {
            this.f3712p = charSequence;
            this.f3713q = messageObtainMessage;
            this.f3714r = null;
        } else {
            if (i9 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f3708l = charSequence;
            this.f3709m = messageObtainMessage;
            this.f3710n = null;
        }
    }
}
