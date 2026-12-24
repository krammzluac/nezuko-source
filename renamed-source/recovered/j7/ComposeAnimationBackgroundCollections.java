// [reconstructed] Original obfuscated name: j7.h
// [reconstructed] Recovered name: recovered.j7.ComposeAnimationBackgroundCollections (confidence: Tinggi (bucket))
// [reconstructed] Evidence: string `Crossfade`, `$this$background`, `Index ... is out of bounds. The list has ... elements.`; pemakaian `h.d(modifier, composer)` = Spacer, `h.l(modifier,color,shape)` = background
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.j7;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.material3.z;
import recovered.androidx.compose.ui.platform.AndroidCompositionLocalsKtHolder;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.platform.o0;
import b1.c0;
import recovered.c0.AndroidxComposeRuntimeCompositionLocalKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotMutableStateImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.StructuralEqualityPolicy;
import j.u2;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import l0.a0;
import q.c1;
import recovered.r.DpTextUnitLayoutNodeEmit;
import s.h0;
import s.r0;
import s0.d0;
import u.m0;

/* JADX INFO: loaded from: classes.dex */
public abstract class ComposeAnimationBackgroundCollections {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object[] f5708a = new Object[0];

    /* JADX WARN: Code duplicated, block: B:100:0x012e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0133  */
    /* JADX WARN: Code duplicated, block: B:105:0x0153  */
    /* JADX WARN: Code duplicated, block: B:108:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:111:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:116:0x024c  */
    /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00da  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f9 A[PHI: r1 r2 r3 r4 r8
      0x00f9: PHI (r1v6 androidx.compose.ui.Modifier) = (r1v3 androidx.compose.ui.Modifier), (r1v10 androidx.compose.ui.Modifier) binds: [B:104:0x0151, B:87:0x00f6] A[DONT_GENERATE, DONT_INLINE]
      0x00f9: PHI (r2v11 s0.d0) = (r2v6 s0.d0), (r2v12 s0.d0) binds: [B:104:0x0151, B:87:0x00f6] A[DONT_GENERATE, DONT_INLINE]
      0x00f9: PHI (r3v26 int) = (r3v15 int), (r3v29 int) binds: [B:104:0x0151, B:87:0x00f6] A[DONT_GENERATE, DONT_INLINE]
      0x00f9: PHI (r4v18 androidx.compose.material3.a) = (r4v5 androidx.compose.material3.a), (r4v19 androidx.compose.material3.a) binds: [B:104:0x0151, B:87:0x00f6] A[DONT_GENERATE, DONT_INLINE]
      0x00f9: PHI (r8v10 androidx.compose.material3.b) = (r8v3 androidx.compose.material3.b), (r8v2 androidx.compose.material3.b) binds: [B:104:0x0151, B:87:0x00f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:90:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0102  */
    /* JADX WARN: Code duplicated, block: B:92:0x0105  */
    /* JADX WARN: Code duplicated, block: B:95:0x010a  */
    /* JADX WARN: Code duplicated, block: B:96:0x011c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0121  */
    public static final void a(androidx.compose.ui.Modifier oVar, d0 d0Var, androidx.compose.material3.a aVar, androidx.compose.material3.b bVar, androidx.compose.foundation.BorderStroke sVar, kotlin.jvm.functions.Function3 fVar, androidx.compose.runtime.Composer mVar, int i9, int i10) {
        androidx.compose.ui.Modifier oVar2;
        int i11;
        d0 d0Var2;
        androidx.compose.material3.a aVar2;
        androidx.compose.material3.b bVar2;
        androidx.compose.foundation.BorderStroke sVar2;
        int i12;
        androidx.compose.ui.Modifier oVar3;
        d0 d0VarA;
        androidx.compose.material3.a aVarB;
        androidx.compose.foundation.BorderStroke sVar3;
        Object objA;
        recovered.s5.CaseComposerEmptySentinel eVar;
        v2 v2Var;
        float f9;
        Object objA2;
        androidx.compose.material3.a aVar3;
        androidx.compose.material3.b bVar3;
        u1 u1VarS;
        recovered.v4.DiDalamnyaXLong.m(fVar, "content");
        androidx.compose.runtime.ComposerImpl d0Var3 = (androidx.compose.runtime.ComposerImpl) mVar;
        d0Var3.V(1179621553);
        int i13 = i10 & 1;
        if (i13 != 0) {
            i11 = i9 | 6;
            oVar2 = oVar;
        } else if ((i9 & 14) == 0) {
            oVar2 = oVar;
            i11 = (d0Var3.e(oVar2) ? 4 : 2) | i9;
        } else {
            oVar2 = oVar;
            i11 = i9;
        }
        if ((i9 & 112) == 0) {
            if ((i10 & 2) == 0) {
                d0Var2 = d0Var;
                int i14 = d0Var3.e(d0Var2) ? 32 : 16;
                i11 |= i14;
            } else {
                d0Var2 = d0Var;
            }
            i11 |= i14;
        } else {
            d0Var2 = d0Var;
        }
        if ((i9 & 896) == 0) {
            if ((i10 & 4) == 0) {
                aVar2 = aVar;
                int i15 = d0Var3.e(aVar2) ? 256 : 128;
                i11 |= i15;
            } else {
                aVar2 = aVar;
            }
            i11 |= i15;
        } else {
            aVar2 = aVar;
        }
        if ((i9 & 7168) == 0) {
            if ((i10 & 8) == 0) {
                bVar2 = bVar;
                int i16 = d0Var3.e(bVar2) ? 2048 : 1024;
                i11 |= i16;
            } else {
                bVar2 = bVar;
            }
            i11 |= i16;
        } else {
            bVar2 = bVar;
        }
        int i17 = i10 & 16;
        if (i17 == 0) {
            if ((57344 & i9) == 0) {
                sVar2 = sVar;
                i11 |= d0Var3.e(sVar2) ? 16384 : 8192;
            }
            if ((i10 & 32) != 0) {
                if ((458752 & i9) == 0) {
                    if (d0Var3.g(fVar)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                }
                if ((374491 & i11) == 74898 || !d0Var3.x()) {
                    d0Var3.R();
                    if ((i9 & 1) != 0 || d0Var3.w()) {
                        if (i13 != 0) {
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        if ((i10 & 2) != 0) {
                            d0Var3.U(1266660211);
                            d0VarA = androidx.compose.material3.v.a(b0.e.f2037b, d0Var3);
                            d0Var3.q(false);
                            i11 &= -113;
                        } else {
                            d0VarA = d0Var2;
                        }
                        if ((i10 & 4) != 0) {
                            aVarB = recovered.androidx.compose.material3.MaterialThemeKt.b(0L, d0Var3, 24576, 15);
                            i11 &= -897;
                        } else {
                            aVarB = aVar2;
                        }
                        if ((i10 & 8) != 0) {
                            d0Var3.U(-574898487);
                            androidx.compose.material3.b bVar4 = new androidx.compose.material3.b(b0.e.f2036a, b0.e.f2043h, b0.e.f2041f, b0.e.f2042g, b0.e.f2040e, b0.e.f2039d);
                            d0Var3.q(false);
                            i11 &= -7169;
                            bVar2 = bVar4;
                        }
                        if (i17 != 0) {
                            sVar3 = null;
                        }
                        androidx.compose.material3.b bVar5 = bVar2;
                        int i18 = i11;
                        d0Var3.r();
                        aVarB.getClass();
                        d0Var3.U(-2116091914);
                        j1 j1VarC = e0.C(new recovered.s0.AndroidxComposeUiGraphics(aVarB.f708a), d0Var3);
                        d0Var3.q(false);
                        long j5 = ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC).getValue()).f8404a;
                        d0Var3.U(1779883118);
                        j1 j1VarC2 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(aVarB.f709b), d0Var3);
                        d0Var3.q(false);
                        long j9 = ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC2).getValue()).f8404a;
                        bVar5.getClass();
                        d0Var3.U(1757792649);
                        d0Var3.U(603878391);
                        d0Var3.U(-492369756);
                        objA = d0Var3.A();
                        eVar = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
                        v2Var = v2.f2645a;
                        androidx.compose.material3.a aVar4 = aVarB;
                        f9 = bVar5.f713a;
                        if (objA == eVar) {
                            objA = e0.z(new w1.d(f9), v2Var);
                            d0Var3.e0(objA);
                        }
                        d0Var3.q(false);
                        d0Var3.q(false);
                        d0Var3.q(false);
                        float f10 = ((w1.d) ((n2) ((j1) objA)).getValue()).f9602s;
                        d0Var3.U(-1763481333);
                        d0Var3.U(-1409180589);
                        d0Var3.U(-492369756);
                        objA2 = d0Var3.A();
                        if (objA2 == eVar) {
                            objA2 = e0.z(new w1.d(f9), v2Var);
                            d0Var3.e0(objA2);
                        }
                        d0Var3.q(false);
                        d0Var3.q(false);
                        d0Var3.q(false);
                        z.a(oVar3, d0VarA, j5, j9, f10, ((w1.d) ((n2) ((j1) objA2)).getValue()).f9602s, sVar3, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var3, 664103990, new u.i(i18, 1, fVar)), d0Var3, 12582912 | (i18 & 14) | (i18 & 112) | ((i18 << 6) & 3670016), 0);
                        aVar3 = aVar4;
                        bVar3 = bVar5;
                    } else {
                        d0Var3.P();
                        if ((i10 & 2) != 0) {
                            i11 &= -113;
                        }
                        if ((i10 & 4) != 0) {
                            i11 &= -897;
                        }
                        if ((i10 & 8) != 0) {
                            i11 &= -7169;
                        }
                        oVar3 = oVar2;
                        d0VarA = d0Var2;
                        aVarB = aVar2;
                    }
                    sVar3 = sVar2;
                    androidx.compose.material3.b bVar6 = bVar2;
                    int i19 = i11;
                    d0Var3.r();
                    aVarB.getClass();
                    d0Var3.U(-2116091914);
                    j1 j1VarC3 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(aVarB.f708a), d0Var3);
                    d0Var3.q(false);
                    long j10 = ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC3).getValue()).f8404a;
                    d0Var3.U(1779883118);
                    j1 j1VarC4 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(aVarB.f709b), d0Var3);
                    d0Var3.q(false);
                    long j11 = ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC4).getValue()).f8404a;
                    bVar6.getClass();
                    d0Var3.U(1757792649);
                    d0Var3.U(603878391);
                    d0Var3.U(-492369756);
                    objA = d0Var3.A();
                    eVar = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
                    v2Var = v2.f2645a;
                    androidx.compose.material3.a aVar5 = aVarB;
                    f9 = bVar6.f713a;
                    if (objA == eVar) {
                        objA = e0.z(new w1.d(f9), v2Var);
                        d0Var3.e0(objA);
                    }
                    d0Var3.q(false);
                    d0Var3.q(false);
                    d0Var3.q(false);
                    float f11 = ((w1.d) ((n2) ((j1) objA)).getValue()).f9602s;
                    d0Var3.U(-1763481333);
                    d0Var3.U(-1409180589);
                    d0Var3.U(-492369756);
                    objA2 = d0Var3.A();
                    if (objA2 == eVar) {
                        objA2 = e0.z(new w1.d(f9), v2Var);
                        d0Var3.e0(objA2);
                    }
                    d0Var3.q(false);
                    d0Var3.q(false);
                    d0Var3.q(false);
                    z.a(oVar3, d0VarA, j10, j11, f11, ((w1.d) ((n2) ((j1) objA2)).getValue()).f9602s, sVar3, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var3, 664103990, new u.i(i19, 1, fVar)), d0Var3, 12582912 | (i19 & 14) | (i19 & 112) | ((i19 << 6) & 3670016), 0);
                    aVar3 = aVar5;
                    bVar3 = bVar6;
                } else {
                    d0Var3.P();
                    oVar3 = oVar2;
                    d0VarA = d0Var2;
                    aVar3 = aVar2;
                    bVar3 = bVar2;
                    sVar3 = sVar2;
                }
                u1VarS = d0Var3.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new p.j(oVar3, d0VarA, aVar3, bVar3, sVar3, fVar, i9, i10);
            }
            i12 = 196608;
            i11 |= i12;
            if ((374491 & i11) == 74898) {
                d0Var3.R();
                if ((i9 & 1) != 0) {
                    if (i13 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if ((i10 & 2) != 0) {
                        d0Var3.U(1266660211);
                        d0VarA = androidx.compose.material3.v.a(b0.e.f2037b, d0Var3);
                        d0Var3.q(false);
                        i11 &= -113;
                    } else {
                        d0VarA = d0Var2;
                    }
                    if ((i10 & 4) != 0) {
                        aVarB = recovered.androidx.compose.material3.MaterialThemeKt.b(0L, d0Var3, 24576, 15);
                        i11 &= -897;
                    } else {
                        aVarB = aVar2;
                    }
                    if ((i10 & 8) != 0) {
                        d0Var3.U(-574898487);
                        androidx.compose.material3.b bVar7 = new androidx.compose.material3.b(b0.e.f2036a, b0.e.f2043h, b0.e.f2041f, b0.e.f2042g, b0.e.f2040e, b0.e.f2039d);
                        d0Var3.q(false);
                        i11 &= -7169;
                        bVar2 = bVar7;
                    }
                    if (i17 != 0) {
                        sVar3 = null;
                    } else {
                        sVar3 = sVar2;
                    }
                } else {
                    if (i13 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if ((i10 & 2) != 0) {
                        d0Var3.U(1266660211);
                        d0VarA = androidx.compose.material3.v.a(b0.e.f2037b, d0Var3);
                        d0Var3.q(false);
                        i11 &= -113;
                    } else {
                        d0VarA = d0Var2;
                    }
                    if ((i10 & 4) != 0) {
                        aVarB = recovered.androidx.compose.material3.MaterialThemeKt.b(0L, d0Var3, 24576, 15);
                        i11 &= -897;
                    } else {
                        aVarB = aVar2;
                    }
                    if ((i10 & 8) != 0) {
                        d0Var3.U(-574898487);
                        androidx.compose.material3.b bVar8 = new androidx.compose.material3.b(b0.e.f2036a, b0.e.f2043h, b0.e.f2041f, b0.e.f2042g, b0.e.f2040e, b0.e.f2039d);
                        d0Var3.q(false);
                        i11 &= -7169;
                        bVar2 = bVar8;
                    }
                    if (i17 != 0) {
                        sVar3 = null;
                    } else {
                        sVar3 = sVar2;
                    }
                }
                androidx.compose.material3.b bVar9 = bVar2;
                int i110 = i11;
                d0Var3.r();
                aVarB.getClass();
                d0Var3.U(-2116091914);
                j1 j1VarC5 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(aVarB.f708a), d0Var3);
                d0Var3.q(false);
                long j12 = ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC5).getValue()).f8404a;
                d0Var3.U(1779883118);
                j1 j1VarC6 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(aVarB.f709b), d0Var3);
                d0Var3.q(false);
                long j13 = ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC6).getValue()).f8404a;
                bVar9.getClass();
                d0Var3.U(1757792649);
                d0Var3.U(603878391);
                d0Var3.U(-492369756);
                objA = d0Var3.A();
                eVar = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
                v2Var = v2.f2645a;
                androidx.compose.material3.a aVar6 = aVarB;
                f9 = bVar9.f713a;
                if (objA == eVar) {
                    objA = e0.z(new w1.d(f9), v2Var);
                    d0Var3.e0(objA);
                }
                d0Var3.q(false);
                d0Var3.q(false);
                d0Var3.q(false);
                float f12 = ((w1.d) ((n2) ((j1) objA)).getValue()).f9602s;
                d0Var3.U(-1763481333);
                d0Var3.U(-1409180589);
                d0Var3.U(-492369756);
                objA2 = d0Var3.A();
                if (objA2 == eVar) {
                    objA2 = e0.z(new w1.d(f9), v2Var);
                    d0Var3.e0(objA2);
                }
                d0Var3.q(false);
                d0Var3.q(false);
                d0Var3.q(false);
                z.a(oVar3, d0VarA, j12, j13, f12, ((w1.d) ((n2) ((j1) objA2)).getValue()).f9602s, sVar3, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var3, 664103990, new u.i(i110, 1, fVar)), d0Var3, 12582912 | (i110 & 14) | (i110 & 112) | ((i110 << 6) & 3670016), 0);
                aVar3 = aVar6;
                bVar3 = bVar9;
            } else {
                d0Var3.R();
                if ((i9 & 1) != 0) {
                    if (i13 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if ((i10 & 2) != 0) {
                        d0Var3.U(1266660211);
                        d0VarA = androidx.compose.material3.v.a(b0.e.f2037b, d0Var3);
                        d0Var3.q(false);
                        i11 &= -113;
                    } else {
                        d0VarA = d0Var2;
                    }
                    if ((i10 & 4) != 0) {
                        aVarB = recovered.androidx.compose.material3.MaterialThemeKt.b(0L, d0Var3, 24576, 15);
                        i11 &= -897;
                    } else {
                        aVarB = aVar2;
                    }
                    if ((i10 & 8) != 0) {
                        d0Var3.U(-574898487);
                        androidx.compose.material3.b bVar10 = new androidx.compose.material3.b(b0.e.f2036a, b0.e.f2043h, b0.e.f2041f, b0.e.f2042g, b0.e.f2040e, b0.e.f2039d);
                        d0Var3.q(false);
                        i11 &= -7169;
                        bVar2 = bVar10;
                    }
                    if (i17 != 0) {
                        sVar3 = null;
                    } else {
                        sVar3 = sVar2;
                    }
                } else {
                    if (i13 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if ((i10 & 2) != 0) {
                        d0Var3.U(1266660211);
                        d0VarA = androidx.compose.material3.v.a(b0.e.f2037b, d0Var3);
                        d0Var3.q(false);
                        i11 &= -113;
                    } else {
                        d0VarA = d0Var2;
                    }
                    if ((i10 & 4) != 0) {
                        aVarB = recovered.androidx.compose.material3.MaterialThemeKt.b(0L, d0Var3, 24576, 15);
                        i11 &= -897;
                    } else {
                        aVarB = aVar2;
                    }
                    if ((i10 & 8) != 0) {
                        d0Var3.U(-574898487);
                        androidx.compose.material3.b bVar11 = new androidx.compose.material3.b(b0.e.f2036a, b0.e.f2043h, b0.e.f2041f, b0.e.f2042g, b0.e.f2040e, b0.e.f2039d);
                        d0Var3.q(false);
                        i11 &= -7169;
                        bVar2 = bVar11;
                    }
                    if (i17 != 0) {
                        sVar3 = null;
                    } else {
                        sVar3 = sVar2;
                    }
                }
                androidx.compose.material3.b bVar12 = bVar2;
                int i111 = i11;
                d0Var3.r();
                aVarB.getClass();
                d0Var3.U(-2116091914);
                j1 j1VarC7 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(aVarB.f708a), d0Var3);
                d0Var3.q(false);
                long j14 = ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC7).getValue()).f8404a;
                d0Var3.U(1779883118);
                j1 j1VarC8 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(aVarB.f709b), d0Var3);
                d0Var3.q(false);
                long j15 = ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC8).getValue()).f8404a;
                bVar12.getClass();
                d0Var3.U(1757792649);
                d0Var3.U(603878391);
                d0Var3.U(-492369756);
                objA = d0Var3.A();
                eVar = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
                v2Var = v2.f2645a;
                androidx.compose.material3.a aVar7 = aVarB;
                f9 = bVar12.f713a;
                if (objA == eVar) {
                    objA = e0.z(new w1.d(f9), v2Var);
                    d0Var3.e0(objA);
                }
                d0Var3.q(false);
                d0Var3.q(false);
                d0Var3.q(false);
                float f13 = ((w1.d) ((n2) ((j1) objA)).getValue()).f9602s;
                d0Var3.U(-1763481333);
                d0Var3.U(-1409180589);
                d0Var3.U(-492369756);
                objA2 = d0Var3.A();
                if (objA2 == eVar) {
                    objA2 = e0.z(new w1.d(f9), v2Var);
                    d0Var3.e0(objA2);
                }
                d0Var3.q(false);
                d0Var3.q(false);
                d0Var3.q(false);
                z.a(oVar3, d0VarA, j14, j15, f13, ((w1.d) ((n2) ((j1) objA2)).getValue()).f9602s, sVar3, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var3, 664103990, new u.i(i111, 1, fVar)), d0Var3, 12582912 | (i111 & 14) | (i111 & 112) | ((i111 << 6) & 3670016), 0);
                aVar3 = aVar7;
                bVar3 = bVar12;
            }
            u1VarS = d0Var3.s();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new p.j(oVar3, d0VarA, aVar3, bVar3, sVar3, fVar, i9, i10);
        }
        i11 |= 24576;
        sVar2 = sVar;
        if ((i10 & 32) != 0) {
            if ((458752 & i9) == 0) {
                if (d0Var3.g(fVar)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
            }
            if ((374491 & i11) == 74898) {
                d0Var3.R();
                if ((i9 & 1) != 0) {
                    if (i13 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if ((i10 & 2) != 0) {
                        d0Var3.U(1266660211);
                        d0VarA = androidx.compose.material3.v.a(b0.e.f2037b, d0Var3);
                        d0Var3.q(false);
                        i11 &= -113;
                    } else {
                        d0VarA = d0Var2;
                    }
                    if ((i10 & 4) != 0) {
                        aVarB = recovered.androidx.compose.material3.MaterialThemeKt.b(0L, d0Var3, 24576, 15);
                        i11 &= -897;
                    } else {
                        aVarB = aVar2;
                    }
                    if ((i10 & 8) != 0) {
                        d0Var3.U(-574898487);
                        androidx.compose.material3.b bVar13 = new androidx.compose.material3.b(b0.e.f2036a, b0.e.f2043h, b0.e.f2041f, b0.e.f2042g, b0.e.f2040e, b0.e.f2039d);
                        d0Var3.q(false);
                        i11 &= -7169;
                        bVar2 = bVar13;
                    }
                    if (i17 != 0) {
                        sVar3 = null;
                    } else {
                        sVar3 = sVar2;
                    }
                } else {
                    if (i13 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if ((i10 & 2) != 0) {
                        d0Var3.U(1266660211);
                        d0VarA = androidx.compose.material3.v.a(b0.e.f2037b, d0Var3);
                        d0Var3.q(false);
                        i11 &= -113;
                    } else {
                        d0VarA = d0Var2;
                    }
                    if ((i10 & 4) != 0) {
                        aVarB = recovered.androidx.compose.material3.MaterialThemeKt.b(0L, d0Var3, 24576, 15);
                        i11 &= -897;
                    } else {
                        aVarB = aVar2;
                    }
                    if ((i10 & 8) != 0) {
                        d0Var3.U(-574898487);
                        androidx.compose.material3.b bVar14 = new androidx.compose.material3.b(b0.e.f2036a, b0.e.f2043h, b0.e.f2041f, b0.e.f2042g, b0.e.f2040e, b0.e.f2039d);
                        d0Var3.q(false);
                        i11 &= -7169;
                        bVar2 = bVar14;
                    }
                    if (i17 != 0) {
                        sVar3 = null;
                    } else {
                        sVar3 = sVar2;
                    }
                }
                androidx.compose.material3.b bVar15 = bVar2;
                int i112 = i11;
                d0Var3.r();
                aVarB.getClass();
                d0Var3.U(-2116091914);
                j1 j1VarC9 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(aVarB.f708a), d0Var3);
                d0Var3.q(false);
                long j16 = ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC9).getValue()).f8404a;
                d0Var3.U(1779883118);
                j1 j1VarC10 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(aVarB.f709b), d0Var3);
                d0Var3.q(false);
                long j17 = ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC10).getValue()).f8404a;
                bVar15.getClass();
                d0Var3.U(1757792649);
                d0Var3.U(603878391);
                d0Var3.U(-492369756);
                objA = d0Var3.A();
                eVar = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
                v2Var = v2.f2645a;
                androidx.compose.material3.a aVar8 = aVarB;
                f9 = bVar15.f713a;
                if (objA == eVar) {
                    objA = e0.z(new w1.d(f9), v2Var);
                    d0Var3.e0(objA);
                }
                d0Var3.q(false);
                d0Var3.q(false);
                d0Var3.q(false);
                float f14 = ((w1.d) ((n2) ((j1) objA)).getValue()).f9602s;
                d0Var3.U(-1763481333);
                d0Var3.U(-1409180589);
                d0Var3.U(-492369756);
                objA2 = d0Var3.A();
                if (objA2 == eVar) {
                    objA2 = e0.z(new w1.d(f9), v2Var);
                    d0Var3.e0(objA2);
                }
                d0Var3.q(false);
                d0Var3.q(false);
                d0Var3.q(false);
                z.a(oVar3, d0VarA, j16, j17, f14, ((w1.d) ((n2) ((j1) objA2)).getValue()).f9602s, sVar3, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var3, 664103990, new u.i(i112, 1, fVar)), d0Var3, 12582912 | (i112 & 14) | (i112 & 112) | ((i112 << 6) & 3670016), 0);
                aVar3 = aVar8;
                bVar3 = bVar15;
            } else {
                d0Var3.R();
                if ((i9 & 1) != 0) {
                    if (i13 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if ((i10 & 2) != 0) {
                        d0Var3.U(1266660211);
                        d0VarA = androidx.compose.material3.v.a(b0.e.f2037b, d0Var3);
                        d0Var3.q(false);
                        i11 &= -113;
                    } else {
                        d0VarA = d0Var2;
                    }
                    if ((i10 & 4) != 0) {
                        aVarB = recovered.androidx.compose.material3.MaterialThemeKt.b(0L, d0Var3, 24576, 15);
                        i11 &= -897;
                    } else {
                        aVarB = aVar2;
                    }
                    if ((i10 & 8) != 0) {
                        d0Var3.U(-574898487);
                        androidx.compose.material3.b bVar16 = new androidx.compose.material3.b(b0.e.f2036a, b0.e.f2043h, b0.e.f2041f, b0.e.f2042g, b0.e.f2040e, b0.e.f2039d);
                        d0Var3.q(false);
                        i11 &= -7169;
                        bVar2 = bVar16;
                    }
                    if (i17 != 0) {
                        sVar3 = null;
                    } else {
                        sVar3 = sVar2;
                    }
                } else {
                    if (i13 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if ((i10 & 2) != 0) {
                        d0Var3.U(1266660211);
                        d0VarA = androidx.compose.material3.v.a(b0.e.f2037b, d0Var3);
                        d0Var3.q(false);
                        i11 &= -113;
                    } else {
                        d0VarA = d0Var2;
                    }
                    if ((i10 & 4) != 0) {
                        aVarB = recovered.androidx.compose.material3.MaterialThemeKt.b(0L, d0Var3, 24576, 15);
                        i11 &= -897;
                    } else {
                        aVarB = aVar2;
                    }
                    if ((i10 & 8) != 0) {
                        d0Var3.U(-574898487);
                        androidx.compose.material3.b bVar17 = new androidx.compose.material3.b(b0.e.f2036a, b0.e.f2043h, b0.e.f2041f, b0.e.f2042g, b0.e.f2040e, b0.e.f2039d);
                        d0Var3.q(false);
                        i11 &= -7169;
                        bVar2 = bVar17;
                    }
                    if (i17 != 0) {
                        sVar3 = null;
                    } else {
                        sVar3 = sVar2;
                    }
                }
                androidx.compose.material3.b bVar18 = bVar2;
                int i113 = i11;
                d0Var3.r();
                aVarB.getClass();
                d0Var3.U(-2116091914);
                j1 j1VarC11 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(aVarB.f708a), d0Var3);
                d0Var3.q(false);
                long j18 = ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC11).getValue()).f8404a;
                d0Var3.U(1779883118);
                j1 j1VarC12 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(aVarB.f709b), d0Var3);
                d0Var3.q(false);
                long j19 = ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC12).getValue()).f8404a;
                bVar18.getClass();
                d0Var3.U(1757792649);
                d0Var3.U(603878391);
                d0Var3.U(-492369756);
                objA = d0Var3.A();
                eVar = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
                v2Var = v2.f2645a;
                androidx.compose.material3.a aVar9 = aVarB;
                f9 = bVar18.f713a;
                if (objA == eVar) {
                    objA = e0.z(new w1.d(f9), v2Var);
                    d0Var3.e0(objA);
                }
                d0Var3.q(false);
                d0Var3.q(false);
                d0Var3.q(false);
                float f15 = ((w1.d) ((n2) ((j1) objA)).getValue()).f9602s;
                d0Var3.U(-1763481333);
                d0Var3.U(-1409180589);
                d0Var3.U(-492369756);
                objA2 = d0Var3.A();
                if (objA2 == eVar) {
                    objA2 = e0.z(new w1.d(f9), v2Var);
                    d0Var3.e0(objA2);
                }
                d0Var3.q(false);
                d0Var3.q(false);
                d0Var3.q(false);
                z.a(oVar3, d0VarA, j18, j19, f15, ((w1.d) ((n2) ((j1) objA2)).getValue()).f9602s, sVar3, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var3, 664103990, new u.i(i113, 1, fVar)), d0Var3, 12582912 | (i113 & 14) | (i113 & 112) | ((i113 << 6) & 3670016), 0);
                aVar3 = aVar9;
                bVar3 = bVar18;
            }
            u1VarS = d0Var3.s();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new p.j(oVar3, d0VarA, aVar3, bVar3, sVar3, fVar, i9, i10);
        }
        i12 = 196608;
        i11 |= i12;
        if ((374491 & i11) == 74898) {
            d0Var3.R();
            if ((i9 & 1) != 0) {
                if (i13 != 0) {
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                if ((i10 & 2) != 0) {
                    d0Var3.U(1266660211);
                    d0VarA = androidx.compose.material3.v.a(b0.e.f2037b, d0Var3);
                    d0Var3.q(false);
                    i11 &= -113;
                } else {
                    d0VarA = d0Var2;
                }
                if ((i10 & 4) != 0) {
                    aVarB = recovered.androidx.compose.material3.MaterialThemeKt.b(0L, d0Var3, 24576, 15);
                    i11 &= -897;
                } else {
                    aVarB = aVar2;
                }
                if ((i10 & 8) != 0) {
                    d0Var3.U(-574898487);
                    androidx.compose.material3.b bVar19 = new androidx.compose.material3.b(b0.e.f2036a, b0.e.f2043h, b0.e.f2041f, b0.e.f2042g, b0.e.f2040e, b0.e.f2039d);
                    d0Var3.q(false);
                    i11 &= -7169;
                    bVar2 = bVar19;
                }
                if (i17 != 0) {
                    sVar3 = null;
                } else {
                    sVar3 = sVar2;
                }
            } else {
                if (i13 != 0) {
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                if ((i10 & 2) != 0) {
                    d0Var3.U(1266660211);
                    d0VarA = androidx.compose.material3.v.a(b0.e.f2037b, d0Var3);
                    d0Var3.q(false);
                    i11 &= -113;
                } else {
                    d0VarA = d0Var2;
                }
                if ((i10 & 4) != 0) {
                    aVarB = recovered.androidx.compose.material3.MaterialThemeKt.b(0L, d0Var3, 24576, 15);
                    i11 &= -897;
                } else {
                    aVarB = aVar2;
                }
                if ((i10 & 8) != 0) {
                    d0Var3.U(-574898487);
                    androidx.compose.material3.b bVar110 = new androidx.compose.material3.b(b0.e.f2036a, b0.e.f2043h, b0.e.f2041f, b0.e.f2042g, b0.e.f2040e, b0.e.f2039d);
                    d0Var3.q(false);
                    i11 &= -7169;
                    bVar2 = bVar110;
                }
                if (i17 != 0) {
                    sVar3 = null;
                } else {
                    sVar3 = sVar2;
                }
            }
            androidx.compose.material3.b bVar111 = bVar2;
            int i114 = i11;
            d0Var3.r();
            aVarB.getClass();
            d0Var3.U(-2116091914);
            j1 j1VarC13 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(aVarB.f708a), d0Var3);
            d0Var3.q(false);
            long j110 = ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC13).getValue()).f8404a;
            d0Var3.U(1779883118);
            j1 j1VarC14 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(aVarB.f709b), d0Var3);
            d0Var3.q(false);
            long j111 = ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC14).getValue()).f8404a;
            bVar111.getClass();
            d0Var3.U(1757792649);
            d0Var3.U(603878391);
            d0Var3.U(-492369756);
            objA = d0Var3.A();
            eVar = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
            v2Var = v2.f2645a;
            androidx.compose.material3.a aVar10 = aVarB;
            f9 = bVar111.f713a;
            if (objA == eVar) {
                objA = e0.z(new w1.d(f9), v2Var);
                d0Var3.e0(objA);
            }
            d0Var3.q(false);
            d0Var3.q(false);
            d0Var3.q(false);
            float f16 = ((w1.d) ((n2) ((j1) objA)).getValue()).f9602s;
            d0Var3.U(-1763481333);
            d0Var3.U(-1409180589);
            d0Var3.U(-492369756);
            objA2 = d0Var3.A();
            if (objA2 == eVar) {
                objA2 = e0.z(new w1.d(f9), v2Var);
                d0Var3.e0(objA2);
            }
            d0Var3.q(false);
            d0Var3.q(false);
            d0Var3.q(false);
            z.a(oVar3, d0VarA, j110, j111, f16, ((w1.d) ((n2) ((j1) objA2)).getValue()).f9602s, sVar3, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var3, 664103990, new u.i(i114, 1, fVar)), d0Var3, 12582912 | (i114 & 14) | (i114 & 112) | ((i114 << 6) & 3670016), 0);
            aVar3 = aVar10;
            bVar3 = bVar111;
        } else {
            d0Var3.R();
            if ((i9 & 1) != 0) {
                if (i13 != 0) {
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                if ((i10 & 2) != 0) {
                    d0Var3.U(1266660211);
                    d0VarA = androidx.compose.material3.v.a(b0.e.f2037b, d0Var3);
                    d0Var3.q(false);
                    i11 &= -113;
                } else {
                    d0VarA = d0Var2;
                }
                if ((i10 & 4) != 0) {
                    aVarB = recovered.androidx.compose.material3.MaterialThemeKt.b(0L, d0Var3, 24576, 15);
                    i11 &= -897;
                } else {
                    aVarB = aVar2;
                }
                if ((i10 & 8) != 0) {
                    d0Var3.U(-574898487);
                    androidx.compose.material3.b bVar112 = new androidx.compose.material3.b(b0.e.f2036a, b0.e.f2043h, b0.e.f2041f, b0.e.f2042g, b0.e.f2040e, b0.e.f2039d);
                    d0Var3.q(false);
                    i11 &= -7169;
                    bVar2 = bVar112;
                }
                if (i17 != 0) {
                    sVar3 = null;
                } else {
                    sVar3 = sVar2;
                }
            } else {
                if (i13 != 0) {
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                if ((i10 & 2) != 0) {
                    d0Var3.U(1266660211);
                    d0VarA = androidx.compose.material3.v.a(b0.e.f2037b, d0Var3);
                    d0Var3.q(false);
                    i11 &= -113;
                } else {
                    d0VarA = d0Var2;
                }
                if ((i10 & 4) != 0) {
                    aVarB = recovered.androidx.compose.material3.MaterialThemeKt.b(0L, d0Var3, 24576, 15);
                    i11 &= -897;
                } else {
                    aVarB = aVar2;
                }
                if ((i10 & 8) != 0) {
                    d0Var3.U(-574898487);
                    androidx.compose.material3.b bVar113 = new androidx.compose.material3.b(b0.e.f2036a, b0.e.f2043h, b0.e.f2041f, b0.e.f2042g, b0.e.f2040e, b0.e.f2039d);
                    d0Var3.q(false);
                    i11 &= -7169;
                    bVar2 = bVar113;
                }
                if (i17 != 0) {
                    sVar3 = null;
                } else {
                    sVar3 = sVar2;
                }
            }
            androidx.compose.material3.b bVar114 = bVar2;
            int i115 = i11;
            d0Var3.r();
            aVarB.getClass();
            d0Var3.U(-2116091914);
            j1 j1VarC15 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(aVarB.f708a), d0Var3);
            d0Var3.q(false);
            long j112 = ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC15).getValue()).f8404a;
            d0Var3.U(1779883118);
            j1 j1VarC16 = e0.C(new recovered.s0.AndroidxComposeUiGraphics(aVarB.f709b), d0Var3);
            d0Var3.q(false);
            long j113 = ((recovered.s0.AndroidxComposeUiGraphics) ((n2) j1VarC16).getValue()).f8404a;
            bVar114.getClass();
            d0Var3.U(1757792649);
            d0Var3.U(603878391);
            d0Var3.U(-492369756);
            objA = d0Var3.A();
            eVar = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
            v2Var = v2.f2645a;
            androidx.compose.material3.a aVar11 = aVarB;
            f9 = bVar114.f713a;
            if (objA == eVar) {
                objA = e0.z(new w1.d(f9), v2Var);
                d0Var3.e0(objA);
            }
            d0Var3.q(false);
            d0Var3.q(false);
            d0Var3.q(false);
            float f17 = ((w1.d) ((n2) ((j1) objA)).getValue()).f9602s;
            d0Var3.U(-1763481333);
            d0Var3.U(-1409180589);
            d0Var3.U(-492369756);
            objA2 = d0Var3.A();
            if (objA2 == eVar) {
                objA2 = e0.z(new w1.d(f9), v2Var);
                d0Var3.e0(objA2);
            }
            d0Var3.q(false);
            d0Var3.q(false);
            d0Var3.q(false);
            z.a(oVar3, d0VarA, j112, j113, f17, ((w1.d) ((n2) ((j1) objA2)).getValue()).f9602s, sVar3, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var3, 664103990, new u.i(i115, 1, fVar)), d0Var3, 12582912 | (i115 & 14) | (i115 & 112) | ((i115 << 6) & 3670016), 0);
            aVar3 = aVar11;
            bVar3 = bVar114;
        }
        u1VarS = d0Var3.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new p.j(oVar3, d0VarA, aVar3, bVar3, sVar3, fVar, i9, i10);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0063  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:55:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x009f  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00af  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:70:0x0102 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:71:0x0104  */
    /* JADX WARN: Code duplicated, block: B:76:0x0135  */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    public static final void b(Object obj, androidx.compose.ui.Modifier oVar, q.z zVar, String str, kotlin.jvm.functions.Function3 fVar, androidx.compose.runtime.Composer mVar, int i9, int i10) {
        int i11;
        androidx.compose.ui.Modifier oVar2;
        int i12;
        int i13;
        String str2;
        int i14;
        int i15;
        androidx.compose.ui.Modifier oVar3;
        q.z zVarZ;
        String str3;
        Object objA;
        Object obj2;
        c1 c1Var;
        boolean zE;
        Object objA2;
        androidx.compose.ui.Modifier oVar4;
        q.z zVar2;
        String str4;
        u1 u1VarS;
        recovered.v4.DiDalamnyaXLong.m(fVar, "content");
        androidx.compose.runtime.ComposerImpl d0Var = (androidx.compose.runtime.ComposerImpl) mVar;
        d0Var.V(-310686752);
        if ((i10 & 1) != 0) {
            i11 = i9 | 6;
        } else if ((i9 & 14) == 0) {
            i11 = (d0Var.e(obj) ? 4 : 2) | i9;
        } else {
            i11 = i9;
        }
        int i16 = i10 & 2;
        if (i16 == 0) {
            if ((i9 & 112) == 0) {
                oVar2 = oVar;
                i11 |= d0Var.e(oVar2) ? 32 : 16;
            }
            i12 = i10 & 4;
            if (i12 != 0) {
                i11 |= 128;
            }
            i13 = i10 & 8;
            if (i13 != 0) {
                if ((i9 & 7168) == 0) {
                    str2 = str;
                    if (d0Var.e(str2)) {
                        i14 = 2048;
                    } else {
                        i14 = 1024;
                    }
                    i11 |= i14;
                }
                if ((i10 & 16) != 0) {
                    i11 |= 24576;
                } else if ((i9 & 57344) == 0) {
                    if (d0Var.e(fVar)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i11 |= i15;
                }
                if (i12 != 4 && (46811 & i11) == 9362 && d0Var.x()) {
                    d0Var.P();
                    zVar2 = zVar;
                    oVar4 = oVar2;
                    str4 = str2;
                } else {
                    if (i16 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    if (i12 != 0) {
                        zVarZ = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(0, null, 7);
                    } else {
                        zVarZ = zVar;
                    }
                    if (i13 != 0) {
                        str3 = "Crossfade";
                    } else {
                        str3 = str2;
                    }
                    int i17 = (i11 & 8) | (i11 & 14) | ((i11 >> 6) & 112);
                    d0Var.U(2029166765);
                    d0Var.U(-492369756);
                    objA = d0Var.A();
                    obj2 = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
                    if (objA == obj2) {
                        objA = new c1(new androidx.compose.animation.core.MutableTransitionState(obj), str3);
                        d0Var.e0(objA);
                    }
                    d0Var.q(false);
                    c1Var = (c1) objA;
                    c1Var.a(obj, d0Var, (i17 & 14) | (i17 & 8) | 48);
                    d0Var.U(1157296644);
                    zE = d0Var.e(c1Var);
                    objA2 = d0Var.A();
                    if (zE || objA2 == obj2) {
                        objA2 = new p.p(c1Var, 1);
                        d0Var.e0(objA2);
                    }
                    d0Var.q(false);
                    e0.b(c1Var, (kotlin.jvm.functions.Function1) objA2, d0Var);
                    d0Var.q(false);
                    c(c1Var, oVar3, zVarZ, null, fVar, d0Var, (i11 & 112) | 512 | (i11 & 57344), 4);
                    oVar4 = oVar3;
                    zVar2 = zVarZ;
                    str4 = str3;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new p.n(obj, oVar4, zVar2, str4, fVar, i9, i10, 0);
            }
            i11 |= 3072;
            str2 = str;
            if ((i10 & 16) != 0) {
                i11 |= 24576;
            } else if ((i9 & 57344) == 0) {
                if (d0Var.e(fVar)) {
                    i15 = 16384;
                } else {
                    i15 = 8192;
                }
                i11 |= i15;
            }
            if (i12 != 4) {
                if (i16 != 0) {
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                if (i12 != 0) {
                    zVarZ = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(0, null, 7);
                } else {
                    zVarZ = zVar;
                }
                if (i13 != 0) {
                    str3 = "Crossfade";
                } else {
                    str3 = str2;
                }
                int i18 = (i11 & 8) | (i11 & 14) | ((i11 >> 6) & 112);
                d0Var.U(2029166765);
                d0Var.U(-492369756);
                objA = d0Var.A();
                obj2 = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
                if (objA == obj2) {
                    objA = new c1(new androidx.compose.animation.core.MutableTransitionState(obj), str3);
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                c1Var = (c1) objA;
                c1Var.a(obj, d0Var, (i18 & 14) | (i18 & 8) | 48);
                d0Var.U(1157296644);
                zE = d0Var.e(c1Var);
                objA2 = d0Var.A();
                if (zE) {
                    objA2 = new p.p(c1Var, 1);
                    d0Var.e0(objA2);
                } else {
                    objA2 = new p.p(c1Var, 1);
                    d0Var.e0(objA2);
                }
                d0Var.q(false);
                e0.b(c1Var, (kotlin.jvm.functions.Function1) objA2, d0Var);
                d0Var.q(false);
                c(c1Var, oVar3, zVarZ, null, fVar, d0Var, (i11 & 112) | 512 | (i11 & 57344), 4);
                oVar4 = oVar3;
                zVar2 = zVarZ;
                str4 = str3;
            } else {
                if (i16 != 0) {
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                if (i12 != 0) {
                    zVarZ = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(0, null, 7);
                } else {
                    zVarZ = zVar;
                }
                if (i13 != 0) {
                    str3 = "Crossfade";
                } else {
                    str3 = str2;
                }
                int i19 = (i11 & 8) | (i11 & 14) | ((i11 >> 6) & 112);
                d0Var.U(2029166765);
                d0Var.U(-492369756);
                objA = d0Var.A();
                obj2 = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
                if (objA == obj2) {
                    objA = new c1(new androidx.compose.animation.core.MutableTransitionState(obj), str3);
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                c1Var = (c1) objA;
                c1Var.a(obj, d0Var, (i19 & 14) | (i19 & 8) | 48);
                d0Var.U(1157296644);
                zE = d0Var.e(c1Var);
                objA2 = d0Var.A();
                if (zE) {
                    objA2 = new p.p(c1Var, 1);
                    d0Var.e0(objA2);
                } else {
                    objA2 = new p.p(c1Var, 1);
                    d0Var.e0(objA2);
                }
                d0Var.q(false);
                e0.b(c1Var, (kotlin.jvm.functions.Function1) objA2, d0Var);
                d0Var.q(false);
                c(c1Var, oVar3, zVarZ, null, fVar, d0Var, (i11 & 112) | 512 | (i11 & 57344), 4);
                oVar4 = oVar3;
                zVar2 = zVarZ;
                str4 = str3;
            }
            u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new p.n(obj, oVar4, zVar2, str4, fVar, i9, i10, 0);
        }
        i11 |= 48;
        oVar2 = oVar;
        i12 = i10 & 4;
        if (i12 != 0) {
            i11 |= 128;
        }
        i13 = i10 & 8;
        if (i13 != 0) {
            if ((i9 & 7168) == 0) {
                str2 = str;
                if (d0Var.e(str2)) {
                    i14 = 2048;
                } else {
                    i14 = 1024;
                }
                i11 |= i14;
            }
            if ((i10 & 16) != 0) {
                i11 |= 24576;
            } else if ((i9 & 57344) == 0) {
                if (d0Var.e(fVar)) {
                    i15 = 16384;
                } else {
                    i15 = 8192;
                }
                i11 |= i15;
            }
            if (i12 != 4) {
                if (i16 != 0) {
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                if (i12 != 0) {
                    zVarZ = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(0, null, 7);
                } else {
                    zVarZ = zVar;
                }
                if (i13 != 0) {
                    str3 = "Crossfade";
                } else {
                    str3 = str2;
                }
                int i110 = (i11 & 8) | (i11 & 14) | ((i11 >> 6) & 112);
                d0Var.U(2029166765);
                d0Var.U(-492369756);
                objA = d0Var.A();
                obj2 = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
                if (objA == obj2) {
                    objA = new c1(new androidx.compose.animation.core.MutableTransitionState(obj), str3);
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                c1Var = (c1) objA;
                c1Var.a(obj, d0Var, (i110 & 14) | (i110 & 8) | 48);
                d0Var.U(1157296644);
                zE = d0Var.e(c1Var);
                objA2 = d0Var.A();
                if (zE) {
                    objA2 = new p.p(c1Var, 1);
                    d0Var.e0(objA2);
                } else {
                    objA2 = new p.p(c1Var, 1);
                    d0Var.e0(objA2);
                }
                d0Var.q(false);
                e0.b(c1Var, (kotlin.jvm.functions.Function1) objA2, d0Var);
                d0Var.q(false);
                c(c1Var, oVar3, zVarZ, null, fVar, d0Var, (i11 & 112) | 512 | (i11 & 57344), 4);
                oVar4 = oVar3;
                zVar2 = zVarZ;
                str4 = str3;
            } else {
                if (i16 != 0) {
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                if (i12 != 0) {
                    zVarZ = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(0, null, 7);
                } else {
                    zVarZ = zVar;
                }
                if (i13 != 0) {
                    str3 = "Crossfade";
                } else {
                    str3 = str2;
                }
                int i111 = (i11 & 8) | (i11 & 14) | ((i11 >> 6) & 112);
                d0Var.U(2029166765);
                d0Var.U(-492369756);
                objA = d0Var.A();
                obj2 = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
                if (objA == obj2) {
                    objA = new c1(new androidx.compose.animation.core.MutableTransitionState(obj), str3);
                    d0Var.e0(objA);
                }
                d0Var.q(false);
                c1Var = (c1) objA;
                c1Var.a(obj, d0Var, (i111 & 14) | (i111 & 8) | 48);
                d0Var.U(1157296644);
                zE = d0Var.e(c1Var);
                objA2 = d0Var.A();
                if (zE) {
                    objA2 = new p.p(c1Var, 1);
                    d0Var.e0(objA2);
                } else {
                    objA2 = new p.p(c1Var, 1);
                    d0Var.e0(objA2);
                }
                d0Var.q(false);
                e0.b(c1Var, (kotlin.jvm.functions.Function1) objA2, d0Var);
                d0Var.q(false);
                c(c1Var, oVar3, zVarZ, null, fVar, d0Var, (i11 & 112) | 512 | (i11 & 57344), 4);
                oVar4 = oVar3;
                zVar2 = zVarZ;
                str4 = str3;
            }
            u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new p.n(obj, oVar4, zVar2, str4, fVar, i9, i10, 0);
        }
        i11 |= 3072;
        str2 = str;
        if ((i10 & 16) != 0) {
            i11 |= 24576;
        } else if ((i9 & 57344) == 0) {
            if (d0Var.e(fVar)) {
                i15 = 16384;
            } else {
                i15 = 8192;
            }
            i11 |= i15;
        }
        if (i12 != 4) {
            if (i16 != 0) {
                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
            } else {
                oVar3 = oVar2;
            }
            if (i12 != 0) {
                zVarZ = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(0, null, 7);
            } else {
                zVarZ = zVar;
            }
            if (i13 != 0) {
                str3 = "Crossfade";
            } else {
                str3 = str2;
            }
            int i112 = (i11 & 8) | (i11 & 14) | ((i11 >> 6) & 112);
            d0Var.U(2029166765);
            d0Var.U(-492369756);
            objA = d0Var.A();
            obj2 = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
            if (objA == obj2) {
                objA = new c1(new androidx.compose.animation.core.MutableTransitionState(obj), str3);
                d0Var.e0(objA);
            }
            d0Var.q(false);
            c1Var = (c1) objA;
            c1Var.a(obj, d0Var, (i112 & 14) | (i112 & 8) | 48);
            d0Var.U(1157296644);
            zE = d0Var.e(c1Var);
            objA2 = d0Var.A();
            if (zE) {
                objA2 = new p.p(c1Var, 1);
                d0Var.e0(objA2);
            } else {
                objA2 = new p.p(c1Var, 1);
                d0Var.e0(objA2);
            }
            d0Var.q(false);
            e0.b(c1Var, (kotlin.jvm.functions.Function1) objA2, d0Var);
            d0Var.q(false);
            c(c1Var, oVar3, zVarZ, null, fVar, d0Var, (i11 & 112) | 512 | (i11 & 57344), 4);
            oVar4 = oVar3;
            zVar2 = zVarZ;
            str4 = str3;
        } else {
            if (i16 != 0) {
                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
            } else {
                oVar3 = oVar2;
            }
            if (i12 != 0) {
                zVarZ = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(0, null, 7);
            } else {
                zVarZ = zVar;
            }
            if (i13 != 0) {
                str3 = "Crossfade";
            } else {
                str3 = str2;
            }
            int i113 = (i11 & 8) | (i11 & 14) | ((i11 >> 6) & 112);
            d0Var.U(2029166765);
            d0Var.U(-492369756);
            objA = d0Var.A();
            obj2 = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
            if (objA == obj2) {
                objA = new c1(new androidx.compose.animation.core.MutableTransitionState(obj), str3);
                d0Var.e0(objA);
            }
            d0Var.q(false);
            c1Var = (c1) objA;
            c1Var.a(obj, d0Var, (i113 & 14) | (i113 & 8) | 48);
            d0Var.U(1157296644);
            zE = d0Var.e(c1Var);
            objA2 = d0Var.A();
            if (zE) {
                objA2 = new p.p(c1Var, 1);
                d0Var.e0(objA2);
            } else {
                objA2 = new p.p(c1Var, 1);
                d0Var.e0(objA2);
            }
            d0Var.q(false);
            e0.b(c1Var, (kotlin.jvm.functions.Function1) objA2, d0Var);
            d0Var.q(false);
            c(c1Var, oVar3, zVarZ, null, fVar, d0Var, (i11 & 112) | 512 | (i11 & 57344), 4);
            oVar4 = oVar3;
            zVar2 = zVarZ;
            str4 = str3;
        }
        u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new p.n(obj, oVar4, zVar2, str4, fVar, i9, i10, 0);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x017d  */
    /* JADX WARN: Code duplicated, block: B:104:0x019c  */
    /* JADX WARN: Code duplicated, block: B:106:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:110:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:114:0x01b9 A[LOOP:1: B:112:0x01b4->B:114:0x01b9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:118:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:121:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f4 A[LOOP:2: B:119:0x01d3->B:124:0x01f4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:127:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:128:0x0202  */
    /* JADX WARN: Code duplicated, block: B:131:0x0213 A[LOOP:3: B:130:0x0211->B:131:0x0213, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:134:0x028e  */
    /* JADX WARN: Code duplicated, block: B:136:0x0295  */
    /* JADX WARN: Code duplicated, block: B:138:0x029a  */
    /* JADX WARN: Code duplicated, block: B:141:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:145:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:147:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:150:0x0301  */
    /* JADX WARN: Code duplicated, block: B:157:0x0325  */
    /* JADX WARN: Code duplicated, block: B:159:0x0337  */
    /* JADX WARN: Code duplicated, block: B:161:0x0177 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x0194 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x01bc A[EDGE_INSN: B:165:0x01bc->B:115:0x01bc BREAK  A[LOOP:1: B:112:0x01b4->B:114:0x01b9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x01f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x01f8 A[EDGE_INSN: B:167:0x01f8->B:126:0x01f8 BREAK  A[LOOP:2: B:119:0x01d3->B:124:0x01f4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x0308 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x006a  */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x007e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0084  */
    /* JADX WARN: Code duplicated, block: B:47:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:61:0x00af  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:73:0x010d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0135 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:82:0x0137  */
    /* JADX WARN: Code duplicated, block: B:85:0x014d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0152  */
    /* JADX WARN: Code duplicated, block: B:88:0x015f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0161  */
    /* JADX WARN: Code duplicated, block: B:91:0x0164  */
    /* JADX WARN: Code duplicated, block: B:92:0x0167  */
    /* JADX WARN: Code duplicated, block: B:95:0x016f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0171 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0173  */
    public static final void c(c1 c1Var, androidx.compose.ui.Modifier oVar, q.z zVar, kotlin.jvm.functions.Function1 cVar, kotlin.jvm.functions.Function3 fVar, androidx.compose.runtime.Composer mVar, int i9, int i10) {
        int i11;
        androidx.compose.ui.Modifier oVar2;
        int i12;
        int i13;
        kotlin.jvm.functions.Function1 cVar2;
        int i14;
        int i15;
        int i16;
        androidx.compose.ui.Modifier oVar3;
        int i17;
        q.z zVarZ;
        Object objA;
        recovered.s5.CaseComposerEmptySentinel eVar;
        Object obj;
        l0.s sVar;
        Object objA2;
        Map map;
        Object objB;
        m1 m1Var;
        Map map2;
        l0.s sVar2;
        kotlin.jvm.functions.Function1 cVar3;
        androidx.compose.ui.layout.MeasurePolicy vVarB;
        androidx.compose.ui.unit.Density bVar;
        androidx.compose.ui.unit.LayoutDirection iVar;
        h2 h2Var;
        recovered.g1.FactoryLayoutNodeMerged kVar;
        androidx.compose.runtime.internal.ComposableLambdaImpl bVarG;
        int i18;
        int size;
        int i19;
        boolean z;
        boolean z8;
        kotlin.jvm.functions.Function2 eVar2;
        kotlin.jvm.functions.Function1 cVar4;
        q.z zVar2;
        ListIterator listIterator;
        int i20;
        a0 a0Var;
        int size2;
        int i21;
        boolean zE;
        Object objA3;
        kotlin.jvm.functions.Function1 cVar5;
        int i22;
        boolean z9;
        int i23;
        int i24;
        int i25;
        int i26;
        int iK;
        int i27;
        Object obj2;
        int i28;
        u1 u1VarS;
        recovered.v4.DiDalamnyaXLong.m(c1Var, "<this>");
        recovered.v4.DiDalamnyaXLong.m(fVar, "content");
        androidx.compose.runtime.ComposerImpl d0Var = (androidx.compose.runtime.ComposerImpl) mVar;
        d0Var.V(679005231);
        if ((i10 & Integer.MIN_VALUE) != 0) {
            i11 = i9 | 6;
        } else if ((i9 & 14) == 0) {
            i11 = (d0Var.e(c1Var) ? 4 : 2) | i9;
        } else {
            i11 = i9;
        }
        int i29 = i10 & 1;
        if (i29 == 0) {
            if ((i9 & 112) == 0) {
                oVar2 = oVar;
                i11 |= d0Var.e(oVar2) ? 32 : 16;
            }
            i12 = i10 & 2;
            if (i12 != 0) {
                i11 |= 128;
            }
            i13 = i10 & 4;
            if (i13 != 0) {
                if ((i9 & 7168) == 0) {
                    cVar2 = cVar;
                    if (d0Var.e(cVar2)) {
                        i14 = 2048;
                    } else {
                        i14 = 1024;
                    }
                    i11 |= i14;
                }
                if ((i10 & 8) != 0) {
                    i11 |= 24576;
                } else if ((57344 & i9) == 0) {
                    if (d0Var.e(fVar)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i11 |= i15;
                }
                i16 = i11;
                if (i12 != 2 && (46811 & i16) == 9362 && d0Var.x()) {
                    d0Var.P();
                    zVar2 = zVar;
                    cVar4 = cVar2;
                } else {
                    if (i29 != 0) {
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    i17 = 0;
                    if (i12 != 0) {
                        zVarZ = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(0, null, 7);
                    } else {
                        zVarZ = zVar;
                    }
                    if (i13 != 0) {
                        cVar2 = p.o.f6958s;
                    }
                    d0Var.U(-492369756);
                    objA = d0Var.A();
                    eVar = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
                    obj = objA;
                    if (objA == eVar) {
                        l0.s sVarY = e0.y();
                        sVarY.add(c1Var.b());
                        d0Var.e0(sVarY);
                        obj = sVarY;
                    }
                    d0Var.q(false);
                    sVar = (l0.s) obj;
                    d0Var.U(-492369756);
                    objA2 = d0Var.A();
                    if (objA2 == eVar) {
                        objA2 = new LinkedHashMap();
                        d0Var.e0(objA2);
                    }
                    d0Var.q(false);
                    map = (Map) objA2;
                    d0Var.U(-1621449213);
                    objB = c1Var.b();
                    m1Var = c1Var.f7139c;
                    if (recovered.v4.DiDalamnyaXLong.c(objB, m1Var.getValue()) && (sVaandroidx.compose.foundation.BorderStrokeize() != 1 || !recovered.v4.DiDalamnyaXLong.c(sVar.get(0), m1Var.getValue()))) {
                        d0Var.U(1157296644);
                        zE = d0Var.e(c1Var);
                        objA3 = d0Var.A();
                        if (zE || objA3 == eVar) {
                            objA3 = new p.p(c1Var, i17);
                            d0Var.e0(objA3);
                        }
                        d0Var.q(false);
                        cVar5 = (kotlin.jvm.functions.Function1) objA3;
                        recovered.v4.DiDalamnyaXLong.m(cVar5, "predicate");
                        if (sVar instanceof RandomAccess) {
                            i22 = new o7.e(0, recovered.v4.DiDalamnyaXLong.K(sVar), 1).f6870t;
                            if (i22 >= 0) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if (z9) {
                                i23 = 0;
                            } else {
                                i23 = i22;
                            }
                            i24 = i23;
                            i25 = 0;
                            while (z9) {
                                if (i24 != i22) {
                                    i27 = i24 + 1;
                                } else {
                                    if (!z9) {
                                        throw new NoSuchElementException();
                                    }
                                    i27 = i24;
                                    z9 = false;
                                }
                                obj2 = sVar.get(i24);
                                int i30 = i22;
                                boolean z10 = z9;
                                if (!((Boolean) cVar5.invoke(obj2)).booleanValue()) {
                                    i28 = i25;
                                    if (i28 != i24) {
                                        sVaandroidx.compose.foundation.BorderStrokeet(i28, obj2);
                                    }
                                    i25 = i28 + 1;
                                }
                                i22 = i30;
                                i24 = i27;
                                z9 = z10;
                            }
                            i26 = i25;
                            if (i26 < sVaandroidx.compose.foundation.BorderStrokeize() && i26 <= (iK = recovered.v4.DiDalamnyaXLong.K(sVar))) {
                                while (true) {
                                    sVar.remove(iK);
                                    if (iK == i26) {
                                        break;
                                    } else {
                                        iK--;
                                    }
                                }
                            }
                        } else {
                            z6.m.B0(sVar, cVar5);
                        }
                        map.clear();
                    }
                    d0Var.q(false);
                    if (!map.containsKey(m1Var.getValue())) {
                        listIterator = sVar.listIterator();
                        i20 = 0;
                        while (true) {
                            a0Var = (a0) listIterator;
                            if (!a0Var.hasNext()) {
                                i20 = -1;
                                break;
                            } else if (recovered.v4.DiDalamnyaXLong.c(cVar2.invoke(a0Var.next()), cVar2.invoke(m1Var.getValue()))) {
                                break;
                            } else {
                                i20++;
                            }
                        }
                        if (i20 == -1) {
                            sVar.add(m1Var.getValue());
                        } else {
                            sVaandroidx.compose.foundation.BorderStrokeet(i20, m1Var.getValue());
                        }
                        map.clear();
                        size2 = sVaandroidx.compose.foundation.BorderStrokeize();
                        i21 = 0;
                        while (i21 < size2) {
                            Object obj3 = sVar.get(i21);
                            Map map3 = map;
                            map3.put(obj3, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var, -1426421288, new p.s(c1Var, i16, zVarZ, obj3, fVar)));
                            i21++;
                            sVar = sVar;
                            map = map3;
                            cVar2 = cVar2;
                        }
                    }
                    map2 = map;
                    sVar2 = sVar;
                    cVar3 = cVar2;
                    d0Var.U(733328855);
                    vVarB = recovered.u.BoxKt.b(androidx.compose.ui.Alignment_Companion.f6621s, false, d0Var);
                    d0Var.U(-1323940314);
                    bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                    iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                    h2Var = (h2) d0Var.k(f1.f984p);
                    recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                    kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                    bVarG = androidx.compose.ui.layout.a.g(oVar3);
                    i18 = ((((((i16 >> 3) & 14) << 3) & 112) << 9) & 7168) | 6;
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
                    y1.l((i18 >> 3) & 112, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                    d0Var.U(-2137368960);
                    if (((i18 >> 9) & 10) == 2 || !d0Var.x()) {
                        d0Var.U(-1621447954);
                        size = sVar2.size();
                        i19 = 0;
                        while (i19 < size) {
                            l0.s sVar3 = sVar2;
                            Object obj4 = sVar3.get(i19);
                            d0Var.Q(-450541366, 0, cVar3.invoke(obj4), null);
                            eVar2 = (kotlin.jvm.functions.Function2) map2.get(obj4);
                            if (eVar2 != null) {
                                eVar2.invoke(d0Var, 0);
                            }
                            d0Var.q(false);
                            i19++;
                            sVar2 = sVar3;
                        }
                        z = false;
                        d0Var.q(false);
                        z8 = true;
                    } else {
                        d0Var.P();
                        z8 = true;
                        z = false;
                    }
                    recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, z, z, z8, z);
                    d0Var.q(z);
                    cVar4 = cVar3;
                    oVar2 = oVar3;
                    zVar2 = zVarZ;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new p.n(c1Var, oVar2, zVar2, cVar4, fVar, i9, i10, 1);
            }
            i11 |= 3072;
            cVar2 = cVar;
            if ((i10 & 8) != 0) {
                i11 |= 24576;
            } else if ((57344 & i9) == 0) {
                if (d0Var.e(fVar)) {
                    i15 = 16384;
                } else {
                    i15 = 8192;
                }
                i11 |= i15;
            }
            i16 = i11;
            if (i12 != 2) {
                if (i29 != 0) {
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                i17 = 0;
                if (i12 != 0) {
                    zVarZ = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(0, null, 7);
                } else {
                    zVarZ = zVar;
                }
                if (i13 != 0) {
                    cVar2 = p.o.f6958s;
                }
                d0Var.U(-492369756);
                objA = d0Var.A();
                eVar = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
                obj = objA;
                if (objA == eVar) {
                    l0.s sVarY2 = e0.y();
                    sVarY2.add(c1Var.b());
                    d0Var.e0(sVarY2);
                    obj = sVarY2;
                }
                d0Var.q(false);
                sVar = (l0.s) obj;
                d0Var.U(-492369756);
                objA2 = d0Var.A();
                if (objA2 == eVar) {
                    objA2 = new LinkedHashMap();
                    d0Var.e0(objA2);
                }
                d0Var.q(false);
                map = (Map) objA2;
                d0Var.U(-1621449213);
                objB = c1Var.b();
                m1Var = c1Var.f7139c;
                if (recovered.v4.DiDalamnyaXLong.c(objB, m1Var.getValue())) {
                    d0Var.U(1157296644);
                    zE = d0Var.e(c1Var);
                    objA3 = d0Var.A();
                    if (zE) {
                        objA3 = new p.p(c1Var, i17);
                        d0Var.e0(objA3);
                    } else {
                        objA3 = new p.p(c1Var, i17);
                        d0Var.e0(objA3);
                    }
                    d0Var.q(false);
                    cVar5 = (kotlin.jvm.functions.Function1) objA3;
                    recovered.v4.DiDalamnyaXLong.m(cVar5, "predicate");
                    if (sVar instanceof RandomAccess) {
                        i22 = new o7.e(0, recovered.v4.DiDalamnyaXLong.K(sVar), 1).f6870t;
                        if (i22 >= 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (z9) {
                            i23 = 0;
                        } else {
                            i23 = i22;
                        }
                        i24 = i23;
                        i25 = 0;
                        while (z9) {
                            if (i24 != i22) {
                                i27 = i24 + 1;
                            } else {
                                if (!z9) {
                                    throw new NoSuchElementException();
                                }
                                i27 = i24;
                                z9 = false;
                            }
                            obj2 = sVar.get(i24);
                            int i31 = i22;
                            boolean z11 = z9;
                            if (!((Boolean) cVar5.invoke(obj2)).booleanValue()) {
                                i28 = i25;
                                if (i28 != i24) {
                                    sVaandroidx.compose.foundation.BorderStrokeet(i28, obj2);
                                }
                                i25 = i28 + 1;
                            }
                            i22 = i31;
                            i24 = i27;
                            z9 = z11;
                        }
                        i26 = i25;
                        if (i26 < sVaandroidx.compose.foundation.BorderStrokeize()) {
                            while (true) {
                                sVar.remove(iK);
                                if (iK == i26) {
                                    break;
                                    break;
                                }
                                iK--;
                            }
                        }
                    } else {
                        z6.m.B0(sVar, cVar5);
                    }
                    map.clear();
                }
                d0Var.q(false);
                if (!map.containsKey(m1Var.getValue())) {
                    listIterator = sVar.listIterator();
                    i20 = 0;
                    while (true) {
                        a0Var = (a0) listIterator;
                        if (!a0Var.hasNext()) {
                            i20 = -1;
                            break;
                        } else {
                            if (recovered.v4.DiDalamnyaXLong.c(cVar2.invoke(a0Var.next()), cVar2.invoke(m1Var.getValue()))) {
                                break;
                                break;
                            }
                            i20++;
                        }
                    }
                    if (i20 == -1) {
                        sVar.add(m1Var.getValue());
                    } else {
                        sVaandroidx.compose.foundation.BorderStrokeet(i20, m1Var.getValue());
                    }
                    map.clear();
                    size2 = sVaandroidx.compose.foundation.BorderStrokeize();
                    i21 = 0;
                    while (i21 < size2) {
                        Object obj5 = sVar.get(i21);
                        Map map4 = map;
                        map4.put(obj5, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var, -1426421288, new p.s(c1Var, i16, zVarZ, obj5, fVar)));
                        i21++;
                        sVar = sVar;
                        map = map4;
                        cVar2 = cVar2;
                    }
                }
                map2 = map;
                sVar2 = sVar;
                cVar3 = cVar2;
                d0Var.U(733328855);
                vVarB = recovered.u.BoxKt.b(androidx.compose.ui.Alignment_Companion.f6621s, false, d0Var);
                d0Var.U(-1323940314);
                bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                h2Var = (h2) d0Var.k(f1.f984p);
                recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                bVarG = androidx.compose.ui.layout.a.g(oVar3);
                i18 = ((((((i16 >> 3) & 14) << 3) & 112) << 9) & 7168) | 6;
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
                y1.l((i18 >> 3) & 112, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                d0Var.U(-2137368960);
                if (((i18 >> 9) & 10) == 2) {
                    d0Var.U(-1621447954);
                    size = sVar2.size();
                    i19 = 0;
                    while (i19 < size) {
                        l0.s sVar4 = sVar2;
                        Object obj6 = sVar4.get(i19);
                        d0Var.Q(-450541366, 0, cVar3.invoke(obj6), null);
                        eVar2 = (kotlin.jvm.functions.Function2) map2.get(obj6);
                        if (eVar2 != null) {
                            eVar2.invoke(d0Var, 0);
                        }
                        d0Var.q(false);
                        i19++;
                        sVar2 = sVar4;
                    }
                    z = false;
                    d0Var.q(false);
                    z8 = true;
                } else {
                    d0Var.U(-1621447954);
                    size = sVar2.size();
                    i19 = 0;
                    while (i19 < size) {
                        l0.s sVar5 = sVar2;
                        Object obj7 = sVar5.get(i19);
                        d0Var.Q(-450541366, 0, cVar3.invoke(obj7), null);
                        eVar2 = (kotlin.jvm.functions.Function2) map2.get(obj7);
                        if (eVar2 != null) {
                            eVar2.invoke(d0Var, 0);
                        }
                        d0Var.q(false);
                        i19++;
                        sVar2 = sVar5;
                    }
                    z = false;
                    d0Var.q(false);
                    z8 = true;
                }
                recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, z, z, z8, z);
                d0Var.q(z);
                cVar4 = cVar3;
                oVar2 = oVar3;
                zVar2 = zVarZ;
            } else {
                if (i29 != 0) {
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                i17 = 0;
                if (i12 != 0) {
                    zVarZ = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(0, null, 7);
                } else {
                    zVarZ = zVar;
                }
                if (i13 != 0) {
                    cVar2 = p.o.f6958s;
                }
                d0Var.U(-492369756);
                objA = d0Var.A();
                eVar = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
                obj = objA;
                if (objA == eVar) {
                    l0.s sVarY3 = e0.y();
                    sVarY3.add(c1Var.b());
                    d0Var.e0(sVarY3);
                    obj = sVarY3;
                }
                d0Var.q(false);
                sVar = (l0.s) obj;
                d0Var.U(-492369756);
                objA2 = d0Var.A();
                if (objA2 == eVar) {
                    objA2 = new LinkedHashMap();
                    d0Var.e0(objA2);
                }
                d0Var.q(false);
                map = (Map) objA2;
                d0Var.U(-1621449213);
                objB = c1Var.b();
                m1Var = c1Var.f7139c;
                if (recovered.v4.DiDalamnyaXLong.c(objB, m1Var.getValue())) {
                    d0Var.U(1157296644);
                    zE = d0Var.e(c1Var);
                    objA3 = d0Var.A();
                    if (zE) {
                        objA3 = new p.p(c1Var, i17);
                        d0Var.e0(objA3);
                    } else {
                        objA3 = new p.p(c1Var, i17);
                        d0Var.e0(objA3);
                    }
                    d0Var.q(false);
                    cVar5 = (kotlin.jvm.functions.Function1) objA3;
                    recovered.v4.DiDalamnyaXLong.m(cVar5, "predicate");
                    if (sVar instanceof RandomAccess) {
                        i22 = new o7.e(0, recovered.v4.DiDalamnyaXLong.K(sVar), 1).f6870t;
                        if (i22 >= 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (z9) {
                            i23 = 0;
                        } else {
                            i23 = i22;
                        }
                        i24 = i23;
                        i25 = 0;
                        while (z9) {
                            if (i24 != i22) {
                                i27 = i24 + 1;
                            } else {
                                if (!z9) {
                                    throw new NoSuchElementException();
                                }
                                i27 = i24;
                                z9 = false;
                            }
                            obj2 = sVar.get(i24);
                            int i32 = i22;
                            boolean z12 = z9;
                            if (!((Boolean) cVar5.invoke(obj2)).booleanValue()) {
                                i28 = i25;
                                if (i28 != i24) {
                                    sVaandroidx.compose.foundation.BorderStrokeet(i28, obj2);
                                }
                                i25 = i28 + 1;
                            }
                            i22 = i32;
                            i24 = i27;
                            z9 = z12;
                        }
                        i26 = i25;
                        if (i26 < sVaandroidx.compose.foundation.BorderStrokeize()) {
                            while (true) {
                                sVar.remove(iK);
                                if (iK == i26) {
                                    break;
                                    break;
                                }
                                iK--;
                            }
                        }
                    } else {
                        z6.m.B0(sVar, cVar5);
                    }
                    map.clear();
                }
                d0Var.q(false);
                if (!map.containsKey(m1Var.getValue())) {
                    listIterator = sVar.listIterator();
                    i20 = 0;
                    while (true) {
                        a0Var = (a0) listIterator;
                        if (!a0Var.hasNext()) {
                            i20 = -1;
                            break;
                        } else {
                            if (recovered.v4.DiDalamnyaXLong.c(cVar2.invoke(a0Var.next()), cVar2.invoke(m1Var.getValue()))) {
                                break;
                                break;
                            }
                            i20++;
                        }
                    }
                    if (i20 == -1) {
                        sVar.add(m1Var.getValue());
                    } else {
                        sVaandroidx.compose.foundation.BorderStrokeet(i20, m1Var.getValue());
                    }
                    map.clear();
                    size2 = sVaandroidx.compose.foundation.BorderStrokeize();
                    i21 = 0;
                    while (i21 < size2) {
                        Object obj8 = sVar.get(i21);
                        Map map5 = map;
                        map5.put(obj8, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var, -1426421288, new p.s(c1Var, i16, zVarZ, obj8, fVar)));
                        i21++;
                        sVar = sVar;
                        map = map5;
                        cVar2 = cVar2;
                    }
                }
                map2 = map;
                sVar2 = sVar;
                cVar3 = cVar2;
                d0Var.U(733328855);
                vVarB = recovered.u.BoxKt.b(androidx.compose.ui.Alignment_Companion.f6621s, false, d0Var);
                d0Var.U(-1323940314);
                bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                h2Var = (h2) d0Var.k(f1.f984p);
                recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                bVarG = androidx.compose.ui.layout.a.g(oVar3);
                i18 = ((((((i16 >> 3) & 14) << 3) & 112) << 9) & 7168) | 6;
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
                y1.l((i18 >> 3) & 112, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                d0Var.U(-2137368960);
                if (((i18 >> 9) & 10) == 2) {
                    d0Var.U(-1621447954);
                    size = sVar2.size();
                    i19 = 0;
                    while (i19 < size) {
                        l0.s sVar6 = sVar2;
                        Object obj9 = sVar6.get(i19);
                        d0Var.Q(-450541366, 0, cVar3.invoke(obj9), null);
                        eVar2 = (kotlin.jvm.functions.Function2) map2.get(obj9);
                        if (eVar2 != null) {
                            eVar2.invoke(d0Var, 0);
                        }
                        d0Var.q(false);
                        i19++;
                        sVar2 = sVar6;
                    }
                    z = false;
                    d0Var.q(false);
                    z8 = true;
                } else {
                    d0Var.U(-1621447954);
                    size = sVar2.size();
                    i19 = 0;
                    while (i19 < size) {
                        l0.s sVar7 = sVar2;
                        Object obj10 = sVar7.get(i19);
                        d0Var.Q(-450541366, 0, cVar3.invoke(obj10), null);
                        eVar2 = (kotlin.jvm.functions.Function2) map2.get(obj10);
                        if (eVar2 != null) {
                            eVar2.invoke(d0Var, 0);
                        }
                        d0Var.q(false);
                        i19++;
                        sVar2 = sVar7;
                    }
                    z = false;
                    d0Var.q(false);
                    z8 = true;
                }
                recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, z, z, z8, z);
                d0Var.q(z);
                cVar4 = cVar3;
                oVar2 = oVar3;
                zVar2 = zVarZ;
            }
            u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new p.n(c1Var, oVar2, zVar2, cVar4, fVar, i9, i10, 1);
        }
        i11 |= 48;
        oVar2 = oVar;
        i12 = i10 & 2;
        if (i12 != 0) {
            i11 |= 128;
        }
        i13 = i10 & 4;
        if (i13 != 0) {
            if ((i9 & 7168) == 0) {
                cVar2 = cVar;
                if (d0Var.e(cVar2)) {
                    i14 = 2048;
                } else {
                    i14 = 1024;
                }
                i11 |= i14;
            }
            if ((i10 & 8) != 0) {
                i11 |= 24576;
            } else if ((57344 & i9) == 0) {
                if (d0Var.e(fVar)) {
                    i15 = 16384;
                } else {
                    i15 = 8192;
                }
                i11 |= i15;
            }
            i16 = i11;
            if (i12 != 2) {
                if (i29 != 0) {
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                i17 = 0;
                if (i12 != 0) {
                    zVarZ = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(0, null, 7);
                } else {
                    zVarZ = zVar;
                }
                if (i13 != 0) {
                    cVar2 = p.o.f6958s;
                }
                d0Var.U(-492369756);
                objA = d0Var.A();
                eVar = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
                obj = objA;
                if (objA == eVar) {
                    l0.s sVarY4 = e0.y();
                    sVarY4.add(c1Var.b());
                    d0Var.e0(sVarY4);
                    obj = sVarY4;
                }
                d0Var.q(false);
                sVar = (l0.s) obj;
                d0Var.U(-492369756);
                objA2 = d0Var.A();
                if (objA2 == eVar) {
                    objA2 = new LinkedHashMap();
                    d0Var.e0(objA2);
                }
                d0Var.q(false);
                map = (Map) objA2;
                d0Var.U(-1621449213);
                objB = c1Var.b();
                m1Var = c1Var.f7139c;
                if (recovered.v4.DiDalamnyaXLong.c(objB, m1Var.getValue())) {
                    d0Var.U(1157296644);
                    zE = d0Var.e(c1Var);
                    objA3 = d0Var.A();
                    if (zE) {
                        objA3 = new p.p(c1Var, i17);
                        d0Var.e0(objA3);
                    } else {
                        objA3 = new p.p(c1Var, i17);
                        d0Var.e0(objA3);
                    }
                    d0Var.q(false);
                    cVar5 = (kotlin.jvm.functions.Function1) objA3;
                    recovered.v4.DiDalamnyaXLong.m(cVar5, "predicate");
                    if (sVar instanceof RandomAccess) {
                        i22 = new o7.e(0, recovered.v4.DiDalamnyaXLong.K(sVar), 1).f6870t;
                        if (i22 >= 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (z9) {
                            i23 = 0;
                        } else {
                            i23 = i22;
                        }
                        i24 = i23;
                        i25 = 0;
                        while (z9) {
                            if (i24 != i22) {
                                i27 = i24 + 1;
                            } else {
                                if (!z9) {
                                    throw new NoSuchElementException();
                                }
                                i27 = i24;
                                z9 = false;
                            }
                            obj2 = sVar.get(i24);
                            int i33 = i22;
                            boolean z13 = z9;
                            if (!((Boolean) cVar5.invoke(obj2)).booleanValue()) {
                                i28 = i25;
                                if (i28 != i24) {
                                    sVaandroidx.compose.foundation.BorderStrokeet(i28, obj2);
                                }
                                i25 = i28 + 1;
                            }
                            i22 = i33;
                            i24 = i27;
                            z9 = z13;
                        }
                        i26 = i25;
                        if (i26 < sVaandroidx.compose.foundation.BorderStrokeize()) {
                            while (true) {
                                sVar.remove(iK);
                                if (iK == i26) {
                                    break;
                                    break;
                                }
                                iK--;
                            }
                        }
                    } else {
                        z6.m.B0(sVar, cVar5);
                    }
                    map.clear();
                }
                d0Var.q(false);
                if (!map.containsKey(m1Var.getValue())) {
                    listIterator = sVar.listIterator();
                    i20 = 0;
                    while (true) {
                        a0Var = (a0) listIterator;
                        if (!a0Var.hasNext()) {
                            i20 = -1;
                            break;
                        } else {
                            if (recovered.v4.DiDalamnyaXLong.c(cVar2.invoke(a0Var.next()), cVar2.invoke(m1Var.getValue()))) {
                                break;
                                break;
                            }
                            i20++;
                        }
                    }
                    if (i20 == -1) {
                        sVar.add(m1Var.getValue());
                    } else {
                        sVaandroidx.compose.foundation.BorderStrokeet(i20, m1Var.getValue());
                    }
                    map.clear();
                    size2 = sVaandroidx.compose.foundation.BorderStrokeize();
                    i21 = 0;
                    while (i21 < size2) {
                        Object obj11 = sVar.get(i21);
                        Map map6 = map;
                        map6.put(obj11, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var, -1426421288, new p.s(c1Var, i16, zVarZ, obj11, fVar)));
                        i21++;
                        sVar = sVar;
                        map = map6;
                        cVar2 = cVar2;
                    }
                }
                map2 = map;
                sVar2 = sVar;
                cVar3 = cVar2;
                d0Var.U(733328855);
                vVarB = recovered.u.BoxKt.b(androidx.compose.ui.Alignment_Companion.f6621s, false, d0Var);
                d0Var.U(-1323940314);
                bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                h2Var = (h2) d0Var.k(f1.f984p);
                recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                bVarG = androidx.compose.ui.layout.a.g(oVar3);
                i18 = ((((((i16 >> 3) & 14) << 3) & 112) << 9) & 7168) | 6;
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
                y1.l((i18 >> 3) & 112, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                d0Var.U(-2137368960);
                if (((i18 >> 9) & 10) == 2) {
                    d0Var.U(-1621447954);
                    size = sVar2.size();
                    i19 = 0;
                    while (i19 < size) {
                        l0.s sVar8 = sVar2;
                        Object obj12 = sVar8.get(i19);
                        d0Var.Q(-450541366, 0, cVar3.invoke(obj12), null);
                        eVar2 = (kotlin.jvm.functions.Function2) map2.get(obj12);
                        if (eVar2 != null) {
                            eVar2.invoke(d0Var, 0);
                        }
                        d0Var.q(false);
                        i19++;
                        sVar2 = sVar8;
                    }
                    z = false;
                    d0Var.q(false);
                    z8 = true;
                } else {
                    d0Var.U(-1621447954);
                    size = sVar2.size();
                    i19 = 0;
                    while (i19 < size) {
                        l0.s sVar9 = sVar2;
                        Object obj13 = sVar9.get(i19);
                        d0Var.Q(-450541366, 0, cVar3.invoke(obj13), null);
                        eVar2 = (kotlin.jvm.functions.Function2) map2.get(obj13);
                        if (eVar2 != null) {
                            eVar2.invoke(d0Var, 0);
                        }
                        d0Var.q(false);
                        i19++;
                        sVar2 = sVar9;
                    }
                    z = false;
                    d0Var.q(false);
                    z8 = true;
                }
                recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, z, z, z8, z);
                d0Var.q(z);
                cVar4 = cVar3;
                oVar2 = oVar3;
                zVar2 = zVarZ;
            } else {
                if (i29 != 0) {
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                i17 = 0;
                if (i12 != 0) {
                    zVarZ = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(0, null, 7);
                } else {
                    zVarZ = zVar;
                }
                if (i13 != 0) {
                    cVar2 = p.o.f6958s;
                }
                d0Var.U(-492369756);
                objA = d0Var.A();
                eVar = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
                obj = objA;
                if (objA == eVar) {
                    l0.s sVarY5 = e0.y();
                    sVarY5.add(c1Var.b());
                    d0Var.e0(sVarY5);
                    obj = sVarY5;
                }
                d0Var.q(false);
                sVar = (l0.s) obj;
                d0Var.U(-492369756);
                objA2 = d0Var.A();
                if (objA2 == eVar) {
                    objA2 = new LinkedHashMap();
                    d0Var.e0(objA2);
                }
                d0Var.q(false);
                map = (Map) objA2;
                d0Var.U(-1621449213);
                objB = c1Var.b();
                m1Var = c1Var.f7139c;
                if (recovered.v4.DiDalamnyaXLong.c(objB, m1Var.getValue())) {
                    d0Var.U(1157296644);
                    zE = d0Var.e(c1Var);
                    objA3 = d0Var.A();
                    if (zE) {
                        objA3 = new p.p(c1Var, i17);
                        d0Var.e0(objA3);
                    } else {
                        objA3 = new p.p(c1Var, i17);
                        d0Var.e0(objA3);
                    }
                    d0Var.q(false);
                    cVar5 = (kotlin.jvm.functions.Function1) objA3;
                    recovered.v4.DiDalamnyaXLong.m(cVar5, "predicate");
                    if (sVar instanceof RandomAccess) {
                        i22 = new o7.e(0, recovered.v4.DiDalamnyaXLong.K(sVar), 1).f6870t;
                        if (i22 >= 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (z9) {
                            i23 = 0;
                        } else {
                            i23 = i22;
                        }
                        i24 = i23;
                        i25 = 0;
                        while (z9) {
                            if (i24 != i22) {
                                i27 = i24 + 1;
                            } else {
                                if (!z9) {
                                    throw new NoSuchElementException();
                                }
                                i27 = i24;
                                z9 = false;
                            }
                            obj2 = sVar.get(i24);
                            int i34 = i22;
                            boolean z14 = z9;
                            if (!((Boolean) cVar5.invoke(obj2)).booleanValue()) {
                                i28 = i25;
                                if (i28 != i24) {
                                    sVaandroidx.compose.foundation.BorderStrokeet(i28, obj2);
                                }
                                i25 = i28 + 1;
                            }
                            i22 = i34;
                            i24 = i27;
                            z9 = z14;
                        }
                        i26 = i25;
                        if (i26 < sVaandroidx.compose.foundation.BorderStrokeize()) {
                            while (true) {
                                sVar.remove(iK);
                                if (iK == i26) {
                                    break;
                                    break;
                                }
                                iK--;
                            }
                        }
                    } else {
                        z6.m.B0(sVar, cVar5);
                    }
                    map.clear();
                }
                d0Var.q(false);
                if (!map.containsKey(m1Var.getValue())) {
                    listIterator = sVar.listIterator();
                    i20 = 0;
                    while (true) {
                        a0Var = (a0) listIterator;
                        if (!a0Var.hasNext()) {
                            i20 = -1;
                            break;
                        } else {
                            if (recovered.v4.DiDalamnyaXLong.c(cVar2.invoke(a0Var.next()), cVar2.invoke(m1Var.getValue()))) {
                                break;
                                break;
                            }
                            i20++;
                        }
                    }
                    if (i20 == -1) {
                        sVar.add(m1Var.getValue());
                    } else {
                        sVaandroidx.compose.foundation.BorderStrokeet(i20, m1Var.getValue());
                    }
                    map.clear();
                    size2 = sVaandroidx.compose.foundation.BorderStrokeize();
                    i21 = 0;
                    while (i21 < size2) {
                        Object obj14 = sVar.get(i21);
                        Map map7 = map;
                        map7.put(obj14, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var, -1426421288, new p.s(c1Var, i16, zVarZ, obj14, fVar)));
                        i21++;
                        sVar = sVar;
                        map = map7;
                        cVar2 = cVar2;
                    }
                }
                map2 = map;
                sVar2 = sVar;
                cVar3 = cVar2;
                d0Var.U(733328855);
                vVarB = recovered.u.BoxKt.b(androidx.compose.ui.Alignment_Companion.f6621s, false, d0Var);
                d0Var.U(-1323940314);
                bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
                iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
                h2Var = (h2) d0Var.k(f1.f984p);
                recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                bVarG = androidx.compose.ui.layout.a.g(oVar3);
                i18 = ((((((i16 >> 3) & 14) << 3) & 112) << 9) & 7168) | 6;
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
                y1.l((i18 >> 3) & 112, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
                d0Var.U(-2137368960);
                if (((i18 >> 9) & 10) == 2) {
                    d0Var.U(-1621447954);
                    size = sVar2.size();
                    i19 = 0;
                    while (i19 < size) {
                        l0.s sVar10 = sVar2;
                        Object obj15 = sVar10.get(i19);
                        d0Var.Q(-450541366, 0, cVar3.invoke(obj15), null);
                        eVar2 = (kotlin.jvm.functions.Function2) map2.get(obj15);
                        if (eVar2 != null) {
                            eVar2.invoke(d0Var, 0);
                        }
                        d0Var.q(false);
                        i19++;
                        sVar2 = sVar10;
                    }
                    z = false;
                    d0Var.q(false);
                    z8 = true;
                } else {
                    d0Var.U(-1621447954);
                    size = sVar2.size();
                    i19 = 0;
                    while (i19 < size) {
                        l0.s sVar11 = sVar2;
                        Object obj16 = sVar11.get(i19);
                        d0Var.Q(-450541366, 0, cVar3.invoke(obj16), null);
                        eVar2 = (kotlin.jvm.functions.Function2) map2.get(obj16);
                        if (eVar2 != null) {
                            eVar2.invoke(d0Var, 0);
                        }
                        d0Var.q(false);
                        i19++;
                        sVar2 = sVar11;
                    }
                    z = false;
                    d0Var.q(false);
                    z8 = true;
                }
                recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, z, z, z8, z);
                d0Var.q(z);
                cVar4 = cVar3;
                oVar2 = oVar3;
                zVar2 = zVarZ;
            }
            u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new p.n(c1Var, oVar2, zVar2, cVar4, fVar, i9, i10, 1);
        }
        i11 |= 3072;
        cVar2 = cVar;
        if ((i10 & 8) != 0) {
            i11 |= 24576;
        } else if ((57344 & i9) == 0) {
            if (d0Var.e(fVar)) {
                i15 = 16384;
            } else {
                i15 = 8192;
            }
            i11 |= i15;
        }
        i16 = i11;
        if (i12 != 2) {
            if (i29 != 0) {
                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
            } else {
                oVar3 = oVar2;
            }
            i17 = 0;
            if (i12 != 0) {
                zVarZ = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(0, null, 7);
            } else {
                zVarZ = zVar;
            }
            if (i13 != 0) {
                cVar2 = p.o.f6958s;
            }
            d0Var.U(-492369756);
            objA = d0Var.A();
            eVar = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
            obj = objA;
            if (objA == eVar) {
                l0.s sVarY6 = e0.y();
                sVarY6.add(c1Var.b());
                d0Var.e0(sVarY6);
                obj = sVarY6;
            }
            d0Var.q(false);
            sVar = (l0.s) obj;
            d0Var.U(-492369756);
            objA2 = d0Var.A();
            if (objA2 == eVar) {
                objA2 = new LinkedHashMap();
                d0Var.e0(objA2);
            }
            d0Var.q(false);
            map = (Map) objA2;
            d0Var.U(-1621449213);
            objB = c1Var.b();
            m1Var = c1Var.f7139c;
            if (recovered.v4.DiDalamnyaXLong.c(objB, m1Var.getValue())) {
                d0Var.U(1157296644);
                zE = d0Var.e(c1Var);
                objA3 = d0Var.A();
                if (zE) {
                    objA3 = new p.p(c1Var, i17);
                    d0Var.e0(objA3);
                } else {
                    objA3 = new p.p(c1Var, i17);
                    d0Var.e0(objA3);
                }
                d0Var.q(false);
                cVar5 = (kotlin.jvm.functions.Function1) objA3;
                recovered.v4.DiDalamnyaXLong.m(cVar5, "predicate");
                if (sVar instanceof RandomAccess) {
                    i22 = new o7.e(0, recovered.v4.DiDalamnyaXLong.K(sVar), 1).f6870t;
                    if (i22 >= 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (z9) {
                        i23 = 0;
                    } else {
                        i23 = i22;
                    }
                    i24 = i23;
                    i25 = 0;
                    while (z9) {
                        if (i24 != i22) {
                            i27 = i24 + 1;
                        } else {
                            if (!z9) {
                                throw new NoSuchElementException();
                            }
                            i27 = i24;
                            z9 = false;
                        }
                        obj2 = sVar.get(i24);
                        int i35 = i22;
                        boolean z15 = z9;
                        if (!((Boolean) cVar5.invoke(obj2)).booleanValue()) {
                            i28 = i25;
                            if (i28 != i24) {
                                sVaandroidx.compose.foundation.BorderStrokeet(i28, obj2);
                            }
                            i25 = i28 + 1;
                        }
                        i22 = i35;
                        i24 = i27;
                        z9 = z15;
                    }
                    i26 = i25;
                    if (i26 < sVaandroidx.compose.foundation.BorderStrokeize()) {
                        while (true) {
                            sVar.remove(iK);
                            if (iK == i26) {
                                break;
                                break;
                            }
                            iK--;
                        }
                    }
                } else {
                    z6.m.B0(sVar, cVar5);
                }
                map.clear();
            }
            d0Var.q(false);
            if (!map.containsKey(m1Var.getValue())) {
                listIterator = sVar.listIterator();
                i20 = 0;
                while (true) {
                    a0Var = (a0) listIterator;
                    if (!a0Var.hasNext()) {
                        i20 = -1;
                        break;
                    } else {
                        if (recovered.v4.DiDalamnyaXLong.c(cVar2.invoke(a0Var.next()), cVar2.invoke(m1Var.getValue()))) {
                            break;
                            break;
                        }
                        i20++;
                    }
                }
                if (i20 == -1) {
                    sVar.add(m1Var.getValue());
                } else {
                    sVaandroidx.compose.foundation.BorderStrokeet(i20, m1Var.getValue());
                }
                map.clear();
                size2 = sVaandroidx.compose.foundation.BorderStrokeize();
                i21 = 0;
                while (i21 < size2) {
                    Object obj17 = sVar.get(i21);
                    Map map8 = map;
                    map8.put(obj17, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var, -1426421288, new p.s(c1Var, i16, zVarZ, obj17, fVar)));
                    i21++;
                    sVar = sVar;
                    map = map8;
                    cVar2 = cVar2;
                }
            }
            map2 = map;
            sVar2 = sVar;
            cVar3 = cVar2;
            d0Var.U(733328855);
            vVarB = recovered.u.BoxKt.b(androidx.compose.ui.Alignment_Companion.f6621s, false, d0Var);
            d0Var.U(-1323940314);
            bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
            iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
            h2Var = (h2) d0Var.k(f1.f984p);
            recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
            kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
            bVarG = androidx.compose.ui.layout.a.g(oVar3);
            i18 = ((((((i16 >> 3) & 14) << 3) & 112) << 9) & 7168) | 6;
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
            y1.l((i18 >> 3) & 112, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
            d0Var.U(-2137368960);
            if (((i18 >> 9) & 10) == 2) {
                d0Var.U(-1621447954);
                size = sVar2.size();
                i19 = 0;
                while (i19 < size) {
                    l0.s sVar12 = sVar2;
                    Object obj18 = sVar12.get(i19);
                    d0Var.Q(-450541366, 0, cVar3.invoke(obj18), null);
                    eVar2 = (kotlin.jvm.functions.Function2) map2.get(obj18);
                    if (eVar2 != null) {
                        eVar2.invoke(d0Var, 0);
                    }
                    d0Var.q(false);
                    i19++;
                    sVar2 = sVar12;
                }
                z = false;
                d0Var.q(false);
                z8 = true;
            } else {
                d0Var.U(-1621447954);
                size = sVar2.size();
                i19 = 0;
                while (i19 < size) {
                    l0.s sVar13 = sVar2;
                    Object obj19 = sVar13.get(i19);
                    d0Var.Q(-450541366, 0, cVar3.invoke(obj19), null);
                    eVar2 = (kotlin.jvm.functions.Function2) map2.get(obj19);
                    if (eVar2 != null) {
                        eVar2.invoke(d0Var, 0);
                    }
                    d0Var.q(false);
                    i19++;
                    sVar2 = sVar13;
                }
                z = false;
                d0Var.q(false);
                z8 = true;
            }
            recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, z, z, z8, z);
            d0Var.q(z);
            cVar4 = cVar3;
            oVar2 = oVar3;
            zVar2 = zVarZ;
        } else {
            if (i29 != 0) {
                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
            } else {
                oVar3 = oVar2;
            }
            i17 = 0;
            if (i12 != 0) {
                zVarZ = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(0, null, 7);
            } else {
                zVarZ = zVar;
            }
            if (i13 != 0) {
                cVar2 = p.o.f6958s;
            }
            d0Var.U(-492369756);
            objA = d0Var.A();
            eVar = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
            obj = objA;
            if (objA == eVar) {
                l0.s sVarY7 = e0.y();
                sVarY7.add(c1Var.b());
                d0Var.e0(sVarY7);
                obj = sVarY7;
            }
            d0Var.q(false);
            sVar = (l0.s) obj;
            d0Var.U(-492369756);
            objA2 = d0Var.A();
            if (objA2 == eVar) {
                objA2 = new LinkedHashMap();
                d0Var.e0(objA2);
            }
            d0Var.q(false);
            map = (Map) objA2;
            d0Var.U(-1621449213);
            objB = c1Var.b();
            m1Var = c1Var.f7139c;
            if (recovered.v4.DiDalamnyaXLong.c(objB, m1Var.getValue())) {
                d0Var.U(1157296644);
                zE = d0Var.e(c1Var);
                objA3 = d0Var.A();
                if (zE) {
                    objA3 = new p.p(c1Var, i17);
                    d0Var.e0(objA3);
                } else {
                    objA3 = new p.p(c1Var, i17);
                    d0Var.e0(objA3);
                }
                d0Var.q(false);
                cVar5 = (kotlin.jvm.functions.Function1) objA3;
                recovered.v4.DiDalamnyaXLong.m(cVar5, "predicate");
                if (sVar instanceof RandomAccess) {
                    i22 = new o7.e(0, recovered.v4.DiDalamnyaXLong.K(sVar), 1).f6870t;
                    if (i22 >= 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (z9) {
                        i23 = 0;
                    } else {
                        i23 = i22;
                    }
                    i24 = i23;
                    i25 = 0;
                    while (z9) {
                        if (i24 != i22) {
                            i27 = i24 + 1;
                        } else {
                            if (!z9) {
                                throw new NoSuchElementException();
                            }
                            i27 = i24;
                            z9 = false;
                        }
                        obj2 = sVar.get(i24);
                        int i36 = i22;
                        boolean z16 = z9;
                        if (!((Boolean) cVar5.invoke(obj2)).booleanValue()) {
                            i28 = i25;
                            if (i28 != i24) {
                                sVaandroidx.compose.foundation.BorderStrokeet(i28, obj2);
                            }
                            i25 = i28 + 1;
                        }
                        i22 = i36;
                        i24 = i27;
                        z9 = z16;
                    }
                    i26 = i25;
                    if (i26 < sVaandroidx.compose.foundation.BorderStrokeize()) {
                        while (true) {
                            sVar.remove(iK);
                            if (iK == i26) {
                                break;
                                break;
                            }
                            iK--;
                        }
                    }
                } else {
                    z6.m.B0(sVar, cVar5);
                }
                map.clear();
            }
            d0Var.q(false);
            if (!map.containsKey(m1Var.getValue())) {
                listIterator = sVar.listIterator();
                i20 = 0;
                while (true) {
                    a0Var = (a0) listIterator;
                    if (!a0Var.hasNext()) {
                        i20 = -1;
                        break;
                    } else {
                        if (recovered.v4.DiDalamnyaXLong.c(cVar2.invoke(a0Var.next()), cVar2.invoke(m1Var.getValue()))) {
                            break;
                            break;
                        }
                        i20++;
                    }
                }
                if (i20 == -1) {
                    sVar.add(m1Var.getValue());
                } else {
                    sVaandroidx.compose.foundation.BorderStrokeet(i20, m1Var.getValue());
                }
                map.clear();
                size2 = sVaandroidx.compose.foundation.BorderStrokeize();
                i21 = 0;
                while (i21 < size2) {
                    Object obj110 = sVar.get(i21);
                    Map map9 = map;
                    map9.put(obj110, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var, -1426421288, new p.s(c1Var, i16, zVarZ, obj110, fVar)));
                    i21++;
                    sVar = sVar;
                    map = map9;
                    cVar2 = cVar2;
                }
            }
            map2 = map;
            sVar2 = sVar;
            cVar3 = cVar2;
            d0Var.U(733328855);
            vVarB = recovered.u.BoxKt.b(androidx.compose.ui.Alignment_Companion.f6621s, false, d0Var);
            d0Var.U(-1323940314);
            bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
            iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
            h2Var = (h2) d0Var.k(f1.f984p);
            recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
            kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
            bVarG = androidx.compose.ui.layout.a.g(oVar3);
            i18 = ((((((i16 >> 3) & 14) << 3) & 112) << 9) & 7168) | 6;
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
            y1.l((i18 >> 3) & 112, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
            d0Var.U(-2137368960);
            if (((i18 >> 9) & 10) == 2) {
                d0Var.U(-1621447954);
                size = sVar2.size();
                i19 = 0;
                while (i19 < size) {
                    l0.s sVar14 = sVar2;
                    Object obj111 = sVar14.get(i19);
                    d0Var.Q(-450541366, 0, cVar3.invoke(obj111), null);
                    eVar2 = (kotlin.jvm.functions.Function2) map2.get(obj111);
                    if (eVar2 != null) {
                        eVar2.invoke(d0Var, 0);
                    }
                    d0Var.q(false);
                    i19++;
                    sVar2 = sVar14;
                }
                z = false;
                d0Var.q(false);
                z8 = true;
            } else {
                d0Var.U(-1621447954);
                size = sVar2.size();
                i19 = 0;
                while (i19 < size) {
                    l0.s sVar15 = sVar2;
                    Object obj112 = sVar15.get(i19);
                    d0Var.Q(-450541366, 0, cVar3.invoke(obj112), null);
                    eVar2 = (kotlin.jvm.functions.Function2) map2.get(obj112);
                    if (eVar2 != null) {
                        eVar2.invoke(d0Var, 0);
                    }
                    d0Var.q(false);
                    i19++;
                    sVar2 = sVar15;
                }
                z = false;
                d0Var.q(false);
                z8 = true;
            }
            recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, z, z, z8, z);
            d0Var.q(z);
            cVar4 = cVar3;
            oVar2 = oVar3;
            zVar2 = zVarZ;
        }
        u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new p.n(c1Var, oVar2, zVar2, cVar4, fVar, i9, i10, 1);
    }

    public static final void d(androidx.compose.ui.Modifier oVar, androidx.compose.runtime.Composer mVar) {
        recovered.v4.DiDalamnyaXLong.m(oVar, "modifier");
        androidx.compose.runtime.ComposerImpl d0Var = (androidx.compose.runtime.ComposerImpl) mVar;
        d0Var.U(-72882467);
        m0 m0Var = m0.f8908a;
        d0Var.U(-1323940314);
        androidx.compose.ui.unit.Density bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
        androidx.compose.ui.unit.LayoutDirection iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
        h2 h2Var = (h2) d0Var.k(f1.f984p);
        recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
        recovered.g1.FactoryLayoutNodeMerged kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
        androidx.compose.runtime.internal.ComposableLambdaImpl bVarG = androidx.compose.ui.layout.a.g(oVar);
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
        e0.G(d0Var, m0Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
        e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
        e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
        y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
        recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:119:0x01f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:55:0x01e1 A[LOOP:0: B:51:0x01c6->B:55:0x01e1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:100:0x02ae -> B:101:0x02b3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:117:0x0315 -> B:105:0x02bc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x0225 -> B:46:0x0194). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public static final java.io.Serializable e(b1.c0 r19, androidx.compose.runtime.State r20, androidx.compose.runtime.State r21, c1.c r22, s.r0 r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instruction units count: 820
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.e(b1.c0, androidx.compose.runtime.State, androidx.compose.runtime.State, c1.c, s.r0, kotlin.coroutines.Continuation):java.io.Serializable");
    }

    public static final Object f(c0 c0Var, recovered.b1.PointerInputChange qVar, long j5, c1.c cVar, u7.g gVar, boolean z, r0 r0Var, h0 h0Var) {
        float fSignum = Math.signum(r0.c.c(qVar.f2216c));
        long j9 = qVar.f2216c;
        gVar.k(new s.o(r0.c.e(j9, recovered.s7.KBCoroutinesJobChannel.f(r0.c.c(j5) * fSignum, r0.c.d(j5) * Math.signum(r0.c.d(j9))))));
        if (z) {
            j5 = r0.c.g(-1.0f, j5);
        }
        gVar.k(new s.n(j5));
        return t(c0Var, r0Var, qVar.f2214a, new s.d0(cVar, gVar, z), h0Var);
    }

    public static final void g(int i9, List list) {
        int size = list.size();
        if (i9 < 0 || i9 >= size) {
            throw new IndexOutOfBoundsException("Index " + i9 + " is out of bounds. The list has " + size + " elements.");
        }
    }

    public static final void ComposeAnimationBackgroundCollections(int i9, int i10, List list) {
        int size = list.size();
        if (i9 > i10) {
            throw new IllegalArgumentException("Indices are out of order. fromIndex (" + i9 + ") is greater than toIndex (" + i10 + ").");
        }
        if (i9 < 0) {
            throw new IndexOutOfBoundsException(recovered.a2.StringBuilderConstraintLayoutCompose.l("fromIndex (", i9, ") is less than 0."));
        }
        if (i10 <= size) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i10 + ") is more than than the list size (" + size + ')');
    }

    public static final Object[] i(Object[] objArr, int i9, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        z6.k.F(objArr, objArr2, 0, i9, 6);
        z6.k.D(i9 + 2, i9, objArr.length, objArr, objArr2);
        objArr2[i9] = obj;
        objArr2[i9 + 1] = obj2;
        return objArr2;
    }

    public static final Object[] j(int i9, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        z6.k.F(objArr, objArr2, 0, i9, 6);
        z6.k.D(i9, i9 + 2, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public static final Object[] k(int i9, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 1];
        z6.k.F(objArr, objArr2, 0, i9, 6);
        z6.k.D(i9, i9 + 1, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public static final androidx.compose.ui.Modifier l(androidx.compose.ui.Modifier oVar, long j5, d0 d0Var) {
        recovered.v4.DiDalamnyaXLong.m(oVar, "$this$background");
        recovered.v4.DiDalamnyaXLong.m(d0Var, "shape");
        return oVar.c(new r.j(new recovered.s0.AndroidxComposeUiGraphics(j5), d0Var));
    }

    public static final androidx.compose.ui.Modifier m(androidx.compose.ui.Modifier oVar, kotlin.jvm.functions.Function1 cVar, kotlin.jvm.functions.Function3 fVar) {
        recovered.v4.DiDalamnyaXLong.m(oVar, "<this>");
        recovered.v4.DiDalamnyaXLong.m(cVar, "inspectorInfo");
        return oVar.c(new n0.j(cVar, fVar));
    }

    public static Drawable n(Context context, int i9) {
        return u2.d().f(context, i9);
    }

    public static final int o(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    public static final int p(int i9, int i10) {
        return (i9 >> i10) & 31;
    }

    public static final boolean q(r0.e eVar) {
        recovered.v4.DiDalamnyaXLong.m(eVar, "<this>");
        long j5 = eVar.f7797e;
        if (r0.a.b(j5) == r0.a.c(j5)) {
            float fB = r0.a.b(j5);
            long j9 = eVar.f7798f;
            if (fB == r0.a.b(j9) && r0.a.b(j5) == r0.a.c(j9)) {
                float fB2 = r0.a.b(j5);
                long j10 = eVar.f7799g;
                if (fB2 == r0.a.b(j10) && r0.a.b(j5) == r0.a.c(j10)) {
                    float fB3 = r0.a.b(j5);
                    long j11 = eVar.f7800h;
                    if (fB3 == r0.a.b(j11) && r0.a.b(j5) == r0.a.c(j11)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final androidx.compose.ui.Modifier r(androidx.compose.runtime.Composer mVar, androidx.compose.ui.Modifier oVar) {
        recovered.v4.DiDalamnyaXLong.m(mVar, "<this>");
        recovered.v4.DiDalamnyaXLong.m(oVar, "modifier");
        if (oVar.n(n0.k.f6637s)) {
            return oVar;
        }
        androidx.compose.runtime.ComposerImpl d0Var = (androidx.compose.runtime.ComposerImpl) mVar;
        d0Var.U(1219399079);
        androidx.compose.ui.Modifier oVar2 = (androidx.compose.ui.Modifier) oVar.h(recovered.n0.AndroidxComposeUiModifier.f6638s, new s.t(5, mVar));
        d0Var.q(false);
        return oVar2;
    }

    public static void s(View view, EditorInfo editorInfo, InputConnection inputConnection) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009c  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b2 A[LOOP:0: B:30:0x009a->B:34:0x00b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x00be A[EDGE_INSN: B:75:0x00be->B:36:0x00be BREAK  A[LOOP:0: B:30:0x009a->B:34:0x00b2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x008b -> B:29:0x0091). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public static final java.lang.Object t(b1.c0 r18, s.r0 r19, long r20, s.d0 r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections.t(b1.c0, s.r0, long, s.d0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final v.a u(androidx.compose.runtime.Composer mVar) {
        androidx.compose.runtime.ComposerImpl d0Var = (androidx.compose.runtime.ComposerImpl) mVar;
        d0Var.U(-1031410916);
        View view = (View) d0Var.k(o0.f1059f);
        d0Var.U(1157296644);
        boolean zE = d0Var.e(view);
        Object objA = d0Var.A();
        if (zE || objA == recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s) {
            objA = new v.a(view);
            d0Var.e0(objA);
        }
        d0Var.q(false);
        v.a aVar = (v.a) objA;
        d0Var.q(false);
        return aVar;
    }

    public static final Object[] v(Collection collection) {
        recovered.v4.DiDalamnyaXLong.m(collection, "collection");
        int size = collection.size();
        Object[] objArr = f5708a;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArrCopyOf = new Object[size];
        int i9 = 0;
        while (true) {
            int i10 = i9 + 1;
            objArrCopyOf[i9] = it.next();
            if (i10 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i11 = ((i10 * 3) + 1) >>> 1;
                if (i11 <= i10) {
                    i11 = 2147483645;
                    if (i10 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i11);
                recovered.v4.DiDalamnyaXLong.l(objArrCopyOf, "copyOf(result, newSize)");
            } else if (!it.hasNext()) {
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i10);
                recovered.v4.DiDalamnyaXLong.l(objArrCopyOf2, "copyOf(result, size)");
                return objArrCopyOf2;
            }
            i9 = i10;
        }
    }

    public static final Object[] w(Collection collection, Object[] objArr) {
        Object[] objArrCopyOf;
        recovered.v4.DiDalamnyaXLong.m(collection, "collection");
        objArr.getClass();
        int size = collection.size();
        int i9 = 0;
        if (size == 0) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        if (size <= objArr.length) {
            objArrCopyOf = objArr;
        } else {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
            recovered.v4.DiDalamnyaXLong.k(objNewInstance, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf = (Object[]) objNewInstance;
        }
        while (true) {
            int i10 = i9 + 1;
            objArrCopyOf[i9] = it.next();
            if (i10 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i11 = ((i10 * 3) + 1) >>> 1;
                if (i11 <= i10) {
                    i11 = 2147483645;
                    if (i10 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i11);
                recovered.v4.DiDalamnyaXLong.l(objArrCopyOf, "copyOf(result, newSize)");
            } else if (!it.hasNext()) {
                if (objArrCopyOf == objArr) {
                    objArr[i10] = null;
                    return objArr;
                }
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i10);
                recovered.v4.DiDalamnyaXLong.l(objArrCopyOf2, "copyOf(result, size)");
                return objArrCopyOf2;
            }
            i9 = i10;
        }
    }
}
