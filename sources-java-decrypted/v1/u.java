package v1;

import android.app.Activity;
import android.app.FragmentManager;
import android.content.Context;
import android.os.Build;
import android.text.Spannable;
import android.util.Log;
import android.view.View;
import androidx.lifecycle.j0;
import androidx.lifecycle.k0;
import androidx.lifecycle.v;
import androidx.lifecycle.x;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class u implements r3.d, s4.c, s4.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static Method f9127s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static boolean f9128t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static Field f9129u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static boolean f9130v;

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, androidx.lifecycle.n nVar) {
        v4.d.m(activity, "activity");
        v4.d.m(nVar, "event");
        if (activity instanceof v) {
            androidx.lifecycle.p lifecycle = ((v) activity).getLifecycle();
            if (lifecycle instanceof x) {
                ((x) lifecycle).e(nVar);
            }
        }
    }

    public static void d(Activity activity) {
        v4.d.m(activity, "activity");
        if (Build.VERSION.SDK_INT >= 29) {
            j0.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new j0());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new k0(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }

    @Override // s4.c
    public final int b(Context context, String str) {
        return s4.f.a(context, str);
    }

    @Override // s4.c
    public final int c(Context context, String str, boolean z) {
        return s4.f.d(context, str, z);
    }

    @Override // s4.e
    public final s4.d e(Context context, String str, s4.c cVar) {
        s4.d dVar = new s4.d();
        int iB = cVar.b(context, str);
        dVar.f8471a = iB;
        if (iB != 0) {
            dVar.f8473c = -1;
        } else {
            int iC = cVar.c(context, str, true);
            dVar.f8472b = iC;
            if (iC != 0) {
                dVar.f8473c = 1;
            }
        }
        return dVar;
    }

    public boolean f(Spannable spannable) {
        return false;
    }

    public void g(boolean z) {
    }

    @Override // r3.d
    public final void h() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    public void i(boolean z) {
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
    }

    public void k(View view, int i9, int i10, int i11, int i12) {
        if (!f9128t) {
            try {
                Class cls = Integer.TYPE;
                Method declaredMethod = View.class.getDeclaredMethod("setFrame", cls, cls, cls, cls);
                f9127s = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e9) {
                Log.i("ViewUtilsBase", "Failed to retrieve setFrame method", e9);
            }
            f9128t = true;
        }
        Method method = f9127s;
        if (method != null) {
            try {
                method.invoke(view, Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e10) {
                throw new RuntimeException(e10.getCause());
            }
        }
    }

    public void l(View view, int i9) {
        if (!f9130v) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f9129u = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
            }
            f9130v = true;
        }
        Field field = f9129u;
        if (field != null) {
            try {
                f9129u.setInt(view, i9 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }
}
