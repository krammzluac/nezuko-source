package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public abstract class u extends androidx.activity.m implements h2.e, h2.f {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    final x mFragments;
    boolean mResumed;
    final androidx.lifecycle.x mFragmentLifecycleRegistry = new androidx.lifecycle.x(this);
    boolean mStopped = true;

    public u() {
        final d.p pVar = (d.p) this;
        this.mFragments = new x(new t(pVar));
        final int i9 = 1;
        getSavedStateRegistry().c(LIFECYCLE_TAG, new androidx.activity.d(i9, this));
        final int i10 = 0;
        addOnConfigurationChangedListener(new q2.a() { // from class: androidx.fragment.app.s
            @Override // q2.a
            public final void a(Object obj) {
                int i11 = i10;
                u uVar = pVar;
                switch (i11) {
                    case 0:
                        uVar.mFragments.a();
                        break;
                    default:
                        uVar.mFragments.a();
                        break;
                }
            }
        });
        addOnNewIntentListener(new q2.a() { // from class: androidx.fragment.app.s
            @Override // q2.a
            public final void a(Object obj) {
                int i11 = i9;
                u uVar = pVar;
                switch (i11) {
                    case 0:
                        uVar.mFragments.a();
                        break;
                    default:
                        uVar.mFragments.a();
                        break;
                }
            }
        });
        addOnContextAvailableListener(new androidx.activity.e(this, i9));
    }

    public static void c(u uVar) {
        t tVar = uVar.mFragments.f1502a;
        tVar.C.b(tVar, tVar, null);
    }

    public static /* synthetic */ Bundle d(u uVar) {
        uVar.markFragmentsCreated();
        uVar.mFragmentLifecycleRegistry.e(androidx.lifecycle.n.ON_STOP);
        return new Bundle();
    }

    public static boolean e(k0 k0Var) {
        androidx.lifecycle.o oVar = androidx.lifecycle.o.f1575u;
        boolean zE = false;
        for (r rVar : k0Var.f1373c.l()) {
            if (rVar != null) {
                t tVar = rVar.L;
                if ((tVar == null ? null : tVar.D) != null) {
                    zE |= e(rVar.d());
                }
                b1 b1Var = rVar.f1454g0;
                androidx.lifecycle.o oVar2 = androidx.lifecycle.o.f1576v;
                if (b1Var != null) {
                    b1Var.b();
                    if (b1Var.f1313u.f1608c.compareTo(oVar2) >= 0) {
                        rVar.f1454g0.f1313u.g(oVar);
                        zE = true;
                    }
                }
                if (rVar.f1453f0.f1608c.compareTo(oVar2) >= 0) {
                    rVar.f1453f0.g(oVar);
                    zE = true;
                }
            }
        }
        return zE;
    }

    public final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.f1502a.C.f1376f.onCreateView(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                o.l lVar = ((i3.b) new d.e(getViewModelStore(), i3.b.f5225e, 0).g(i3.b.class)).f5226d;
                if (lVar.h() > 0) {
                    printWriter.print(str2);
                    printWriter.println("Loaders:");
                    if (lVar.h() > 0) {
                        a2.a.v(lVar.i(0));
                        printWriter.print(str2);
                        printWriter.print("  #");
                        printWriter.print(lVar.f(0));
                        printWriter.print(": ");
                        throw null;
                    }
                }
            }
            this.mFragments.f1502a.C.u(str, fileDescriptor, printWriter, strArr);
        }
    }

    public k0 getSupportFragmentManager() {
        return this.mFragments.f1502a.C;
    }

    @Deprecated
    public i3.a getSupportLoaderManager() {
        return new i3.c(this, getViewModelStore());
    }

    public void markFragmentsCreated() {
        while (e(getSupportFragmentManager())) {
        }
    }

    @Override // androidx.activity.m, android.app.Activity
    public void onActivityResult(int i9, int i10, Intent intent) {
        this.mFragments.a();
        super.onActivityResult(i9, i10, intent);
    }

    @Deprecated
    public void onAttachFragment(r rVar) {
    }

    @Override // androidx.activity.m, h2.m, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.e(androidx.lifecycle.n.ON_CREATE);
        l0 l0Var = this.mFragments.f1502a.C;
        l0Var.E = false;
        l0Var.F = false;
        l0Var.L.f1426i = false;
        l0Var.t(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mFragments.f1502a.C.k();
        this.mFragmentLifecycleRegistry.e(androidx.lifecycle.n.ON_DESTROY);
    }

    @Override // androidx.activity.m, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i9, MenuItem menuItem) {
        if (super.onMenuItemSelected(i9, menuItem)) {
            return true;
        }
        if (i9 == 6) {
            return this.mFragments.f1502a.C.i();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.f1502a.C.t(5);
        this.mFragmentLifecycleRegistry.e(androidx.lifecycle.n.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Override // androidx.activity.m, android.app.Activity
    public void onRequestPermissionsResult(int i9, String[] strArr, int[] iArr) {
        this.mFragments.a();
        super.onRequestPermissionsResult(i9, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.mFragments.a();
        super.onResume();
        this.mResumed = true;
        this.mFragments.f1502a.C.x(true);
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.e(androidx.lifecycle.n.ON_RESUME);
        l0 l0Var = this.mFragments.f1502a.C;
        l0Var.E = false;
        l0Var.F = false;
        l0Var.L.f1426i = false;
        l0Var.t(7);
    }

    @Override // android.app.Activity
    public void onStart() {
        this.mFragments.a();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            l0 l0Var = this.mFragments.f1502a.C;
            l0Var.E = false;
            l0Var.F = false;
            l0Var.L.f1426i = false;
            l0Var.t(4);
        }
        this.mFragments.f1502a.C.x(true);
        this.mFragmentLifecycleRegistry.e(androidx.lifecycle.n.ON_START);
        l0 l0Var2 = this.mFragments.f1502a.C;
        l0Var2.E = false;
        l0Var2.F = false;
        l0Var2.L.f1426i = false;
        l0Var2.t(5);
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.a();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        l0 l0Var = this.mFragments.f1502a.C;
        l0Var.F = true;
        l0Var.L.f1426i = true;
        l0Var.t(4);
        this.mFragmentLifecycleRegistry.e(androidx.lifecycle.n.ON_STOP);
    }

    public void setEnterSharedElementCallback(h2.t tVar) {
        int i9 = h2.g.f4794b;
        h2.b.c(this, null);
    }

    public void setExitSharedElementCallback(h2.t tVar) {
        int i9 = h2.g.f4794b;
        h2.b.d(this, null);
    }

    public void startActivityFromFragment(r rVar, @SuppressLint({"UnknownNullness"}) Intent intent, int i9) {
        startActivityFromFragment(rVar, intent, i9, (Bundle) null);
    }

    @Deprecated
    public void startIntentSenderFromFragment(r rVar, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i9, Intent intent, int i10, int i11, int i12, Bundle bundle) throws IntentSender.SendIntentException {
        Intent intent2 = intent;
        if (i9 == -1) {
            int i13 = h2.g.f4794b;
            h2.a.c(this, intentSender, i9, intent, i10, i11, i12, bundle);
            return;
        }
        if (rVar.L == null) {
            throw new IllegalStateException("Fragment " + rVar + " not attached to Activity");
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Fragment " + rVar + " received the following in startIntentSenderForResult() requestCode: " + i9 + " IntentSender: " + intentSender + " fillInIntent: " + intent2 + " options: " + bundle);
        }
        k0 k0VarG = rVar.g();
        if (k0VarG.A == null) {
            t tVar = k0VarG.f1390t;
            if (i9 != -1) {
                tVar.getClass();
                throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
            }
            Activity activity = tVar.z;
            int i14 = h2.g.f4794b;
            h2.a.c(activity, intentSender, i9, intent, i10, i11, i12, bundle);
            return;
        }
        if (bundle != null) {
            if (intent2 == null) {
                intent2 = new Intent();
                intent2.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            }
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "ActivityOptions " + bundle + " were added to fillInIntent " + intent2 + " for fragment " + rVar);
            }
            intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        v4.d.m(intentSender, "intentSender");
        androidx.activity.result.k kVar = new androidx.activity.result.k(intentSender, intent2, i10, i11);
        k0VarG.C.addLast(new g0(i9, rVar.f1463w));
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Fragment " + rVar + "is launching an IntentSender for result ");
        }
        k0VarG.A.a(kVar);
    }

    public void supportFinishAfterTransition() {
        int i9 = h2.g.f4794b;
        h2.b.a(this);
    }

    public void supportPostponeEnterTransition() {
        int i9 = h2.g.f4794b;
        h2.b.b(this);
    }

    public void supportStartPostponedEnterTransition() {
        int i9 = h2.g.f4794b;
        h2.b.e(this);
    }

    @Override // h2.f
    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i9) {
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    public void startActivityFromFragment(r rVar, @SuppressLint({"UnknownNullness"}) Intent intent, int i9, Bundle bundle) {
        if (i9 == -1) {
            int i10 = h2.g.f4794b;
            h2.a.b(this, intent, -1, bundle);
            return;
        }
        if (rVar.L == null) {
            throw new IllegalStateException("Fragment " + rVar + " not attached to Activity");
        }
        k0 k0VarG = rVar.g();
        if (k0VarG.z != null) {
            k0VarG.C.addLast(new g0(i9, rVar.f1463w));
            if (intent != null && bundle != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            }
            k0VarG.z.a(intent);
            return;
        }
        t tVar = k0VarG.f1390t;
        tVar.getClass();
        if (i9 != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        Object obj = i2.h.f5223a;
        i2.a.b(tVar.A, intent, bundle);
    }
}
