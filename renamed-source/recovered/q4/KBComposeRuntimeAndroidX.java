// [reconstructed] Original obfuscated name: q4.a
// [reconstructed] Recovered name: recovered.q4.KBComposeRuntimeAndroidX (confidence: Tinggi (bucket))
// [reconstructed] Evidence: string `composer`, `block`, `TypefaceCompatUtil`, `Unknown animator name:`; pemakaian `q4.a.C(...)`=composableLambda, `q4.a.b(...)`=AnimatedVisibility
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.q4;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.OutcomeReceiver;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.os.Trace;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.texkotlinx.coroutines.sync.MutexImplethod.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.TypedValue;
import android.util.Xml;
import android.view.ActionMode;
import android.view.InflateException;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import recovered.androidx.compose.ui.platform.AndroidCompositionLocalsKtHolder;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.DividerItemDecoration0;
import recovered.androidx.recyclerview.widget.AlertDialogBuilderRecyclerView;
import recovered.androidx.recyclerview.widget.RecyclerViewLayoutManager;
import androidx.compose.runtime.ComposerImpl;
import recovered.c0.AndroidxComposeRuntimeCompositionLocalKt;
import androidx.compose.runtime.MutableState;
import recovered.c0.AndroidxComposeRuntimeComposerKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotMutableStateImpl;
import recovered.c0.PathBuilderVector;
import androidx.compose.runtime.State;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.StaticCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.StructuralEqualityPolicy;
import com.nezukosamp.game.R;
import d.h0;
import e1.i0;
import recovered.g1.FactoryLayoutNodeMerged;
import h2.o;
import kotlin.jvm.functions.Function1;
import j.a4;
import j.c4;
import kotlin.jvm.internal.Lambda;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import k1.j;
import k2.f;
import org.xmlpull.v1.XmlPullParserException;
import p.a0;
import p.f0;
import p.o0;
import p.t;
import p.v;
import p.w;
import p.x;
import recovereandroidx.appcompat.app.AppCompatActivity.EnterExitTransitionFactory;
import q.c1;
import recovered.q.AnimateAsStateKt1;
import q.h1;
import q.m0;
import q.n0;
import q.o1;
import q.x0;
import androidx.compose.foundation.ScrollState;
import recovered.r.DpTextUnitLayoutNodeEmit;
import androidx.compose.ui.graphics.SolidColor;
import s0.j0;
import s0.n;
import s0.p;
import recovered.s4.ComposeUnitParcelFirebase;
import recovered.s7.KBCoroutinesJobChannel;
import t0.r;
import recovered.u.SizeModifierKtModifierSizeWidth;
import v2.q;
import v2.s;
import v2.u;
import recovered.v4.DiDalamnyaXLong;
import w0.a1;
import recovered.w0.VectorStatikKosong;
import androidx.compose.ui.graphics.vector.ImageVector;
import recovered.w4.FirebaseAnalyticsAndroidXDrawable;
import z3.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class KBComposeRuntimeAndroidX {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f7433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f7434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Field f7435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f7436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Class f7437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f7438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Field f7439g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f7440h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Field f7441i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static boolean f7442j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static long f7443k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Method f7444l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static e f7445m;

    public static void A(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void A0(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            a4.a(view, charSequence);
            return;
        }
        c4 c4Var = c4.C;
        if (c4Var != null && c4Var.f5307s == view) {
            c4.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new c4(view, charSequence);
            return;
        }
        c4 c4Var2 = c4.D;
        if (c4Var2 != null && c4Var2.f5307s == view) {
            c4Var2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    public static final boolean B(r rVar, r rVar2) {
        androidx.appcompat.app.AppCompatDialog(rVar, "a");
        androidx.appcompat.app.AppCompatDialog(rVar2, "b");
        if (rVar == rVar2) {
            return true;
        }
        return Math.abs(rVar.f8784a - rVar2.f8784a) < 0.001f && Math.abs(rVar.f8785b - rVar2.f8785b) < 0.001f;
    }

    public static int B0(int i9) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i9) * (-862048943)), 15)) * 461845907);
    }

    public static final androidx.compose.runtime.internal.ComposableLambdaImpl C(m mVar, int i9, i iVar) {
        androidx.compose.runtime.internal.ComposableLambdaImpl bVar;
        androidx.appcompat.app.AppCompatDialog(mVar, "composer");
        d0 d0Var = (d0) mVar;
        d0Var.U(i9);
        Object objA = d0Var.A();
        if (objA == l.f2533s) {
            bVar = new androidx.compose.runtime.internal.ComposableLambdaImpl(i9, true);
            d0Var.e0(bVar);
        } else {
            d.k(objA, "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaImpl");
            bVar = (androidx.compose.runtime.internal.ComposableLambdaImpl) objA;
        }
        bVar.e(iVar);
        d0Var.q(false);
        return bVar;
    }

    public static int C0(Object obj) {
        return B0(obj == null ? 0 : obj.hashCode());
    }

    public static final androidx.compose.runtime.internal.ComposableLambdaImpl D(i iVar, boolean z, int i9) {
        androidx.appcompat.app.AppCompatDialog(iVar, "block");
        androidx.compose.runtime.internal.ComposableLambdaImpl bVar = new androidx.compose.runtime.internal.ComposableLambdaImpl(i9, z);
        bVar.e(iVar);
        return bVar;
    }

    public static int D0(int i9, Object obj) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i9] & 255;
        }
        return obj instanceof short[] ? ((short[]) obj)[i9] & 65535 : ((int[]) obj)[i9];
    }

    public static int E(e1 e1Var, c0 c0Var, View view, View view2, r0 r0Var, boolean z) {
        if (r0Var.v() == 0 || e1Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(r0.F(view) - r0.F(view2)) + 1;
        }
        return Math.min(c0Var.g(), c0Var.b(view2) - c0Var.d(view));
    }

    public static void E0(int i9, int i10, Object obj) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i9] = (byte) i10;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i9] = (short) i10;
        } else {
            ((int[]) obj)[i9] = i10;
        }
    }

    public static int F(e1 e1Var, c0 c0Var, View view, View view2, r0 r0Var, boolean z, boolean z8) {
        if (r0Var.v() == 0 || e1Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z8 ? Math.max(0, (e1Var.b() - Math.max(r0.F(view), r0.F(view2))) - 1) : Math.max(0, Math.min(r0.F(view), r0.F(view2)));
        if (z) {
            return Math.round((iMax * (Math.abs(c0Var.b(view2) - c0Var.d(view)) / (Math.abs(r0.F(view) - r0.F(view2)) + 1))) + (c0Var.f() - c0Var.d(view)));
        }
        return iMax;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0028  */
    /* JADX WARN: Code duplicated, block: B:9:0x003a  */
    public static final t F0(c1 c1Var, c cVar, Object obj, m mVar) {
        d0 d0Var = (d0) mVar;
        d0Var.U(361571134);
        d0Var.Q(-721837504, 0, c1Var, null);
        boolean zD = c1Var.d();
        t tVar = t.f6973s;
        t tVar2 = t.f6975u;
        t tVar3 = t.f6974t;
        if (!zD) {
            d0Var.U(-492369756);
            Object objA = d0Var.A();
            if (objA == l.f2533s) {
                objA = e0.z(Boolean.FALSE, v2.f2645a);
                d0Var.e0(objA);
            }
            d0Var.q(false);
            j1 j1Var = (j1) objA;
            if (((Boolean) cVar.invoke(c1Var.b())).booleanValue()) {
                ((n2) j1Var).a(Boolean.TRUE);
            }
            if (((Boolean) cVar.invoke(obj)).booleanValue()) {
                tVar = tVar3;
            } else if (((Boolean) ((n2) j1Var).getValue()).booleanValue()) {
                tVar = tVar2;
            }
        } else if (((Boolean) cVar.invoke(obj)).booleanValue()) {
            tVar = tVar3;
        } else if (((Boolean) cVar.invoke(c1Var.b())).booleanValue()) {
            tVar = tVar2;
        }
        d0Var.q(false);
        d0Var.q(false);
        return tVar;
    }

    public static int G(e1 e1Var, c0 c0Var, View view, View view2, r0 r0Var, boolean z) {
        if (r0Var.v() == 0 || e1Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return e1Var.b();
        }
        return (int) (((c0Var.b(view2) - c0Var.d(view)) / (Math.abs(r0.F(view) - r0.F(view2)) + 1)) * e1Var.b());
    }

    public static final long G0(long j5) {
        return z.i((int) (j5 >> 32), (int) (j5 & 4294967295L));
    }

    public static final String H0(float f9) {
        int iMax = Math.max(1, 0);
        float fPow = (float) Math.pow(10.0f, iMax);
        float f10 = f9 * fPow;
        int i9 = (int) f10;
        if (f10 - i9 >= 0.5f) {
            i9++;
        }
        float f11 = i9 / fPow;
        return iMax > 0 ? String.valueOf(f11) : String.valueOf((int) f11);
    }

    public static boolean I(File file, Resources resources, int i9) throws Throwable {
        InputStream inputStreamOpenRawResource;
        try {
            inputStreamOpenRawResource = resources.openRawResource(i9);
            try {
                boolean zJ = J(file, inputStreamOpenRawResource);
                A(inputStreamOpenRawResource);
                return zJ;
            } catch (Throwable th) {
                th = th;
                A(inputStreamOpenRawResource);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamOpenRawResource = null;
        }
    }

    public static ActionMode.Callback I0(ActionMode.Callback callback) {
        return (!(callback instanceof u) || Build.VERSION.SDK_INT < 26) ? callback : ((u) callback).f9149a;
    }

    public static boolean J(File file, InputStream inputStream) throws Throwable {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i9 = inputStream.read(bArr);
                        if (i9 == -1) {
                            A(fileOutputStream2);
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                            return true;
                        }
                        fileOutputStream2.write(bArr, 0, i9);
                    }
                } catch (IOException e9) {
                    e = e9;
                    fileOutputStream = fileOutputStream2;
                    Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
                    A(fileOutputStream);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    A(fileOutputStream);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    throw th;
                }
            } catch (IOException e10) {
                e = e10;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static final void J0(int i9, int i10) {
        if (i9 > 0 && i10 > 0) {
            if (i9 > i10) {
                throw new IllegalArgumentException(recovered.a2.StringBuilderConstraintLayoutCompose.m("minLines ", i9, " must be less than or equal to maxLines ", i10).toString());
            }
            return;
        }
        throw new IllegalArgumentException(("both minLines " + i9 + " and maxLines " + i10 + " must be greater than zero").toString());
    }

    public static Animator K(Context context, Resources resources, Resources.Theme theme, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, AnimatorSet animatorSet, int i9) throws XmlPullParserException, IOException {
        PropertyValuesHolder[] propertyValuesHolderArr;
        AttributeSet attributeSet2;
        String str;
        PropertyValuesHolder propertyValuesHolderS;
        int size;
        int i10;
        int i11;
        Keyframe keyframeOfFloat;
        Resources resources2 = resources;
        Resources.Theme theme2 = theme;
        XmlResourceParser xmlResourceParser2 = xmlResourceParser;
        int depth = xmlResourceParser.getDepth();
        Animator animatorF0 = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlResourceParser.next();
            boolean z = false;
            int i12 = 3;
            if (next == 3 && xmlResourceParser.getDepth() <= depth) {
                break;
            }
            int i13 = 1;
            if (next == 1) {
                break;
            }
            int i14 = 2;
            if (next == 2) {
                String name = xmlResourceParser.getName();
                if (name.equals("objectAnimator")) {
                    ObjectAnimator objectAnimator = new ObjectAnimator();
                    f0(context, resources, theme, attributeSet, objectAnimator, xmlResourceParser);
                    animatorF0 = objectAnimator;
                } else if (name.equals("animator")) {
                    animatorF0 = f0(context, resources, theme, attributeSet, null, xmlResourceParser);
                } else if (name.equals("set")) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    TypedArray typedArrayT = h.T(resources2, theme2, attributeSet, z3.a.f10998h);
                    K(context, resources, theme, xmlResourceParser, attributeSet, animatorSet2, !h.M(xmlResourceParser2, "ordering") ? 0 : typedArrayT.getInt(0, 0));
                    typedArrayT.recycle();
                    animatorF0 = animatorSet2;
                } else {
                    String str2 = "propertyValuesHolder";
                    if (!name.equals("propertyValuesHolder")) {
                        throw new RuntimeException("Unknown animator name: " + xmlResourceParser.getName());
                    }
                    AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
                    ArrayList arrayList2 = null;
                    while (true) {
                        int eventType = xmlResourceParser.getEventType();
                        if (eventType == i12 || eventType == i13) {
                            break;
                        }
                        if (eventType != i14) {
                            xmlResourceParser.next();
                        } else {
                            if (xmlResourceParser.getName().equals(str2)) {
                                TypedArray typedArrayT2 = h.T(resources2, theme2, attributeSetAsAttributeSet, z3.a.f10999i);
                                String strH = h.H(typedArrayT2, xmlResourceParser2, "propertyName", i12);
                                int i15 = !h.M(xmlResourceParser2, "valueType") ? 4 : typedArrayT2.getInt(i14, 4);
                                int i16 = i15;
                                ArrayList arrayList3 = null;
                                while (true) {
                                    int next2 = xmlResourceParser.next();
                                    attributeSet2 = attributeSetAsAttributeSet;
                                    if (next2 == i12 || next2 == 1) {
                                        break;
                                    }
                                    if (xmlResourceParser.getName().equals("keyframe")) {
                                        int[] iArr = z3.a.f11000j;
                                        i11 = i16;
                                        if (i11 == 4) {
                                            TypedArray typedArrayT3 = h.T(resources2, theme2, Xml.asAttributeSet(xmlResourceParser), iArr);
                                            TypedValue typedValuePeekValue = !h.M(xmlResourceParser2, "value") ? null : typedArrayT3.peekValue(0);
                                            int i17 = (typedValuePeekValue == null || !c0(typedValuePeekValue.type)) ? 0 : 3;
                                            typedArrayT3.recycle();
                                            i11 = i17;
                                        }
                                        TypedArray typedArrayT4 = h.T(resources2, theme2, Xml.asAttributeSet(xmlResourceParser), iArr);
                                        float f9 = h.M(xmlResourceParser2, "fraction") ? typedArrayT4.getFloat(3, -1.0f) : -1.0f;
                                        TypedValue typedValuePeekValue2 = !h.M(xmlResourceParser2, "value") ? null : typedArrayT4.peekValue(0);
                                        boolean z8 = typedValuePeekValue2 != null;
                                        int i18 = i11 == 4 ? (z8 && c0(typedValuePeekValue2.type)) ? 3 : 0 : i11;
                                        if (!z8) {
                                            keyframeOfFloat = i18 == 0 ? Keyframe.ofFloat(f9) : Keyframe.ofInt(f9);
                                        } else if (i18 == 0) {
                                            keyframeOfFloat = Keyframe.ofFloat(f9, !h.M(xmlResourceParser2, "value") ? 0.0f : typedArrayT4.getFloat(0, 0.0f));
                                        } else if (i18 == 1 || i18 == 3) {
                                            keyframeOfFloat = Keyframe.ofInt(f9, !h.M(xmlResourceParser2, "value") ? 0 : typedArrayT4.getInt(0, 0));
                                        } else {
                                            keyframeOfFloat = null;
                                        }
                                        int resourceId = !h.M(xmlResourceParser2, "interpolator") ? 0 : typedArrayT4.getResourceId(1, 0);
                                        if (resourceId > 0) {
                                            keyframeOfFloat.setInterpolator(AnimationUtils.loadInterpolator(context, resourceId));
                                        }
                                        typedArrayT4.recycle();
                                        if (keyframeOfFloat != null) {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(keyframeOfFloat);
                                        }
                                        xmlResourceParser.next();
                                    } else {
                                        i11 = i16;
                                    }
                                    resources2 = resources;
                                    theme2 = theme;
                                    str2 = str2;
                                    attributeSetAsAttributeSet = attributeSet2;
                                    i16 = i11;
                                    i12 = 3;
                                }
                                int i19 = i16;
                                str = str2;
                                if (arrayList3 == null || (size = arrayList3.size()) <= 0) {
                                    propertyValuesHolderS = null;
                                } else {
                                    Keyframe keyframe = (Keyframe) arrayList3.get(0);
                                    Keyframe keyframe2 = (Keyframe) arrayList3.get(size - 1);
                                    float fraction = keyframe2.getFraction();
                                    if (fraction < 1.0f) {
                                        if (fraction < 0.0f) {
                                            keyframe2.setFraction(1.0f);
                                        } else {
                                            arrayList3.add(arrayList3.size(), keyframe2.getType() == Float.TYPE ? Keyframe.ofFloat(1.0f) : keyframe2.getType() == Integer.TYPE ? Keyframe.ofInt(1.0f) : Keyframe.ofObject(1.0f));
                                            size++;
                                        }
                                    }
                                    float fraction2 = keyframe.getFraction();
                                    if (fraction2 != 0.0f) {
                                        if (fraction2 < 0.0f) {
                                            keyframe.setFraction(0.0f);
                                        } else {
                                            arrayList3.add(0, keyframe.getType() == Float.TYPE ? Keyframe.ofFloat(0.0f) : keyframe.getType() == Integer.TYPE ? Keyframe.ofInt(0.0f) : Keyframe.ofObject(0.0f));
                                            size++;
                                        }
                                    }
                                    Keyframe[] keyframeArr = new Keyframe[size];
                                    arrayList3.toArray(keyframeArr);
                                    int i20 = 0;
                                    while (i20 < size) {
                                        Keyframe keyframe3 = keyframeArr[i20];
                                        float f10 = 0.0f;
                                        if (keyframe3.getFraction() >= 0.0f) {
                                            i10 = size;
                                        } else {
                                            if (i20 != 0) {
                                                int i21 = size - 1;
                                                f10 = 1.0f;
                                                if (i20 != i21) {
                                                    int i22 = i20;
                                                    for (int i23 = i20 + 1; i23 < i21 && keyframeArr[i23].getFraction() < 0.0f; i23++) {
                                                        i22 = i23;
                                                    }
                                                    float fraction3 = (keyframeArr[i22 + 1].getFraction() - keyframeArr[i20 - 1].getFraction()) / ((i22 - i20) + 2);
                                                    int i24 = i20;
                                                    while (i24 <= i22) {
                                                        keyframeArr[i24].setFraction(keyframeArr[i24 - 1].getFraction() + fraction3);
                                                        i24++;
                                                        size = size;
                                                    }
                                                    i10 = size;
                                                }
                                            }
                                            keyframe3.setFraction(f10);
                                            i10 = size;
                                        }
                                        i20++;
                                        size = i10;
                                    }
                                    propertyValuesHolderS = PropertyValuesHolder.ofKeyframe(strH, keyframeArr);
                                    if (i19 == 3) {
                                        propertyValuesHolderS.setEvaluator(g.f11015a);
                                    }
                                }
                                if (propertyValuesHolderS == null) {
                                    propertyValuesHolderS = S(typedArrayT2, i15, 0, 1, strH);
                                }
                                if (propertyValuesHolderS != null) {
                                    if (arrayList2 == null) {
                                        arrayList2 = new ArrayList();
                                    }
                                    arrayList2.add(propertyValuesHolderS);
                                }
                                typedArrayT2.recycle();
                            } else {
                                attributeSet2 = attributeSetAsAttributeSet;
                                str = str2;
                            }
                            xmlResourceParser.next();
                            resources2 = resources;
                            theme2 = theme;
                            xmlResourceParser2 = xmlResourceParser;
                            str2 = str;
                            attributeSetAsAttributeSet = attributeSet2;
                            i12 = 3;
                            i13 = 1;
                            i14 = 2;
                        }
                    }
                    if (arrayList2 != null) {
                        int size2 = arrayList2.size();
                        propertyValuesHolderArr = new PropertyValuesHolder[size2];
                        for (int i25 = 0; i25 < size2; i25++) {
                            propertyValuesHolderArr[i25] = (PropertyValuesHolder) arrayList2.get(i25);
                        }
                    } else {
                        propertyValuesHolderArr = null;
                    }
                    if (propertyValuesHolderArr != null && (animatorF0 instanceof ValueAnimator)) {
                        ((ValueAnimator) animatorF0).setValues(propertyValuesHolderArr);
                    }
                    z = true;
                }
                if (animatorSet != null && !z) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(animatorF0);
                }
                resources2 = resources;
                theme2 = theme;
                xmlResourceParser2 = xmlResourceParser;
            }
        }
        if (animatorSet != null && arrayList != null) {
            Animator[] animatorArr = new Animator[arrayList.size()];
            Iterator it = arrayList.iterator();
            int i26 = 0;
            while (it.hasNext()) {
                animatorArr[i26] = (Animator) it.next();
                i26++;
            }
            if (i9 == 0) {
                animatorSet.playTogether(animatorArr);
            } else {
                animatorSet.playSequentially(animatorArr);
            }
        }
        return animatorF0;
    }

    public static ActionMode.Callback K0(ActionMode.Callback callback, TextView textView) {
        int i9 = Build.VERSION.SDK_INT;
        return (i9 < 26 || i9 > 27 || (callback instanceof u) || callback == null) ? callback : new u(callback, textView);
    }

    public static Object L(int i9) {
        if (i9 >= 2 && i9 <= 1073741824 && Integer.highestOneBit(i9) == i9) {
            if (i9 <= 256) {
                return new byte[i9];
            }
            return i9 <= 65536 ? new short[i9] : new int[i9];
        }
        StringBuilder sb = new StringBuilder(52);
        sb.append("must be power of 2 between 2^1 and 2^30: ");
        sb.append(i9);
        throw new IllegalArgumentException(sb.toString());
    }

    public static Object L0(Bundle bundle, String str, Class cls, Object obj) {
        Object obj2 = bundle.get(str);
        if (obj2 == null) {
            return obj;
        }
        if (cls.isAssignableFrom(obj2.getClass())) {
            return obj2;
        }
        throw new IllegalStateException(String.format("Invalid conditional user property field type. '%s' expected [%s] but was [%s]", str, cls.getCanonicalName(), obj2.getClass().getCanonicalName()));
    }

    public static final void M(k1.g gVar, p pVar, n nVar, float f9, s0.c0 c0Var, v1.l lVar, u0.e eVar, int i9) {
        ArrayList arrayList = gVar.f5785h;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            j jVar = (j) arrayList.get(i10);
            jVar.f5793a.e(pVar, nVar, f9, c0Var, lVar, eVar, i9);
            pVar.o(0.0f, jVar.f5793a.b());
        }
    }

    public static void M0(Bundle bundle, Object obj) {
        if (obj instanceof Double) {
            bundle.putDouble("value", ((Double) obj).doubleValue());
        } else if (obj instanceof Long) {
            bundle.putLong("value", ((Long) obj).longValue());
        } else {
            bundle.putString("value", obj.toString());
        }
    }

    public static final boolean N(int i9, int i10) {
        return i9 == i10;
    }

    public static String O(List list) {
        CharSequence charSequenceValueOf;
        androidx.appcompat.app.AppCompatDialog(list, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int size = list.size();
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = list.get(i10);
            i9++;
            if (i9 > 1) {
                sb.append((CharSequence) ",");
            }
            if (obj == null || (obj instanceof CharSequence)) {
                charSequenceValueOf = (CharSequence) obj;
            } else {
                if (obj instanceof Character) {
                    sb.append(((Character) obj).charValue());
                } else {
                    charSequenceValueOf = String.valueOf(obj);
                }
            }
            sb.append(charSequenceValueOf);
        }
        sb.append((CharSequence) "");
        String string = sb.toString();
        d.l(string, "fastJoinTo(StringBuilder…form)\n        .toString()");
        return string;
    }

    public static void P(Object obj) {
        LongSparseArray longSparseArray;
        if (!f7438f) {
            try {
                f7437e = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e9) {
                Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e9);
            }
            f7438f = true;
        }
        Class cls = f7437e;
        if (cls == null) {
            return;
        }
        if (!f7440h) {
            try {
                Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                f7439g = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e10) {
                Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e10);
            }
            f7440h = true;
        }
        Field field = f7439g;
        if (field == null) {
            return;
        }
        try {
            longSparseArray = (LongSparseArray) field.get(obj);
        } catch (IllegalAccessException e11) {
            Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e11);
            longSparseArray = null;
        }
        if (longSparseArray != null) {
            h0.a(longSparseArray);
        }
    }

    public static final e R() {
        e eVar = f7445m;
        if (eVar != null) {
            return eVar;
        }
        recovered.w0.ImageVectorBuilder dVar = new recovered.w0.ImageVectorBuilder("Filled.Mic");
        int i9 = b1.f9434a;
        g0 g0Var = new g0(recovered.s0.AndroidxComposeUiGraphics.f8397b);
        r1 r1Var = new r1(0);
        r1Var.i(12.0f, 14.0f);
        r1Var.d(1.66f, 0.0f, 2.99f, -1.34f, 2.99f, -3.0f);
        r1Var.g(15.0f, 5.0f);
        r1Var.d(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        recovered.w0.PathSegmentReflectiveCurveTo mVar = new recovered.w0.PathSegmentReflectiveCurveTo(9.0f, 3.34f, 9.0f, 5.0f);
        List list = r1Var.f2607a;
        list.add(mVar);
        r1Var.m(6.0f);
        r1Var.d(0.0f, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
        r1Var.b();
        r1Var.i(17.3f, 11.0f);
        r1Var.d(0.0f, 3.0f, -2.54f, 5.1f, -5.3f, 5.1f);
        list.add(new recovered.w0.PathSegmentReflectiveCurveTo(6.7f, 14.0f, 6.7f, 11.0f));
        r1Var.g(5.0f, 11.0f);
        r1Var.d(0.0f, 3.41f, 2.72f, 6.23f, 6.0f, 6.72f);
        r1Var.g(11.0f, 21.0f);
        r1Var.f(2.0f);
        r1Var.m(-3.28f);
        r1Var.d(3.28f, -0.48f, 6.0f, -3.3f, 6.0f, -6.72f);
        r1Var.f(-1.7f);
        r1Var.b();
        recovered.w0.ImageVectorBuilder.a(dVar, list, g0Var);
        e eVarB = dVar.b();
        f7445m = eVarB;
        return eVarB;
    }

    public static PropertyValuesHolder S(TypedArray typedArray, int i9, int i10, int i11, String str) {
        int color;
        int color2;
        int color3;
        PropertyValuesHolder propertyValuesHolderOfFloat;
        PropertyValuesHolder propertyValuesHolderOfObject;
        TypedValue typedValuePeekValue = typedArray.peekValue(i10);
        int i12 = 1;
        boolean z = typedValuePeekValue != null;
        int i13 = z ? typedValuePeekValue.type : 0;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i11);
        boolean z8 = typedValuePeekValue2 != null;
        int i14 = z8 ? typedValuePeekValue2.type : 0;
        if (i9 == 4) {
            i9 = ((z && c0(i13)) || (z8 && c0(i14))) ? 3 : 0;
        }
        boolean z9 = i9 == 0;
        PropertyValuesHolder propertyValuesHolderOfInt = null;
        if (i9 == 2) {
            String string = typedArray.getString(i10);
            String string2 = typedArray.getString(i11);
            f[] fVarArrM = recovered.a6.OkHttpHeadersComposeTexkotlinx.coroutines.sync.MutexImpl(string);
            f[] fVarArrM2 = recovered.a6.OkHttpHeadersComposeTexkotlinx.coroutines.sync.MutexImpl(string2);
            if (fVarArrM == null && fVarArrM2 == null) {
                return null;
            }
            if (fVarArrM == null) {
                if (fVarArrM2 != null) {
                    return PropertyValuesHolder.ofObject(str, new y3.n(i12), fVarArrM2);
                }
                return null;
            }
            y3.n nVar = new y3.n(i12);
            if (fVarArrM2 == null) {
                propertyValuesHolderOfObject = PropertyValuesHolder.ofObject(str, nVar, fVarArrM);
            } else {
                if (!recovered.a6.OkHttpHeadersComposeText.f(fVarArrM, fVarArrM2)) {
                    throw new InflateException(" Can't morph from " + string + " to " + string2);
                }
                propertyValuesHolderOfObject = PropertyValuesHolder.ofObject(str, nVar, fVarArrM, fVarArrM2);
            }
            return propertyValuesHolderOfObject;
        }
        g gVar = i9 == 3 ? g.f11015a : null;
        if (z9) {
            if (z) {
                float dimension = i13 == 5 ? typedArray.getDimension(i10, 0.0f) : typedArray.getFloat(i10, 0.0f);
                if (z8) {
                    propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, dimension, i14 == 5 ? typedArray.getDimension(i11, 0.0f) : typedArray.getFloat(i11, 0.0f));
                } else {
                    propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, dimension);
                }
            } else {
                propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, i14 == 5 ? typedArray.getDimension(i11, 0.0f) : typedArray.getFloat(i11, 0.0f));
            }
            propertyValuesHolderOfInt = propertyValuesHolderOfFloat;
        } else if (z) {
            if (i13 == 5) {
                color2 = (int) typedArray.getDimension(i10, 0.0f);
            } else {
                color2 = c0(i13) ? typedArray.getColor(i10, 0) : typedArray.getInt(i10, 0);
            }
            if (z8) {
                if (i14 == 5) {
                    color3 = (int) typedArray.getDimension(i11, 0.0f);
                } else {
                    color3 = c0(i14) ? typedArray.getColor(i11, 0) : typedArray.getInt(i11, 0);
                }
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color2, color3);
            } else {
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color2);
            }
        } else if (z8) {
            if (i14 == 5) {
                color = (int) typedArray.getDimension(i11, 0.0f);
            } else {
                color = c0(i14) ? typedArray.getColor(i11, 0) : typedArray.getInt(i11, 0);
            }
            propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color);
        }
        if (propertyValuesHolderOfInt == null || gVar == null) {
            return propertyValuesHolderOfInt;
        }
        propertyValuesHolderOfInt.setEvaluator(gVar);
        return propertyValuesHolderOfInt;
    }

    public static Intent T(Activity activity) {
        Intent intentA = o.a(activity);
        if (intentA != null) {
            return intentA;
        }
        try {
            String strV = V(activity, activity.getComponentName());
            if (strV == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(activity, strV);
            try {
                return V(activity, componentName) == null ? Intenkotlinx.coroutines.sync.MutexImplakeMainActivity(componentName) : new Intent().setComponent(componentName);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("NavUtils", "getParentActivityIntent: bad parentActivityName '" + strV + "' in manifest");
                return null;
            }
        } catch (PackageManager.NameNotFoundException e9) {
            throw new IllegalArgumentException(e9);
        }
    }

    public static Intent U(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String strV = V(context, componentName);
        if (strV == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strV);
        return V(context, componentName2) == null ? Intenkotlinx.coroutines.sync.MutexImplakeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    public static String V(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        int i9;
        String string;
        PackageManager packageManager = context.getPackageManager();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            i9 = 269222528;
        } else {
            i9 = i10 >= 24 ? 787072 : 640;
        }
        ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, i9);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    public static recovered.f4.PRDownloaderDownloadRequestBuilder W(recovered.f4.PRDownloaderDownloadRequestBuilder aVar, h4.b bVar) throws IllegalAccessException {
        int iB = aVar.b();
        String headerField = aVar.f4359s.getHeaderField("Location");
        int i9 = 0;
        do {
            if (iB != 301 && iB != 302 && iB != 303 && iB != 300 && iB != 307 && iB != 308) {
                return aVar;
            }
            if (headerField == null) {
                throw new IllegalAccessException("Location is null");
            }
            bVar.f4820a = headerField;
            aVar = recovered.g4.PRDownloaderConfigFactoryHolder.f4632f.b();
            aVar.a(bVar);
            iB = aVar.b();
            headerField = aVar.f4359s.getHeaderField("Location");
            i9++;
        } while (i9 < 10);
        throw new IllegalAccessException("Max redirection done");
    }

    public static File X(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i9 = 0; i9 < 100; i9++) {
            File file = new File(cacheDir, str + i9);
            try {
                if (file.createNewFile()) {
                    return file;
                }
            } catch (IOException unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    public static p2.c Y(TextView textView) {
        int iA;
        int iD;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 28) {
            return new p2.c(v2.t.b(textView));
        }
        TextPaint textPaint = new TextPaint(textView.getPaint());
        if (i9 >= 23) {
            iA = 1;
            iD = 1;
        } else {
            iA = 0;
            iD = 0;
        }
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        if (i9 >= 23) {
            iA = v2.r.a(textView);
            iD = v2.r.d(textView);
        }
        if (textView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else if (i9 < 28 || (textView.getInputType() & 15) != 3) {
            boolean z = q.b(textView) == 1;
            switch (q.c(textView)) {
                case 2:
                    textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                    break;
                case 3:
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                    break;
                case 4:
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                    break;
                case 5:
                    textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                    break;
                case 6:
                    break;
                default:
                    if (z) {
                    }
                case 7:
                    textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    break;
            }
        } else {
            byte directionality = Character.getDirectionality(v2.t.a(s.a(q.d(textView)))[0].codePointAt(0));
            if (directionality == 1 || directionality == 2) {
                textDirectionHeuristic = TextDirectionHeuristics.RTL;
            } else {
                textDirectionHeuristic = TextDirectionHeuristics.LTR;
            }
        }
        return new p2.c(textPaint, textDirectionHeuristic, iA, iD);
    }

    public static final int Z(int i9, int i10) {
        return (i9 >> i10) & 31;
    }

    /* JADX WARN: Code duplicated, block: B:137:0x0398  */
    /* JADX WARN: Code duplicated, block: B:151:0x03cd  */
    public static final void KBComposeRuntimeAndroidX(c1 c1Var, c cVar, androidx.compose.ui.Modifier oVar, p.z zVar, a0 a0Var, kotlin.jvm.functions.Function3 fVar, m mVar, int i9) {
        int i10;
        String str;
        Object obj;
        p.l lVar;
        boolean z;
        int i11;
        s2 s2VarQ;
        androidx.compose.ui.Modifier oVarG;
        Object obj2;
        p.l lVar2;
        float f9;
        float f10;
        d0 d0Var = (d0) mVar;
        d0Var.V(808253933);
        if ((i9 & 14) == 0) {
            i10 = (d0Var.e(c1Var) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        if ((i9 & 112) == 0) {
            i10 |= d0Var.e(cVar) ? 32 : 16;
        }
        if ((i9 & 896) == 0) {
            i10 |= d0Var.e(oVar) ? 256 : 128;
        }
        if ((i9 & 7168) == 0) {
            i10 |= d0Var.e(zVar) ? 2048 : 1024;
        }
        if ((i9 & 57344) == 0) {
            i10 |= d0Var.e(a0Var) ? 16384 : 8192;
        }
        if ((458752 & i9) == 0) {
            i10 |= d0Var.e(fVar) ? 131072 : 65536;
        }
        if ((374491 & i10) == 74898 && d0Var.x()) {
            d0Var.P();
        } else {
            int i12 = i10 & 14;
            d0Var.U(1157296644);
            boolean zE = d0Var.e(c1Var);
            Object objA = d0Var.A();
            Object obj3 = l.f2533s;
            v2 v2Var = v2.f2645a;
            if (zE || objA == obj3) {
                objA = e0.z(cVar.invoke(c1Var.b()), v2Var);
                d0Var.e0(objA);
            }
            d0Var.q(false);
            j1 j1Var = (j1) objA;
            if (((Boolean) cVar.invoke(c1Var.f7139c.getValue())).booleanValue() || ((Boolean) ((n2) j1Var).getValue()).booleanValue() || c1Var.d()) {
                int i13 = i12 | 48;
                d0Var.U(1215497572);
                int i14 = i13 & 14;
                d0Var.U(1157296644);
                boolean zE2 = d0Var.e(c1Var);
                Object objA2 = d0Var.A();
                if (zE2 || objA2 == obj3) {
                    objA2 = c1Var.b();
                    d0Var.e0(objA2);
                }
                d0Var.q(false);
                if (c1Var.d()) {
                    objA2 = c1Var.b();
                }
                d0Var.U(-1220581778);
                Object objF0 = F0(c1Var, cVar, objA2, d0Var);
                d0Var.q(false);
                Object value = c1Var.f7139c.getValue();
                d0Var.U(-1220581778);
                Object objF1 = F0(c1Var, cVar, value, d0Var);
                d0Var.q(false);
                int i15 = ((i13 << 6) & 7168) | i14;
                d0Var.U(-198307638);
                d0Var.U(1157296644);
                boolean zE3 = d0Var.e(c1Var);
                Object objA3 = d0Var.A();
                if (zE3 || objA3 == obj3) {
                    objA3 = new c1(new androidx.compose.animation.core.MutableTransitionState(objF0), recovered.a2.StringBuilderConstraintLayoutCompose.q(new StringBuilder(), c1Var.f7138b, " > EnterExitTransition"));
                    d0Var.e0(objA3);
                }
                d0Var.q(false);
                c1 c1Var2 = (c1) objA3;
                d0Var.U(511388516);
                boolean zE4 = d0Var.e(c1Var) | d0Var.e(c1Var2);
                Object objA4 = d0Var.A();
                int i16 = 1;
                if (zE4 || objA4 == obj3) {
                    objA4 = new n0(c1Var, i16, c1Var2);
                    d0Var.e0(objA4);
                }
                d0Var.q(false);
                e0.b(c1Var2, (c) objA4, d0Var);
                if (c1Var.d()) {
                    c1Var2.g(c1Var.f7147k, objF0, objF1);
                } else {
                    c1Var2.h(objF1, d0Var, ((i15 >> 3) & 8) | ((i15 >> 6) & 14));
                    c1Var2.f7146j.a(Boolean.FALSE);
                }
                d0Var.q(false);
                d0Var.q(false);
                d0Var.U(511388516);
                boolean zE5 = d0Var.e(c1Var2) | d0Var.e(j1Var);
                Object objA5 = d0Var.A();
                if (zE5 || objA5 == obj3) {
                    objA5 = new p.g(c1Var2, j1Var, null);
                    d0Var.e0(objA5);
                }
                d0Var.q(false);
                e0.c(c1Var2, (kotlin.jvm.functions.Function2) objA5, d0Var);
                int i17 = i10 >> 3;
                int i18 = (i17 & 57344) | (i17 & 112) | (i17 & 896) | (i17 & 7168);
                d0Var.U(-1967270694);
                Object objB = c1Var2.b();
                Object obj4 = t.f6974t;
                m1 m1Var = c1Var2.f7139c;
                if (objB == obj4 || m1Var.getValue() == obj4) {
                    int i19 = i18 & 14;
                    d0Var.U(1157296644);
                    boolean zE6 = d0Var.e(c1Var2);
                    Object objA6 = d0Var.A();
                    if (zE6 || objA6 == obj3) {
                        objA6 = new p.l(c1Var2);
                        d0Var.e0(objA6);
                    }
                    d0Var.q(false);
                    p.l lVar3 = (p.l) objA6;
                    String str2 = "Built-in";
                    int i20 = i18 >> 3;
                    int i21 = i19 | 3072 | (i20 & 112) | (i20 & 896);
                    g1 g1Var = y.f6995a;
                    androidx.appcompat.app.AppCompatDialog(zVar, "enter");
                    androidx.appcompat.app.AppCompatDialog(a0Var, "exit");
                    d0Var.U(914000546);
                    recovered.n0.AndroidxComposeUiModifier lVar4 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    o0 o0Var = zVar.f7001a;
                    o0Var.getClass();
                    j1 j1VarC = e0.C(null, d0Var);
                    o0 o0Var2 = a0Var.f6887a;
                    o0Var2.getClass();
                    x xVar = new x(c1Var2, j1VarC, e0.C(null, d0Var), str2, 1);
                    recovered.androidx.compose.ui.platform.MergedPlatform tVar = recovered.androidx.compose.ui.platform.MergedPlatform.M;
                    androidx.compose.ui.Modifier oVarM = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(lVar4, tVar, xVar), tVar, new x(c1Var2, e0.C(o0Var.f6960b, d0Var), e0.C(o0Var2.f6960b, d0Var), str2, 0));
                    int i22 = i21 & 14;
                    d0Var.U(1157296644);
                    boolean zE7 = d0Var.e(c1Var2);
                    Object objA7 = d0Var.A();
                    if (zE7 || objA7 == obj3) {
                        objA7 = e0.z(Boolean.FALSE, v2Var);
                        d0Var.e0(objA7);
                    }
                    d0Var.q(false);
                    j1 j1Var2 = (j1) objA7;
                    d0Var.U(1157296644);
                    boolean zE8 = d0Var.e(c1Var2);
                    Object objA8 = d0Var.A();
                    if (zE8 || objA8 == obj3) {
                        objA8 = e0.z(Boolean.FALSE, v2Var);
                        d0Var.e0(objA8);
                    }
                    d0Var.q(false);
                    j1 j1Var3 = (j1) objA8;
                    Object objB2 = c1Var2.b();
                    Object value2 = m1Var.getValue();
                    f0 f0Var = o0Var.f6959a;
                    f0 f0Var2 = o0Var2.f6959a;
                    if (objB2 == value2 && !c1Var2.d()) {
                        Boolean bool = Boolean.FALSE;
                        ((n2) j1Var2).a(bool);
                        ((n2) j1Var3).a(bool);
                    } else if (f0Var != null || f0Var2 != null) {
                        ((n2) j1Var2).a(Boolean.TRUE);
                    }
                    d0Var.U(1657241561);
                    n2 n2Var = (n2) j1Var2;
                    if (((Boolean) n2Var.getValue()).booleanValue()) {
                        w wVar = new w(zVar, a0Var, 0);
                        d0Var.U(-492369756);
                        Object objA9 = d0Var.A();
                        if (objA9 == obj3) {
                            objA9 = "Built-in".concat(" alpha");
                            d0Var.e0(objA9);
                        }
                        d0Var.q(false);
                        String str3 = (String) objA9;
                        int i23 = i22 | 384;
                        d0Var.U(-1338768149);
                        g1 g1Var2 = h1.f7191a;
                        int i24 = i23 & 14;
                        int i25 = i23 << 3;
                        int i26 = (i25 & 7168) | i24 | (i25 & 896) | (i25 & 57344);
                        d0Var.U(-142660079);
                        t tVar2 = (t) c1Var2.b();
                        d0Var.U(755689166);
                        int iOrdinal = tVar2.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal == 1) {
                                f9 = 1.0f;
                            } else {
                                if (iOrdinal != 2) {
                                    throw new androidx.fragment.app.q();
                                }
                                if (f0Var2 != null) {
                                    f9 = f0Var2.f6912a;
                                } else {
                                    f9 = 1.0f;
                                }
                            }
                        } else if (f0Var != null) {
                            f9 = f0Var.f6912a;
                        } else {
                            f9 = 1.0f;
                        }
                        d0Var.q(false);
                        Float fValueOf = Float.valueOf(f9);
                        t tVar3 = (t) m1Var.getValue();
                        d0Var.U(755689166);
                        int iOrdinal2 = tVar3.ordinal();
                        if (iOrdinal2 != 0) {
                            if (iOrdinal2 == 1) {
                                f10 = 1.0f;
                            } else {
                                if (iOrdinal2 != 2) {
                                    throw new androidx.fragment.app.q();
                                }
                                if (f0Var2 != null) {
                                    f10 = f0Var2.f6912a;
                                } else {
                                    f10 = 1.0f;
                                }
                            }
                        } else if (f0Var != null) {
                            f10 = f0Var.f6912a;
                        } else {
                            f10 = 1.0f;
                        }
                        d0Var.q(false);
                        str = "Built-in";
                        i11 = -492369756;
                        z = false;
                        lVar = lVar3;
                        obj = obj3;
                        s2VarQ = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.q(c1Var2, fValueOf, Float.valueOf(f10), (q.z) wVar.invoke(c1Var2.c(), d0Var, Integer.valueOf((i26 >> 3) & 112)), g1Var2, str3, d0Var);
                        d0Var.q(false);
                        d0Var.q(false);
                    } else {
                        str = "Built-in";
                        obj = obj3;
                        lVar = lVar3;
                        z = false;
                        i11 = -492369756;
                        s2VarQ = y.f6996b;
                    }
                    s2 s2Var = s2VarQ;
                    d0Var.q(z);
                    if (((Boolean) ((n2) j1Var3).getValue()).booleanValue()) {
                        d0Var.U(1657242461);
                        w wVar2 = new w(zVar, a0Var, 1);
                        d0Var.U(i11);
                        Object objA10 = d0Var.A();
                        Object obj5 = obj;
                        if (objA10 == obj5) {
                            objA10 = str.concat(" scale");
                            d0Var.e0(objA10);
                        }
                        d0Var.q(z);
                        String str4 = (String) objA10;
                        int i27 = i22 | 384;
                        d0Var.U(-1338768149);
                        g1 g1Var3 = h1.f7191a;
                        int i28 = i27 & 14;
                        int i29 = i27 << 3;
                        int i30 = (i29 & 57344) | i28 | (i29 & 896) | (i29 & 7168);
                        d0Var.U(-142660079);
                        t tVar4 = (t) c1Var2.b();
                        d0Var.U(-596129937);
                        int iOrdinal3 = tVar4.ordinal();
                        if (iOrdinal3 != 0 && iOrdinal3 != 1 && iOrdinal3 != 2) {
                            throw new androidx.fragment.app.q();
                        }
                        d0Var.q(z);
                        Float fValueOf2 = Float.valueOf(1.0f);
                        t tVar5 = (t) m1Var.getValue();
                        d0Var.U(-596129937);
                        int iOrdinal4 = tVar5.ordinal();
                        if (iOrdinal4 != 0 && iOrdinal4 != 1 && iOrdinal4 != 2) {
                            throw new androidx.fragment.app.q();
                        }
                        d0Var.q(z);
                        obj2 = obj5;
                        Object objQ = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.q(c1Var2, fValueOf2, Float.valueOf(1.0f), (q.z) wVar2.invoke(c1Var2.c(), d0Var, Integer.valueOf((i30 >> 3) & 112)), g1Var3, str4, d0Var);
                        d0Var.q(z);
                        d0Var.q(z);
                        c1Var2.b();
                        g1 g1Var4 = y.f6995a;
                        int i31 = i22 | 3136;
                        d0Var.U(-142660079);
                        t tVar6 = (t) c1Var2.b();
                        d0Var.U(-288165413);
                        int iOrdinal5 = tVar6.ordinal();
                        if (iOrdinal5 != 0 && iOrdinal5 != 1 && iOrdinal5 != 2) {
                            throw new androidx.fragment.app.q();
                        }
                        long j5 = j0.f8386b;
                        d0Var.q(z);
                        j0 j0Var = new j0(j5);
                        t tVar7 = (t) m1Var.getValue();
                        d0Var.U(-288165413);
                        int iOrdinal6 = tVar7.ordinal();
                        if (iOrdinal6 != 0 && iOrdinal6 != 1 && iOrdinal6 != 2) {
                            throw new androidx.fragment.app.q();
                        }
                        d0Var.q(z);
                        j0 j0Var2 = new j0(j5);
                        x0 x0VarC = c1Var2.c();
                        Integer.valueOf((i31 >> 3) & 112).intValue();
                        androidx.appcompat.app.AppCompatDialog(x0VarC, "$this$null");
                        d0Var.U(-895531546);
                        m0 m0VarY = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(0.0f, null, 7);
                        d0Var.q(z);
                        Object objQ2 = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.q(c1Var2, j0Var, j0Var2, m0VarY, g1Var4, "TransformOriginInterruptionHandling", d0Var);
                        d0Var.q(z);
                        d0Var.U(1618982084);
                        boolean zE9 = d0Var.e(s2Var) | d0Var.e(objQ) | d0Var.e(objQ2);
                        Object objA11 = d0Var.A();
                        if (zE9 || objA11 == obj2) {
                            objA11 = new v(s2Var, objQ, objQ2, z ? 1 : 0);
                            d0Var.e0(objA11);
                        }
                        d0Var.q(z);
                        oVarG = androidx.compose.ui.graphics.a.g(oVarM, (c) objA11);
                    } else {
                        oVarG = oVarM;
                        obj2 = obj;
                        if (((Boolean) n2Var.getValue()).booleanValue()) {
                            d0Var.U(1657244550);
                            d0Var.U(1157296644);
                            boolean zE10 = d0Var.e(s2Var);
                            Object objA12 = d0Var.A();
                            if (zE10 || objA12 == obj2) {
                                objA12 = new p.q(s2Var, 1);
                                d0Var.e0(objA12);
                            }
                            d0Var.q(z);
                            oVarG = androidx.compose.ui.graphics.a.g(oVarG, (c) objA12);
                        } else {
                            d0Var.U(1657244642);
                        }
                    }
                    d0Var.q(z);
                    d0Var.q(z);
                    androidx.compose.ui.Modifier oVarC = oVar.c(oVarG);
                    d0Var.U(-492369756);
                    Object objA13 = d0Var.A();
                    if (objA13 == obj2) {
                        lVar2 = lVar;
                        objA13 = new p.d(lVar2);
                        d0Var.e0(objA13);
                    } else {
                        lVar2 = lVar;
                    }
                    d0Var.q(z);
                    androidx.compose.ui.layout.MeasurePolicy vVar = (androidx.compose.ui.layout.MeasurePolicy) objA13;
                    d0Var.U(-1323940314);
                    androidx.compose.ui.unit.Density bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                    androidx.compose.ui.unit.LayoutDirection iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                    h2 h2Var = (h2) d0Var.k(f1.f984p);
                    recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                    kotlin.jvm.functions.Function0 aVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                    androidx.compose.runtime.internal.ComposableLambdaImpl bVarG = androidx.compose.ui.layout.a.g(oVarC);
                    if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                        e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(aVar);
                    } else {
                        d0Var.g0();
                    }
                    d0Var.f2452x = z;
                    e0.G(d0Var, vVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                    e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                    e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                    y1.l(z ? 1 : 0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                    fVar.invoke(lVar2, d0Var, Integer.valueOf(((i18 >> 9) & 112) | 8));
                    d0Var.q(z);
                    d0Var.q(true);
                    d0Var.q(z);
                } else {
                    z = false;
                }
                d0Var.q(z);
            }
        }
        u1 u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new p.h(c1Var, cVar, oVar, zVar, a0Var, fVar, i9);
    }

    public static final float[] a0(float[] fArr) {
        androidx.appcompat.app.AppCompatDialog(fArr, "m");
        float f9 = fArr[0];
        float f10 = fArr[3];
        float f11 = fArr[6];
        float f12 = fArr[1];
        float f13 = fArr[4];
        float f14 = fArr[7];
        float f15 = fArr[2];
        float f16 = fArr[5];
        float f17 = fArr[8];
        float f18 = (f13 * f17) - (f14 * f16);
        float f19 = (f14 * f15) - (f12 * f17);
        float f20 = (f12 * f16) - (f13 * f15);
        float f21 = (f11 * f20) + (f10 * f19) + (f9 * f18);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f18 / f21;
        fArr2[1] = f19 / f21;
        fArr2[2] = f20 / f21;
        fArr2[3] = ((f11 * f16) - (f10 * f17)) / f21;
        fArr2[4] = ((f17 * f9) - (f11 * f15)) / f21;
        fArr2[5] = ((f15 * f10) - (f16 * f9)) / f21;
        fArr2[6] = ((f10 * f14) - (f11 * f13)) / f21;
        fArr2[7] = ((f11 * f12) - (f14 * f9)) / f21;
        fArr2[8] = ((f9 * f13) - (f10 * f12)) / f21;
        return fArr2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x015f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0169  */
    /* JADX WARN: Code duplicated, block: B:106:0x0184 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:107:0x0186  */
    /* JADX WARN: Code duplicated, block: B:110:0x01aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:111:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:116:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x0061  */
    /* JADX WARN: Code duplicated, block: B:33:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:44:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:54:0x009a  */
    /* JADX WARN: Code duplicated, block: B:55:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:80:0x0108  */
    /* JADX WARN: Code duplicated, block: B:83:0x0113  */
    /* JADX WARN: Code duplicated, block: B:87:0x0119  */
    /* JADX WARN: Code duplicated, block: B:89:0x0123  */
    /* JADX WARN: Code duplicated, block: B:91:0x0127  */
    /* JADX WARN: Code duplicated, block: B:93:0x014e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0159  */
    public static final void b(androidx.compose.animation.core.MutableTransitionState e0Var, androidx.compose.ui.Modifier oVar, p.z zVar, a0 a0Var, String str, kotlin.jvm.functions.Function3 fVar, m mVar, int i9, int i10) {
        int i11;
        androidx.compose.ui.Modifier oVar2;
        int i12;
        p.z zVar2;
        int i13;
        int i14;
        a0 a0Var2;
        int i15;
        int i16;
        String str2;
        int i17;
        int i18;
        androidx.compose.ui.Modifier oVar3;
        androidx.compose.ui.BiasAlignment gVar;
        p.z zVar3;
        boolean zE;
        Object objA;
        c1 c1Var;
        boolean zE2;
        Object objA2;
        a0 a0Var3;
        androidx.compose.ui.Modifier oVar4;
        String str3;
        p.z zVar4;
        p.m mVar2;
        f0 f0Var;
        p.m mVar3;
        p.m mVar4;
        f0 f0Var2;
        p.m mVar5;
        u1 u1VarS;
        androidx.appcompat.app.AppCompatDialog(e0Var, "visibleState");
        androidx.appcompat.app.AppCompatDialog(fVar, "content");
        d0 d0Var = (d0) mVar;
        d0Var.V(-222898426);
        if ((i10 & 1) != 0) {
            i11 = i9 | 6;
        } else if ((i9 & 14) == 0) {
            i11 = (d0Var.e(e0Var) ? 4 : 2) | i9;
        } else {
            i11 = i9;
        }
        int i19 = i10 & 2;
        if (i19 == 0) {
            if ((i9 & 112) == 0) {
                oVar2 = oVar;
                i11 |= d0Var.e(oVar2) ? 32 : 16;
            }
            i12 = i10 & 4;
            if (i12 != 0) {
                if ((i9 & 896) == 0) {
                    zVar2 = zVar;
                    if (d0Var.e(zVar2)) {
                        i13 = 256;
                    } else {
                        i13 = 128;
                    }
                    i11 |= i13;
                }
                i14 = i10 & 8;
                if (i14 != 0) {
                    if ((i9 & 7168) == 0) {
                        a0Var2 = a0Var;
                        if (d0Var.e(a0Var2)) {
                            i15 = 2048;
                        } else {
                            i15 = 1024;
                        }
                        i11 |= i15;
                    }
                    i16 = i10 & 16;
                    if (i16 != 0) {
                        if ((i9 & 57344) == 0) {
                            str2 = str;
                            if (d0Var.e(str2)) {
                                i17 = 16384;
                            } else {
                                i17 = 8192;
                            }
                            i11 |= i17;
                        }
                        if ((i10 & 32) != 0) {
                            if ((i9 & 458752) == 0) {
                                if (d0Var.e(fVar)) {
                                    i18 = 131072;
                                } else {
                                    i18 = 65536;
                                }
                            }
                            if ((i11 & 374491) == 74898 || !d0Var.x()) {
                                if (i19 != 0) {
                                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                                } else {
                                    oVar3 = oVar2;
                                }
                                gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                                if (i12 != 0) {
                                    p.z zVarA = y.a(null, 3);
                                    Map map = o1.f7267a;
                                    mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                                    if ((11 & 4) != 0) {
                                        mVar4 = null;
                                    }
                                    o0 o0Var = zVarA.f7001a;
                                    f0Var2 = o0Var.f6959a;
                                    if (f0Var2 == null) {
                                        f0Var2 = null;
                                    }
                                    mVar5 = o0Var.f6960b;
                                    if (mVar5 != null) {
                                        mVar4 = mVar5;
                                    }
                                    zVar3 = new p.z(new o0(f0Var2, mVar4));
                                } else {
                                    zVar3 = zVar2;
                                }
                                if (i14 != 0) {
                                    a0 a0VarB = y.b(null, 3);
                                    Map map2 = o1.f7267a;
                                    mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                                    if ((11 & 4) != 0) {
                                        mVar2 = null;
                                    }
                                    o0 o0Var2 = a0VarB.f6887a;
                                    f0Var = o0Var2.f6959a;
                                    if (f0Var == null) {
                                        f0Var = null;
                                    }
                                    mVar3 = o0Var2.f6960b;
                                    if (mVar3 != null) {
                                        mVar2 = mVar3;
                                    }
                                    a0Var2 = new a0(new o0(f0Var, mVar2));
                                }
                                if (i16 != 0) {
                                    str2 = "AnimatedVisibility";
                                }
                                d0Var.U(882913843);
                                d0Var.U(1157296644);
                                zE = d0Var.e(e0Var);
                                objA = d0Var.A();
                                Object obj = l.f2533s;
                                if (zE || objA == obj) {
                                    objA = new c1(e0Var, str2);
                                    d0Var.e0(objA);
                                }
                                d0Var.q(false);
                                c1Var = (c1) objA;
                                c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                                d0Var.U(1157296644);
                                zE2 = d0Var.e(c1Var);
                                objA2 = d0Var.A();
                                if (zE2 || objA2 == obj) {
                                    objA2 = new p.p(c1Var, 2);
                                    d0Var.e0(objA2);
                                }
                                d0Var.q(false);
                                e0.b(c1Var, (c) objA2, d0Var);
                                d0Var.q(false);
                                int i20 = i11 << 3;
                                a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i20 & 57344) | (i20 & 896) | 48 | (i20 & 7168) | (i11 & 458752));
                                a0Var3 = a0Var2;
                                oVar4 = oVar3;
                                str3 = str2;
                                zVar4 = zVar3;
                            } else {
                                d0Var.P();
                                oVar4 = oVar2;
                                zVar4 = zVar2;
                                a0Var3 = a0Var2;
                                str3 = str2;
                            }
                            u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                            if (u1VarS == null) {
                                return;
                            }
                            u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
                        }
                        i18 = 196608;
                        i11 |= i18;
                        if ((i11 & 374491) == 74898) {
                            if (i19 != 0) {
                                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar3 = oVar2;
                            }
                            gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                            if (i12 != 0) {
                                p.z zVarA2 = y.a(null, 3);
                                Map map3 = o1.f7267a;
                                mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                                if ((11 & 4) != 0) {
                                    mVar4 = null;
                                }
                                o0 o0Var3 = zVarA2.f7001a;
                                f0Var2 = o0Var3.f6959a;
                                if (f0Var2 == null) {
                                    f0Var2 = null;
                                }
                                mVar5 = o0Var3.f6960b;
                                if (mVar5 != null) {
                                    mVar4 = mVar5;
                                }
                                zVar3 = new p.z(new o0(f0Var2, mVar4));
                            } else {
                                zVar3 = zVar2;
                            }
                            if (i14 != 0) {
                                a0 a0VarB2 = y.b(null, 3);
                                Map map4 = o1.f7267a;
                                mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                                if ((11 & 4) != 0) {
                                    mVar2 = null;
                                }
                                o0 o0Var4 = a0VarB2.f6887a;
                                f0Var = o0Var4.f6959a;
                                if (f0Var == null) {
                                    f0Var = null;
                                }
                                mVar3 = o0Var4.f6960b;
                                if (mVar3 != null) {
                                    mVar2 = mVar3;
                                }
                                a0Var2 = new a0(new o0(f0Var, mVar2));
                            }
                            if (i16 != 0) {
                                str2 = "AnimatedVisibility";
                            }
                            d0Var.U(882913843);
                            d0Var.U(1157296644);
                            zE = d0Var.e(e0Var);
                            objA = d0Var.A();
                            Object obj2 = l.f2533s;
                            if (zE) {
                                objA = new c1(e0Var, str2);
                                d0Var.e0(objA);
                            } else {
                                objA = new c1(e0Var, str2);
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            c1Var = (c1) objA;
                            c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                            d0Var.U(1157296644);
                            zE2 = d0Var.e(c1Var);
                            objA2 = d0Var.A();
                            if (zE2) {
                                objA2 = new p.p(c1Var, 2);
                                d0Var.e0(objA2);
                            } else {
                                objA2 = new p.p(c1Var, 2);
                                d0Var.e0(objA2);
                            }
                            d0Var.q(false);
                            e0.b(c1Var, (c) objA2, d0Var);
                            d0Var.q(false);
                            int i21 = i11 << 3;
                            a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i21 & 57344) | (i21 & 896) | 48 | (i21 & 7168) | (i11 & 458752));
                            a0Var3 = a0Var2;
                            oVar4 = oVar3;
                            str3 = str2;
                            zVar4 = zVar3;
                        } else {
                            if (i19 != 0) {
                                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar3 = oVar2;
                            }
                            gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                            if (i12 != 0) {
                                p.z zVarA3 = y.a(null, 3);
                                Map map5 = o1.f7267a;
                                mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                                if ((11 & 4) != 0) {
                                    mVar4 = null;
                                }
                                o0 o0Var5 = zVarA3.f7001a;
                                f0Var2 = o0Var5.f6959a;
                                if (f0Var2 == null) {
                                    f0Var2 = null;
                                }
                                mVar5 = o0Var5.f6960b;
                                if (mVar5 != null) {
                                    mVar4 = mVar5;
                                }
                                zVar3 = new p.z(new o0(f0Var2, mVar4));
                            } else {
                                zVar3 = zVar2;
                            }
                            if (i14 != 0) {
                                a0 a0VarB3 = y.b(null, 3);
                                Map map6 = o1.f7267a;
                                mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                                if ((11 & 4) != 0) {
                                    mVar2 = null;
                                }
                                o0 o0Var6 = a0VarB3.f6887a;
                                f0Var = o0Var6.f6959a;
                                if (f0Var == null) {
                                    f0Var = null;
                                }
                                mVar3 = o0Var6.f6960b;
                                if (mVar3 != null) {
                                    mVar2 = mVar3;
                                }
                                a0Var2 = new a0(new o0(f0Var, mVar2));
                            }
                            if (i16 != 0) {
                                str2 = "AnimatedVisibility";
                            }
                            d0Var.U(882913843);
                            d0Var.U(1157296644);
                            zE = d0Var.e(e0Var);
                            objA = d0Var.A();
                            Object obj3 = l.f2533s;
                            if (zE) {
                                objA = new c1(e0Var, str2);
                                d0Var.e0(objA);
                            } else {
                                objA = new c1(e0Var, str2);
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            c1Var = (c1) objA;
                            c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                            d0Var.U(1157296644);
                            zE2 = d0Var.e(c1Var);
                            objA2 = d0Var.A();
                            if (zE2) {
                                objA2 = new p.p(c1Var, 2);
                                d0Var.e0(objA2);
                            } else {
                                objA2 = new p.p(c1Var, 2);
                                d0Var.e0(objA2);
                            }
                            d0Var.q(false);
                            e0.b(c1Var, (c) objA2, d0Var);
                            d0Var.q(false);
                            int i22 = i11 << 3;
                            a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i22 & 57344) | (i22 & 896) | 48 | (i22 & 7168) | (i11 & 458752));
                            a0Var3 = a0Var2;
                            oVar4 = oVar3;
                            str3 = str2;
                            zVar4 = zVar3;
                        }
                        u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                        if (u1VarS == null) {
                            return;
                        }
                        u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
                    }
                    i11 |= 24576;
                    str2 = str;
                    if ((i10 & 32) != 0) {
                        if ((i9 & 458752) == 0) {
                            if (d0Var.e(fVar)) {
                                i18 = 131072;
                            } else {
                                i18 = 65536;
                            }
                        }
                        if ((i11 & 374491) == 74898) {
                            if (i19 != 0) {
                                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar3 = oVar2;
                            }
                            gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                            if (i12 != 0) {
                                p.z zVarA4 = y.a(null, 3);
                                Map map7 = o1.f7267a;
                                mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                                if ((11 & 4) != 0) {
                                    mVar4 = null;
                                }
                                o0 o0Var7 = zVarA4.f7001a;
                                f0Var2 = o0Var7.f6959a;
                                if (f0Var2 == null) {
                                    f0Var2 = null;
                                }
                                mVar5 = o0Var7.f6960b;
                                if (mVar5 != null) {
                                    mVar4 = mVar5;
                                }
                                zVar3 = new p.z(new o0(f0Var2, mVar4));
                            } else {
                                zVar3 = zVar2;
                            }
                            if (i14 != 0) {
                                a0 a0VarB4 = y.b(null, 3);
                                Map map8 = o1.f7267a;
                                mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                                if ((11 & 4) != 0) {
                                    mVar2 = null;
                                }
                                o0 o0Var8 = a0VarB4.f6887a;
                                f0Var = o0Var8.f6959a;
                                if (f0Var == null) {
                                    f0Var = null;
                                }
                                mVar3 = o0Var8.f6960b;
                                if (mVar3 != null) {
                                    mVar2 = mVar3;
                                }
                                a0Var2 = new a0(new o0(f0Var, mVar2));
                            }
                            if (i16 != 0) {
                                str2 = "AnimatedVisibility";
                            }
                            d0Var.U(882913843);
                            d0Var.U(1157296644);
                            zE = d0Var.e(e0Var);
                            objA = d0Var.A();
                            Object obj4 = l.f2533s;
                            if (zE) {
                                objA = new c1(e0Var, str2);
                                d0Var.e0(objA);
                            } else {
                                objA = new c1(e0Var, str2);
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            c1Var = (c1) objA;
                            c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                            d0Var.U(1157296644);
                            zE2 = d0Var.e(c1Var);
                            objA2 = d0Var.A();
                            if (zE2) {
                                objA2 = new p.p(c1Var, 2);
                                d0Var.e0(objA2);
                            } else {
                                objA2 = new p.p(c1Var, 2);
                                d0Var.e0(objA2);
                            }
                            d0Var.q(false);
                            e0.b(c1Var, (c) objA2, d0Var);
                            d0Var.q(false);
                            int i23 = i11 << 3;
                            a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i23 & 57344) | (i23 & 896) | 48 | (i23 & 7168) | (i11 & 458752));
                            a0Var3 = a0Var2;
                            oVar4 = oVar3;
                            str3 = str2;
                            zVar4 = zVar3;
                        } else {
                            if (i19 != 0) {
                                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar3 = oVar2;
                            }
                            gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                            if (i12 != 0) {
                                p.z zVarA5 = y.a(null, 3);
                                Map map9 = o1.f7267a;
                                mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                                if ((11 & 4) != 0) {
                                    mVar4 = null;
                                }
                                o0 o0Var9 = zVarA5.f7001a;
                                f0Var2 = o0Var9.f6959a;
                                if (f0Var2 == null) {
                                    f0Var2 = null;
                                }
                                mVar5 = o0Var9.f6960b;
                                if (mVar5 != null) {
                                    mVar4 = mVar5;
                                }
                                zVar3 = new p.z(new o0(f0Var2, mVar4));
                            } else {
                                zVar3 = zVar2;
                            }
                            if (i14 != 0) {
                                a0 a0VarB5 = y.b(null, 3);
                                Map map10 = o1.f7267a;
                                mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                                if ((11 & 4) != 0) {
                                    mVar2 = null;
                                }
                                o0 o0Var10 = a0VarB5.f6887a;
                                f0Var = o0Var10.f6959a;
                                if (f0Var == null) {
                                    f0Var = null;
                                }
                                mVar3 = o0Var10.f6960b;
                                if (mVar3 != null) {
                                    mVar2 = mVar3;
                                }
                                a0Var2 = new a0(new o0(f0Var, mVar2));
                            }
                            if (i16 != 0) {
                                str2 = "AnimatedVisibility";
                            }
                            d0Var.U(882913843);
                            d0Var.U(1157296644);
                            zE = d0Var.e(e0Var);
                            objA = d0Var.A();
                            Object obj5 = l.f2533s;
                            if (zE) {
                                objA = new c1(e0Var, str2);
                                d0Var.e0(objA);
                            } else {
                                objA = new c1(e0Var, str2);
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            c1Var = (c1) objA;
                            c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                            d0Var.U(1157296644);
                            zE2 = d0Var.e(c1Var);
                            objA2 = d0Var.A();
                            if (zE2) {
                                objA2 = new p.p(c1Var, 2);
                                d0Var.e0(objA2);
                            } else {
                                objA2 = new p.p(c1Var, 2);
                                d0Var.e0(objA2);
                            }
                            d0Var.q(false);
                            e0.b(c1Var, (c) objA2, d0Var);
                            d0Var.q(false);
                            int i24 = i11 << 3;
                            a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i24 & 57344) | (i24 & 896) | 48 | (i24 & 7168) | (i11 & 458752));
                            a0Var3 = a0Var2;
                            oVar4 = oVar3;
                            str3 = str2;
                            zVar4 = zVar3;
                        }
                        u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                        if (u1VarS == null) {
                            return;
                        }
                        u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
                    }
                    i18 = 196608;
                    i11 |= i18;
                    if ((i11 & 374491) == 74898) {
                        if (i19 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                        if (i12 != 0) {
                            p.z zVarA6 = y.a(null, 3);
                            Map map11 = o1.f7267a;
                            mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                            if ((11 & 4) != 0) {
                                mVar4 = null;
                            }
                            o0 o0Var11 = zVarA6.f7001a;
                            f0Var2 = o0Var11.f6959a;
                            if (f0Var2 == null) {
                                f0Var2 = null;
                            }
                            mVar5 = o0Var11.f6960b;
                            if (mVar5 != null) {
                                mVar4 = mVar5;
                            }
                            zVar3 = new p.z(new o0(f0Var2, mVar4));
                        } else {
                            zVar3 = zVar2;
                        }
                        if (i14 != 0) {
                            a0 a0VarB6 = y.b(null, 3);
                            Map map12 = o1.f7267a;
                            mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                            if ((11 & 4) != 0) {
                                mVar2 = null;
                            }
                            o0 o0Var12 = a0VarB6.f6887a;
                            f0Var = o0Var12.f6959a;
                            if (f0Var == null) {
                                f0Var = null;
                            }
                            mVar3 = o0Var12.f6960b;
                            if (mVar3 != null) {
                                mVar2 = mVar3;
                            }
                            a0Var2 = new a0(new o0(f0Var, mVar2));
                        }
                        if (i16 != 0) {
                            str2 = "AnimatedVisibility";
                        }
                        d0Var.U(882913843);
                        d0Var.U(1157296644);
                        zE = d0Var.e(e0Var);
                        objA = d0Var.A();
                        Object obj6 = l.f2533s;
                        if (zE) {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        } else {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        c1Var = (c1) objA;
                        c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                        d0Var.U(1157296644);
                        zE2 = d0Var.e(c1Var);
                        objA2 = d0Var.A();
                        if (zE2) {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        } else {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        }
                        d0Var.q(false);
                        e0.b(c1Var, (c) objA2, d0Var);
                        d0Var.q(false);
                        int i25 = i11 << 3;
                        a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i25 & 57344) | (i25 & 896) | 48 | (i25 & 7168) | (i11 & 458752));
                        a0Var3 = a0Var2;
                        oVar4 = oVar3;
                        str3 = str2;
                        zVar4 = zVar3;
                    } else {
                        if (i19 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                        if (i12 != 0) {
                            p.z zVarA7 = y.a(null, 3);
                            Map map13 = o1.f7267a;
                            mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                            if ((11 & 4) != 0) {
                                mVar4 = null;
                            }
                            o0 o0Var13 = zVarA7.f7001a;
                            f0Var2 = o0Var13.f6959a;
                            if (f0Var2 == null) {
                                f0Var2 = null;
                            }
                            mVar5 = o0Var13.f6960b;
                            if (mVar5 != null) {
                                mVar4 = mVar5;
                            }
                            zVar3 = new p.z(new o0(f0Var2, mVar4));
                        } else {
                            zVar3 = zVar2;
                        }
                        if (i14 != 0) {
                            a0 a0VarB7 = y.b(null, 3);
                            Map map14 = o1.f7267a;
                            mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                            if ((11 & 4) != 0) {
                                mVar2 = null;
                            }
                            o0 o0Var14 = a0VarB7.f6887a;
                            f0Var = o0Var14.f6959a;
                            if (f0Var == null) {
                                f0Var = null;
                            }
                            mVar3 = o0Var14.f6960b;
                            if (mVar3 != null) {
                                mVar2 = mVar3;
                            }
                            a0Var2 = new a0(new o0(f0Var, mVar2));
                        }
                        if (i16 != 0) {
                            str2 = "AnimatedVisibility";
                        }
                        d0Var.U(882913843);
                        d0Var.U(1157296644);
                        zE = d0Var.e(e0Var);
                        objA = d0Var.A();
                        Object obj7 = l.f2533s;
                        if (zE) {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        } else {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        c1Var = (c1) objA;
                        c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                        d0Var.U(1157296644);
                        zE2 = d0Var.e(c1Var);
                        objA2 = d0Var.A();
                        if (zE2) {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        } else {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        }
                        d0Var.q(false);
                        e0.b(c1Var, (c) objA2, d0Var);
                        d0Var.q(false);
                        int i26 = i11 << 3;
                        a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i26 & 57344) | (i26 & 896) | 48 | (i26 & 7168) | (i11 & 458752));
                        a0Var3 = a0Var2;
                        oVar4 = oVar3;
                        str3 = str2;
                        zVar4 = zVar3;
                    }
                    u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
                }
                i11 |= 3072;
                a0Var2 = a0Var;
                i16 = i10 & 16;
                if (i16 != 0) {
                    if ((i9 & 57344) == 0) {
                        str2 = str;
                        if (d0Var.e(str2)) {
                            i17 = 16384;
                        } else {
                            i17 = 8192;
                        }
                        i11 |= i17;
                    }
                    if ((i10 & 32) != 0) {
                        if ((i9 & 458752) == 0) {
                            if (d0Var.e(fVar)) {
                                i18 = 131072;
                            } else {
                                i18 = 65536;
                            }
                        }
                        if ((i11 & 374491) == 74898) {
                            if (i19 != 0) {
                                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar3 = oVar2;
                            }
                            gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                            if (i12 != 0) {
                                p.z zVarA8 = y.a(null, 3);
                                Map map15 = o1.f7267a;
                                mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                                if ((11 & 4) != 0) {
                                    mVar4 = null;
                                }
                                o0 o0Var15 = zVarA8.f7001a;
                                f0Var2 = o0Var15.f6959a;
                                if (f0Var2 == null) {
                                    f0Var2 = null;
                                }
                                mVar5 = o0Var15.f6960b;
                                if (mVar5 != null) {
                                    mVar4 = mVar5;
                                }
                                zVar3 = new p.z(new o0(f0Var2, mVar4));
                            } else {
                                zVar3 = zVar2;
                            }
                            if (i14 != 0) {
                                a0 a0VarB8 = y.b(null, 3);
                                Map map16 = o1.f7267a;
                                mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                                if ((11 & 4) != 0) {
                                    mVar2 = null;
                                }
                                o0 o0Var16 = a0VarB8.f6887a;
                                f0Var = o0Var16.f6959a;
                                if (f0Var == null) {
                                    f0Var = null;
                                }
                                mVar3 = o0Var16.f6960b;
                                if (mVar3 != null) {
                                    mVar2 = mVar3;
                                }
                                a0Var2 = new a0(new o0(f0Var, mVar2));
                            }
                            if (i16 != 0) {
                                str2 = "AnimatedVisibility";
                            }
                            d0Var.U(882913843);
                            d0Var.U(1157296644);
                            zE = d0Var.e(e0Var);
                            objA = d0Var.A();
                            Object obj8 = l.f2533s;
                            if (zE) {
                                objA = new c1(e0Var, str2);
                                d0Var.e0(objA);
                            } else {
                                objA = new c1(e0Var, str2);
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            c1Var = (c1) objA;
                            c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                            d0Var.U(1157296644);
                            zE2 = d0Var.e(c1Var);
                            objA2 = d0Var.A();
                            if (zE2) {
                                objA2 = new p.p(c1Var, 2);
                                d0Var.e0(objA2);
                            } else {
                                objA2 = new p.p(c1Var, 2);
                                d0Var.e0(objA2);
                            }
                            d0Var.q(false);
                            e0.b(c1Var, (c) objA2, d0Var);
                            d0Var.q(false);
                            int i27 = i11 << 3;
                            a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i27 & 57344) | (i27 & 896) | 48 | (i27 & 7168) | (i11 & 458752));
                            a0Var3 = a0Var2;
                            oVar4 = oVar3;
                            str3 = str2;
                            zVar4 = zVar3;
                        } else {
                            if (i19 != 0) {
                                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar3 = oVar2;
                            }
                            gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                            if (i12 != 0) {
                                p.z zVarA9 = y.a(null, 3);
                                Map map17 = o1.f7267a;
                                mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                                if ((11 & 4) != 0) {
                                    mVar4 = null;
                                }
                                o0 o0Var17 = zVarA9.f7001a;
                                f0Var2 = o0Var17.f6959a;
                                if (f0Var2 == null) {
                                    f0Var2 = null;
                                }
                                mVar5 = o0Var17.f6960b;
                                if (mVar5 != null) {
                                    mVar4 = mVar5;
                                }
                                zVar3 = new p.z(new o0(f0Var2, mVar4));
                            } else {
                                zVar3 = zVar2;
                            }
                            if (i14 != 0) {
                                a0 a0VarB9 = y.b(null, 3);
                                Map map18 = o1.f7267a;
                                mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                                if ((11 & 4) != 0) {
                                    mVar2 = null;
                                }
                                o0 o0Var18 = a0VarB9.f6887a;
                                f0Var = o0Var18.f6959a;
                                if (f0Var == null) {
                                    f0Var = null;
                                }
                                mVar3 = o0Var18.f6960b;
                                if (mVar3 != null) {
                                    mVar2 = mVar3;
                                }
                                a0Var2 = new a0(new o0(f0Var, mVar2));
                            }
                            if (i16 != 0) {
                                str2 = "AnimatedVisibility";
                            }
                            d0Var.U(882913843);
                            d0Var.U(1157296644);
                            zE = d0Var.e(e0Var);
                            objA = d0Var.A();
                            Object obj9 = l.f2533s;
                            if (zE) {
                                objA = new c1(e0Var, str2);
                                d0Var.e0(objA);
                            } else {
                                objA = new c1(e0Var, str2);
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            c1Var = (c1) objA;
                            c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                            d0Var.U(1157296644);
                            zE2 = d0Var.e(c1Var);
                            objA2 = d0Var.A();
                            if (zE2) {
                                objA2 = new p.p(c1Var, 2);
                                d0Var.e0(objA2);
                            } else {
                                objA2 = new p.p(c1Var, 2);
                                d0Var.e0(objA2);
                            }
                            d0Var.q(false);
                            e0.b(c1Var, (c) objA2, d0Var);
                            d0Var.q(false);
                            int i28 = i11 << 3;
                            a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i28 & 57344) | (i28 & 896) | 48 | (i28 & 7168) | (i11 & 458752));
                            a0Var3 = a0Var2;
                            oVar4 = oVar3;
                            str3 = str2;
                            zVar4 = zVar3;
                        }
                        u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                        if (u1VarS == null) {
                            return;
                        }
                        u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
                    }
                    i18 = 196608;
                    i11 |= i18;
                    if ((i11 & 374491) == 74898) {
                        if (i19 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                        if (i12 != 0) {
                            p.z zVarA10 = y.a(null, 3);
                            Map map19 = o1.f7267a;
                            mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                            if ((11 & 4) != 0) {
                                mVar4 = null;
                            }
                            o0 o0Var19 = zVarA10.f7001a;
                            f0Var2 = o0Var19.f6959a;
                            if (f0Var2 == null) {
                                f0Var2 = null;
                            }
                            mVar5 = o0Var19.f6960b;
                            if (mVar5 != null) {
                                mVar4 = mVar5;
                            }
                            zVar3 = new p.z(new o0(f0Var2, mVar4));
                        } else {
                            zVar3 = zVar2;
                        }
                        if (i14 != 0) {
                            a0 a0VarB10 = y.b(null, 3);
                            Map map110 = o1.f7267a;
                            mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                            if ((11 & 4) != 0) {
                                mVar2 = null;
                            }
                            o0 o0Var110 = a0VarB10.f6887a;
                            f0Var = o0Var110.f6959a;
                            if (f0Var == null) {
                                f0Var = null;
                            }
                            mVar3 = o0Var110.f6960b;
                            if (mVar3 != null) {
                                mVar2 = mVar3;
                            }
                            a0Var2 = new a0(new o0(f0Var, mVar2));
                        }
                        if (i16 != 0) {
                            str2 = "AnimatedVisibility";
                        }
                        d0Var.U(882913843);
                        d0Var.U(1157296644);
                        zE = d0Var.e(e0Var);
                        objA = d0Var.A();
                        Object obj10 = l.f2533s;
                        if (zE) {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        } else {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        c1Var = (c1) objA;
                        c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                        d0Var.U(1157296644);
                        zE2 = d0Var.e(c1Var);
                        objA2 = d0Var.A();
                        if (zE2) {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        } else {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        }
                        d0Var.q(false);
                        e0.b(c1Var, (c) objA2, d0Var);
                        d0Var.q(false);
                        int i29 = i11 << 3;
                        a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i29 & 57344) | (i29 & 896) | 48 | (i29 & 7168) | (i11 & 458752));
                        a0Var3 = a0Var2;
                        oVar4 = oVar3;
                        str3 = str2;
                        zVar4 = zVar3;
                    } else {
                        if (i19 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                        if (i12 != 0) {
                            p.z zVarA11 = y.a(null, 3);
                            Map map111 = o1.f7267a;
                            mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                            if ((11 & 4) != 0) {
                                mVar4 = null;
                            }
                            o0 o0Var111 = zVarA11.f7001a;
                            f0Var2 = o0Var111.f6959a;
                            if (f0Var2 == null) {
                                f0Var2 = null;
                            }
                            mVar5 = o0Var111.f6960b;
                            if (mVar5 != null) {
                                mVar4 = mVar5;
                            }
                            zVar3 = new p.z(new o0(f0Var2, mVar4));
                        } else {
                            zVar3 = zVar2;
                        }
                        if (i14 != 0) {
                            a0 a0VarB11 = y.b(null, 3);
                            Map map112 = o1.f7267a;
                            mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                            if ((11 & 4) != 0) {
                                mVar2 = null;
                            }
                            o0 o0Var112 = a0VarB11.f6887a;
                            f0Var = o0Var112.f6959a;
                            if (f0Var == null) {
                                f0Var = null;
                            }
                            mVar3 = o0Var112.f6960b;
                            if (mVar3 != null) {
                                mVar2 = mVar3;
                            }
                            a0Var2 = new a0(new o0(f0Var, mVar2));
                        }
                        if (i16 != 0) {
                            str2 = "AnimatedVisibility";
                        }
                        d0Var.U(882913843);
                        d0Var.U(1157296644);
                        zE = d0Var.e(e0Var);
                        objA = d0Var.A();
                        Object obj11 = l.f2533s;
                        if (zE) {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        } else {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        c1Var = (c1) objA;
                        c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                        d0Var.U(1157296644);
                        zE2 = d0Var.e(c1Var);
                        objA2 = d0Var.A();
                        if (zE2) {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        } else {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        }
                        d0Var.q(false);
                        e0.b(c1Var, (c) objA2, d0Var);
                        d0Var.q(false);
                        int i210 = i11 << 3;
                        a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i210 & 57344) | (i210 & 896) | 48 | (i210 & 7168) | (i11 & 458752));
                        a0Var3 = a0Var2;
                        oVar4 = oVar3;
                        str3 = str2;
                        zVar4 = zVar3;
                    }
                    u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
                }
                i11 |= 24576;
                str2 = str;
                if ((i10 & 32) != 0) {
                    if ((i9 & 458752) == 0) {
                        if (d0Var.e(fVar)) {
                            i18 = 131072;
                        } else {
                            i18 = 65536;
                        }
                    }
                    if ((i11 & 374491) == 74898) {
                        if (i19 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                        if (i12 != 0) {
                            p.z zVarA12 = y.a(null, 3);
                            Map map113 = o1.f7267a;
                            mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                            if ((11 & 4) != 0) {
                                mVar4 = null;
                            }
                            o0 o0Var113 = zVarA12.f7001a;
                            f0Var2 = o0Var113.f6959a;
                            if (f0Var2 == null) {
                                f0Var2 = null;
                            }
                            mVar5 = o0Var113.f6960b;
                            if (mVar5 != null) {
                                mVar4 = mVar5;
                            }
                            zVar3 = new p.z(new o0(f0Var2, mVar4));
                        } else {
                            zVar3 = zVar2;
                        }
                        if (i14 != 0) {
                            a0 a0VarB12 = y.b(null, 3);
                            Map map114 = o1.f7267a;
                            mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                            if ((11 & 4) != 0) {
                                mVar2 = null;
                            }
                            o0 o0Var114 = a0VarB12.f6887a;
                            f0Var = o0Var114.f6959a;
                            if (f0Var == null) {
                                f0Var = null;
                            }
                            mVar3 = o0Var114.f6960b;
                            if (mVar3 != null) {
                                mVar2 = mVar3;
                            }
                            a0Var2 = new a0(new o0(f0Var, mVar2));
                        }
                        if (i16 != 0) {
                            str2 = "AnimatedVisibility";
                        }
                        d0Var.U(882913843);
                        d0Var.U(1157296644);
                        zE = d0Var.e(e0Var);
                        objA = d0Var.A();
                        Object obj12 = l.f2533s;
                        if (zE) {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        } else {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        c1Var = (c1) objA;
                        c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                        d0Var.U(1157296644);
                        zE2 = d0Var.e(c1Var);
                        objA2 = d0Var.A();
                        if (zE2) {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        } else {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        }
                        d0Var.q(false);
                        e0.b(c1Var, (c) objA2, d0Var);
                        d0Var.q(false);
                        int i211 = i11 << 3;
                        a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i211 & 57344) | (i211 & 896) | 48 | (i211 & 7168) | (i11 & 458752));
                        a0Var3 = a0Var2;
                        oVar4 = oVar3;
                        str3 = str2;
                        zVar4 = zVar3;
                    } else {
                        if (i19 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                        if (i12 != 0) {
                            p.z zVarA13 = y.a(null, 3);
                            Map map115 = o1.f7267a;
                            mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                            if ((11 & 4) != 0) {
                                mVar4 = null;
                            }
                            o0 o0Var115 = zVarA13.f7001a;
                            f0Var2 = o0Var115.f6959a;
                            if (f0Var2 == null) {
                                f0Var2 = null;
                            }
                            mVar5 = o0Var115.f6960b;
                            if (mVar5 != null) {
                                mVar4 = mVar5;
                            }
                            zVar3 = new p.z(new o0(f0Var2, mVar4));
                        } else {
                            zVar3 = zVar2;
                        }
                        if (i14 != 0) {
                            a0 a0VarB13 = y.b(null, 3);
                            Map map116 = o1.f7267a;
                            mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                            if ((11 & 4) != 0) {
                                mVar2 = null;
                            }
                            o0 o0Var116 = a0VarB13.f6887a;
                            f0Var = o0Var116.f6959a;
                            if (f0Var == null) {
                                f0Var = null;
                            }
                            mVar3 = o0Var116.f6960b;
                            if (mVar3 != null) {
                                mVar2 = mVar3;
                            }
                            a0Var2 = new a0(new o0(f0Var, mVar2));
                        }
                        if (i16 != 0) {
                            str2 = "AnimatedVisibility";
                        }
                        d0Var.U(882913843);
                        d0Var.U(1157296644);
                        zE = d0Var.e(e0Var);
                        objA = d0Var.A();
                        Object obj13 = l.f2533s;
                        if (zE) {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        } else {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        c1Var = (c1) objA;
                        c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                        d0Var.U(1157296644);
                        zE2 = d0Var.e(c1Var);
                        objA2 = d0Var.A();
                        if (zE2) {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        } else {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        }
                        d0Var.q(false);
                        e0.b(c1Var, (c) objA2, d0Var);
                        d0Var.q(false);
                        int i212 = i11 << 3;
                        a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i212 & 57344) | (i212 & 896) | 48 | (i212 & 7168) | (i11 & 458752));
                        a0Var3 = a0Var2;
                        oVar4 = oVar3;
                        str3 = str2;
                        zVar4 = zVar3;
                    }
                    u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
                }
                i18 = 196608;
                i11 |= i18;
                if ((i11 & 374491) == 74898) {
                    if (i19 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                    if (i12 != 0) {
                        p.z zVarA14 = y.a(null, 3);
                        Map map117 = o1.f7267a;
                        mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                        if ((11 & 4) != 0) {
                            mVar4 = null;
                        }
                        o0 o0Var117 = zVarA14.f7001a;
                        f0Var2 = o0Var117.f6959a;
                        if (f0Var2 == null) {
                            f0Var2 = null;
                        }
                        mVar5 = o0Var117.f6960b;
                        if (mVar5 != null) {
                            mVar4 = mVar5;
                        }
                        zVar3 = new p.z(new o0(f0Var2, mVar4));
                    } else {
                        zVar3 = zVar2;
                    }
                    if (i14 != 0) {
                        a0 a0VarB14 = y.b(null, 3);
                        Map map118 = o1.f7267a;
                        mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                        if ((11 & 4) != 0) {
                            mVar2 = null;
                        }
                        o0 o0Var118 = a0VarB14.f6887a;
                        f0Var = o0Var118.f6959a;
                        if (f0Var == null) {
                            f0Var = null;
                        }
                        mVar3 = o0Var118.f6960b;
                        if (mVar3 != null) {
                            mVar2 = mVar3;
                        }
                        a0Var2 = new a0(new o0(f0Var, mVar2));
                    }
                    if (i16 != 0) {
                        str2 = "AnimatedVisibility";
                    }
                    d0Var.U(882913843);
                    d0Var.U(1157296644);
                    zE = d0Var.e(e0Var);
                    objA = d0Var.A();
                    Object obj14 = l.f2533s;
                    if (zE) {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    } else {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    c1Var = (c1) objA;
                    c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                    d0Var.U(1157296644);
                    zE2 = d0Var.e(c1Var);
                    objA2 = d0Var.A();
                    if (zE2) {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    } else {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    }
                    d0Var.q(false);
                    e0.b(c1Var, (c) objA2, d0Var);
                    d0Var.q(false);
                    int i213 = i11 << 3;
                    a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i213 & 57344) | (i213 & 896) | 48 | (i213 & 7168) | (i11 & 458752));
                    a0Var3 = a0Var2;
                    oVar4 = oVar3;
                    str3 = str2;
                    zVar4 = zVar3;
                } else {
                    if (i19 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                    if (i12 != 0) {
                        p.z zVarA15 = y.a(null, 3);
                        Map map119 = o1.f7267a;
                        mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                        if ((11 & 4) != 0) {
                            mVar4 = null;
                        }
                        o0 o0Var119 = zVarA15.f7001a;
                        f0Var2 = o0Var119.f6959a;
                        if (f0Var2 == null) {
                            f0Var2 = null;
                        }
                        mVar5 = o0Var119.f6960b;
                        if (mVar5 != null) {
                            mVar4 = mVar5;
                        }
                        zVar3 = new p.z(new o0(f0Var2, mVar4));
                    } else {
                        zVar3 = zVar2;
                    }
                    if (i14 != 0) {
                        a0 a0VarB15 = y.b(null, 3);
                        Map map1110 = o1.f7267a;
                        mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                        if ((11 & 4) != 0) {
                            mVar2 = null;
                        }
                        o0 o0Var1110 = a0VarB15.f6887a;
                        f0Var = o0Var1110.f6959a;
                        if (f0Var == null) {
                            f0Var = null;
                        }
                        mVar3 = o0Var1110.f6960b;
                        if (mVar3 != null) {
                            mVar2 = mVar3;
                        }
                        a0Var2 = new a0(new o0(f0Var, mVar2));
                    }
                    if (i16 != 0) {
                        str2 = "AnimatedVisibility";
                    }
                    d0Var.U(882913843);
                    d0Var.U(1157296644);
                    zE = d0Var.e(e0Var);
                    objA = d0Var.A();
                    Object obj15 = l.f2533s;
                    if (zE) {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    } else {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    c1Var = (c1) objA;
                    c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                    d0Var.U(1157296644);
                    zE2 = d0Var.e(c1Var);
                    objA2 = d0Var.A();
                    if (zE2) {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    } else {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    }
                    d0Var.q(false);
                    e0.b(c1Var, (c) objA2, d0Var);
                    d0Var.q(false);
                    int i214 = i11 << 3;
                    a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i214 & 57344) | (i214 & 896) | 48 | (i214 & 7168) | (i11 & 458752));
                    a0Var3 = a0Var2;
                    oVar4 = oVar3;
                    str3 = str2;
                    zVar4 = zVar3;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
            }
            i11 |= 384;
            zVar2 = zVar;
            i14 = i10 & 8;
            if (i14 != 0) {
                if ((i9 & 7168) == 0) {
                    a0Var2 = a0Var;
                    if (d0Var.e(a0Var2)) {
                        i15 = 2048;
                    } else {
                        i15 = 1024;
                    }
                    i11 |= i15;
                }
                i16 = i10 & 16;
                if (i16 != 0) {
                    if ((i9 & 57344) == 0) {
                        str2 = str;
                        if (d0Var.e(str2)) {
                            i17 = 16384;
                        } else {
                            i17 = 8192;
                        }
                        i11 |= i17;
                    }
                    if ((i10 & 32) != 0) {
                        if ((i9 & 458752) == 0) {
                            if (d0Var.e(fVar)) {
                                i18 = 131072;
                            } else {
                                i18 = 65536;
                            }
                        }
                        if ((i11 & 374491) == 74898) {
                            if (i19 != 0) {
                                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar3 = oVar2;
                            }
                            gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                            if (i12 != 0) {
                                p.z zVarA16 = y.a(null, 3);
                                Map map1111 = o1.f7267a;
                                mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                                if ((11 & 4) != 0) {
                                    mVar4 = null;
                                }
                                o0 o0Var1111 = zVarA16.f7001a;
                                f0Var2 = o0Var1111.f6959a;
                                if (f0Var2 == null) {
                                    f0Var2 = null;
                                }
                                mVar5 = o0Var1111.f6960b;
                                if (mVar5 != null) {
                                    mVar4 = mVar5;
                                }
                                zVar3 = new p.z(new o0(f0Var2, mVar4));
                            } else {
                                zVar3 = zVar2;
                            }
                            if (i14 != 0) {
                                a0 a0VarB16 = y.b(null, 3);
                                Map map1112 = o1.f7267a;
                                mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                                if ((11 & 4) != 0) {
                                    mVar2 = null;
                                }
                                o0 o0Var1112 = a0VarB16.f6887a;
                                f0Var = o0Var1112.f6959a;
                                if (f0Var == null) {
                                    f0Var = null;
                                }
                                mVar3 = o0Var1112.f6960b;
                                if (mVar3 != null) {
                                    mVar2 = mVar3;
                                }
                                a0Var2 = new a0(new o0(f0Var, mVar2));
                            }
                            if (i16 != 0) {
                                str2 = "AnimatedVisibility";
                            }
                            d0Var.U(882913843);
                            d0Var.U(1157296644);
                            zE = d0Var.e(e0Var);
                            objA = d0Var.A();
                            Object obj16 = l.f2533s;
                            if (zE) {
                                objA = new c1(e0Var, str2);
                                d0Var.e0(objA);
                            } else {
                                objA = new c1(e0Var, str2);
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            c1Var = (c1) objA;
                            c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                            d0Var.U(1157296644);
                            zE2 = d0Var.e(c1Var);
                            objA2 = d0Var.A();
                            if (zE2) {
                                objA2 = new p.p(c1Var, 2);
                                d0Var.e0(objA2);
                            } else {
                                objA2 = new p.p(c1Var, 2);
                                d0Var.e0(objA2);
                            }
                            d0Var.q(false);
                            e0.b(c1Var, (c) objA2, d0Var);
                            d0Var.q(false);
                            int i215 = i11 << 3;
                            a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i215 & 57344) | (i215 & 896) | 48 | (i215 & 7168) | (i11 & 458752));
                            a0Var3 = a0Var2;
                            oVar4 = oVar3;
                            str3 = str2;
                            zVar4 = zVar3;
                        } else {
                            if (i19 != 0) {
                                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar3 = oVar2;
                            }
                            gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                            if (i12 != 0) {
                                p.z zVarA17 = y.a(null, 3);
                                Map map1113 = o1.f7267a;
                                mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                                if ((11 & 4) != 0) {
                                    mVar4 = null;
                                }
                                o0 o0Var1113 = zVarA17.f7001a;
                                f0Var2 = o0Var1113.f6959a;
                                if (f0Var2 == null) {
                                    f0Var2 = null;
                                }
                                mVar5 = o0Var1113.f6960b;
                                if (mVar5 != null) {
                                    mVar4 = mVar5;
                                }
                                zVar3 = new p.z(new o0(f0Var2, mVar4));
                            } else {
                                zVar3 = zVar2;
                            }
                            if (i14 != 0) {
                                a0 a0VarB17 = y.b(null, 3);
                                Map map1114 = o1.f7267a;
                                mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                                if ((11 & 4) != 0) {
                                    mVar2 = null;
                                }
                                o0 o0Var1114 = a0VarB17.f6887a;
                                f0Var = o0Var1114.f6959a;
                                if (f0Var == null) {
                                    f0Var = null;
                                }
                                mVar3 = o0Var1114.f6960b;
                                if (mVar3 != null) {
                                    mVar2 = mVar3;
                                }
                                a0Var2 = new a0(new o0(f0Var, mVar2));
                            }
                            if (i16 != 0) {
                                str2 = "AnimatedVisibility";
                            }
                            d0Var.U(882913843);
                            d0Var.U(1157296644);
                            zE = d0Var.e(e0Var);
                            objA = d0Var.A();
                            Object obj17 = l.f2533s;
                            if (zE) {
                                objA = new c1(e0Var, str2);
                                d0Var.e0(objA);
                            } else {
                                objA = new c1(e0Var, str2);
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            c1Var = (c1) objA;
                            c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                            d0Var.U(1157296644);
                            zE2 = d0Var.e(c1Var);
                            objA2 = d0Var.A();
                            if (zE2) {
                                objA2 = new p.p(c1Var, 2);
                                d0Var.e0(objA2);
                            } else {
                                objA2 = new p.p(c1Var, 2);
                                d0Var.e0(objA2);
                            }
                            d0Var.q(false);
                            e0.b(c1Var, (c) objA2, d0Var);
                            d0Var.q(false);
                            int i216 = i11 << 3;
                            a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i216 & 57344) | (i216 & 896) | 48 | (i216 & 7168) | (i11 & 458752));
                            a0Var3 = a0Var2;
                            oVar4 = oVar3;
                            str3 = str2;
                            zVar4 = zVar3;
                        }
                        u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                        if (u1VarS == null) {
                            return;
                        }
                        u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
                    }
                    i18 = 196608;
                    i11 |= i18;
                    if ((i11 & 374491) == 74898) {
                        if (i19 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                        if (i12 != 0) {
                            p.z zVarA18 = y.a(null, 3);
                            Map map1115 = o1.f7267a;
                            mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                            if ((11 & 4) != 0) {
                                mVar4 = null;
                            }
                            o0 o0Var1115 = zVarA18.f7001a;
                            f0Var2 = o0Var1115.f6959a;
                            if (f0Var2 == null) {
                                f0Var2 = null;
                            }
                            mVar5 = o0Var1115.f6960b;
                            if (mVar5 != null) {
                                mVar4 = mVar5;
                            }
                            zVar3 = new p.z(new o0(f0Var2, mVar4));
                        } else {
                            zVar3 = zVar2;
                        }
                        if (i14 != 0) {
                            a0 a0VarB18 = y.b(null, 3);
                            Map map1116 = o1.f7267a;
                            mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                            if ((11 & 4) != 0) {
                                mVar2 = null;
                            }
                            o0 o0Var1116 = a0VarB18.f6887a;
                            f0Var = o0Var1116.f6959a;
                            if (f0Var == null) {
                                f0Var = null;
                            }
                            mVar3 = o0Var1116.f6960b;
                            if (mVar3 != null) {
                                mVar2 = mVar3;
                            }
                            a0Var2 = new a0(new o0(f0Var, mVar2));
                        }
                        if (i16 != 0) {
                            str2 = "AnimatedVisibility";
                        }
                        d0Var.U(882913843);
                        d0Var.U(1157296644);
                        zE = d0Var.e(e0Var);
                        objA = d0Var.A();
                        Object obj18 = l.f2533s;
                        if (zE) {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        } else {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        c1Var = (c1) objA;
                        c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                        d0Var.U(1157296644);
                        zE2 = d0Var.e(c1Var);
                        objA2 = d0Var.A();
                        if (zE2) {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        } else {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        }
                        d0Var.q(false);
                        e0.b(c1Var, (c) objA2, d0Var);
                        d0Var.q(false);
                        int i217 = i11 << 3;
                        a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i217 & 57344) | (i217 & 896) | 48 | (i217 & 7168) | (i11 & 458752));
                        a0Var3 = a0Var2;
                        oVar4 = oVar3;
                        str3 = str2;
                        zVar4 = zVar3;
                    } else {
                        if (i19 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                        if (i12 != 0) {
                            p.z zVarA19 = y.a(null, 3);
                            Map map1117 = o1.f7267a;
                            mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                            if ((11 & 4) != 0) {
                                mVar4 = null;
                            }
                            o0 o0Var1117 = zVarA19.f7001a;
                            f0Var2 = o0Var1117.f6959a;
                            if (f0Var2 == null) {
                                f0Var2 = null;
                            }
                            mVar5 = o0Var1117.f6960b;
                            if (mVar5 != null) {
                                mVar4 = mVar5;
                            }
                            zVar3 = new p.z(new o0(f0Var2, mVar4));
                        } else {
                            zVar3 = zVar2;
                        }
                        if (i14 != 0) {
                            a0 a0VarB19 = y.b(null, 3);
                            Map map1118 = o1.f7267a;
                            mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                            if ((11 & 4) != 0) {
                                mVar2 = null;
                            }
                            o0 o0Var1118 = a0VarB19.f6887a;
                            f0Var = o0Var1118.f6959a;
                            if (f0Var == null) {
                                f0Var = null;
                            }
                            mVar3 = o0Var1118.f6960b;
                            if (mVar3 != null) {
                                mVar2 = mVar3;
                            }
                            a0Var2 = new a0(new o0(f0Var, mVar2));
                        }
                        if (i16 != 0) {
                            str2 = "AnimatedVisibility";
                        }
                        d0Var.U(882913843);
                        d0Var.U(1157296644);
                        zE = d0Var.e(e0Var);
                        objA = d0Var.A();
                        Object obj19 = l.f2533s;
                        if (zE) {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        } else {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        c1Var = (c1) objA;
                        c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                        d0Var.U(1157296644);
                        zE2 = d0Var.e(c1Var);
                        objA2 = d0Var.A();
                        if (zE2) {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        } else {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        }
                        d0Var.q(false);
                        e0.b(c1Var, (c) objA2, d0Var);
                        d0Var.q(false);
                        int i218 = i11 << 3;
                        a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i218 & 57344) | (i218 & 896) | 48 | (i218 & 7168) | (i11 & 458752));
                        a0Var3 = a0Var2;
                        oVar4 = oVar3;
                        str3 = str2;
                        zVar4 = zVar3;
                    }
                    u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
                }
                i11 |= 24576;
                str2 = str;
                if ((i10 & 32) != 0) {
                    if ((i9 & 458752) == 0) {
                        if (d0Var.e(fVar)) {
                            i18 = 131072;
                        } else {
                            i18 = 65536;
                        }
                    }
                    if ((i11 & 374491) == 74898) {
                        if (i19 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                        if (i12 != 0) {
                            p.z zVarA110 = y.a(null, 3);
                            Map map1119 = o1.f7267a;
                            mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                            if ((11 & 4) != 0) {
                                mVar4 = null;
                            }
                            o0 o0Var1119 = zVarA110.f7001a;
                            f0Var2 = o0Var1119.f6959a;
                            if (f0Var2 == null) {
                                f0Var2 = null;
                            }
                            mVar5 = o0Var1119.f6960b;
                            if (mVar5 != null) {
                                mVar4 = mVar5;
                            }
                            zVar3 = new p.z(new o0(f0Var2, mVar4));
                        } else {
                            zVar3 = zVar2;
                        }
                        if (i14 != 0) {
                            a0 a0VarB110 = y.b(null, 3);
                            Map map11110 = o1.f7267a;
                            mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                            if ((11 & 4) != 0) {
                                mVar2 = null;
                            }
                            o0 o0Var11110 = a0VarB110.f6887a;
                            f0Var = o0Var11110.f6959a;
                            if (f0Var == null) {
                                f0Var = null;
                            }
                            mVar3 = o0Var11110.f6960b;
                            if (mVar3 != null) {
                                mVar2 = mVar3;
                            }
                            a0Var2 = new a0(new o0(f0Var, mVar2));
                        }
                        if (i16 != 0) {
                            str2 = "AnimatedVisibility";
                        }
                        d0Var.U(882913843);
                        d0Var.U(1157296644);
                        zE = d0Var.e(e0Var);
                        objA = d0Var.A();
                        Object obj110 = l.f2533s;
                        if (zE) {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        } else {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        c1Var = (c1) objA;
                        c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                        d0Var.U(1157296644);
                        zE2 = d0Var.e(c1Var);
                        objA2 = d0Var.A();
                        if (zE2) {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        } else {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        }
                        d0Var.q(false);
                        e0.b(c1Var, (c) objA2, d0Var);
                        d0Var.q(false);
                        int i219 = i11 << 3;
                        a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i219 & 57344) | (i219 & 896) | 48 | (i219 & 7168) | (i11 & 458752));
                        a0Var3 = a0Var2;
                        oVar4 = oVar3;
                        str3 = str2;
                        zVar4 = zVar3;
                    } else {
                        if (i19 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                        if (i12 != 0) {
                            p.z zVarA111 = y.a(null, 3);
                            Map map11111 = o1.f7267a;
                            mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                            if ((11 & 4) != 0) {
                                mVar4 = null;
                            }
                            o0 o0Var11111 = zVarA111.f7001a;
                            f0Var2 = o0Var11111.f6959a;
                            if (f0Var2 == null) {
                                f0Var2 = null;
                            }
                            mVar5 = o0Var11111.f6960b;
                            if (mVar5 != null) {
                                mVar4 = mVar5;
                            }
                            zVar3 = new p.z(new o0(f0Var2, mVar4));
                        } else {
                            zVar3 = zVar2;
                        }
                        if (i14 != 0) {
                            a0 a0VarB111 = y.b(null, 3);
                            Map map11112 = o1.f7267a;
                            mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                            if ((11 & 4) != 0) {
                                mVar2 = null;
                            }
                            o0 o0Var11112 = a0VarB111.f6887a;
                            f0Var = o0Var11112.f6959a;
                            if (f0Var == null) {
                                f0Var = null;
                            }
                            mVar3 = o0Var11112.f6960b;
                            if (mVar3 != null) {
                                mVar2 = mVar3;
                            }
                            a0Var2 = new a0(new o0(f0Var, mVar2));
                        }
                        if (i16 != 0) {
                            str2 = "AnimatedVisibility";
                        }
                        d0Var.U(882913843);
                        d0Var.U(1157296644);
                        zE = d0Var.e(e0Var);
                        objA = d0Var.A();
                        Object obj111 = l.f2533s;
                        if (zE) {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        } else {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        c1Var = (c1) objA;
                        c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                        d0Var.U(1157296644);
                        zE2 = d0Var.e(c1Var);
                        objA2 = d0Var.A();
                        if (zE2) {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        } else {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        }
                        d0Var.q(false);
                        e0.b(c1Var, (c) objA2, d0Var);
                        d0Var.q(false);
                        int i2110 = i11 << 3;
                        a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i2110 & 57344) | (i2110 & 896) | 48 | (i2110 & 7168) | (i11 & 458752));
                        a0Var3 = a0Var2;
                        oVar4 = oVar3;
                        str3 = str2;
                        zVar4 = zVar3;
                    }
                    u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
                }
                i18 = 196608;
                i11 |= i18;
                if ((i11 & 374491) == 74898) {
                    if (i19 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                    if (i12 != 0) {
                        p.z zVarA112 = y.a(null, 3);
                        Map map11113 = o1.f7267a;
                        mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                        if ((11 & 4) != 0) {
                            mVar4 = null;
                        }
                        o0 o0Var11113 = zVarA112.f7001a;
                        f0Var2 = o0Var11113.f6959a;
                        if (f0Var2 == null) {
                            f0Var2 = null;
                        }
                        mVar5 = o0Var11113.f6960b;
                        if (mVar5 != null) {
                            mVar4 = mVar5;
                        }
                        zVar3 = new p.z(new o0(f0Var2, mVar4));
                    } else {
                        zVar3 = zVar2;
                    }
                    if (i14 != 0) {
                        a0 a0VarB112 = y.b(null, 3);
                        Map map11114 = o1.f7267a;
                        mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                        if ((11 & 4) != 0) {
                            mVar2 = null;
                        }
                        o0 o0Var11114 = a0VarB112.f6887a;
                        f0Var = o0Var11114.f6959a;
                        if (f0Var == null) {
                            f0Var = null;
                        }
                        mVar3 = o0Var11114.f6960b;
                        if (mVar3 != null) {
                            mVar2 = mVar3;
                        }
                        a0Var2 = new a0(new o0(f0Var, mVar2));
                    }
                    if (i16 != 0) {
                        str2 = "AnimatedVisibility";
                    }
                    d0Var.U(882913843);
                    d0Var.U(1157296644);
                    zE = d0Var.e(e0Var);
                    objA = d0Var.A();
                    Object obj112 = l.f2533s;
                    if (zE) {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    } else {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    c1Var = (c1) objA;
                    c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                    d0Var.U(1157296644);
                    zE2 = d0Var.e(c1Var);
                    objA2 = d0Var.A();
                    if (zE2) {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    } else {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    }
                    d0Var.q(false);
                    e0.b(c1Var, (c) objA2, d0Var);
                    d0Var.q(false);
                    int i2111 = i11 << 3;
                    a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i2111 & 57344) | (i2111 & 896) | 48 | (i2111 & 7168) | (i11 & 458752));
                    a0Var3 = a0Var2;
                    oVar4 = oVar3;
                    str3 = str2;
                    zVar4 = zVar3;
                } else {
                    if (i19 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                    if (i12 != 0) {
                        p.z zVarA113 = y.a(null, 3);
                        Map map11115 = o1.f7267a;
                        mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                        if ((11 & 4) != 0) {
                            mVar4 = null;
                        }
                        o0 o0Var11115 = zVarA113.f7001a;
                        f0Var2 = o0Var11115.f6959a;
                        if (f0Var2 == null) {
                            f0Var2 = null;
                        }
                        mVar5 = o0Var11115.f6960b;
                        if (mVar5 != null) {
                            mVar4 = mVar5;
                        }
                        zVar3 = new p.z(new o0(f0Var2, mVar4));
                    } else {
                        zVar3 = zVar2;
                    }
                    if (i14 != 0) {
                        a0 a0VarB113 = y.b(null, 3);
                        Map map11116 = o1.f7267a;
                        mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                        if ((11 & 4) != 0) {
                            mVar2 = null;
                        }
                        o0 o0Var11116 = a0VarB113.f6887a;
                        f0Var = o0Var11116.f6959a;
                        if (f0Var == null) {
                            f0Var = null;
                        }
                        mVar3 = o0Var11116.f6960b;
                        if (mVar3 != null) {
                            mVar2 = mVar3;
                        }
                        a0Var2 = new a0(new o0(f0Var, mVar2));
                    }
                    if (i16 != 0) {
                        str2 = "AnimatedVisibility";
                    }
                    d0Var.U(882913843);
                    d0Var.U(1157296644);
                    zE = d0Var.e(e0Var);
                    objA = d0Var.A();
                    Object obj113 = l.f2533s;
                    if (zE) {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    } else {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    c1Var = (c1) objA;
                    c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                    d0Var.U(1157296644);
                    zE2 = d0Var.e(c1Var);
                    objA2 = d0Var.A();
                    if (zE2) {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    } else {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    }
                    d0Var.q(false);
                    e0.b(c1Var, (c) objA2, d0Var);
                    d0Var.q(false);
                    int i2112 = i11 << 3;
                    a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i2112 & 57344) | (i2112 & 896) | 48 | (i2112 & 7168) | (i11 & 458752));
                    a0Var3 = a0Var2;
                    oVar4 = oVar3;
                    str3 = str2;
                    zVar4 = zVar3;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
            }
            i11 |= 3072;
            a0Var2 = a0Var;
            i16 = i10 & 16;
            if (i16 != 0) {
                if ((i9 & 57344) == 0) {
                    str2 = str;
                    if (d0Var.e(str2)) {
                        i17 = 16384;
                    } else {
                        i17 = 8192;
                    }
                    i11 |= i17;
                }
                if ((i10 & 32) != 0) {
                    if ((i9 & 458752) == 0) {
                        if (d0Var.e(fVar)) {
                            i18 = 131072;
                        } else {
                            i18 = 65536;
                        }
                    }
                    if ((i11 & 374491) == 74898) {
                        if (i19 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                        if (i12 != 0) {
                            p.z zVarA114 = y.a(null, 3);
                            Map map11117 = o1.f7267a;
                            mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                            if ((11 & 4) != 0) {
                                mVar4 = null;
                            }
                            o0 o0Var11117 = zVarA114.f7001a;
                            f0Var2 = o0Var11117.f6959a;
                            if (f0Var2 == null) {
                                f0Var2 = null;
                            }
                            mVar5 = o0Var11117.f6960b;
                            if (mVar5 != null) {
                                mVar4 = mVar5;
                            }
                            zVar3 = new p.z(new o0(f0Var2, mVar4));
                        } else {
                            zVar3 = zVar2;
                        }
                        if (i14 != 0) {
                            a0 a0VarB114 = y.b(null, 3);
                            Map map11118 = o1.f7267a;
                            mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                            if ((11 & 4) != 0) {
                                mVar2 = null;
                            }
                            o0 o0Var11118 = a0VarB114.f6887a;
                            f0Var = o0Var11118.f6959a;
                            if (f0Var == null) {
                                f0Var = null;
                            }
                            mVar3 = o0Var11118.f6960b;
                            if (mVar3 != null) {
                                mVar2 = mVar3;
                            }
                            a0Var2 = new a0(new o0(f0Var, mVar2));
                        }
                        if (i16 != 0) {
                            str2 = "AnimatedVisibility";
                        }
                        d0Var.U(882913843);
                        d0Var.U(1157296644);
                        zE = d0Var.e(e0Var);
                        objA = d0Var.A();
                        Object obj114 = l.f2533s;
                        if (zE) {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        } else {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        c1Var = (c1) objA;
                        c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                        d0Var.U(1157296644);
                        zE2 = d0Var.e(c1Var);
                        objA2 = d0Var.A();
                        if (zE2) {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        } else {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        }
                        d0Var.q(false);
                        e0.b(c1Var, (c) objA2, d0Var);
                        d0Var.q(false);
                        int i2113 = i11 << 3;
                        a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i2113 & 57344) | (i2113 & 896) | 48 | (i2113 & 7168) | (i11 & 458752));
                        a0Var3 = a0Var2;
                        oVar4 = oVar3;
                        str3 = str2;
                        zVar4 = zVar3;
                    } else {
                        if (i19 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                        if (i12 != 0) {
                            p.z zVarA115 = y.a(null, 3);
                            Map map11119 = o1.f7267a;
                            mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                            if ((11 & 4) != 0) {
                                mVar4 = null;
                            }
                            o0 o0Var11119 = zVarA115.f7001a;
                            f0Var2 = o0Var11119.f6959a;
                            if (f0Var2 == null) {
                                f0Var2 = null;
                            }
                            mVar5 = o0Var11119.f6960b;
                            if (mVar5 != null) {
                                mVar4 = mVar5;
                            }
                            zVar3 = new p.z(new o0(f0Var2, mVar4));
                        } else {
                            zVar3 = zVar2;
                        }
                        if (i14 != 0) {
                            a0 a0VarB115 = y.b(null, 3);
                            Map map111110 = o1.f7267a;
                            mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                            if ((11 & 4) != 0) {
                                mVar2 = null;
                            }
                            o0 o0Var111110 = a0VarB115.f6887a;
                            f0Var = o0Var111110.f6959a;
                            if (f0Var == null) {
                                f0Var = null;
                            }
                            mVar3 = o0Var111110.f6960b;
                            if (mVar3 != null) {
                                mVar2 = mVar3;
                            }
                            a0Var2 = new a0(new o0(f0Var, mVar2));
                        }
                        if (i16 != 0) {
                            str2 = "AnimatedVisibility";
                        }
                        d0Var.U(882913843);
                        d0Var.U(1157296644);
                        zE = d0Var.e(e0Var);
                        objA = d0Var.A();
                        Object obj115 = l.f2533s;
                        if (zE) {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        } else {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        c1Var = (c1) objA;
                        c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                        d0Var.U(1157296644);
                        zE2 = d0Var.e(c1Var);
                        objA2 = d0Var.A();
                        if (zE2) {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        } else {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        }
                        d0Var.q(false);
                        e0.b(c1Var, (c) objA2, d0Var);
                        d0Var.q(false);
                        int i2114 = i11 << 3;
                        a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i2114 & 57344) | (i2114 & 896) | 48 | (i2114 & 7168) | (i11 & 458752));
                        a0Var3 = a0Var2;
                        oVar4 = oVar3;
                        str3 = str2;
                        zVar4 = zVar3;
                    }
                    u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
                }
                i18 = 196608;
                i11 |= i18;
                if ((i11 & 374491) == 74898) {
                    if (i19 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                    if (i12 != 0) {
                        p.z zVarA116 = y.a(null, 3);
                        Map map111111 = o1.f7267a;
                        mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                        if ((11 & 4) != 0) {
                            mVar4 = null;
                        }
                        o0 o0Var111111 = zVarA116.f7001a;
                        f0Var2 = o0Var111111.f6959a;
                        if (f0Var2 == null) {
                            f0Var2 = null;
                        }
                        mVar5 = o0Var111111.f6960b;
                        if (mVar5 != null) {
                            mVar4 = mVar5;
                        }
                        zVar3 = new p.z(new o0(f0Var2, mVar4));
                    } else {
                        zVar3 = zVar2;
                    }
                    if (i14 != 0) {
                        a0 a0VarB116 = y.b(null, 3);
                        Map map111112 = o1.f7267a;
                        mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                        if ((11 & 4) != 0) {
                            mVar2 = null;
                        }
                        o0 o0Var111112 = a0VarB116.f6887a;
                        f0Var = o0Var111112.f6959a;
                        if (f0Var == null) {
                            f0Var = null;
                        }
                        mVar3 = o0Var111112.f6960b;
                        if (mVar3 != null) {
                            mVar2 = mVar3;
                        }
                        a0Var2 = new a0(new o0(f0Var, mVar2));
                    }
                    if (i16 != 0) {
                        str2 = "AnimatedVisibility";
                    }
                    d0Var.U(882913843);
                    d0Var.U(1157296644);
                    zE = d0Var.e(e0Var);
                    objA = d0Var.A();
                    Object obj116 = l.f2533s;
                    if (zE) {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    } else {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    c1Var = (c1) objA;
                    c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                    d0Var.U(1157296644);
                    zE2 = d0Var.e(c1Var);
                    objA2 = d0Var.A();
                    if (zE2) {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    } else {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    }
                    d0Var.q(false);
                    e0.b(c1Var, (c) objA2, d0Var);
                    d0Var.q(false);
                    int i2115 = i11 << 3;
                    a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i2115 & 57344) | (i2115 & 896) | 48 | (i2115 & 7168) | (i11 & 458752));
                    a0Var3 = a0Var2;
                    oVar4 = oVar3;
                    str3 = str2;
                    zVar4 = zVar3;
                } else {
                    if (i19 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                    if (i12 != 0) {
                        p.z zVarA117 = y.a(null, 3);
                        Map map111113 = o1.f7267a;
                        mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                        if ((11 & 4) != 0) {
                            mVar4 = null;
                        }
                        o0 o0Var111113 = zVarA117.f7001a;
                        f0Var2 = o0Var111113.f6959a;
                        if (f0Var2 == null) {
                            f0Var2 = null;
                        }
                        mVar5 = o0Var111113.f6960b;
                        if (mVar5 != null) {
                            mVar4 = mVar5;
                        }
                        zVar3 = new p.z(new o0(f0Var2, mVar4));
                    } else {
                        zVar3 = zVar2;
                    }
                    if (i14 != 0) {
                        a0 a0VarB117 = y.b(null, 3);
                        Map map111114 = o1.f7267a;
                        mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                        if ((11 & 4) != 0) {
                            mVar2 = null;
                        }
                        o0 o0Var111114 = a0VarB117.f6887a;
                        f0Var = o0Var111114.f6959a;
                        if (f0Var == null) {
                            f0Var = null;
                        }
                        mVar3 = o0Var111114.f6960b;
                        if (mVar3 != null) {
                            mVar2 = mVar3;
                        }
                        a0Var2 = new a0(new o0(f0Var, mVar2));
                    }
                    if (i16 != 0) {
                        str2 = "AnimatedVisibility";
                    }
                    d0Var.U(882913843);
                    d0Var.U(1157296644);
                    zE = d0Var.e(e0Var);
                    objA = d0Var.A();
                    Object obj117 = l.f2533s;
                    if (zE) {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    } else {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    c1Var = (c1) objA;
                    c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                    d0Var.U(1157296644);
                    zE2 = d0Var.e(c1Var);
                    objA2 = d0Var.A();
                    if (zE2) {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    } else {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    }
                    d0Var.q(false);
                    e0.b(c1Var, (c) objA2, d0Var);
                    d0Var.q(false);
                    int i2116 = i11 << 3;
                    a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i2116 & 57344) | (i2116 & 896) | 48 | (i2116 & 7168) | (i11 & 458752));
                    a0Var3 = a0Var2;
                    oVar4 = oVar3;
                    str3 = str2;
                    zVar4 = zVar3;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
            }
            i11 |= 24576;
            str2 = str;
            if ((i10 & 32) != 0) {
                if ((i9 & 458752) == 0) {
                    if (d0Var.e(fVar)) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                }
                if ((i11 & 374491) == 74898) {
                    if (i19 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                    if (i12 != 0) {
                        p.z zVarA118 = y.a(null, 3);
                        Map map111115 = o1.f7267a;
                        mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                        if ((11 & 4) != 0) {
                            mVar4 = null;
                        }
                        o0 o0Var111115 = zVarA118.f7001a;
                        f0Var2 = o0Var111115.f6959a;
                        if (f0Var2 == null) {
                            f0Var2 = null;
                        }
                        mVar5 = o0Var111115.f6960b;
                        if (mVar5 != null) {
                            mVar4 = mVar5;
                        }
                        zVar3 = new p.z(new o0(f0Var2, mVar4));
                    } else {
                        zVar3 = zVar2;
                    }
                    if (i14 != 0) {
                        a0 a0VarB118 = y.b(null, 3);
                        Map map111116 = o1.f7267a;
                        mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                        if ((11 & 4) != 0) {
                            mVar2 = null;
                        }
                        o0 o0Var111116 = a0VarB118.f6887a;
                        f0Var = o0Var111116.f6959a;
                        if (f0Var == null) {
                            f0Var = null;
                        }
                        mVar3 = o0Var111116.f6960b;
                        if (mVar3 != null) {
                            mVar2 = mVar3;
                        }
                        a0Var2 = new a0(new o0(f0Var, mVar2));
                    }
                    if (i16 != 0) {
                        str2 = "AnimatedVisibility";
                    }
                    d0Var.U(882913843);
                    d0Var.U(1157296644);
                    zE = d0Var.e(e0Var);
                    objA = d0Var.A();
                    Object obj118 = l.f2533s;
                    if (zE) {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    } else {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    c1Var = (c1) objA;
                    c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                    d0Var.U(1157296644);
                    zE2 = d0Var.e(c1Var);
                    objA2 = d0Var.A();
                    if (zE2) {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    } else {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    }
                    d0Var.q(false);
                    e0.b(c1Var, (c) objA2, d0Var);
                    d0Var.q(false);
                    int i2117 = i11 << 3;
                    a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i2117 & 57344) | (i2117 & 896) | 48 | (i2117 & 7168) | (i11 & 458752));
                    a0Var3 = a0Var2;
                    oVar4 = oVar3;
                    str3 = str2;
                    zVar4 = zVar3;
                } else {
                    if (i19 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                    if (i12 != 0) {
                        p.z zVarA119 = y.a(null, 3);
                        Map map111117 = o1.f7267a;
                        mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                        if ((11 & 4) != 0) {
                            mVar4 = null;
                        }
                        o0 o0Var111117 = zVarA119.f7001a;
                        f0Var2 = o0Var111117.f6959a;
                        if (f0Var2 == null) {
                            f0Var2 = null;
                        }
                        mVar5 = o0Var111117.f6960b;
                        if (mVar5 != null) {
                            mVar4 = mVar5;
                        }
                        zVar3 = new p.z(new o0(f0Var2, mVar4));
                    } else {
                        zVar3 = zVar2;
                    }
                    if (i14 != 0) {
                        a0 a0VarB119 = y.b(null, 3);
                        Map map111118 = o1.f7267a;
                        mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                        if ((11 & 4) != 0) {
                            mVar2 = null;
                        }
                        o0 o0Var111118 = a0VarB119.f6887a;
                        f0Var = o0Var111118.f6959a;
                        if (f0Var == null) {
                            f0Var = null;
                        }
                        mVar3 = o0Var111118.f6960b;
                        if (mVar3 != null) {
                            mVar2 = mVar3;
                        }
                        a0Var2 = new a0(new o0(f0Var, mVar2));
                    }
                    if (i16 != 0) {
                        str2 = "AnimatedVisibility";
                    }
                    d0Var.U(882913843);
                    d0Var.U(1157296644);
                    zE = d0Var.e(e0Var);
                    objA = d0Var.A();
                    Object obj119 = l.f2533s;
                    if (zE) {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    } else {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    c1Var = (c1) objA;
                    c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                    d0Var.U(1157296644);
                    zE2 = d0Var.e(c1Var);
                    objA2 = d0Var.A();
                    if (zE2) {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    } else {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    }
                    d0Var.q(false);
                    e0.b(c1Var, (c) objA2, d0Var);
                    d0Var.q(false);
                    int i2118 = i11 << 3;
                    a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i2118 & 57344) | (i2118 & 896) | 48 | (i2118 & 7168) | (i11 & 458752));
                    a0Var3 = a0Var2;
                    oVar4 = oVar3;
                    str3 = str2;
                    zVar4 = zVar3;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
            }
            i18 = 196608;
            i11 |= i18;
            if ((i11 & 374491) == 74898) {
                if (i19 != 0) {
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                if (i12 != 0) {
                    p.z zVarA1110 = y.a(null, 3);
                    Map map111119 = o1.f7267a;
                    mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                    if ((11 & 4) != 0) {
                        mVar4 = null;
                    }
                    o0 o0Var111119 = zVarA1110.f7001a;
                    f0Var2 = o0Var111119.f6959a;
                    if (f0Var2 == null) {
                        f0Var2 = null;
                    }
                    mVar5 = o0Var111119.f6960b;
                    if (mVar5 != null) {
                        mVar4 = mVar5;
                    }
                    zVar3 = new p.z(new o0(f0Var2, mVar4));
                } else {
                    zVar3 = zVar2;
                }
                if (i14 != 0) {
                    a0 a0VarB1110 = y.b(null, 3);
                    Map map1111110 = o1.f7267a;
                    mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                    if ((11 & 4) != 0) {
                        mVar2 = null;
                    }
                    o0 o0Var1111110 = a0VarB1110.f6887a;
                    f0Var = o0Var1111110.f6959a;
                    if (f0Var == null) {
                        f0Var = null;
                    }
                    mVar3 = o0Var1111110.f6960b;
                    if (mVar3 != null) {
                        mVar2 = mVar3;
                    }
                    a0Var2 = new a0(new o0(f0Var, mVar2));
                }
                if (i16 != 0) {
                    str2 = "AnimatedVisibility";
                }
                d0Var.U(882913843);
                d0Var.U(1157296644);
                zE = d0Var.e(e0Var);
                objA = d0Var.A();
                Object obj1110 = l.f2533s;
                if (zE) {
                    objA = new c1(e0Var, str2);
                    d0Var.e0(objA);
                } else {
                    objA = new c1(e0Var, str2);
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                c1Var = (c1) objA;
                c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                d0Var.U(1157296644);
                zE2 = d0Var.e(c1Var);
                objA2 = d0Var.A();
                if (zE2) {
                    objA2 = new p.p(c1Var, 2);
                    d0Var.e0(objA2);
                } else {
                    objA2 = new p.p(c1Var, 2);
                    d0Var.e0(objA2);
                }
                d0Var.q(false);
                e0.b(c1Var, (c) objA2, d0Var);
                d0Var.q(false);
                int i2119 = i11 << 3;
                a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i2119 & 57344) | (i2119 & 896) | 48 | (i2119 & 7168) | (i11 & 458752));
                a0Var3 = a0Var2;
                oVar4 = oVar3;
                str3 = str2;
                zVar4 = zVar3;
            } else {
                if (i19 != 0) {
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                if (i12 != 0) {
                    p.z zVarA1111 = y.a(null, 3);
                    Map map1111111 = o1.f7267a;
                    mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                    if ((11 & 4) != 0) {
                        mVar4 = null;
                    }
                    o0 o0Var1111111 = zVarA1111.f7001a;
                    f0Var2 = o0Var1111111.f6959a;
                    if (f0Var2 == null) {
                        f0Var2 = null;
                    }
                    mVar5 = o0Var1111111.f6960b;
                    if (mVar5 != null) {
                        mVar4 = mVar5;
                    }
                    zVar3 = new p.z(new o0(f0Var2, mVar4));
                } else {
                    zVar3 = zVar2;
                }
                if (i14 != 0) {
                    a0 a0VarB1111 = y.b(null, 3);
                    Map map1111112 = o1.f7267a;
                    mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                    if ((11 & 4) != 0) {
                        mVar2 = null;
                    }
                    o0 o0Var1111112 = a0VarB1111.f6887a;
                    f0Var = o0Var1111112.f6959a;
                    if (f0Var == null) {
                        f0Var = null;
                    }
                    mVar3 = o0Var1111112.f6960b;
                    if (mVar3 != null) {
                        mVar2 = mVar3;
                    }
                    a0Var2 = new a0(new o0(f0Var, mVar2));
                }
                if (i16 != 0) {
                    str2 = "AnimatedVisibility";
                }
                d0Var.U(882913843);
                d0Var.U(1157296644);
                zE = d0Var.e(e0Var);
                objA = d0Var.A();
                Object obj1111 = l.f2533s;
                if (zE) {
                    objA = new c1(e0Var, str2);
                    d0Var.e0(objA);
                } else {
                    objA = new c1(e0Var, str2);
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                c1Var = (c1) objA;
                c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                d0Var.U(1157296644);
                zE2 = d0Var.e(c1Var);
                objA2 = d0Var.A();
                if (zE2) {
                    objA2 = new p.p(c1Var, 2);
                    d0Var.e0(objA2);
                } else {
                    objA2 = new p.p(c1Var, 2);
                    d0Var.e0(objA2);
                }
                d0Var.q(false);
                e0.b(c1Var, (c) objA2, d0Var);
                d0Var.q(false);
                int i21110 = i11 << 3;
                a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i21110 & 57344) | (i21110 & 896) | 48 | (i21110 & 7168) | (i11 & 458752));
                a0Var3 = a0Var2;
                oVar4 = oVar3;
                str3 = str2;
                zVar4 = zVar3;
            }
            u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
        }
        i11 |= 48;
        oVar2 = oVar;
        i12 = i10 & 4;
        if (i12 != 0) {
            if ((i9 & 896) == 0) {
                zVar2 = zVar;
                if (d0Var.e(zVar2)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i11 |= i13;
            }
            i14 = i10 & 8;
            if (i14 != 0) {
                if ((i9 & 7168) == 0) {
                    a0Var2 = a0Var;
                    if (d0Var.e(a0Var2)) {
                        i15 = 2048;
                    } else {
                        i15 = 1024;
                    }
                    i11 |= i15;
                }
                i16 = i10 & 16;
                if (i16 != 0) {
                    if ((i9 & 57344) == 0) {
                        str2 = str;
                        if (d0Var.e(str2)) {
                            i17 = 16384;
                        } else {
                            i17 = 8192;
                        }
                        i11 |= i17;
                    }
                    if ((i10 & 32) != 0) {
                        if ((i9 & 458752) == 0) {
                            if (d0Var.e(fVar)) {
                                i18 = 131072;
                            } else {
                                i18 = 65536;
                            }
                        }
                        if ((i11 & 374491) == 74898) {
                            if (i19 != 0) {
                                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar3 = oVar2;
                            }
                            gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                            if (i12 != 0) {
                                p.z zVarA1112 = y.a(null, 3);
                                Map map1111113 = o1.f7267a;
                                mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                                if ((11 & 4) != 0) {
                                    mVar4 = null;
                                }
                                o0 o0Var1111113 = zVarA1112.f7001a;
                                f0Var2 = o0Var1111113.f6959a;
                                if (f0Var2 == null) {
                                    f0Var2 = null;
                                }
                                mVar5 = o0Var1111113.f6960b;
                                if (mVar5 != null) {
                                    mVar4 = mVar5;
                                }
                                zVar3 = new p.z(new o0(f0Var2, mVar4));
                            } else {
                                zVar3 = zVar2;
                            }
                            if (i14 != 0) {
                                a0 a0VarB1112 = y.b(null, 3);
                                Map map1111114 = o1.f7267a;
                                mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                                if ((11 & 4) != 0) {
                                    mVar2 = null;
                                }
                                o0 o0Var1111114 = a0VarB1112.f6887a;
                                f0Var = o0Var1111114.f6959a;
                                if (f0Var == null) {
                                    f0Var = null;
                                }
                                mVar3 = o0Var1111114.f6960b;
                                if (mVar3 != null) {
                                    mVar2 = mVar3;
                                }
                                a0Var2 = new a0(new o0(f0Var, mVar2));
                            }
                            if (i16 != 0) {
                                str2 = "AnimatedVisibility";
                            }
                            d0Var.U(882913843);
                            d0Var.U(1157296644);
                            zE = d0Var.e(e0Var);
                            objA = d0Var.A();
                            Object obj1112 = l.f2533s;
                            if (zE) {
                                objA = new c1(e0Var, str2);
                                d0Var.e0(objA);
                            } else {
                                objA = new c1(e0Var, str2);
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            c1Var = (c1) objA;
                            c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                            d0Var.U(1157296644);
                            zE2 = d0Var.e(c1Var);
                            objA2 = d0Var.A();
                            if (zE2) {
                                objA2 = new p.p(c1Var, 2);
                                d0Var.e0(objA2);
                            } else {
                                objA2 = new p.p(c1Var, 2);
                                d0Var.e0(objA2);
                            }
                            d0Var.q(false);
                            e0.b(c1Var, (c) objA2, d0Var);
                            d0Var.q(false);
                            int i21111 = i11 << 3;
                            a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i21111 & 57344) | (i21111 & 896) | 48 | (i21111 & 7168) | (i11 & 458752));
                            a0Var3 = a0Var2;
                            oVar4 = oVar3;
                            str3 = str2;
                            zVar4 = zVar3;
                        } else {
                            if (i19 != 0) {
                                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar3 = oVar2;
                            }
                            gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                            if (i12 != 0) {
                                p.z zVarA1113 = y.a(null, 3);
                                Map map1111115 = o1.f7267a;
                                mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                                if ((11 & 4) != 0) {
                                    mVar4 = null;
                                }
                                o0 o0Var1111115 = zVarA1113.f7001a;
                                f0Var2 = o0Var1111115.f6959a;
                                if (f0Var2 == null) {
                                    f0Var2 = null;
                                }
                                mVar5 = o0Var1111115.f6960b;
                                if (mVar5 != null) {
                                    mVar4 = mVar5;
                                }
                                zVar3 = new p.z(new o0(f0Var2, mVar4));
                            } else {
                                zVar3 = zVar2;
                            }
                            if (i14 != 0) {
                                a0 a0VarB1113 = y.b(null, 3);
                                Map map1111116 = o1.f7267a;
                                mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                                if ((11 & 4) != 0) {
                                    mVar2 = null;
                                }
                                o0 o0Var1111116 = a0VarB1113.f6887a;
                                f0Var = o0Var1111116.f6959a;
                                if (f0Var == null) {
                                    f0Var = null;
                                }
                                mVar3 = o0Var1111116.f6960b;
                                if (mVar3 != null) {
                                    mVar2 = mVar3;
                                }
                                a0Var2 = new a0(new o0(f0Var, mVar2));
                            }
                            if (i16 != 0) {
                                str2 = "AnimatedVisibility";
                            }
                            d0Var.U(882913843);
                            d0Var.U(1157296644);
                            zE = d0Var.e(e0Var);
                            objA = d0Var.A();
                            Object obj1113 = l.f2533s;
                            if (zE) {
                                objA = new c1(e0Var, str2);
                                d0Var.e0(objA);
                            } else {
                                objA = new c1(e0Var, str2);
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            c1Var = (c1) objA;
                            c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                            d0Var.U(1157296644);
                            zE2 = d0Var.e(c1Var);
                            objA2 = d0Var.A();
                            if (zE2) {
                                objA2 = new p.p(c1Var, 2);
                                d0Var.e0(objA2);
                            } else {
                                objA2 = new p.p(c1Var, 2);
                                d0Var.e0(objA2);
                            }
                            d0Var.q(false);
                            e0.b(c1Var, (c) objA2, d0Var);
                            d0Var.q(false);
                            int i21112 = i11 << 3;
                            a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i21112 & 57344) | (i21112 & 896) | 48 | (i21112 & 7168) | (i11 & 458752));
                            a0Var3 = a0Var2;
                            oVar4 = oVar3;
                            str3 = str2;
                            zVar4 = zVar3;
                        }
                        u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                        if (u1VarS == null) {
                            return;
                        }
                        u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
                    }
                    i18 = 196608;
                    i11 |= i18;
                    if ((i11 & 374491) == 74898) {
                        if (i19 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                        if (i12 != 0) {
                            p.z zVarA1114 = y.a(null, 3);
                            Map map1111117 = o1.f7267a;
                            mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                            if ((11 & 4) != 0) {
                                mVar4 = null;
                            }
                            o0 o0Var1111117 = zVarA1114.f7001a;
                            f0Var2 = o0Var1111117.f6959a;
                            if (f0Var2 == null) {
                                f0Var2 = null;
                            }
                            mVar5 = o0Var1111117.f6960b;
                            if (mVar5 != null) {
                                mVar4 = mVar5;
                            }
                            zVar3 = new p.z(new o0(f0Var2, mVar4));
                        } else {
                            zVar3 = zVar2;
                        }
                        if (i14 != 0) {
                            a0 a0VarB1114 = y.b(null, 3);
                            Map map1111118 = o1.f7267a;
                            mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                            if ((11 & 4) != 0) {
                                mVar2 = null;
                            }
                            o0 o0Var1111118 = a0VarB1114.f6887a;
                            f0Var = o0Var1111118.f6959a;
                            if (f0Var == null) {
                                f0Var = null;
                            }
                            mVar3 = o0Var1111118.f6960b;
                            if (mVar3 != null) {
                                mVar2 = mVar3;
                            }
                            a0Var2 = new a0(new o0(f0Var, mVar2));
                        }
                        if (i16 != 0) {
                            str2 = "AnimatedVisibility";
                        }
                        d0Var.U(882913843);
                        d0Var.U(1157296644);
                        zE = d0Var.e(e0Var);
                        objA = d0Var.A();
                        Object obj1114 = l.f2533s;
                        if (zE) {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        } else {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        c1Var = (c1) objA;
                        c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                        d0Var.U(1157296644);
                        zE2 = d0Var.e(c1Var);
                        objA2 = d0Var.A();
                        if (zE2) {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        } else {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        }
                        d0Var.q(false);
                        e0.b(c1Var, (c) objA2, d0Var);
                        d0Var.q(false);
                        int i21113 = i11 << 3;
                        a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i21113 & 57344) | (i21113 & 896) | 48 | (i21113 & 7168) | (i11 & 458752));
                        a0Var3 = a0Var2;
                        oVar4 = oVar3;
                        str3 = str2;
                        zVar4 = zVar3;
                    } else {
                        if (i19 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                        if (i12 != 0) {
                            p.z zVarA1115 = y.a(null, 3);
                            Map map1111119 = o1.f7267a;
                            mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                            if ((11 & 4) != 0) {
                                mVar4 = null;
                            }
                            o0 o0Var1111119 = zVarA1115.f7001a;
                            f0Var2 = o0Var1111119.f6959a;
                            if (f0Var2 == null) {
                                f0Var2 = null;
                            }
                            mVar5 = o0Var1111119.f6960b;
                            if (mVar5 != null) {
                                mVar4 = mVar5;
                            }
                            zVar3 = new p.z(new o0(f0Var2, mVar4));
                        } else {
                            zVar3 = zVar2;
                        }
                        if (i14 != 0) {
                            a0 a0VarB1115 = y.b(null, 3);
                            Map map11111110 = o1.f7267a;
                            mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                            if ((11 & 4) != 0) {
                                mVar2 = null;
                            }
                            o0 o0Var11111110 = a0VarB1115.f6887a;
                            f0Var = o0Var11111110.f6959a;
                            if (f0Var == null) {
                                f0Var = null;
                            }
                            mVar3 = o0Var11111110.f6960b;
                            if (mVar3 != null) {
                                mVar2 = mVar3;
                            }
                            a0Var2 = new a0(new o0(f0Var, mVar2));
                        }
                        if (i16 != 0) {
                            str2 = "AnimatedVisibility";
                        }
                        d0Var.U(882913843);
                        d0Var.U(1157296644);
                        zE = d0Var.e(e0Var);
                        objA = d0Var.A();
                        Object obj1115 = l.f2533s;
                        if (zE) {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        } else {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        c1Var = (c1) objA;
                        c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                        d0Var.U(1157296644);
                        zE2 = d0Var.e(c1Var);
                        objA2 = d0Var.A();
                        if (zE2) {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        } else {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        }
                        d0Var.q(false);
                        e0.b(c1Var, (c) objA2, d0Var);
                        d0Var.q(false);
                        int i21114 = i11 << 3;
                        a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i21114 & 57344) | (i21114 & 896) | 48 | (i21114 & 7168) | (i11 & 458752));
                        a0Var3 = a0Var2;
                        oVar4 = oVar3;
                        str3 = str2;
                        zVar4 = zVar3;
                    }
                    u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
                }
                i11 |= 24576;
                str2 = str;
                if ((i10 & 32) != 0) {
                    if ((i9 & 458752) == 0) {
                        if (d0Var.e(fVar)) {
                            i18 = 131072;
                        } else {
                            i18 = 65536;
                        }
                    }
                    if ((i11 & 374491) == 74898) {
                        if (i19 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                        if (i12 != 0) {
                            p.z zVarA1116 = y.a(null, 3);
                            Map map11111111 = o1.f7267a;
                            mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                            if ((11 & 4) != 0) {
                                mVar4 = null;
                            }
                            o0 o0Var11111111 = zVarA1116.f7001a;
                            f0Var2 = o0Var11111111.f6959a;
                            if (f0Var2 == null) {
                                f0Var2 = null;
                            }
                            mVar5 = o0Var11111111.f6960b;
                            if (mVar5 != null) {
                                mVar4 = mVar5;
                            }
                            zVar3 = new p.z(new o0(f0Var2, mVar4));
                        } else {
                            zVar3 = zVar2;
                        }
                        if (i14 != 0) {
                            a0 a0VarB1116 = y.b(null, 3);
                            Map map11111112 = o1.f7267a;
                            mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                            if ((11 & 4) != 0) {
                                mVar2 = null;
                            }
                            o0 o0Var11111112 = a0VarB1116.f6887a;
                            f0Var = o0Var11111112.f6959a;
                            if (f0Var == null) {
                                f0Var = null;
                            }
                            mVar3 = o0Var11111112.f6960b;
                            if (mVar3 != null) {
                                mVar2 = mVar3;
                            }
                            a0Var2 = new a0(new o0(f0Var, mVar2));
                        }
                        if (i16 != 0) {
                            str2 = "AnimatedVisibility";
                        }
                        d0Var.U(882913843);
                        d0Var.U(1157296644);
                        zE = d0Var.e(e0Var);
                        objA = d0Var.A();
                        Object obj1116 = l.f2533s;
                        if (zE) {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        } else {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        c1Var = (c1) objA;
                        c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                        d0Var.U(1157296644);
                        zE2 = d0Var.e(c1Var);
                        objA2 = d0Var.A();
                        if (zE2) {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        } else {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        }
                        d0Var.q(false);
                        e0.b(c1Var, (c) objA2, d0Var);
                        d0Var.q(false);
                        int i21115 = i11 << 3;
                        a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i21115 & 57344) | (i21115 & 896) | 48 | (i21115 & 7168) | (i11 & 458752));
                        a0Var3 = a0Var2;
                        oVar4 = oVar3;
                        str3 = str2;
                        zVar4 = zVar3;
                    } else {
                        if (i19 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                        if (i12 != 0) {
                            p.z zVarA1117 = y.a(null, 3);
                            Map map11111113 = o1.f7267a;
                            mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                            if ((11 & 4) != 0) {
                                mVar4 = null;
                            }
                            o0 o0Var11111113 = zVarA1117.f7001a;
                            f0Var2 = o0Var11111113.f6959a;
                            if (f0Var2 == null) {
                                f0Var2 = null;
                            }
                            mVar5 = o0Var11111113.f6960b;
                            if (mVar5 != null) {
                                mVar4 = mVar5;
                            }
                            zVar3 = new p.z(new o0(f0Var2, mVar4));
                        } else {
                            zVar3 = zVar2;
                        }
                        if (i14 != 0) {
                            a0 a0VarB1117 = y.b(null, 3);
                            Map map11111114 = o1.f7267a;
                            mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                            if ((11 & 4) != 0) {
                                mVar2 = null;
                            }
                            o0 o0Var11111114 = a0VarB1117.f6887a;
                            f0Var = o0Var11111114.f6959a;
                            if (f0Var == null) {
                                f0Var = null;
                            }
                            mVar3 = o0Var11111114.f6960b;
                            if (mVar3 != null) {
                                mVar2 = mVar3;
                            }
                            a0Var2 = new a0(new o0(f0Var, mVar2));
                        }
                        if (i16 != 0) {
                            str2 = "AnimatedVisibility";
                        }
                        d0Var.U(882913843);
                        d0Var.U(1157296644);
                        zE = d0Var.e(e0Var);
                        objA = d0Var.A();
                        Object obj1117 = l.f2533s;
                        if (zE) {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        } else {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        c1Var = (c1) objA;
                        c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                        d0Var.U(1157296644);
                        zE2 = d0Var.e(c1Var);
                        objA2 = d0Var.A();
                        if (zE2) {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        } else {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        }
                        d0Var.q(false);
                        e0.b(c1Var, (c) objA2, d0Var);
                        d0Var.q(false);
                        int i21116 = i11 << 3;
                        a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i21116 & 57344) | (i21116 & 896) | 48 | (i21116 & 7168) | (i11 & 458752));
                        a0Var3 = a0Var2;
                        oVar4 = oVar3;
                        str3 = str2;
                        zVar4 = zVar3;
                    }
                    u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
                }
                i18 = 196608;
                i11 |= i18;
                if ((i11 & 374491) == 74898) {
                    if (i19 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                    if (i12 != 0) {
                        p.z zVarA1118 = y.a(null, 3);
                        Map map11111115 = o1.f7267a;
                        mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                        if ((11 & 4) != 0) {
                            mVar4 = null;
                        }
                        o0 o0Var11111115 = zVarA1118.f7001a;
                        f0Var2 = o0Var11111115.f6959a;
                        if (f0Var2 == null) {
                            f0Var2 = null;
                        }
                        mVar5 = o0Var11111115.f6960b;
                        if (mVar5 != null) {
                            mVar4 = mVar5;
                        }
                        zVar3 = new p.z(new o0(f0Var2, mVar4));
                    } else {
                        zVar3 = zVar2;
                    }
                    if (i14 != 0) {
                        a0 a0VarB1118 = y.b(null, 3);
                        Map map11111116 = o1.f7267a;
                        mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                        if ((11 & 4) != 0) {
                            mVar2 = null;
                        }
                        o0 o0Var11111116 = a0VarB1118.f6887a;
                        f0Var = o0Var11111116.f6959a;
                        if (f0Var == null) {
                            f0Var = null;
                        }
                        mVar3 = o0Var11111116.f6960b;
                        if (mVar3 != null) {
                            mVar2 = mVar3;
                        }
                        a0Var2 = new a0(new o0(f0Var, mVar2));
                    }
                    if (i16 != 0) {
                        str2 = "AnimatedVisibility";
                    }
                    d0Var.U(882913843);
                    d0Var.U(1157296644);
                    zE = d0Var.e(e0Var);
                    objA = d0Var.A();
                    Object obj1118 = l.f2533s;
                    if (zE) {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    } else {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    c1Var = (c1) objA;
                    c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                    d0Var.U(1157296644);
                    zE2 = d0Var.e(c1Var);
                    objA2 = d0Var.A();
                    if (zE2) {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    } else {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    }
                    d0Var.q(false);
                    e0.b(c1Var, (c) objA2, d0Var);
                    d0Var.q(false);
                    int i21117 = i11 << 3;
                    a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i21117 & 57344) | (i21117 & 896) | 48 | (i21117 & 7168) | (i11 & 458752));
                    a0Var3 = a0Var2;
                    oVar4 = oVar3;
                    str3 = str2;
                    zVar4 = zVar3;
                } else {
                    if (i19 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                    if (i12 != 0) {
                        p.z zVarA1119 = y.a(null, 3);
                        Map map11111117 = o1.f7267a;
                        mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                        if ((11 & 4) != 0) {
                            mVar4 = null;
                        }
                        o0 o0Var11111117 = zVarA1119.f7001a;
                        f0Var2 = o0Var11111117.f6959a;
                        if (f0Var2 == null) {
                            f0Var2 = null;
                        }
                        mVar5 = o0Var11111117.f6960b;
                        if (mVar5 != null) {
                            mVar4 = mVar5;
                        }
                        zVar3 = new p.z(new o0(f0Var2, mVar4));
                    } else {
                        zVar3 = zVar2;
                    }
                    if (i14 != 0) {
                        a0 a0VarB1119 = y.b(null, 3);
                        Map map11111118 = o1.f7267a;
                        mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                        if ((11 & 4) != 0) {
                            mVar2 = null;
                        }
                        o0 o0Var11111118 = a0VarB1119.f6887a;
                        f0Var = o0Var11111118.f6959a;
                        if (f0Var == null) {
                            f0Var = null;
                        }
                        mVar3 = o0Var11111118.f6960b;
                        if (mVar3 != null) {
                            mVar2 = mVar3;
                        }
                        a0Var2 = new a0(new o0(f0Var, mVar2));
                    }
                    if (i16 != 0) {
                        str2 = "AnimatedVisibility";
                    }
                    d0Var.U(882913843);
                    d0Var.U(1157296644);
                    zE = d0Var.e(e0Var);
                    objA = d0Var.A();
                    Object obj1119 = l.f2533s;
                    if (zE) {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    } else {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    c1Var = (c1) objA;
                    c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                    d0Var.U(1157296644);
                    zE2 = d0Var.e(c1Var);
                    objA2 = d0Var.A();
                    if (zE2) {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    } else {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    }
                    d0Var.q(false);
                    e0.b(c1Var, (c) objA2, d0Var);
                    d0Var.q(false);
                    int i21118 = i11 << 3;
                    a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i21118 & 57344) | (i21118 & 896) | 48 | (i21118 & 7168) | (i11 & 458752));
                    a0Var3 = a0Var2;
                    oVar4 = oVar3;
                    str3 = str2;
                    zVar4 = zVar3;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
            }
            i11 |= 3072;
            a0Var2 = a0Var;
            i16 = i10 & 16;
            if (i16 != 0) {
                if ((i9 & 57344) == 0) {
                    str2 = str;
                    if (d0Var.e(str2)) {
                        i17 = 16384;
                    } else {
                        i17 = 8192;
                    }
                    i11 |= i17;
                }
                if ((i10 & 32) != 0) {
                    if ((i9 & 458752) == 0) {
                        if (d0Var.e(fVar)) {
                            i18 = 131072;
                        } else {
                            i18 = 65536;
                        }
                    }
                    if ((i11 & 374491) == 74898) {
                        if (i19 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                        if (i12 != 0) {
                            p.z zVarA11110 = y.a(null, 3);
                            Map map11111119 = o1.f7267a;
                            mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                            if ((11 & 4) != 0) {
                                mVar4 = null;
                            }
                            o0 o0Var11111119 = zVarA11110.f7001a;
                            f0Var2 = o0Var11111119.f6959a;
                            if (f0Var2 == null) {
                                f0Var2 = null;
                            }
                            mVar5 = o0Var11111119.f6960b;
                            if (mVar5 != null) {
                                mVar4 = mVar5;
                            }
                            zVar3 = new p.z(new o0(f0Var2, mVar4));
                        } else {
                            zVar3 = zVar2;
                        }
                        if (i14 != 0) {
                            a0 a0VarB11110 = y.b(null, 3);
                            Map map111111110 = o1.f7267a;
                            mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                            if ((11 & 4) != 0) {
                                mVar2 = null;
                            }
                            o0 o0Var111111110 = a0VarB11110.f6887a;
                            f0Var = o0Var111111110.f6959a;
                            if (f0Var == null) {
                                f0Var = null;
                            }
                            mVar3 = o0Var111111110.f6960b;
                            if (mVar3 != null) {
                                mVar2 = mVar3;
                            }
                            a0Var2 = new a0(new o0(f0Var, mVar2));
                        }
                        if (i16 != 0) {
                            str2 = "AnimatedVisibility";
                        }
                        d0Var.U(882913843);
                        d0Var.U(1157296644);
                        zE = d0Var.e(e0Var);
                        objA = d0Var.A();
                        Object obj11110 = l.f2533s;
                        if (zE) {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        } else {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        c1Var = (c1) objA;
                        c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                        d0Var.U(1157296644);
                        zE2 = d0Var.e(c1Var);
                        objA2 = d0Var.A();
                        if (zE2) {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        } else {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        }
                        d0Var.q(false);
                        e0.b(c1Var, (c) objA2, d0Var);
                        d0Var.q(false);
                        int i21119 = i11 << 3;
                        a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i21119 & 57344) | (i21119 & 896) | 48 | (i21119 & 7168) | (i11 & 458752));
                        a0Var3 = a0Var2;
                        oVar4 = oVar3;
                        str3 = str2;
                        zVar4 = zVar3;
                    } else {
                        if (i19 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                        if (i12 != 0) {
                            p.z zVarA11111 = y.a(null, 3);
                            Map map111111111 = o1.f7267a;
                            mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                            if ((11 & 4) != 0) {
                                mVar4 = null;
                            }
                            o0 o0Var111111111 = zVarA11111.f7001a;
                            f0Var2 = o0Var111111111.f6959a;
                            if (f0Var2 == null) {
                                f0Var2 = null;
                            }
                            mVar5 = o0Var111111111.f6960b;
                            if (mVar5 != null) {
                                mVar4 = mVar5;
                            }
                            zVar3 = new p.z(new o0(f0Var2, mVar4));
                        } else {
                            zVar3 = zVar2;
                        }
                        if (i14 != 0) {
                            a0 a0VarB11111 = y.b(null, 3);
                            Map map111111112 = o1.f7267a;
                            mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                            if ((11 & 4) != 0) {
                                mVar2 = null;
                            }
                            o0 o0Var111111112 = a0VarB11111.f6887a;
                            f0Var = o0Var111111112.f6959a;
                            if (f0Var == null) {
                                f0Var = null;
                            }
                            mVar3 = o0Var111111112.f6960b;
                            if (mVar3 != null) {
                                mVar2 = mVar3;
                            }
                            a0Var2 = new a0(new o0(f0Var, mVar2));
                        }
                        if (i16 != 0) {
                            str2 = "AnimatedVisibility";
                        }
                        d0Var.U(882913843);
                        d0Var.U(1157296644);
                        zE = d0Var.e(e0Var);
                        objA = d0Var.A();
                        Object obj11111 = l.f2533s;
                        if (zE) {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        } else {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        c1Var = (c1) objA;
                        c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                        d0Var.U(1157296644);
                        zE2 = d0Var.e(c1Var);
                        objA2 = d0Var.A();
                        if (zE2) {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        } else {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        }
                        d0Var.q(false);
                        e0.b(c1Var, (c) objA2, d0Var);
                        d0Var.q(false);
                        int i211110 = i11 << 3;
                        a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i211110 & 57344) | (i211110 & 896) | 48 | (i211110 & 7168) | (i11 & 458752));
                        a0Var3 = a0Var2;
                        oVar4 = oVar3;
                        str3 = str2;
                        zVar4 = zVar3;
                    }
                    u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
                }
                i18 = 196608;
                i11 |= i18;
                if ((i11 & 374491) == 74898) {
                    if (i19 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                    if (i12 != 0) {
                        p.z zVarA11112 = y.a(null, 3);
                        Map map111111113 = o1.f7267a;
                        mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                        if ((11 & 4) != 0) {
                            mVar4 = null;
                        }
                        o0 o0Var111111113 = zVarA11112.f7001a;
                        f0Var2 = o0Var111111113.f6959a;
                        if (f0Var2 == null) {
                            f0Var2 = null;
                        }
                        mVar5 = o0Var111111113.f6960b;
                        if (mVar5 != null) {
                            mVar4 = mVar5;
                        }
                        zVar3 = new p.z(new o0(f0Var2, mVar4));
                    } else {
                        zVar3 = zVar2;
                    }
                    if (i14 != 0) {
                        a0 a0VarB11112 = y.b(null, 3);
                        Map map111111114 = o1.f7267a;
                        mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                        if ((11 & 4) != 0) {
                            mVar2 = null;
                        }
                        o0 o0Var111111114 = a0VarB11112.f6887a;
                        f0Var = o0Var111111114.f6959a;
                        if (f0Var == null) {
                            f0Var = null;
                        }
                        mVar3 = o0Var111111114.f6960b;
                        if (mVar3 != null) {
                            mVar2 = mVar3;
                        }
                        a0Var2 = new a0(new o0(f0Var, mVar2));
                    }
                    if (i16 != 0) {
                        str2 = "AnimatedVisibility";
                    }
                    d0Var.U(882913843);
                    d0Var.U(1157296644);
                    zE = d0Var.e(e0Var);
                    objA = d0Var.A();
                    Object obj11112 = l.f2533s;
                    if (zE) {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    } else {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    c1Var = (c1) objA;
                    c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                    d0Var.U(1157296644);
                    zE2 = d0Var.e(c1Var);
                    objA2 = d0Var.A();
                    if (zE2) {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    } else {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    }
                    d0Var.q(false);
                    e0.b(c1Var, (c) objA2, d0Var);
                    d0Var.q(false);
                    int i211111 = i11 << 3;
                    a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i211111 & 57344) | (i211111 & 896) | 48 | (i211111 & 7168) | (i11 & 458752));
                    a0Var3 = a0Var2;
                    oVar4 = oVar3;
                    str3 = str2;
                    zVar4 = zVar3;
                } else {
                    if (i19 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                    if (i12 != 0) {
                        p.z zVarA11113 = y.a(null, 3);
                        Map map111111115 = o1.f7267a;
                        mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                        if ((11 & 4) != 0) {
                            mVar4 = null;
                        }
                        o0 o0Var111111115 = zVarA11113.f7001a;
                        f0Var2 = o0Var111111115.f6959a;
                        if (f0Var2 == null) {
                            f0Var2 = null;
                        }
                        mVar5 = o0Var111111115.f6960b;
                        if (mVar5 != null) {
                            mVar4 = mVar5;
                        }
                        zVar3 = new p.z(new o0(f0Var2, mVar4));
                    } else {
                        zVar3 = zVar2;
                    }
                    if (i14 != 0) {
                        a0 a0VarB11113 = y.b(null, 3);
                        Map map111111116 = o1.f7267a;
                        mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                        if ((11 & 4) != 0) {
                            mVar2 = null;
                        }
                        o0 o0Var111111116 = a0VarB11113.f6887a;
                        f0Var = o0Var111111116.f6959a;
                        if (f0Var == null) {
                            f0Var = null;
                        }
                        mVar3 = o0Var111111116.f6960b;
                        if (mVar3 != null) {
                            mVar2 = mVar3;
                        }
                        a0Var2 = new a0(new o0(f0Var, mVar2));
                    }
                    if (i16 != 0) {
                        str2 = "AnimatedVisibility";
                    }
                    d0Var.U(882913843);
                    d0Var.U(1157296644);
                    zE = d0Var.e(e0Var);
                    objA = d0Var.A();
                    Object obj11113 = l.f2533s;
                    if (zE) {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    } else {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    c1Var = (c1) objA;
                    c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                    d0Var.U(1157296644);
                    zE2 = d0Var.e(c1Var);
                    objA2 = d0Var.A();
                    if (zE2) {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    } else {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    }
                    d0Var.q(false);
                    e0.b(c1Var, (c) objA2, d0Var);
                    d0Var.q(false);
                    int i211112 = i11 << 3;
                    a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i211112 & 57344) | (i211112 & 896) | 48 | (i211112 & 7168) | (i11 & 458752));
                    a0Var3 = a0Var2;
                    oVar4 = oVar3;
                    str3 = str2;
                    zVar4 = zVar3;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
            }
            i11 |= 24576;
            str2 = str;
            if ((i10 & 32) != 0) {
                if ((i9 & 458752) == 0) {
                    if (d0Var.e(fVar)) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                }
                if ((i11 & 374491) == 74898) {
                    if (i19 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                    if (i12 != 0) {
                        p.z zVarA11114 = y.a(null, 3);
                        Map map111111117 = o1.f7267a;
                        mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                        if ((11 & 4) != 0) {
                            mVar4 = null;
                        }
                        o0 o0Var111111117 = zVarA11114.f7001a;
                        f0Var2 = o0Var111111117.f6959a;
                        if (f0Var2 == null) {
                            f0Var2 = null;
                        }
                        mVar5 = o0Var111111117.f6960b;
                        if (mVar5 != null) {
                            mVar4 = mVar5;
                        }
                        zVar3 = new p.z(new o0(f0Var2, mVar4));
                    } else {
                        zVar3 = zVar2;
                    }
                    if (i14 != 0) {
                        a0 a0VarB11114 = y.b(null, 3);
                        Map map111111118 = o1.f7267a;
                        mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                        if ((11 & 4) != 0) {
                            mVar2 = null;
                        }
                        o0 o0Var111111118 = a0VarB11114.f6887a;
                        f0Var = o0Var111111118.f6959a;
                        if (f0Var == null) {
                            f0Var = null;
                        }
                        mVar3 = o0Var111111118.f6960b;
                        if (mVar3 != null) {
                            mVar2 = mVar3;
                        }
                        a0Var2 = new a0(new o0(f0Var, mVar2));
                    }
                    if (i16 != 0) {
                        str2 = "AnimatedVisibility";
                    }
                    d0Var.U(882913843);
                    d0Var.U(1157296644);
                    zE = d0Var.e(e0Var);
                    objA = d0Var.A();
                    Object obj11114 = l.f2533s;
                    if (zE) {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    } else {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    c1Var = (c1) objA;
                    c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                    d0Var.U(1157296644);
                    zE2 = d0Var.e(c1Var);
                    objA2 = d0Var.A();
                    if (zE2) {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    } else {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    }
                    d0Var.q(false);
                    e0.b(c1Var, (c) objA2, d0Var);
                    d0Var.q(false);
                    int i211113 = i11 << 3;
                    a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i211113 & 57344) | (i211113 & 896) | 48 | (i211113 & 7168) | (i11 & 458752));
                    a0Var3 = a0Var2;
                    oVar4 = oVar3;
                    str3 = str2;
                    zVar4 = zVar3;
                } else {
                    if (i19 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                    if (i12 != 0) {
                        p.z zVarA11115 = y.a(null, 3);
                        Map map111111119 = o1.f7267a;
                        mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                        if ((11 & 4) != 0) {
                            mVar4 = null;
                        }
                        o0 o0Var111111119 = zVarA11115.f7001a;
                        f0Var2 = o0Var111111119.f6959a;
                        if (f0Var2 == null) {
                            f0Var2 = null;
                        }
                        mVar5 = o0Var111111119.f6960b;
                        if (mVar5 != null) {
                            mVar4 = mVar5;
                        }
                        zVar3 = new p.z(new o0(f0Var2, mVar4));
                    } else {
                        zVar3 = zVar2;
                    }
                    if (i14 != 0) {
                        a0 a0VarB11115 = y.b(null, 3);
                        Map map1111111110 = o1.f7267a;
                        mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                        if ((11 & 4) != 0) {
                            mVar2 = null;
                        }
                        o0 o0Var1111111110 = a0VarB11115.f6887a;
                        f0Var = o0Var1111111110.f6959a;
                        if (f0Var == null) {
                            f0Var = null;
                        }
                        mVar3 = o0Var1111111110.f6960b;
                        if (mVar3 != null) {
                            mVar2 = mVar3;
                        }
                        a0Var2 = new a0(new o0(f0Var, mVar2));
                    }
                    if (i16 != 0) {
                        str2 = "AnimatedVisibility";
                    }
                    d0Var.U(882913843);
                    d0Var.U(1157296644);
                    zE = d0Var.e(e0Var);
                    objA = d0Var.A();
                    Object obj11115 = l.f2533s;
                    if (zE) {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    } else {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    c1Var = (c1) objA;
                    c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                    d0Var.U(1157296644);
                    zE2 = d0Var.e(c1Var);
                    objA2 = d0Var.A();
                    if (zE2) {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    } else {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    }
                    d0Var.q(false);
                    e0.b(c1Var, (c) objA2, d0Var);
                    d0Var.q(false);
                    int i211114 = i11 << 3;
                    a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i211114 & 57344) | (i211114 & 896) | 48 | (i211114 & 7168) | (i11 & 458752));
                    a0Var3 = a0Var2;
                    oVar4 = oVar3;
                    str3 = str2;
                    zVar4 = zVar3;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
            }
            i18 = 196608;
            i11 |= i18;
            if ((i11 & 374491) == 74898) {
                if (i19 != 0) {
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                if (i12 != 0) {
                    p.z zVarA11116 = y.a(null, 3);
                    Map map1111111111 = o1.f7267a;
                    mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                    if ((11 & 4) != 0) {
                        mVar4 = null;
                    }
                    o0 o0Var1111111111 = zVarA11116.f7001a;
                    f0Var2 = o0Var1111111111.f6959a;
                    if (f0Var2 == null) {
                        f0Var2 = null;
                    }
                    mVar5 = o0Var1111111111.f6960b;
                    if (mVar5 != null) {
                        mVar4 = mVar5;
                    }
                    zVar3 = new p.z(new o0(f0Var2, mVar4));
                } else {
                    zVar3 = zVar2;
                }
                if (i14 != 0) {
                    a0 a0VarB11116 = y.b(null, 3);
                    Map map1111111112 = o1.f7267a;
                    mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                    if ((11 & 4) != 0) {
                        mVar2 = null;
                    }
                    o0 o0Var1111111112 = a0VarB11116.f6887a;
                    f0Var = o0Var1111111112.f6959a;
                    if (f0Var == null) {
                        f0Var = null;
                    }
                    mVar3 = o0Var1111111112.f6960b;
                    if (mVar3 != null) {
                        mVar2 = mVar3;
                    }
                    a0Var2 = new a0(new o0(f0Var, mVar2));
                }
                if (i16 != 0) {
                    str2 = "AnimatedVisibility";
                }
                d0Var.U(882913843);
                d0Var.U(1157296644);
                zE = d0Var.e(e0Var);
                objA = d0Var.A();
                Object obj11116 = l.f2533s;
                if (zE) {
                    objA = new c1(e0Var, str2);
                    d0Var.e0(objA);
                } else {
                    objA = new c1(e0Var, str2);
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                c1Var = (c1) objA;
                c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                d0Var.U(1157296644);
                zE2 = d0Var.e(c1Var);
                objA2 = d0Var.A();
                if (zE2) {
                    objA2 = new p.p(c1Var, 2);
                    d0Var.e0(objA2);
                } else {
                    objA2 = new p.p(c1Var, 2);
                    d0Var.e0(objA2);
                }
                d0Var.q(false);
                e0.b(c1Var, (c) objA2, d0Var);
                d0Var.q(false);
                int i211115 = i11 << 3;
                a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i211115 & 57344) | (i211115 & 896) | 48 | (i211115 & 7168) | (i11 & 458752));
                a0Var3 = a0Var2;
                oVar4 = oVar3;
                str3 = str2;
                zVar4 = zVar3;
            } else {
                if (i19 != 0) {
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                if (i12 != 0) {
                    p.z zVarA11117 = y.a(null, 3);
                    Map map1111111113 = o1.f7267a;
                    mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                    if ((11 & 4) != 0) {
                        mVar4 = null;
                    }
                    o0 o0Var1111111113 = zVarA11117.f7001a;
                    f0Var2 = o0Var1111111113.f6959a;
                    if (f0Var2 == null) {
                        f0Var2 = null;
                    }
                    mVar5 = o0Var1111111113.f6960b;
                    if (mVar5 != null) {
                        mVar4 = mVar5;
                    }
                    zVar3 = new p.z(new o0(f0Var2, mVar4));
                } else {
                    zVar3 = zVar2;
                }
                if (i14 != 0) {
                    a0 a0VarB11117 = y.b(null, 3);
                    Map map1111111114 = o1.f7267a;
                    mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                    if ((11 & 4) != 0) {
                        mVar2 = null;
                    }
                    o0 o0Var1111111114 = a0VarB11117.f6887a;
                    f0Var = o0Var1111111114.f6959a;
                    if (f0Var == null) {
                        f0Var = null;
                    }
                    mVar3 = o0Var1111111114.f6960b;
                    if (mVar3 != null) {
                        mVar2 = mVar3;
                    }
                    a0Var2 = new a0(new o0(f0Var, mVar2));
                }
                if (i16 != 0) {
                    str2 = "AnimatedVisibility";
                }
                d0Var.U(882913843);
                d0Var.U(1157296644);
                zE = d0Var.e(e0Var);
                objA = d0Var.A();
                Object obj11117 = l.f2533s;
                if (zE) {
                    objA = new c1(e0Var, str2);
                    d0Var.e0(objA);
                } else {
                    objA = new c1(e0Var, str2);
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                c1Var = (c1) objA;
                c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                d0Var.U(1157296644);
                zE2 = d0Var.e(c1Var);
                objA2 = d0Var.A();
                if (zE2) {
                    objA2 = new p.p(c1Var, 2);
                    d0Var.e0(objA2);
                } else {
                    objA2 = new p.p(c1Var, 2);
                    d0Var.e0(objA2);
                }
                d0Var.q(false);
                e0.b(c1Var, (c) objA2, d0Var);
                d0Var.q(false);
                int i211116 = i11 << 3;
                a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i211116 & 57344) | (i211116 & 896) | 48 | (i211116 & 7168) | (i11 & 458752));
                a0Var3 = a0Var2;
                oVar4 = oVar3;
                str3 = str2;
                zVar4 = zVar3;
            }
            u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
        }
        i11 |= 384;
        zVar2 = zVar;
        i14 = i10 & 8;
        if (i14 != 0) {
            if ((i9 & 7168) == 0) {
                a0Var2 = a0Var;
                if (d0Var.e(a0Var2)) {
                    i15 = 2048;
                } else {
                    i15 = 1024;
                }
                i11 |= i15;
            }
            i16 = i10 & 16;
            if (i16 != 0) {
                if ((i9 & 57344) == 0) {
                    str2 = str;
                    if (d0Var.e(str2)) {
                        i17 = 16384;
                    } else {
                        i17 = 8192;
                    }
                    i11 |= i17;
                }
                if ((i10 & 32) != 0) {
                    if ((i9 & 458752) == 0) {
                        if (d0Var.e(fVar)) {
                            i18 = 131072;
                        } else {
                            i18 = 65536;
                        }
                    }
                    if ((i11 & 374491) == 74898) {
                        if (i19 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                        if (i12 != 0) {
                            p.z zVarA11118 = y.a(null, 3);
                            Map map1111111115 = o1.f7267a;
                            mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                            if ((11 & 4) != 0) {
                                mVar4 = null;
                            }
                            o0 o0Var1111111115 = zVarA11118.f7001a;
                            f0Var2 = o0Var1111111115.f6959a;
                            if (f0Var2 == null) {
                                f0Var2 = null;
                            }
                            mVar5 = o0Var1111111115.f6960b;
                            if (mVar5 != null) {
                                mVar4 = mVar5;
                            }
                            zVar3 = new p.z(new o0(f0Var2, mVar4));
                        } else {
                            zVar3 = zVar2;
                        }
                        if (i14 != 0) {
                            a0 a0VarB11118 = y.b(null, 3);
                            Map map1111111116 = o1.f7267a;
                            mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                            if ((11 & 4) != 0) {
                                mVar2 = null;
                            }
                            o0 o0Var1111111116 = a0VarB11118.f6887a;
                            f0Var = o0Var1111111116.f6959a;
                            if (f0Var == null) {
                                f0Var = null;
                            }
                            mVar3 = o0Var1111111116.f6960b;
                            if (mVar3 != null) {
                                mVar2 = mVar3;
                            }
                            a0Var2 = new a0(new o0(f0Var, mVar2));
                        }
                        if (i16 != 0) {
                            str2 = "AnimatedVisibility";
                        }
                        d0Var.U(882913843);
                        d0Var.U(1157296644);
                        zE = d0Var.e(e0Var);
                        objA = d0Var.A();
                        Object obj11118 = l.f2533s;
                        if (zE) {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        } else {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        c1Var = (c1) objA;
                        c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                        d0Var.U(1157296644);
                        zE2 = d0Var.e(c1Var);
                        objA2 = d0Var.A();
                        if (zE2) {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        } else {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        }
                        d0Var.q(false);
                        e0.b(c1Var, (c) objA2, d0Var);
                        d0Var.q(false);
                        int i211117 = i11 << 3;
                        a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i211117 & 57344) | (i211117 & 896) | 48 | (i211117 & 7168) | (i11 & 458752));
                        a0Var3 = a0Var2;
                        oVar4 = oVar3;
                        str3 = str2;
                        zVar4 = zVar3;
                    } else {
                        if (i19 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                        if (i12 != 0) {
                            p.z zVarA11119 = y.a(null, 3);
                            Map map1111111117 = o1.f7267a;
                            mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                            if ((11 & 4) != 0) {
                                mVar4 = null;
                            }
                            o0 o0Var1111111117 = zVarA11119.f7001a;
                            f0Var2 = o0Var1111111117.f6959a;
                            if (f0Var2 == null) {
                                f0Var2 = null;
                            }
                            mVar5 = o0Var1111111117.f6960b;
                            if (mVar5 != null) {
                                mVar4 = mVar5;
                            }
                            zVar3 = new p.z(new o0(f0Var2, mVar4));
                        } else {
                            zVar3 = zVar2;
                        }
                        if (i14 != 0) {
                            a0 a0VarB11119 = y.b(null, 3);
                            Map map1111111118 = o1.f7267a;
                            mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                            if ((11 & 4) != 0) {
                                mVar2 = null;
                            }
                            o0 o0Var1111111118 = a0VarB11119.f6887a;
                            f0Var = o0Var1111111118.f6959a;
                            if (f0Var == null) {
                                f0Var = null;
                            }
                            mVar3 = o0Var1111111118.f6960b;
                            if (mVar3 != null) {
                                mVar2 = mVar3;
                            }
                            a0Var2 = new a0(new o0(f0Var, mVar2));
                        }
                        if (i16 != 0) {
                            str2 = "AnimatedVisibility";
                        }
                        d0Var.U(882913843);
                        d0Var.U(1157296644);
                        zE = d0Var.e(e0Var);
                        objA = d0Var.A();
                        Object obj11119 = l.f2533s;
                        if (zE) {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        } else {
                            objA = new c1(e0Var, str2);
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        c1Var = (c1) objA;
                        c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                        d0Var.U(1157296644);
                        zE2 = d0Var.e(c1Var);
                        objA2 = d0Var.A();
                        if (zE2) {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        } else {
                            objA2 = new p.p(c1Var, 2);
                            d0Var.e0(objA2);
                        }
                        d0Var.q(false);
                        e0.b(c1Var, (c) objA2, d0Var);
                        d0Var.q(false);
                        int i211118 = i11 << 3;
                        a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i211118 & 57344) | (i211118 & 896) | 48 | (i211118 & 7168) | (i11 & 458752));
                        a0Var3 = a0Var2;
                        oVar4 = oVar3;
                        str3 = str2;
                        zVar4 = zVar3;
                    }
                    u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
                }
                i18 = 196608;
                i11 |= i18;
                if ((i11 & 374491) == 74898) {
                    if (i19 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                    if (i12 != 0) {
                        p.z zVarA111110 = y.a(null, 3);
                        Map map1111111119 = o1.f7267a;
                        mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                        if ((11 & 4) != 0) {
                            mVar4 = null;
                        }
                        o0 o0Var1111111119 = zVarA111110.f7001a;
                        f0Var2 = o0Var1111111119.f6959a;
                        if (f0Var2 == null) {
                            f0Var2 = null;
                        }
                        mVar5 = o0Var1111111119.f6960b;
                        if (mVar5 != null) {
                            mVar4 = mVar5;
                        }
                        zVar3 = new p.z(new o0(f0Var2, mVar4));
                    } else {
                        zVar3 = zVar2;
                    }
                    if (i14 != 0) {
                        a0 a0VarB111110 = y.b(null, 3);
                        Map map11111111110 = o1.f7267a;
                        mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                        if ((11 & 4) != 0) {
                            mVar2 = null;
                        }
                        o0 o0Var11111111110 = a0VarB111110.f6887a;
                        f0Var = o0Var11111111110.f6959a;
                        if (f0Var == null) {
                            f0Var = null;
                        }
                        mVar3 = o0Var11111111110.f6960b;
                        if (mVar3 != null) {
                            mVar2 = mVar3;
                        }
                        a0Var2 = new a0(new o0(f0Var, mVar2));
                    }
                    if (i16 != 0) {
                        str2 = "AnimatedVisibility";
                    }
                    d0Var.U(882913843);
                    d0Var.U(1157296644);
                    zE = d0Var.e(e0Var);
                    objA = d0Var.A();
                    Object obj111110 = l.f2533s;
                    if (zE) {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    } else {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    c1Var = (c1) objA;
                    c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                    d0Var.U(1157296644);
                    zE2 = d0Var.e(c1Var);
                    objA2 = d0Var.A();
                    if (zE2) {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    } else {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    }
                    d0Var.q(false);
                    e0.b(c1Var, (c) objA2, d0Var);
                    d0Var.q(false);
                    int i211119 = i11 << 3;
                    a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i211119 & 57344) | (i211119 & 896) | 48 | (i211119 & 7168) | (i11 & 458752));
                    a0Var3 = a0Var2;
                    oVar4 = oVar3;
                    str3 = str2;
                    zVar4 = zVar3;
                } else {
                    if (i19 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                    if (i12 != 0) {
                        p.z zVarA111111 = y.a(null, 3);
                        Map map11111111111 = o1.f7267a;
                        mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                        if ((11 & 4) != 0) {
                            mVar4 = null;
                        }
                        o0 o0Var11111111111 = zVarA111111.f7001a;
                        f0Var2 = o0Var11111111111.f6959a;
                        if (f0Var2 == null) {
                            f0Var2 = null;
                        }
                        mVar5 = o0Var11111111111.f6960b;
                        if (mVar5 != null) {
                            mVar4 = mVar5;
                        }
                        zVar3 = new p.z(new o0(f0Var2, mVar4));
                    } else {
                        zVar3 = zVar2;
                    }
                    if (i14 != 0) {
                        a0 a0VarB111111 = y.b(null, 3);
                        Map map11111111112 = o1.f7267a;
                        mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                        if ((11 & 4) != 0) {
                            mVar2 = null;
                        }
                        o0 o0Var11111111112 = a0VarB111111.f6887a;
                        f0Var = o0Var11111111112.f6959a;
                        if (f0Var == null) {
                            f0Var = null;
                        }
                        mVar3 = o0Var11111111112.f6960b;
                        if (mVar3 != null) {
                            mVar2 = mVar3;
                        }
                        a0Var2 = new a0(new o0(f0Var, mVar2));
                    }
                    if (i16 != 0) {
                        str2 = "AnimatedVisibility";
                    }
                    d0Var.U(882913843);
                    d0Var.U(1157296644);
                    zE = d0Var.e(e0Var);
                    objA = d0Var.A();
                    Object obj111111 = l.f2533s;
                    if (zE) {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    } else {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    c1Var = (c1) objA;
                    c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                    d0Var.U(1157296644);
                    zE2 = d0Var.e(c1Var);
                    objA2 = d0Var.A();
                    if (zE2) {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    } else {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    }
                    d0Var.q(false);
                    e0.b(c1Var, (c) objA2, d0Var);
                    d0Var.q(false);
                    int i2111110 = i11 << 3;
                    a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i2111110 & 57344) | (i2111110 & 896) | 48 | (i2111110 & 7168) | (i11 & 458752));
                    a0Var3 = a0Var2;
                    oVar4 = oVar3;
                    str3 = str2;
                    zVar4 = zVar3;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
            }
            i11 |= 24576;
            str2 = str;
            if ((i10 & 32) != 0) {
                if ((i9 & 458752) == 0) {
                    if (d0Var.e(fVar)) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                }
                if ((i11 & 374491) == 74898) {
                    if (i19 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                    if (i12 != 0) {
                        p.z zVarA111112 = y.a(null, 3);
                        Map map11111111113 = o1.f7267a;
                        mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                        if ((11 & 4) != 0) {
                            mVar4 = null;
                        }
                        o0 o0Var11111111113 = zVarA111112.f7001a;
                        f0Var2 = o0Var11111111113.f6959a;
                        if (f0Var2 == null) {
                            f0Var2 = null;
                        }
                        mVar5 = o0Var11111111113.f6960b;
                        if (mVar5 != null) {
                            mVar4 = mVar5;
                        }
                        zVar3 = new p.z(new o0(f0Var2, mVar4));
                    } else {
                        zVar3 = zVar2;
                    }
                    if (i14 != 0) {
                        a0 a0VarB111112 = y.b(null, 3);
                        Map map11111111114 = o1.f7267a;
                        mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                        if ((11 & 4) != 0) {
                            mVar2 = null;
                        }
                        o0 o0Var11111111114 = a0VarB111112.f6887a;
                        f0Var = o0Var11111111114.f6959a;
                        if (f0Var == null) {
                            f0Var = null;
                        }
                        mVar3 = o0Var11111111114.f6960b;
                        if (mVar3 != null) {
                            mVar2 = mVar3;
                        }
                        a0Var2 = new a0(new o0(f0Var, mVar2));
                    }
                    if (i16 != 0) {
                        str2 = "AnimatedVisibility";
                    }
                    d0Var.U(882913843);
                    d0Var.U(1157296644);
                    zE = d0Var.e(e0Var);
                    objA = d0Var.A();
                    Object obj111112 = l.f2533s;
                    if (zE) {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    } else {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    c1Var = (c1) objA;
                    c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                    d0Var.U(1157296644);
                    zE2 = d0Var.e(c1Var);
                    objA2 = d0Var.A();
                    if (zE2) {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    } else {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    }
                    d0Var.q(false);
                    e0.b(c1Var, (c) objA2, d0Var);
                    d0Var.q(false);
                    int i2111111 = i11 << 3;
                    a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i2111111 & 57344) | (i2111111 & 896) | 48 | (i2111111 & 7168) | (i11 & 458752));
                    a0Var3 = a0Var2;
                    oVar4 = oVar3;
                    str3 = str2;
                    zVar4 = zVar3;
                } else {
                    if (i19 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                    if (i12 != 0) {
                        p.z zVarA111113 = y.a(null, 3);
                        Map map11111111115 = o1.f7267a;
                        mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                        if ((11 & 4) != 0) {
                            mVar4 = null;
                        }
                        o0 o0Var11111111115 = zVarA111113.f7001a;
                        f0Var2 = o0Var11111111115.f6959a;
                        if (f0Var2 == null) {
                            f0Var2 = null;
                        }
                        mVar5 = o0Var11111111115.f6960b;
                        if (mVar5 != null) {
                            mVar4 = mVar5;
                        }
                        zVar3 = new p.z(new o0(f0Var2, mVar4));
                    } else {
                        zVar3 = zVar2;
                    }
                    if (i14 != 0) {
                        a0 a0VarB111113 = y.b(null, 3);
                        Map map11111111116 = o1.f7267a;
                        mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                        if ((11 & 4) != 0) {
                            mVar2 = null;
                        }
                        o0 o0Var11111111116 = a0VarB111113.f6887a;
                        f0Var = o0Var11111111116.f6959a;
                        if (f0Var == null) {
                            f0Var = null;
                        }
                        mVar3 = o0Var11111111116.f6960b;
                        if (mVar3 != null) {
                            mVar2 = mVar3;
                        }
                        a0Var2 = new a0(new o0(f0Var, mVar2));
                    }
                    if (i16 != 0) {
                        str2 = "AnimatedVisibility";
                    }
                    d0Var.U(882913843);
                    d0Var.U(1157296644);
                    zE = d0Var.e(e0Var);
                    objA = d0Var.A();
                    Object obj111113 = l.f2533s;
                    if (zE) {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    } else {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    c1Var = (c1) objA;
                    c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                    d0Var.U(1157296644);
                    zE2 = d0Var.e(c1Var);
                    objA2 = d0Var.A();
                    if (zE2) {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    } else {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    }
                    d0Var.q(false);
                    e0.b(c1Var, (c) objA2, d0Var);
                    d0Var.q(false);
                    int i2111112 = i11 << 3;
                    a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i2111112 & 57344) | (i2111112 & 896) | 48 | (i2111112 & 7168) | (i11 & 458752));
                    a0Var3 = a0Var2;
                    oVar4 = oVar3;
                    str3 = str2;
                    zVar4 = zVar3;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
            }
            i18 = 196608;
            i11 |= i18;
            if ((i11 & 374491) == 74898) {
                if (i19 != 0) {
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                if (i12 != 0) {
                    p.z zVarA111114 = y.a(null, 3);
                    Map map11111111117 = o1.f7267a;
                    mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                    if ((11 & 4) != 0) {
                        mVar4 = null;
                    }
                    o0 o0Var11111111117 = zVarA111114.f7001a;
                    f0Var2 = o0Var11111111117.f6959a;
                    if (f0Var2 == null) {
                        f0Var2 = null;
                    }
                    mVar5 = o0Var11111111117.f6960b;
                    if (mVar5 != null) {
                        mVar4 = mVar5;
                    }
                    zVar3 = new p.z(new o0(f0Var2, mVar4));
                } else {
                    zVar3 = zVar2;
                }
                if (i14 != 0) {
                    a0 a0VarB111114 = y.b(null, 3);
                    Map map11111111118 = o1.f7267a;
                    mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                    if ((11 & 4) != 0) {
                        mVar2 = null;
                    }
                    o0 o0Var11111111118 = a0VarB111114.f6887a;
                    f0Var = o0Var11111111118.f6959a;
                    if (f0Var == null) {
                        f0Var = null;
                    }
                    mVar3 = o0Var11111111118.f6960b;
                    if (mVar3 != null) {
                        mVar2 = mVar3;
                    }
                    a0Var2 = new a0(new o0(f0Var, mVar2));
                }
                if (i16 != 0) {
                    str2 = "AnimatedVisibility";
                }
                d0Var.U(882913843);
                d0Var.U(1157296644);
                zE = d0Var.e(e0Var);
                objA = d0Var.A();
                Object obj111114 = l.f2533s;
                if (zE) {
                    objA = new c1(e0Var, str2);
                    d0Var.e0(objA);
                } else {
                    objA = new c1(e0Var, str2);
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                c1Var = (c1) objA;
                c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                d0Var.U(1157296644);
                zE2 = d0Var.e(c1Var);
                objA2 = d0Var.A();
                if (zE2) {
                    objA2 = new p.p(c1Var, 2);
                    d0Var.e0(objA2);
                } else {
                    objA2 = new p.p(c1Var, 2);
                    d0Var.e0(objA2);
                }
                d0Var.q(false);
                e0.b(c1Var, (c) objA2, d0Var);
                d0Var.q(false);
                int i2111113 = i11 << 3;
                a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i2111113 & 57344) | (i2111113 & 896) | 48 | (i2111113 & 7168) | (i11 & 458752));
                a0Var3 = a0Var2;
                oVar4 = oVar3;
                str3 = str2;
                zVar4 = zVar3;
            } else {
                if (i19 != 0) {
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                if (i12 != 0) {
                    p.z zVarA111115 = y.a(null, 3);
                    Map map11111111119 = o1.f7267a;
                    mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                    if ((11 & 4) != 0) {
                        mVar4 = null;
                    }
                    o0 o0Var11111111119 = zVarA111115.f7001a;
                    f0Var2 = o0Var11111111119.f6959a;
                    if (f0Var2 == null) {
                        f0Var2 = null;
                    }
                    mVar5 = o0Var11111111119.f6960b;
                    if (mVar5 != null) {
                        mVar4 = mVar5;
                    }
                    zVar3 = new p.z(new o0(f0Var2, mVar4));
                } else {
                    zVar3 = zVar2;
                }
                if (i14 != 0) {
                    a0 a0VarB111115 = y.b(null, 3);
                    Map map111111111110 = o1.f7267a;
                    mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                    if ((11 & 4) != 0) {
                        mVar2 = null;
                    }
                    o0 o0Var111111111110 = a0VarB111115.f6887a;
                    f0Var = o0Var111111111110.f6959a;
                    if (f0Var == null) {
                        f0Var = null;
                    }
                    mVar3 = o0Var111111111110.f6960b;
                    if (mVar3 != null) {
                        mVar2 = mVar3;
                    }
                    a0Var2 = new a0(new o0(f0Var, mVar2));
                }
                if (i16 != 0) {
                    str2 = "AnimatedVisibility";
                }
                d0Var.U(882913843);
                d0Var.U(1157296644);
                zE = d0Var.e(e0Var);
                objA = d0Var.A();
                Object obj111115 = l.f2533s;
                if (zE) {
                    objA = new c1(e0Var, str2);
                    d0Var.e0(objA);
                } else {
                    objA = new c1(e0Var, str2);
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                c1Var = (c1) objA;
                c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                d0Var.U(1157296644);
                zE2 = d0Var.e(c1Var);
                objA2 = d0Var.A();
                if (zE2) {
                    objA2 = new p.p(c1Var, 2);
                    d0Var.e0(objA2);
                } else {
                    objA2 = new p.p(c1Var, 2);
                    d0Var.e0(objA2);
                }
                d0Var.q(false);
                e0.b(c1Var, (c) objA2, d0Var);
                d0Var.q(false);
                int i2111114 = i11 << 3;
                a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i2111114 & 57344) | (i2111114 & 896) | 48 | (i2111114 & 7168) | (i11 & 458752));
                a0Var3 = a0Var2;
                oVar4 = oVar3;
                str3 = str2;
                zVar4 = zVar3;
            }
            u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
        }
        i11 |= 3072;
        a0Var2 = a0Var;
        i16 = i10 & 16;
        if (i16 != 0) {
            if ((i9 & 57344) == 0) {
                str2 = str;
                if (d0Var.e(str2)) {
                    i17 = 16384;
                } else {
                    i17 = 8192;
                }
                i11 |= i17;
            }
            if ((i10 & 32) != 0) {
                if ((i9 & 458752) == 0) {
                    if (d0Var.e(fVar)) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                }
                if ((i11 & 374491) == 74898) {
                    if (i19 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                    if (i12 != 0) {
                        p.z zVarA111116 = y.a(null, 3);
                        Map map111111111111 = o1.f7267a;
                        mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                        if ((11 & 4) != 0) {
                            mVar4 = null;
                        }
                        o0 o0Var111111111111 = zVarA111116.f7001a;
                        f0Var2 = o0Var111111111111.f6959a;
                        if (f0Var2 == null) {
                            f0Var2 = null;
                        }
                        mVar5 = o0Var111111111111.f6960b;
                        if (mVar5 != null) {
                            mVar4 = mVar5;
                        }
                        zVar3 = new p.z(new o0(f0Var2, mVar4));
                    } else {
                        zVar3 = zVar2;
                    }
                    if (i14 != 0) {
                        a0 a0VarB111116 = y.b(null, 3);
                        Map map111111111112 = o1.f7267a;
                        mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                        if ((11 & 4) != 0) {
                            mVar2 = null;
                        }
                        o0 o0Var111111111112 = a0VarB111116.f6887a;
                        f0Var = o0Var111111111112.f6959a;
                        if (f0Var == null) {
                            f0Var = null;
                        }
                        mVar3 = o0Var111111111112.f6960b;
                        if (mVar3 != null) {
                            mVar2 = mVar3;
                        }
                        a0Var2 = new a0(new o0(f0Var, mVar2));
                    }
                    if (i16 != 0) {
                        str2 = "AnimatedVisibility";
                    }
                    d0Var.U(882913843);
                    d0Var.U(1157296644);
                    zE = d0Var.e(e0Var);
                    objA = d0Var.A();
                    Object obj111116 = l.f2533s;
                    if (zE) {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    } else {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    c1Var = (c1) objA;
                    c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                    d0Var.U(1157296644);
                    zE2 = d0Var.e(c1Var);
                    objA2 = d0Var.A();
                    if (zE2) {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    } else {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    }
                    d0Var.q(false);
                    e0.b(c1Var, (c) objA2, d0Var);
                    d0Var.q(false);
                    int i2111115 = i11 << 3;
                    a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i2111115 & 57344) | (i2111115 & 896) | 48 | (i2111115 & 7168) | (i11 & 458752));
                    a0Var3 = a0Var2;
                    oVar4 = oVar3;
                    str3 = str2;
                    zVar4 = zVar3;
                } else {
                    if (i19 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                    if (i12 != 0) {
                        p.z zVarA111117 = y.a(null, 3);
                        Map map111111111113 = o1.f7267a;
                        mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                        if ((11 & 4) != 0) {
                            mVar4 = null;
                        }
                        o0 o0Var111111111113 = zVarA111117.f7001a;
                        f0Var2 = o0Var111111111113.f6959a;
                        if (f0Var2 == null) {
                            f0Var2 = null;
                        }
                        mVar5 = o0Var111111111113.f6960b;
                        if (mVar5 != null) {
                            mVar4 = mVar5;
                        }
                        zVar3 = new p.z(new o0(f0Var2, mVar4));
                    } else {
                        zVar3 = zVar2;
                    }
                    if (i14 != 0) {
                        a0 a0VarB111117 = y.b(null, 3);
                        Map map111111111114 = o1.f7267a;
                        mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                        if ((11 & 4) != 0) {
                            mVar2 = null;
                        }
                        o0 o0Var111111111114 = a0VarB111117.f6887a;
                        f0Var = o0Var111111111114.f6959a;
                        if (f0Var == null) {
                            f0Var = null;
                        }
                        mVar3 = o0Var111111111114.f6960b;
                        if (mVar3 != null) {
                            mVar2 = mVar3;
                        }
                        a0Var2 = new a0(new o0(f0Var, mVar2));
                    }
                    if (i16 != 0) {
                        str2 = "AnimatedVisibility";
                    }
                    d0Var.U(882913843);
                    d0Var.U(1157296644);
                    zE = d0Var.e(e0Var);
                    objA = d0Var.A();
                    Object obj111117 = l.f2533s;
                    if (zE) {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    } else {
                        objA = new c1(e0Var, str2);
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    c1Var = (c1) objA;
                    c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                    d0Var.U(1157296644);
                    zE2 = d0Var.e(c1Var);
                    objA2 = d0Var.A();
                    if (zE2) {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    } else {
                        objA2 = new p.p(c1Var, 2);
                        d0Var.e0(objA2);
                    }
                    d0Var.q(false);
                    e0.b(c1Var, (c) objA2, d0Var);
                    d0Var.q(false);
                    int i2111116 = i11 << 3;
                    a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i2111116 & 57344) | (i2111116 & 896) | 48 | (i2111116 & 7168) | (i11 & 458752));
                    a0Var3 = a0Var2;
                    oVar4 = oVar3;
                    str3 = str2;
                    zVar4 = zVar3;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
            }
            i18 = 196608;
            i11 |= i18;
            if ((i11 & 374491) == 74898) {
                if (i19 != 0) {
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                if (i12 != 0) {
                    p.z zVarA111118 = y.a(null, 3);
                    Map map111111111115 = o1.f7267a;
                    mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                    if ((11 & 4) != 0) {
                        mVar4 = null;
                    }
                    o0 o0Var111111111115 = zVarA111118.f7001a;
                    f0Var2 = o0Var111111111115.f6959a;
                    if (f0Var2 == null) {
                        f0Var2 = null;
                    }
                    mVar5 = o0Var111111111115.f6960b;
                    if (mVar5 != null) {
                        mVar4 = mVar5;
                    }
                    zVar3 = new p.z(new o0(f0Var2, mVar4));
                } else {
                    zVar3 = zVar2;
                }
                if (i14 != 0) {
                    a0 a0VarB111118 = y.b(null, 3);
                    Map map111111111116 = o1.f7267a;
                    mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                    if ((11 & 4) != 0) {
                        mVar2 = null;
                    }
                    o0 o0Var111111111116 = a0VarB111118.f6887a;
                    f0Var = o0Var111111111116.f6959a;
                    if (f0Var == null) {
                        f0Var = null;
                    }
                    mVar3 = o0Var111111111116.f6960b;
                    if (mVar3 != null) {
                        mVar2 = mVar3;
                    }
                    a0Var2 = new a0(new o0(f0Var, mVar2));
                }
                if (i16 != 0) {
                    str2 = "AnimatedVisibility";
                }
                d0Var.U(882913843);
                d0Var.U(1157296644);
                zE = d0Var.e(e0Var);
                objA = d0Var.A();
                Object obj111118 = l.f2533s;
                if (zE) {
                    objA = new c1(e0Var, str2);
                    d0Var.e0(objA);
                } else {
                    objA = new c1(e0Var, str2);
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                c1Var = (c1) objA;
                c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                d0Var.U(1157296644);
                zE2 = d0Var.e(c1Var);
                objA2 = d0Var.A();
                if (zE2) {
                    objA2 = new p.p(c1Var, 2);
                    d0Var.e0(objA2);
                } else {
                    objA2 = new p.p(c1Var, 2);
                    d0Var.e0(objA2);
                }
                d0Var.q(false);
                e0.b(c1Var, (c) objA2, d0Var);
                d0Var.q(false);
                int i2111117 = i11 << 3;
                a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i2111117 & 57344) | (i2111117 & 896) | 48 | (i2111117 & 7168) | (i11 & 458752));
                a0Var3 = a0Var2;
                oVar4 = oVar3;
                str3 = str2;
                zVar4 = zVar3;
            } else {
                if (i19 != 0) {
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                if (i12 != 0) {
                    p.z zVarA111119 = y.a(null, 3);
                    Map map111111111117 = o1.f7267a;
                    mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                    if ((11 & 4) != 0) {
                        mVar4 = null;
                    }
                    o0 o0Var111111111117 = zVarA111119.f7001a;
                    f0Var2 = o0Var111111111117.f6959a;
                    if (f0Var2 == null) {
                        f0Var2 = null;
                    }
                    mVar5 = o0Var111111111117.f6960b;
                    if (mVar5 != null) {
                        mVar4 = mVar5;
                    }
                    zVar3 = new p.z(new o0(f0Var2, mVar4));
                } else {
                    zVar3 = zVar2;
                }
                if (i14 != 0) {
                    a0 a0VarB111119 = y.b(null, 3);
                    Map map111111111118 = o1.f7267a;
                    mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                    if ((11 & 4) != 0) {
                        mVar2 = null;
                    }
                    o0 o0Var111111111118 = a0VarB111119.f6887a;
                    f0Var = o0Var111111111118.f6959a;
                    if (f0Var == null) {
                        f0Var = null;
                    }
                    mVar3 = o0Var111111111118.f6960b;
                    if (mVar3 != null) {
                        mVar2 = mVar3;
                    }
                    a0Var2 = new a0(new o0(f0Var, mVar2));
                }
                if (i16 != 0) {
                    str2 = "AnimatedVisibility";
                }
                d0Var.U(882913843);
                d0Var.U(1157296644);
                zE = d0Var.e(e0Var);
                objA = d0Var.A();
                Object obj111119 = l.f2533s;
                if (zE) {
                    objA = new c1(e0Var, str2);
                    d0Var.e0(objA);
                } else {
                    objA = new c1(e0Var, str2);
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                c1Var = (c1) objA;
                c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                d0Var.U(1157296644);
                zE2 = d0Var.e(c1Var);
                objA2 = d0Var.A();
                if (zE2) {
                    objA2 = new p.p(c1Var, 2);
                    d0Var.e0(objA2);
                } else {
                    objA2 = new p.p(c1Var, 2);
                    d0Var.e0(objA2);
                }
                d0Var.q(false);
                e0.b(c1Var, (c) objA2, d0Var);
                d0Var.q(false);
                int i2111118 = i11 << 3;
                a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i2111118 & 57344) | (i2111118 & 896) | 48 | (i2111118 & 7168) | (i11 & 458752));
                a0Var3 = a0Var2;
                oVar4 = oVar3;
                str3 = str2;
                zVar4 = zVar3;
            }
            u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
        }
        i11 |= 24576;
        str2 = str;
        if ((i10 & 32) != 0) {
            if ((i9 & 458752) == 0) {
                if (d0Var.e(fVar)) {
                    i18 = 131072;
                } else {
                    i18 = 65536;
                }
            }
            if ((i11 & 374491) == 74898) {
                if (i19 != 0) {
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                if (i12 != 0) {
                    p.z zVarA1111110 = y.a(null, 3);
                    Map map111111111119 = o1.f7267a;
                    mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                    if ((11 & 4) != 0) {
                        mVar4 = null;
                    }
                    o0 o0Var111111111119 = zVarA1111110.f7001a;
                    f0Var2 = o0Var111111111119.f6959a;
                    if (f0Var2 == null) {
                        f0Var2 = null;
                    }
                    mVar5 = o0Var111111111119.f6960b;
                    if (mVar5 != null) {
                        mVar4 = mVar5;
                    }
                    zVar3 = new p.z(new o0(f0Var2, mVar4));
                } else {
                    zVar3 = zVar2;
                }
                if (i14 != 0) {
                    a0 a0VarB1111110 = y.b(null, 3);
                    Map map1111111111110 = o1.f7267a;
                    mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                    if ((11 & 4) != 0) {
                        mVar2 = null;
                    }
                    o0 o0Var1111111111110 = a0VarB1111110.f6887a;
                    f0Var = o0Var1111111111110.f6959a;
                    if (f0Var == null) {
                        f0Var = null;
                    }
                    mVar3 = o0Var1111111111110.f6960b;
                    if (mVar3 != null) {
                        mVar2 = mVar3;
                    }
                    a0Var2 = new a0(new o0(f0Var, mVar2));
                }
                if (i16 != 0) {
                    str2 = "AnimatedVisibility";
                }
                d0Var.U(882913843);
                d0Var.U(1157296644);
                zE = d0Var.e(e0Var);
                objA = d0Var.A();
                Object obj1111110 = l.f2533s;
                if (zE) {
                    objA = new c1(e0Var, str2);
                    d0Var.e0(objA);
                } else {
                    objA = new c1(e0Var, str2);
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                c1Var = (c1) objA;
                c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                d0Var.U(1157296644);
                zE2 = d0Var.e(c1Var);
                objA2 = d0Var.A();
                if (zE2) {
                    objA2 = new p.p(c1Var, 2);
                    d0Var.e0(objA2);
                } else {
                    objA2 = new p.p(c1Var, 2);
                    d0Var.e0(objA2);
                }
                d0Var.q(false);
                e0.b(c1Var, (c) objA2, d0Var);
                d0Var.q(false);
                int i2111119 = i11 << 3;
                a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i2111119 & 57344) | (i2111119 & 896) | 48 | (i2111119 & 7168) | (i11 & 458752));
                a0Var3 = a0Var2;
                oVar4 = oVar3;
                str3 = str2;
                zVar4 = zVar3;
            } else {
                if (i19 != 0) {
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                gVar = androidx.compose.ui.Alignment_Companion.f6625w;
                if (i12 != 0) {
                    p.z zVarA1111111 = y.a(null, 3);
                    Map map1111111111111 = o1.f7267a;
                    mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                    if ((11 & 4) != 0) {
                        mVar4 = null;
                    }
                    o0 o0Var1111111111111 = zVarA1111111.f7001a;
                    f0Var2 = o0Var1111111111111.f6959a;
                    if (f0Var2 == null) {
                        f0Var2 = null;
                    }
                    mVar5 = o0Var1111111111111.f6960b;
                    if (mVar5 != null) {
                        mVar4 = mVar5;
                    }
                    zVar3 = new p.z(new o0(f0Var2, mVar4));
                } else {
                    zVar3 = zVar2;
                }
                if (i14 != 0) {
                    a0 a0VarB1111111 = y.b(null, 3);
                    Map map1111111111112 = o1.f7267a;
                    mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                    if ((11 & 4) != 0) {
                        mVar2 = null;
                    }
                    o0 o0Var1111111111112 = a0VarB1111111.f6887a;
                    f0Var = o0Var1111111111112.f6959a;
                    if (f0Var == null) {
                        f0Var = null;
                    }
                    mVar3 = o0Var1111111111112.f6960b;
                    if (mVar3 != null) {
                        mVar2 = mVar3;
                    }
                    a0Var2 = new a0(new o0(f0Var, mVar2));
                }
                if (i16 != 0) {
                    str2 = "AnimatedVisibility";
                }
                d0Var.U(882913843);
                d0Var.U(1157296644);
                zE = d0Var.e(e0Var);
                objA = d0Var.A();
                Object obj1111111 = l.f2533s;
                if (zE) {
                    objA = new c1(e0Var, str2);
                    d0Var.e0(objA);
                } else {
                    objA = new c1(e0Var, str2);
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                c1Var = (c1) objA;
                c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
                d0Var.U(1157296644);
                zE2 = d0Var.e(c1Var);
                objA2 = d0Var.A();
                if (zE2) {
                    objA2 = new p.p(c1Var, 2);
                    d0Var.e0(objA2);
                } else {
                    objA2 = new p.p(c1Var, 2);
                    d0Var.e0(objA2);
                }
                d0Var.q(false);
                e0.b(c1Var, (c) objA2, d0Var);
                d0Var.q(false);
                int i21111110 = i11 << 3;
                a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i21111110 & 57344) | (i21111110 & 896) | 48 | (i21111110 & 7168) | (i11 & 458752));
                a0Var3 = a0Var2;
                oVar4 = oVar3;
                str3 = str2;
                zVar4 = zVar3;
            }
            u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
        }
        i18 = 196608;
        i11 |= i18;
        if ((i11 & 374491) == 74898) {
            if (i19 != 0) {
                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
            } else {
                oVar3 = oVar2;
            }
            gVar = androidx.compose.ui.Alignment_Companion.f6625w;
            if (i12 != 0) {
                p.z zVarA1111112 = y.a(null, 3);
                Map map1111111111113 = o1.f7267a;
                mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                if ((11 & 4) != 0) {
                    mVar4 = null;
                }
                o0 o0Var1111111111113 = zVarA1111112.f7001a;
                f0Var2 = o0Var1111111111113.f6959a;
                if (f0Var2 == null) {
                    f0Var2 = null;
                }
                mVar5 = o0Var1111111111113.f6960b;
                if (mVar5 != null) {
                    mVar4 = mVar5;
                }
                zVar3 = new p.z(new o0(f0Var2, mVar4));
            } else {
                zVar3 = zVar2;
            }
            if (i14 != 0) {
                a0 a0VarB1111112 = y.b(null, 3);
                Map map1111111111114 = o1.f7267a;
                mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                if ((11 & 4) != 0) {
                    mVar2 = null;
                }
                o0 o0Var1111111111114 = a0VarB1111112.f6887a;
                f0Var = o0Var1111111111114.f6959a;
                if (f0Var == null) {
                    f0Var = null;
                }
                mVar3 = o0Var1111111111114.f6960b;
                if (mVar3 != null) {
                    mVar2 = mVar3;
                }
                a0Var2 = new a0(new o0(f0Var, mVar2));
            }
            if (i16 != 0) {
                str2 = "AnimatedVisibility";
            }
            d0Var.U(882913843);
            d0Var.U(1157296644);
            zE = d0Var.e(e0Var);
            objA = d0Var.A();
            Object obj1111112 = l.f2533s;
            if (zE) {
                objA = new c1(e0Var, str2);
                d0Var.e0(objA);
            } else {
                objA = new c1(e0Var, str2);
                d0Var.e0(objA);
            }
            d0Var.q(false);
            c1Var = (c1) objA;
            c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
            d0Var.U(1157296644);
            zE2 = d0Var.e(c1Var);
            objA2 = d0Var.A();
            if (zE2) {
                objA2 = new p.p(c1Var, 2);
                d0Var.e0(objA2);
            } else {
                objA2 = new p.p(c1Var, 2);
                d0Var.e0(objA2);
            }
            d0Var.q(false);
            e0.b(c1Var, (c) objA2, d0Var);
            d0Var.q(false);
            int i21111111 = i11 << 3;
            a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i21111111 & 57344) | (i21111111 & 896) | 48 | (i21111111 & 7168) | (i11 & 458752));
            a0Var3 = a0Var2;
            oVar4 = oVar3;
            str3 = str2;
            zVar4 = zVar3;
        } else {
            if (i19 != 0) {
                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
            } else {
                oVar3 = oVar2;
            }
            gVar = androidx.compose.ui.Alignment_Companion.f6625w;
            if (i12 != 0) {
                p.z zVarA1111113 = y.a(null, 3);
                Map map1111111111115 = o1.f7267a;
                mVar4 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6979v, true);
                if ((11 & 4) != 0) {
                    mVar4 = null;
                }
                o0 o0Var1111111111115 = zVarA1111113.f7001a;
                f0Var2 = o0Var1111111111115.f6959a;
                if (f0Var2 == null) {
                    f0Var2 = null;
                }
                mVar5 = o0Var1111111111115.f6960b;
                if (mVar5 != null) {
                    mVar4 = mVar5;
                }
                zVar3 = new p.z(new o0(f0Var2, mVar4));
            } else {
                zVar3 = zVar2;
            }
            if (i14 != 0) {
                a0 a0VarB1111113 = y.b(null, 3);
                Map map1111111111116 = o1.f7267a;
                mVar2 = new p.m(recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Y(400.0f, new w1.h(e(1, 1)), 1), gVar, p.u.f6980w, true);
                if ((11 & 4) != 0) {
                    mVar2 = null;
                }
                o0 o0Var1111111111116 = a0VarB1111113.f6887a;
                f0Var = o0Var1111111111116.f6959a;
                if (f0Var == null) {
                    f0Var = null;
                }
                mVar3 = o0Var1111111111116.f6960b;
                if (mVar3 != null) {
                    mVar2 = mVar3;
                }
                a0Var2 = new a0(new o0(f0Var, mVar2));
            }
            if (i16 != 0) {
                str2 = "AnimatedVisibility";
            }
            d0Var.U(882913843);
            d0Var.U(1157296644);
            zE = d0Var.e(e0Var);
            objA = d0Var.A();
            Object obj1111113 = l.f2533s;
            if (zE) {
                objA = new c1(e0Var, str2);
                d0Var.e0(objA);
            } else {
                objA = new c1(e0Var, str2);
                d0Var.e0(objA);
            }
            d0Var.q(false);
            c1Var = (c1) objA;
            c1Var.a(e0Var.f7163b.getValue(), d0Var, 0);
            d0Var.U(1157296644);
            zE2 = d0Var.e(c1Var);
            objA2 = d0Var.A();
            if (zE2) {
                objA2 = new p.p(c1Var, 2);
                d0Var.e0(objA2);
            } else {
                objA2 = new p.p(c1Var, 2);
                d0Var.e0(objA2);
            }
            d0Var.q(false);
            e0.b(c1Var, (c) objA2, d0Var);
            d0Var.q(false);
            int i21111112 = i11 << 3;
            a(c1Var, p.i.f6928s, oVar3, zVar3, a0Var2, fVar, d0Var, (i21111112 & 57344) | (i21111112 & 896) | 48 | (i21111112 & 7168) | (i11 & 458752));
            a0Var3 = a0Var2;
            oVar4 = oVar3;
            str3 = str2;
            zVar4 = zVar3;
        }
        u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new p.j(e0Var, oVar4, zVar4, a0Var3, str3, fVar, i9, i10);
    }

    public static boolean b0() {
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 33) {
            if (i9 >= 32) {
                String str = Build.VERSION.CODENAME;
                if (!"REL".equals(str)) {
                    Locale locale = Locale.ROOT;
                    if (str.toUpperCase(locale).compareTo("Tiramisu".toUpperCase(locale)) >= 0) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0092  */
    /* JADX WARN: Code duplicated, block: B:57:0x0095  */
    /* JADX WARN: Code duplicated, block: B:60:0x0099  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    public static final void c(androidx.compose.ui.Modifier oVar, n0.d dVar, boolean z, kotlin.jvm.functions.Function3 fVar, m mVar, int i9, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        androidx.compose.ui.Modifier oVar2;
        n0.d dVar2;
        androidx.compose.ui.layout.MeasurePolicy vVarB;
        boolean zE;
        Object objA;
        boolean z8;
        u1 u1VarS;
        androidx.appcompat.app.AppCompatDialog(fVar, "content");
        d0 d0Var = (d0) mVar;
        d0Var.V(1781813501);
        int i15 = i10 & 1;
        if (i15 != 0) {
            i11 = i9 | 6;
        } else if ((i9 & 14) == 0) {
            i11 = (d0Var.e(oVar) ? 4 : 2) | i9;
        } else {
            i11 = i9;
        }
        int i16 = i10 & 2;
        if (i16 == 0) {
            if ((i9 & 112) == 0) {
                i11 |= d0Var.e(dVar) ? 32 : 16;
            }
            i12 = i10 & 4;
            if (i12 != 0) {
                if ((i9 & 896) == 0) {
                    if (d0Var.f(z)) {
                        i13 = 256;
                    } else {
                        i13 = 128;
                    }
                    i11 |= i13;
                }
                if ((i10 & 8) != 0) {
                    i11 |= 3072;
                } else if ((i9 & 7168) == 0) {
                    if (d0Var.e(fVar)) {
                        i14 = 2048;
                    } else {
                        i14 = 1024;
                    }
                    i11 |= i14;
                }
                if ((i11 & 5851) == 1170 || !d0Var.x()) {
                    if (i15 != 0) {
                        oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i16 != 0) {
                        dVar2 = androidx.compose.ui.Alignment_Companion.f6621s;
                    } else {
                        dVar2 = dVar;
                    }
                    if (i12 != 0) {
                        z = false;
                    }
                    vVarB = recovered.u.BoxKt.b(dVar2, z, d0Var);
                    d0Var.U(511388516);
                    zE = d0Var.e(fVar) | d0Var.e(vVarB);
                    objA = d0Var.A();
                    if (zE || objA == l.f2533s) {
                        objA = new u.p(vVarB, fVar, i11);
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    androidx.compose.ui.layout.a.c(oVar2, (kotlin.jvm.functions.Function2) objA, d0Var, i11 & 14, 0);
                } else {
                    d0Var.P();
                    oVar2 = oVar;
                    dVar2 = dVar;
                }
                z8 = z;
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new u.q(oVar2, dVar2, z8, fVar, i9, i10);
            }
            i11 |= 384;
            if ((i10 & 8) != 0) {
                i11 |= 3072;
            } else if ((i9 & 7168) == 0) {
                if (d0Var.e(fVar)) {
                    i14 = 2048;
                } else {
                    i14 = 1024;
                }
                i11 |= i14;
            }
            if ((i11 & 5851) == 1170) {
                if (i15 != 0) {
                    oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar2 = oVar;
                }
                if (i16 != 0) {
                    dVar2 = androidx.compose.ui.Alignment_Companion.f6621s;
                } else {
                    dVar2 = dVar;
                }
                if (i12 != 0) {
                    z = false;
                }
                vVarB = recovered.u.BoxKt.b(dVar2, z, d0Var);
                d0Var.U(511388516);
                zE = d0Var.e(fVar) | d0Var.e(vVarB);
                objA = d0Var.A();
                if (zE) {
                    objA = new u.p(vVarB, fVar, i11);
                    d0Var.e0(objA);
                } else {
                    objA = new u.p(vVarB, fVar, i11);
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                androidx.compose.ui.layout.a.c(oVar2, (kotlin.jvm.functions.Function2) objA, d0Var, i11 & 14, 0);
            } else {
                if (i15 != 0) {
                    oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar2 = oVar;
                }
                if (i16 != 0) {
                    dVar2 = androidx.compose.ui.Alignment_Companion.f6621s;
                } else {
                    dVar2 = dVar;
                }
                if (i12 != 0) {
                    z = false;
                }
                vVarB = recovered.u.BoxKt.b(dVar2, z, d0Var);
                d0Var.U(511388516);
                zE = d0Var.e(fVar) | d0Var.e(vVarB);
                objA = d0Var.A();
                if (zE) {
                    objA = new u.p(vVarB, fVar, i11);
                    d0Var.e0(objA);
                } else {
                    objA = new u.p(vVarB, fVar, i11);
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                androidx.compose.ui.layout.a.c(oVar2, (kotlin.jvm.functions.Function2) objA, d0Var, i11 & 14, 0);
            }
            z8 = z;
            u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new u.q(oVar2, dVar2, z8, fVar, i9, i10);
        }
        i11 |= 48;
        i12 = i10 & 4;
        if (i12 != 0) {
            if ((i9 & 896) == 0) {
                if (d0Var.f(z)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i11 |= i13;
            }
            if ((i10 & 8) != 0) {
                i11 |= 3072;
            } else if ((i9 & 7168) == 0) {
                if (d0Var.e(fVar)) {
                    i14 = 2048;
                } else {
                    i14 = 1024;
                }
                i11 |= i14;
            }
            if ((i11 & 5851) == 1170) {
                if (i15 != 0) {
                    oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar2 = oVar;
                }
                if (i16 != 0) {
                    dVar2 = androidx.compose.ui.Alignment_Companion.f6621s;
                } else {
                    dVar2 = dVar;
                }
                if (i12 != 0) {
                    z = false;
                }
                vVarB = recovered.u.BoxKt.b(dVar2, z, d0Var);
                d0Var.U(511388516);
                zE = d0Var.e(fVar) | d0Var.e(vVarB);
                objA = d0Var.A();
                if (zE) {
                    objA = new u.p(vVarB, fVar, i11);
                    d0Var.e0(objA);
                } else {
                    objA = new u.p(vVarB, fVar, i11);
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                androidx.compose.ui.layout.a.c(oVar2, (kotlin.jvm.functions.Function2) objA, d0Var, i11 & 14, 0);
            } else {
                if (i15 != 0) {
                    oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar2 = oVar;
                }
                if (i16 != 0) {
                    dVar2 = androidx.compose.ui.Alignment_Companion.f6621s;
                } else {
                    dVar2 = dVar;
                }
                if (i12 != 0) {
                    z = false;
                }
                vVarB = recovered.u.BoxKt.b(dVar2, z, d0Var);
                d0Var.U(511388516);
                zE = d0Var.e(fVar) | d0Var.e(vVarB);
                objA = d0Var.A();
                if (zE) {
                    objA = new u.p(vVarB, fVar, i11);
                    d0Var.e0(objA);
                } else {
                    objA = new u.p(vVarB, fVar, i11);
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                androidx.compose.ui.layout.a.c(oVar2, (kotlin.jvm.functions.Function2) objA, d0Var, i11 & 14, 0);
            }
            z8 = z;
            u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new u.q(oVar2, dVar2, z8, fVar, i9, i10);
        }
        i11 |= 384;
        if ((i10 & 8) != 0) {
            i11 |= 3072;
        } else if ((i9 & 7168) == 0) {
            if (d0Var.e(fVar)) {
                i14 = 2048;
            } else {
                i14 = 1024;
            }
            i11 |= i14;
        }
        if ((i11 & 5851) == 1170) {
            if (i15 != 0) {
                oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
            } else {
                oVar2 = oVar;
            }
            if (i16 != 0) {
                dVar2 = androidx.compose.ui.Alignment_Companion.f6621s;
            } else {
                dVar2 = dVar;
            }
            if (i12 != 0) {
                z = false;
            }
            vVarB = recovered.u.BoxKt.b(dVar2, z, d0Var);
            d0Var.U(511388516);
            zE = d0Var.e(fVar) | d0Var.e(vVarB);
            objA = d0Var.A();
            if (zE) {
                objA = new u.p(vVarB, fVar, i11);
                d0Var.e0(objA);
            } else {
                objA = new u.p(vVarB, fVar, i11);
                d0Var.e0(objA);
            }
            d0Var.q(false);
            androidx.compose.ui.layout.a.c(oVar2, (kotlin.jvm.functions.Function2) objA, d0Var, i11 & 14, 0);
        } else {
            if (i15 != 0) {
                oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
            } else {
                oVar2 = oVar;
            }
            if (i16 != 0) {
                dVar2 = androidx.compose.ui.Alignment_Companion.f6621s;
            } else {
                dVar2 = dVar;
            }
            if (i12 != 0) {
                z = false;
            }
            vVarB = recovered.u.BoxKt.b(dVar2, z, d0Var);
            d0Var.U(511388516);
            zE = d0Var.e(fVar) | d0Var.e(vVarB);
            objA = d0Var.A();
            if (zE) {
                objA = new u.p(vVarB, fVar, i11);
                d0Var.e0(objA);
            } else {
                objA = new u.p(vVarB, fVar, i11);
                d0Var.e0(objA);
            }
            d0Var.q(false);
            androidx.compose.ui.layout.a.c(oVar2, (kotlin.jvm.functions.Function2) objA, d0Var, i11 & 14, 0);
        }
        z8 = z;
        u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new u.q(oVar2, dVar2, z8, fVar, i9, i10);
    }

    public static boolean c0(int i9) {
        return i9 >= 28 && i9 <= 31;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0181  */
    /* JADX WARN: Code duplicated, block: B:103:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:105:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:106:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:109:0x0224  */
    /* JADX WARN: Code duplicated, block: B:110:0x0227  */
    /* JADX WARN: Code duplicated, block: B:115:0x0267  */
    /* JADX WARN: Code duplicated, block: B:117:0x0278  */
    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0052  */
    /* JADX WARN: Code duplicated, block: B:28:0x0057  */
    /* JADX WARN: Code duplicated, block: B:30:0x005b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    /* JADX WARN: Code duplicated, block: B:33:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x0079  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:54:0x009b  */
    /* JADX WARN: Code duplicated, block: B:55:0x009e  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00db  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:89:0x0100  */
    /* JADX WARN: Code duplicated, block: B:91:0x012b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0139  */
    /* JADX WARN: Code duplicated, block: B:96:0x014d  */
    /* JADX WARN: Code duplicated, block: B:99:0x017e  */
    public static final void d(kotlin.jvm.functions.Function0 aVar, androidx.compose.ui.Modifier oVar, boolean z, androidx.compose.material3.j jVar, kotlinx.coroutines.sync.MutexImpl mVar, kotlin.jvm.functions.Function2 eVar, m mVar2, int i9, int i10) {
        int i11;
        androidx.compose.ui.Modifier oVar2;
        int i12;
        boolean z8;
        int i13;
        androidx.compose.material3.j jVar2;
        int i14;
        kotlinx.coroutines.sync.MutexImpl mVar3;
        int i15;
        int i16;
        androidx.compose.ui.Modifier oVar3;
        kotlinx.coroutines.sync.MutexImpl mVar4;
        androidx.compose.material3.j jVar3;
        androidx.compose.ui.Modifier oVar4;
        Object objA;
        long j5;
        androidx.compose.ui.layout.MeasurePolicy vVarB;
        androidx.compose.ui.unit.Density bVar;
        androidx.compose.ui.unit.LayoutDirection iVar;
        h2 h2Var;
        k kVar;
        androidx.compose.runtime.internal.ComposableLambdaImpl bVarG;
        long j9;
        androidx.compose.ui.Modifier oVar5;
        boolean z9;
        androidx.compose.material3.j jVar4;
        kotlinx.coroutines.sync.MutexImpl mVar5;
        u1 u1VarS;
        androidx.appcompat.app.AppCompatDialog(aVar, "onClick");
        androidx.appcompat.app.AppCompatDialog(eVar, "content");
        d0 d0Var = (d0) mVar2;
        d0Var.V(-1142896114);
        if ((i10 & 1) != 0) {
            i11 = i9 | 6;
        } else if ((i9 & 14) == 0) {
            i11 = (d0Var.g(aVar) ? 4 : 2) | i9;
        } else {
            i11 = i9;
        }
        int i17 = i10 & 2;
        if (i17 == 0) {
            if ((i9 & 112) == 0) {
                oVar2 = oVar;
                i11 |= d0Var.e(oVar2) ? 32 : 16;
            }
            i12 = i10 & 4;
            if (i12 != 0) {
                if ((i9 & 896) == 0) {
                    z8 = z;
                    if (d0Var.f(z8)) {
                        i13 = 256;
                    } else {
                        i13 = 128;
                    }
                    i11 |= i13;
                }
                if ((i9 & 7168) == 0) {
                    if ((i10 & 8) == 0) {
                        jVar2 = jVar;
                        int i18 = d0Var.e(jVar2) ? 2048 : 1024;
                        i11 |= i18;
                    } else {
                        jVar2 = jVar;
                    }
                    i11 |= i18;
                } else {
                    jVar2 = jVar;
                }
                i14 = i10 & 16;
                if (i14 != 0) {
                    if ((57344 & i9) == 0) {
                        mVar3 = mVar;
                        if (d0Var.e(mVar3)) {
                            i15 = 16384;
                        } else {
                            i15 = 8192;
                        }
                        i11 |= i15;
                    }
                    if ((i10 & 32) != 0) {
                        if ((458752 & i9) == 0) {
                            if (d0Var.g(eVar)) {
                                i16 = 131072;
                            } else {
                                i16 = 65536;
                            }
                        }
                        if ((374491 & i11) == 74898 || !d0Var.x()) {
                            d0Var.R();
                            if ((i9 & 1) != 0 || d0Var.w()) {
                                if (i17 != 0) {
                                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                                } else {
                                    oVar3 = oVar2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i10 & 8) != 0) {
                                    d0Var.U(999008085);
                                    long j10 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                                    long j11 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                                    jVar2 = new androidx.compose.material3.j(j10, j11, j10, recovered.s0.AndroidxComposeUiGraphics.b(j11, 0.38f));
                                    d0Var.q(false);
                                    i11 &= -7169;
                                }
                                if (i14 != 0) {
                                    d0Var.U(-492369756);
                                    objA = d0Var.A();
                                    if (objA == l.f2533s) {
                                        objA = new kotlinx.coroutines.sync.MutexImpl();
                                        d0Var.e0(objA);
                                    }
                                    d0Var.q(false);
                                    mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                                } else {
                                    mVar4 = mVar3;
                                }
                                jVar3 = jVar2;
                                oVar4 = oVar3;
                            } else {
                                d0Var.P();
                                if ((i10 & 8) != 0) {
                                    i11 &= -7169;
                                }
                                i11 = i11;
                                z8 = z8;
                                mVar4 = mVar3;
                                jVar3 = jVar2;
                                oVar4 = oVar2;
                            }
                            d0Var.r();
                            t2 t2Var = androidx.compose.material3.p.f806a;
                            androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                            androidx.compose.ui.Modifier oVarM = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                            float f9 = b0.f.f2045b;
                            androidx.compose.ui.Modifier oVarB = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM, f9), androidx.compose.material3.v.a(5, d0Var));
                            jVar3.getClass();
                            d0Var.U(1876083926);
                            if (z8) {
                                j5 = jVar3.f784a;
                            } else {
                                j5 = jVar3.f786c;
                            }
                            j1 j1VarC = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                            d0Var.q(false);
                            androidx.compose.ui.Modifier oVarV = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f9 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                            androidx.compose.ui.BiasAlignment gVar = androidx.compose.ui.Alignment_Companion.f6623u;
                            d0Var.U(733328855);
                            vVarB = recovered.u.BoxKt.b(gVar, false, d0Var);
                            d0Var.U(-1323940314);
                            bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                            iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                            h2Var = (h2) d0Var.k(f1.f984p);
                            recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                            kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                            bVarG = androidx.compose.ui.layout.a.g(oVarV);
                            if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                                e0.w();
                                throw null;
                            }
                            d0Var.W();
                            if (d0Var.L) {
                                d0Var.l(kVar);
                            } else {
                                d0Var.g0();
                            }
                            d0Var.f2452x = false;
                            e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                            e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                            e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                            y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                            d0Var.U(613133646);
                            if (z8) {
                                j9 = jVar3.f785b;
                            } else {
                                j9 = jVar3.f787d;
                            }
                            j1 j1VarC2 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                            d0Var.q(false);
                            e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC2).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                            recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                            oVar5 = oVar4;
                            z9 = z8;
                            jVar4 = jVar3;
                            mVar5 = mVar4;
                        } else {
                            d0Var.P();
                            oVar5 = oVar2;
                            z9 = z8;
                            jVar4 = jVar2;
                            mVar5 = mVar3;
                        }
                        u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                        if (u1VarS == null) {
                            return;
                        }
                        u1VarS.f2632d = new androidx.compose.material3.k(aVar, oVar5, z9, jVar4, mVar5, eVar, i9, i10);
                    }
                    i16 = 196608;
                    i11 |= i16;
                    if ((374491 & i11) == 74898) {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i17 != 0) {
                                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar3 = oVar2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i10 & 8) != 0) {
                                d0Var.U(999008085);
                                long j12 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                                long j13 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                                jVar2 = new androidx.compose.material3.j(j12, j13, j12, recovered.s0.AndroidxComposeUiGraphics.b(j13, 0.38f));
                                d0Var.q(false);
                                i11 &= -7169;
                            }
                            if (i14 != 0) {
                                d0Var.U(-492369756);
                                objA = d0Var.A();
                                if (objA == l.f2533s) {
                                    objA = new kotlinx.coroutines.sync.MutexImpl();
                                    d0Var.e0(objA);
                                }
                                d0Var.q(false);
                                mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                            } else {
                                mVar4 = mVar3;
                            }
                            jVar3 = jVar2;
                            oVar4 = oVar3;
                        } else {
                            if (i17 != 0) {
                                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar3 = oVar2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i10 & 8) != 0) {
                                d0Var.U(999008085);
                                long j14 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                                long j15 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                                jVar2 = new androidx.compose.material3.j(j14, j15, j14, recovered.s0.AndroidxComposeUiGraphics.b(j15, 0.38f));
                                d0Var.q(false);
                                i11 &= -7169;
                            }
                            if (i14 != 0) {
                                d0Var.U(-492369756);
                                objA = d0Var.A();
                                if (objA == l.f2533s) {
                                    objA = new kotlinx.coroutines.sync.MutexImpl();
                                    d0Var.e0(objA);
                                }
                                d0Var.q(false);
                                mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                            } else {
                                mVar4 = mVar3;
                            }
                            jVar3 = jVar2;
                            oVar4 = oVar3;
                        }
                        d0Var.r();
                        t2 t2Var2 = androidx.compose.material3.p.f806a;
                        androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                        androidx.compose.ui.Modifier oVarM2 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                        float f10 = b0.f.f2045b;
                        androidx.compose.ui.Modifier oVarB2 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM2, f10), androidx.compose.material3.v.a(5, d0Var));
                        jVar3.getClass();
                        d0Var.U(1876083926);
                        if (z8) {
                            j5 = jVar3.f784a;
                        } else {
                            j5 = jVar3.f786c;
                        }
                        j1 j1VarC3 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                        d0Var.q(false);
                        androidx.compose.ui.Modifier oVarV2 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB2, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC3).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f10 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                        androidx.compose.ui.BiasAlignment gVar2 = androidx.compose.ui.Alignment_Companion.f6623u;
                        d0Var.U(733328855);
                        vVarB = recovered.u.BoxKt.b(gVar2, false, d0Var);
                        d0Var.U(-1323940314);
                        bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                        iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                        h2Var = (h2) d0Var.k(f1.f984p);
                        recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                        kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                        bVarG = androidx.compose.ui.layout.a.g(oVarV2);
                        if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                            e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(kVar);
                        } else {
                            d0Var.g0();
                        }
                        d0Var.f2452x = false;
                        e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                        e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                        e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                        y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                        d0Var.U(613133646);
                        if (z8) {
                            j9 = jVar3.f785b;
                        } else {
                            j9 = jVar3.f787d;
                        }
                        j1 j1VarC4 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                        d0Var.q(false);
                        e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC4).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                        recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                        oVar5 = oVar4;
                        z9 = z8;
                        jVar4 = jVar3;
                        mVar5 = mVar4;
                    } else {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i17 != 0) {
                                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar3 = oVar2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i10 & 8) != 0) {
                                d0Var.U(999008085);
                                long j16 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                                long j17 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                                jVar2 = new androidx.compose.material3.j(j16, j17, j16, recovered.s0.AndroidxComposeUiGraphics.b(j17, 0.38f));
                                d0Var.q(false);
                                i11 &= -7169;
                            }
                            if (i14 != 0) {
                                d0Var.U(-492369756);
                                objA = d0Var.A();
                                if (objA == l.f2533s) {
                                    objA = new kotlinx.coroutines.sync.MutexImpl();
                                    d0Var.e0(objA);
                                }
                                d0Var.q(false);
                                mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                            } else {
                                mVar4 = mVar3;
                            }
                            jVar3 = jVar2;
                            oVar4 = oVar3;
                        } else {
                            if (i17 != 0) {
                                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar3 = oVar2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i10 & 8) != 0) {
                                d0Var.U(999008085);
                                long j18 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                                long j19 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                                jVar2 = new androidx.compose.material3.j(j18, j19, j18, recovered.s0.AndroidxComposeUiGraphics.b(j19, 0.38f));
                                d0Var.q(false);
                                i11 &= -7169;
                            }
                            if (i14 != 0) {
                                d0Var.U(-492369756);
                                objA = d0Var.A();
                                if (objA == l.f2533s) {
                                    objA = new kotlinx.coroutines.sync.MutexImpl();
                                    d0Var.e0(objA);
                                }
                                d0Var.q(false);
                                mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                            } else {
                                mVar4 = mVar3;
                            }
                            jVar3 = jVar2;
                            oVar4 = oVar3;
                        }
                        d0Var.r();
                        t2 t2Var3 = androidx.compose.material3.p.f806a;
                        androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                        androidx.compose.ui.Modifier oVarM3 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                        float f11 = b0.f.f2045b;
                        androidx.compose.ui.Modifier oVarB3 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM3, f11), androidx.compose.material3.v.a(5, d0Var));
                        jVar3.getClass();
                        d0Var.U(1876083926);
                        if (z8) {
                            j5 = jVar3.f784a;
                        } else {
                            j5 = jVar3.f786c;
                        }
                        j1 j1VarC5 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                        d0Var.q(false);
                        androidx.compose.ui.Modifier oVarV3 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB3, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC5).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f11 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                        androidx.compose.ui.BiasAlignment gVar3 = androidx.compose.ui.Alignment_Companion.f6623u;
                        d0Var.U(733328855);
                        vVarB = recovered.u.BoxKt.b(gVar3, false, d0Var);
                        d0Var.U(-1323940314);
                        bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                        iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                        h2Var = (h2) d0Var.k(f1.f984p);
                        recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                        kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                        bVarG = androidx.compose.ui.layout.a.g(oVarV3);
                        if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                            e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(kVar);
                        } else {
                            d0Var.g0();
                        }
                        d0Var.f2452x = false;
                        e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                        e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                        e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                        y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                        d0Var.U(613133646);
                        if (z8) {
                            j9 = jVar3.f785b;
                        } else {
                            j9 = jVar3.f787d;
                        }
                        j1 j1VarC6 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                        d0Var.q(false);
                        e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC6).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                        recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                        oVar5 = oVar4;
                        z9 = z8;
                        jVar4 = jVar3;
                        mVar5 = mVar4;
                    }
                    u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new androidx.compose.material3.k(aVar, oVar5, z9, jVar4, mVar5, eVar, i9, i10);
                }
                i11 |= 24576;
                mVar3 = mVar;
                if ((i10 & 32) != 0) {
                    if ((458752 & i9) == 0) {
                        if (d0Var.g(eVar)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                    }
                    if ((374491 & i11) == 74898) {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i17 != 0) {
                                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar3 = oVar2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i10 & 8) != 0) {
                                d0Var.U(999008085);
                                long j110 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                                long j111 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                                jVar2 = new androidx.compose.material3.j(j110, j111, j110, recovered.s0.AndroidxComposeUiGraphics.b(j111, 0.38f));
                                d0Var.q(false);
                                i11 &= -7169;
                            }
                            if (i14 != 0) {
                                d0Var.U(-492369756);
                                objA = d0Var.A();
                                if (objA == l.f2533s) {
                                    objA = new kotlinx.coroutines.sync.MutexImpl();
                                    d0Var.e0(objA);
                                }
                                d0Var.q(false);
                                mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                            } else {
                                mVar4 = mVar3;
                            }
                            jVar3 = jVar2;
                            oVar4 = oVar3;
                        } else {
                            if (i17 != 0) {
                                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar3 = oVar2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i10 & 8) != 0) {
                                d0Var.U(999008085);
                                long j112 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                                long j113 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                                jVar2 = new androidx.compose.material3.j(j112, j113, j112, recovered.s0.AndroidxComposeUiGraphics.b(j113, 0.38f));
                                d0Var.q(false);
                                i11 &= -7169;
                            }
                            if (i14 != 0) {
                                d0Var.U(-492369756);
                                objA = d0Var.A();
                                if (objA == l.f2533s) {
                                    objA = new kotlinx.coroutines.sync.MutexImpl();
                                    d0Var.e0(objA);
                                }
                                d0Var.q(false);
                                mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                            } else {
                                mVar4 = mVar3;
                            }
                            jVar3 = jVar2;
                            oVar4 = oVar3;
                        }
                        d0Var.r();
                        t2 t2Var4 = androidx.compose.material3.p.f806a;
                        androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                        androidx.compose.ui.Modifier oVarM4 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                        float f12 = b0.f.f2045b;
                        androidx.compose.ui.Modifier oVarB4 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM4, f12), androidx.compose.material3.v.a(5, d0Var));
                        jVar3.getClass();
                        d0Var.U(1876083926);
                        if (z8) {
                            j5 = jVar3.f784a;
                        } else {
                            j5 = jVar3.f786c;
                        }
                        j1 j1VarC7 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                        d0Var.q(false);
                        androidx.compose.ui.Modifier oVarV4 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB4, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC7).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f12 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                        androidx.compose.ui.BiasAlignment gVar4 = androidx.compose.ui.Alignment_Companion.f6623u;
                        d0Var.U(733328855);
                        vVarB = recovered.u.BoxKt.b(gVar4, false, d0Var);
                        d0Var.U(-1323940314);
                        bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                        iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                        h2Var = (h2) d0Var.k(f1.f984p);
                        recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                        kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                        bVarG = androidx.compose.ui.layout.a.g(oVarV4);
                        if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                            e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(kVar);
                        } else {
                            d0Var.g0();
                        }
                        d0Var.f2452x = false;
                        e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                        e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                        e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                        y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                        d0Var.U(613133646);
                        if (z8) {
                            j9 = jVar3.f785b;
                        } else {
                            j9 = jVar3.f787d;
                        }
                        j1 j1VarC8 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                        d0Var.q(false);
                        e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC8).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                        recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                        oVar5 = oVar4;
                        z9 = z8;
                        jVar4 = jVar3;
                        mVar5 = mVar4;
                    } else {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i17 != 0) {
                                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar3 = oVar2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i10 & 8) != 0) {
                                d0Var.U(999008085);
                                long j114 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                                long j115 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                                jVar2 = new androidx.compose.material3.j(j114, j115, j114, recovered.s0.AndroidxComposeUiGraphics.b(j115, 0.38f));
                                d0Var.q(false);
                                i11 &= -7169;
                            }
                            if (i14 != 0) {
                                d0Var.U(-492369756);
                                objA = d0Var.A();
                                if (objA == l.f2533s) {
                                    objA = new kotlinx.coroutines.sync.MutexImpl();
                                    d0Var.e0(objA);
                                }
                                d0Var.q(false);
                                mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                            } else {
                                mVar4 = mVar3;
                            }
                            jVar3 = jVar2;
                            oVar4 = oVar3;
                        } else {
                            if (i17 != 0) {
                                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar3 = oVar2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i10 & 8) != 0) {
                                d0Var.U(999008085);
                                long j116 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                                long j117 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                                jVar2 = new androidx.compose.material3.j(j116, j117, j116, recovered.s0.AndroidxComposeUiGraphics.b(j117, 0.38f));
                                d0Var.q(false);
                                i11 &= -7169;
                            }
                            if (i14 != 0) {
                                d0Var.U(-492369756);
                                objA = d0Var.A();
                                if (objA == l.f2533s) {
                                    objA = new kotlinx.coroutines.sync.MutexImpl();
                                    d0Var.e0(objA);
                                }
                                d0Var.q(false);
                                mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                            } else {
                                mVar4 = mVar3;
                            }
                            jVar3 = jVar2;
                            oVar4 = oVar3;
                        }
                        d0Var.r();
                        t2 t2Var5 = androidx.compose.material3.p.f806a;
                        androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                        androidx.compose.ui.Modifier oVarM5 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                        float f13 = b0.f.f2045b;
                        androidx.compose.ui.Modifier oVarB5 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM5, f13), androidx.compose.material3.v.a(5, d0Var));
                        jVar3.getClass();
                        d0Var.U(1876083926);
                        if (z8) {
                            j5 = jVar3.f784a;
                        } else {
                            j5 = jVar3.f786c;
                        }
                        j1 j1VarC9 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                        d0Var.q(false);
                        androidx.compose.ui.Modifier oVarV5 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB5, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC9).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f13 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                        androidx.compose.ui.BiasAlignment gVar5 = androidx.compose.ui.Alignment_Companion.f6623u;
                        d0Var.U(733328855);
                        vVarB = recovered.u.BoxKt.b(gVar5, false, d0Var);
                        d0Var.U(-1323940314);
                        bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                        iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                        h2Var = (h2) d0Var.k(f1.f984p);
                        recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                        kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                        bVarG = androidx.compose.ui.layout.a.g(oVarV5);
                        if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                            e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(kVar);
                        } else {
                            d0Var.g0();
                        }
                        d0Var.f2452x = false;
                        e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                        e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                        e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                        y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                        d0Var.U(613133646);
                        if (z8) {
                            j9 = jVar3.f785b;
                        } else {
                            j9 = jVar3.f787d;
                        }
                        j1 j1VarC10 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                        d0Var.q(false);
                        e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC10).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                        recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                        oVar5 = oVar4;
                        z9 = z8;
                        jVar4 = jVar3;
                        mVar5 = mVar4;
                    }
                    u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new androidx.compose.material3.k(aVar, oVar5, z9, jVar4, mVar5, eVar, i9, i10);
                }
                i16 = 196608;
                i11 |= i16;
                if ((374491 & i11) == 74898) {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i17 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i10 & 8) != 0) {
                            d0Var.U(999008085);
                            long j118 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                            long j119 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                            jVar2 = new androidx.compose.material3.j(j118, j119, j118, recovered.s0.AndroidxComposeUiGraphics.b(j119, 0.38f));
                            d0Var.q(false);
                            i11 &= -7169;
                        }
                        if (i14 != 0) {
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == l.f2533s) {
                                objA = new kotlinx.coroutines.sync.MutexImpl();
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                        } else {
                            mVar4 = mVar3;
                        }
                        jVar3 = jVar2;
                        oVar4 = oVar3;
                    } else {
                        if (i17 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i10 & 8) != 0) {
                            d0Var.U(999008085);
                            long j1110 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                            long j1111 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                            jVar2 = new androidx.compose.material3.j(j1110, j1111, j1110, recovered.s0.AndroidxComposeUiGraphics.b(j1111, 0.38f));
                            d0Var.q(false);
                            i11 &= -7169;
                        }
                        if (i14 != 0) {
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == l.f2533s) {
                                objA = new kotlinx.coroutines.sync.MutexImpl();
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                        } else {
                            mVar4 = mVar3;
                        }
                        jVar3 = jVar2;
                        oVar4 = oVar3;
                    }
                    d0Var.r();
                    t2 t2Var6 = androidx.compose.material3.p.f806a;
                    androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                    androidx.compose.ui.Modifier oVarM6 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                    float f14 = b0.f.f2045b;
                    androidx.compose.ui.Modifier oVarB6 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM6, f14), androidx.compose.material3.v.a(5, d0Var));
                    jVar3.getClass();
                    d0Var.U(1876083926);
                    if (z8) {
                        j5 = jVar3.f784a;
                    } else {
                        j5 = jVar3.f786c;
                    }
                    j1 j1VarC11 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                    d0Var.q(false);
                    androidx.compose.ui.Modifier oVarV6 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB6, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC11).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f14 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                    androidx.compose.ui.BiasAlignment gVar6 = androidx.compose.ui.Alignment_Companion.f6623u;
                    d0Var.U(733328855);
                    vVarB = recovered.u.BoxKt.b(gVar6, false, d0Var);
                    d0Var.U(-1323940314);
                    bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                    iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                    h2Var = (h2) d0Var.k(f1.f984p);
                    recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                    kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                    bVarG = androidx.compose.ui.layout.a.g(oVarV6);
                    if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                        e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(kVar);
                    } else {
                        d0Var.g0();
                    }
                    d0Var.f2452x = false;
                    e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                    e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                    e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                    y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                    d0Var.U(613133646);
                    if (z8) {
                        j9 = jVar3.f785b;
                    } else {
                        j9 = jVar3.f787d;
                    }
                    j1 j1VarC12 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                    d0Var.q(false);
                    e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC12).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                    recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                    oVar5 = oVar4;
                    z9 = z8;
                    jVar4 = jVar3;
                    mVar5 = mVar4;
                } else {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i17 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i10 & 8) != 0) {
                            d0Var.U(999008085);
                            long j1112 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                            long j1113 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                            jVar2 = new androidx.compose.material3.j(j1112, j1113, j1112, recovered.s0.AndroidxComposeUiGraphics.b(j1113, 0.38f));
                            d0Var.q(false);
                            i11 &= -7169;
                        }
                        if (i14 != 0) {
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == l.f2533s) {
                                objA = new kotlinx.coroutines.sync.MutexImpl();
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                        } else {
                            mVar4 = mVar3;
                        }
                        jVar3 = jVar2;
                        oVar4 = oVar3;
                    } else {
                        if (i17 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i10 & 8) != 0) {
                            d0Var.U(999008085);
                            long j1114 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                            long j1115 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                            jVar2 = new androidx.compose.material3.j(j1114, j1115, j1114, recovered.s0.AndroidxComposeUiGraphics.b(j1115, 0.38f));
                            d0Var.q(false);
                            i11 &= -7169;
                        }
                        if (i14 != 0) {
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == l.f2533s) {
                                objA = new kotlinx.coroutines.sync.MutexImpl();
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                        } else {
                            mVar4 = mVar3;
                        }
                        jVar3 = jVar2;
                        oVar4 = oVar3;
                    }
                    d0Var.r();
                    t2 t2Var7 = androidx.compose.material3.p.f806a;
                    androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                    androidx.compose.ui.Modifier oVarM7 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                    float f15 = b0.f.f2045b;
                    androidx.compose.ui.Modifier oVarB7 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM7, f15), androidx.compose.material3.v.a(5, d0Var));
                    jVar3.getClass();
                    d0Var.U(1876083926);
                    if (z8) {
                        j5 = jVar3.f784a;
                    } else {
                        j5 = jVar3.f786c;
                    }
                    j1 j1VarC13 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                    d0Var.q(false);
                    androidx.compose.ui.Modifier oVarV7 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB7, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC13).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f15 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                    androidx.compose.ui.BiasAlignment gVar7 = androidx.compose.ui.Alignment_Companion.f6623u;
                    d0Var.U(733328855);
                    vVarB = recovered.u.BoxKt.b(gVar7, false, d0Var);
                    d0Var.U(-1323940314);
                    bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                    iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                    h2Var = (h2) d0Var.k(f1.f984p);
                    recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                    kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                    bVarG = androidx.compose.ui.layout.a.g(oVarV7);
                    if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                        e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(kVar);
                    } else {
                        d0Var.g0();
                    }
                    d0Var.f2452x = false;
                    e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                    e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                    e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                    y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                    d0Var.U(613133646);
                    if (z8) {
                        j9 = jVar3.f785b;
                    } else {
                        j9 = jVar3.f787d;
                    }
                    j1 j1VarC14 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                    d0Var.q(false);
                    e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC14).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                    recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                    oVar5 = oVar4;
                    z9 = z8;
                    jVar4 = jVar3;
                    mVar5 = mVar4;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new androidx.compose.material3.k(aVar, oVar5, z9, jVar4, mVar5, eVar, i9, i10);
            }
            i11 |= 384;
            z8 = z;
            if ((i9 & 7168) == 0) {
                if ((i10 & 8) == 0) {
                    jVar2 = jVar;
                    if (d0Var.e(jVar2)) {
                    }
                    i11 |= i18;
                } else {
                    jVar2 = jVar;
                }
                i11 |= i18;
            } else {
                jVar2 = jVar;
            }
            i14 = i10 & 16;
            if (i14 != 0) {
                if ((57344 & i9) == 0) {
                    mVar3 = mVar;
                    if (d0Var.e(mVar3)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i11 |= i15;
                }
                if ((i10 & 32) != 0) {
                    if ((458752 & i9) == 0) {
                        if (d0Var.g(eVar)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                    }
                    if ((374491 & i11) == 74898) {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i17 != 0) {
                                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar3 = oVar2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i10 & 8) != 0) {
                                d0Var.U(999008085);
                                long j1116 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                                long j1117 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                                jVar2 = new androidx.compose.material3.j(j1116, j1117, j1116, recovered.s0.AndroidxComposeUiGraphics.b(j1117, 0.38f));
                                d0Var.q(false);
                                i11 &= -7169;
                            }
                            if (i14 != 0) {
                                d0Var.U(-492369756);
                                objA = d0Var.A();
                                if (objA == l.f2533s) {
                                    objA = new kotlinx.coroutines.sync.MutexImpl();
                                    d0Var.e0(objA);
                                }
                                d0Var.q(false);
                                mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                            } else {
                                mVar4 = mVar3;
                            }
                            jVar3 = jVar2;
                            oVar4 = oVar3;
                        } else {
                            if (i17 != 0) {
                                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar3 = oVar2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i10 & 8) != 0) {
                                d0Var.U(999008085);
                                long j1118 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                                long j1119 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                                jVar2 = new androidx.compose.material3.j(j1118, j1119, j1118, recovered.s0.AndroidxComposeUiGraphics.b(j1119, 0.38f));
                                d0Var.q(false);
                                i11 &= -7169;
                            }
                            if (i14 != 0) {
                                d0Var.U(-492369756);
                                objA = d0Var.A();
                                if (objA == l.f2533s) {
                                    objA = new kotlinx.coroutines.sync.MutexImpl();
                                    d0Var.e0(objA);
                                }
                                d0Var.q(false);
                                mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                            } else {
                                mVar4 = mVar3;
                            }
                            jVar3 = jVar2;
                            oVar4 = oVar3;
                        }
                        d0Var.r();
                        t2 t2Var8 = androidx.compose.material3.p.f806a;
                        androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                        androidx.compose.ui.Modifier oVarM8 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                        float f16 = b0.f.f2045b;
                        androidx.compose.ui.Modifier oVarB8 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM8, f16), androidx.compose.material3.v.a(5, d0Var));
                        jVar3.getClass();
                        d0Var.U(1876083926);
                        if (z8) {
                            j5 = jVar3.f784a;
                        } else {
                            j5 = jVar3.f786c;
                        }
                        j1 j1VarC15 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                        d0Var.q(false);
                        androidx.compose.ui.Modifier oVarV8 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB8, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC15).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f16 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                        androidx.compose.ui.BiasAlignment gVar8 = androidx.compose.ui.Alignment_Companion.f6623u;
                        d0Var.U(733328855);
                        vVarB = recovered.u.BoxKt.b(gVar8, false, d0Var);
                        d0Var.U(-1323940314);
                        bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                        iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                        h2Var = (h2) d0Var.k(f1.f984p);
                        recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                        kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                        bVarG = androidx.compose.ui.layout.a.g(oVarV8);
                        if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                            e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(kVar);
                        } else {
                            d0Var.g0();
                        }
                        d0Var.f2452x = false;
                        e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                        e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                        e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                        y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                        d0Var.U(613133646);
                        if (z8) {
                            j9 = jVar3.f785b;
                        } else {
                            j9 = jVar3.f787d;
                        }
                        j1 j1VarC16 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                        d0Var.q(false);
                        e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC16).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                        recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                        oVar5 = oVar4;
                        z9 = z8;
                        jVar4 = jVar3;
                        mVar5 = mVar4;
                    } else {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i17 != 0) {
                                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar3 = oVar2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i10 & 8) != 0) {
                                d0Var.U(999008085);
                                long j11110 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                                long j11111 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                                jVar2 = new androidx.compose.material3.j(j11110, j11111, j11110, recovered.s0.AndroidxComposeUiGraphics.b(j11111, 0.38f));
                                d0Var.q(false);
                                i11 &= -7169;
                            }
                            if (i14 != 0) {
                                d0Var.U(-492369756);
                                objA = d0Var.A();
                                if (objA == l.f2533s) {
                                    objA = new kotlinx.coroutines.sync.MutexImpl();
                                    d0Var.e0(objA);
                                }
                                d0Var.q(false);
                                mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                            } else {
                                mVar4 = mVar3;
                            }
                            jVar3 = jVar2;
                            oVar4 = oVar3;
                        } else {
                            if (i17 != 0) {
                                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar3 = oVar2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i10 & 8) != 0) {
                                d0Var.U(999008085);
                                long j11112 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                                long j11113 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                                jVar2 = new androidx.compose.material3.j(j11112, j11113, j11112, recovered.s0.AndroidxComposeUiGraphics.b(j11113, 0.38f));
                                d0Var.q(false);
                                i11 &= -7169;
                            }
                            if (i14 != 0) {
                                d0Var.U(-492369756);
                                objA = d0Var.A();
                                if (objA == l.f2533s) {
                                    objA = new kotlinx.coroutines.sync.MutexImpl();
                                    d0Var.e0(objA);
                                }
                                d0Var.q(false);
                                mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                            } else {
                                mVar4 = mVar3;
                            }
                            jVar3 = jVar2;
                            oVar4 = oVar3;
                        }
                        d0Var.r();
                        t2 t2Var9 = androidx.compose.material3.p.f806a;
                        androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                        androidx.compose.ui.Modifier oVarM9 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                        float f17 = b0.f.f2045b;
                        androidx.compose.ui.Modifier oVarB9 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM9, f17), androidx.compose.material3.v.a(5, d0Var));
                        jVar3.getClass();
                        d0Var.U(1876083926);
                        if (z8) {
                            j5 = jVar3.f784a;
                        } else {
                            j5 = jVar3.f786c;
                        }
                        j1 j1VarC17 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                        d0Var.q(false);
                        androidx.compose.ui.Modifier oVarV9 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB9, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC17).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f17 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                        androidx.compose.ui.BiasAlignment gVar9 = androidx.compose.ui.Alignment_Companion.f6623u;
                        d0Var.U(733328855);
                        vVarB = recovered.u.BoxKt.b(gVar9, false, d0Var);
                        d0Var.U(-1323940314);
                        bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                        iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                        h2Var = (h2) d0Var.k(f1.f984p);
                        recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                        kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                        bVarG = androidx.compose.ui.layout.a.g(oVarV9);
                        if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                            e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(kVar);
                        } else {
                            d0Var.g0();
                        }
                        d0Var.f2452x = false;
                        e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                        e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                        e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                        y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                        d0Var.U(613133646);
                        if (z8) {
                            j9 = jVar3.f785b;
                        } else {
                            j9 = jVar3.f787d;
                        }
                        j1 j1VarC18 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                        d0Var.q(false);
                        e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC18).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                        recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                        oVar5 = oVar4;
                        z9 = z8;
                        jVar4 = jVar3;
                        mVar5 = mVar4;
                    }
                    u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new androidx.compose.material3.k(aVar, oVar5, z9, jVar4, mVar5, eVar, i9, i10);
                }
                i16 = 196608;
                i11 |= i16;
                if ((374491 & i11) == 74898) {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i17 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i10 & 8) != 0) {
                            d0Var.U(999008085);
                            long j11114 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                            long j11115 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                            jVar2 = new androidx.compose.material3.j(j11114, j11115, j11114, recovered.s0.AndroidxComposeUiGraphics.b(j11115, 0.38f));
                            d0Var.q(false);
                            i11 &= -7169;
                        }
                        if (i14 != 0) {
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == l.f2533s) {
                                objA = new kotlinx.coroutines.sync.MutexImpl();
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                        } else {
                            mVar4 = mVar3;
                        }
                        jVar3 = jVar2;
                        oVar4 = oVar3;
                    } else {
                        if (i17 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i10 & 8) != 0) {
                            d0Var.U(999008085);
                            long j11116 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                            long j11117 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                            jVar2 = new androidx.compose.material3.j(j11116, j11117, j11116, recovered.s0.AndroidxComposeUiGraphics.b(j11117, 0.38f));
                            d0Var.q(false);
                            i11 &= -7169;
                        }
                        if (i14 != 0) {
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == l.f2533s) {
                                objA = new kotlinx.coroutines.sync.MutexImpl();
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                        } else {
                            mVar4 = mVar3;
                        }
                        jVar3 = jVar2;
                        oVar4 = oVar3;
                    }
                    d0Var.r();
                    t2 t2Var10 = androidx.compose.material3.p.f806a;
                    androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                    androidx.compose.ui.Modifier oVarM10 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                    float f18 = b0.f.f2045b;
                    androidx.compose.ui.Modifier oVarB10 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM10, f18), androidx.compose.material3.v.a(5, d0Var));
                    jVar3.getClass();
                    d0Var.U(1876083926);
                    if (z8) {
                        j5 = jVar3.f784a;
                    } else {
                        j5 = jVar3.f786c;
                    }
                    j1 j1VarC19 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                    d0Var.q(false);
                    androidx.compose.ui.Modifier oVarV10 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB10, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC19).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f18 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                    androidx.compose.ui.BiasAlignment gVar10 = androidx.compose.ui.Alignment_Companion.f6623u;
                    d0Var.U(733328855);
                    vVarB = recovered.u.BoxKt.b(gVar10, false, d0Var);
                    d0Var.U(-1323940314);
                    bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                    iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                    h2Var = (h2) d0Var.k(f1.f984p);
                    recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                    kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                    bVarG = androidx.compose.ui.layout.a.g(oVarV10);
                    if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                        e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(kVar);
                    } else {
                        d0Var.g0();
                    }
                    d0Var.f2452x = false;
                    e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                    e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                    e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                    y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                    d0Var.U(613133646);
                    if (z8) {
                        j9 = jVar3.f785b;
                    } else {
                        j9 = jVar3.f787d;
                    }
                    j1 j1VarC110 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                    d0Var.q(false);
                    e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC110).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                    recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                    oVar5 = oVar4;
                    z9 = z8;
                    jVar4 = jVar3;
                    mVar5 = mVar4;
                } else {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i17 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i10 & 8) != 0) {
                            d0Var.U(999008085);
                            long j11118 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                            long j11119 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                            jVar2 = new androidx.compose.material3.j(j11118, j11119, j11118, recovered.s0.AndroidxComposeUiGraphics.b(j11119, 0.38f));
                            d0Var.q(false);
                            i11 &= -7169;
                        }
                        if (i14 != 0) {
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == l.f2533s) {
                                objA = new kotlinx.coroutines.sync.MutexImpl();
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                        } else {
                            mVar4 = mVar3;
                        }
                        jVar3 = jVar2;
                        oVar4 = oVar3;
                    } else {
                        if (i17 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i10 & 8) != 0) {
                            d0Var.U(999008085);
                            long j111110 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                            long j111111 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                            jVar2 = new androidx.compose.material3.j(j111110, j111111, j111110, recovered.s0.AndroidxComposeUiGraphics.b(j111111, 0.38f));
                            d0Var.q(false);
                            i11 &= -7169;
                        }
                        if (i14 != 0) {
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == l.f2533s) {
                                objA = new kotlinx.coroutines.sync.MutexImpl();
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                        } else {
                            mVar4 = mVar3;
                        }
                        jVar3 = jVar2;
                        oVar4 = oVar3;
                    }
                    d0Var.r();
                    t2 t2Var11 = androidx.compose.material3.p.f806a;
                    androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                    androidx.compose.ui.Modifier oVarM11 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                    float f19 = b0.f.f2045b;
                    androidx.compose.ui.Modifier oVarB11 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM11, f19), androidx.compose.material3.v.a(5, d0Var));
                    jVar3.getClass();
                    d0Var.U(1876083926);
                    if (z8) {
                        j5 = jVar3.f784a;
                    } else {
                        j5 = jVar3.f786c;
                    }
                    j1 j1VarC111 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                    d0Var.q(false);
                    androidx.compose.ui.Modifier oVarV11 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB11, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC111).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f19 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                    androidx.compose.ui.BiasAlignment gVar11 = androidx.compose.ui.Alignment_Companion.f6623u;
                    d0Var.U(733328855);
                    vVarB = recovered.u.BoxKt.b(gVar11, false, d0Var);
                    d0Var.U(-1323940314);
                    bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                    iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                    h2Var = (h2) d0Var.k(f1.f984p);
                    recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                    kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                    bVarG = androidx.compose.ui.layout.a.g(oVarV11);
                    if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                        e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(kVar);
                    } else {
                        d0Var.g0();
                    }
                    d0Var.f2452x = false;
                    e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                    e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                    e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                    y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                    d0Var.U(613133646);
                    if (z8) {
                        j9 = jVar3.f785b;
                    } else {
                        j9 = jVar3.f787d;
                    }
                    j1 j1VarC112 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                    d0Var.q(false);
                    e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC112).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                    recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                    oVar5 = oVar4;
                    z9 = z8;
                    jVar4 = jVar3;
                    mVar5 = mVar4;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new androidx.compose.material3.k(aVar, oVar5, z9, jVar4, mVar5, eVar, i9, i10);
            }
            i11 |= 24576;
            mVar3 = mVar;
            if ((i10 & 32) != 0) {
                if ((458752 & i9) == 0) {
                    if (d0Var.g(eVar)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                }
                if ((374491 & i11) == 74898) {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i17 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i10 & 8) != 0) {
                            d0Var.U(999008085);
                            long j111112 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                            long j111113 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                            jVar2 = new androidx.compose.material3.j(j111112, j111113, j111112, recovered.s0.AndroidxComposeUiGraphics.b(j111113, 0.38f));
                            d0Var.q(false);
                            i11 &= -7169;
                        }
                        if (i14 != 0) {
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == l.f2533s) {
                                objA = new kotlinx.coroutines.sync.MutexImpl();
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                        } else {
                            mVar4 = mVar3;
                        }
                        jVar3 = jVar2;
                        oVar4 = oVar3;
                    } else {
                        if (i17 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i10 & 8) != 0) {
                            d0Var.U(999008085);
                            long j111114 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                            long j111115 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                            jVar2 = new androidx.compose.material3.j(j111114, j111115, j111114, recovered.s0.AndroidxComposeUiGraphics.b(j111115, 0.38f));
                            d0Var.q(false);
                            i11 &= -7169;
                        }
                        if (i14 != 0) {
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == l.f2533s) {
                                objA = new kotlinx.coroutines.sync.MutexImpl();
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                        } else {
                            mVar4 = mVar3;
                        }
                        jVar3 = jVar2;
                        oVar4 = oVar3;
                    }
                    d0Var.r();
                    t2 t2Var12 = androidx.compose.material3.p.f806a;
                    androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                    androidx.compose.ui.Modifier oVarM12 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                    float f110 = b0.f.f2045b;
                    androidx.compose.ui.Modifier oVarB12 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM12, f110), androidx.compose.material3.v.a(5, d0Var));
                    jVar3.getClass();
                    d0Var.U(1876083926);
                    if (z8) {
                        j5 = jVar3.f784a;
                    } else {
                        j5 = jVar3.f786c;
                    }
                    j1 j1VarC113 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                    d0Var.q(false);
                    androidx.compose.ui.Modifier oVarV12 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB12, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC113).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f110 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                    androidx.compose.ui.BiasAlignment gVar12 = androidx.compose.ui.Alignment_Companion.f6623u;
                    d0Var.U(733328855);
                    vVarB = recovered.u.BoxKt.b(gVar12, false, d0Var);
                    d0Var.U(-1323940314);
                    bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                    iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                    h2Var = (h2) d0Var.k(f1.f984p);
                    recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                    kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                    bVarG = androidx.compose.ui.layout.a.g(oVarV12);
                    if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                        e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(kVar);
                    } else {
                        d0Var.g0();
                    }
                    d0Var.f2452x = false;
                    e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                    e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                    e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                    y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                    d0Var.U(613133646);
                    if (z8) {
                        j9 = jVar3.f785b;
                    } else {
                        j9 = jVar3.f787d;
                    }
                    j1 j1VarC114 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                    d0Var.q(false);
                    e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC114).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                    recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                    oVar5 = oVar4;
                    z9 = z8;
                    jVar4 = jVar3;
                    mVar5 = mVar4;
                } else {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i17 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i10 & 8) != 0) {
                            d0Var.U(999008085);
                            long j111116 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                            long j111117 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                            jVar2 = new androidx.compose.material3.j(j111116, j111117, j111116, recovered.s0.AndroidxComposeUiGraphics.b(j111117, 0.38f));
                            d0Var.q(false);
                            i11 &= -7169;
                        }
                        if (i14 != 0) {
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == l.f2533s) {
                                objA = new kotlinx.coroutines.sync.MutexImpl();
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                        } else {
                            mVar4 = mVar3;
                        }
                        jVar3 = jVar2;
                        oVar4 = oVar3;
                    } else {
                        if (i17 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i10 & 8) != 0) {
                            d0Var.U(999008085);
                            long j111118 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                            long j111119 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                            jVar2 = new androidx.compose.material3.j(j111118, j111119, j111118, recovered.s0.AndroidxComposeUiGraphics.b(j111119, 0.38f));
                            d0Var.q(false);
                            i11 &= -7169;
                        }
                        if (i14 != 0) {
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == l.f2533s) {
                                objA = new kotlinx.coroutines.sync.MutexImpl();
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                        } else {
                            mVar4 = mVar3;
                        }
                        jVar3 = jVar2;
                        oVar4 = oVar3;
                    }
                    d0Var.r();
                    t2 t2Var13 = androidx.compose.material3.p.f806a;
                    androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                    androidx.compose.ui.Modifier oVarM13 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                    float f111 = b0.f.f2045b;
                    androidx.compose.ui.Modifier oVarB13 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM13, f111), androidx.compose.material3.v.a(5, d0Var));
                    jVar3.getClass();
                    d0Var.U(1876083926);
                    if (z8) {
                        j5 = jVar3.f784a;
                    } else {
                        j5 = jVar3.f786c;
                    }
                    j1 j1VarC115 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                    d0Var.q(false);
                    androidx.compose.ui.Modifier oVarV13 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB13, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC115).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f111 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                    androidx.compose.ui.BiasAlignment gVar13 = androidx.compose.ui.Alignment_Companion.f6623u;
                    d0Var.U(733328855);
                    vVarB = recovered.u.BoxKt.b(gVar13, false, d0Var);
                    d0Var.U(-1323940314);
                    bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                    iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                    h2Var = (h2) d0Var.k(f1.f984p);
                    recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                    kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                    bVarG = androidx.compose.ui.layout.a.g(oVarV13);
                    if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                        e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(kVar);
                    } else {
                        d0Var.g0();
                    }
                    d0Var.f2452x = false;
                    e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                    e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                    e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                    y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                    d0Var.U(613133646);
                    if (z8) {
                        j9 = jVar3.f785b;
                    } else {
                        j9 = jVar3.f787d;
                    }
                    j1 j1VarC116 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                    d0Var.q(false);
                    e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC116).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                    recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                    oVar5 = oVar4;
                    z9 = z8;
                    jVar4 = jVar3;
                    mVar5 = mVar4;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new androidx.compose.material3.k(aVar, oVar5, z9, jVar4, mVar5, eVar, i9, i10);
            }
            i16 = 196608;
            i11 |= i16;
            if ((374491 & i11) == 74898) {
                d0Var.R();
                if ((i9 & 1) != 0) {
                    if (i17 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i10 & 8) != 0) {
                        d0Var.U(999008085);
                        long j1111110 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                        long j1111111 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                        jVar2 = new androidx.compose.material3.j(j1111110, j1111111, j1111110, recovered.s0.AndroidxComposeUiGraphics.b(j1111111, 0.38f));
                        d0Var.q(false);
                        i11 &= -7169;
                    }
                    if (i14 != 0) {
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == l.f2533s) {
                            objA = new kotlinx.coroutines.sync.MutexImpl();
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                    } else {
                        mVar4 = mVar3;
                    }
                    jVar3 = jVar2;
                    oVar4 = oVar3;
                } else {
                    if (i17 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i10 & 8) != 0) {
                        d0Var.U(999008085);
                        long j1111112 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                        long j1111113 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                        jVar2 = new androidx.compose.material3.j(j1111112, j1111113, j1111112, recovered.s0.AndroidxComposeUiGraphics.b(j1111113, 0.38f));
                        d0Var.q(false);
                        i11 &= -7169;
                    }
                    if (i14 != 0) {
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == l.f2533s) {
                            objA = new kotlinx.coroutines.sync.MutexImpl();
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                    } else {
                        mVar4 = mVar3;
                    }
                    jVar3 = jVar2;
                    oVar4 = oVar3;
                }
                d0Var.r();
                t2 t2Var14 = androidx.compose.material3.p.f806a;
                androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                androidx.compose.ui.Modifier oVarM14 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                float f112 = b0.f.f2045b;
                androidx.compose.ui.Modifier oVarB14 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM14, f112), androidx.compose.material3.v.a(5, d0Var));
                jVar3.getClass();
                d0Var.U(1876083926);
                if (z8) {
                    j5 = jVar3.f784a;
                } else {
                    j5 = jVar3.f786c;
                }
                j1 j1VarC117 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                d0Var.q(false);
                androidx.compose.ui.Modifier oVarV14 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB14, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC117).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f112 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                androidx.compose.ui.BiasAlignment gVar14 = androidx.compose.ui.Alignment_Companion.f6623u;
                d0Var.U(733328855);
                vVarB = recovered.u.BoxKt.b(gVar14, false, d0Var);
                d0Var.U(-1323940314);
                bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                h2Var = (h2) d0Var.k(f1.f984p);
                recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                bVarG = androidx.compose.ui.layout.a.g(oVarV14);
                if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                    e0.w();
                    throw null;
                }
                d0Var.W();
                if (d0Var.L) {
                    d0Var.l(kVar);
                } else {
                    d0Var.g0();
                }
                d0Var.f2452x = false;
                e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                d0Var.U(613133646);
                if (z8) {
                    j9 = jVar3.f785b;
                } else {
                    j9 = jVar3.f787d;
                }
                j1 j1VarC118 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                d0Var.q(false);
                e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC118).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                oVar5 = oVar4;
                z9 = z8;
                jVar4 = jVar3;
                mVar5 = mVar4;
            } else {
                d0Var.R();
                if ((i9 & 1) != 0) {
                    if (i17 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i10 & 8) != 0) {
                        d0Var.U(999008085);
                        long j1111114 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                        long j1111115 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                        jVar2 = new androidx.compose.material3.j(j1111114, j1111115, j1111114, recovered.s0.AndroidxComposeUiGraphics.b(j1111115, 0.38f));
                        d0Var.q(false);
                        i11 &= -7169;
                    }
                    if (i14 != 0) {
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == l.f2533s) {
                            objA = new kotlinx.coroutines.sync.MutexImpl();
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                    } else {
                        mVar4 = mVar3;
                    }
                    jVar3 = jVar2;
                    oVar4 = oVar3;
                } else {
                    if (i17 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i10 & 8) != 0) {
                        d0Var.U(999008085);
                        long j1111116 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                        long j1111117 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                        jVar2 = new androidx.compose.material3.j(j1111116, j1111117, j1111116, recovered.s0.AndroidxComposeUiGraphics.b(j1111117, 0.38f));
                        d0Var.q(false);
                        i11 &= -7169;
                    }
                    if (i14 != 0) {
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == l.f2533s) {
                            objA = new kotlinx.coroutines.sync.MutexImpl();
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                    } else {
                        mVar4 = mVar3;
                    }
                    jVar3 = jVar2;
                    oVar4 = oVar3;
                }
                d0Var.r();
                t2 t2Var15 = androidx.compose.material3.p.f806a;
                androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                androidx.compose.ui.Modifier oVarM15 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                float f113 = b0.f.f2045b;
                androidx.compose.ui.Modifier oVarB15 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM15, f113), androidx.compose.material3.v.a(5, d0Var));
                jVar3.getClass();
                d0Var.U(1876083926);
                if (z8) {
                    j5 = jVar3.f784a;
                } else {
                    j5 = jVar3.f786c;
                }
                j1 j1VarC119 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                d0Var.q(false);
                androidx.compose.ui.Modifier oVarV15 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB15, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC119).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f113 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                androidx.compose.ui.BiasAlignment gVar15 = androidx.compose.ui.Alignment_Companion.f6623u;
                d0Var.U(733328855);
                vVarB = recovered.u.BoxKt.b(gVar15, false, d0Var);
                d0Var.U(-1323940314);
                bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                h2Var = (h2) d0Var.k(f1.f984p);
                recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                bVarG = androidx.compose.ui.layout.a.g(oVarV15);
                if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                    e0.w();
                    throw null;
                }
                d0Var.W();
                if (d0Var.L) {
                    d0Var.l(kVar);
                } else {
                    d0Var.g0();
                }
                d0Var.f2452x = false;
                e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                d0Var.U(613133646);
                if (z8) {
                    j9 = jVar3.f785b;
                } else {
                    j9 = jVar3.f787d;
                }
                j1 j1VarC1110 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                d0Var.q(false);
                e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC1110).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                oVar5 = oVar4;
                z9 = z8;
                jVar4 = jVar3;
                mVar5 = mVar4;
            }
            u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new androidx.compose.material3.k(aVar, oVar5, z9, jVar4, mVar5, eVar, i9, i10);
        }
        i11 |= 48;
        oVar2 = oVar;
        i12 = i10 & 4;
        if (i12 != 0) {
            if ((i9 & 896) == 0) {
                z8 = z;
                if (d0Var.f(z8)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i11 |= i13;
            }
            if ((i9 & 7168) == 0) {
                if ((i10 & 8) == 0) {
                    jVar2 = jVar;
                    if (d0Var.e(jVar2)) {
                    }
                    i11 |= i18;
                } else {
                    jVar2 = jVar;
                }
                i11 |= i18;
            } else {
                jVar2 = jVar;
            }
            i14 = i10 & 16;
            if (i14 != 0) {
                if ((57344 & i9) == 0) {
                    mVar3 = mVar;
                    if (d0Var.e(mVar3)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i11 |= i15;
                }
                if ((i10 & 32) != 0) {
                    if ((458752 & i9) == 0) {
                        if (d0Var.g(eVar)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                    }
                    if ((374491 & i11) == 74898) {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i17 != 0) {
                                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar3 = oVar2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i10 & 8) != 0) {
                                d0Var.U(999008085);
                                long j1111118 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                                long j1111119 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                                jVar2 = new androidx.compose.material3.j(j1111118, j1111119, j1111118, recovered.s0.AndroidxComposeUiGraphics.b(j1111119, 0.38f));
                                d0Var.q(false);
                                i11 &= -7169;
                            }
                            if (i14 != 0) {
                                d0Var.U(-492369756);
                                objA = d0Var.A();
                                if (objA == l.f2533s) {
                                    objA = new kotlinx.coroutines.sync.MutexImpl();
                                    d0Var.e0(objA);
                                }
                                d0Var.q(false);
                                mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                            } else {
                                mVar4 = mVar3;
                            }
                            jVar3 = jVar2;
                            oVar4 = oVar3;
                        } else {
                            if (i17 != 0) {
                                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar3 = oVar2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i10 & 8) != 0) {
                                d0Var.U(999008085);
                                long j11111110 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                                long j11111111 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                                jVar2 = new androidx.compose.material3.j(j11111110, j11111111, j11111110, recovered.s0.AndroidxComposeUiGraphics.b(j11111111, 0.38f));
                                d0Var.q(false);
                                i11 &= -7169;
                            }
                            if (i14 != 0) {
                                d0Var.U(-492369756);
                                objA = d0Var.A();
                                if (objA == l.f2533s) {
                                    objA = new kotlinx.coroutines.sync.MutexImpl();
                                    d0Var.e0(objA);
                                }
                                d0Var.q(false);
                                mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                            } else {
                                mVar4 = mVar3;
                            }
                            jVar3 = jVar2;
                            oVar4 = oVar3;
                        }
                        d0Var.r();
                        t2 t2Var16 = androidx.compose.material3.p.f806a;
                        androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                        androidx.compose.ui.Modifier oVarM16 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                        float f114 = b0.f.f2045b;
                        androidx.compose.ui.Modifier oVarB16 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM16, f114), androidx.compose.material3.v.a(5, d0Var));
                        jVar3.getClass();
                        d0Var.U(1876083926);
                        if (z8) {
                            j5 = jVar3.f784a;
                        } else {
                            j5 = jVar3.f786c;
                        }
                        j1 j1VarC1111 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                        d0Var.q(false);
                        androidx.compose.ui.Modifier oVarV16 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB16, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC1111).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f114 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                        androidx.compose.ui.BiasAlignment gVar16 = androidx.compose.ui.Alignment_Companion.f6623u;
                        d0Var.U(733328855);
                        vVarB = recovered.u.BoxKt.b(gVar16, false, d0Var);
                        d0Var.U(-1323940314);
                        bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                        iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                        h2Var = (h2) d0Var.k(f1.f984p);
                        recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                        kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                        bVarG = androidx.compose.ui.layout.a.g(oVarV16);
                        if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                            e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(kVar);
                        } else {
                            d0Var.g0();
                        }
                        d0Var.f2452x = false;
                        e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                        e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                        e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                        y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                        d0Var.U(613133646);
                        if (z8) {
                            j9 = jVar3.f785b;
                        } else {
                            j9 = jVar3.f787d;
                        }
                        j1 j1VarC1112 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                        d0Var.q(false);
                        e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC1112).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                        recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                        oVar5 = oVar4;
                        z9 = z8;
                        jVar4 = jVar3;
                        mVar5 = mVar4;
                    } else {
                        d0Var.R();
                        if ((i9 & 1) != 0) {
                            if (i17 != 0) {
                                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar3 = oVar2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i10 & 8) != 0) {
                                d0Var.U(999008085);
                                long j11111112 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                                long j11111113 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                                jVar2 = new androidx.compose.material3.j(j11111112, j11111113, j11111112, recovered.s0.AndroidxComposeUiGraphics.b(j11111113, 0.38f));
                                d0Var.q(false);
                                i11 &= -7169;
                            }
                            if (i14 != 0) {
                                d0Var.U(-492369756);
                                objA = d0Var.A();
                                if (objA == l.f2533s) {
                                    objA = new kotlinx.coroutines.sync.MutexImpl();
                                    d0Var.e0(objA);
                                }
                                d0Var.q(false);
                                mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                            } else {
                                mVar4 = mVar3;
                            }
                            jVar3 = jVar2;
                            oVar4 = oVar3;
                        } else {
                            if (i17 != 0) {
                                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar3 = oVar2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i10 & 8) != 0) {
                                d0Var.U(999008085);
                                long j11111114 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                                long j11111115 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                                jVar2 = new androidx.compose.material3.j(j11111114, j11111115, j11111114, recovered.s0.AndroidxComposeUiGraphics.b(j11111115, 0.38f));
                                d0Var.q(false);
                                i11 &= -7169;
                            }
                            if (i14 != 0) {
                                d0Var.U(-492369756);
                                objA = d0Var.A();
                                if (objA == l.f2533s) {
                                    objA = new kotlinx.coroutines.sync.MutexImpl();
                                    d0Var.e0(objA);
                                }
                                d0Var.q(false);
                                mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                            } else {
                                mVar4 = mVar3;
                            }
                            jVar3 = jVar2;
                            oVar4 = oVar3;
                        }
                        d0Var.r();
                        t2 t2Var17 = androidx.compose.material3.p.f806a;
                        androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                        androidx.compose.ui.Modifier oVarM17 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                        float f115 = b0.f.f2045b;
                        androidx.compose.ui.Modifier oVarB17 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM17, f115), androidx.compose.material3.v.a(5, d0Var));
                        jVar3.getClass();
                        d0Var.U(1876083926);
                        if (z8) {
                            j5 = jVar3.f784a;
                        } else {
                            j5 = jVar3.f786c;
                        }
                        j1 j1VarC1113 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                        d0Var.q(false);
                        androidx.compose.ui.Modifier oVarV17 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB17, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC1113).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f115 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                        androidx.compose.ui.BiasAlignment gVar17 = androidx.compose.ui.Alignment_Companion.f6623u;
                        d0Var.U(733328855);
                        vVarB = recovered.u.BoxKt.b(gVar17, false, d0Var);
                        d0Var.U(-1323940314);
                        bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                        iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                        h2Var = (h2) d0Var.k(f1.f984p);
                        recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                        kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                        bVarG = androidx.compose.ui.layout.a.g(oVarV17);
                        if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                            e0.w();
                            throw null;
                        }
                        d0Var.W();
                        if (d0Var.L) {
                            d0Var.l(kVar);
                        } else {
                            d0Var.g0();
                        }
                        d0Var.f2452x = false;
                        e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                        e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                        e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                        y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                        d0Var.U(613133646);
                        if (z8) {
                            j9 = jVar3.f785b;
                        } else {
                            j9 = jVar3.f787d;
                        }
                        j1 j1VarC1114 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                        d0Var.q(false);
                        e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC1114).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                        recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                        oVar5 = oVar4;
                        z9 = z8;
                        jVar4 = jVar3;
                        mVar5 = mVar4;
                    }
                    u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new androidx.compose.material3.k(aVar, oVar5, z9, jVar4, mVar5, eVar, i9, i10);
                }
                i16 = 196608;
                i11 |= i16;
                if ((374491 & i11) == 74898) {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i17 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i10 & 8) != 0) {
                            d0Var.U(999008085);
                            long j11111116 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                            long j11111117 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                            jVar2 = new androidx.compose.material3.j(j11111116, j11111117, j11111116, recovered.s0.AndroidxComposeUiGraphics.b(j11111117, 0.38f));
                            d0Var.q(false);
                            i11 &= -7169;
                        }
                        if (i14 != 0) {
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == l.f2533s) {
                                objA = new kotlinx.coroutines.sync.MutexImpl();
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                        } else {
                            mVar4 = mVar3;
                        }
                        jVar3 = jVar2;
                        oVar4 = oVar3;
                    } else {
                        if (i17 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i10 & 8) != 0) {
                            d0Var.U(999008085);
                            long j11111118 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                            long j11111119 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                            jVar2 = new androidx.compose.material3.j(j11111118, j11111119, j11111118, recovered.s0.AndroidxComposeUiGraphics.b(j11111119, 0.38f));
                            d0Var.q(false);
                            i11 &= -7169;
                        }
                        if (i14 != 0) {
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == l.f2533s) {
                                objA = new kotlinx.coroutines.sync.MutexImpl();
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                        } else {
                            mVar4 = mVar3;
                        }
                        jVar3 = jVar2;
                        oVar4 = oVar3;
                    }
                    d0Var.r();
                    t2 t2Var18 = androidx.compose.material3.p.f806a;
                    androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                    androidx.compose.ui.Modifier oVarM18 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                    float f116 = b0.f.f2045b;
                    androidx.compose.ui.Modifier oVarB18 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM18, f116), androidx.compose.material3.v.a(5, d0Var));
                    jVar3.getClass();
                    d0Var.U(1876083926);
                    if (z8) {
                        j5 = jVar3.f784a;
                    } else {
                        j5 = jVar3.f786c;
                    }
                    j1 j1VarC1115 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                    d0Var.q(false);
                    androidx.compose.ui.Modifier oVarV18 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB18, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC1115).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f116 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                    androidx.compose.ui.BiasAlignment gVar18 = androidx.compose.ui.Alignment_Companion.f6623u;
                    d0Var.U(733328855);
                    vVarB = recovered.u.BoxKt.b(gVar18, false, d0Var);
                    d0Var.U(-1323940314);
                    bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                    iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                    h2Var = (h2) d0Var.k(f1.f984p);
                    recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                    kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                    bVarG = androidx.compose.ui.layout.a.g(oVarV18);
                    if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                        e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(kVar);
                    } else {
                        d0Var.g0();
                    }
                    d0Var.f2452x = false;
                    e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                    e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                    e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                    y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                    d0Var.U(613133646);
                    if (z8) {
                        j9 = jVar3.f785b;
                    } else {
                        j9 = jVar3.f787d;
                    }
                    j1 j1VarC1116 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                    d0Var.q(false);
                    e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC1116).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                    recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                    oVar5 = oVar4;
                    z9 = z8;
                    jVar4 = jVar3;
                    mVar5 = mVar4;
                } else {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i17 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i10 & 8) != 0) {
                            d0Var.U(999008085);
                            long j111111110 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                            long j111111111 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                            jVar2 = new androidx.compose.material3.j(j111111110, j111111111, j111111110, recovered.s0.AndroidxComposeUiGraphics.b(j111111111, 0.38f));
                            d0Var.q(false);
                            i11 &= -7169;
                        }
                        if (i14 != 0) {
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == l.f2533s) {
                                objA = new kotlinx.coroutines.sync.MutexImpl();
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                        } else {
                            mVar4 = mVar3;
                        }
                        jVar3 = jVar2;
                        oVar4 = oVar3;
                    } else {
                        if (i17 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i10 & 8) != 0) {
                            d0Var.U(999008085);
                            long j111111112 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                            long j111111113 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                            jVar2 = new androidx.compose.material3.j(j111111112, j111111113, j111111112, recovered.s0.AndroidxComposeUiGraphics.b(j111111113, 0.38f));
                            d0Var.q(false);
                            i11 &= -7169;
                        }
                        if (i14 != 0) {
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == l.f2533s) {
                                objA = new kotlinx.coroutines.sync.MutexImpl();
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                        } else {
                            mVar4 = mVar3;
                        }
                        jVar3 = jVar2;
                        oVar4 = oVar3;
                    }
                    d0Var.r();
                    t2 t2Var19 = androidx.compose.material3.p.f806a;
                    androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                    androidx.compose.ui.Modifier oVarM19 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                    float f117 = b0.f.f2045b;
                    androidx.compose.ui.Modifier oVarB19 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM19, f117), androidx.compose.material3.v.a(5, d0Var));
                    jVar3.getClass();
                    d0Var.U(1876083926);
                    if (z8) {
                        j5 = jVar3.f784a;
                    } else {
                        j5 = jVar3.f786c;
                    }
                    j1 j1VarC1117 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                    d0Var.q(false);
                    androidx.compose.ui.Modifier oVarV19 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB19, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC1117).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f117 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                    androidx.compose.ui.BiasAlignment gVar19 = androidx.compose.ui.Alignment_Companion.f6623u;
                    d0Var.U(733328855);
                    vVarB = recovered.u.BoxKt.b(gVar19, false, d0Var);
                    d0Var.U(-1323940314);
                    bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                    iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                    h2Var = (h2) d0Var.k(f1.f984p);
                    recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                    kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                    bVarG = androidx.compose.ui.layout.a.g(oVarV19);
                    if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                        e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(kVar);
                    } else {
                        d0Var.g0();
                    }
                    d0Var.f2452x = false;
                    e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                    e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                    e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                    y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                    d0Var.U(613133646);
                    if (z8) {
                        j9 = jVar3.f785b;
                    } else {
                        j9 = jVar3.f787d;
                    }
                    j1 j1VarC1118 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                    d0Var.q(false);
                    e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC1118).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                    recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                    oVar5 = oVar4;
                    z9 = z8;
                    jVar4 = jVar3;
                    mVar5 = mVar4;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new androidx.compose.material3.k(aVar, oVar5, z9, jVar4, mVar5, eVar, i9, i10);
            }
            i11 |= 24576;
            mVar3 = mVar;
            if ((i10 & 32) != 0) {
                if ((458752 & i9) == 0) {
                    if (d0Var.g(eVar)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                }
                if ((374491 & i11) == 74898) {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i17 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i10 & 8) != 0) {
                            d0Var.U(999008085);
                            long j111111114 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                            long j111111115 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                            jVar2 = new androidx.compose.material3.j(j111111114, j111111115, j111111114, recovered.s0.AndroidxComposeUiGraphics.b(j111111115, 0.38f));
                            d0Var.q(false);
                            i11 &= -7169;
                        }
                        if (i14 != 0) {
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == l.f2533s) {
                                objA = new kotlinx.coroutines.sync.MutexImpl();
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                        } else {
                            mVar4 = mVar3;
                        }
                        jVar3 = jVar2;
                        oVar4 = oVar3;
                    } else {
                        if (i17 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i10 & 8) != 0) {
                            d0Var.U(999008085);
                            long j111111116 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                            long j111111117 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                            jVar2 = new androidx.compose.material3.j(j111111116, j111111117, j111111116, recovered.s0.AndroidxComposeUiGraphics.b(j111111117, 0.38f));
                            d0Var.q(false);
                            i11 &= -7169;
                        }
                        if (i14 != 0) {
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == l.f2533s) {
                                objA = new kotlinx.coroutines.sync.MutexImpl();
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                        } else {
                            mVar4 = mVar3;
                        }
                        jVar3 = jVar2;
                        oVar4 = oVar3;
                    }
                    d0Var.r();
                    t2 t2Var110 = androidx.compose.material3.p.f806a;
                    androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                    androidx.compose.ui.Modifier oVarM110 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                    float f118 = b0.f.f2045b;
                    androidx.compose.ui.Modifier oVarB110 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM110, f118), androidx.compose.material3.v.a(5, d0Var));
                    jVar3.getClass();
                    d0Var.U(1876083926);
                    if (z8) {
                        j5 = jVar3.f784a;
                    } else {
                        j5 = jVar3.f786c;
                    }
                    j1 j1VarC1119 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                    d0Var.q(false);
                    androidx.compose.ui.Modifier oVarV110 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB110, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC1119).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f118 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                    androidx.compose.ui.BiasAlignment gVar110 = androidx.compose.ui.Alignment_Companion.f6623u;
                    d0Var.U(733328855);
                    vVarB = recovered.u.BoxKt.b(gVar110, false, d0Var);
                    d0Var.U(-1323940314);
                    bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                    iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                    h2Var = (h2) d0Var.k(f1.f984p);
                    recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                    kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                    bVarG = androidx.compose.ui.layout.a.g(oVarV110);
                    if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                        e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(kVar);
                    } else {
                        d0Var.g0();
                    }
                    d0Var.f2452x = false;
                    e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                    e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                    e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                    y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                    d0Var.U(613133646);
                    if (z8) {
                        j9 = jVar3.f785b;
                    } else {
                        j9 = jVar3.f787d;
                    }
                    j1 j1VarC11110 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                    d0Var.q(false);
                    e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC11110).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                    recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                    oVar5 = oVar4;
                    z9 = z8;
                    jVar4 = jVar3;
                    mVar5 = mVar4;
                } else {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i17 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i10 & 8) != 0) {
                            d0Var.U(999008085);
                            long j111111118 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                            long j111111119 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                            jVar2 = new androidx.compose.material3.j(j111111118, j111111119, j111111118, recovered.s0.AndroidxComposeUiGraphics.b(j111111119, 0.38f));
                            d0Var.q(false);
                            i11 &= -7169;
                        }
                        if (i14 != 0) {
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == l.f2533s) {
                                objA = new kotlinx.coroutines.sync.MutexImpl();
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                        } else {
                            mVar4 = mVar3;
                        }
                        jVar3 = jVar2;
                        oVar4 = oVar3;
                    } else {
                        if (i17 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i10 & 8) != 0) {
                            d0Var.U(999008085);
                            long j1111111110 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                            long j1111111111 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                            jVar2 = new androidx.compose.material3.j(j1111111110, j1111111111, j1111111110, recovered.s0.AndroidxComposeUiGraphics.b(j1111111111, 0.38f));
                            d0Var.q(false);
                            i11 &= -7169;
                        }
                        if (i14 != 0) {
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == l.f2533s) {
                                objA = new kotlinx.coroutines.sync.MutexImpl();
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                        } else {
                            mVar4 = mVar3;
                        }
                        jVar3 = jVar2;
                        oVar4 = oVar3;
                    }
                    d0Var.r();
                    t2 t2Var111 = androidx.compose.material3.p.f806a;
                    androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                    androidx.compose.ui.Modifier oVarM111 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                    float f119 = b0.f.f2045b;
                    androidx.compose.ui.Modifier oVarB111 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM111, f119), androidx.compose.material3.v.a(5, d0Var));
                    jVar3.getClass();
                    d0Var.U(1876083926);
                    if (z8) {
                        j5 = jVar3.f784a;
                    } else {
                        j5 = jVar3.f786c;
                    }
                    j1 j1VarC11111 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                    d0Var.q(false);
                    androidx.compose.ui.Modifier oVarV111 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB111, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC11111).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f119 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                    androidx.compose.ui.BiasAlignment gVar111 = androidx.compose.ui.Alignment_Companion.f6623u;
                    d0Var.U(733328855);
                    vVarB = recovered.u.BoxKt.b(gVar111, false, d0Var);
                    d0Var.U(-1323940314);
                    bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                    iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                    h2Var = (h2) d0Var.k(f1.f984p);
                    recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                    kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                    bVarG = androidx.compose.ui.layout.a.g(oVarV111);
                    if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                        e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(kVar);
                    } else {
                        d0Var.g0();
                    }
                    d0Var.f2452x = false;
                    e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                    e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                    e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                    y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                    d0Var.U(613133646);
                    if (z8) {
                        j9 = jVar3.f785b;
                    } else {
                        j9 = jVar3.f787d;
                    }
                    j1 j1VarC11112 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                    d0Var.q(false);
                    e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC11112).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                    recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                    oVar5 = oVar4;
                    z9 = z8;
                    jVar4 = jVar3;
                    mVar5 = mVar4;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new androidx.compose.material3.k(aVar, oVar5, z9, jVar4, mVar5, eVar, i9, i10);
            }
            i16 = 196608;
            i11 |= i16;
            if ((374491 & i11) == 74898) {
                d0Var.R();
                if ((i9 & 1) != 0) {
                    if (i17 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i10 & 8) != 0) {
                        d0Var.U(999008085);
                        long j1111111112 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                        long j1111111113 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                        jVar2 = new androidx.compose.material3.j(j1111111112, j1111111113, j1111111112, recovered.s0.AndroidxComposeUiGraphics.b(j1111111113, 0.38f));
                        d0Var.q(false);
                        i11 &= -7169;
                    }
                    if (i14 != 0) {
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == l.f2533s) {
                            objA = new kotlinx.coroutines.sync.MutexImpl();
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                    } else {
                        mVar4 = mVar3;
                    }
                    jVar3 = jVar2;
                    oVar4 = oVar3;
                } else {
                    if (i17 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i10 & 8) != 0) {
                        d0Var.U(999008085);
                        long j1111111114 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                        long j1111111115 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                        jVar2 = new androidx.compose.material3.j(j1111111114, j1111111115, j1111111114, recovered.s0.AndroidxComposeUiGraphics.b(j1111111115, 0.38f));
                        d0Var.q(false);
                        i11 &= -7169;
                    }
                    if (i14 != 0) {
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == l.f2533s) {
                            objA = new kotlinx.coroutines.sync.MutexImpl();
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                    } else {
                        mVar4 = mVar3;
                    }
                    jVar3 = jVar2;
                    oVar4 = oVar3;
                }
                d0Var.r();
                t2 t2Var112 = androidx.compose.material3.p.f806a;
                androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                androidx.compose.ui.Modifier oVarM112 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                float f1110 = b0.f.f2045b;
                androidx.compose.ui.Modifier oVarB112 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM112, f1110), androidx.compose.material3.v.a(5, d0Var));
                jVar3.getClass();
                d0Var.U(1876083926);
                if (z8) {
                    j5 = jVar3.f784a;
                } else {
                    j5 = jVar3.f786c;
                }
                j1 j1VarC11113 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                d0Var.q(false);
                androidx.compose.ui.Modifier oVarV112 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB112, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC11113).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f1110 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                androidx.compose.ui.BiasAlignment gVar112 = androidx.compose.ui.Alignment_Companion.f6623u;
                d0Var.U(733328855);
                vVarB = recovered.u.BoxKt.b(gVar112, false, d0Var);
                d0Var.U(-1323940314);
                bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                h2Var = (h2) d0Var.k(f1.f984p);
                recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                bVarG = androidx.compose.ui.layout.a.g(oVarV112);
                if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                    e0.w();
                    throw null;
                }
                d0Var.W();
                if (d0Var.L) {
                    d0Var.l(kVar);
                } else {
                    d0Var.g0();
                }
                d0Var.f2452x = false;
                e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                d0Var.U(613133646);
                if (z8) {
                    j9 = jVar3.f785b;
                } else {
                    j9 = jVar3.f787d;
                }
                j1 j1VarC11114 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                d0Var.q(false);
                e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC11114).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                oVar5 = oVar4;
                z9 = z8;
                jVar4 = jVar3;
                mVar5 = mVar4;
            } else {
                d0Var.R();
                if ((i9 & 1) != 0) {
                    if (i17 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i10 & 8) != 0) {
                        d0Var.U(999008085);
                        long j1111111116 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                        long j1111111117 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                        jVar2 = new androidx.compose.material3.j(j1111111116, j1111111117, j1111111116, recovered.s0.AndroidxComposeUiGraphics.b(j1111111117, 0.38f));
                        d0Var.q(false);
                        i11 &= -7169;
                    }
                    if (i14 != 0) {
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == l.f2533s) {
                            objA = new kotlinx.coroutines.sync.MutexImpl();
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                    } else {
                        mVar4 = mVar3;
                    }
                    jVar3 = jVar2;
                    oVar4 = oVar3;
                } else {
                    if (i17 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i10 & 8) != 0) {
                        d0Var.U(999008085);
                        long j1111111118 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                        long j1111111119 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                        jVar2 = new androidx.compose.material3.j(j1111111118, j1111111119, j1111111118, recovered.s0.AndroidxComposeUiGraphics.b(j1111111119, 0.38f));
                        d0Var.q(false);
                        i11 &= -7169;
                    }
                    if (i14 != 0) {
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == l.f2533s) {
                            objA = new kotlinx.coroutines.sync.MutexImpl();
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                    } else {
                        mVar4 = mVar3;
                    }
                    jVar3 = jVar2;
                    oVar4 = oVar3;
                }
                d0Var.r();
                t2 t2Var113 = androidx.compose.material3.p.f806a;
                androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                androidx.compose.ui.Modifier oVarM113 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                float f1111 = b0.f.f2045b;
                androidx.compose.ui.Modifier oVarB113 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM113, f1111), androidx.compose.material3.v.a(5, d0Var));
                jVar3.getClass();
                d0Var.U(1876083926);
                if (z8) {
                    j5 = jVar3.f784a;
                } else {
                    j5 = jVar3.f786c;
                }
                j1 j1VarC11115 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                d0Var.q(false);
                androidx.compose.ui.Modifier oVarV113 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB113, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC11115).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f1111 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                androidx.compose.ui.BiasAlignment gVar113 = androidx.compose.ui.Alignment_Companion.f6623u;
                d0Var.U(733328855);
                vVarB = recovered.u.BoxKt.b(gVar113, false, d0Var);
                d0Var.U(-1323940314);
                bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                h2Var = (h2) d0Var.k(f1.f984p);
                recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                bVarG = androidx.compose.ui.layout.a.g(oVarV113);
                if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                    e0.w();
                    throw null;
                }
                d0Var.W();
                if (d0Var.L) {
                    d0Var.l(kVar);
                } else {
                    d0Var.g0();
                }
                d0Var.f2452x = false;
                e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                d0Var.U(613133646);
                if (z8) {
                    j9 = jVar3.f785b;
                } else {
                    j9 = jVar3.f787d;
                }
                j1 j1VarC11116 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                d0Var.q(false);
                e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC11116).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                oVar5 = oVar4;
                z9 = z8;
                jVar4 = jVar3;
                mVar5 = mVar4;
            }
            u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new androidx.compose.material3.k(aVar, oVar5, z9, jVar4, mVar5, eVar, i9, i10);
        }
        i11 |= 384;
        z8 = z;
        if ((i9 & 7168) == 0) {
            if ((i10 & 8) == 0) {
                jVar2 = jVar;
                if (d0Var.e(jVar2)) {
                }
                i11 |= i18;
            } else {
                jVar2 = jVar;
            }
            i11 |= i18;
        } else {
            jVar2 = jVar;
        }
        i14 = i10 & 16;
        if (i14 != 0) {
            if ((57344 & i9) == 0) {
                mVar3 = mVar;
                if (d0Var.e(mVar3)) {
                    i15 = 16384;
                } else {
                    i15 = 8192;
                }
                i11 |= i15;
            }
            if ((i10 & 32) != 0) {
                if ((458752 & i9) == 0) {
                    if (d0Var.g(eVar)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                }
                if ((374491 & i11) == 74898) {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i17 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i10 & 8) != 0) {
                            d0Var.U(999008085);
                            long j11111111110 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                            long j11111111111 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                            jVar2 = new androidx.compose.material3.j(j11111111110, j11111111111, j11111111110, recovered.s0.AndroidxComposeUiGraphics.b(j11111111111, 0.38f));
                            d0Var.q(false);
                            i11 &= -7169;
                        }
                        if (i14 != 0) {
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == l.f2533s) {
                                objA = new kotlinx.coroutines.sync.MutexImpl();
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                        } else {
                            mVar4 = mVar3;
                        }
                        jVar3 = jVar2;
                        oVar4 = oVar3;
                    } else {
                        if (i17 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i10 & 8) != 0) {
                            d0Var.U(999008085);
                            long j11111111112 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                            long j11111111113 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                            jVar2 = new androidx.compose.material3.j(j11111111112, j11111111113, j11111111112, recovered.s0.AndroidxComposeUiGraphics.b(j11111111113, 0.38f));
                            d0Var.q(false);
                            i11 &= -7169;
                        }
                        if (i14 != 0) {
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == l.f2533s) {
                                objA = new kotlinx.coroutines.sync.MutexImpl();
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                        } else {
                            mVar4 = mVar3;
                        }
                        jVar3 = jVar2;
                        oVar4 = oVar3;
                    }
                    d0Var.r();
                    t2 t2Var114 = androidx.compose.material3.p.f806a;
                    androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                    androidx.compose.ui.Modifier oVarM114 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                    float f1112 = b0.f.f2045b;
                    androidx.compose.ui.Modifier oVarB114 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM114, f1112), androidx.compose.material3.v.a(5, d0Var));
                    jVar3.getClass();
                    d0Var.U(1876083926);
                    if (z8) {
                        j5 = jVar3.f784a;
                    } else {
                        j5 = jVar3.f786c;
                    }
                    j1 j1VarC11117 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                    d0Var.q(false);
                    androidx.compose.ui.Modifier oVarV114 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB114, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC11117).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f1112 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                    androidx.compose.ui.BiasAlignment gVar114 = androidx.compose.ui.Alignment_Companion.f6623u;
                    d0Var.U(733328855);
                    vVarB = recovered.u.BoxKt.b(gVar114, false, d0Var);
                    d0Var.U(-1323940314);
                    bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                    iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                    h2Var = (h2) d0Var.k(f1.f984p);
                    recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                    kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                    bVarG = androidx.compose.ui.layout.a.g(oVarV114);
                    if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                        e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(kVar);
                    } else {
                        d0Var.g0();
                    }
                    d0Var.f2452x = false;
                    e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                    e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                    e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                    y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                    d0Var.U(613133646);
                    if (z8) {
                        j9 = jVar3.f785b;
                    } else {
                        j9 = jVar3.f787d;
                    }
                    j1 j1VarC11118 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                    d0Var.q(false);
                    e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC11118).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                    recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                    oVar5 = oVar4;
                    z9 = z8;
                    jVar4 = jVar3;
                    mVar5 = mVar4;
                } else {
                    d0Var.R();
                    if ((i9 & 1) != 0) {
                        if (i17 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i10 & 8) != 0) {
                            d0Var.U(999008085);
                            long j11111111114 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                            long j11111111115 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                            jVar2 = new androidx.compose.material3.j(j11111111114, j11111111115, j11111111114, recovered.s0.AndroidxComposeUiGraphics.b(j11111111115, 0.38f));
                            d0Var.q(false);
                            i11 &= -7169;
                        }
                        if (i14 != 0) {
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == l.f2533s) {
                                objA = new kotlinx.coroutines.sync.MutexImpl();
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                        } else {
                            mVar4 = mVar3;
                        }
                        jVar3 = jVar2;
                        oVar4 = oVar3;
                    } else {
                        if (i17 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i10 & 8) != 0) {
                            d0Var.U(999008085);
                            long j11111111116 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                            long j11111111117 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                            jVar2 = new androidx.compose.material3.j(j11111111116, j11111111117, j11111111116, recovered.s0.AndroidxComposeUiGraphics.b(j11111111117, 0.38f));
                            d0Var.q(false);
                            i11 &= -7169;
                        }
                        if (i14 != 0) {
                            d0Var.U(-492369756);
                            objA = d0Var.A();
                            if (objA == l.f2533s) {
                                objA = new kotlinx.coroutines.sync.MutexImpl();
                                d0Var.e0(objA);
                            }
                            d0Var.q(false);
                            mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                        } else {
                            mVar4 = mVar3;
                        }
                        jVar3 = jVar2;
                        oVar4 = oVar3;
                    }
                    d0Var.r();
                    t2 t2Var115 = androidx.compose.material3.p.f806a;
                    androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                    androidx.compose.ui.Modifier oVarM115 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                    float f1113 = b0.f.f2045b;
                    androidx.compose.ui.Modifier oVarB115 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM115, f1113), androidx.compose.material3.v.a(5, d0Var));
                    jVar3.getClass();
                    d0Var.U(1876083926);
                    if (z8) {
                        j5 = jVar3.f784a;
                    } else {
                        j5 = jVar3.f786c;
                    }
                    j1 j1VarC11119 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                    d0Var.q(false);
                    androidx.compose.ui.Modifier oVarV115 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB115, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC11119).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f1113 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                    androidx.compose.ui.BiasAlignment gVar115 = androidx.compose.ui.Alignment_Companion.f6623u;
                    d0Var.U(733328855);
                    vVarB = recovered.u.BoxKt.b(gVar115, false, d0Var);
                    d0Var.U(-1323940314);
                    bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                    iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                    h2Var = (h2) d0Var.k(f1.f984p);
                    recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                    kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                    bVarG = androidx.compose.ui.layout.a.g(oVarV115);
                    if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                        e0.w();
                        throw null;
                    }
                    d0Var.W();
                    if (d0Var.L) {
                        d0Var.l(kVar);
                    } else {
                        d0Var.g0();
                    }
                    d0Var.f2452x = false;
                    e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                    e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                    e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                    y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                    d0Var.U(613133646);
                    if (z8) {
                        j9 = jVar3.f785b;
                    } else {
                        j9 = jVar3.f787d;
                    }
                    j1 j1VarC111110 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                    d0Var.q(false);
                    e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC111110).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                    recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                    oVar5 = oVar4;
                    z9 = z8;
                    jVar4 = jVar3;
                    mVar5 = mVar4;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new androidx.compose.material3.k(aVar, oVar5, z9, jVar4, mVar5, eVar, i9, i10);
            }
            i16 = 196608;
            i11 |= i16;
            if ((374491 & i11) == 74898) {
                d0Var.R();
                if ((i9 & 1) != 0) {
                    if (i17 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i10 & 8) != 0) {
                        d0Var.U(999008085);
                        long j11111111118 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                        long j11111111119 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                        jVar2 = new androidx.compose.material3.j(j11111111118, j11111111119, j11111111118, recovered.s0.AndroidxComposeUiGraphics.b(j11111111119, 0.38f));
                        d0Var.q(false);
                        i11 &= -7169;
                    }
                    if (i14 != 0) {
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == l.f2533s) {
                            objA = new kotlinx.coroutines.sync.MutexImpl();
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                    } else {
                        mVar4 = mVar3;
                    }
                    jVar3 = jVar2;
                    oVar4 = oVar3;
                } else {
                    if (i17 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i10 & 8) != 0) {
                        d0Var.U(999008085);
                        long j111111111110 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                        long j111111111111 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                        jVar2 = new androidx.compose.material3.j(j111111111110, j111111111111, j111111111110, recovered.s0.AndroidxComposeUiGraphics.b(j111111111111, 0.38f));
                        d0Var.q(false);
                        i11 &= -7169;
                    }
                    if (i14 != 0) {
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == l.f2533s) {
                            objA = new kotlinx.coroutines.sync.MutexImpl();
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                    } else {
                        mVar4 = mVar3;
                    }
                    jVar3 = jVar2;
                    oVar4 = oVar3;
                }
                d0Var.r();
                t2 t2Var116 = androidx.compose.material3.p.f806a;
                androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                androidx.compose.ui.Modifier oVarM116 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                float f1114 = b0.f.f2045b;
                androidx.compose.ui.Modifier oVarB116 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM116, f1114), androidx.compose.material3.v.a(5, d0Var));
                jVar3.getClass();
                d0Var.U(1876083926);
                if (z8) {
                    j5 = jVar3.f784a;
                } else {
                    j5 = jVar3.f786c;
                }
                j1 j1VarC111111 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                d0Var.q(false);
                androidx.compose.ui.Modifier oVarV116 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB116, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC111111).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f1114 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                androidx.compose.ui.BiasAlignment gVar116 = androidx.compose.ui.Alignment_Companion.f6623u;
                d0Var.U(733328855);
                vVarB = recovered.u.BoxKt.b(gVar116, false, d0Var);
                d0Var.U(-1323940314);
                bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                h2Var = (h2) d0Var.k(f1.f984p);
                recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                bVarG = androidx.compose.ui.layout.a.g(oVarV116);
                if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                    e0.w();
                    throw null;
                }
                d0Var.W();
                if (d0Var.L) {
                    d0Var.l(kVar);
                } else {
                    d0Var.g0();
                }
                d0Var.f2452x = false;
                e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                d0Var.U(613133646);
                if (z8) {
                    j9 = jVar3.f785b;
                } else {
                    j9 = jVar3.f787d;
                }
                j1 j1VarC111112 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                d0Var.q(false);
                e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC111112).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                oVar5 = oVar4;
                z9 = z8;
                jVar4 = jVar3;
                mVar5 = mVar4;
            } else {
                d0Var.R();
                if ((i9 & 1) != 0) {
                    if (i17 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i10 & 8) != 0) {
                        d0Var.U(999008085);
                        long j111111111112 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                        long j111111111113 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                        jVar2 = new androidx.compose.material3.j(j111111111112, j111111111113, j111111111112, recovered.s0.AndroidxComposeUiGraphics.b(j111111111113, 0.38f));
                        d0Var.q(false);
                        i11 &= -7169;
                    }
                    if (i14 != 0) {
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == l.f2533s) {
                            objA = new kotlinx.coroutines.sync.MutexImpl();
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                    } else {
                        mVar4 = mVar3;
                    }
                    jVar3 = jVar2;
                    oVar4 = oVar3;
                } else {
                    if (i17 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i10 & 8) != 0) {
                        d0Var.U(999008085);
                        long j111111111114 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                        long j111111111115 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                        jVar2 = new androidx.compose.material3.j(j111111111114, j111111111115, j111111111114, recovered.s0.AndroidxComposeUiGraphics.b(j111111111115, 0.38f));
                        d0Var.q(false);
                        i11 &= -7169;
                    }
                    if (i14 != 0) {
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == l.f2533s) {
                            objA = new kotlinx.coroutines.sync.MutexImpl();
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                    } else {
                        mVar4 = mVar3;
                    }
                    jVar3 = jVar2;
                    oVar4 = oVar3;
                }
                d0Var.r();
                t2 t2Var117 = androidx.compose.material3.p.f806a;
                androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                androidx.compose.ui.Modifier oVarM117 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                float f1115 = b0.f.f2045b;
                androidx.compose.ui.Modifier oVarB117 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM117, f1115), androidx.compose.material3.v.a(5, d0Var));
                jVar3.getClass();
                d0Var.U(1876083926);
                if (z8) {
                    j5 = jVar3.f784a;
                } else {
                    j5 = jVar3.f786c;
                }
                j1 j1VarC111113 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                d0Var.q(false);
                androidx.compose.ui.Modifier oVarV117 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB117, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC111113).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f1115 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                androidx.compose.ui.BiasAlignment gVar117 = androidx.compose.ui.Alignment_Companion.f6623u;
                d0Var.U(733328855);
                vVarB = recovered.u.BoxKt.b(gVar117, false, d0Var);
                d0Var.U(-1323940314);
                bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                h2Var = (h2) d0Var.k(f1.f984p);
                recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                bVarG = androidx.compose.ui.layout.a.g(oVarV117);
                if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                    e0.w();
                    throw null;
                }
                d0Var.W();
                if (d0Var.L) {
                    d0Var.l(kVar);
                } else {
                    d0Var.g0();
                }
                d0Var.f2452x = false;
                e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                d0Var.U(613133646);
                if (z8) {
                    j9 = jVar3.f785b;
                } else {
                    j9 = jVar3.f787d;
                }
                j1 j1VarC111114 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                d0Var.q(false);
                e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC111114).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                oVar5 = oVar4;
                z9 = z8;
                jVar4 = jVar3;
                mVar5 = mVar4;
            }
            u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new androidx.compose.material3.k(aVar, oVar5, z9, jVar4, mVar5, eVar, i9, i10);
        }
        i11 |= 24576;
        mVar3 = mVar;
        if ((i10 & 32) != 0) {
            if ((458752 & i9) == 0) {
                if (d0Var.g(eVar)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
            }
            if ((374491 & i11) == 74898) {
                d0Var.R();
                if ((i9 & 1) != 0) {
                    if (i17 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i10 & 8) != 0) {
                        d0Var.U(999008085);
                        long j111111111116 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                        long j111111111117 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                        jVar2 = new androidx.compose.material3.j(j111111111116, j111111111117, j111111111116, recovered.s0.AndroidxComposeUiGraphics.b(j111111111117, 0.38f));
                        d0Var.q(false);
                        i11 &= -7169;
                    }
                    if (i14 != 0) {
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == l.f2533s) {
                            objA = new kotlinx.coroutines.sync.MutexImpl();
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                    } else {
                        mVar4 = mVar3;
                    }
                    jVar3 = jVar2;
                    oVar4 = oVar3;
                } else {
                    if (i17 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i10 & 8) != 0) {
                        d0Var.U(999008085);
                        long j111111111118 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                        long j111111111119 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                        jVar2 = new androidx.compose.material3.j(j111111111118, j111111111119, j111111111118, recovered.s0.AndroidxComposeUiGraphics.b(j111111111119, 0.38f));
                        d0Var.q(false);
                        i11 &= -7169;
                    }
                    if (i14 != 0) {
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == l.f2533s) {
                            objA = new kotlinx.coroutines.sync.MutexImpl();
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                    } else {
                        mVar4 = mVar3;
                    }
                    jVar3 = jVar2;
                    oVar4 = oVar3;
                }
                d0Var.r();
                t2 t2Var118 = androidx.compose.material3.p.f806a;
                androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                androidx.compose.ui.Modifier oVarM118 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                float f1116 = b0.f.f2045b;
                androidx.compose.ui.Modifier oVarB118 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM118, f1116), androidx.compose.material3.v.a(5, d0Var));
                jVar3.getClass();
                d0Var.U(1876083926);
                if (z8) {
                    j5 = jVar3.f784a;
                } else {
                    j5 = jVar3.f786c;
                }
                j1 j1VarC111115 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                d0Var.q(false);
                androidx.compose.ui.Modifier oVarV118 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB118, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC111115).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f1116 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                androidx.compose.ui.BiasAlignment gVar118 = androidx.compose.ui.Alignment_Companion.f6623u;
                d0Var.U(733328855);
                vVarB = recovered.u.BoxKt.b(gVar118, false, d0Var);
                d0Var.U(-1323940314);
                bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                h2Var = (h2) d0Var.k(f1.f984p);
                recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                bVarG = androidx.compose.ui.layout.a.g(oVarV118);
                if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                    e0.w();
                    throw null;
                }
                d0Var.W();
                if (d0Var.L) {
                    d0Var.l(kVar);
                } else {
                    d0Var.g0();
                }
                d0Var.f2452x = false;
                e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                d0Var.U(613133646);
                if (z8) {
                    j9 = jVar3.f785b;
                } else {
                    j9 = jVar3.f787d;
                }
                j1 j1VarC111116 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                d0Var.q(false);
                e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC111116).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                oVar5 = oVar4;
                z9 = z8;
                jVar4 = jVar3;
                mVar5 = mVar4;
            } else {
                d0Var.R();
                if ((i9 & 1) != 0) {
                    if (i17 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i10 & 8) != 0) {
                        d0Var.U(999008085);
                        long j1111111111110 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                        long j1111111111111 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                        jVar2 = new androidx.compose.material3.j(j1111111111110, j1111111111111, j1111111111110, recovered.s0.AndroidxComposeUiGraphics.b(j1111111111111, 0.38f));
                        d0Var.q(false);
                        i11 &= -7169;
                    }
                    if (i14 != 0) {
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == l.f2533s) {
                            objA = new kotlinx.coroutines.sync.MutexImpl();
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                    } else {
                        mVar4 = mVar3;
                    }
                    jVar3 = jVar2;
                    oVar4 = oVar3;
                } else {
                    if (i17 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i10 & 8) != 0) {
                        d0Var.U(999008085);
                        long j1111111111112 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                        long j1111111111113 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                        jVar2 = new androidx.compose.material3.j(j1111111111112, j1111111111113, j1111111111112, recovered.s0.AndroidxComposeUiGraphics.b(j1111111111113, 0.38f));
                        d0Var.q(false);
                        i11 &= -7169;
                    }
                    if (i14 != 0) {
                        d0Var.U(-492369756);
                        objA = d0Var.A();
                        if (objA == l.f2533s) {
                            objA = new kotlinx.coroutines.sync.MutexImpl();
                            d0Var.e0(objA);
                        }
                        d0Var.q(false);
                        mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                    } else {
                        mVar4 = mVar3;
                    }
                    jVar3 = jVar2;
                    oVar4 = oVar3;
                }
                d0Var.r();
                t2 t2Var119 = androidx.compose.material3.p.f806a;
                androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
                androidx.compose.ui.Modifier oVarM119 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
                float f1117 = b0.f.f2045b;
                androidx.compose.ui.Modifier oVarB119 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM119, f1117), androidx.compose.material3.v.a(5, d0Var));
                jVar3.getClass();
                d0Var.U(1876083926);
                if (z8) {
                    j5 = jVar3.f784a;
                } else {
                    j5 = jVar3.f786c;
                }
                j1 j1VarC111117 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
                d0Var.q(false);
                androidx.compose.ui.Modifier oVarV119 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB119, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC111117).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f1117 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
                androidx.compose.ui.BiasAlignment gVar119 = androidx.compose.ui.Alignment_Companion.f6623u;
                d0Var.U(733328855);
                vVarB = recovered.u.BoxKt.b(gVar119, false, d0Var);
                d0Var.U(-1323940314);
                bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                h2Var = (h2) d0Var.k(f1.f984p);
                recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                bVarG = androidx.compose.ui.layout.a.g(oVarV119);
                if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                    e0.w();
                    throw null;
                }
                d0Var.W();
                if (d0Var.L) {
                    d0Var.l(kVar);
                } else {
                    d0Var.g0();
                }
                d0Var.f2452x = false;
                e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                d0Var.U(613133646);
                if (z8) {
                    j9 = jVar3.f785b;
                } else {
                    j9 = jVar3.f787d;
                }
                j1 j1VarC111118 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
                d0Var.q(false);
                e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC111118).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
                recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                oVar5 = oVar4;
                z9 = z8;
                jVar4 = jVar3;
                mVar5 = mVar4;
            }
            u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new androidx.compose.material3.k(aVar, oVar5, z9, jVar4, mVar5, eVar, i9, i10);
        }
        i16 = 196608;
        i11 |= i16;
        if ((374491 & i11) == 74898) {
            d0Var.R();
            if ((i9 & 1) != 0) {
                if (i17 != 0) {
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                if (i12 != 0) {
                    z8 = true;
                }
                if ((i10 & 8) != 0) {
                    d0Var.U(999008085);
                    long j1111111111114 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                    long j1111111111115 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                    jVar2 = new androidx.compose.material3.j(j1111111111114, j1111111111115, j1111111111114, recovered.s0.AndroidxComposeUiGraphics.b(j1111111111115, 0.38f));
                    d0Var.q(false);
                    i11 &= -7169;
                }
                if (i14 != 0) {
                    d0Var.U(-492369756);
                    objA = d0Var.A();
                    if (objA == l.f2533s) {
                        objA = new kotlinx.coroutines.sync.MutexImpl();
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                } else {
                    mVar4 = mVar3;
                }
                jVar3 = jVar2;
                oVar4 = oVar3;
            } else {
                if (i17 != 0) {
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                if (i12 != 0) {
                    z8 = true;
                }
                if ((i10 & 8) != 0) {
                    d0Var.U(999008085);
                    long j1111111111116 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                    long j1111111111117 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                    jVar2 = new androidx.compose.material3.j(j1111111111116, j1111111111117, j1111111111116, recovered.s0.AndroidxComposeUiGraphics.b(j1111111111117, 0.38f));
                    d0Var.q(false);
                    i11 &= -7169;
                }
                if (i14 != 0) {
                    d0Var.U(-492369756);
                    objA = d0Var.A();
                    if (objA == l.f2533s) {
                        objA = new kotlinx.coroutines.sync.MutexImpl();
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                } else {
                    mVar4 = mVar3;
                }
                jVar3 = jVar2;
                oVar4 = oVar3;
            }
            d0Var.r();
            t2 t2Var1110 = androidx.compose.material3.p.f806a;
            androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
            androidx.compose.ui.Modifier oVarM1110 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
            float f1118 = b0.f.f2045b;
            androidx.compose.ui.Modifier oVarB1110 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM1110, f1118), androidx.compose.material3.v.a(5, d0Var));
            jVar3.getClass();
            d0Var.U(1876083926);
            if (z8) {
                j5 = jVar3.f784a;
            } else {
                j5 = jVar3.f786c;
            }
            j1 j1VarC111119 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
            d0Var.q(false);
            androidx.compose.ui.Modifier oVarV1110 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB1110, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC111119).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f1118 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
            androidx.compose.ui.BiasAlignment gVar1110 = androidx.compose.ui.Alignment_Companion.f6623u;
            d0Var.U(733328855);
            vVarB = recovered.u.BoxKt.b(gVar1110, false, d0Var);
            d0Var.U(-1323940314);
            bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
            iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
            h2Var = (h2) d0Var.k(f1.f984p);
            recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
            kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
            bVarG = androidx.compose.ui.layout.a.g(oVarV1110);
            if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                e0.w();
                throw null;
            }
            d0Var.W();
            if (d0Var.L) {
                d0Var.l(kVar);
            } else {
                d0Var.g0();
            }
            d0Var.f2452x = false;
            e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
            e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
            e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
            y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
            d0Var.U(613133646);
            if (z8) {
                j9 = jVar3.f785b;
            } else {
                j9 = jVar3.f787d;
            }
            j1 j1VarC1111110 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
            d0Var.q(false);
            e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC1111110).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
            recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
            oVar5 = oVar4;
            z9 = z8;
            jVar4 = jVar3;
            mVar5 = mVar4;
        } else {
            d0Var.R();
            if ((i9 & 1) != 0) {
                if (i17 != 0) {
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                if (i12 != 0) {
                    z8 = true;
                }
                if ((i10 & 8) != 0) {
                    d0Var.U(999008085);
                    long j1111111111118 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                    long j1111111111119 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                    jVar2 = new androidx.compose.material3.j(j1111111111118, j1111111111119, j1111111111118, recovered.s0.AndroidxComposeUiGraphics.b(j1111111111119, 0.38f));
                    d0Var.q(false);
                    i11 &= -7169;
                }
                if (i14 != 0) {
                    d0Var.U(-492369756);
                    objA = d0Var.A();
                    if (objA == l.f2533s) {
                        objA = new kotlinx.coroutines.sync.MutexImpl();
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                } else {
                    mVar4 = mVar3;
                }
                jVar3 = jVar2;
                oVar4 = oVar3;
            } else {
                if (i17 != 0) {
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                if (i12 != 0) {
                    z8 = true;
                }
                if ((i10 & 8) != 0) {
                    d0Var.U(999008085);
                    long j11111111111110 = recovered.s0.AndroidxComposeUiGraphics.f8401f;
                    long j11111111111111 = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(androidx.compose.material3.f.f775a)).f8404a;
                    jVar2 = new androidx.compose.material3.j(j11111111111110, j11111111111111, j11111111111110, recovered.s0.AndroidxComposeUiGraphics.b(j11111111111111, 0.38f));
                    d0Var.q(false);
                    i11 &= -7169;
                }
                if (i14 != 0) {
                    d0Var.U(-492369756);
                    objA = d0Var.A();
                    if (objA == l.f2533s) {
                        objA = new kotlinx.coroutines.sync.MutexImpl();
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    mVar4 = (kotlinx.coroutines.sync.MutexImpl) objA;
                } else {
                    mVar4 = mVar3;
                }
                jVar3 = jVar2;
                oVar4 = oVar3;
            }
            d0Var.r();
            t2 t2Var1111 = androidx.compose.material3.p.f806a;
            androidx.appcompat.app.AppCompatDialog(oVar4, "<this>");
            androidx.compose.ui.Modifier oVarM1111 = recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.m(oVar4, recovered.androidx.compose.ui.platform.MergedPlatform.M, androidx.compose.material3.o.f805s);
            float f1119 = b0.f.f2045b;
            androidx.compose.ui.Modifier oVarB1111 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(oVarM1111, f1119), androidx.compose.material3.v.a(5, d0Var));
            jVar3.getClass();
            d0Var.U(1876083926);
            if (z8) {
                j5 = jVar3.f784a;
            } else {
                j5 = jVar3.f786c;
            }
            j1 j1VarC1111111 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var);
            d0Var.q(false);
            androidx.compose.ui.Modifier oVarV1111 = z.v(recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.l(oVarB1111, ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC1111111).getValue()).f8404a, recovered.s0.GraphicsShapeHolderCanvas.f8414a), mVar4, a0.u.a(f1119 / 2, d0Var, 54, 4), z8, new i1.c(0), aVar, 8);
            androidx.compose.ui.BiasAlignment gVar1111 = androidx.compose.ui.Alignment_Companion.f6623u;
            d0Var.U(733328855);
            vVarB = recovered.u.BoxKt.b(gVar1111, false, d0Var);
            d0Var.U(-1323940314);
            bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
            iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
            h2Var = (h2) d0Var.k(f1.f984p);
            recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
            kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
            bVarG = androidx.compose.ui.layout.a.g(oVarV1111);
            if (!(d0Var.f2429a instanceof androidx.compose.runtime.Applier)) {
                e0.w();
                throw null;
            }
            d0Var.W();
            if (d0Var.L) {
                d0Var.l(kVar);
            } else {
                d0Var.g0();
            }
            d0Var.f2452x = false;
            e0.G(d0Var, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
            e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
            e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
            y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
            d0Var.U(613133646);
            if (z8) {
                j9 = jVar3.f785b;
            } else {
                j9 = jVar3.f787d;
            }
            j1 j1VarC1111112 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(j9), d0Var);
            d0Var.q(false);
            e0.a(new t1[]{androidx.compose.material3.f.f775a.b(new recovered.s0.AndroidxComposeUiGraphics(((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC1111112).getValue()).f8404a))}, eVar, d0Var, ((i11 >> 12) & 112) | 8);
            recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
            oVar5 = oVar4;
            z9 = z8;
            jVar4 = jVar3;
            mVar5 = mVar4;
        }
        u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new androidx.compose.material3.k(aVar, oVar5, z9, jVar4, mVar5, eVar, i9, i10);
    }

    public static boolean d0() {
        try {
            if (f7444l == null) {
                return Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (f7444l == null) {
                f7443k = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f7444l = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f7444l.invoke(null, Long.valueOf(f7443k))).booleanValue();
        } catch (Exception e9) {
            if (!(e9 instanceof InvocationTargetException)) {
                Log.v("Trace", "Unable to call isTagEnabled via reflection", e9);
                return false;
            }
            Throwable cause = e9.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static final long e(int i9, int i10) {
        return (((long) i10) & 4294967295L) | (((long) i9) << 32);
    }

    public static synchronized boolean e0(Context context) {
        Boolean boolValueOf;
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = f7433a;
        if (context2 != null && (bool = f7434b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        f7434b = null;
        if (Build.VERSION.SDK_INT < 26) {
            try {
                context.getClassLoader().loadClass("com.google.androirecovered.d.AndroidxAppcompatAppAlertDialognstantapps.supervisor.InstantAppsRuntime");
                f7434b = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                boolValueOf = Boolean.FALSE;
                f7434b = boolValueOf;
            }
            f7433a = applicationContext;
            return f7434b.booleanValue();
        }
        boolValueOf = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        f7434b = boolValueOf;
        f7433a = applicationContext;
        return f7434b.booleanValue();
    }

    public static final long f(int i9) {
        long j5 = (((long) i9) << 32) | (((long) 0) & 4294967295L);
        int i10 = z0.a.f10946l;
        return j5;
    }

    public static ValueAnimator f0(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ObjectAnimator objectAnimator, XmlResourceParser xmlResourceParser) {
        ValueAnimator valueAnimator;
        TypedArray typedArray;
        TypedArray typedArray2;
        ValueAnimator valueAnimator2;
        TypedArray typedArrayT = h.T(resources, theme, attributeSet, z3.a.f10997g);
        TypedArray typedArrayT2 = h.T(resources, theme, attributeSet, z3.a.f11001k);
        ValueAnimator valueAnimator3 = objectAnimator == null ? new ValueAnimator() : objectAnimator;
        long j5 = h.M(xmlResourceParser, "duration") ? typedArrayT.getInt(1, 300) : 300;
        int resourceId = 0;
        long j9 = !h.M(xmlResourceParser, "startOffset") ? 0 : typedArrayT.getInt(2, 0);
        int i9 = !h.M(xmlResourceParser, "valueType") ? 4 : typedArrayT.getInt(7, 4);
        if (h.M(xmlResourceParser, "valueFrom") && h.M(xmlResourceParser, "valueTo")) {
            if (i9 == 4) {
                TypedValue typedValuePeekValue = typedArrayT.peekValue(5);
                boolean z = typedValuePeekValue != null;
                int i10 = z ? typedValuePeekValue.type : 0;
                TypedValue typedValuePeekValue2 = typedArrayT.peekValue(6);
                boolean z8 = typedValuePeekValue2 != null;
                i9 = ((z && c0(i10)) || (z8 && c0(z8 ? typedValuePeekValue2.type : 0))) ? 3 : 0;
            }
            PropertyValuesHolder propertyValuesHolderS = S(typedArrayT, i9, 5, 6, "");
            if (propertyValuesHolderS != null) {
                valueAnimator3.setValues(propertyValuesHolderS);
            }
        }
        valueAnimator3.setDuration(j5);
        valueAnimator3.setStartDelay(j9);
        valueAnimator3.setRepeatCount(!h.M(xmlResourceParser, "repeatCount") ? 0 : typedArrayT.getInt(3, 0));
        valueAnimator3.setRepeatMode(!h.M(xmlResourceParser, "repeatMode") ? 1 : typedArrayT.getInt(4, 1));
        if (typedArrayT2 != null) {
            ObjectAnimator objectAnimator2 = (ObjectAnimator) valueAnimator3;
            String strH = h.H(typedArrayT2, xmlResourceParser, "pathData", 1);
            if (strH != null) {
                String strH2 = h.H(typedArrayT2, xmlResourceParser, "propertyXName", 2);
                String strH3 = h.H(typedArrayT2, xmlResourceParser, "propertyYName", 3);
                if (strH2 == null && strH3 == null) {
                    throw new InflateException(typedArrayT2.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
                }
                Path pathN = recovered.a6.OkHttpHeadersComposeText.n(strH);
                PathMeasure pathMeasure = new PathMeasure(pathN, false);
                ArrayList arrayList = new ArrayList();
                arrayList.add(Float.valueOf(0.0f));
                float length = 0.0f;
                do {
                    length += pathMeasure.getLength();
                    arrayList.add(Float.valueOf(length));
                } while (pathMeasure.nextContour());
                PathMeasure pathMeasure2 = new PathMeasure(pathN, false);
                int iMin = Math.min(100, ((int) (length / 0.5f)) + 1);
                float[] fArr = new float[iMin];
                float[] fArr2 = new float[iMin];
                float[] fArr3 = new float[2];
                float f9 = length / (iMin - 1);
                valueAnimator = valueAnimator3;
                typedArray = typedArrayT;
                int i11 = 0;
                float f10 = 0.0f;
                while (true) {
                    if (resourceId >= iMin) {
                        break;
                    }
                    int i12 = iMin;
                    pathMeasure2.getPosTan(f10 - ((Float) arrayList.get(i11)).floatValue(), fArr3, null);
                    fArr[resourceId] = fArr3[0];
                    fArr2[resourceId] = fArr3[1];
                    f10 += f9;
                    int i13 = i11 + 1;
                    if (i13 < arrayList.size() && f10 > ((Float) arrayList.get(i13)).floatValue()) {
                        pathMeasure2.nextContour();
                        i11 = i13;
                    }
                    resourceId++;
                    iMin = i12;
                }
                PropertyValuesHolder propertyValuesHolderOfFloat = strH2 != null ? PropertyValuesHolder.ofFloat(strH2, fArr) : null;
                PropertyValuesHolder propertyValuesHolderOfFloat2 = strH3 != null ? PropertyValuesHolder.ofFloat(strH3, fArr2) : null;
                if (propertyValuesHolderOfFloat == null) {
                    resourceId = 0;
                    objectAnimator2.setValues(propertyValuesHolderOfFloat2);
                } else {
                    resourceId = 0;
                    if (propertyValuesHolderOfFloat2 == null) {
                        objectAnimator2.setValues(propertyValuesHolderOfFloat);
                    } else {
                        objectAnimator2.setValues(propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2);
                    }
                }
            } else {
                valueAnimator = valueAnimator3;
                typedArray = typedArrayT;
                objectAnimator2.setPropertyName(h.H(typedArrayT2, xmlResourceParser, "propertyName", 0));
            }
        } else {
            valueAnimator = valueAnimator3;
            typedArray = typedArrayT;
        }
        if (h.M(xmlResourceParser, "interpolator")) {
            typedArray2 = typedArray;
            resourceId = typedArray2.getResourceId(resourceId, resourceId);
        } else {
            typedArray2 = typedArray;
        }
        if (resourceId > 0) {
            valueAnimator2 = valueAnimator;
            valueAnimator2.setInterpolator(AnimationUtils.loadInterpolator(context, resourceId));
        } else {
            valueAnimator2 = valueAnimator;
        }
        typedArray2.recycle();
        if (typedArrayT2 != null) {
            typedArrayT2.recycle();
        }
        return valueAnimator2;
    }

    public static final r0.d g(long j5, long j9) {
        return new r0.d(r0.c.c(j5), r0.c.d(j5), r0.f.d(j9) + r0.c.c(j5), r0.f.b(j9) + r0.c.d(j5));
    }

    public static int g0(int i9, int i10, int i11) {
        return (i9 & (~i11)) | (i10 & i11);
    }

    public static final void h(a1 a1Var, Map map, m mVar, int i9, int i10) {
        int i11;
        Map map2;
        Iterator it;
        boolean z;
        androidx.appcompat.app.AppCompatDialog(a1Var, "group");
        d0 d0Var = (d0) mVar;
        d0Var.V(-446179233);
        if ((i10 & 1) != 0) {
            i11 = i9 | 6;
        } else if ((i9 & 14) == 0) {
            i11 = i9 | (d0Var.e(a1Var) ? 4 : 2);
        } else {
            i11 = i9;
        }
        int i12 = i10 & 2;
        if (i12 != 0) {
            i11 |= 16;
        }
        if (i12 == 2 && (i11 & 91) == 18 && d0Var.x()) {
            d0Var.P();
            map2 = map;
        } else {
            Map map3 = i12 != 0 ? z6.r.f11104s : map;
            Iterator it2 = a1Var.B.iterator();
            while (it2.hasNext()) {
                w0.c1 c1Var = (w0.c1) it2.next();
                if (c1Var instanceof w0.h1) {
                    d0Var.U(-326285735);
                    w0.h1 h1Var = (w0.h1) c1Var;
                    it = it2;
                    z = false;
                    z.g(h1Var.f9516t, h1Var.f9517u, h1Var.f9515s, h1Var.f9518v, Float.valueOf(h1Var.f9519w).floatValue(), h1Var.f9520x, Float.valueOf(h1Var.f9521y).floatValue(), Float.valueOf(h1Var.z).floatValue(), h1Var.A, h1Var.B, h1Var.C, Float.valueOf(h1Var.D).floatValue(), Float.valueOf(h1Var.E).floatValue(), Float.valueOf(h1Var.F).floatValue(), d0Var, 8, 0, 0);
                } else {
                    it = it2;
                    z = false;
                    if (c1Var instanceof a1) {
                        d0Var.U(-326283877);
                        a1 a1Var2 = (a1) c1Var;
                        z.e(a1Var2.f9410s, Float.valueOf(a1Var2.f9411t).floatValue(), Float.valueOf(a1Var2.f9412u).floatValue(), Float.valueOf(a1Var2.f9413v).floatValue(), Float.valueOf(a1Var2.f9414w).floatValue(), Float.valueOf(a1Var2.f9415x).floatValue(), Float.valueOf(a1Var2.f9416y).floatValue(), Float.valueOf(a1Var2.z).floatValue(), a1Var2.A, C(d0Var, 1450046638, new s.c0(c1Var, 5, map3)), d0Var, 939524096, 0);
                    } else {
                        d0Var.U(-326282407);
                    }
                }
                d0Var.q(z);
                it2 = it;
            }
            map2 = map3;
        }
        u1 u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new w0.f1(i9, i10, 0, a1Var, map2);
    }

    public static MappedByteBuffer h0(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorA = k2.m.a(context.getContentResolver(), uri, "r", null);
            if (parcelFileDescriptorA == null) {
                if (parcelFileDescriptorA != null) {
                    parcelFileDescriptorA.close();
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorA.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorA.close();
                    return map;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorA.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public static t0.d i(t0.d dVar) {
        r rVar = t0.j.f8750b;
        t0.a aVar = t0.b.f8708b;
        androidx.appcompat.app.AppCompatDialog(dVar, "<this>");
        if (!t0.c.a(dVar.f8716b, t0.c.f8710a)) {
            return dVar;
        }
        t0.p pVar = (t0.p) dVar;
        r rVar2 = pVar.f8765d;
        if (B(rVar2, rVar)) {
            return dVar;
        }
        float[] fArrA = rVar.a();
        return new t0.p(pVar.f8715a, pVar.f8769h, rVar, i0(z(aVar.f8709a, rVar2.a(), fArrA), pVar.f8770i), pVar.f8772k, pVar.f8774m, pVar.f8766e, pVar.f8767f, pVar.f8768g, -1);
    }

    public static final float[] i0(float[] fArr, float[] fArr2) {
        androidx.appcompat.app.AppCompatDialog(fArr, "lhs");
        androidx.appcompat.app.AppCompatDialog(fArr2, "rhs");
        float f9 = fArr[0] * fArr2[0];
        float f10 = fArr[3];
        float f11 = fArr2[1];
        float f12 = fArr[6];
        float f13 = fArr2[2];
        float f14 = f12 * f13;
        float f15 = fArr[1];
        float f16 = fArr2[0];
        float f17 = fArr[4];
        float f18 = f11 * f17;
        float f19 = fArr[7];
        float f20 = f19 * f13;
        float f21 = fArr[2] * f16;
        float f22 = fArr[5];
        float f23 = (fArr2[1] * f22) + f21;
        float f24 = fArr[8];
        float f25 = fArr[0];
        float f26 = fArr2[3] * f25;
        float f27 = fArr2[4];
        float f28 = (f10 * f27) + f26;
        float f29 = fArr2[5];
        float f30 = fArr[1];
        float f31 = fArr2[3];
        float f32 = f17 * f27;
        float f33 = fArr[2];
        float f34 = f22 * fArr2[4];
        float f35 = f25 * fArr2[6];
        float f36 = fArr[3];
        float f37 = fArr2[7];
        float f38 = (f36 * f37) + f35;
        float f39 = fArr2[8];
        float f40 = fArr2[6];
        return new float[]{f14 + (f10 * f11) + f9, f20 + f18 + (f15 * f16), (f13 * f24) + f23, (f12 * f29) + f28, (f19 * f29) + f32 + (f30 * f31), (f29 * f24) + f34 + (f31 * f33), (f12 * f39) + f38, (f19 * f39) + (fArr[4] * f37) + (f30 * f40), (f24 * f39) + (fArr[5] * fArr2[7]) + (f33 * f40)};
    }

    public static final void j(c1.c cVar, recovered.b1.PointerInputChange qVar) {
        androidx.appcompat.app.AppCompatDialog(cVar, "<this>");
        androidx.appcompat.app.AppCompatDialog(qVar, "event");
        boolean zJ = h.j(qVar);
        int i9 = 0;
        c1.b bVar = cVar.f2689b;
        c1.b bVar2 = cVar.f2688a;
        long j5 = qVar.f2216c;
        if (zJ) {
            cVar.f2690c = j5;
            z6.k.H(bVar2.f2686d);
            bVar2.f2687e = 0;
            z6.k.H(bVar.f2686d);
            bVar.f2687e = 0;
        }
        List list = qVar.f2224k;
        if (list == null) {
            list = z6.q.f11103s;
        }
        int size = list.size();
        long j9 = qVar.f2219f;
        while (i9 < size) {
            b1.c cVar2 = (b1.c) list.get(i9);
            long jF = r0.c.f(cVar.f2690c, r0.c.e(cVar2.f2153b, j9));
            cVar.f2690c = jF;
            float fC = r0.c.c(jF);
            long j10 = cVar2.f2152a;
            bVar2.a(fC, j10);
            bVar.a(r0.c.d(jF), j10);
            i9++;
            j9 = cVar2.f2153b;
        }
        long jF2 = r0.c.f(cVar.f2690c, r0.c.e(j5, j9));
        cVar.f2690c = jF2;
        float fC2 = r0.c.c(jF2);
        long j11 = qVar.f2215b;
        bVar2.a(fC2, j11);
        bVar.a(r0.c.d(jF2), j11);
    }

    public static final float[] j0(float[] fArr, float[] fArr2) {
        androidx.appcompat.app.AppCompatDialog(fArr2, "rhs");
        float f9 = fArr[0];
        float f10 = fArr[1];
        float f11 = fArr[2];
        return new float[]{fArr[0] * fArr2[0], fArr[1] * fArr2[1], fArr[2] * fArr2[2], fArr2[3] * f9, fArr2[4] * f10, fArr2[5] * f11, f9 * fArr2[6], f10 * fArr2[7], f11 * fArr2[8]};
    }

    public static final void k0(float[] fArr, float[] fArr2) {
        androidx.appcompat.app.AppCompatDialog(fArr, "lhs");
        float f9 = fArr2[0];
        float f10 = fArr2[1];
        float f11 = fArr2[2];
        fArr2[0] = (fArr[6] * f11) + (fArr[3] * f10) + (fArr[0] * f9);
        fArr2[1] = (fArr[7] * f11) + (fArr[4] * f10) + (fArr[1] * f9);
        fArr2[2] = (fArr[8] * f11) + (fArr[5] * f10) + (fArr[2] * f9);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object l(j2 j2Var, float f9, q.l lVar, kotlin.coroutines.Continuation eVar) {
        s.b1 b1Var;
        j7.p pVar;
        if (eVar instanceof s.b1) {
            b1Var = (s.b1) eVar;
            int i9 = b1Var.f8026u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                b1Var.f8026u = i9 - Integer.MIN_VALUE;
            } else {
                b1Var = new s.b1(eVar);
            }
        } else {
            b1Var = new s.b1(eVar);
        }
        Object obj = b1Var.f8025t;
        Object obj2 = kotlin.coroutines.intrinsics.CoroutineSingletons.f4017s;
        int i10 = b1Var.f8026u;
        if (i10 == 0) {
            c6.w(obj);
            j7.p pVar2 = new j7.p();
            kotlin.jvm.functions.Function2 c1Var = new s.c1(f9, lVar, pVar2, null);
            b1Var.f8024s = pVar2;
            b1Var.f8026u = 1;
            if (j2Var.d(1, c1Var, b1Var) == obj2) {
                return obj2;
            }
            pVar = pVar2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pVar = b1Var.f8024s;
            c6.w(obj);
        }
        return new Float(pVar.f5712s);
    }

    public static final float l0(float[] fArr, float f9, float f10, float f11) {
        androidx.appcompat.app.AppCompatDialog(fArr, "lhs");
        return (fArr[6] * f11) + (fArr[3] * f10) + (fArr[0] * f9);
    }

    public static final OutcomeReceiver m(s7.h hVar) {
        return new n2.e(hVar);
    }

    public static final float m0(float[] fArr, float f9, float f10, float f11) {
        androidx.appcompat.app.AppCompatDialog(fArr, "lhs");
        return (fArr[7] * f11) + (fArr[4] * f10) + (fArr[1] * f9);
    }

    public static final int n(int i9, int i10) {
        return i9 << (((i10 % 10) * 3) + 1);
    }

    public static final float n0(float[] fArr, float f9, float f10, float f11) {
        androidx.appcompat.app.AppCompatDialog(fArr, "lhs");
        return (fArr[8] * f11) + (fArr[5] * f10) + (fArr[2] * f9);
    }

    public static void o(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static final k3.c0 o0(c cVar) {
        k3.d0 d0Var = new k3.d0();
        cVar.invoke(d0Var);
        boolean z = d0Var.f5965b;
        l0 l0Var = d0Var.f5964a;
        l0Var.getClass();
        l0Var.getClass();
        int i9 = d0Var.f5966c;
        boolean z8 = d0Var.f5967d;
        l0Var.getClass();
        l0Var.getClass();
        l0Var.getClass();
        l0Var.getClass();
        return new k3.c0(z, false, i9, false, z8, l0Var.f1802a, l0Var.f1803b, l0Var.f1804c, l0Var.f1805d);
    }

    public static void p(String str) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException(str);
        }
    }

    public static a8.p p0(String... strArr) throws CloneNotSupportedException {
        if (strArr.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values".toString());
        }
        Object objClone = strArr.clone();
        if (objClone == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
        }
        String[] strArr2 = (String[]) objClone;
        int length = strArr2.length;
        for (int i9 = 0; i9 < length; i9++) {
            String str = strArr2[i9];
            if (str == null) {
                throw new IllegalArgumentException("Headers cannot be null".toString());
            }
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            strArr2[i9] = r7.i.Z0(str).toString();
        }
        o7.c cVarM0 = androidx.appcompat.app.AppCompatDialog0(d.v0(0, strArr2.length), 2);
        int i10 = cVarM0.f6869s;
        int i11 = cVarM0.f6870t;
        int i12 = cVarM0.f6871u;
        if (i12 < 0 ? i10 >= i11 : i10 <= i11) {
            while (true) {
                String str2 = strArr2[i10];
                String str3 = strArr2[i10 + 1];
                q(str2);
                y(str3, str2);
                if (i10 == i11) {
                    break;
                }
                i10 += i12;
            }
        }
        return new a8.p(strArr2);
    }

    public static void q(String str) {
        if (str.length() <= 0) {
            throw new IllegalArgumentException("name is empty".toString());
        }
        int length = str.length();
        for (int i9 = 0; i9 < length; i9++) {
            char cCharAt = str.charAt(i9);
            if ('!' > cCharAt || '~' < cCharAt) {
                throw new IllegalArgumentException(b8.c.g("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i9), str).toString());
            }
        }
    }

    public static final ArrayList q0(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalArgumentException("x and y must be the same length");
        }
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("At least one point must be provided");
        }
        int size = 2 >= arrayList.size() ? arrayList.size() - 1 : 2;
        ArrayList arrayList3 = new ArrayList(3);
        for (int i9 = 0; i9 < 3; i9++) {
            arrayList3.add(Float.valueOf(0.0f));
        }
        int size2 = arrayList.size();
        int i10 = size + 1;
        d.g0 g0Var = new d.g0(i10, size2);
        for (int i11 = 0; i11 < size2; i11++) {
            g0Var.y(1.0f, 0, i11);
            for (int i12 = 1; i12 < i10; i12++) {
                g0Var.y(((Number) arrayList.get(i11)).floatValue() * g0Var.u(i12 - 1, i11), i12, i11);
            }
        }
        d.g0 g0Var2 = new d.g0(i10, size2);
        d.g0 g0Var3 = new d.g0(i10, i10);
        int i13 = 0;
        while (i13 < i10) {
            for (int i14 = 0; i14 < size2; i14++) {
                g0Var2.y(g0Var.u(i13, i14), i13, i14);
            }
            for (int i15 = 0; i15 < i13; i15++) {
                float fP = g0Var2.w(i13).p(g0Var2.w(i15));
                for (int i16 = 0; i16 < size2; i16++) {
                    g0Var2.y(g0Var2.u(i13, i16) - (g0Var2.u(i15, i16) * fP), i13, i16);
                }
            }
            p0 p0VarW = g0Var2.w(i13);
            float fSqrt = (float) Math.sqrt(p0VarW.p(p0VarW));
            if (fSqrt < 1.0E-6d) {
                throw new IllegalArgumentException("Vectors are linearly dependent or zero so no solution. TODO(shepshapard), actually determine what this means");
            }
            float f9 = 1.0f / fSqrt;
            for (int i17 = 0; i17 < size2; i17++) {
                g0Var2.y(g0Var2.u(i13, i17) * f9, i13, i17);
            }
            int i18 = 0;
            while (i18 < i10) {
                g0Var3.y(i18 < i13 ? 0.0f : g0Var2.w(i13).p(g0Var.w(i18)), i13, i18);
                i18++;
            }
            i13++;
        }
        p0 p0Var = new p0(size2);
        for (int i19 = 0; i19 < size2; i19++) {
            ((Float[]) p0Var.f1840t)[i19] = Float.valueOf(((Number) arrayList2.get(i19)).floatValue() * 1.0f);
        }
        for (int i20 = size; -1 < i20; i20--) {
            arrayList3.set(i20, Float.valueOf(g0Var2.w(i20).p(p0Var)));
            int i21 = i20 + 1;
            if (i21 <= size) {
                int i22 = size;
                while (true) {
                    arrayList3.set(i20, Float.valueOf(((Number) arrayList3.get(i20)).floatValue() - (((Number) arrayList3.get(i22)).floatValue() * g0Var3.u(i20, i22))));
                    if (i22 != i21) {
                        i22--;
                    }
                }
            }
            arrayList3.set(i20, Float.valueOf(((Number) arrayList3.get(i20)).floatValue() / g0Var3.u(i20, i20)));
        }
        return arrayList3;
    }

    public static void r(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Given String is empty or null");
        }
    }

    public static int r0(Object obj, Object obj2, int i9, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iC0 = C0(obj);
        int i10 = iC0 & i9;
        int iD0 = D0(i10, obj3);
        if (iD0 == 0) {
            return -1;
        }
        int i11 = ~i9;
        int i12 = iC0 & i11;
        int i13 = -1;
        while (true) {
            int i14 = iD0 - 1;
            int i15 = iArr[i14];
            if ((i15 & i11) == i12 && recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.w(obj, objArr[i14]) && (objArr2 == null || recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.w(obj2, objArr2[i14]))) {
                int i16 = i15 & i9;
                if (i13 == -1) {
                    E0(i10, i16, obj3);
                } else {
                    iArr[i13] = g0(iArr[i13], i16, i9);
                }
                return i14;
            }
            int i17 = i15 & i9;
            if (i17 == 0) {
                return -1;
            }
            i13 = i14;
            iD0 = i17;
        }
    }

    public static void s(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void s0(String str, String str2) {
        File file = new File(str);
        try {
            File file2 = new File(str2);
            if (file2.exists() && !file2.delete()) {
                throw new IOException("Deletion Failed");
            }
            if (!file.renameTo(file2)) {
                throw new IOException("Rename Failed");
            }
            if (file.exists()) {
                file.delete();
            }
        } catch (Throwable th) {
            if (file.exists()) {
                file.delete();
            }
            throw th;
        }
    }

    public static void t() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            String name = looperMyLooper.getThread().getName();
            if (name == "GoogleApiHandler" || (name != null && name.equals("GoogleApiHandler"))) {
                throw new IllegalStateException("Must not be called on GoogleApiHandler thread.");
            }
        }
    }

    public static final boolean t0(u1 u1Var, u1 u1Var2) {
        c0.d dVar;
        return u1Var == null || u1Var.f2630b == null || (dVar = u1Var.f2631c) == null || !dVar.a() || d.c(u1Var, u1Var2) || d.c(u1Var.f2631c, u1Var2.f2631c);
    }

    public static void u(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IllegalStateException(str);
        }
    }

    public static final u.g0 u0(int i9, i7.h hVar, float f9, u.y yVar) {
        y1.m(i9, "orientation");
        y1.m(1, "crossAxisSize");
        return new u.g0(i9, hVar, f9, yVar);
    }

    public static void v(Object obj) {
        if (obj == null) {
            throw new NullPointerException("null reference");
        }
    }

    public static final androidx.compose.ui.Modifier v0(androidx.compose.ui.Modifier oVar, boolean z, c cVar) {
        androidx.appcompat.app.AppCompatDialog(oVar, "<this>");
        androidx.appcompat.app.AppCompatDialog(cVar, "properties");
        return oVar.c(new i1.h(z, cVar, recovered.androidx.compose.ui.platform.MergedPlatform.M));
    }

    public static void w(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static final void w0(View view, androidx.lifecycle.v vVar) {
        androidx.appcompat.app.AppCompatDialog(view, "<this>");
        view.setTag(R.id.view_tree_lifecycle_owner, vVar);
    }

    public static void x(String str, boolean z) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(str));
        }
    }

    public static void x0(TextView textView, int i9) {
        h.m(i9);
        if (Build.VERSION.SDK_INT >= 28) {
            v2.t.c(textView, i9);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i10 = v2.p.a(textView) ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i9 > Math.abs(i10)) {
            textView.setPadding(textView.getPaddingLeft(), i9 + i10, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static void y(String str, String str2) {
        int length = str.length();
        for (int i9 = 0; i9 < length; i9++) {
            char cCharAt = str.charAt(i9);
            if (cCharAt != '\t' && (' ' > cCharAt || '~' < cCharAt)) {
                throw new IllegalArgumentException(b8.c.g("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(cCharAt), Integer.valueOf(i9), str2, str).toString());
            }
        }
    }

    public static void y0(TextView textView, int i9) {
        h.m(i9);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i10 = v2.p.a(textView) ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i9 > Math.abs(i10)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i9 - i10);
        }
    }

    public static final float[] z(float[] fArr, float[] fArr2, float[] fArr3) {
        androidx.appcompat.app.AppCompatDialog(fArr, "matrix");
        k0(fArr, fArr2);
        k0(fArr, fArr3);
        return i0(a0(fArr), j0(new float[]{fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]}, fArr));
    }

    public static void z0(TextView textView, int i9) {
        if (Build.VERSION.SDK_INT >= 23) {
            textView.setTextAppearance(i9);
        } else {
            textView.setTextAppearance(textView.getContext(), i9);
        }
    }

    public abstract boolean H(f1.c cVar);

    public abstract Object Q(f1.i iVar);

    public abstract int k(int i9, androidx.compose.ui.unit.LayoutDirection iVar, i0 i0Var);
}
