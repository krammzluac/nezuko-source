package d;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.e1;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import j.l2;
import j.x3;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import r2.f2;
import r2.i2;
import r2.w1;
import r2.x1;
import r2.y0;
import r2.y1;

/* JADX INFO: loaded from: classes.dex */
public class g0 implements l2, i.b0, i.m, j.p, r2.y, r2.g, n2.c, r3.d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f3660s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object f3661t;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g0() {
        this(10);
        this.f3660s = 8;
    }

    public static Object s(Object[] objArr, int i9, androidx.fragment.app.n0 n0Var) {
        int i10;
        boolean z;
        int i11 = (i9 & 1) == 0 ? 400 : 700;
        boolean z8 = (i9 & 2) != 0;
        Object obj = null;
        int i12 = Integer.MAX_VALUE;
        for (Object obj2 : objArr) {
            int i13 = n0Var.f1419s;
            switch (i13) {
                case 0:
                    i10 = ((o2.h) obj2).f6852c;
                    break;
                default:
                    i10 = ((j2.g) obj2).f5632b;
                    break;
            }
            int iAbs = Math.abs(i10 - i11) * 2;
            switch (i13) {
                case 0:
                    z = ((o2.h) obj2).f6853d;
                    break;
                default:
                    z = ((j2.g) obj2).f5633c;
                    break;
            }
            int i14 = iAbs + (z == z8 ? 0 : 1);
            if (obj == null || i12 > i14) {
                obj = obj2;
                i12 = i14;
            }
        }
        return obj;
    }

    @Override // i.b0
    public final void a(i.o oVar, boolean z) {
        if (oVar instanceof i.i0) {
            oVar.k().c(false);
        }
        i.b0 b0Var = ((j.m) this.f3661t).f5409w;
        if (b0Var != null) {
            b0Var.a(oVar, z);
        }
    }

    @Override // i.m
    public final void b(i.o oVar) {
        i.m mVar = ((ActionMenuView) this.f3661t).N;
        if (mVar != null) {
            mVar.b(oVar);
        }
    }

    @Override // r2.g
    public final ClipData c() {
        return ((ContentInfo) this.f3661t).getClip();
    }

    @Override // i.b0
    public final boolean d(i.o oVar) {
        Object obj = this.f3661t;
        if (oVar == ((j.m) obj).f5407u) {
            return false;
        }
        ((i.i0) oVar).A.getClass();
        ((j.m) obj).getClass();
        i.b0 b0Var = ((j.m) this.f3661t).f5409w;
        if (b0Var != null) {
            return b0Var.d(oVar);
        }
        return false;
    }

    @Override // j.l2
    public final void e(i.o oVar, i.q qVar) {
        ((i.i) this.f3661t).f5061y.removeCallbacksAndMessages(null);
        int size = ((i.i) this.f3661t).A.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                i9 = -1;
                break;
            } else if (oVar == ((i.h) ((i.i) this.f3661t).A.get(i9)).f5048b) {
                break;
            } else {
                i9++;
            }
        }
        if (i9 == -1) {
            return;
        }
        int i10 = i9 + 1;
        ((i.i) this.f3661t).f5061y.postAtTime(new i.g(this, i10 < ((i.i) this.f3661t).A.size() ? (i.h) ((i.i) this.f3661t).A.get(i10) : null, qVar, oVar, 0), oVar, SystemClock.uptimeMillis() + 200);
    }

    @Override // r2.y
    public final i2 f(View view, i2 i2Var) {
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f3661t;
        if (!q2.b.a(coordinatorLayout.F, i2Var)) {
            coordinatorLayout.F = i2Var;
            boolean z = i2Var.d() > 0;
            coordinatorLayout.G = z;
            coordinatorLayout.setWillNotDraw(!z && coordinatorLayout.getBackground() == null);
            f2 f2Var = i2Var.f7859a;
            if (!f2Var.m()) {
                int childCount = coordinatorLayout.getChildCount();
                for (int i9 = 0; i9 < childCount; i9++) {
                    View childAt = coordinatorLayout.getChildAt(i9);
                    WeakHashMap weakHashMap = y0.f7923a;
                    if (r2.h0.b(childAt) && ((f2.d) childAt.getLayoutParams()).f4334a != null && f2Var.m()) {
                        break;
                    }
                }
            }
            coordinatorLayout.requestLayout();
        }
        return i2Var;
    }

    @Override // r2.g
    public final int g() {
        return ((ContentInfo) this.f3661t).getFlags();
    }

    @Override // r3.d
    public final void h() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // r2.g
    public final ContentInfo i() {
        return (ContentInfo) this.f3661t;
    }

    @Override // r3.d
    public final void j(int i9, Object obj) {
        String str;
        switch (i9) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case NezukoMenu.$stable /* 8 */:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i9 == 6 || i9 == 7 || i9 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f3661t).setResultCode(i9);
    }

    @Override // r2.g
    public final int k() {
        return ((ContentInfo) this.f3661t).getSource();
    }

    @Override // j.l2
    public final void l(i.o oVar, MenuItem menuItem) {
        ((i.i) this.f3661t).f5061y.removeCallbacksAndMessages(oVar);
    }

    @Override // i.m
    public final boolean m(i.o oVar, MenuItem menuItem) {
        x3 x3Var;
        j.p pVar = ((ActionMenuView) this.f3661t).S;
        if (pVar == null) {
            return false;
        }
        g0 g0Var = (g0) pVar;
        return ((Toolbar) g0Var.f3661t).f683b0.a() || ((x3Var = ((Toolbar) g0Var.f3661t).f685d0) != null && ((i0) x3Var).f3682s.f3690b.onMenuItemSelected(0, menuItem));
    }

    @Override // n2.c
    public final void n() {
        ((e1) this.f3661t).a();
    }

    public Typeface o(Context context, j2.f fVar, Resources resources, int i9) {
        long jLongValue;
        j2.g gVar = (j2.g) s(fVar.f5630a, i9, new androidx.fragment.app.n0(1));
        if (gVar == null) {
            return null;
        }
        int i10 = gVar.f5636f;
        String str = gVar.f5631a;
        Typeface typefaceR = k2.g.f5905a.r(context, resources, i10, str, i9);
        if (typefaceR != null) {
            k2.g.f5906b.c(k2.g.b(resources, i10, str, 0, i9), typefaceR);
        }
        if (typefaceR == null) {
            jLongValue = 0;
        } else {
            try {
                Field declaredField = Typeface.class.getDeclaredField("native_instance");
                declaredField.setAccessible(true);
                jLongValue = ((Number) declaredField.get(typefaceR)).longValue();
            } catch (IllegalAccessException | NoSuchFieldException e9) {
                Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e9);
                jLongValue = 0;
            }
        }
        if (jLongValue != 0) {
            ((ConcurrentHashMap) this.f3661t).put(Long.valueOf(jLongValue), fVar);
        }
        return typefaceR;
    }

    public Typeface p(Context context, o2.h[] hVarArr, int i9) throws Throwable {
        InputStream inputStreamOpenInputStream;
        InputStream inputStream = null;
        if (hVarArr.length < 1) {
            return null;
        }
        try {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(t(i9, hVarArr).f6850a);
            try {
                Typeface typefaceQ = q(context, inputStreamOpenInputStream);
                q4.a.A(inputStreamOpenInputStream);
                return typefaceQ;
            } catch (IOException unused) {
                q4.a.A(inputStreamOpenInputStream);
                return null;
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpenInputStream;
                q4.a.A(inputStream);
                throw th;
            }
        } catch (IOException unused2) {
            inputStreamOpenInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public Typeface q(Context context, InputStream inputStream) {
        File fileX = q4.a.X(context);
        if (fileX == null) {
            return null;
        }
        try {
            if (q4.a.J(fileX, inputStream)) {
                return Typeface.createFromFile(fileX.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileX.delete();
        }
    }

    public Typeface r(Context context, Resources resources, int i9, String str, int i10) {
        File fileX = q4.a.X(context);
        if (fileX == null) {
            return null;
        }
        try {
            if (q4.a.I(fileX, resources, i9)) {
                return Typeface.createFromFile(fileX.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileX.delete();
        }
    }

    public o2.h t(int i9, o2.h[] hVarArr) {
        return (o2.h) s(hVarArr, i9, new androidx.fragment.app.n0(0));
    }

    public final String toString() {
        switch (this.f3660s) {
            case 17:
                return "ContentInfoCompat{" + ((ContentInfo) this.f3661t) + "}";
            default:
                return super.toString();
        }
    }

    public final float u(int i9, int i10) {
        return ((Float[]) ((androidx.recyclerview.widget.p0[]) this.f3661t)[i9].f1840t)[i10].floatValue();
    }

    public final s0.b v() {
        return (s0.b) this.f3661t;
    }

    public final androidx.recyclerview.widget.p0 w(int i9) {
        return ((androidx.recyclerview.widget.p0[]) this.f3661t)[i9];
    }

    public final long x() {
        return ((long) ((ByteBuffer) this.f3661t).getInt()) & 4294967295L;
    }

    public final void y(float f9, int i9, int i10) {
        ((Float[]) ((androidx.recyclerview.widget.p0[]) this.f3661t)[i9].f1840t)[i10] = Float.valueOf(f9);
    }

    public final void z(int i9) {
        Object obj = this.f3661t;
        ((ByteBuffer) obj).position(((ByteBuffer) obj).position() + i9);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g0(int i9) {
        this(8, new SparseArray(i9));
        this.f3660s = 8;
    }

    public g0(int i9, int i10) {
        this.f3660s = 10;
        androidx.recyclerview.widget.p0[] p0VarArr = new androidx.recyclerview.widget.p0[i9];
        for (int i11 = 0; i11 < i9; i11++) {
            p0VarArr[i11] = new androidx.recyclerview.widget.p0(i10);
        }
        this.f3661t = p0VarArr;
    }

    public g0(int i9, a2.a aVar) {
        this.f3660s = i9;
        if (i9 == 9) {
            this.f3661t = new s0.b();
            return;
        }
        if (i9 == 12) {
            this.f3661t = Build.VERSION.SDK_INT >= 28 ? new androidx.fragment.app.n0(0) : new androidx.fragment.app.n0(1);
            return;
        }
        if (i9 == 15) {
            this.f3661t = new ConcurrentHashMap();
        } else if (i9 != 18) {
            this.f3661t = new ArrayDeque();
        } else {
            int i10 = Build.VERSION.SDK_INT;
            this.f3661t = i10 >= 30 ? new y1() : i10 >= 29 ? new x1() : new w1();
        }
    }

    public /* synthetic */ g0(int i9, Object obj) {
        this.f3660s = i9;
        this.f3661t = obj;
    }

    public g0(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f3660s = 20;
        this.f3661t = Build.VERSION.SDK_INT >= 25 ? new u2.f(uri, clipDescription, uri2) : new e((Object) uri, (Object) clipDescription, (Comparable) uri2, 7);
    }

    public g0(ContentInfo contentInfo) {
        this.f3660s = 17;
        contentInfo.getClass();
        this.f3661t = androidx.compose.ui.platform.n.g(contentInfo);
    }

    public g0(TextView textView) {
        this.f3660s = 25;
        if (textView == null) {
            throw new NullPointerException("textView cannot be null");
        }
        this.f3661t = new c3.h(textView);
    }

    public g0(i8.d dVar) {
        this.f3660s = 14;
        this.f3661t = dVar;
    }

    public g0(ByteBuffer byteBuffer) {
        this.f3660s = 24;
        this.f3661t = byteBuffer;
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
    }
}
