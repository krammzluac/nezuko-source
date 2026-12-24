package androidx.activity;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.view.View;
import androidx.fragment.app.a0;
import androidx.recyclerview.widget.p0;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import d.g0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f545s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f546t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Object f547u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Object f548v;

    public /* synthetic */ g(int i9, int i10, Object obj, Object obj2) {
        this.f545s = i10;
        this.f547u = obj;
        this.f548v = obj2;
        this.f546t = i9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        androidx.activity.result.c cVar;
        int i9 = this.f545s;
        int i10 = 0;
        Object obj = this.f547u;
        int i11 = this.f546t;
        Object obj2 = this.f548v;
        switch (i9) {
            case 0:
                h hVar = (h) obj;
                Object objG = ((p0) obj2).g();
                String str = (String) hVar.f583b.get(Integer.valueOf(i11));
                if (str != null) {
                    androidx.activity.result.f fVar = (androidx.activity.result.f) hVar.f587f.get(str);
                    if (fVar == null || (cVar = fVar.f578a) == null) {
                        hVar.f589h.remove(str);
                        hVar.f588g.put(str, objG);
                    } else if (hVar.f586e.remove(str)) {
                        ((a0) cVar).b(objG);
                    }
                    break;
                }
                break;
            case 1:
                ((h) obj).a(i11, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj2));
                break;
            case 2:
                String[] strArr = (String[]) obj2;
                int[] iArr = new int[strArr.length];
                Activity activity = (Activity) obj;
                PackageManager packageManager = activity.getPackageManager();
                String packageName = activity.getPackageName();
                int length = strArr.length;
                while (i10 < length) {
                    iArr[i10] = packageManager.checkPermission(strArr[i10], packageName);
                    i10++;
                }
                ((h2.e) activity).onRequestPermissionsResult(i11, strArr, iArr);
                break;
            case 3:
                i8.d dVar = (i8.d) ((g0) obj2).f3661t;
                if (dVar != null) {
                    dVar.P(i11);
                }
                break;
            case 4:
                List list = (List) obj2;
                int size = list.size();
                if (i11 == 1) {
                    while (i10 < size) {
                        ((androidx.emoji2.text.j) list.get(i10)).b();
                        i10++;
                    }
                } else {
                    while (i10 < size) {
                        ((androidx.emoji2.text.j) list.get(i10)).a();
                        i10++;
                    }
                }
                break;
            default:
                ((BottomSheetBehavior) obj).C((View) obj2, i11, false);
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g(int i9, ArrayList arrayList) {
        this(arrayList, i9, (Throwable) null);
        this.f545s = 4;
    }

    public g(Activity activity, String[] strArr, int i9) {
        this.f545s = 2;
        this.f548v = strArr;
        this.f547u = activity;
        this.f546t = i9;
    }

    public /* synthetic */ g(h hVar, int i9, Object obj, int i10) {
        this.f545s = i10;
        this.f547u = hVar;
        this.f546t = i9;
        this.f548v = obj;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public g(androidx.emoji2.text.j jVar, int i9) {
        this.f545s = 4;
        androidx.emoji2.text.j[] jVarArr = new androidx.emoji2.text.j[1];
        if (jVar != null) {
            jVarArr[0] = jVar;
            this(Arrays.asList(jVarArr), i9, (Throwable) null);
            return;
        }
        throw new NullPointerException("initCallback cannot be null");
    }

    public g(List list, int i9, Throwable th) {
        this.f545s = 4;
        if (list == null) {
            throw new NullPointerException("initCallbacks cannot be null");
        }
        this.f548v = new ArrayList(list);
        this.f546t = i9;
        this.f547u = th;
    }
}
