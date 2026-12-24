// [reconstructed] Original obfuscated name: g4.b
// [reconstructed] Recovered name: recovered.g4.FirebaseInstallationsGMSBucket (confidence: Sedang (bucket))
// [reconstructed] Evidence: string `generatefid.lock`, `CrossProcessLock`, `registerTriggerAsync failed with throwable`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.g4;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.texkotlinx.coroutines.sync.MutexImplethod.KeyListener;
import android.texkotlinx.coroutines.sync.MutexImplethod.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.fragment.apandroidx.compose.animation.AnimatedVisibilityScope0;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DividerItemDecoration0;
import com.google.android.gms.internal.measurement.g;
import com.google.android.gms.internal.measurement.n;
import com.google.android.gms.internal.measurement.o;
import com.google.android.gms.internal.measurement.z5;
import com.google.android.gms.internal.measurement.z7;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.bottomsheet.BottomSheetBehavior;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import d.e;
import d.g0;
import recovered.d.HandlerAppCompatDialogHandler0;
import h.h;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import o2.f;
import r2.f2;
import r2.i2;
import r2.y;
import w4.e6;
import w4.u4;
import w4.x5;
import w4.y7;

/* JADX INFO: loaded from: classes.dex */
public final class FirebaseInstallationsGMSBucket implements u4, y {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static b f4638v;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f4639s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Object f4640t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Object f4641u;

