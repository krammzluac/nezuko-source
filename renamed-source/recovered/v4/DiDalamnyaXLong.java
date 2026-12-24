// [reconstructed] Original obfuscated name: v4.d
// [reconstructed] Recovered name: recovered.v4.DiDalamnyaXLong (confidence: Tinggi (bucket))
// [reconstructed] Evidence: `r6.a` memanggil `d.X(...)` berulang; string `"Parameter specified as non-null is null: method ..., parameter ..."`; pemakaian Nezuko `d.m(state, "state")`, `v4.d.l(view, "requireViewById<View>(activity, viewId)")`; file 56 KB juga berisi method Material/OkHttp/coroutines
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.v4;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.InputEvent;
import android.view.View;
import android.widget.ImageView;
import recovered.c0.PathBuilderVector;
import c7.f;
import c7.k;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.internal.CheckableImageButton;
import com.google.androiandroidx.appcompat.app.AppCompatDialogaterial.textfield.TextInputLayout;
import f6.l;
import f6.t;
import j7.s;
import recovererecovered.d.HandlerAppCompatDialogHandler7.CoroutinesCollectionsSocket;
import java.net.IDN;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import recovered.r.DpTextUnitLayoutNodeEmit;
import r2.y0;
import r7.h;
import r7.i;
import androidx.compose.ui.graphics.SolidColor;
import s7.g1;
import s7.h0;
import s7.h1;
import s7.i0;
import s7.n1;
import s7.o;
import s7.t1;
import s7.u1;
import s7.x0;
import kotlinx.coroutines.CoroutineScope;
import v7.c0;
import v7.f0;
import v7.g;
import v7.j;
import v7.m0;
import v7.n0;
import v7.p0;
import v7.q;
import v7.r;
import v7.u;
import v7.x;
import recovered.w0.VectorStatikKosong;
import androidx.compose.ui.graphics.vector.ImageVector;
import recovered.w4.FirebaseAnalyticsAndroidXDrawable;
import y6.m;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class DiDalamnyaXLong {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static e f9159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static e f9160b;

    public static String A(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String name = d.class.getName();
        int i9 = 0;
        while (!stackTrace[i9].getClassName().equals(name)) {
            i9++;
        }
        while (stackTrace[i9].getClassName().equals(name)) {
            i9++;
        }
        StackTraceElement stackTraceElement = stackTrace[i9];
        return "Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0062  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e A[LOOP:2: B:25:0x004c->B:50:0x008e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b0 A[LOOP:1: B:56:0x00a3->B:60:0x00b0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x00b6 A[EDGE_INSN: B:82:0x00b6->B:61:0x00b6 BREAK  A[LOOP:1: B:56:0x00a3->B:60:0x00b0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x00a0 A[SYNTHETIC] */
    public static final InetAddress B(int i9, int i10, String str) {
        int i11;
        int i12;
        char cCharAt;
        int i13;
        int i14;
        int iO;
        int i15 = 16;
        byte[] bArr = new byte[16];
        boolean z = false;
        int i16 = 0;
        int i17 = -1;
        int i18 = -1;
        int i19 = i9;
        while (i19 < i10) {
            if (i16 == i15) {
                return null;
            }
            int i20 = i19 + 2;
            if (i20 <= i10 && i.T0(str, "::", i19, z)) {
                if (i17 != -1) {
                    return null;
                }
                i16 += 2;
                i17 = i16;
                if (i20 == i10) {
                    break;
                }
                i18 = i20;
                i19 = i18;
                i13 = 0;
                while (i19 < i10) {
                    iO = b8.c.o(str.charAt(i19));
                    if (iO == -1) {
                        break;
                        break;
                    }
                    i13 = (i13 << 4) + iO;
                    i19++;
                }
                i14 = i19 - i18;
                if (i14 != 0) {
                }
                return null;
            }
            if (i16 != 0) {
                if (!i.T0(str, ":", i19, z)) {
                    if (i.T0(str, ".", i19, z)) {
                        int i21 = i16 - 2;
                        int i22 = i21;
                        while (i18 < i10) {
                            if (i22 != i15) {
                                if (i22 == i21) {
                                    i11 = i18;
                                    i12 = 0;
                                    while (i11 < i10) {
                                        cCharAt = str.charAt(i11);
                                        if (v(cCharAt, 48) < 0 || v(cCharAt, 57) > 0) {
                                            break;
                                        }
                                        if ((i12 != 0 || i18 == i11) && (i12 = ((i12 * 10) + cCharAt) - 48) <= 255) {
                                            i11++;
                                        }
                                    }
                                    if (i11 - i18 == 0) {
                                        bArr[i22] = (byte) i12;
                                        i22++;
                                        i18 = i11;
                                        i15 = 16;
                                    }
                                } else if (str.charAt(i18) == '.') {
                                    i18++;
                                    i11 = i18;
                                    i12 = 0;
                                    while (i11 < i10) {
                                        cCharAt = str.charAt(i11);
                                        if (v(cCharAt, 48) < 0) {
                                            break;
                                        }
                                        break;
                                        break;
                                    }
                                    if (i11 - i18 == 0) {
                                        bArr[i22] = (byte) i12;
                                        i22++;
                                        i18 = i11;
                                        i15 = 16;
                                    }
                                }
                            }
                        }
                        if (i22 == i16 + 2) {
                            i16 += 2;
                            break;
                        }
                    }
                    return null;
                }
                i19++;
            }
            i18 = i19;
            i19 = i18;
            i13 = 0;
            while (i19 < i10) {
                iO = b8.c.o(str.charAt(i19));
                if (iO == -1) {
                    break;
                }
                i13 = (i13 << 4) + iO;
                i19++;
            }
            i14 = i19 - i18;
            if (i14 != 0 || i14 > 4) {
                return null;
            }
            int i23 = i16 + 1;
            bArr[i16] = (byte) ((i13 >>> 8) & 255);
            i16 += 2;
            bArr[i23] = (byte) (i13 & 255);
            i15 = 16;
            z = false;
        }
        if (i16 != 16) {
            if (i17 == -1) {
                return null;
            }
            int i24 = i16 - i17;
            System.arraycopy(bArr, i17, bArr, 16 - i24, i24);
            Arrays.fill(bArr, i17, (16 - i16) + i17, (byte) 0);
        }
        return InetAddress.getByAddress(bArr);
    }

    public static final v7.e C(v7.e eVar) {
        if (eVar instanceof n0) {
            return eVar;
        }
        j jVar = j.f9334s;
        v7.i iVar = v7.i.f9330s;
        if (eVar instanceof v7.d) {
            v7.d dVar = (v7.d) eVar;
            if (dVar.f9311t == jVar && dVar.f9312u == iVar) {
                return eVar;
            }
        }
        return new v7.d(eVar);
    }

    public static final boolean D(char c9, char c10, boolean z) {
        if (c9 == c10) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c9);
        char upperCase2 = Character.toUpperCase(c10);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static final boolean E(int i9, int i10) {
        return i9 == i10;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    /* JADX WARN: Code duplicated, block: B:32:0x007c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x0068, please report this as an issue */
    public static final Object F(v7.e eVar, kotlin.jvm.functions.Function2 eVar2, kotlin.coroutines.Continuation eVar3) {
        r rVar;
        kotlin.jvm.functions.Function2 eVar4;
        s sVar;
        w7.a e9;
        q qVar;
        if (eVar3 instanceof r) {
            rVar = (r) eVar3;
            int i9 = rVar.f9381w;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                rVar.f9381w = i9 - Integer.MIN_VALUE;
            } else {
                rVar = new r(eVar3);
            }
        } else {
            rVar = new r(eVar3);
        }
        Object obj = rVar.f9380v;
        Object obj2 = kotlin.coroutines.intrinsics.CoroutineSingletons.f4017s;
        int i10 = rVar.f9381w;
        Object obj3 = w7.c.f10453b;
        if (i10 == 0) {
            c6.w(obj);
            s sVar2 = new s();
            sVar2.f5715s = obj3;
            q qVar2 = new q(eVar2, sVar2);
            try {
                rVar.f9377s = eVar2;
                rVar.f9378t = sVar2;
                rVar.f9379u = qVar2;
                rVar.f9381w = 1;
                if (eVar.c(qVar2, rVar) != obj2) {
                    eVar4 = eVar2;
                    sVar = sVar2;
                    obj2 = sVar.f5715s;
                    if (obj2 == obj3) {
                        throw new NoSuchElementException("Expected at least one element matching the predicate " + eVar4);
                    }
                }
            } catch (w7.a e10) {
                eVar4 = eVar2;
                sVar = sVar2;
                e9 = e10;
                qVar = qVar2;
                if (e9.f10444s != qVar) {
                    throw e9;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            qVar = rVar.f9379u;
            sVar = rVar.f9378t;
            eVar4 = rVar.f9377s;
            try {
                c6.w(obj);
            } catch (w7.a e11) {
                e9 = e11;
                if (e9.f10444s != qVar) {
                    throw e9;
                }
            }
            obj2 = sVar.f5715s;
            if (obj2 == obj3) {
                throw new NoSuchElementException("Expected at least one element matching the predicate " + eVar4);
            }
        }
        return obj2;
    }

    public static final c7.j G(c7.j jVar, c7.j jVar2, boolean z) {
        Boolean bool = Boolean.FALSE;
        s7.r rVar = s7.r.f8657u;
        boolean zBooleanValue = ((Boolean) jVar.y(bool, rVar)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) jVar2.y(bool, rVar)).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return jVar.H(jVar2);
        }
        s sVar = new s();
        sVar.f5715s = jVar2;
        k kVar = k.f2744s;
        c7.j jVar3 = (c7.j) jVar.y(kVar, new h(sVar, z, 2));
        if (zBooleanValue2) {
            sVar.f5715s = ((c7.j) sVar.f5715s).y(kVar, s7.r.f8656t);
        }
        return jVar3.H((c7.j) sVar.f5715s);
    }

    public static f6.c H(String str, g6.j jVar) {
        recovered.f6.Okhttp3DispatcherBucketTercampur bVar = new recovered.f6.Okhttp3DispatcherBucketTercampur(q6.a.class, new Class[0]);
        bVar.f4365b = 1;
        bVar.a(l.a(Context.class));
        bVar.f4369f = new q6.d(0, jVar, str);
        return bVar.b();
    }

    public static final e I() {
        e eVar = f9159a;
        if (eVar != null) {
            return eVar;
        }
        recovered.w0.ImageVectorBuilder dVar = new recovered.w0.ImageVectorBuilder("Filled.Chat");
        int i9 = b1.f9434a;
        g0 g0Var = new g0(recovered.s0.AndroidxComposeUiGraphics.f8397b);
        r1 r1Var = new r1(0);
        r1Var.i(20.0f, 2.0f);
        r1Var.g(4.0f, 2.0f);
        r1Var.d(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        r1Var.g(2.0f, 22.0f);
        r1Var.h(4.0f, -4.0f);
        r1Var.f(14.0f);
        r1Var.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r1Var.g(22.0f, 4.0f);
        r1Var.d(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r1Var.b();
        r1Var.i(6.0f, 9.0f);
        r1Var.f(12.0f);
        r1Var.m(2.0f);
        r1Var.g(6.0f, 11.0f);
        r1Var.g(6.0f, 9.0f);
        r1Var.b();
        r1Var.i(14.0f, 14.0f);
        r1Var.g(6.0f, 14.0f);
        r1Var.m(-2.0f);
        r1Var.f(8.0f);
        r1Var.m(2.0f);
        r1Var.b();
        r1Var.i(18.0f, 8.0f);
        r1Var.g(6.0f, 8.0f);
        r1Var.g(6.0f, 6.0f);
        r1Var.f(12.0f);
        r1Var.m(2.0f);
        r1Var.b();
        recovered.w0.ImageVectorBuilder.a(dVar, r1Var.f2607a, g0Var);
        e eVarB = dVar.b();
        f9159a = eVarB;
        return eVarB;
    }

    public static final Class J(p7.b bVar) {
        m(bVar, "<this>");
        Class clsA = ((j7.c) bVar).a();
        if (!clsA.isPrimitive()) {
            return clsA;
        }
        String name = clsA.getName();
        switch (name.hashCode()) {
            case -1325958191:
                return !name.equals("double") ? clsA : Double.class;
            case 104431:
                return !name.equals("int") ? clsA : Integer.class;
            case 3039496:
                return !name.equals("byte") ? clsA : Byte.class;
            case 3052374:
                return !name.equals("char") ? clsA : Character.class;
            case 3327612:
                return !name.equals("long") ? clsA : Long.class;
            case 3625364:
                return !name.equals("void") ? clsA : Void.class;
            case 64711720:
                return !name.equals("boolean") ? clsA : Boolean.class;
            case 97526364:
                return !name.equals("float") ? clsA : Float.class;
            case 109413500:
                return !name.equals("short") ? clsA : Short.class;
            default:
                return clsA;
        }
    }

    public static int K(List list) {
        m(list, "<this>");
        return list.size() - 1;
    }

    public static final s7.h M(kotlin.coroutines.Continuation eVar) {
        s7.h hVar;
        s7.h hVar2;
        if (!(eVar instanceof x7.h)) {
            return new s7.h(1, eVar);
        }
        x7.h hVar3 = (x7.h) eVar;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = x7.h.z;
            Object obj = atomicReferenceFieldUpdater.get(hVar3);
            androidx.emoji2.text.r rVar = x7.a.f10637d;
            hVar = null;
            if (obj == null) {
                atomicReferenceFieldUpdateandroidx.compose.foundation.BorderStrokeet(hVar3, rVar);
                hVar2 = null;
                break;
            }
            if (obj instanceof s7.h) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(hVar3, obj, rVar)) {
                        hVar2 = (s7.h) obj;
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(hVar3) == obj);
            } else if (obj != rVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (hVar2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = s7.h.f8623y;
            Object obj2 = atomicReferenceFieldUpdater2.get(hVar2);
            if (!(obj2 instanceof o) || ((o) obj2).f8644d == null) {
                s7.h.f8622x.set(hVar2, 536870911);
                atomicReferenceFieldUpdater2.set(hVar2, s7.b.f8600s);
                hVar = hVar2;
            } else {
                hVar2.l();
            }
            if (hVar != null) {
                return hVar;
            }
        }
        return new s7.h(2, eVar);
    }

    public static kotlin.coroutines.Continuation N(kotlin.coroutines.Continuation eVar) {
        kotlin.coroutines.Continuation eVarIntercepted;
        m(eVar, "<this>");
        e7.c cVar = eVar instanceof e7.c ? (e7.c) eVar : null;
        return (cVar == null || (eVarIntercepted = cVar.intercepted()) == null) ? eVar : eVarIntercepted;
    }

    public static /* synthetic */ i0 O(x0 x0Var, boolean z, s7.b1 b1Var, int i9) {
        if ((i9 & 1) != 0) {
            z = false;
        }
        return ((g1) x0Var).Q(z, (i9 & 2) != 0, b1Var);
    }

    public static boolean P(View view) {
        WeakHashMap weakHashMap = y0.f7923a;
        return r2.i0.d(view) == 1;
    }

    public static final boolean Q(char c9) {
        return Character.isWhitespace(c9) || Character.isSpaceChar(c9);
    }

    public static y6.c R(kotlin.jvm.functions.Function0 aVar) {
        y1.m(3, "mode");
        int iE = q.i.e(3);
        if (iE == 0) {
            return new y6.i(aVar);
        }
        y6.k kVar = y6.k.f10896a;
        if (iE == 1) {
            y6.h hVar = new y6.h();
            hVar.f10890s = aVar;
            hVar.f10891t = kVar;
            return hVar;
        }
        if (iE != 2) {
            throw new androidx.fragment.app.q();
        }
        m mVar = new m();
        mVar.f10898s = aVar;
        mVar.f10899t = kVar;
        return mVar;
    }

    public static y6.i S(kotlin.jvm.functions.Function0 aVar) {
        m(aVar, "initializer");
        return new y6.i(aVar);
    }

    public static List T(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        l(listSingletonList, "singletonList(element)");
        return listSingletonList;
    }

    public static List U(Object... objArr) {
        m(objArr, "elements");
        return objArr.length > 0 ? z6.k.A(objArr) : z6.q.f11103s;
    }

    public static ArrayList V(Object... objArr) {
        m(objArr, "elements");
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new z6.i(objArr, true));
    }

    public static final c7.j W(y yVar, c7.j jVar) {
        c7.j jVarG = G(yVar.l(), jVar, true);
        y7.d dVar = h0.f8626a;
        return (jVarG == dVar || jVarG.f(f.f2742s) != null) ? jVarG : jVarG.H(dVar);
    }

    public static long decryptorMixer(long j5) {
        short s6 = (short) (j5 & 65535);
        short s8 = (short) ((j5 >>> 16) & 65535);
        short s9 = (short) (s6 + s8);
        short s10 = (short) (s8 ^ s6);
        return ((((long) ((short) ((s10 >>> 22) | (s10 << 10)))) | (((long) ((short) (((short) ((s9 >>> 23) | (s9 << 9))) + s6))) << 16)) << 16) | ((long) ((short) (((short) (((short) ((s6 << 13) | (s6 >>> 19))) ^ s10)) ^ (s10 << 5))));
    }

    public static List Y(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : T(list.get(0));
        }
        return z6.q.f11103s;
    }

    public static PorterDuff.Mode Z(int i9, PorterDuff.Mode mode) {
        if (i9 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i9 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i9 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i9) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static void a(StringBuilder sb, Object obj, kotlin.jvm.functions.Function1 cVar) {
        CharSequence charSequenceValueOf;
        if (cVar == null) {
            if (obj != null && !(obj instanceof CharSequence)) {
                if (obj instanceof Character) {
                    sb.append(((Character) obj).charValue());
                    return;
                }
                charSequenceValueOf = String.valueOf(obj);
            }
            sb.append(charSequenceValueOf);
        }
        obj = cVar.invoke(obj);
        charSequenceValueOf = (CharSequence) obj;
        sb.append(charSequenceValueOf);
    }

    public static void a0(AnimatorSet animatorSet, ArrayList arrayList) {
        int size = arrayList.size();
        long jMax = 0;
        for (int i9 = 0; i9 < size; i9++) {
            Animator animator = (Animator) arrayList.get(i9);
            jMax = Math.max(jMax, animator.getDuration() + animator.getStartDelay());
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
        valueAnimatorOfInt.setDuration(jMax);
        arrayList.add(0, valueAnimatorOfInt);
        animatorSet.playTogether(arrayList);
    }

    public static void b(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = recovered.s4.ComposeUnitParcelFirebase.s0(drawable).mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                l2.b.h(drawable, colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
                l2.b.h(drawable, ColorStateList.valueOf(colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                l2.b.i(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public static final void b0(kotlin.coroutines.Continuation eVar) {
        m(eVar, "frame");
    }

    public static boolean c(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static void c0(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor());
        Drawable drawableMutate = recovered.s4.ComposeUnitParcelFirebase.s0(drawable).mutate();
        l2.b.h(drawableMutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    public static ArrayList DiDalamnyaXLong(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new z6.i(objArr, true));
    }

    public static String e(int i9, int i10, String str) {
        if (i9 < 0) {
            return c6.r("%s (%s) must not be negative", str, Integer.valueOf(i9));
        }
        if (i10 >= 0) {
            return c6.r("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i9), Integer.valueOf(i10));
        }
        StringBuilder sb = new StringBuilder(26);
        sb.append("negative size: ");
        sb.append(i10);
        throw new IllegalArgumentException(sb.toString());
    }

    public static int f(ArrayList arrayList, Comparable comparable) {
        int size = arrayList.size();
        m(arrayList, "<this>");
        int size2 = arrayList.size();
        int i9 = 0;
        if (size < 0) {
            throw new IllegalArgumentException("fromIndex (0) is greater than toIndex (" + size + ").");
        }
        if (size > size2) {
            throw new IndexOutOfBoundsException("toIndex (" + size + ") is greater than size (" + size2 + ").");
        }
        int i10 = size - 1;
        while (i9 <= i10) {
            int i11 = (i9 + i10) >>> 1;
            int iD = c6.d((Comparable) arrayList.get(i11), comparable);
            if (iD < 0) {
                i9 = i11 + 1;
            } else {
                if (iD <= 0) {
                    return i11;
                }
                i10 = i11 - 1;
            }
        }
        return -(i9 + 1);
    }

    public static TypedValue f0(Context context, int i9) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i9, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static void g(long j5, m8.e eVar, int i9, ArrayList arrayList, int i10, int i11, ArrayList arrayList2) {
        int i12;
        int i13;
        m8.e eVar2;
        int i14;
        int i15;
        int i16 = i9;
        int i17 = 0;
        int i18 = 1;
        if (!(i10 < i11)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        for (int i19 = i10; i19 < i11; i19++) {
            if (((m8.h) arrayList.get(i19)).b() < i16) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        }
        m8.h hVar = (m8.h) arrayList.get(i10);
        m8.h hVar2 = (m8.h) arrayList.get(i11 - 1);
        if (i16 == hVar.b()) {
            int iIntValue = ((Number) arrayList2.get(i10)).intValue();
            int i20 = i10 + 1;
            m8.h hVar3 = (m8.h) arrayList.get(i20);
            i12 = i20;
            i13 = iIntValue;
            hVar = hVar3;
        } else {
            i12 = i10;
            i13 = -1;
        }
        if (hVar.e(i16) != hVar2.e(i16)) {
            for (int i21 = i12 + 1; i21 < i11; i21++) {
                if (((m8.h) arrayList.get(i21 - 1)).e(i16) != ((m8.h) arrayList.get(i21)).e(i16)) {
                    i18++;
                }
            }
            long j9 = 4;
            long j10 = ((long) (i18 * 2)) + (eVar.f6562t / j9) + j5 + ((long) 2);
            eVar.J(i18);
            eVar.J(i13);
            for (int i22 = i12; i22 < i11; i22++) {
                int iE = ((m8.h) arrayList.get(i22)).e(i16);
                if (i22 == i12 || iE != ((m8.h) arrayList.get(i22 - 1)).e(i16)) {
                    eVar.J(iE & 255);
                }
            }
            m8.e eVar3 = new m8.e();
            while (i12 < i11) {
                byte bE = ((m8.h) arrayList.get(i12)).e(i16);
                int i23 = i12 + 1;
                int i24 = i23;
                while (true) {
                    if (i24 >= i11) {
                        i14 = i11;
                        break;
                    } else {
                        if (bE != ((m8.h) arrayList.get(i24)).e(i16)) {
                            i14 = i24;
                            break;
                        }
                        i24++;
                    }
                }
                if (i23 == i14 && i16 + 1 == ((m8.h) arrayList.get(i12)).b()) {
                    eVar.J(((Number) arrayList2.get(i12)).intValue());
                    i15 = i14;
                } else {
                    eVar.J(((int) ((eVar3.f6562t / j9) + j10)) * (-1));
                    i15 = i14;
                    g(j10, eVar3, i16 + 1, arrayList, i12, i15, arrayList2);
                }
                eVar3 = eVar3;
                i12 = i15;
                j9 = j9;
            }
            eVar2 = eVar3;
        } else {
            int iMin = Math.min(hVar.b(), hVar2.b());
            for (int i25 = i16; i25 < iMin && hVar.e(i25) == hVar2.e(i25); i25++) {
                i17++;
            }
            long j11 = 4;
            long j12 = (eVar.f6562t / j11) + j5 + ((long) 2) + ((long) i17) + 1;
            eVar.J(-i17);
            eVar.J(i13);
            int i26 = i16 + i17;
            while (i16 < i26) {
                eVar.J(hVar.e(i16) & 255);
                i16++;
            }
            if (i12 + 1 == i11) {
                if (i26 != ((m8.h) arrayList.get(i12)).b()) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                eVar.J(((Number) arrayList2.get(i12)).intValue());
                return;
            } else {
                eVar2 = new m8.e();
                eVar.J(((int) ((eVar2.f6562t / j11) + j12)) * (-1));
                g(j12, eVar2, i26, arrayList, i12, i11, arrayList2);
            }
        }
        eVar.G(eVar2);
    }

    public static boolean g0(Context context, int i9, boolean z) {
        TypedValue typedValueF0 = f0(context, i9);
        if (typedValueF0 == null || typedValueF0.type != 18) {
            return z;
        }
        return typedValueF0.data != 0;
    }

    public static void h(int i9, int i10) {
        String strR;
        if (i9 < 0 || i9 >= i10) {
            if (i9 < 0) {
                strR = c6.r("%s (%s) must not be negative", "index", Integer.valueOf(i9));
            } else {
                if (i10 < 0) {
                    StringBuilder sb = new StringBuilder(26);
                    sb.append("negative size: ");
                    sb.append(i10);
                    throw new IllegalArgumentException(sb.toString());
                }
                strR = c6.r("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i9), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strR);
        }
    }

    public static TypedValue h0(int i9, Context context, String str) {
        TypedValue typedValueF0 = f0(context, i9);
        if (typedValueF0 != null) {
            return typedValueF0;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i9)));
    }

    public static final void i(int i9, int i10) {
        if (i9 < 0 || i9 >= i10) {
            throw new IndexOutOfBoundsException(recovered.a2.StringBuilderConstraintLayoutCompose.m("index: ", i9, ", size: ", i10));
        }
    }

    public static void i0(String str, RuntimeException runtimeException) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i9 = -1;
        for (int i10 = 0; i10 < length; i10++) {
            if (str.equals(stackTrace[i10].getClassName())) {
                i9 = i10;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i9 + 1, length));
    }

    public static void j(Object obj) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException();
        i0(d.class.getName(), nullPointerException);
        throw nullPointerException;
    }

    public static void j0(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        WeakHashMap weakHashMap = y0.f7923a;
        boolean zA = r2.g0.a(checkableImageButton);
        boolean z = onLongClickListener != null;
        boolean z8 = zA || z;
        checkableImageButton.setFocusable(z8);
        checkableImageButton.setClickable(zA);
        checkableImageButton.setPressable(zA);
        checkableImageButton.setLongClickable(z);
        r2.h0.s(checkableImageButton, z8 ? 1 : 2);
    }

    public static void k(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str);
        i0(d.class.getName(), nullPointerException);
        throw nullPointerException;
    }

    public static void k0(kotlin.jvm.functions.Function2 eVar, s7.a aVar, s7.a aVar2) {
        try {
            x7.a.c(N(z(aVar, aVar2, eVar)), kotlin.Unit.f10897a, null);
        } catch (Throwable th) {
            aVar2.resumeWith(c6.i(th));
            throw th;
        }
    }

    public static void l(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str.concat(" must not be null"));
        i0(d.class.getName(), nullPointerException);
        throw nullPointerException;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final x l0(g gVar, x7.e eVar, m0 m0Var, Float f9) {
        d0.d dVar;
        w7.g gVar2;
        v7.e eVarF;
        u7.g.f9051recovered.q.AnimateAsStateKtetClass();
        int i9 = u7.f.f9050b;
        if (1 >= i9) {
            i9 = 1;
        }
        int i10 = i9 - 1;
        boolean z = gVar instanceof w7.g;
        u7.a aVar = u7.a.f9016s;
        if (!z || (eVarF = (gVar2 = (w7.g) gVar).f()) == null) {
            dVar = new d0.d(i10, k.f2744s, aVar, gVar);
        } else {
            u7.a aVar2 = gVar2.f10463u;
            int i11 = gVar2.f10462t;
            if (i11 != -3 && i11 != -2 && i11 != 0) {
                i10 = i11;
            } else if (aVar2 != aVar || i11 == 0) {
                i10 = 0;
            }
            dVar = new d0.d(i10, gVar2.f10461s, aVar2, eVarF);
        }
        p0 p0VarB = c0.b(f9);
        c7.j jVar = (c7.j) dVar.f3800d;
        v7.e eVar2 = (v7.e) dVar.f3798b;
        int i12 = c(m0Var, f0.f9319a) ? 1 : 4;
        u uVar = new u(m0Var, eVar2, p0VarB, f9, null);
        c7.j jVarW = W(eVar, jVar);
        s7.a h1Var = i12 == 2 ? new h1(jVarW, uVar) : new n1(jVarW, true);
        h1Var.f0(i12, h1Var, uVar);
        return new x(p0VarB);
    }

    public static void m(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(A(str));
        i0(d.class.getName(), nullPointerException);
        throw nullPointerException;
    }

    public static o7.c m0(o7.c cVar, int i9) {
        m(cVar, "<this>");
        boolean z = i9 > 0;
        Integer numValueOf = Integer.valueOf(i9);
        m(numValueOf, "step");
        if (z) {
            if (cVar.f6871u <= 0) {
                i9 = -i9;
            }
            return new o7.c(cVar.f6869s, cVar.f6870t, i9);
        }
        throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + '.');
    }

    public static void n(int i9, int i10) {
        if (i9 < 0 || i9 > i10) {
            throw new IndexOutOfBoundsException(e(i9, i10, "index"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0063  */
    /* JADX WARN: Code duplicated, block: B:33:0x006c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0076  */
    /* JADX WARN: Code duplicated, block: B:40:0x0088 A[LOOP:0: B:25:0x0052->B:40:0x0088, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0092  */
    /* JADX WARN: Code duplicated, block: B:44:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x0020 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0022 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0022 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0020 A[SYNTHETIC] */
    public static final long n0(String str, long j5, long j9, long j10) {
        String property;
        boolean z;
        long j11;
        long j12;
        String str2;
        Long lValueOf;
        int iDigit;
        long j13;
        long j14;
        int i9 = x7.x.f10679a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j5;
        }
        q(10);
        int length = property.length();
        if (length == 0) {
            str2 = property;
            lValueOf = null;
        } else {
            int i10 = 0;
            char cCharAt = property.charAt(0);
            long j15 = -9223372036854775807L;
            if (v(cCharAt, 48) < 0) {
                z = true;
                if (length != 1) {
                    if (cCharAt == '-') {
                        j15 = Long.MIN_VALUE;
                        i10 = 1;
                        j11 = 0;
                        j12 = -256204778801521550L;
                        while (true) {
                            if (i10 >= length) {
                                str2 = property;
                                if (z) {
                                    lValueOf = Long.valueOf(j11);
                                } else {
                                    lValueOf = Long.valueOf(-j11);
                                }
                            } else {
                                iDigit = Character.digit((int) property.charAt(i10), 10);
                                if (iDigit >= 0) {
                                    if (j11 >= j12) {
                                        if (j12 == -256204778801521550L) {
                                            str2 = property;
                                            j12 = j15 / ((long) 10);
                                            if (j11 < j12) {
                                            }
                                        }
                                        lValueOf = null;
                                    } else {
                                        str2 = property;
                                    }
                                    j13 = j11 * ((long) 10);
                                    j14 = iDigit;
                                    if (j13 >= j15 + j14) {
                                        lValueOf = null;
                                    } else {
                                        j11 = j13 - j14;
                                        i10++;
                                        property = str2;
                                    }
                                }
                            }
                        }
                    } else {
                        if (cCharAt == '+') {
                            i10 = 1;
                            z = false;
                            j11 = 0;
                            j12 = -256204778801521550L;
                            while (true) {
                                if (i10 >= length) {
                                    str2 = property;
                                    if (z) {
                                        lValueOf = Long.valueOf(j11);
                                    } else {
                                        lValueOf = Long.valueOf(-j11);
                                    }
                                } else {
                                    iDigit = Character.digit((int) property.charAt(i10), 10);
                                    if (iDigit >= 0) {
                                        if (j11 >= j12) {
                                            str2 = property;
                                        } else if (j12 == -256204778801521550L) {
                                            str2 = property;
                                            j12 = j15 / ((long) 10);
                                            if (j11 < j12) {
                                            }
                                        }
                                        j13 = j11 * ((long) 10);
                                        j14 = iDigit;
                                        if (j13 >= j15 + j14) {
                                            j11 = j13 - j14;
                                            i10++;
                                            property = str2;
                                        }
                                    }
                                }
                            }
                        }
                        lValueOf = null;
                    }
                }
            } else {
                z = false;
                j11 = 0;
                j12 = -256204778801521550L;
                while (true) {
                    if (i10 >= length) {
                        str2 = property;
                        if (z) {
                            lValueOf = Long.valueOf(j11);
                        } else {
                            lValueOf = Long.valueOf(-j11);
                        }
                    } else {
                        iDigit = Character.digit((int) property.charAt(i10), 10);
                        if (iDigit >= 0) {
                            if (j11 >= j12) {
                                if (j12 == -256204778801521550L) {
                                    str2 = property;
                                    j12 = j15 / ((long) 10);
                                    if (j11 < j12) {
                                    }
                                }
                                lValueOf = null;
                            } else {
                                str2 = property;
                            }
                            j13 = j11 * ((long) 10);
                            j14 = iDigit;
                            if (j13 >= j15 + j14) {
                                lValueOf = null;
                            } else {
                                j11 = j13 - j14;
                                i10++;
                                property = str2;
                            }
                        }
                    }
                }
            }
            str2 = property;
            lValueOf = null;
        }
        if (lValueOf == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
        }
        long jLongValue = lValueOf.longValue();
        if (j9 <= jLongValue && jLongValue <= j10) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j9 + ".." + j10 + ", but is '" + jLongValue + '\'').toString());
    }

    public static final void o(int i9, int i10) {
        if (i9 < 0 || i9 > i10) {
            throw new IndexOutOfBoundsException(recovered.a2.StringBuilderConstraintLayoutCompose.m("index: ", i9, ", size: ", i10));
        }
    }

    public static int o0(String str, int i9, int i10, int i11, int i12) {
        if ((i12 & 4) != 0) {
            i10 = 1;
        }
        if ((i12 & 8) != 0) {
            i11 = Integer.MAX_VALUE;
        }
        return (int) n0(str, i9, i10, i11);
    }

    public static void p(int i9, int i10, int i11) {
        String strE;
        if (i9 < 0 || i10 < i9 || i10 > i11) {
            if (i9 < 0 || i9 > i11) {
                strE = e(i9, i11, "start index");
            } else {
                strE = (i10 < 0 || i10 > i11) ? e(i10, i11, "end index") : c6.r("end index (%s) must not be less than start index (%s)", Integer.valueOf(i10), Integer.valueOf(i9));
            }
            throw new IndexOutOfBoundsException(strE);
        }
    }

    public static void p0() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    public static void q(int i9) {
        if (new o7.e(2, 36, 1).b(i9)) {
            return;
        }
        throw new IllegalArgumentException("radix " + i9 + " was not in valid range " + new o7.e(2, 36, 1));
    }

    public static void q0(String str) {
        androidx.fragment.app.q qVar = new androidx.fragment.app.q(recovered.a2.StringBuilderConstraintLayoutCompose.o("lateinit property ", str, " has not been initialized"));
        i0(d.class.getName(), qVar);
        throw qVar;
    }

    public static final void r(int i9, int i10, int i11) {
        if (i9 >= 0 && i10 <= i11) {
            if (i9 > i10) {
                throw new IllegalArgumentException(recovered.a2.StringBuilderConstraintLayoutCompose.m("fromIndex: ", i9, " > toIndex: ", i10));
            }
            return;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i9 + ", toIndex: " + i10 + ", size: " + i11);
    }

    public static final String r0(String str) {
        m(str, "$this$toCanonicalHost");
        int i9 = 0;
        int i10 = -1;
        if (!i.A0(str, ":")) {
            try {
                String ascii = IDN.toASCII(str);
                l(ascii, "IDN.toASCII(host)");
                Locale locale = Locale.US;
                l(locale, "Locale.US");
                String lowerCase = ascii.toLowerCase(locale);
                l(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                for (int i11 = 0; i11 < length; i11++) {
                    char cCharAt = lowerCase.charAt(i11);
                    if (v(cCharAt, 31) <= 0 || v(cCharAt, 127) >= 0 || i.G0(" #%/:?@[\\]", cCharAt, 0, false, 6) != -1) {
                        return null;
                    }
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressB = (i.U0(str, "[", false) && str.endsWith("]")) ? B(1, str.length() - 1, str) : B(0, str.length(), str);
        if (inetAddressB == null) {
            return null;
        }
        byte[] address = inetAddressB.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return inetAddressB.getHostAddress();
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
        }
        int i12 = 0;
        int i13 = 0;
        while (i12 < address.length) {
            int i14 = i12;
            while (i14 < 16 && address[i14] == 0 && address[i14 + 1] == 0) {
                i14 += 2;
            }
            int i15 = i14 - i12;
            if (i15 > i13 && i15 >= 4) {
                i10 = i12;
                i13 = i15;
            }
            i12 = i14 + 2;
        }
        m8.e eVar = new m8.e();
        while (i9 < address.length) {
            if (i9 == i10) {
                eVar.H(58);
                i9 += i13;
                if (i9 == 16) {
                    eVar.H(58);
                }
            } else {
                if (i9 > 0) {
                    eVar.H(58);
                }
                byte b9 = address[i9];
                byte[] bArr = b8.c.f2346a;
                eVar.I(((b9 & 255) << 8) | (address[i9 + 1] & 255));
                i9 += 2;
            }
        }
        return eVar.g(eVar.f6562t, r7.a.f7989a);
    }

    public static double s(double d9, double d10, double d11) {
        if (d10 <= d11) {
            if (d9 < d10) {
                return d10;
            }
            return d9 > d11 ? d11 : d9;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d11 + " is less than minimum " + d10 + '.');
    }

    public static String s0(String str) {
        int length;
        Comparable comparable;
        String strSubstring;
        m(str, "<this>");
        List listL0 = i.L0(str);
        List list = listL0;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!i.J0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(r7.e.y0(arrayList));
        Iterator it = arrayList.iterator();
        while (true) {
            length = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length2 = str2.length();
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (!Q(str2.charAt(length))) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = str2.length();
            }
            arrayList2.add(Integer.valueOf(length));
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            comparable = (Comparable) it2.next();
            while (it2.hasNext()) {
                Comparable comparable2 = (Comparable) it2.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listL0.size();
        int iK = K(listL0);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            int i9 = length + 1;
            if (length < 0) {
                p0();
                throw null;
            }
            String str3 = (String) obj2;
            if ((length == 0 || length == iK) && i.J0(str3)) {
                strSubstring = null;
            } else {
                m(str3, "<this>");
                if (iIntValue < 0) {
                    throw new IllegalArgumentException(recovered.a2.StringBuilderConstraintLayoutCompose.l("Requested character count ", iIntValue, " is less than zero.").toString());
                }
                int length4 = str3.length();
                if (iIntValue <= length4) {
                    length4 = iIntValue;
                }
                strSubstring = str3.substring(length4);
                l(strSubstring, "this as java.lang.String).substring(startIndex)");
            }
            if (strSubstring != null) {
                arrayList3.add(strSubstring);
            }
            length = i9;
        }
        StringBuilder sb = new StringBuilder(length3);
        z6.o.G0(arrayList3, sb, "\n", "", "", -1, "...", null);
        String string = sb.toString();
        l(string, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return string;
    }

    public static float t(float f9, float f10, float f11) {
        if (f10 <= f11) {
            if (f9 < f10) {
                return f10;
            }
            return f9 > f11 ? f11 : f9;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f11 + " is less than minimum " + f10 + '.');
    }

    public static String t0(String str) {
        m(str, "<this>");
        if (!(!i.J0("|"))) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
        }
        List listL0 = i.L0(str);
        int length = str.length();
        listL0.size();
        int iK = K(listL0);
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        for (Object obj : listL0) {
            int i10 = i9 + 1;
            String strSubstring = null;
            if (i9 < 0) {
                p0();
                throw null;
            }
            String str2 = (String) obj;
            if ((i9 != 0 && i9 != iK) || !i.J0(str2)) {
                int length2 = str2.length();
                int i11 = 0;
                while (true) {
                    if (i11 >= length2) {
                        i11 = -1;
                        break;
                    }
                    if (!Q(str2.charAt(i11))) {
                        break;
                    }
                    i11++;
                }
                if (i11 != -1 && i.T0(str2, "|", i11, false)) {
                    strSubstring = str2.substring(i11 + 1);
                    l(strSubstring, "this as java.lang.String).substring(startIndex)");
                }
                if (strSubstring == null) {
                    strSubstring = str2;
                }
            }
            if (strSubstring != null) {
                arrayList.add(strSubstring);
            }
            i9 = i10;
        }
        StringBuilder sb = new StringBuilder(length);
        z6.o.G0(arrayList, sb, "\n", "", "", -1, "...", null);
        String string = sb.toString();
        l(string, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return string;
    }

    public static int u(int i9, int i10, int i11) {
        if (i10 <= i11) {
            if (i9 < i10) {
                return i10;
            }
            return i9 > i11 ? i11 : i9;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i11 + " is less than minimum " + i10 + '.');
    }

    public static final double u0(long j5) {
        return ((j5 >>> 11) * ((double) 2048)) + (j5 & 2047);
    }

    public static int v(int i9, int i10) {
        if (i9 < i10) {
            return -1;
        }
        return i9 == i10 ? 0 : 1;
    }

    public static o7.e v0(int i9, int i10) {
        if (i10 > Integer.MIN_VALUE) {
            return new o7.e(i9, i10 - 1, 1);
        }
        o7.e eVar = o7.e.f6876v;
        return o7.e.f6876v;
    }

    public static int w(int i9, int i10) {
        if (i10 <= 1073741823) {
            return Math.min(Math.max(i9, i10), 1073741823);
        }
        throw new IllegalArgumentException(c6.r("min (%s) must be less than or equal to max (%s)", Integer.valueOf(i10), 1073741823));
    }

    public static final t1 w0(kotlin.coroutines.Continuation eVar, c7.j jVar, Object obj) {
        t1 t1Var = null;
        if (!(eVar instanceof e7.d)) {
            return null;
        }
        if (jVar.f(u1.f8668s) != null) {
            e7.d callerFrame = (e7.d) eVar;
            while (!(callerFrame instanceof s7.f0) && (callerFrame = callerFrame.getCallerFrame()) != null) {
                if (callerFrame instanceof t1) {
                    t1Var = (t1) callerFrame;
                    break;
                }
            }
            if (t1Var != null) {
                t1Var.h0(jVar, obj);
            }
        }
        return t1Var;
    }

    public static ImageView.ScaleType x(int i9) {
        if (i9 == 0) {
            return ImageView.ScaleType.FIT_XY;
        }
        if (i9 == 1) {
            return ImageView.ScaleType.FIT_START;
        }
        if (i9 == 2) {
            return ImageView.ScaleType.FIT_CENTER;
        }
        if (i9 == 3) {
            return ImageView.ScaleType.FIT_END;
        }
        if (i9 != 5) {
            return i9 != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE;
        }
        return ImageView.ScaleType.CENTER_CROP;
    }

    public static final Object x0(c7.j jVar, Object obj, Object obj2, kotlin.jvm.functions.Function2 eVar, kotlin.coroutines.Continuation eVar2) {
        Object objE = x7.a.e(jVar, obj2);
        try {
            w7.y yVar = new w7.y(eVar2, jVar);
            v.e(2, eVar);
            Object objInvoke = eVar.invoke(obj, yVar);
            x7.a.b(jVar, objE);
            if (objInvoke == kotlin.coroutines.intrinsics.CoroutineSingletons.f4017s) {
                m(eVar2, "frame");
            }
            return objInvoke;
        } catch (Throwable th) {
            x7.a.b(jVar, objE);
            throw th;
        }
    }

    public static f6.c y(String str, String str2) {
        q6.a aVar = new q6.a(str, str2);
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(t.a(q6.a.class));
        return new f6.c(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 1, new recovered.f6.MergedInputConnectionCompatRefresh(0, aVar), hashSet3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static kotlin.coroutines.Continuation z(Object obj, kotlin.coroutines.Continuation eVar, kotlin.jvm.functions.Function2 eVar2) {
        m(eVar2, "<this>");
        m(eVar, "completion");
        if (eVar2 instanceof kotlin.coroutines.jvm.internal.BaseContinuationImpl) {
            return ((kotlin.coroutines.jvm.internal.BaseContinuationImpl) eVar2).create(obj, eVar);
        }
        c7.j context = eVar.getContext();
        return context == k.f2744s ? new d7.b(obj, eVar, eVar2) : new d7.c(eVar, context, eVar2, obj);
    }

    public abstract Object L(kotlin.coroutines.Continuation eVar);

    public abstract Object d0(Uri uri, InputEvent inputEvent, kotlin.coroutines.Continuation eVar);

    public abstract Object e0(Uri uri, kotlin.coroutines.Continuation eVar);
}
