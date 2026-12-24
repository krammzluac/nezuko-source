// [reconstructed] Original obfuscated name: androidx.compose.material3.c0
// [reconstructed] Recovered name: recovered.androidx.compose.material3.TextKtKBInlined (confidence: Tinggi (bucket))
// [reconstructed] Evidence: `c0.b(String, modifier, color, fontSize, ..., composer, ...)` = Text; string `value/content/text`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.androidx.compose.material3;

import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.StructuralEqualityPolicy;
import c0.x0;

/* JADX INFO: loaded from: classes.dex */
public abstract class TextKtKBInlined {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x0 f750a = new x0(v2.f2645a, d.f756y);

    public static final void a(k1.z zVar, kotlin.jvm.functions.Function2 eVar, androidx.compose.runtime.Composer mVar, int i9) {
        int i10;
        recovered.v4.DiDalamnyaXLong.m(zVar, "value");
        recovered.v4.DiDalamnyaXLong.m(eVar, "content");
        androidx.compose.runtime.ComposerImpl d0Var = (androidx.compose.runtime.ComposerImpl) mVar;
        d0Var.V(-460300127);
        if ((i9 & 14) == 0) {
            i10 = (d0Var.e(zVar) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        if ((i9 & 112) == 0) {
            i10 |= d0Var.g(eVar) ? 32 : 16;
        }
        if ((i10 & 91) == 18 && d0Var.x()) {
            d0Var.P();
        } else {
            x0 x0Var = f750a;
            recovered.c0.AndroidxComposeRuntimeCompositionLocalKt.a(new t1[]{x0Var.b(((k1.z) d0Var.k(x0Var)).b(zVar))}, eVar, d0Var, (i10 & 112) | 8);
        }
        u1 u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new u.p(i9, 3, zVar, eVar);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0144  */
    /* JADX WARN: Code duplicated, block: B:102:0x0147  */
    /* JADX WARN: Code duplicated, block: B:106:0x014f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0154  */
    /* JADX WARN: Code duplicated, block: B:109:0x015a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0160  */
    /* JADX WARN: Code duplicated, block: B:112:0x0163  */
    /* JADX WARN: Code duplicated, block: B:114:0x0168  */
    /* JADX WARN: Code duplicated, block: B:117:0x016e  */
    /* JADX WARN: Code duplicated, block: B:119:0x0175  */
    /* JADX WARN: Code duplicated, block: B:121:0x017b  */
    /* JADX WARN: Code duplicated, block: B:123:0x0181  */
    /* JADX WARN: Code duplicated, block: B:124:0x0184  */
    /* JADX WARN: Code duplicated, block: B:128:0x018d  */
    /* JADX WARN: Code duplicated, block: B:130:0x0192  */
    /* JADX WARN: Code duplicated, block: B:132:0x0196  */
    /* JADX WARN: Code duplicated, block: B:134:0x019e  */
    /* JADX WARN: Code duplicated, block: B:135:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:139:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:141:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:146:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:150:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:152:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:154:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:157:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:161:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:162:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:164:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:167:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:171:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:173:0x0204  */
    /* JADX WARN: Code duplicated, block: B:176:0x020d  */
    /* JADX WARN: Code duplicated, block: B:178:0x0212  */
    /* JADX WARN: Code duplicated, block: B:181:0x021e  */
    /* JADX WARN: Code duplicated, block: B:187:0x0253  */
    /* JADX WARN: Code duplicated, block: B:189:0x025a  */
    /* JADX WARN: Code duplicated, block: B:196:0x028a A[PHI: r1 r3 r5 r6 r7 r8 r9 r10 r11 r12 r15 r17 r19 r20 r21 r24
      0x028a: PHI (r1v10 v1.l) = (r1v3 v1.l), (r1v12 v1.l) binds: [B:245:0x02f8, B:195:0x026c] A[DONT_GENERATE, DONT_INLINE]
      0x028a: PHI (r3v10 long) = (r3v6 long), (r3v11 long) binds: [B:245:0x02f8, B:195:0x026c] A[DONT_GENERATE, DONT_INLINE]
      0x028a: PHI (r5v6 androidx.compose.ui.Modifier) = (r5v2 androidx.compose.ui.Modifier), (r5v7 androidx.compose.ui.Modifier) binds: [B:245:0x02f8, B:195:0x026c] A[DONT_GENERATE, DONT_INLINE]
      0x028a: PHI (r6v9 boolean) = (r6v6 boolean), (r6v10 boolean) binds: [B:245:0x02f8, B:195:0x026c] A[DONT_GENERATE, DONT_INLINE]
      0x028a: PHI (r7v16 int) = (r7v11 int), (r7v18 int) binds: [B:245:0x02f8, B:195:0x026c] A[DONT_GENERATE, DONT_INLINE]
      0x028a: PHI (r8v9 int) = (r8v5 int), (r8v10 int) binds: [B:245:0x02f8, B:195:0x026c] A[DONT_GENERATE, DONT_INLINE]
      0x028a: PHI (r9v10 androidx.compose.ui.text.style.TextAlign) = (r9v6 androidx.compose.ui.text.style.TextAlign), (r9v11 androidx.compose.ui.text.style.TextAlign) binds: [B:245:0x02f8, B:195:0x026c] A[DONT_GENERATE, DONT_INLINE]
      0x028a: PHI (r10v9 int) = (r10v5 int), (r10v10 int) binds: [B:245:0x02f8, B:195:0x026c] A[DONT_GENERATE, DONT_INLINE]
      0x028a: PHI (r11v13 p1.j) = (r11v10 p1.j), (r11v15 p1.j) binds: [B:245:0x02f8, B:195:0x026c] A[DONT_GENERATE, DONT_INLINE]
      0x028a: PHI (r12v7 int) = (r12v3 int), (r12v8 int) binds: [B:245:0x02f8, B:195:0x026c] A[DONT_GENERATE, DONT_INLINE]
      0x028a: PHI (r15v6 long) = (r15v3 long), (r15v7 long) binds: [B:245:0x02f8, B:195:0x026c] A[DONT_GENERATE, DONT_INLINE]
      0x028a: PHI (r17v11 kotlin.jvm.functions.Function1) = (r17v7 kotlin.jvm.functions.Function1), (r17v12 kotlin.jvm.functions.Function1) binds: [B:245:0x02f8, B:195:0x026c] A[DONT_GENERATE, DONT_INLINE]
      0x028a: PHI (r19v11 androidx.compose.ui.text.font.FontWeight) = (r19v7 androidx.compose.ui.text.font.FontWeight), (r19v12 androidx.compose.ui.text.font.FontWeight) binds: [B:245:0x02f8, B:195:0x026c] A[DONT_GENERATE, DONT_INLINE]
      0x028a: PHI (r20v10 p1.e) = (r20v6 p1.e), (r20v11 p1.e) binds: [B:245:0x02f8, B:195:0x026c] A[DONT_GENERATE, DONT_INLINE]
      0x028a: PHI (r21v8 long) = (r21v4 long), (r21v9 long) binds: [B:245:0x02f8, B:195:0x026c] A[DONT_GENERATE, DONT_INLINE]
      0x028a: PHI (r24v8 long) = (r24v5 long), (r24v9 long) binds: [B:245:0x02f8, B:195:0x026c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:197:0x0290 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:198:0x0292  */
    /* JADX WARN: Code duplicated, block: B:199:0x0295  */
    /* JADX WARN: Code duplicated, block: B:201:0x0299  */
    /* JADX WARN: Code duplicated, block: B:202:0x029c  */
    /* JADX WARN: Code duplicated, block: B:204:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:205:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:208:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:209:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:211:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:212:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:214:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:215:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:217:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:218:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:220:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:221:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:224:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:226:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:227:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:230:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:231:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:233:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:234:0x02de  */
    /* JADX WARN: Code duplicated, block: B:236:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:237:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:240:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:242:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:243:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:246:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:249:0x031b  */
    /* JADX WARN: Code duplicated, block: B:250:0x031e  */
    /* JADX WARN: Code duplicated, block: B:253:0x032b  */
    /* JADX WARN: Code duplicated, block: B:258:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:260:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0072  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:41:0x007e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0081  */
    /* JADX WARN: Code duplicated, block: B:46:0x0090  */
    /* JADX WARN: Code duplicated, block: B:47:0x0095  */
    /* JADX WARN: Code duplicated, block: B:49:0x009b  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00df  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:81:0x0105  */
    /* JADX WARN: Code duplicated, block: B:82:0x0108  */
    /* JADX WARN: Code duplicated, block: B:86:0x0110  */
    /* JADX WARN: Code duplicated, block: B:87:0x0117  */
    /* JADX WARN: Code duplicated, block: B:89:0x011f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0125  */
    /* JADX WARN: Code duplicated, block: B:92:0x0128  */
    /* JADX WARN: Code duplicated, block: B:96:0x012f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0136  */
    /* JADX WARN: Code duplicated, block: B:99:0x013e  */
    public static final void b(String str, androidx.compose.ui.Modifier oVar, long j5, long j9, p1.j jVar, androidx.compose.ui.text.font.FontWeight lVar, p1.e eVar, long j10, v1.l lVar2, androidx.compose.ui.text.style.TextAlign kVar, long j11, int i9, boolean z, int i10, int i11, kotlin.jvm.functions.Function1 cVar, k1.z zVar, androidx.compose.runtime.Composer mVar, int i12, int i13, int i14) {
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        androidx.compose.ui.Modifier oVar2;
        long j12;
        long j13;
        p1.j jVar2;
        androidx.compose.ui.text.font.FontWeight lVar3;
        p1.e eVar2;
        long j14;
        v1.l lVar4;
        androidx.compose.ui.text.style.TextAlign kVar2;
        long j15;
        int i43;
        boolean z8;
        int i44;
        int i45;
        kotlin.jvm.functions.Function1 cVar2;
        v1.l lVar5;
        int i46;
        k1.z zVar2;
        long j16;
        long jA;
        androidx.compose.ui.Modifier oVar3;
        androidx.compose.ui.text.style.TextAlign kVar3;
        int i47;
        p1.e eVar3;
        kotlin.jvm.functions.Function1 cVar3;
        boolean z9;
        long j17;
        long j18;
        int i48;
        androidx.compose.ui.text.font.FontWeight lVar6;
        long j19;
        k1.z zVar3;
        p1.j jVar3;
        int i49;
        long j20;
        v1.l lVar7;
        u1 u1VarS;
        int i50;
        recovered.v4.DiDalamnyaXLong.m(str, "text");
        androidx.compose.runtime.ComposerImpl d0Var = (androidx.compose.runtime.ComposerImpl) mVar;
        d0Var.V(-2055108902);
        if ((i14 & 1) != 0) {
            i15 = i12 | 6;
        } else if ((i12 & 14) == 0) {
            i15 = (d0Var.e(str) ? 4 : 2) | i12;
        } else {
            i15 = i12;
        }
        int i51 = i14 & 2;
        if (i51 == 0) {
            if ((i12 & 112) == 0) {
                i15 |= d0Var.e(oVar) ? 32 : 16;
            }
            i16 = i14 & 4;
            if (i16 != 0) {
                i15 |= 384;
            } else if ((i12 & 896) == 0) {
                if (d0Var.d(j5)) {
                    i17 = 256;
                } else {
                    i17 = 128;
                }
                i15 |= i17;
            }
            i18 = i14 & 8;
            if (i18 != 0) {
                i15 |= 3072;
            } else if ((i12 & 7168) == 0) {
                if (d0Var.d(j9)) {
                    i19 = 2048;
                } else {
                    i19 = 1024;
                }
                i15 |= i19;
            }
            i20 = i14 & 16;
            if (i20 != 0) {
                i15 |= 24576;
            } else if ((i12 & 57344) == 0) {
                if (d0Var.e(jVar)) {
                    i21 = 16384;
                } else {
                    i21 = 8192;
                }
                i15 |= i21;
            }
            i22 = i14 & 32;
            if (i22 != 0) {
                i15 |= 196608;
            } else if ((i12 & 458752) == 0) {
                if (d0Var.e(lVar)) {
                    i23 = 131072;
                } else {
                    i23 = 65536;
                }
                i15 |= i23;
            }
            i24 = i14 & 64;
            if (i24 != 0) {
                i15 |= 1572864;
            } else if ((i12 & 3670016) == 0) {
                if (d0Var.e(eVar)) {
                    i25 = 1048576;
                } else {
                    i25 = 524288;
                }
                i15 |= i25;
            }
            i26 = i14 & 128;
            if (i26 != 0) {
                i15 |= 12582912;
            } else if ((i12 & 29360128) == 0) {
                if (d0Var.d(j10)) {
                    i27 = 8388608;
                } else {
                    i27 = 4194304;
                }
                i15 |= i27;
            }
            i28 = i14 & 256;
            if (i28 != 0) {
                i15 |= 100663296;
            } else if ((i12 & 234881024) == 0) {
                if (d0Var.e(lVar2)) {
                    i29 = 67108864;
                } else {
                    i29 = 33554432;
                }
                i15 |= i29;
            }
            i30 = i14 & 512;
            if (i30 != 0) {
                i15 |= 805306368;
            } else if ((i12 & 1879048192) == 0) {
                if (d0Var.e(kVar)) {
                    i31 = 536870912;
                } else {
                    i31 = 268435456;
                }
                i15 |= i31;
            }
            i32 = i14 & 1024;
            if (i32 != 0) {
                i33 = i13 | 6;
            } else if ((i13 & 14) == 0) {
                if (d0Var.d(j11)) {
                    i34 = 4;
                } else {
                    i34 = 2;
                }
                i33 = i13 | i34;
            } else {
                i33 = i13;
            }
            i35 = i14 & 2048;
            if (i35 != 0) {
                i33 |= 48;
            } else if ((i13 & 112) == 0) {
                if (d0Var.c(i9)) {
                    i36 = 32;
                } else {
                    i36 = 16;
                }
                i33 |= i36;
            }
            i37 = i33;
            i38 = i14 & 4096;
            if (i38 != 0) {
                if ((i13 & 896) == 0) {
                    if (d0Var.f(z)) {
                        i39 = 256;
                    } else {
                        i39 = 128;
                    }
                    i37 |= i39;
                }
                i40 = i14 & 8192;
                if (i40 != 0) {
                    if ((i13 & 7168) == 0) {
                        i37 |= d0Var.c(i10) ? 2048 : 1024;
                    }
                    i41 = i14 & 16384;
                    if (i41 != 0) {
                        if ((i13 & 57344) == 0) {
                            i37 |= d0Var.c(i11) ? 16384 : 8192;
                        }
                        i42 = i14 & 32768;
                        if (i42 != 0) {
                            i37 |= 196608;
                        } else if ((i13 & 458752) == 0) {
                            i37 |= d0Var.g(cVar) ? 131072 : 65536;
                        }
                        if ((i13 & 3670016) != 0) {
                            if ((i14 & 65536) == 0 || !d0Var.e(zVar)) {
                                i50 = 524288;
                            } else {
                                i50 = 1048576;
                            }
                            i37 |= i50;
                        }
                        if ((i15 & 1533916891) != 306783378 && (2995931 & i37) == 599186 && d0Var.x()) {
                            d0Var.P();
                            oVar3 = oVar;
                            j19 = j5;
                            j17 = j9;
                            jVar3 = jVar;
                            lVar6 = lVar;
                            eVar3 = eVar;
                            j20 = j10;
                            lVar7 = lVar2;
                            kVar3 = kVar;
                            j18 = j11;
                            i48 = i9;
                            z9 = z;
                            i47 = i10;
                            i49 = i11;
                            cVar3 = cVar;
                            zVar3 = zVar;
                        } else {
                            d0Var.R();
                            if ((i12 & 1) != 0 || d0Var.w()) {
                                if (i51 != 0) {
                                    oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                                } else {
                                    oVar2 = oVar;
                                }
                                if (i16 != 0) {
                                    j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                                } else {
                                    j12 = j5;
                                }
                                if (i18 != 0) {
                                    j13 = w1.j.f9617c;
                                } else {
                                    j13 = j9;
                                }
                                if (i20 != 0) {
                                    jVar2 = null;
                                } else {
                                    jVar2 = jVar;
                                }
                                if (i22 != 0) {
                                    lVar3 = null;
                                } else {
                                    lVar3 = lVar;
                                }
                                if (i24 != 0) {
                                    eVar2 = null;
                                } else {
                                    eVar2 = eVar;
                                }
                                if (i26 != 0) {
                                    j14 = w1.j.f9617c;
                                } else {
                                    j14 = j10;
                                }
                                if (i28 != 0) {
                                    lVar4 = null;
                                } else {
                                    lVar4 = lVar2;
                                }
                                kVar2 = i30 == 0 ? kVar : null;
                                if (i32 != 0) {
                                    j15 = w1.j.f9617c;
                                } else {
                                    j15 = j11;
                                }
                                if (i35 != 0) {
                                    i43 = 1;
                                } else {
                                    i43 = i9;
                                }
                                if (i38 != 0) {
                                    z8 = true;
                                } else {
                                    z8 = z;
                                }
                                if (i40 != 0) {
                                    i44 = Integer.MAX_VALUE;
                                } else {
                                    i44 = i10;
                                }
                                i45 = i41 == 0 ? i11 : 1;
                                if (i42 != 0) {
                                    cVar2 = a0.f712s;
                                } else {
                                    cVar2 = cVar;
                                }
                                lVar5 = lVar4;
                                if ((i14 & 65536) != 0) {
                                    i46 = i37 & (-3670017);
                                    zVar2 = (k1.z) d0Var.k(f750a);
                                    lVar4 = lVar5;
                                }
                                d0Var.r();
                                d0Var.U(79582822);
                                j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                                if (j12 != j16) {
                                    jA = j12;
                                } else {
                                    jA = zVar2.f5893a.f5852a.a();
                                    if (jA == j16) {
                                        jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                                    }
                                }
                                d0Var.q(false);
                                int i52 = i46 << 9;
                                recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i52 & 57344) | (i52 & 458752) | (i52 & 3670016) | (i52 & 29360128), 0);
                                oVar3 = oVar2;
                                kVar3 = kVar2;
                                i47 = i44;
                                eVar3 = eVar2;
                                cVar3 = cVar2;
                                z9 = z8;
                                j17 = j13;
                                j18 = j15;
                                i48 = i43;
                                lVar6 = lVar3;
                                j19 = j12;
                                zVar3 = zVar2;
                                jVar3 = jVar2;
                                i49 = i45;
                                j20 = j14;
                                lVar7 = lVar4;
                            } else {
                                d0Var.P();
                                if ((i14 & 65536) != 0) {
                                    i37 &= -3670017;
                                }
                                oVar2 = oVar;
                                j12 = j5;
                                j13 = j9;
                                jVar2 = jVar;
                                lVar3 = lVar;
                                eVar2 = eVar;
                                j14 = j10;
                                lVar4 = lVar2;
                                kVar2 = kVar;
                                j15 = j11;
                                i43 = i9;
                                z8 = z;
                                i44 = i10;
                                i45 = i11;
                                cVar2 = cVar;
                            }
                            i46 = i37;
                            zVar2 = zVar;
                            d0Var.r();
                            d0Var.U(79582822);
                            j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                            if (j12 != j16) {
                                jA = j12;
                            } else {
                                jA = zVar2.f5893a.f5852a.a();
                                if (jA == j16) {
                                    jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                                }
                            }
                            d0Var.q(false);
                            int i53 = i46 << 9;
                            recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i53 & 57344) | (i53 & 458752) | (i53 & 3670016) | (i53 & 29360128), 0);
                            oVar3 = oVar2;
                            kVar3 = kVar2;
                            i47 = i44;
                            eVar3 = eVar2;
                            cVar3 = cVar2;
                            z9 = z8;
                            j17 = j13;
                            j18 = j15;
                            i48 = i43;
                            lVar6 = lVar3;
                            j19 = j12;
                            zVar3 = zVar2;
                            jVar3 = jVar2;
                            i49 = i45;
                            j20 = j14;
                            lVar7 = lVar4;
                        }
                        u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                        if (u1VarS == null) {
                            return;
                        }
                        u1VarS.f2632d = new b0(str, oVar3, j19, j17, jVar3, lVar6, eVar3, j20, lVar7, kVar3, j18, i48, z9, i47, i49, cVar3, zVar3, i12, i13, i14);
                    }
                    i37 |= 24576;
                    i42 = i14 & 32768;
                    if (i42 != 0) {
                        i37 |= 196608;
                    } else if ((i13 & 458752) == 0) {
                        i37 |= d0Var.g(cVar) ? 131072 : 65536;
                    }
                    if ((i13 & 3670016) != 0) {
                        if ((i14 & 65536) == 0) {
                            i50 = 524288;
                        } else {
                            i50 = 524288;
                        }
                        i37 |= i50;
                    }
                    if ((i15 & 1533916891) != 306783378) {
                        d0Var.R();
                        if ((i12 & 1) != 0) {
                            if (i51 != 0) {
                                oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar2 = oVar;
                            }
                            if (i16 != 0) {
                                j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                            } else {
                                j12 = j5;
                            }
                            if (i18 != 0) {
                                j13 = w1.j.f9617c;
                            } else {
                                j13 = j9;
                            }
                            if (i20 != 0) {
                                jVar2 = null;
                            } else {
                                jVar2 = jVar;
                            }
                            if (i22 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if (i24 != 0) {
                                eVar2 = null;
                            } else {
                                eVar2 = eVar;
                            }
                            if (i26 != 0) {
                                j14 = w1.j.f9617c;
                            } else {
                                j14 = j10;
                            }
                            if (i28 != 0) {
                                lVar4 = null;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i30 == 0) {
                            }
                            if (i32 != 0) {
                                j15 = w1.j.f9617c;
                            } else {
                                j15 = j11;
                            }
                            if (i35 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i9;
                            }
                            if (i38 != 0) {
                                z8 = true;
                            } else {
                                z8 = z;
                            }
                            if (i40 != 0) {
                                i44 = Integer.MAX_VALUE;
                            } else {
                                i44 = i10;
                            }
                            if (i41 == 0) {
                            }
                            if (i42 != 0) {
                                cVar2 = a0.f712s;
                            } else {
                                cVar2 = cVar;
                            }
                            lVar5 = lVar4;
                            if ((i14 & 65536) != 0) {
                                i46 = i37 & (-3670017);
                                zVar2 = (k1.z) d0Var.k(f750a);
                                lVar4 = lVar5;
                            } else {
                                i46 = i37;
                                zVar2 = zVar;
                            }
                        } else {
                            if (i51 != 0) {
                                oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar2 = oVar;
                            }
                            if (i16 != 0) {
                                j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                            } else {
                                j12 = j5;
                            }
                            if (i18 != 0) {
                                j13 = w1.j.f9617c;
                            } else {
                                j13 = j9;
                            }
                            if (i20 != 0) {
                                jVar2 = null;
                            } else {
                                jVar2 = jVar;
                            }
                            if (i22 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if (i24 != 0) {
                                eVar2 = null;
                            } else {
                                eVar2 = eVar;
                            }
                            if (i26 != 0) {
                                j14 = w1.j.f9617c;
                            } else {
                                j14 = j10;
                            }
                            if (i28 != 0) {
                                lVar4 = null;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i30 == 0) {
                            }
                            if (i32 != 0) {
                                j15 = w1.j.f9617c;
                            } else {
                                j15 = j11;
                            }
                            if (i35 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i9;
                            }
                            if (i38 != 0) {
                                z8 = true;
                            } else {
                                z8 = z;
                            }
                            if (i40 != 0) {
                                i44 = Integer.MAX_VALUE;
                            } else {
                                i44 = i10;
                            }
                            if (i41 == 0) {
                            }
                            if (i42 != 0) {
                                cVar2 = a0.f712s;
                            } else {
                                cVar2 = cVar;
                            }
                            lVar5 = lVar4;
                            if ((i14 & 65536) != 0) {
                                i46 = i37 & (-3670017);
                                zVar2 = (k1.z) d0Var.k(f750a);
                                lVar4 = lVar5;
                            } else {
                                i46 = i37;
                                zVar2 = zVar;
                            }
                        }
                        d0Var.r();
                        d0Var.U(79582822);
                        j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        if (j12 != j16) {
                            jA = j12;
                        } else {
                            jA = zVar2.f5893a.f5852a.a();
                            if (jA == j16) {
                                jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                            }
                        }
                        d0Var.q(false);
                        int i54 = i46 << 9;
                        recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i54 & 57344) | (i54 & 458752) | (i54 & 3670016) | (i54 & 29360128), 0);
                        oVar3 = oVar2;
                        kVar3 = kVar2;
                        i47 = i44;
                        eVar3 = eVar2;
                        cVar3 = cVar2;
                        z9 = z8;
                        j17 = j13;
                        j18 = j15;
                        i48 = i43;
                        lVar6 = lVar3;
                        j19 = j12;
                        zVar3 = zVar2;
                        jVar3 = jVar2;
                        i49 = i45;
                        j20 = j14;
                        lVar7 = lVar4;
                    } else {
                        d0Var.R();
                        if ((i12 & 1) != 0) {
                            if (i51 != 0) {
                                oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar2 = oVar;
                            }
                            if (i16 != 0) {
                                j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                            } else {
                                j12 = j5;
                            }
                            if (i18 != 0) {
                                j13 = w1.j.f9617c;
                            } else {
                                j13 = j9;
                            }
                            if (i20 != 0) {
                                jVar2 = null;
                            } else {
                                jVar2 = jVar;
                            }
                            if (i22 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if (i24 != 0) {
                                eVar2 = null;
                            } else {
                                eVar2 = eVar;
                            }
                            if (i26 != 0) {
                                j14 = w1.j.f9617c;
                            } else {
                                j14 = j10;
                            }
                            if (i28 != 0) {
                                lVar4 = null;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i30 == 0) {
                            }
                            if (i32 != 0) {
                                j15 = w1.j.f9617c;
                            } else {
                                j15 = j11;
                            }
                            if (i35 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i9;
                            }
                            if (i38 != 0) {
                                z8 = true;
                            } else {
                                z8 = z;
                            }
                            if (i40 != 0) {
                                i44 = Integer.MAX_VALUE;
                            } else {
                                i44 = i10;
                            }
                            if (i41 == 0) {
                            }
                            if (i42 != 0) {
                                cVar2 = a0.f712s;
                            } else {
                                cVar2 = cVar;
                            }
                            lVar5 = lVar4;
                            if ((i14 & 65536) != 0) {
                                i46 = i37 & (-3670017);
                                zVar2 = (k1.z) d0Var.k(f750a);
                                lVar4 = lVar5;
                            } else {
                                i46 = i37;
                                zVar2 = zVar;
                            }
                        } else {
                            if (i51 != 0) {
                                oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar2 = oVar;
                            }
                            if (i16 != 0) {
                                j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                            } else {
                                j12 = j5;
                            }
                            if (i18 != 0) {
                                j13 = w1.j.f9617c;
                            } else {
                                j13 = j9;
                            }
                            if (i20 != 0) {
                                jVar2 = null;
                            } else {
                                jVar2 = jVar;
                            }
                            if (i22 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if (i24 != 0) {
                                eVar2 = null;
                            } else {
                                eVar2 = eVar;
                            }
                            if (i26 != 0) {
                                j14 = w1.j.f9617c;
                            } else {
                                j14 = j10;
                            }
                            if (i28 != 0) {
                                lVar4 = null;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i30 == 0) {
                            }
                            if (i32 != 0) {
                                j15 = w1.j.f9617c;
                            } else {
                                j15 = j11;
                            }
                            if (i35 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i9;
                            }
                            if (i38 != 0) {
                                z8 = true;
                            } else {
                                z8 = z;
                            }
                            if (i40 != 0) {
                                i44 = Integer.MAX_VALUE;
                            } else {
                                i44 = i10;
                            }
                            if (i41 == 0) {
                            }
                            if (i42 != 0) {
                                cVar2 = a0.f712s;
                            } else {
                                cVar2 = cVar;
                            }
                            lVar5 = lVar4;
                            if ((i14 & 65536) != 0) {
                                i46 = i37 & (-3670017);
                                zVar2 = (k1.z) d0Var.k(f750a);
                                lVar4 = lVar5;
                            } else {
                                i46 = i37;
                                zVar2 = zVar;
                            }
                        }
                        d0Var.r();
                        d0Var.U(79582822);
                        j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        if (j12 != j16) {
                            jA = j12;
                        } else {
                            jA = zVar2.f5893a.f5852a.a();
                            if (jA == j16) {
                                jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                            }
                        }
                        d0Var.q(false);
                        int i55 = i46 << 9;
                        recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i55 & 57344) | (i55 & 458752) | (i55 & 3670016) | (i55 & 29360128), 0);
                        oVar3 = oVar2;
                        kVar3 = kVar2;
                        i47 = i44;
                        eVar3 = eVar2;
                        cVar3 = cVar2;
                        z9 = z8;
                        j17 = j13;
                        j18 = j15;
                        i48 = i43;
                        lVar6 = lVar3;
                        j19 = j12;
                        zVar3 = zVar2;
                        jVar3 = jVar2;
                        i49 = i45;
                        j20 = j14;
                        lVar7 = lVar4;
                    }
                    u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new b0(str, oVar3, j19, j17, jVar3, lVar6, eVar3, j20, lVar7, kVar3, j18, i48, z9, i47, i49, cVar3, zVar3, i12, i13, i14);
                }
                i37 |= 3072;
                i41 = i14 & 16384;
                if (i41 != 0) {
                    if ((i13 & 57344) == 0) {
                        i37 |= d0Var.c(i11) ? 16384 : 8192;
                    }
                    i42 = i14 & 32768;
                    if (i42 != 0) {
                        i37 |= 196608;
                    } else if ((i13 & 458752) == 0) {
                        i37 |= d0Var.g(cVar) ? 131072 : 65536;
                    }
                    if ((i13 & 3670016) != 0) {
                        if ((i14 & 65536) == 0) {
                            i50 = 524288;
                        } else {
                            i50 = 524288;
                        }
                        i37 |= i50;
                    }
                    if ((i15 & 1533916891) != 306783378) {
                        d0Var.R();
                        if ((i12 & 1) != 0) {
                            if (i51 != 0) {
                                oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar2 = oVar;
                            }
                            if (i16 != 0) {
                                j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                            } else {
                                j12 = j5;
                            }
                            if (i18 != 0) {
                                j13 = w1.j.f9617c;
                            } else {
                                j13 = j9;
                            }
                            if (i20 != 0) {
                                jVar2 = null;
                            } else {
                                jVar2 = jVar;
                            }
                            if (i22 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if (i24 != 0) {
                                eVar2 = null;
                            } else {
                                eVar2 = eVar;
                            }
                            if (i26 != 0) {
                                j14 = w1.j.f9617c;
                            } else {
                                j14 = j10;
                            }
                            if (i28 != 0) {
                                lVar4 = null;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i30 == 0) {
                            }
                            if (i32 != 0) {
                                j15 = w1.j.f9617c;
                            } else {
                                j15 = j11;
                            }
                            if (i35 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i9;
                            }
                            if (i38 != 0) {
                                z8 = true;
                            } else {
                                z8 = z;
                            }
                            if (i40 != 0) {
                                i44 = Integer.MAX_VALUE;
                            } else {
                                i44 = i10;
                            }
                            if (i41 == 0) {
                            }
                            if (i42 != 0) {
                                cVar2 = a0.f712s;
                            } else {
                                cVar2 = cVar;
                            }
                            lVar5 = lVar4;
                            if ((i14 & 65536) != 0) {
                                i46 = i37 & (-3670017);
                                zVar2 = (k1.z) d0Var.k(f750a);
                                lVar4 = lVar5;
                            } else {
                                i46 = i37;
                                zVar2 = zVar;
                            }
                        } else {
                            if (i51 != 0) {
                                oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar2 = oVar;
                            }
                            if (i16 != 0) {
                                j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                            } else {
                                j12 = j5;
                            }
                            if (i18 != 0) {
                                j13 = w1.j.f9617c;
                            } else {
                                j13 = j9;
                            }
                            if (i20 != 0) {
                                jVar2 = null;
                            } else {
                                jVar2 = jVar;
                            }
                            if (i22 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if (i24 != 0) {
                                eVar2 = null;
                            } else {
                                eVar2 = eVar;
                            }
                            if (i26 != 0) {
                                j14 = w1.j.f9617c;
                            } else {
                                j14 = j10;
                            }
                            if (i28 != 0) {
                                lVar4 = null;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i30 == 0) {
                            }
                            if (i32 != 0) {
                                j15 = w1.j.f9617c;
                            } else {
                                j15 = j11;
                            }
                            if (i35 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i9;
                            }
                            if (i38 != 0) {
                                z8 = true;
                            } else {
                                z8 = z;
                            }
                            if (i40 != 0) {
                                i44 = Integer.MAX_VALUE;
                            } else {
                                i44 = i10;
                            }
                            if (i41 == 0) {
                            }
                            if (i42 != 0) {
                                cVar2 = a0.f712s;
                            } else {
                                cVar2 = cVar;
                            }
                            lVar5 = lVar4;
                            if ((i14 & 65536) != 0) {
                                i46 = i37 & (-3670017);
                                zVar2 = (k1.z) d0Var.k(f750a);
                                lVar4 = lVar5;
                            } else {
                                i46 = i37;
                                zVar2 = zVar;
                            }
                        }
                        d0Var.r();
                        d0Var.U(79582822);
                        j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        if (j12 != j16) {
                            jA = j12;
                        } else {
                            jA = zVar2.f5893a.f5852a.a();
                            if (jA == j16) {
                                jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                            }
                        }
                        d0Var.q(false);
                        int i56 = i46 << 9;
                        recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i56 & 57344) | (i56 & 458752) | (i56 & 3670016) | (i56 & 29360128), 0);
                        oVar3 = oVar2;
                        kVar3 = kVar2;
                        i47 = i44;
                        eVar3 = eVar2;
                        cVar3 = cVar2;
                        z9 = z8;
                        j17 = j13;
                        j18 = j15;
                        i48 = i43;
                        lVar6 = lVar3;
                        j19 = j12;
                        zVar3 = zVar2;
                        jVar3 = jVar2;
                        i49 = i45;
                        j20 = j14;
                        lVar7 = lVar4;
                    } else {
                        d0Var.R();
                        if ((i12 & 1) != 0) {
                            if (i51 != 0) {
                                oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar2 = oVar;
                            }
                            if (i16 != 0) {
                                j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                            } else {
                                j12 = j5;
                            }
                            if (i18 != 0) {
                                j13 = w1.j.f9617c;
                            } else {
                                j13 = j9;
                            }
                            if (i20 != 0) {
                                jVar2 = null;
                            } else {
                                jVar2 = jVar;
                            }
                            if (i22 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if (i24 != 0) {
                                eVar2 = null;
                            } else {
                                eVar2 = eVar;
                            }
                            if (i26 != 0) {
                                j14 = w1.j.f9617c;
                            } else {
                                j14 = j10;
                            }
                            if (i28 != 0) {
                                lVar4 = null;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i30 == 0) {
                            }
                            if (i32 != 0) {
                                j15 = w1.j.f9617c;
                            } else {
                                j15 = j11;
                            }
                            if (i35 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i9;
                            }
                            if (i38 != 0) {
                                z8 = true;
                            } else {
                                z8 = z;
                            }
                            if (i40 != 0) {
                                i44 = Integer.MAX_VALUE;
                            } else {
                                i44 = i10;
                            }
                            if (i41 == 0) {
                            }
                            if (i42 != 0) {
                                cVar2 = a0.f712s;
                            } else {
                                cVar2 = cVar;
                            }
                            lVar5 = lVar4;
                            if ((i14 & 65536) != 0) {
                                i46 = i37 & (-3670017);
                                zVar2 = (k1.z) d0Var.k(f750a);
                                lVar4 = lVar5;
                            } else {
                                i46 = i37;
                                zVar2 = zVar;
                            }
                        } else {
                            if (i51 != 0) {
                                oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar2 = oVar;
                            }
                            if (i16 != 0) {
                                j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                            } else {
                                j12 = j5;
                            }
                            if (i18 != 0) {
                                j13 = w1.j.f9617c;
                            } else {
                                j13 = j9;
                            }
                            if (i20 != 0) {
                                jVar2 = null;
                            } else {
                                jVar2 = jVar;
                            }
                            if (i22 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if (i24 != 0) {
                                eVar2 = null;
                            } else {
                                eVar2 = eVar;
                            }
                            if (i26 != 0) {
                                j14 = w1.j.f9617c;
                            } else {
                                j14 = j10;
                            }
                            if (i28 != 0) {
                                lVar4 = null;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i30 == 0) {
                            }
                            if (i32 != 0) {
                                j15 = w1.j.f9617c;
                            } else {
                                j15 = j11;
                            }
                            if (i35 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i9;
                            }
                            if (i38 != 0) {
                                z8 = true;
                            } else {
                                z8 = z;
                            }
                            if (i40 != 0) {
                                i44 = Integer.MAX_VALUE;
                            } else {
                                i44 = i10;
                            }
                            if (i41 == 0) {
                            }
                            if (i42 != 0) {
                                cVar2 = a0.f712s;
                            } else {
                                cVar2 = cVar;
                            }
                            lVar5 = lVar4;
                            if ((i14 & 65536) != 0) {
                                i46 = i37 & (-3670017);
                                zVar2 = (k1.z) d0Var.k(f750a);
                                lVar4 = lVar5;
                            } else {
                                i46 = i37;
                                zVar2 = zVar;
                            }
                        }
                        d0Var.r();
                        d0Var.U(79582822);
                        j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        if (j12 != j16) {
                            jA = j12;
                        } else {
                            jA = zVar2.f5893a.f5852a.a();
                            if (jA == j16) {
                                jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                            }
                        }
                        d0Var.q(false);
                        int i57 = i46 << 9;
                        recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i57 & 57344) | (i57 & 458752) | (i57 & 3670016) | (i57 & 29360128), 0);
                        oVar3 = oVar2;
                        kVar3 = kVar2;
                        i47 = i44;
                        eVar3 = eVar2;
                        cVar3 = cVar2;
                        z9 = z8;
                        j17 = j13;
                        j18 = j15;
                        i48 = i43;
                        lVar6 = lVar3;
                        j19 = j12;
                        zVar3 = zVar2;
                        jVar3 = jVar2;
                        i49 = i45;
                        j20 = j14;
                        lVar7 = lVar4;
                    }
                    u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new b0(str, oVar3, j19, j17, jVar3, lVar6, eVar3, j20, lVar7, kVar3, j18, i48, z9, i47, i49, cVar3, zVar3, i12, i13, i14);
                }
                i37 |= 24576;
                i42 = i14 & 32768;
                if (i42 != 0) {
                    i37 |= 196608;
                } else if ((i13 & 458752) == 0) {
                    i37 |= d0Var.g(cVar) ? 131072 : 65536;
                }
                if ((i13 & 3670016) != 0) {
                    if ((i14 & 65536) == 0) {
                        i50 = 524288;
                    } else {
                        i50 = 524288;
                    }
                    i37 |= i50;
                }
                if ((i15 & 1533916891) != 306783378) {
                    d0Var.R();
                    if ((i12 & 1) != 0) {
                        if (i51 != 0) {
                            oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i16 != 0) {
                            j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        } else {
                            j12 = j5;
                        }
                        if (i18 != 0) {
                            j13 = w1.j.f9617c;
                        } else {
                            j13 = j9;
                        }
                        if (i20 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i22 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if (i24 != 0) {
                            eVar2 = null;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i26 != 0) {
                            j14 = w1.j.f9617c;
                        } else {
                            j14 = j10;
                        }
                        if (i28 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i30 == 0) {
                        }
                        if (i32 != 0) {
                            j15 = w1.j.f9617c;
                        } else {
                            j15 = j11;
                        }
                        if (i35 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i9;
                        }
                        if (i38 != 0) {
                            z8 = true;
                        } else {
                            z8 = z;
                        }
                        if (i40 != 0) {
                            i44 = Integer.MAX_VALUE;
                        } else {
                            i44 = i10;
                        }
                        if (i41 == 0) {
                        }
                        if (i42 != 0) {
                            cVar2 = a0.f712s;
                        } else {
                            cVar2 = cVar;
                        }
                        lVar5 = lVar4;
                        if ((i14 & 65536) != 0) {
                            i46 = i37 & (-3670017);
                            zVar2 = (k1.z) d0Var.k(f750a);
                            lVar4 = lVar5;
                        } else {
                            i46 = i37;
                            zVar2 = zVar;
                        }
                    } else {
                        if (i51 != 0) {
                            oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i16 != 0) {
                            j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        } else {
                            j12 = j5;
                        }
                        if (i18 != 0) {
                            j13 = w1.j.f9617c;
                        } else {
                            j13 = j9;
                        }
                        if (i20 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i22 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if (i24 != 0) {
                            eVar2 = null;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i26 != 0) {
                            j14 = w1.j.f9617c;
                        } else {
                            j14 = j10;
                        }
                        if (i28 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i30 == 0) {
                        }
                        if (i32 != 0) {
                            j15 = w1.j.f9617c;
                        } else {
                            j15 = j11;
                        }
                        if (i35 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i9;
                        }
                        if (i38 != 0) {
                            z8 = true;
                        } else {
                            z8 = z;
                        }
                        if (i40 != 0) {
                            i44 = Integer.MAX_VALUE;
                        } else {
                            i44 = i10;
                        }
                        if (i41 == 0) {
                        }
                        if (i42 != 0) {
                            cVar2 = a0.f712s;
                        } else {
                            cVar2 = cVar;
                        }
                        lVar5 = lVar4;
                        if ((i14 & 65536) != 0) {
                            i46 = i37 & (-3670017);
                            zVar2 = (k1.z) d0Var.k(f750a);
                            lVar4 = lVar5;
                        } else {
                            i46 = i37;
                            zVar2 = zVar;
                        }
                    }
                    d0Var.r();
                    d0Var.U(79582822);
                    j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    if (j12 != j16) {
                        jA = j12;
                    } else {
                        jA = zVar2.f5893a.f5852a.a();
                        if (jA == j16) {
                            jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                        }
                    }
                    d0Var.q(false);
                    int i58 = i46 << 9;
                    recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i58 & 57344) | (i58 & 458752) | (i58 & 3670016) | (i58 & 29360128), 0);
                    oVar3 = oVar2;
                    kVar3 = kVar2;
                    i47 = i44;
                    eVar3 = eVar2;
                    cVar3 = cVar2;
                    z9 = z8;
                    j17 = j13;
                    j18 = j15;
                    i48 = i43;
                    lVar6 = lVar3;
                    j19 = j12;
                    zVar3 = zVar2;
                    jVar3 = jVar2;
                    i49 = i45;
                    j20 = j14;
                    lVar7 = lVar4;
                } else {
                    d0Var.R();
                    if ((i12 & 1) != 0) {
                        if (i51 != 0) {
                            oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i16 != 0) {
                            j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        } else {
                            j12 = j5;
                        }
                        if (i18 != 0) {
                            j13 = w1.j.f9617c;
                        } else {
                            j13 = j9;
                        }
                        if (i20 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i22 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if (i24 != 0) {
                            eVar2 = null;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i26 != 0) {
                            j14 = w1.j.f9617c;
                        } else {
                            j14 = j10;
                        }
                        if (i28 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i30 == 0) {
                        }
                        if (i32 != 0) {
                            j15 = w1.j.f9617c;
                        } else {
                            j15 = j11;
                        }
                        if (i35 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i9;
                        }
                        if (i38 != 0) {
                            z8 = true;
                        } else {
                            z8 = z;
                        }
                        if (i40 != 0) {
                            i44 = Integer.MAX_VALUE;
                        } else {
                            i44 = i10;
                        }
                        if (i41 == 0) {
                        }
                        if (i42 != 0) {
                            cVar2 = a0.f712s;
                        } else {
                            cVar2 = cVar;
                        }
                        lVar5 = lVar4;
                        if ((i14 & 65536) != 0) {
                            i46 = i37 & (-3670017);
                            zVar2 = (k1.z) d0Var.k(f750a);
                            lVar4 = lVar5;
                        } else {
                            i46 = i37;
                            zVar2 = zVar;
                        }
                    } else {
                        if (i51 != 0) {
                            oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i16 != 0) {
                            j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        } else {
                            j12 = j5;
                        }
                        if (i18 != 0) {
                            j13 = w1.j.f9617c;
                        } else {
                            j13 = j9;
                        }
                        if (i20 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i22 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if (i24 != 0) {
                            eVar2 = null;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i26 != 0) {
                            j14 = w1.j.f9617c;
                        } else {
                            j14 = j10;
                        }
                        if (i28 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i30 == 0) {
                        }
                        if (i32 != 0) {
                            j15 = w1.j.f9617c;
                        } else {
                            j15 = j11;
                        }
                        if (i35 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i9;
                        }
                        if (i38 != 0) {
                            z8 = true;
                        } else {
                            z8 = z;
                        }
                        if (i40 != 0) {
                            i44 = Integer.MAX_VALUE;
                        } else {
                            i44 = i10;
                        }
                        if (i41 == 0) {
                        }
                        if (i42 != 0) {
                            cVar2 = a0.f712s;
                        } else {
                            cVar2 = cVar;
                        }
                        lVar5 = lVar4;
                        if ((i14 & 65536) != 0) {
                            i46 = i37 & (-3670017);
                            zVar2 = (k1.z) d0Var.k(f750a);
                            lVar4 = lVar5;
                        } else {
                            i46 = i37;
                            zVar2 = zVar;
                        }
                    }
                    d0Var.r();
                    d0Var.U(79582822);
                    j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    if (j12 != j16) {
                        jA = j12;
                    } else {
                        jA = zVar2.f5893a.f5852a.a();
                        if (jA == j16) {
                            jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                        }
                    }
                    d0Var.q(false);
                    int i59 = i46 << 9;
                    recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i59 & 57344) | (i59 & 458752) | (i59 & 3670016) | (i59 & 29360128), 0);
                    oVar3 = oVar2;
                    kVar3 = kVar2;
                    i47 = i44;
                    eVar3 = eVar2;
                    cVar3 = cVar2;
                    z9 = z8;
                    j17 = j13;
                    j18 = j15;
                    i48 = i43;
                    lVar6 = lVar3;
                    j19 = j12;
                    zVar3 = zVar2;
                    jVar3 = jVar2;
                    i49 = i45;
                    j20 = j14;
                    lVar7 = lVar4;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new b0(str, oVar3, j19, j17, jVar3, lVar6, eVar3, j20, lVar7, kVar3, j18, i48, z9, i47, i49, cVar3, zVar3, i12, i13, i14);
            }
            i37 |= 384;
            i40 = i14 & 8192;
            if (i40 != 0) {
                if ((i13 & 7168) == 0) {
                    i37 |= d0Var.c(i10) ? 2048 : 1024;
                }
                i41 = i14 & 16384;
                if (i41 != 0) {
                    if ((i13 & 57344) == 0) {
                        i37 |= d0Var.c(i11) ? 16384 : 8192;
                    }
                    i42 = i14 & 32768;
                    if (i42 != 0) {
                        i37 |= 196608;
                    } else if ((i13 & 458752) == 0) {
                        i37 |= d0Var.g(cVar) ? 131072 : 65536;
                    }
                    if ((i13 & 3670016) != 0) {
                        if ((i14 & 65536) == 0) {
                            i50 = 524288;
                        } else {
                            i50 = 524288;
                        }
                        i37 |= i50;
                    }
                    if ((i15 & 1533916891) != 306783378) {
                        d0Var.R();
                        if ((i12 & 1) != 0) {
                            if (i51 != 0) {
                                oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar2 = oVar;
                            }
                            if (i16 != 0) {
                                j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                            } else {
                                j12 = j5;
                            }
                            if (i18 != 0) {
                                j13 = w1.j.f9617c;
                            } else {
                                j13 = j9;
                            }
                            if (i20 != 0) {
                                jVar2 = null;
                            } else {
                                jVar2 = jVar;
                            }
                            if (i22 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if (i24 != 0) {
                                eVar2 = null;
                            } else {
                                eVar2 = eVar;
                            }
                            if (i26 != 0) {
                                j14 = w1.j.f9617c;
                            } else {
                                j14 = j10;
                            }
                            if (i28 != 0) {
                                lVar4 = null;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i30 == 0) {
                            }
                            if (i32 != 0) {
                                j15 = w1.j.f9617c;
                            } else {
                                j15 = j11;
                            }
                            if (i35 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i9;
                            }
                            if (i38 != 0) {
                                z8 = true;
                            } else {
                                z8 = z;
                            }
                            if (i40 != 0) {
                                i44 = Integer.MAX_VALUE;
                            } else {
                                i44 = i10;
                            }
                            if (i41 == 0) {
                            }
                            if (i42 != 0) {
                                cVar2 = a0.f712s;
                            } else {
                                cVar2 = cVar;
                            }
                            lVar5 = lVar4;
                            if ((i14 & 65536) != 0) {
                                i46 = i37 & (-3670017);
                                zVar2 = (k1.z) d0Var.k(f750a);
                                lVar4 = lVar5;
                            } else {
                                i46 = i37;
                                zVar2 = zVar;
                            }
                        } else {
                            if (i51 != 0) {
                                oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar2 = oVar;
                            }
                            if (i16 != 0) {
                                j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                            } else {
                                j12 = j5;
                            }
                            if (i18 != 0) {
                                j13 = w1.j.f9617c;
                            } else {
                                j13 = j9;
                            }
                            if (i20 != 0) {
                                jVar2 = null;
                            } else {
                                jVar2 = jVar;
                            }
                            if (i22 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if (i24 != 0) {
                                eVar2 = null;
                            } else {
                                eVar2 = eVar;
                            }
                            if (i26 != 0) {
                                j14 = w1.j.f9617c;
                            } else {
                                j14 = j10;
                            }
                            if (i28 != 0) {
                                lVar4 = null;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i30 == 0) {
                            }
                            if (i32 != 0) {
                                j15 = w1.j.f9617c;
                            } else {
                                j15 = j11;
                            }
                            if (i35 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i9;
                            }
                            if (i38 != 0) {
                                z8 = true;
                            } else {
                                z8 = z;
                            }
                            if (i40 != 0) {
                                i44 = Integer.MAX_VALUE;
                            } else {
                                i44 = i10;
                            }
                            if (i41 == 0) {
                            }
                            if (i42 != 0) {
                                cVar2 = a0.f712s;
                            } else {
                                cVar2 = cVar;
                            }
                            lVar5 = lVar4;
                            if ((i14 & 65536) != 0) {
                                i46 = i37 & (-3670017);
                                zVar2 = (k1.z) d0Var.k(f750a);
                                lVar4 = lVar5;
                            } else {
                                i46 = i37;
                                zVar2 = zVar;
                            }
                        }
                        d0Var.r();
                        d0Var.U(79582822);
                        j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        if (j12 != j16) {
                            jA = j12;
                        } else {
                            jA = zVar2.f5893a.f5852a.a();
                            if (jA == j16) {
                                jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                            }
                        }
                        d0Var.q(false);
                        int i510 = i46 << 9;
                        recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i510 & 57344) | (i510 & 458752) | (i510 & 3670016) | (i510 & 29360128), 0);
                        oVar3 = oVar2;
                        kVar3 = kVar2;
                        i47 = i44;
                        eVar3 = eVar2;
                        cVar3 = cVar2;
                        z9 = z8;
                        j17 = j13;
                        j18 = j15;
                        i48 = i43;
                        lVar6 = lVar3;
                        j19 = j12;
                        zVar3 = zVar2;
                        jVar3 = jVar2;
                        i49 = i45;
                        j20 = j14;
                        lVar7 = lVar4;
                    } else {
                        d0Var.R();
                        if ((i12 & 1) != 0) {
                            if (i51 != 0) {
                                oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar2 = oVar;
                            }
                            if (i16 != 0) {
                                j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                            } else {
                                j12 = j5;
                            }
                            if (i18 != 0) {
                                j13 = w1.j.f9617c;
                            } else {
                                j13 = j9;
                            }
                            if (i20 != 0) {
                                jVar2 = null;
                            } else {
                                jVar2 = jVar;
                            }
                            if (i22 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if (i24 != 0) {
                                eVar2 = null;
                            } else {
                                eVar2 = eVar;
                            }
                            if (i26 != 0) {
                                j14 = w1.j.f9617c;
                            } else {
                                j14 = j10;
                            }
                            if (i28 != 0) {
                                lVar4 = null;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i30 == 0) {
                            }
                            if (i32 != 0) {
                                j15 = w1.j.f9617c;
                            } else {
                                j15 = j11;
                            }
                            if (i35 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i9;
                            }
                            if (i38 != 0) {
                                z8 = true;
                            } else {
                                z8 = z;
                            }
                            if (i40 != 0) {
                                i44 = Integer.MAX_VALUE;
                            } else {
                                i44 = i10;
                            }
                            if (i41 == 0) {
                            }
                            if (i42 != 0) {
                                cVar2 = a0.f712s;
                            } else {
                                cVar2 = cVar;
                            }
                            lVar5 = lVar4;
                            if ((i14 & 65536) != 0) {
                                i46 = i37 & (-3670017);
                                zVar2 = (k1.z) d0Var.k(f750a);
                                lVar4 = lVar5;
                            } else {
                                i46 = i37;
                                zVar2 = zVar;
                            }
                        } else {
                            if (i51 != 0) {
                                oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar2 = oVar;
                            }
                            if (i16 != 0) {
                                j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                            } else {
                                j12 = j5;
                            }
                            if (i18 != 0) {
                                j13 = w1.j.f9617c;
                            } else {
                                j13 = j9;
                            }
                            if (i20 != 0) {
                                jVar2 = null;
                            } else {
                                jVar2 = jVar;
                            }
                            if (i22 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if (i24 != 0) {
                                eVar2 = null;
                            } else {
                                eVar2 = eVar;
                            }
                            if (i26 != 0) {
                                j14 = w1.j.f9617c;
                            } else {
                                j14 = j10;
                            }
                            if (i28 != 0) {
                                lVar4 = null;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i30 == 0) {
                            }
                            if (i32 != 0) {
                                j15 = w1.j.f9617c;
                            } else {
                                j15 = j11;
                            }
                            if (i35 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i9;
                            }
                            if (i38 != 0) {
                                z8 = true;
                            } else {
                                z8 = z;
                            }
                            if (i40 != 0) {
                                i44 = Integer.MAX_VALUE;
                            } else {
                                i44 = i10;
                            }
                            if (i41 == 0) {
                            }
                            if (i42 != 0) {
                                cVar2 = a0.f712s;
                            } else {
                                cVar2 = cVar;
                            }
                            lVar5 = lVar4;
                            if ((i14 & 65536) != 0) {
                                i46 = i37 & (-3670017);
                                zVar2 = (k1.z) d0Var.k(f750a);
                                lVar4 = lVar5;
                            } else {
                                i46 = i37;
                                zVar2 = zVar;
                            }
                        }
                        d0Var.r();
                        d0Var.U(79582822);
                        j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        if (j12 != j16) {
                            jA = j12;
                        } else {
                            jA = zVar2.f5893a.f5852a.a();
                            if (jA == j16) {
                                jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                            }
                        }
                        d0Var.q(false);
                        int i511 = i46 << 9;
                        recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i511 & 57344) | (i511 & 458752) | (i511 & 3670016) | (i511 & 29360128), 0);
                        oVar3 = oVar2;
                        kVar3 = kVar2;
                        i47 = i44;
                        eVar3 = eVar2;
                        cVar3 = cVar2;
                        z9 = z8;
                        j17 = j13;
                        j18 = j15;
                        i48 = i43;
                        lVar6 = lVar3;
                        j19 = j12;
                        zVar3 = zVar2;
                        jVar3 = jVar2;
                        i49 = i45;
                        j20 = j14;
                        lVar7 = lVar4;
                    }
                    u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new b0(str, oVar3, j19, j17, jVar3, lVar6, eVar3, j20, lVar7, kVar3, j18, i48, z9, i47, i49, cVar3, zVar3, i12, i13, i14);
                }
                i37 |= 24576;
                i42 = i14 & 32768;
                if (i42 != 0) {
                    i37 |= 196608;
                } else if ((i13 & 458752) == 0) {
                    i37 |= d0Var.g(cVar) ? 131072 : 65536;
                }
                if ((i13 & 3670016) != 0) {
                    if ((i14 & 65536) == 0) {
                        i50 = 524288;
                    } else {
                        i50 = 524288;
                    }
                    i37 |= i50;
                }
                if ((i15 & 1533916891) != 306783378) {
                    d0Var.R();
                    if ((i12 & 1) != 0) {
                        if (i51 != 0) {
                            oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i16 != 0) {
                            j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        } else {
                            j12 = j5;
                        }
                        if (i18 != 0) {
                            j13 = w1.j.f9617c;
                        } else {
                            j13 = j9;
                        }
                        if (i20 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i22 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if (i24 != 0) {
                            eVar2 = null;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i26 != 0) {
                            j14 = w1.j.f9617c;
                        } else {
                            j14 = j10;
                        }
                        if (i28 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i30 == 0) {
                        }
                        if (i32 != 0) {
                            j15 = w1.j.f9617c;
                        } else {
                            j15 = j11;
                        }
                        if (i35 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i9;
                        }
                        if (i38 != 0) {
                            z8 = true;
                        } else {
                            z8 = z;
                        }
                        if (i40 != 0) {
                            i44 = Integer.MAX_VALUE;
                        } else {
                            i44 = i10;
                        }
                        if (i41 == 0) {
                        }
                        if (i42 != 0) {
                            cVar2 = a0.f712s;
                        } else {
                            cVar2 = cVar;
                        }
                        lVar5 = lVar4;
                        if ((i14 & 65536) != 0) {
                            i46 = i37 & (-3670017);
                            zVar2 = (k1.z) d0Var.k(f750a);
                            lVar4 = lVar5;
                        } else {
                            i46 = i37;
                            zVar2 = zVar;
                        }
                    } else {
                        if (i51 != 0) {
                            oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i16 != 0) {
                            j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        } else {
                            j12 = j5;
                        }
                        if (i18 != 0) {
                            j13 = w1.j.f9617c;
                        } else {
                            j13 = j9;
                        }
                        if (i20 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i22 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if (i24 != 0) {
                            eVar2 = null;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i26 != 0) {
                            j14 = w1.j.f9617c;
                        } else {
                            j14 = j10;
                        }
                        if (i28 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i30 == 0) {
                        }
                        if (i32 != 0) {
                            j15 = w1.j.f9617c;
                        } else {
                            j15 = j11;
                        }
                        if (i35 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i9;
                        }
                        if (i38 != 0) {
                            z8 = true;
                        } else {
                            z8 = z;
                        }
                        if (i40 != 0) {
                            i44 = Integer.MAX_VALUE;
                        } else {
                            i44 = i10;
                        }
                        if (i41 == 0) {
                        }
                        if (i42 != 0) {
                            cVar2 = a0.f712s;
                        } else {
                            cVar2 = cVar;
                        }
                        lVar5 = lVar4;
                        if ((i14 & 65536) != 0) {
                            i46 = i37 & (-3670017);
                            zVar2 = (k1.z) d0Var.k(f750a);
                            lVar4 = lVar5;
                        } else {
                            i46 = i37;
                            zVar2 = zVar;
                        }
                    }
                    d0Var.r();
                    d0Var.U(79582822);
                    j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    if (j12 != j16) {
                        jA = j12;
                    } else {
                        jA = zVar2.f5893a.f5852a.a();
                        if (jA == j16) {
                            jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                        }
                    }
                    d0Var.q(false);
                    int i512 = i46 << 9;
                    recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i512 & 57344) | (i512 & 458752) | (i512 & 3670016) | (i512 & 29360128), 0);
                    oVar3 = oVar2;
                    kVar3 = kVar2;
                    i47 = i44;
                    eVar3 = eVar2;
                    cVar3 = cVar2;
                    z9 = z8;
                    j17 = j13;
                    j18 = j15;
                    i48 = i43;
                    lVar6 = lVar3;
                    j19 = j12;
                    zVar3 = zVar2;
                    jVar3 = jVar2;
                    i49 = i45;
                    j20 = j14;
                    lVar7 = lVar4;
                } else {
                    d0Var.R();
                    if ((i12 & 1) != 0) {
                        if (i51 != 0) {
                            oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i16 != 0) {
                            j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        } else {
                            j12 = j5;
                        }
                        if (i18 != 0) {
                            j13 = w1.j.f9617c;
                        } else {
                            j13 = j9;
                        }
                        if (i20 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i22 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if (i24 != 0) {
                            eVar2 = null;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i26 != 0) {
                            j14 = w1.j.f9617c;
                        } else {
                            j14 = j10;
                        }
                        if (i28 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i30 == 0) {
                        }
                        if (i32 != 0) {
                            j15 = w1.j.f9617c;
                        } else {
                            j15 = j11;
                        }
                        if (i35 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i9;
                        }
                        if (i38 != 0) {
                            z8 = true;
                        } else {
                            z8 = z;
                        }
                        if (i40 != 0) {
                            i44 = Integer.MAX_VALUE;
                        } else {
                            i44 = i10;
                        }
                        if (i41 == 0) {
                        }
                        if (i42 != 0) {
                            cVar2 = a0.f712s;
                        } else {
                            cVar2 = cVar;
                        }
                        lVar5 = lVar4;
                        if ((i14 & 65536) != 0) {
                            i46 = i37 & (-3670017);
                            zVar2 = (k1.z) d0Var.k(f750a);
                            lVar4 = lVar5;
                        } else {
                            i46 = i37;
                            zVar2 = zVar;
                        }
                    } else {
                        if (i51 != 0) {
                            oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i16 != 0) {
                            j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        } else {
                            j12 = j5;
                        }
                        if (i18 != 0) {
                            j13 = w1.j.f9617c;
                        } else {
                            j13 = j9;
                        }
                        if (i20 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i22 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if (i24 != 0) {
                            eVar2 = null;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i26 != 0) {
                            j14 = w1.j.f9617c;
                        } else {
                            j14 = j10;
                        }
                        if (i28 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i30 == 0) {
                        }
                        if (i32 != 0) {
                            j15 = w1.j.f9617c;
                        } else {
                            j15 = j11;
                        }
                        if (i35 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i9;
                        }
                        if (i38 != 0) {
                            z8 = true;
                        } else {
                            z8 = z;
                        }
                        if (i40 != 0) {
                            i44 = Integer.MAX_VALUE;
                        } else {
                            i44 = i10;
                        }
                        if (i41 == 0) {
                        }
                        if (i42 != 0) {
                            cVar2 = a0.f712s;
                        } else {
                            cVar2 = cVar;
                        }
                        lVar5 = lVar4;
                        if ((i14 & 65536) != 0) {
                            i46 = i37 & (-3670017);
                            zVar2 = (k1.z) d0Var.k(f750a);
                            lVar4 = lVar5;
                        } else {
                            i46 = i37;
                            zVar2 = zVar;
                        }
                    }
                    d0Var.r();
                    d0Var.U(79582822);
                    j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    if (j12 != j16) {
                        jA = j12;
                    } else {
                        jA = zVar2.f5893a.f5852a.a();
                        if (jA == j16) {
                            jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                        }
                    }
                    d0Var.q(false);
                    int i513 = i46 << 9;
                    recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i513 & 57344) | (i513 & 458752) | (i513 & 3670016) | (i513 & 29360128), 0);
                    oVar3 = oVar2;
                    kVar3 = kVar2;
                    i47 = i44;
                    eVar3 = eVar2;
                    cVar3 = cVar2;
                    z9 = z8;
                    j17 = j13;
                    j18 = j15;
                    i48 = i43;
                    lVar6 = lVar3;
                    j19 = j12;
                    zVar3 = zVar2;
                    jVar3 = jVar2;
                    i49 = i45;
                    j20 = j14;
                    lVar7 = lVar4;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new b0(str, oVar3, j19, j17, jVar3, lVar6, eVar3, j20, lVar7, kVar3, j18, i48, z9, i47, i49, cVar3, zVar3, i12, i13, i14);
            }
            i37 |= 3072;
            i41 = i14 & 16384;
            if (i41 != 0) {
                if ((i13 & 57344) == 0) {
                    i37 |= d0Var.c(i11) ? 16384 : 8192;
                }
                i42 = i14 & 32768;
                if (i42 != 0) {
                    i37 |= 196608;
                } else if ((i13 & 458752) == 0) {
                    i37 |= d0Var.g(cVar) ? 131072 : 65536;
                }
                if ((i13 & 3670016) != 0) {
                    if ((i14 & 65536) == 0) {
                        i50 = 524288;
                    } else {
                        i50 = 524288;
                    }
                    i37 |= i50;
                }
                if ((i15 & 1533916891) != 306783378) {
                    d0Var.R();
                    if ((i12 & 1) != 0) {
                        if (i51 != 0) {
                            oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i16 != 0) {
                            j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        } else {
                            j12 = j5;
                        }
                        if (i18 != 0) {
                            j13 = w1.j.f9617c;
                        } else {
                            j13 = j9;
                        }
                        if (i20 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i22 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if (i24 != 0) {
                            eVar2 = null;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i26 != 0) {
                            j14 = w1.j.f9617c;
                        } else {
                            j14 = j10;
                        }
                        if (i28 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i30 == 0) {
                        }
                        if (i32 != 0) {
                            j15 = w1.j.f9617c;
                        } else {
                            j15 = j11;
                        }
                        if (i35 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i9;
                        }
                        if (i38 != 0) {
                            z8 = true;
                        } else {
                            z8 = z;
                        }
                        if (i40 != 0) {
                            i44 = Integer.MAX_VALUE;
                        } else {
                            i44 = i10;
                        }
                        if (i41 == 0) {
                        }
                        if (i42 != 0) {
                            cVar2 = a0.f712s;
                        } else {
                            cVar2 = cVar;
                        }
                        lVar5 = lVar4;
                        if ((i14 & 65536) != 0) {
                            i46 = i37 & (-3670017);
                            zVar2 = (k1.z) d0Var.k(f750a);
                            lVar4 = lVar5;
                        } else {
                            i46 = i37;
                            zVar2 = zVar;
                        }
                    } else {
                        if (i51 != 0) {
                            oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i16 != 0) {
                            j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        } else {
                            j12 = j5;
                        }
                        if (i18 != 0) {
                            j13 = w1.j.f9617c;
                        } else {
                            j13 = j9;
                        }
                        if (i20 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i22 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if (i24 != 0) {
                            eVar2 = null;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i26 != 0) {
                            j14 = w1.j.f9617c;
                        } else {
                            j14 = j10;
                        }
                        if (i28 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i30 == 0) {
                        }
                        if (i32 != 0) {
                            j15 = w1.j.f9617c;
                        } else {
                            j15 = j11;
                        }
                        if (i35 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i9;
                        }
                        if (i38 != 0) {
                            z8 = true;
                        } else {
                            z8 = z;
                        }
                        if (i40 != 0) {
                            i44 = Integer.MAX_VALUE;
                        } else {
                            i44 = i10;
                        }
                        if (i41 == 0) {
                        }
                        if (i42 != 0) {
                            cVar2 = a0.f712s;
                        } else {
                            cVar2 = cVar;
                        }
                        lVar5 = lVar4;
                        if ((i14 & 65536) != 0) {
                            i46 = i37 & (-3670017);
                            zVar2 = (k1.z) d0Var.k(f750a);
                            lVar4 = lVar5;
                        } else {
                            i46 = i37;
                            zVar2 = zVar;
                        }
                    }
                    d0Var.r();
                    d0Var.U(79582822);
                    j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    if (j12 != j16) {
                        jA = j12;
                    } else {
                        jA = zVar2.f5893a.f5852a.a();
                        if (jA == j16) {
                            jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                        }
                    }
                    d0Var.q(false);
                    int i514 = i46 << 9;
                    recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i514 & 57344) | (i514 & 458752) | (i514 & 3670016) | (i514 & 29360128), 0);
                    oVar3 = oVar2;
                    kVar3 = kVar2;
                    i47 = i44;
                    eVar3 = eVar2;
                    cVar3 = cVar2;
                    z9 = z8;
                    j17 = j13;
                    j18 = j15;
                    i48 = i43;
                    lVar6 = lVar3;
                    j19 = j12;
                    zVar3 = zVar2;
                    jVar3 = jVar2;
                    i49 = i45;
                    j20 = j14;
                    lVar7 = lVar4;
                } else {
                    d0Var.R();
                    if ((i12 & 1) != 0) {
                        if (i51 != 0) {
                            oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i16 != 0) {
                            j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        } else {
                            j12 = j5;
                        }
                        if (i18 != 0) {
                            j13 = w1.j.f9617c;
                        } else {
                            j13 = j9;
                        }
                        if (i20 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i22 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if (i24 != 0) {
                            eVar2 = null;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i26 != 0) {
                            j14 = w1.j.f9617c;
                        } else {
                            j14 = j10;
                        }
                        if (i28 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i30 == 0) {
                        }
                        if (i32 != 0) {
                            j15 = w1.j.f9617c;
                        } else {
                            j15 = j11;
                        }
                        if (i35 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i9;
                        }
                        if (i38 != 0) {
                            z8 = true;
                        } else {
                            z8 = z;
                        }
                        if (i40 != 0) {
                            i44 = Integer.MAX_VALUE;
                        } else {
                            i44 = i10;
                        }
                        if (i41 == 0) {
                        }
                        if (i42 != 0) {
                            cVar2 = a0.f712s;
                        } else {
                            cVar2 = cVar;
                        }
                        lVar5 = lVar4;
                        if ((i14 & 65536) != 0) {
                            i46 = i37 & (-3670017);
                            zVar2 = (k1.z) d0Var.k(f750a);
                            lVar4 = lVar5;
                        } else {
                            i46 = i37;
                            zVar2 = zVar;
                        }
                    } else {
                        if (i51 != 0) {
                            oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i16 != 0) {
                            j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        } else {
                            j12 = j5;
                        }
                        if (i18 != 0) {
                            j13 = w1.j.f9617c;
                        } else {
                            j13 = j9;
                        }
                        if (i20 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i22 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if (i24 != 0) {
                            eVar2 = null;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i26 != 0) {
                            j14 = w1.j.f9617c;
                        } else {
                            j14 = j10;
                        }
                        if (i28 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i30 == 0) {
                        }
                        if (i32 != 0) {
                            j15 = w1.j.f9617c;
                        } else {
                            j15 = j11;
                        }
                        if (i35 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i9;
                        }
                        if (i38 != 0) {
                            z8 = true;
                        } else {
                            z8 = z;
                        }
                        if (i40 != 0) {
                            i44 = Integer.MAX_VALUE;
                        } else {
                            i44 = i10;
                        }
                        if (i41 == 0) {
                        }
                        if (i42 != 0) {
                            cVar2 = a0.f712s;
                        } else {
                            cVar2 = cVar;
                        }
                        lVar5 = lVar4;
                        if ((i14 & 65536) != 0) {
                            i46 = i37 & (-3670017);
                            zVar2 = (k1.z) d0Var.k(f750a);
                            lVar4 = lVar5;
                        } else {
                            i46 = i37;
                            zVar2 = zVar;
                        }
                    }
                    d0Var.r();
                    d0Var.U(79582822);
                    j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    if (j12 != j16) {
                        jA = j12;
                    } else {
                        jA = zVar2.f5893a.f5852a.a();
                        if (jA == j16) {
                            jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                        }
                    }
                    d0Var.q(false);
                    int i515 = i46 << 9;
                    recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i515 & 57344) | (i515 & 458752) | (i515 & 3670016) | (i515 & 29360128), 0);
                    oVar3 = oVar2;
                    kVar3 = kVar2;
                    i47 = i44;
                    eVar3 = eVar2;
                    cVar3 = cVar2;
                    z9 = z8;
                    j17 = j13;
                    j18 = j15;
                    i48 = i43;
                    lVar6 = lVar3;
                    j19 = j12;
                    zVar3 = zVar2;
                    jVar3 = jVar2;
                    i49 = i45;
                    j20 = j14;
                    lVar7 = lVar4;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new b0(str, oVar3, j19, j17, jVar3, lVar6, eVar3, j20, lVar7, kVar3, j18, i48, z9, i47, i49, cVar3, zVar3, i12, i13, i14);
            }
            i37 |= 24576;
            i42 = i14 & 32768;
            if (i42 != 0) {
                i37 |= 196608;
            } else if ((i13 & 458752) == 0) {
                i37 |= d0Var.g(cVar) ? 131072 : 65536;
            }
            if ((i13 & 3670016) != 0) {
                if ((i14 & 65536) == 0) {
                    i50 = 524288;
                } else {
                    i50 = 524288;
                }
                i37 |= i50;
            }
            if ((i15 & 1533916891) != 306783378) {
                d0Var.R();
                if ((i12 & 1) != 0) {
                    if (i51 != 0) {
                        oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i16 != 0) {
                        j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    } else {
                        j12 = j5;
                    }
                    if (i18 != 0) {
                        j13 = w1.j.f9617c;
                    } else {
                        j13 = j9;
                    }
                    if (i20 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i22 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if (i24 != 0) {
                        eVar2 = null;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i26 != 0) {
                        j14 = w1.j.f9617c;
                    } else {
                        j14 = j10;
                    }
                    if (i28 != 0) {
                        lVar4 = null;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i30 == 0) {
                    }
                    if (i32 != 0) {
                        j15 = w1.j.f9617c;
                    } else {
                        j15 = j11;
                    }
                    if (i35 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i9;
                    }
                    if (i38 != 0) {
                        z8 = true;
                    } else {
                        z8 = z;
                    }
                    if (i40 != 0) {
                        i44 = Integer.MAX_VALUE;
                    } else {
                        i44 = i10;
                    }
                    if (i41 == 0) {
                    }
                    if (i42 != 0) {
                        cVar2 = a0.f712s;
                    } else {
                        cVar2 = cVar;
                    }
                    lVar5 = lVar4;
                    if ((i14 & 65536) != 0) {
                        i46 = i37 & (-3670017);
                        zVar2 = (k1.z) d0Var.k(f750a);
                        lVar4 = lVar5;
                    } else {
                        i46 = i37;
                        zVar2 = zVar;
                    }
                } else {
                    if (i51 != 0) {
                        oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i16 != 0) {
                        j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    } else {
                        j12 = j5;
                    }
                    if (i18 != 0) {
                        j13 = w1.j.f9617c;
                    } else {
                        j13 = j9;
                    }
                    if (i20 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i22 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if (i24 != 0) {
                        eVar2 = null;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i26 != 0) {
                        j14 = w1.j.f9617c;
                    } else {
                        j14 = j10;
                    }
                    if (i28 != 0) {
                        lVar4 = null;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i30 == 0) {
                    }
                    if (i32 != 0) {
                        j15 = w1.j.f9617c;
                    } else {
                        j15 = j11;
                    }
                    if (i35 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i9;
                    }
                    if (i38 != 0) {
                        z8 = true;
                    } else {
                        z8 = z;
                    }
                    if (i40 != 0) {
                        i44 = Integer.MAX_VALUE;
                    } else {
                        i44 = i10;
                    }
                    if (i41 == 0) {
                    }
                    if (i42 != 0) {
                        cVar2 = a0.f712s;
                    } else {
                        cVar2 = cVar;
                    }
                    lVar5 = lVar4;
                    if ((i14 & 65536) != 0) {
                        i46 = i37 & (-3670017);
                        zVar2 = (k1.z) d0Var.k(f750a);
                        lVar4 = lVar5;
                    } else {
                        i46 = i37;
                        zVar2 = zVar;
                    }
                }
                d0Var.r();
                d0Var.U(79582822);
                j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                if (j12 != j16) {
                    jA = j12;
                } else {
                    jA = zVar2.f5893a.f5852a.a();
                    if (jA == j16) {
                        jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                    }
                }
                d0Var.q(false);
                int i516 = i46 << 9;
                recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i516 & 57344) | (i516 & 458752) | (i516 & 3670016) | (i516 & 29360128), 0);
                oVar3 = oVar2;
                kVar3 = kVar2;
                i47 = i44;
                eVar3 = eVar2;
                cVar3 = cVar2;
                z9 = z8;
                j17 = j13;
                j18 = j15;
                i48 = i43;
                lVar6 = lVar3;
                j19 = j12;
                zVar3 = zVar2;
                jVar3 = jVar2;
                i49 = i45;
                j20 = j14;
                lVar7 = lVar4;
            } else {
                d0Var.R();
                if ((i12 & 1) != 0) {
                    if (i51 != 0) {
                        oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i16 != 0) {
                        j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    } else {
                        j12 = j5;
                    }
                    if (i18 != 0) {
                        j13 = w1.j.f9617c;
                    } else {
                        j13 = j9;
                    }
                    if (i20 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i22 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if (i24 != 0) {
                        eVar2 = null;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i26 != 0) {
                        j14 = w1.j.f9617c;
                    } else {
                        j14 = j10;
                    }
                    if (i28 != 0) {
                        lVar4 = null;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i30 == 0) {
                    }
                    if (i32 != 0) {
                        j15 = w1.j.f9617c;
                    } else {
                        j15 = j11;
                    }
                    if (i35 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i9;
                    }
                    if (i38 != 0) {
                        z8 = true;
                    } else {
                        z8 = z;
                    }
                    if (i40 != 0) {
                        i44 = Integer.MAX_VALUE;
                    } else {
                        i44 = i10;
                    }
                    if (i41 == 0) {
                    }
                    if (i42 != 0) {
                        cVar2 = a0.f712s;
                    } else {
                        cVar2 = cVar;
                    }
                    lVar5 = lVar4;
                    if ((i14 & 65536) != 0) {
                        i46 = i37 & (-3670017);
                        zVar2 = (k1.z) d0Var.k(f750a);
                        lVar4 = lVar5;
                    } else {
                        i46 = i37;
                        zVar2 = zVar;
                    }
                } else {
                    if (i51 != 0) {
                        oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i16 != 0) {
                        j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    } else {
                        j12 = j5;
                    }
                    if (i18 != 0) {
                        j13 = w1.j.f9617c;
                    } else {
                        j13 = j9;
                    }
                    if (i20 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i22 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if (i24 != 0) {
                        eVar2 = null;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i26 != 0) {
                        j14 = w1.j.f9617c;
                    } else {
                        j14 = j10;
                    }
                    if (i28 != 0) {
                        lVar4 = null;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i30 == 0) {
                    }
                    if (i32 != 0) {
                        j15 = w1.j.f9617c;
                    } else {
                        j15 = j11;
                    }
                    if (i35 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i9;
                    }
                    if (i38 != 0) {
                        z8 = true;
                    } else {
                        z8 = z;
                    }
                    if (i40 != 0) {
                        i44 = Integer.MAX_VALUE;
                    } else {
                        i44 = i10;
                    }
                    if (i41 == 0) {
                    }
                    if (i42 != 0) {
                        cVar2 = a0.f712s;
                    } else {
                        cVar2 = cVar;
                    }
                    lVar5 = lVar4;
                    if ((i14 & 65536) != 0) {
                        i46 = i37 & (-3670017);
                        zVar2 = (k1.z) d0Var.k(f750a);
                        lVar4 = lVar5;
                    } else {
                        i46 = i37;
                        zVar2 = zVar;
                    }
                }
                d0Var.r();
                d0Var.U(79582822);
                j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                if (j12 != j16) {
                    jA = j12;
                } else {
                    jA = zVar2.f5893a.f5852a.a();
                    if (jA == j16) {
                        jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                    }
                }
                d0Var.q(false);
                int i517 = i46 << 9;
                recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i517 & 57344) | (i517 & 458752) | (i517 & 3670016) | (i517 & 29360128), 0);
                oVar3 = oVar2;
                kVar3 = kVar2;
                i47 = i44;
                eVar3 = eVar2;
                cVar3 = cVar2;
                z9 = z8;
                j17 = j13;
                j18 = j15;
                i48 = i43;
                lVar6 = lVar3;
                j19 = j12;
                zVar3 = zVar2;
                jVar3 = jVar2;
                i49 = i45;
                j20 = j14;
                lVar7 = lVar4;
            }
            u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new b0(str, oVar3, j19, j17, jVar3, lVar6, eVar3, j20, lVar7, kVar3, j18, i48, z9, i47, i49, cVar3, zVar3, i12, i13, i14);
        }
        i15 |= 48;
        i16 = i14 & 4;
        if (i16 != 0) {
            i15 |= 384;
        } else if ((i12 & 896) == 0) {
            if (d0Var.d(j5)) {
                i17 = 256;
            } else {
                i17 = 128;
            }
            i15 |= i17;
        }
        i18 = i14 & 8;
        if (i18 != 0) {
            i15 |= 3072;
        } else if ((i12 & 7168) == 0) {
            if (d0Var.d(j9)) {
                i19 = 2048;
            } else {
                i19 = 1024;
            }
            i15 |= i19;
        }
        i20 = i14 & 16;
        if (i20 != 0) {
            i15 |= 24576;
        } else if ((i12 & 57344) == 0) {
            if (d0Var.e(jVar)) {
                i21 = 16384;
            } else {
                i21 = 8192;
            }
            i15 |= i21;
        }
        i22 = i14 & 32;
        if (i22 != 0) {
            i15 |= 196608;
        } else if ((i12 & 458752) == 0) {
            if (d0Var.e(lVar)) {
                i23 = 131072;
            } else {
                i23 = 65536;
            }
            i15 |= i23;
        }
        i24 = i14 & 64;
        if (i24 != 0) {
            i15 |= 1572864;
        } else if ((i12 & 3670016) == 0) {
            if (d0Var.e(eVar)) {
                i25 = 1048576;
            } else {
                i25 = 524288;
            }
            i15 |= i25;
        }
        i26 = i14 & 128;
        if (i26 != 0) {
            i15 |= 12582912;
        } else if ((i12 & 29360128) == 0) {
            if (d0Var.d(j10)) {
                i27 = 8388608;
            } else {
                i27 = 4194304;
            }
            i15 |= i27;
        }
        i28 = i14 & 256;
        if (i28 != 0) {
            i15 |= 100663296;
        } else if ((i12 & 234881024) == 0) {
            if (d0Var.e(lVar2)) {
                i29 = 67108864;
            } else {
                i29 = 33554432;
            }
            i15 |= i29;
        }
        i30 = i14 & 512;
        if (i30 != 0) {
            i15 |= 805306368;
        } else if ((i12 & 1879048192) == 0) {
            if (d0Var.e(kVar)) {
                i31 = 536870912;
            } else {
                i31 = 268435456;
            }
            i15 |= i31;
        }
        i32 = i14 & 1024;
        if (i32 != 0) {
            i33 = i13 | 6;
        } else if ((i13 & 14) == 0) {
            if (d0Var.d(j11)) {
                i34 = 4;
            } else {
                i34 = 2;
            }
            i33 = i13 | i34;
        } else {
            i33 = i13;
        }
        i35 = i14 & 2048;
        if (i35 != 0) {
            i33 |= 48;
        } else if ((i13 & 112) == 0) {
            if (d0Var.c(i9)) {
                i36 = 32;
            } else {
                i36 = 16;
            }
            i33 |= i36;
        }
        i37 = i33;
        i38 = i14 & 4096;
        if (i38 != 0) {
            if ((i13 & 896) == 0) {
                if (d0Var.f(z)) {
                    i39 = 256;
                } else {
                    i39 = 128;
                }
                i37 |= i39;
            }
            i40 = i14 & 8192;
            if (i40 != 0) {
                if ((i13 & 7168) == 0) {
                    i37 |= d0Var.c(i10) ? 2048 : 1024;
                }
                i41 = i14 & 16384;
                if (i41 != 0) {
                    if ((i13 & 57344) == 0) {
                        i37 |= d0Var.c(i11) ? 16384 : 8192;
                    }
                    i42 = i14 & 32768;
                    if (i42 != 0) {
                        i37 |= 196608;
                    } else if ((i13 & 458752) == 0) {
                        i37 |= d0Var.g(cVar) ? 131072 : 65536;
                    }
                    if ((i13 & 3670016) != 0) {
                        if ((i14 & 65536) == 0) {
                            i50 = 524288;
                        } else {
                            i50 = 524288;
                        }
                        i37 |= i50;
                    }
                    if ((i15 & 1533916891) != 306783378) {
                        d0Var.R();
                        if ((i12 & 1) != 0) {
                            if (i51 != 0) {
                                oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar2 = oVar;
                            }
                            if (i16 != 0) {
                                j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                            } else {
                                j12 = j5;
                            }
                            if (i18 != 0) {
                                j13 = w1.j.f9617c;
                            } else {
                                j13 = j9;
                            }
                            if (i20 != 0) {
                                jVar2 = null;
                            } else {
                                jVar2 = jVar;
                            }
                            if (i22 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if (i24 != 0) {
                                eVar2 = null;
                            } else {
                                eVar2 = eVar;
                            }
                            if (i26 != 0) {
                                j14 = w1.j.f9617c;
                            } else {
                                j14 = j10;
                            }
                            if (i28 != 0) {
                                lVar4 = null;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i30 == 0) {
                            }
                            if (i32 != 0) {
                                j15 = w1.j.f9617c;
                            } else {
                                j15 = j11;
                            }
                            if (i35 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i9;
                            }
                            if (i38 != 0) {
                                z8 = true;
                            } else {
                                z8 = z;
                            }
                            if (i40 != 0) {
                                i44 = Integer.MAX_VALUE;
                            } else {
                                i44 = i10;
                            }
                            if (i41 == 0) {
                            }
                            if (i42 != 0) {
                                cVar2 = a0.f712s;
                            } else {
                                cVar2 = cVar;
                            }
                            lVar5 = lVar4;
                            if ((i14 & 65536) != 0) {
                                i46 = i37 & (-3670017);
                                zVar2 = (k1.z) d0Var.k(f750a);
                                lVar4 = lVar5;
                            } else {
                                i46 = i37;
                                zVar2 = zVar;
                            }
                        } else {
                            if (i51 != 0) {
                                oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar2 = oVar;
                            }
                            if (i16 != 0) {
                                j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                            } else {
                                j12 = j5;
                            }
                            if (i18 != 0) {
                                j13 = w1.j.f9617c;
                            } else {
                                j13 = j9;
                            }
                            if (i20 != 0) {
                                jVar2 = null;
                            } else {
                                jVar2 = jVar;
                            }
                            if (i22 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if (i24 != 0) {
                                eVar2 = null;
                            } else {
                                eVar2 = eVar;
                            }
                            if (i26 != 0) {
                                j14 = w1.j.f9617c;
                            } else {
                                j14 = j10;
                            }
                            if (i28 != 0) {
                                lVar4 = null;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i30 == 0) {
                            }
                            if (i32 != 0) {
                                j15 = w1.j.f9617c;
                            } else {
                                j15 = j11;
                            }
                            if (i35 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i9;
                            }
                            if (i38 != 0) {
                                z8 = true;
                            } else {
                                z8 = z;
                            }
                            if (i40 != 0) {
                                i44 = Integer.MAX_VALUE;
                            } else {
                                i44 = i10;
                            }
                            if (i41 == 0) {
                            }
                            if (i42 != 0) {
                                cVar2 = a0.f712s;
                            } else {
                                cVar2 = cVar;
                            }
                            lVar5 = lVar4;
                            if ((i14 & 65536) != 0) {
                                i46 = i37 & (-3670017);
                                zVar2 = (k1.z) d0Var.k(f750a);
                                lVar4 = lVar5;
                            } else {
                                i46 = i37;
                                zVar2 = zVar;
                            }
                        }
                        d0Var.r();
                        d0Var.U(79582822);
                        j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        if (j12 != j16) {
                            jA = j12;
                        } else {
                            jA = zVar2.f5893a.f5852a.a();
                            if (jA == j16) {
                                jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                            }
                        }
                        d0Var.q(false);
                        int i518 = i46 << 9;
                        recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i518 & 57344) | (i518 & 458752) | (i518 & 3670016) | (i518 & 29360128), 0);
                        oVar3 = oVar2;
                        kVar3 = kVar2;
                        i47 = i44;
                        eVar3 = eVar2;
                        cVar3 = cVar2;
                        z9 = z8;
                        j17 = j13;
                        j18 = j15;
                        i48 = i43;
                        lVar6 = lVar3;
                        j19 = j12;
                        zVar3 = zVar2;
                        jVar3 = jVar2;
                        i49 = i45;
                        j20 = j14;
                        lVar7 = lVar4;
                    } else {
                        d0Var.R();
                        if ((i12 & 1) != 0) {
                            if (i51 != 0) {
                                oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar2 = oVar;
                            }
                            if (i16 != 0) {
                                j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                            } else {
                                j12 = j5;
                            }
                            if (i18 != 0) {
                                j13 = w1.j.f9617c;
                            } else {
                                j13 = j9;
                            }
                            if (i20 != 0) {
                                jVar2 = null;
                            } else {
                                jVar2 = jVar;
                            }
                            if (i22 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if (i24 != 0) {
                                eVar2 = null;
                            } else {
                                eVar2 = eVar;
                            }
                            if (i26 != 0) {
                                j14 = w1.j.f9617c;
                            } else {
                                j14 = j10;
                            }
                            if (i28 != 0) {
                                lVar4 = null;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i30 == 0) {
                            }
                            if (i32 != 0) {
                                j15 = w1.j.f9617c;
                            } else {
                                j15 = j11;
                            }
                            if (i35 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i9;
                            }
                            if (i38 != 0) {
                                z8 = true;
                            } else {
                                z8 = z;
                            }
                            if (i40 != 0) {
                                i44 = Integer.MAX_VALUE;
                            } else {
                                i44 = i10;
                            }
                            if (i41 == 0) {
                            }
                            if (i42 != 0) {
                                cVar2 = a0.f712s;
                            } else {
                                cVar2 = cVar;
                            }
                            lVar5 = lVar4;
                            if ((i14 & 65536) != 0) {
                                i46 = i37 & (-3670017);
                                zVar2 = (k1.z) d0Var.k(f750a);
                                lVar4 = lVar5;
                            } else {
                                i46 = i37;
                                zVar2 = zVar;
                            }
                        } else {
                            if (i51 != 0) {
                                oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                            } else {
                                oVar2 = oVar;
                            }
                            if (i16 != 0) {
                                j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                            } else {
                                j12 = j5;
                            }
                            if (i18 != 0) {
                                j13 = w1.j.f9617c;
                            } else {
                                j13 = j9;
                            }
                            if (i20 != 0) {
                                jVar2 = null;
                            } else {
                                jVar2 = jVar;
                            }
                            if (i22 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if (i24 != 0) {
                                eVar2 = null;
                            } else {
                                eVar2 = eVar;
                            }
                            if (i26 != 0) {
                                j14 = w1.j.f9617c;
                            } else {
                                j14 = j10;
                            }
                            if (i28 != 0) {
                                lVar4 = null;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i30 == 0) {
                            }
                            if (i32 != 0) {
                                j15 = w1.j.f9617c;
                            } else {
                                j15 = j11;
                            }
                            if (i35 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i9;
                            }
                            if (i38 != 0) {
                                z8 = true;
                            } else {
                                z8 = z;
                            }
                            if (i40 != 0) {
                                i44 = Integer.MAX_VALUE;
                            } else {
                                i44 = i10;
                            }
                            if (i41 == 0) {
                            }
                            if (i42 != 0) {
                                cVar2 = a0.f712s;
                            } else {
                                cVar2 = cVar;
                            }
                            lVar5 = lVar4;
                            if ((i14 & 65536) != 0) {
                                i46 = i37 & (-3670017);
                                zVar2 = (k1.z) d0Var.k(f750a);
                                lVar4 = lVar5;
                            } else {
                                i46 = i37;
                                zVar2 = zVar;
                            }
                        }
                        d0Var.r();
                        d0Var.U(79582822);
                        j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        if (j12 != j16) {
                            jA = j12;
                        } else {
                            jA = zVar2.f5893a.f5852a.a();
                            if (jA == j16) {
                                jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                            }
                        }
                        d0Var.q(false);
                        int i519 = i46 << 9;
                        recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i519 & 57344) | (i519 & 458752) | (i519 & 3670016) | (i519 & 29360128), 0);
                        oVar3 = oVar2;
                        kVar3 = kVar2;
                        i47 = i44;
                        eVar3 = eVar2;
                        cVar3 = cVar2;
                        z9 = z8;
                        j17 = j13;
                        j18 = j15;
                        i48 = i43;
                        lVar6 = lVar3;
                        j19 = j12;
                        zVar3 = zVar2;
                        jVar3 = jVar2;
                        i49 = i45;
                        j20 = j14;
                        lVar7 = lVar4;
                    }
                    u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new b0(str, oVar3, j19, j17, jVar3, lVar6, eVar3, j20, lVar7, kVar3, j18, i48, z9, i47, i49, cVar3, zVar3, i12, i13, i14);
                }
                i37 |= 24576;
                i42 = i14 & 32768;
                if (i42 != 0) {
                    i37 |= 196608;
                } else if ((i13 & 458752) == 0) {
                    i37 |= d0Var.g(cVar) ? 131072 : 65536;
                }
                if ((i13 & 3670016) != 0) {
                    if ((i14 & 65536) == 0) {
                        i50 = 524288;
                    } else {
                        i50 = 524288;
                    }
                    i37 |= i50;
                }
                if ((i15 & 1533916891) != 306783378) {
                    d0Var.R();
                    if ((i12 & 1) != 0) {
                        if (i51 != 0) {
                            oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i16 != 0) {
                            j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        } else {
                            j12 = j5;
                        }
                        if (i18 != 0) {
                            j13 = w1.j.f9617c;
                        } else {
                            j13 = j9;
                        }
                        if (i20 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i22 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if (i24 != 0) {
                            eVar2 = null;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i26 != 0) {
                            j14 = w1.j.f9617c;
                        } else {
                            j14 = j10;
                        }
                        if (i28 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i30 == 0) {
                        }
                        if (i32 != 0) {
                            j15 = w1.j.f9617c;
                        } else {
                            j15 = j11;
                        }
                        if (i35 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i9;
                        }
                        if (i38 != 0) {
                            z8 = true;
                        } else {
                            z8 = z;
                        }
                        if (i40 != 0) {
                            i44 = Integer.MAX_VALUE;
                        } else {
                            i44 = i10;
                        }
                        if (i41 == 0) {
                        }
                        if (i42 != 0) {
                            cVar2 = a0.f712s;
                        } else {
                            cVar2 = cVar;
                        }
                        lVar5 = lVar4;
                        if ((i14 & 65536) != 0) {
                            i46 = i37 & (-3670017);
                            zVar2 = (k1.z) d0Var.k(f750a);
                            lVar4 = lVar5;
                        } else {
                            i46 = i37;
                            zVar2 = zVar;
                        }
                    } else {
                        if (i51 != 0) {
                            oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i16 != 0) {
                            j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        } else {
                            j12 = j5;
                        }
                        if (i18 != 0) {
                            j13 = w1.j.f9617c;
                        } else {
                            j13 = j9;
                        }
                        if (i20 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i22 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if (i24 != 0) {
                            eVar2 = null;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i26 != 0) {
                            j14 = w1.j.f9617c;
                        } else {
                            j14 = j10;
                        }
                        if (i28 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i30 == 0) {
                        }
                        if (i32 != 0) {
                            j15 = w1.j.f9617c;
                        } else {
                            j15 = j11;
                        }
                        if (i35 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i9;
                        }
                        if (i38 != 0) {
                            z8 = true;
                        } else {
                            z8 = z;
                        }
                        if (i40 != 0) {
                            i44 = Integer.MAX_VALUE;
                        } else {
                            i44 = i10;
                        }
                        if (i41 == 0) {
                        }
                        if (i42 != 0) {
                            cVar2 = a0.f712s;
                        } else {
                            cVar2 = cVar;
                        }
                        lVar5 = lVar4;
                        if ((i14 & 65536) != 0) {
                            i46 = i37 & (-3670017);
                            zVar2 = (k1.z) d0Var.k(f750a);
                            lVar4 = lVar5;
                        } else {
                            i46 = i37;
                            zVar2 = zVar;
                        }
                    }
                    d0Var.r();
                    d0Var.U(79582822);
                    j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    if (j12 != j16) {
                        jA = j12;
                    } else {
                        jA = zVar2.f5893a.f5852a.a();
                        if (jA == j16) {
                            jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                        }
                    }
                    d0Var.q(false);
                    int i5110 = i46 << 9;
                    recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i5110 & 57344) | (i5110 & 458752) | (i5110 & 3670016) | (i5110 & 29360128), 0);
                    oVar3 = oVar2;
                    kVar3 = kVar2;
                    i47 = i44;
                    eVar3 = eVar2;
                    cVar3 = cVar2;
                    z9 = z8;
                    j17 = j13;
                    j18 = j15;
                    i48 = i43;
                    lVar6 = lVar3;
                    j19 = j12;
                    zVar3 = zVar2;
                    jVar3 = jVar2;
                    i49 = i45;
                    j20 = j14;
                    lVar7 = lVar4;
                } else {
                    d0Var.R();
                    if ((i12 & 1) != 0) {
                        if (i51 != 0) {
                            oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i16 != 0) {
                            j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        } else {
                            j12 = j5;
                        }
                        if (i18 != 0) {
                            j13 = w1.j.f9617c;
                        } else {
                            j13 = j9;
                        }
                        if (i20 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i22 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if (i24 != 0) {
                            eVar2 = null;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i26 != 0) {
                            j14 = w1.j.f9617c;
                        } else {
                            j14 = j10;
                        }
                        if (i28 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i30 == 0) {
                        }
                        if (i32 != 0) {
                            j15 = w1.j.f9617c;
                        } else {
                            j15 = j11;
                        }
                        if (i35 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i9;
                        }
                        if (i38 != 0) {
                            z8 = true;
                        } else {
                            z8 = z;
                        }
                        if (i40 != 0) {
                            i44 = Integer.MAX_VALUE;
                        } else {
                            i44 = i10;
                        }
                        if (i41 == 0) {
                        }
                        if (i42 != 0) {
                            cVar2 = a0.f712s;
                        } else {
                            cVar2 = cVar;
                        }
                        lVar5 = lVar4;
                        if ((i14 & 65536) != 0) {
                            i46 = i37 & (-3670017);
                            zVar2 = (k1.z) d0Var.k(f750a);
                            lVar4 = lVar5;
                        } else {
                            i46 = i37;
                            zVar2 = zVar;
                        }
                    } else {
                        if (i51 != 0) {
                            oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i16 != 0) {
                            j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        } else {
                            j12 = j5;
                        }
                        if (i18 != 0) {
                            j13 = w1.j.f9617c;
                        } else {
                            j13 = j9;
                        }
                        if (i20 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i22 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if (i24 != 0) {
                            eVar2 = null;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i26 != 0) {
                            j14 = w1.j.f9617c;
                        } else {
                            j14 = j10;
                        }
                        if (i28 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i30 == 0) {
                        }
                        if (i32 != 0) {
                            j15 = w1.j.f9617c;
                        } else {
                            j15 = j11;
                        }
                        if (i35 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i9;
                        }
                        if (i38 != 0) {
                            z8 = true;
                        } else {
                            z8 = z;
                        }
                        if (i40 != 0) {
                            i44 = Integer.MAX_VALUE;
                        } else {
                            i44 = i10;
                        }
                        if (i41 == 0) {
                        }
                        if (i42 != 0) {
                            cVar2 = a0.f712s;
                        } else {
                            cVar2 = cVar;
                        }
                        lVar5 = lVar4;
                        if ((i14 & 65536) != 0) {
                            i46 = i37 & (-3670017);
                            zVar2 = (k1.z) d0Var.k(f750a);
                            lVar4 = lVar5;
                        } else {
                            i46 = i37;
                            zVar2 = zVar;
                        }
                    }
                    d0Var.r();
                    d0Var.U(79582822);
                    j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    if (j12 != j16) {
                        jA = j12;
                    } else {
                        jA = zVar2.f5893a.f5852a.a();
                        if (jA == j16) {
                            jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                        }
                    }
                    d0Var.q(false);
                    int i5111 = i46 << 9;
                    recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i5111 & 57344) | (i5111 & 458752) | (i5111 & 3670016) | (i5111 & 29360128), 0);
                    oVar3 = oVar2;
                    kVar3 = kVar2;
                    i47 = i44;
                    eVar3 = eVar2;
                    cVar3 = cVar2;
                    z9 = z8;
                    j17 = j13;
                    j18 = j15;
                    i48 = i43;
                    lVar6 = lVar3;
                    j19 = j12;
                    zVar3 = zVar2;
                    jVar3 = jVar2;
                    i49 = i45;
                    j20 = j14;
                    lVar7 = lVar4;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new b0(str, oVar3, j19, j17, jVar3, lVar6, eVar3, j20, lVar7, kVar3, j18, i48, z9, i47, i49, cVar3, zVar3, i12, i13, i14);
            }
            i37 |= 3072;
            i41 = i14 & 16384;
            if (i41 != 0) {
                if ((i13 & 57344) == 0) {
                    i37 |= d0Var.c(i11) ? 16384 : 8192;
                }
                i42 = i14 & 32768;
                if (i42 != 0) {
                    i37 |= 196608;
                } else if ((i13 & 458752) == 0) {
                    i37 |= d0Var.g(cVar) ? 131072 : 65536;
                }
                if ((i13 & 3670016) != 0) {
                    if ((i14 & 65536) == 0) {
                        i50 = 524288;
                    } else {
                        i50 = 524288;
                    }
                    i37 |= i50;
                }
                if ((i15 & 1533916891) != 306783378) {
                    d0Var.R();
                    if ((i12 & 1) != 0) {
                        if (i51 != 0) {
                            oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i16 != 0) {
                            j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        } else {
                            j12 = j5;
                        }
                        if (i18 != 0) {
                            j13 = w1.j.f9617c;
                        } else {
                            j13 = j9;
                        }
                        if (i20 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i22 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if (i24 != 0) {
                            eVar2 = null;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i26 != 0) {
                            j14 = w1.j.f9617c;
                        } else {
                            j14 = j10;
                        }
                        if (i28 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i30 == 0) {
                        }
                        if (i32 != 0) {
                            j15 = w1.j.f9617c;
                        } else {
                            j15 = j11;
                        }
                        if (i35 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i9;
                        }
                        if (i38 != 0) {
                            z8 = true;
                        } else {
                            z8 = z;
                        }
                        if (i40 != 0) {
                            i44 = Integer.MAX_VALUE;
                        } else {
                            i44 = i10;
                        }
                        if (i41 == 0) {
                        }
                        if (i42 != 0) {
                            cVar2 = a0.f712s;
                        } else {
                            cVar2 = cVar;
                        }
                        lVar5 = lVar4;
                        if ((i14 & 65536) != 0) {
                            i46 = i37 & (-3670017);
                            zVar2 = (k1.z) d0Var.k(f750a);
                            lVar4 = lVar5;
                        } else {
                            i46 = i37;
                            zVar2 = zVar;
                        }
                    } else {
                        if (i51 != 0) {
                            oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i16 != 0) {
                            j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        } else {
                            j12 = j5;
                        }
                        if (i18 != 0) {
                            j13 = w1.j.f9617c;
                        } else {
                            j13 = j9;
                        }
                        if (i20 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i22 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if (i24 != 0) {
                            eVar2 = null;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i26 != 0) {
                            j14 = w1.j.f9617c;
                        } else {
                            j14 = j10;
                        }
                        if (i28 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i30 == 0) {
                        }
                        if (i32 != 0) {
                            j15 = w1.j.f9617c;
                        } else {
                            j15 = j11;
                        }
                        if (i35 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i9;
                        }
                        if (i38 != 0) {
                            z8 = true;
                        } else {
                            z8 = z;
                        }
                        if (i40 != 0) {
                            i44 = Integer.MAX_VALUE;
                        } else {
                            i44 = i10;
                        }
                        if (i41 == 0) {
                        }
                        if (i42 != 0) {
                            cVar2 = a0.f712s;
                        } else {
                            cVar2 = cVar;
                        }
                        lVar5 = lVar4;
                        if ((i14 & 65536) != 0) {
                            i46 = i37 & (-3670017);
                            zVar2 = (k1.z) d0Var.k(f750a);
                            lVar4 = lVar5;
                        } else {
                            i46 = i37;
                            zVar2 = zVar;
                        }
                    }
                    d0Var.r();
                    d0Var.U(79582822);
                    j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    if (j12 != j16) {
                        jA = j12;
                    } else {
                        jA = zVar2.f5893a.f5852a.a();
                        if (jA == j16) {
                            jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                        }
                    }
                    d0Var.q(false);
                    int i5112 = i46 << 9;
                    recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i5112 & 57344) | (i5112 & 458752) | (i5112 & 3670016) | (i5112 & 29360128), 0);
                    oVar3 = oVar2;
                    kVar3 = kVar2;
                    i47 = i44;
                    eVar3 = eVar2;
                    cVar3 = cVar2;
                    z9 = z8;
                    j17 = j13;
                    j18 = j15;
                    i48 = i43;
                    lVar6 = lVar3;
                    j19 = j12;
                    zVar3 = zVar2;
                    jVar3 = jVar2;
                    i49 = i45;
                    j20 = j14;
                    lVar7 = lVar4;
                } else {
                    d0Var.R();
                    if ((i12 & 1) != 0) {
                        if (i51 != 0) {
                            oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i16 != 0) {
                            j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        } else {
                            j12 = j5;
                        }
                        if (i18 != 0) {
                            j13 = w1.j.f9617c;
                        } else {
                            j13 = j9;
                        }
                        if (i20 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i22 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if (i24 != 0) {
                            eVar2 = null;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i26 != 0) {
                            j14 = w1.j.f9617c;
                        } else {
                            j14 = j10;
                        }
                        if (i28 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i30 == 0) {
                        }
                        if (i32 != 0) {
                            j15 = w1.j.f9617c;
                        } else {
                            j15 = j11;
                        }
                        if (i35 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i9;
                        }
                        if (i38 != 0) {
                            z8 = true;
                        } else {
                            z8 = z;
                        }
                        if (i40 != 0) {
                            i44 = Integer.MAX_VALUE;
                        } else {
                            i44 = i10;
                        }
                        if (i41 == 0) {
                        }
                        if (i42 != 0) {
                            cVar2 = a0.f712s;
                        } else {
                            cVar2 = cVar;
                        }
                        lVar5 = lVar4;
                        if ((i14 & 65536) != 0) {
                            i46 = i37 & (-3670017);
                            zVar2 = (k1.z) d0Var.k(f750a);
                            lVar4 = lVar5;
                        } else {
                            i46 = i37;
                            zVar2 = zVar;
                        }
                    } else {
                        if (i51 != 0) {
                            oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i16 != 0) {
                            j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        } else {
                            j12 = j5;
                        }
                        if (i18 != 0) {
                            j13 = w1.j.f9617c;
                        } else {
                            j13 = j9;
                        }
                        if (i20 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i22 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if (i24 != 0) {
                            eVar2 = null;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i26 != 0) {
                            j14 = w1.j.f9617c;
                        } else {
                            j14 = j10;
                        }
                        if (i28 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i30 == 0) {
                        }
                        if (i32 != 0) {
                            j15 = w1.j.f9617c;
                        } else {
                            j15 = j11;
                        }
                        if (i35 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i9;
                        }
                        if (i38 != 0) {
                            z8 = true;
                        } else {
                            z8 = z;
                        }
                        if (i40 != 0) {
                            i44 = Integer.MAX_VALUE;
                        } else {
                            i44 = i10;
                        }
                        if (i41 == 0) {
                        }
                        if (i42 != 0) {
                            cVar2 = a0.f712s;
                        } else {
                            cVar2 = cVar;
                        }
                        lVar5 = lVar4;
                        if ((i14 & 65536) != 0) {
                            i46 = i37 & (-3670017);
                            zVar2 = (k1.z) d0Var.k(f750a);
                            lVar4 = lVar5;
                        } else {
                            i46 = i37;
                            zVar2 = zVar;
                        }
                    }
                    d0Var.r();
                    d0Var.U(79582822);
                    j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    if (j12 != j16) {
                        jA = j12;
                    } else {
                        jA = zVar2.f5893a.f5852a.a();
                        if (jA == j16) {
                            jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                        }
                    }
                    d0Var.q(false);
                    int i5113 = i46 << 9;
                    recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i5113 & 57344) | (i5113 & 458752) | (i5113 & 3670016) | (i5113 & 29360128), 0);
                    oVar3 = oVar2;
                    kVar3 = kVar2;
                    i47 = i44;
                    eVar3 = eVar2;
                    cVar3 = cVar2;
                    z9 = z8;
                    j17 = j13;
                    j18 = j15;
                    i48 = i43;
                    lVar6 = lVar3;
                    j19 = j12;
                    zVar3 = zVar2;
                    jVar3 = jVar2;
                    i49 = i45;
                    j20 = j14;
                    lVar7 = lVar4;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new b0(str, oVar3, j19, j17, jVar3, lVar6, eVar3, j20, lVar7, kVar3, j18, i48, z9, i47, i49, cVar3, zVar3, i12, i13, i14);
            }
            i37 |= 24576;
            i42 = i14 & 32768;
            if (i42 != 0) {
                i37 |= 196608;
            } else if ((i13 & 458752) == 0) {
                i37 |= d0Var.g(cVar) ? 131072 : 65536;
            }
            if ((i13 & 3670016) != 0) {
                if ((i14 & 65536) == 0) {
                    i50 = 524288;
                } else {
                    i50 = 524288;
                }
                i37 |= i50;
            }
            if ((i15 & 1533916891) != 306783378) {
                d0Var.R();
                if ((i12 & 1) != 0) {
                    if (i51 != 0) {
                        oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i16 != 0) {
                        j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    } else {
                        j12 = j5;
                    }
                    if (i18 != 0) {
                        j13 = w1.j.f9617c;
                    } else {
                        j13 = j9;
                    }
                    if (i20 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i22 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if (i24 != 0) {
                        eVar2 = null;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i26 != 0) {
                        j14 = w1.j.f9617c;
                    } else {
                        j14 = j10;
                    }
                    if (i28 != 0) {
                        lVar4 = null;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i30 == 0) {
                    }
                    if (i32 != 0) {
                        j15 = w1.j.f9617c;
                    } else {
                        j15 = j11;
                    }
                    if (i35 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i9;
                    }
                    if (i38 != 0) {
                        z8 = true;
                    } else {
                        z8 = z;
                    }
                    if (i40 != 0) {
                        i44 = Integer.MAX_VALUE;
                    } else {
                        i44 = i10;
                    }
                    if (i41 == 0) {
                    }
                    if (i42 != 0) {
                        cVar2 = a0.f712s;
                    } else {
                        cVar2 = cVar;
                    }
                    lVar5 = lVar4;
                    if ((i14 & 65536) != 0) {
                        i46 = i37 & (-3670017);
                        zVar2 = (k1.z) d0Var.k(f750a);
                        lVar4 = lVar5;
                    } else {
                        i46 = i37;
                        zVar2 = zVar;
                    }
                } else {
                    if (i51 != 0) {
                        oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i16 != 0) {
                        j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    } else {
                        j12 = j5;
                    }
                    if (i18 != 0) {
                        j13 = w1.j.f9617c;
                    } else {
                        j13 = j9;
                    }
                    if (i20 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i22 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if (i24 != 0) {
                        eVar2 = null;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i26 != 0) {
                        j14 = w1.j.f9617c;
                    } else {
                        j14 = j10;
                    }
                    if (i28 != 0) {
                        lVar4 = null;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i30 == 0) {
                    }
                    if (i32 != 0) {
                        j15 = w1.j.f9617c;
                    } else {
                        j15 = j11;
                    }
                    if (i35 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i9;
                    }
                    if (i38 != 0) {
                        z8 = true;
                    } else {
                        z8 = z;
                    }
                    if (i40 != 0) {
                        i44 = Integer.MAX_VALUE;
                    } else {
                        i44 = i10;
                    }
                    if (i41 == 0) {
                    }
                    if (i42 != 0) {
                        cVar2 = a0.f712s;
                    } else {
                        cVar2 = cVar;
                    }
                    lVar5 = lVar4;
                    if ((i14 & 65536) != 0) {
                        i46 = i37 & (-3670017);
                        zVar2 = (k1.z) d0Var.k(f750a);
                        lVar4 = lVar5;
                    } else {
                        i46 = i37;
                        zVar2 = zVar;
                    }
                }
                d0Var.r();
                d0Var.U(79582822);
                j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                if (j12 != j16) {
                    jA = j12;
                } else {
                    jA = zVar2.f5893a.f5852a.a();
                    if (jA == j16) {
                        jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                    }
                }
                d0Var.q(false);
                int i5114 = i46 << 9;
                recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i5114 & 57344) | (i5114 & 458752) | (i5114 & 3670016) | (i5114 & 29360128), 0);
                oVar3 = oVar2;
                kVar3 = kVar2;
                i47 = i44;
                eVar3 = eVar2;
                cVar3 = cVar2;
                z9 = z8;
                j17 = j13;
                j18 = j15;
                i48 = i43;
                lVar6 = lVar3;
                j19 = j12;
                zVar3 = zVar2;
                jVar3 = jVar2;
                i49 = i45;
                j20 = j14;
                lVar7 = lVar4;
            } else {
                d0Var.R();
                if ((i12 & 1) != 0) {
                    if (i51 != 0) {
                        oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i16 != 0) {
                        j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    } else {
                        j12 = j5;
                    }
                    if (i18 != 0) {
                        j13 = w1.j.f9617c;
                    } else {
                        j13 = j9;
                    }
                    if (i20 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i22 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if (i24 != 0) {
                        eVar2 = null;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i26 != 0) {
                        j14 = w1.j.f9617c;
                    } else {
                        j14 = j10;
                    }
                    if (i28 != 0) {
                        lVar4 = null;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i30 == 0) {
                    }
                    if (i32 != 0) {
                        j15 = w1.j.f9617c;
                    } else {
                        j15 = j11;
                    }
                    if (i35 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i9;
                    }
                    if (i38 != 0) {
                        z8 = true;
                    } else {
                        z8 = z;
                    }
                    if (i40 != 0) {
                        i44 = Integer.MAX_VALUE;
                    } else {
                        i44 = i10;
                    }
                    if (i41 == 0) {
                    }
                    if (i42 != 0) {
                        cVar2 = a0.f712s;
                    } else {
                        cVar2 = cVar;
                    }
                    lVar5 = lVar4;
                    if ((i14 & 65536) != 0) {
                        i46 = i37 & (-3670017);
                        zVar2 = (k1.z) d0Var.k(f750a);
                        lVar4 = lVar5;
                    } else {
                        i46 = i37;
                        zVar2 = zVar;
                    }
                } else {
                    if (i51 != 0) {
                        oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i16 != 0) {
                        j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    } else {
                        j12 = j5;
                    }
                    if (i18 != 0) {
                        j13 = w1.j.f9617c;
                    } else {
                        j13 = j9;
                    }
                    if (i20 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i22 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if (i24 != 0) {
                        eVar2 = null;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i26 != 0) {
                        j14 = w1.j.f9617c;
                    } else {
                        j14 = j10;
                    }
                    if (i28 != 0) {
                        lVar4 = null;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i30 == 0) {
                    }
                    if (i32 != 0) {
                        j15 = w1.j.f9617c;
                    } else {
                        j15 = j11;
                    }
                    if (i35 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i9;
                    }
                    if (i38 != 0) {
                        z8 = true;
                    } else {
                        z8 = z;
                    }
                    if (i40 != 0) {
                        i44 = Integer.MAX_VALUE;
                    } else {
                        i44 = i10;
                    }
                    if (i41 == 0) {
                    }
                    if (i42 != 0) {
                        cVar2 = a0.f712s;
                    } else {
                        cVar2 = cVar;
                    }
                    lVar5 = lVar4;
                    if ((i14 & 65536) != 0) {
                        i46 = i37 & (-3670017);
                        zVar2 = (k1.z) d0Var.k(f750a);
                        lVar4 = lVar5;
                    } else {
                        i46 = i37;
                        zVar2 = zVar;
                    }
                }
                d0Var.r();
                d0Var.U(79582822);
                j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                if (j12 != j16) {
                    jA = j12;
                } else {
                    jA = zVar2.f5893a.f5852a.a();
                    if (jA == j16) {
                        jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                    }
                }
                d0Var.q(false);
                int i5115 = i46 << 9;
                recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i5115 & 57344) | (i5115 & 458752) | (i5115 & 3670016) | (i5115 & 29360128), 0);
                oVar3 = oVar2;
                kVar3 = kVar2;
                i47 = i44;
                eVar3 = eVar2;
                cVar3 = cVar2;
                z9 = z8;
                j17 = j13;
                j18 = j15;
                i48 = i43;
                lVar6 = lVar3;
                j19 = j12;
                zVar3 = zVar2;
                jVar3 = jVar2;
                i49 = i45;
                j20 = j14;
                lVar7 = lVar4;
            }
            u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new b0(str, oVar3, j19, j17, jVar3, lVar6, eVar3, j20, lVar7, kVar3, j18, i48, z9, i47, i49, cVar3, zVar3, i12, i13, i14);
        }
        i37 |= 384;
        i40 = i14 & 8192;
        if (i40 != 0) {
            if ((i13 & 7168) == 0) {
                i37 |= d0Var.c(i10) ? 2048 : 1024;
            }
            i41 = i14 & 16384;
            if (i41 != 0) {
                if ((i13 & 57344) == 0) {
                    i37 |= d0Var.c(i11) ? 16384 : 8192;
                }
                i42 = i14 & 32768;
                if (i42 != 0) {
                    i37 |= 196608;
                } else if ((i13 & 458752) == 0) {
                    i37 |= d0Var.g(cVar) ? 131072 : 65536;
                }
                if ((i13 & 3670016) != 0) {
                    if ((i14 & 65536) == 0) {
                        i50 = 524288;
                    } else {
                        i50 = 524288;
                    }
                    i37 |= i50;
                }
                if ((i15 & 1533916891) != 306783378) {
                    d0Var.R();
                    if ((i12 & 1) != 0) {
                        if (i51 != 0) {
                            oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i16 != 0) {
                            j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        } else {
                            j12 = j5;
                        }
                        if (i18 != 0) {
                            j13 = w1.j.f9617c;
                        } else {
                            j13 = j9;
                        }
                        if (i20 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i22 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if (i24 != 0) {
                            eVar2 = null;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i26 != 0) {
                            j14 = w1.j.f9617c;
                        } else {
                            j14 = j10;
                        }
                        if (i28 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i30 == 0) {
                        }
                        if (i32 != 0) {
                            j15 = w1.j.f9617c;
                        } else {
                            j15 = j11;
                        }
                        if (i35 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i9;
                        }
                        if (i38 != 0) {
                            z8 = true;
                        } else {
                            z8 = z;
                        }
                        if (i40 != 0) {
                            i44 = Integer.MAX_VALUE;
                        } else {
                            i44 = i10;
                        }
                        if (i41 == 0) {
                        }
                        if (i42 != 0) {
                            cVar2 = a0.f712s;
                        } else {
                            cVar2 = cVar;
                        }
                        lVar5 = lVar4;
                        if ((i14 & 65536) != 0) {
                            i46 = i37 & (-3670017);
                            zVar2 = (k1.z) d0Var.k(f750a);
                            lVar4 = lVar5;
                        } else {
                            i46 = i37;
                            zVar2 = zVar;
                        }
                    } else {
                        if (i51 != 0) {
                            oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i16 != 0) {
                            j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        } else {
                            j12 = j5;
                        }
                        if (i18 != 0) {
                            j13 = w1.j.f9617c;
                        } else {
                            j13 = j9;
                        }
                        if (i20 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i22 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if (i24 != 0) {
                            eVar2 = null;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i26 != 0) {
                            j14 = w1.j.f9617c;
                        } else {
                            j14 = j10;
                        }
                        if (i28 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i30 == 0) {
                        }
                        if (i32 != 0) {
                            j15 = w1.j.f9617c;
                        } else {
                            j15 = j11;
                        }
                        if (i35 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i9;
                        }
                        if (i38 != 0) {
                            z8 = true;
                        } else {
                            z8 = z;
                        }
                        if (i40 != 0) {
                            i44 = Integer.MAX_VALUE;
                        } else {
                            i44 = i10;
                        }
                        if (i41 == 0) {
                        }
                        if (i42 != 0) {
                            cVar2 = a0.f712s;
                        } else {
                            cVar2 = cVar;
                        }
                        lVar5 = lVar4;
                        if ((i14 & 65536) != 0) {
                            i46 = i37 & (-3670017);
                            zVar2 = (k1.z) d0Var.k(f750a);
                            lVar4 = lVar5;
                        } else {
                            i46 = i37;
                            zVar2 = zVar;
                        }
                    }
                    d0Var.r();
                    d0Var.U(79582822);
                    j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    if (j12 != j16) {
                        jA = j12;
                    } else {
                        jA = zVar2.f5893a.f5852a.a();
                        if (jA == j16) {
                            jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                        }
                    }
                    d0Var.q(false);
                    int i5116 = i46 << 9;
                    recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i5116 & 57344) | (i5116 & 458752) | (i5116 & 3670016) | (i5116 & 29360128), 0);
                    oVar3 = oVar2;
                    kVar3 = kVar2;
                    i47 = i44;
                    eVar3 = eVar2;
                    cVar3 = cVar2;
                    z9 = z8;
                    j17 = j13;
                    j18 = j15;
                    i48 = i43;
                    lVar6 = lVar3;
                    j19 = j12;
                    zVar3 = zVar2;
                    jVar3 = jVar2;
                    i49 = i45;
                    j20 = j14;
                    lVar7 = lVar4;
                } else {
                    d0Var.R();
                    if ((i12 & 1) != 0) {
                        if (i51 != 0) {
                            oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i16 != 0) {
                            j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        } else {
                            j12 = j5;
                        }
                        if (i18 != 0) {
                            j13 = w1.j.f9617c;
                        } else {
                            j13 = j9;
                        }
                        if (i20 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i22 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if (i24 != 0) {
                            eVar2 = null;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i26 != 0) {
                            j14 = w1.j.f9617c;
                        } else {
                            j14 = j10;
                        }
                        if (i28 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i30 == 0) {
                        }
                        if (i32 != 0) {
                            j15 = w1.j.f9617c;
                        } else {
                            j15 = j11;
                        }
                        if (i35 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i9;
                        }
                        if (i38 != 0) {
                            z8 = true;
                        } else {
                            z8 = z;
                        }
                        if (i40 != 0) {
                            i44 = Integer.MAX_VALUE;
                        } else {
                            i44 = i10;
                        }
                        if (i41 == 0) {
                        }
                        if (i42 != 0) {
                            cVar2 = a0.f712s;
                        } else {
                            cVar2 = cVar;
                        }
                        lVar5 = lVar4;
                        if ((i14 & 65536) != 0) {
                            i46 = i37 & (-3670017);
                            zVar2 = (k1.z) d0Var.k(f750a);
                            lVar4 = lVar5;
                        } else {
                            i46 = i37;
                            zVar2 = zVar;
                        }
                    } else {
                        if (i51 != 0) {
                            oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar2 = oVar;
                        }
                        if (i16 != 0) {
                            j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                        } else {
                            j12 = j5;
                        }
                        if (i18 != 0) {
                            j13 = w1.j.f9617c;
                        } else {
                            j13 = j9;
                        }
                        if (i20 != 0) {
                            jVar2 = null;
                        } else {
                            jVar2 = jVar;
                        }
                        if (i22 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if (i24 != 0) {
                            eVar2 = null;
                        } else {
                            eVar2 = eVar;
                        }
                        if (i26 != 0) {
                            j14 = w1.j.f9617c;
                        } else {
                            j14 = j10;
                        }
                        if (i28 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i30 == 0) {
                        }
                        if (i32 != 0) {
                            j15 = w1.j.f9617c;
                        } else {
                            j15 = j11;
                        }
                        if (i35 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i9;
                        }
                        if (i38 != 0) {
                            z8 = true;
                        } else {
                            z8 = z;
                        }
                        if (i40 != 0) {
                            i44 = Integer.MAX_VALUE;
                        } else {
                            i44 = i10;
                        }
                        if (i41 == 0) {
                        }
                        if (i42 != 0) {
                            cVar2 = a0.f712s;
                        } else {
                            cVar2 = cVar;
                        }
                        lVar5 = lVar4;
                        if ((i14 & 65536) != 0) {
                            i46 = i37 & (-3670017);
                            zVar2 = (k1.z) d0Var.k(f750a);
                            lVar4 = lVar5;
                        } else {
                            i46 = i37;
                            zVar2 = zVar;
                        }
                    }
                    d0Var.r();
                    d0Var.U(79582822);
                    j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    if (j12 != j16) {
                        jA = j12;
                    } else {
                        jA = zVar2.f5893a.f5852a.a();
                        if (jA == j16) {
                            jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                        }
                    }
                    d0Var.q(false);
                    int i5117 = i46 << 9;
                    recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i5117 & 57344) | (i5117 & 458752) | (i5117 & 3670016) | (i5117 & 29360128), 0);
                    oVar3 = oVar2;
                    kVar3 = kVar2;
                    i47 = i44;
                    eVar3 = eVar2;
                    cVar3 = cVar2;
                    z9 = z8;
                    j17 = j13;
                    j18 = j15;
                    i48 = i43;
                    lVar6 = lVar3;
                    j19 = j12;
                    zVar3 = zVar2;
                    jVar3 = jVar2;
                    i49 = i45;
                    j20 = j14;
                    lVar7 = lVar4;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new b0(str, oVar3, j19, j17, jVar3, lVar6, eVar3, j20, lVar7, kVar3, j18, i48, z9, i47, i49, cVar3, zVar3, i12, i13, i14);
            }
            i37 |= 24576;
            i42 = i14 & 32768;
            if (i42 != 0) {
                i37 |= 196608;
            } else if ((i13 & 458752) == 0) {
                i37 |= d0Var.g(cVar) ? 131072 : 65536;
            }
            if ((i13 & 3670016) != 0) {
                if ((i14 & 65536) == 0) {
                    i50 = 524288;
                } else {
                    i50 = 524288;
                }
                i37 |= i50;
            }
            if ((i15 & 1533916891) != 306783378) {
                d0Var.R();
                if ((i12 & 1) != 0) {
                    if (i51 != 0) {
                        oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i16 != 0) {
                        j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    } else {
                        j12 = j5;
                    }
                    if (i18 != 0) {
                        j13 = w1.j.f9617c;
                    } else {
                        j13 = j9;
                    }
                    if (i20 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i22 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if (i24 != 0) {
                        eVar2 = null;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i26 != 0) {
                        j14 = w1.j.f9617c;
                    } else {
                        j14 = j10;
                    }
                    if (i28 != 0) {
                        lVar4 = null;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i30 == 0) {
                    }
                    if (i32 != 0) {
                        j15 = w1.j.f9617c;
                    } else {
                        j15 = j11;
                    }
                    if (i35 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i9;
                    }
                    if (i38 != 0) {
                        z8 = true;
                    } else {
                        z8 = z;
                    }
                    if (i40 != 0) {
                        i44 = Integer.MAX_VALUE;
                    } else {
                        i44 = i10;
                    }
                    if (i41 == 0) {
                    }
                    if (i42 != 0) {
                        cVar2 = a0.f712s;
                    } else {
                        cVar2 = cVar;
                    }
                    lVar5 = lVar4;
                    if ((i14 & 65536) != 0) {
                        i46 = i37 & (-3670017);
                        zVar2 = (k1.z) d0Var.k(f750a);
                        lVar4 = lVar5;
                    } else {
                        i46 = i37;
                        zVar2 = zVar;
                    }
                } else {
                    if (i51 != 0) {
                        oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i16 != 0) {
                        j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    } else {
                        j12 = j5;
                    }
                    if (i18 != 0) {
                        j13 = w1.j.f9617c;
                    } else {
                        j13 = j9;
                    }
                    if (i20 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i22 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if (i24 != 0) {
                        eVar2 = null;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i26 != 0) {
                        j14 = w1.j.f9617c;
                    } else {
                        j14 = j10;
                    }
                    if (i28 != 0) {
                        lVar4 = null;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i30 == 0) {
                    }
                    if (i32 != 0) {
                        j15 = w1.j.f9617c;
                    } else {
                        j15 = j11;
                    }
                    if (i35 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i9;
                    }
                    if (i38 != 0) {
                        z8 = true;
                    } else {
                        z8 = z;
                    }
                    if (i40 != 0) {
                        i44 = Integer.MAX_VALUE;
                    } else {
                        i44 = i10;
                    }
                    if (i41 == 0) {
                    }
                    if (i42 != 0) {
                        cVar2 = a0.f712s;
                    } else {
                        cVar2 = cVar;
                    }
                    lVar5 = lVar4;
                    if ((i14 & 65536) != 0) {
                        i46 = i37 & (-3670017);
                        zVar2 = (k1.z) d0Var.k(f750a);
                        lVar4 = lVar5;
                    } else {
                        i46 = i37;
                        zVar2 = zVar;
                    }
                }
                d0Var.r();
                d0Var.U(79582822);
                j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                if (j12 != j16) {
                    jA = j12;
                } else {
                    jA = zVar2.f5893a.f5852a.a();
                    if (jA == j16) {
                        jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                    }
                }
                d0Var.q(false);
                int i5118 = i46 << 9;
                recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i5118 & 57344) | (i5118 & 458752) | (i5118 & 3670016) | (i5118 & 29360128), 0);
                oVar3 = oVar2;
                kVar3 = kVar2;
                i47 = i44;
                eVar3 = eVar2;
                cVar3 = cVar2;
                z9 = z8;
                j17 = j13;
                j18 = j15;
                i48 = i43;
                lVar6 = lVar3;
                j19 = j12;
                zVar3 = zVar2;
                jVar3 = jVar2;
                i49 = i45;
                j20 = j14;
                lVar7 = lVar4;
            } else {
                d0Var.R();
                if ((i12 & 1) != 0) {
                    if (i51 != 0) {
                        oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i16 != 0) {
                        j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    } else {
                        j12 = j5;
                    }
                    if (i18 != 0) {
                        j13 = w1.j.f9617c;
                    } else {
                        j13 = j9;
                    }
                    if (i20 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i22 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if (i24 != 0) {
                        eVar2 = null;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i26 != 0) {
                        j14 = w1.j.f9617c;
                    } else {
                        j14 = j10;
                    }
                    if (i28 != 0) {
                        lVar4 = null;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i30 == 0) {
                    }
                    if (i32 != 0) {
                        j15 = w1.j.f9617c;
                    } else {
                        j15 = j11;
                    }
                    if (i35 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i9;
                    }
                    if (i38 != 0) {
                        z8 = true;
                    } else {
                        z8 = z;
                    }
                    if (i40 != 0) {
                        i44 = Integer.MAX_VALUE;
                    } else {
                        i44 = i10;
                    }
                    if (i41 == 0) {
                    }
                    if (i42 != 0) {
                        cVar2 = a0.f712s;
                    } else {
                        cVar2 = cVar;
                    }
                    lVar5 = lVar4;
                    if ((i14 & 65536) != 0) {
                        i46 = i37 & (-3670017);
                        zVar2 = (k1.z) d0Var.k(f750a);
                        lVar4 = lVar5;
                    } else {
                        i46 = i37;
                        zVar2 = zVar;
                    }
                } else {
                    if (i51 != 0) {
                        oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i16 != 0) {
                        j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    } else {
                        j12 = j5;
                    }
                    if (i18 != 0) {
                        j13 = w1.j.f9617c;
                    } else {
                        j13 = j9;
                    }
                    if (i20 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i22 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if (i24 != 0) {
                        eVar2 = null;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i26 != 0) {
                        j14 = w1.j.f9617c;
                    } else {
                        j14 = j10;
                    }
                    if (i28 != 0) {
                        lVar4 = null;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i30 == 0) {
                    }
                    if (i32 != 0) {
                        j15 = w1.j.f9617c;
                    } else {
                        j15 = j11;
                    }
                    if (i35 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i9;
                    }
                    if (i38 != 0) {
                        z8 = true;
                    } else {
                        z8 = z;
                    }
                    if (i40 != 0) {
                        i44 = Integer.MAX_VALUE;
                    } else {
                        i44 = i10;
                    }
                    if (i41 == 0) {
                    }
                    if (i42 != 0) {
                        cVar2 = a0.f712s;
                    } else {
                        cVar2 = cVar;
                    }
                    lVar5 = lVar4;
                    if ((i14 & 65536) != 0) {
                        i46 = i37 & (-3670017);
                        zVar2 = (k1.z) d0Var.k(f750a);
                        lVar4 = lVar5;
                    } else {
                        i46 = i37;
                        zVar2 = zVar;
                    }
                }
                d0Var.r();
                d0Var.U(79582822);
                j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                if (j12 != j16) {
                    jA = j12;
                } else {
                    jA = zVar2.f5893a.f5852a.a();
                    if (jA == j16) {
                        jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                    }
                }
                d0Var.q(false);
                int i5119 = i46 << 9;
                recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i5119 & 57344) | (i5119 & 458752) | (i5119 & 3670016) | (i5119 & 29360128), 0);
                oVar3 = oVar2;
                kVar3 = kVar2;
                i47 = i44;
                eVar3 = eVar2;
                cVar3 = cVar2;
                z9 = z8;
                j17 = j13;
                j18 = j15;
                i48 = i43;
                lVar6 = lVar3;
                j19 = j12;
                zVar3 = zVar2;
                jVar3 = jVar2;
                i49 = i45;
                j20 = j14;
                lVar7 = lVar4;
            }
            u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new b0(str, oVar3, j19, j17, jVar3, lVar6, eVar3, j20, lVar7, kVar3, j18, i48, z9, i47, i49, cVar3, zVar3, i12, i13, i14);
        }
        i37 |= 3072;
        i41 = i14 & 16384;
        if (i41 != 0) {
            if ((i13 & 57344) == 0) {
                i37 |= d0Var.c(i11) ? 16384 : 8192;
            }
            i42 = i14 & 32768;
            if (i42 != 0) {
                i37 |= 196608;
            } else if ((i13 & 458752) == 0) {
                i37 |= d0Var.g(cVar) ? 131072 : 65536;
            }
            if ((i13 & 3670016) != 0) {
                if ((i14 & 65536) == 0) {
                    i50 = 524288;
                } else {
                    i50 = 524288;
                }
                i37 |= i50;
            }
            if ((i15 & 1533916891) != 306783378) {
                d0Var.R();
                if ((i12 & 1) != 0) {
                    if (i51 != 0) {
                        oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i16 != 0) {
                        j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    } else {
                        j12 = j5;
                    }
                    if (i18 != 0) {
                        j13 = w1.j.f9617c;
                    } else {
                        j13 = j9;
                    }
                    if (i20 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i22 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if (i24 != 0) {
                        eVar2 = null;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i26 != 0) {
                        j14 = w1.j.f9617c;
                    } else {
                        j14 = j10;
                    }
                    if (i28 != 0) {
                        lVar4 = null;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i30 == 0) {
                    }
                    if (i32 != 0) {
                        j15 = w1.j.f9617c;
                    } else {
                        j15 = j11;
                    }
                    if (i35 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i9;
                    }
                    if (i38 != 0) {
                        z8 = true;
                    } else {
                        z8 = z;
                    }
                    if (i40 != 0) {
                        i44 = Integer.MAX_VALUE;
                    } else {
                        i44 = i10;
                    }
                    if (i41 == 0) {
                    }
                    if (i42 != 0) {
                        cVar2 = a0.f712s;
                    } else {
                        cVar2 = cVar;
                    }
                    lVar5 = lVar4;
                    if ((i14 & 65536) != 0) {
                        i46 = i37 & (-3670017);
                        zVar2 = (k1.z) d0Var.k(f750a);
                        lVar4 = lVar5;
                    } else {
                        i46 = i37;
                        zVar2 = zVar;
                    }
                } else {
                    if (i51 != 0) {
                        oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i16 != 0) {
                        j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    } else {
                        j12 = j5;
                    }
                    if (i18 != 0) {
                        j13 = w1.j.f9617c;
                    } else {
                        j13 = j9;
                    }
                    if (i20 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i22 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if (i24 != 0) {
                        eVar2 = null;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i26 != 0) {
                        j14 = w1.j.f9617c;
                    } else {
                        j14 = j10;
                    }
                    if (i28 != 0) {
                        lVar4 = null;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i30 == 0) {
                    }
                    if (i32 != 0) {
                        j15 = w1.j.f9617c;
                    } else {
                        j15 = j11;
                    }
                    if (i35 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i9;
                    }
                    if (i38 != 0) {
                        z8 = true;
                    } else {
                        z8 = z;
                    }
                    if (i40 != 0) {
                        i44 = Integer.MAX_VALUE;
                    } else {
                        i44 = i10;
                    }
                    if (i41 == 0) {
                    }
                    if (i42 != 0) {
                        cVar2 = a0.f712s;
                    } else {
                        cVar2 = cVar;
                    }
                    lVar5 = lVar4;
                    if ((i14 & 65536) != 0) {
                        i46 = i37 & (-3670017);
                        zVar2 = (k1.z) d0Var.k(f750a);
                        lVar4 = lVar5;
                    } else {
                        i46 = i37;
                        zVar2 = zVar;
                    }
                }
                d0Var.r();
                d0Var.U(79582822);
                j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                if (j12 != j16) {
                    jA = j12;
                } else {
                    jA = zVar2.f5893a.f5852a.a();
                    if (jA == j16) {
                        jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                    }
                }
                d0Var.q(false);
                int i51110 = i46 << 9;
                recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i51110 & 57344) | (i51110 & 458752) | (i51110 & 3670016) | (i51110 & 29360128), 0);
                oVar3 = oVar2;
                kVar3 = kVar2;
                i47 = i44;
                eVar3 = eVar2;
                cVar3 = cVar2;
                z9 = z8;
                j17 = j13;
                j18 = j15;
                i48 = i43;
                lVar6 = lVar3;
                j19 = j12;
                zVar3 = zVar2;
                jVar3 = jVar2;
                i49 = i45;
                j20 = j14;
                lVar7 = lVar4;
            } else {
                d0Var.R();
                if ((i12 & 1) != 0) {
                    if (i51 != 0) {
                        oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i16 != 0) {
                        j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    } else {
                        j12 = j5;
                    }
                    if (i18 != 0) {
                        j13 = w1.j.f9617c;
                    } else {
                        j13 = j9;
                    }
                    if (i20 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i22 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if (i24 != 0) {
                        eVar2 = null;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i26 != 0) {
                        j14 = w1.j.f9617c;
                    } else {
                        j14 = j10;
                    }
                    if (i28 != 0) {
                        lVar4 = null;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i30 == 0) {
                    }
                    if (i32 != 0) {
                        j15 = w1.j.f9617c;
                    } else {
                        j15 = j11;
                    }
                    if (i35 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i9;
                    }
                    if (i38 != 0) {
                        z8 = true;
                    } else {
                        z8 = z;
                    }
                    if (i40 != 0) {
                        i44 = Integer.MAX_VALUE;
                    } else {
                        i44 = i10;
                    }
                    if (i41 == 0) {
                    }
                    if (i42 != 0) {
                        cVar2 = a0.f712s;
                    } else {
                        cVar2 = cVar;
                    }
                    lVar5 = lVar4;
                    if ((i14 & 65536) != 0) {
                        i46 = i37 & (-3670017);
                        zVar2 = (k1.z) d0Var.k(f750a);
                        lVar4 = lVar5;
                    } else {
                        i46 = i37;
                        zVar2 = zVar;
                    }
                } else {
                    if (i51 != 0) {
                        oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar2 = oVar;
                    }
                    if (i16 != 0) {
                        j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                    } else {
                        j12 = j5;
                    }
                    if (i18 != 0) {
                        j13 = w1.j.f9617c;
                    } else {
                        j13 = j9;
                    }
                    if (i20 != 0) {
                        jVar2 = null;
                    } else {
                        jVar2 = jVar;
                    }
                    if (i22 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if (i24 != 0) {
                        eVar2 = null;
                    } else {
                        eVar2 = eVar;
                    }
                    if (i26 != 0) {
                        j14 = w1.j.f9617c;
                    } else {
                        j14 = j10;
                    }
                    if (i28 != 0) {
                        lVar4 = null;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i30 == 0) {
                    }
                    if (i32 != 0) {
                        j15 = w1.j.f9617c;
                    } else {
                        j15 = j11;
                    }
                    if (i35 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i9;
                    }
                    if (i38 != 0) {
                        z8 = true;
                    } else {
                        z8 = z;
                    }
                    if (i40 != 0) {
                        i44 = Integer.MAX_VALUE;
                    } else {
                        i44 = i10;
                    }
                    if (i41 == 0) {
                    }
                    if (i42 != 0) {
                        cVar2 = a0.f712s;
                    } else {
                        cVar2 = cVar;
                    }
                    lVar5 = lVar4;
                    if ((i14 & 65536) != 0) {
                        i46 = i37 & (-3670017);
                        zVar2 = (k1.z) d0Var.k(f750a);
                        lVar4 = lVar5;
                    } else {
                        i46 = i37;
                        zVar2 = zVar;
                    }
                }
                d0Var.r();
                d0Var.U(79582822);
                j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                if (j12 != j16) {
                    jA = j12;
                } else {
                    jA = zVar2.f5893a.f5852a.a();
                    if (jA == j16) {
                        jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                    }
                }
                d0Var.q(false);
                int i51111 = i46 << 9;
                recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i51111 & 57344) | (i51111 & 458752) | (i51111 & 3670016) | (i51111 & 29360128), 0);
                oVar3 = oVar2;
                kVar3 = kVar2;
                i47 = i44;
                eVar3 = eVar2;
                cVar3 = cVar2;
                z9 = z8;
                j17 = j13;
                j18 = j15;
                i48 = i43;
                lVar6 = lVar3;
                j19 = j12;
                zVar3 = zVar2;
                jVar3 = jVar2;
                i49 = i45;
                j20 = j14;
                lVar7 = lVar4;
            }
            u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new b0(str, oVar3, j19, j17, jVar3, lVar6, eVar3, j20, lVar7, kVar3, j18, i48, z9, i47, i49, cVar3, zVar3, i12, i13, i14);
        }
        i37 |= 24576;
        i42 = i14 & 32768;
        if (i42 != 0) {
            i37 |= 196608;
        } else if ((i13 & 458752) == 0) {
            i37 |= d0Var.g(cVar) ? 131072 : 65536;
        }
        if ((i13 & 3670016) != 0) {
            if ((i14 & 65536) == 0) {
                i50 = 524288;
            } else {
                i50 = 524288;
            }
            i37 |= i50;
        }
        if ((i15 & 1533916891) != 306783378) {
            d0Var.R();
            if ((i12 & 1) != 0) {
                if (i51 != 0) {
                    oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar2 = oVar;
                }
                if (i16 != 0) {
                    j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                } else {
                    j12 = j5;
                }
                if (i18 != 0) {
                    j13 = w1.j.f9617c;
                } else {
                    j13 = j9;
                }
                if (i20 != 0) {
                    jVar2 = null;
                } else {
                    jVar2 = jVar;
                }
                if (i22 != 0) {
                    lVar3 = null;
                } else {
                    lVar3 = lVar;
                }
                if (i24 != 0) {
                    eVar2 = null;
                } else {
                    eVar2 = eVar;
                }
                if (i26 != 0) {
                    j14 = w1.j.f9617c;
                } else {
                    j14 = j10;
                }
                if (i28 != 0) {
                    lVar4 = null;
                } else {
                    lVar4 = lVar2;
                }
                if (i30 == 0) {
                }
                if (i32 != 0) {
                    j15 = w1.j.f9617c;
                } else {
                    j15 = j11;
                }
                if (i35 != 0) {
                    i43 = 1;
                } else {
                    i43 = i9;
                }
                if (i38 != 0) {
                    z8 = true;
                } else {
                    z8 = z;
                }
                if (i40 != 0) {
                    i44 = Integer.MAX_VALUE;
                } else {
                    i44 = i10;
                }
                if (i41 == 0) {
                }
                if (i42 != 0) {
                    cVar2 = a0.f712s;
                } else {
                    cVar2 = cVar;
                }
                lVar5 = lVar4;
                if ((i14 & 65536) != 0) {
                    i46 = i37 & (-3670017);
                    zVar2 = (k1.z) d0Var.k(f750a);
                    lVar4 = lVar5;
                } else {
                    i46 = i37;
                    zVar2 = zVar;
                }
            } else {
                if (i51 != 0) {
                    oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar2 = oVar;
                }
                if (i16 != 0) {
                    j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                } else {
                    j12 = j5;
                }
                if (i18 != 0) {
                    j13 = w1.j.f9617c;
                } else {
                    j13 = j9;
                }
                if (i20 != 0) {
                    jVar2 = null;
                } else {
                    jVar2 = jVar;
                }
                if (i22 != 0) {
                    lVar3 = null;
                } else {
                    lVar3 = lVar;
                }
                if (i24 != 0) {
                    eVar2 = null;
                } else {
                    eVar2 = eVar;
                }
                if (i26 != 0) {
                    j14 = w1.j.f9617c;
                } else {
                    j14 = j10;
                }
                if (i28 != 0) {
                    lVar4 = null;
                } else {
                    lVar4 = lVar2;
                }
                if (i30 == 0) {
                }
                if (i32 != 0) {
                    j15 = w1.j.f9617c;
                } else {
                    j15 = j11;
                }
                if (i35 != 0) {
                    i43 = 1;
                } else {
                    i43 = i9;
                }
                if (i38 != 0) {
                    z8 = true;
                } else {
                    z8 = z;
                }
                if (i40 != 0) {
                    i44 = Integer.MAX_VALUE;
                } else {
                    i44 = i10;
                }
                if (i41 == 0) {
                }
                if (i42 != 0) {
                    cVar2 = a0.f712s;
                } else {
                    cVar2 = cVar;
                }
                lVar5 = lVar4;
                if ((i14 & 65536) != 0) {
                    i46 = i37 & (-3670017);
                    zVar2 = (k1.z) d0Var.k(f750a);
                    lVar4 = lVar5;
                } else {
                    i46 = i37;
                    zVar2 = zVar;
                }
            }
            d0Var.r();
            d0Var.U(79582822);
            j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
            if (j12 != j16) {
                jA = j12;
            } else {
                jA = zVar2.f5893a.f5852a.a();
                if (jA == j16) {
                    jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                }
            }
            d0Var.q(false);
            int i51112 = i46 << 9;
            recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i51112 & 57344) | (i51112 & 458752) | (i51112 & 3670016) | (i51112 & 29360128), 0);
            oVar3 = oVar2;
            kVar3 = kVar2;
            i47 = i44;
            eVar3 = eVar2;
            cVar3 = cVar2;
            z9 = z8;
            j17 = j13;
            j18 = j15;
            i48 = i43;
            lVar6 = lVar3;
            j19 = j12;
            zVar3 = zVar2;
            jVar3 = jVar2;
            i49 = i45;
            j20 = j14;
            lVar7 = lVar4;
        } else {
            d0Var.R();
            if ((i12 & 1) != 0) {
                if (i51 != 0) {
                    oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar2 = oVar;
                }
                if (i16 != 0) {
                    j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                } else {
                    j12 = j5;
                }
                if (i18 != 0) {
                    j13 = w1.j.f9617c;
                } else {
                    j13 = j9;
                }
                if (i20 != 0) {
                    jVar2 = null;
                } else {
                    jVar2 = jVar;
                }
                if (i22 != 0) {
                    lVar3 = null;
                } else {
                    lVar3 = lVar;
                }
                if (i24 != 0) {
                    eVar2 = null;
                } else {
                    eVar2 = eVar;
                }
                if (i26 != 0) {
                    j14 = w1.j.f9617c;
                } else {
                    j14 = j10;
                }
                if (i28 != 0) {
                    lVar4 = null;
                } else {
                    lVar4 = lVar2;
                }
                if (i30 == 0) {
                }
                if (i32 != 0) {
                    j15 = w1.j.f9617c;
                } else {
                    j15 = j11;
                }
                if (i35 != 0) {
                    i43 = 1;
                } else {
                    i43 = i9;
                }
                if (i38 != 0) {
                    z8 = true;
                } else {
                    z8 = z;
                }
                if (i40 != 0) {
                    i44 = Integer.MAX_VALUE;
                } else {
                    i44 = i10;
                }
                if (i41 == 0) {
                }
                if (i42 != 0) {
                    cVar2 = a0.f712s;
                } else {
                    cVar2 = cVar;
                }
                lVar5 = lVar4;
                if ((i14 & 65536) != 0) {
                    i46 = i37 & (-3670017);
                    zVar2 = (k1.z) d0Var.k(f750a);
                    lVar4 = lVar5;
                } else {
                    i46 = i37;
                    zVar2 = zVar;
                }
            } else {
                if (i51 != 0) {
                    oVar2 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar2 = oVar;
                }
                if (i16 != 0) {
                    j12 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
                } else {
                    j12 = j5;
                }
                if (i18 != 0) {
                    j13 = w1.j.f9617c;
                } else {
                    j13 = j9;
                }
                if (i20 != 0) {
                    jVar2 = null;
                } else {
                    jVar2 = jVar;
                }
                if (i22 != 0) {
                    lVar3 = null;
                } else {
                    lVar3 = lVar;
                }
                if (i24 != 0) {
                    eVar2 = null;
                } else {
                    eVar2 = eVar;
                }
                if (i26 != 0) {
                    j14 = w1.j.f9617c;
                } else {
                    j14 = j10;
                }
                if (i28 != 0) {
                    lVar4 = null;
                } else {
                    lVar4 = lVar2;
                }
                if (i30 == 0) {
                }
                if (i32 != 0) {
                    j15 = w1.j.f9617c;
                } else {
                    j15 = j11;
                }
                if (i35 != 0) {
                    i43 = 1;
                } else {
                    i43 = i9;
                }
                if (i38 != 0) {
                    z8 = true;
                } else {
                    z8 = z;
                }
                if (i40 != 0) {
                    i44 = Integer.MAX_VALUE;
                } else {
                    i44 = i10;
                }
                if (i41 == 0) {
                }
                if (i42 != 0) {
                    cVar2 = a0.f712s;
                } else {
                    cVar2 = cVar;
                }
                lVar5 = lVar4;
                if ((i14 & 65536) != 0) {
                    i46 = i37 & (-3670017);
                    zVar2 = (k1.z) d0Var.k(f750a);
                    lVar4 = lVar5;
                } else {
                    i46 = i37;
                    zVar2 = zVar;
                }
            }
            d0Var.r();
            d0Var.U(79582822);
            j16 = recovered.s0.AndroidxComposeUiGraphics.f8402g;
            if (j12 != j16) {
                jA = j12;
            } else {
                jA = zVar2.f5893a.f5852a.a();
                if (jA == j16) {
                    jA = ((recovered.s0.AndroidxComposeUiGraphics) d0Var.k(f.f775a)).f8404a;
                }
            }
            d0Var.q(false);
            int i51113 = i46 << 9;
            recovered.s7.KBCoroutinesJobChannel.a(str, oVar2, zVar2.b(new k1.z(jA, j13, lVar3, jVar2, eVar2, j14, lVar4, kVar2, j15, 4108112)), cVar2, i43, z8, i44, i45, d0Var, (i15 & 112) | (i15 & 14) | ((i46 >> 6) & 7168) | (i51113 & 57344) | (i51113 & 458752) | (i51113 & 3670016) | (i51113 & 29360128), 0);
            oVar3 = oVar2;
            kVar3 = kVar2;
            i47 = i44;
            eVar3 = eVar2;
            cVar3 = cVar2;
            z9 = z8;
            j17 = j13;
            j18 = j15;
            i48 = i43;
            lVar6 = lVar3;
            j19 = j12;
            zVar3 = zVar2;
            jVar3 = jVar2;
            i49 = i45;
            j20 = j14;
            lVar7 = lVar4;
        }
        u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new b0(str, oVar3, j19, j17, jVar3, lVar6, eVar3, j20, lVar7, kVar3, j18, i48, z9, i47, i49, cVar3, zVar3, i12, i13, i14);
    }
}
