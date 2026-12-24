package r2;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class r1 extends WindowInsetsAnimation.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c5.e f7890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f7891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f7892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f7893d;

    public r1(c5.e eVar) {
        super(0);
        this.f7893d = new HashMap();
        this.f7890a = eVar;
    }

    public final u1 a(WindowInsetsAnimation windowInsetsAnimation) {
        u1 u1Var = (u1) this.f7893d.get(windowInsetsAnimation);
        if (u1Var == null) {
            u1Var = new u1(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                u1Var.f7904a = new s1(windowInsetsAnimation);
            }
            this.f7893d.put(windowInsetsAnimation, u1Var);
        }
        return u1Var;
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        c5.e eVar = this.f7890a;
        a(windowInsetsAnimation);
        eVar.f2727b.setTranslationY(0.0f);
        this.f7893d.remove(windowInsetsAnimation);
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        c5.e eVar = this.f7890a;
        a(windowInsetsAnimation);
        View view = eVar.f2727b;
        int[] iArr = eVar.f2730e;
        view.getLocationOnScreen(iArr);
        eVar.f2728c = iArr[1];
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.f7892c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.f7892c = arrayList2;
            this.f7891b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimationK = com.nvidia.devtech.a.k(list.get(size));
            u1 u1VarA = a(windowInsetsAnimationK);
            u1VarA.f7904a.d(windowInsetsAnimationK.getFraction());
            this.f7892c.add(u1VarA);
        }
        c5.e eVar = this.f7890a;
        i2 i2VarG = i2.g(null, windowInsets);
        eVar.a(i2VarG, this.f7891b);
        return i2VarG.f();
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        c5.e eVar = this.f7890a;
        a(windowInsetsAnimation);
        k2.c cVarC = k2.c.c(bounds.getLowerBound());
        k2.c cVarC2 = k2.c.c(bounds.getUpperBound());
        View view = eVar.f2727b;
        int[] iArr = eVar.f2730e;
        view.getLocationOnScreen(iArr);
        int i9 = eVar.f2728c - iArr[1];
        eVar.f2729d = i9;
        view.setTranslationY(i9);
        com.nvidia.devtech.a.l();
        return com.nvidia.devtech.a.i(cVarC.d(), cVarC2.d());
    }
}