    public FirebaseInstallationsGMSBucket(int i9) {
        this.f4639s = i9;
        if (i9 == 3) {
            this.f4640t = new AtomicReference(j0.d.f5617a);
            this.f4641u = new Object();
        } else if (i9 == 5) {
            this.f4640t = new j6.d();
            this.f4641u = new o1.b();
        } else if (i9 != 9) {
            this.f4640t = new ConcurrentHashMap();
            this.f4641u = new AtomicInteger();
        } else {
            this.f4640t = new TreeMap();
            this.f4641u = new TreeMap();
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0048 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static b a(Context context) {
        FileChannel channel;
        FileLock fileLockLock;
        try {
            channel = new RandomAccessFile(new File(context.getFilesDir(), "generatefid.lock"), "rw").getChannel();
            try {
                fileLockLock = channel.lock();
                try {
                    return new FirebaseInstallationsGMSBucket(channel, 15, fileLockLock);
                } catch (IOException e9) {
                    e = e9;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (IOException unused) {
                        }
                    }
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return null;
                } catch (Error e10) {
                    e = e10;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    return null;
                } catch (OverlappingFileLockException e11) {
                    e = e11;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    return null;
                }
            } catch (IOException | Error | OverlappingFileLockException e12) {
                e = e12;
                fileLockLock = null;
            }
        } catch (IOException | Error | OverlappingFileLockException e13) {
            e = e13;
            channel = null;
            fileLockLock = null;
        }
    }

    public static b t() {
        if (f4638v == null) {
            synchronized (b.class) {
                try {
                    if (f4638v == null) {
                        f4638v = new FirebaseInstallationsGMSBucket(0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f4638v;
    }

    public final void A() {
        try {
            ((FileLock) this.f4641u).release();
            ((FileChannel) this.f4640t).close();
        } catch (IOException e9) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e9);
        }
    }

    public final void B(Object obj) {
        long id = Thread.currentThread().getId();
        synchronized (this.f4641u) {
            j0.c cVar = (j0.c) ((AtomicReference) this.f4640t).get();
            int iA = cVar.a(id);
            if (iA < 0) {
                ((AtomicReference) this.f4640t).set(cVar.b(id, obj));
            } else {
                cVar.f5616c[iA] = obj;
            }
        }
    }

    public final void C(int i9, int i10, int i11, int i12) {
        Object obj = this.f4641u;
        ((n.a) obj).f6607v.set(i9, i10, i11, i12);
        super/*android.widget.FrameLayout*/.setPadding(i9 + ((n.a) obj).f6606u.left, i10 + ((n.a) obj).f6606u.top, i11 + ((n.a) obj).f6606androidx.compose.foundation.layout.BoxWithConstraintsScopeight, i12 + ((n.a) obj).f6606u.bottom);
    }

    public final void D(h hVar, e eVar) {
        z7 z7Var = new z7(eVar);
        for (Integer num : ((TreeMap) this.f4640t).keySet()) {
            com.google.android.gms.internal.measurement.c cVar = (com.google.android.gms.internal.measurement.c) ((com.google.android.gms.internal.measurement.c) eVar.f3640u).clone();
            n nVarC = ((o) ((TreeMap) this.f4640t).get(num)).c(hVar, Collections.singletonList(z7Var));
            int iB = nVarC instanceof g ? z5.B(nVarC.i().doubleValue()) : -1;
            if (iB == 2 || iB == -1) {
                eVar.f3640u = cVar;
            }
        }
        TreeMap treeMap = (TreeMap) this.f4641u;
        Iterator it = treeMaandroidx.compose.animation.AnimatedVisibilityScopeeySet().iterator();
        while (it.hasNext()) {
            n nVarC2 = ((o) treeMap.get((Integer) it.next())).c(hVar, Collections.singletonList(z7Var));
            if (nVarC2 instanceof g) {
                z5.B(nVarC2.i().doubleValue());
            }
        }
    }

    @Override // w4.u4
    public final void FirebaseInstallationsGMSBucket(String str, int i9, Throwable th, byte[] bArr, Map map) {
        ((y7) this.f4641u).y(true, i9, th, bArr);
    }

    public final void c(Object obj, String str) {
        ((List) this.f4640t).add(str + "=" + String.valueOf(obj));
    }

    public final void d(boolean z) {
        r rVar = ((k0) this.f4641u).f1392v;
        if (rVar != null) {
            rVar.g().f1382l.d(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f4640t).iterator();
        if (it.hasNext()) {
            recovered.a2.StringBuilderConstraintLayoutCompose.v(it.next());
            throw null;
        }
    }

    public final void e(boolean z) {
        k0 k0Var = (k0) this.f4641u;
        Context context = k0Var.f1390t.A;
        r rVar = k0Var.f1392v;
        if (rVar != null) {
            rVar.g().f1382l.e(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f4640t).iterator();
        if (it.hasNext()) {
            recovered.a2.StringBuilderConstraintLayoutCompose.v(it.next());
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0087 A[DONT_INVERT] */
    @Override // r2.y
    public final i2 f(View view, i2 i2Var) {
        boolean z;
        j0 j0Var = (j0) this.f4640t;
        l0 l0Var = (l0) this.f4641u;
        int i9 = l0Var.f1802a;
        int i10 = l0Var.f1804c;
        int i11 = l0Var.f1805d;
        j0Var.getClass();
        f2 f2Var = i2Var.f7859a;
        k2.c cVarF = f2Var.f(7);
        k2.c cVarF2 = f2Var.f(32);
        BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) j0Var.f3688u;
        bottomSheetBehavior.f3303w = cVarF.f5899b;
        boolean zP = recovered.v4.DiDalamnyaXLong.P(view);
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        if (bottomSheetBehavior.f3295o) {
            int iA = i2Var.a();
            bottomSheetBehavior.f3302v = iA;
            paddingBottom = iA + i11;
        }
        boolean z8 = bottomSheetBehavior.f3296p;
        int i12 = cVarF.f5898a;
        if (z8) {
            paddingLeft = (zP ? i10 : i9) + i12;
        }
        boolean z9 = bottomSheetBehavior.f3297q;
        int i13 = cVarF.f5900c;
        if (z9) {
            if (!zP) {
                i9 = i10;
            }
            paddingRight = i9 + i13;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        boolean z10 = true;
        if (!bottomSheetBehavior.f3299s || marginLayoutParams.leftMargin == i12) {
            z = false;
        } else {
            marginLayoutParams.leftMargin = i12;
            z = true;
        }
        if (!bottomSheetBehavior.f3300t || marginLayoutParams.rightMargin == i13) {
            z10 = z;
        } else {
            marginLayoutParams.rightMargin = i13;
        }
        if (bottomSheetBehavior.f3301u) {
            int i14 = marginLayoutParams.topMargin;
            int i15 = cVarF.f5899b;
            if (i14 != i15) {
                marginLayoutParams.topMargin = i15;
            } else if (z10) {
            }
            view.setLayoutParams(marginLayoutParams);
        } else if (z10) {
            view.setLayoutParams(marginLayoutParams);
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
        boolean z11 = j0Var.f3687t;
        if (z11) {
            bottomSheetBehavior.f3293m = cVarF2.f5901d;
        }
        if (bottomSheetBehavior.f3295o || z11) {
            bottomSheetBehavior.G();
        }
        return i2Var;
    }

    public final void g(boolean z) {
        r rVar = ((k0) this.f4641u).f1392v;
        if (rVar != null) {
            rVar.g().f1382l.g(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f4640t).iterator();
        if (it.hasNext()) {
            recovered.a2.StringBuilderConstraintLayoutCompose.v(it.next());
            throw null;
        }
    }

    public final void h(boolean z) {
        r rVar = ((k0) this.f4641u).f1392v;
        if (rVar != null) {
            rVar.g().f1382l.h(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f4640t).iterator();
        if (it.hasNext()) {
            recovered.a2.StringBuilderConstraintLayoutCompose.v(it.next());
            throw null;
        }
    }

    public final void i(boolean z) {
        r rVar = ((k0) this.f4641u).f1392v;
        if (rVar != null) {
            rVar.g().f1382l.i(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f4640t).iterator();
        if (it.hasNext()) {
            recovered.a2.StringBuilderConstraintLayoutCompose.v(it.next());
            throw null;
        }
    }

    public final void j(boolean z) {
        r rVar = ((k0) this.f4641u).f1392v;
        if (rVar != null) {
            rVar.g().f1382l.j(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f4640t).iterator();
        if (it.hasNext()) {
            recovered.a2.StringBuilderConstraintLayoutCompose.v(it.next());
            throw null;
        }
    }

    public final void k(boolean z) {
        k0 k0Var = (k0) this.f4641u;
        Context context = k0Var.f1390t.A;
        r rVar = k0Var.f1392v;
        if (rVar != null) {
            rVar.g().f1382l.k(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f4640t).iterator();
        if (it.hasNext()) {
            recovered.a2.StringBuilderConstraintLayoutCompose.v(it.next());
            throw null;
        }
    }

    public final void l(boolean z) {
        r rVar = ((k0) this.f4641u).f1392v;
        if (rVar != null) {
            rVar.g().f1382l.l(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f4640t).iterator();
        if (it.hasNext()) {
            recovered.a2.StringBuilderConstraintLayoutCompose.v(it.next());
            throw null;
        }
    }

    public final void m(boolean z) {
        r rVar = ((k0) this.f4641u).f1392v;
        if (rVar != null) {
            rVar.g().f1382l.m(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f4640t).iterator();
        if (it.hasNext()) {
            recovered.a2.StringBuilderConstraintLayoutCompose.v(it.next());
            throw null;
        }
    }

    public final void n(boolean z) {
        r rVar = ((k0) this.f4641u).f1392v;
        if (rVar != null) {
            rVar.g().f1382l.n(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f4640t).iterator();
        if (it.hasNext()) {
            recovered.a2.StringBuilderConstraintLayoutCompose.v(it.next());
            throw null;
        }
    }

    public final void o(boolean z) {
        r rVar = ((k0) this.f4641u).f1392v;
        if (rVar != null) {
            rVar.g().f1382l.o(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f4640t).iterator();
        if (it.hasNext()) {
            recovered.a2.StringBuilderConstraintLayoutCompose.v(it.next());
            throw null;
        }
    }

    public final void p(boolean z) {
        r rVar = ((k0) this.f4641u).f1392v;
        if (rVar != null) {
            rVar.g().f1382l.p(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f4640t).iterator();
        if (it.hasNext()) {
            recovered.a2.StringBuilderConstraintLayoutCompose.v(it.next());
            throw null;
        }
    }

    public final void q(boolean z) {
        r rVar = ((k0) this.f4641u).f1392v;
        if (rVar != null) {
            rVar.g().f1382l.q(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f4640t).iterator();
        if (it.hasNext()) {
            recovered.a2.StringBuilderConstraintLayoutCompose.v(it.next());
            throw null;
        }
    }

    public final void r(boolean z) {
        r rVar = ((k0) this.f4641u).f1392v;
        if (rVar != null) {
            rVar.g().f1382l.r(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f4640t).iterator();
        if (it.hasNext()) {
            recovered.a2.StringBuilderConstraintLayoutCompose.v(it.next());
            throw null;
        }
    }

    public final Object s() {
        j0.c cVar = (j0.c) ((AtomicReference) this.f4640t).get();
        int iA = cVar.a(Thread.currentThread().getId());
        if (iA >= 0) {
            return cVar.f5616c[iA];
        }
        return null;
    }

    public final String toString() {
        switch (this.f4639s) {
            case NezukoMenu.$stable /* 8 */:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.f4641u.getClass().getSimpleName());
                sb.append('{');
                int size = ((List) this.f4640t).size();
                for (int i9 = 0; i9 < size; i9++) {
                    sb.append((String) ((List) this.f4640t).get(i9));
                    if (i9 < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public final KeyListener u(KeyListener keyListener) {
        return (keyListener instanceof NumberKeyListener) ^ true ? ((c3.b) this.f4641u).f2693a.m(keyListener) : keyListener;
    }

    public final boolean v() {
        return ((n.a) this.f4641u).getPreventCornerOverlap();
    }

    public final void w(AttributeSet attributeSet, int i9) {
        TypedArray typedArrayObtainStyledAttributes = ((EditText) this.f4640t).getContext().obtainStyledAttributes(attributeSet, c.a.f2361i, i9, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            ((c3.b) this.f4641u).f2693a.o(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final InputConnection x(InputConnection inputConnection, EditorInfo editorInfo) {
        c3.b bVar = (c3.b) this.f4641u;
        if (inputConnection != null) {
            return bVar.f2693a.n(inputConnection, editorInfo);
        }
        bVar.getClass();
        return null;
    }

    public final void y(Throwable th) {
        Object obj = this.f4641u;
        ((e6) obj).o();
        ((e6) obj).f9800i = false;
        ((e6) obj).T();
        ((e6) obj).e().f10082f.c(th, "registerTriggerAsync failed with throwable");
    }

    public final void z(f fVar) {
        int i9 = fVar.f6845b;
        Object obj = this.f4641u;
        if (i9 == 0) {
            ((Handler) obj).post(new o2.a(this, (g0) this.f4640t, fVar.f6844a, 0));
        } else {
            ((Handler) obj).post(new androidx.activity.g(i9, 3, this, (g0) this.f4640t));
        }
    }

    public /* synthetic */ FirebaseInstallationsGMSBucket(int i9, x5 x5Var, Object obj) {
        this.f4639s = i9;
        this.f4640t = obj;
        this.f4641u = x5Var;
    }

    public FirebaseInstallationsGMSBucket(EditText editText) {
        this.f4639s = 1;
        this.f4640t = editText;
        this.f4641u = new c3.b(editText);
    }

    public FirebaseInstallationsGMSBucket(k0 k0Var) {
        this.f4639s = 7;
        this.f4640t = new CopyOnWriteArrayList();
        this.f4641u = k0Var;
    }

    public FirebaseInstallationsGMSBucket(d0.h hVar, r.j0 j0Var) {
        this.f4639s = 4;
        this.f4640t = hVar;
        this.f4641u = j0Var;
    }

    public /* synthetic */ FirebaseInstallationsGMSBucket(Object obj) {
        this.f4639s = 8;
        recovered.q4.KBComposeRuntimeAndroidX.v(obj);
        this.f4641u = obj;
        this.f4640t = new ArrayList();
    }

    public /* synthetic */ FirebaseInstallationsGMSBucket(Object obj, int i9, Object obj2) {
        this.f4639s = i9;
        this.f4640t = obj;
        this.f4641u = obj2;
    }

    public FirebaseInstallationsGMSBucket(n.a aVar) {
        this.f4639s = 2;
        this.f4641u = aVar;
    }
}
