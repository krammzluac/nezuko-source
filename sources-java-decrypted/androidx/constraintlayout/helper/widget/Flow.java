package androidx.constraintlayout.helper.widget;

import a2.d;
import a2.e;
import a2.f;
import a2.g;
import a2.h;
import a2.i;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import b2.b;
import b2.n;
import d2.p;
import d2.r;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Flow extends r {
    public h B;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // d2.r, d2.b
    public final void g(AttributeSet attributeSet) {
        super.g(attributeSet);
        h hVar = new h();
        hVar.f236r0 = 0;
        hVar.f237s0 = 0;
        hVar.f238t0 = 0;
        hVar.f239u0 = 0;
        hVar.f240v0 = 0;
        hVar.f241w0 = 0;
        hVar.f242x0 = false;
        hVar.f243y0 = 0;
        hVar.f244z0 = 0;
        hVar.A0 = new b();
        hVar.B0 = null;
        hVar.C0 = -1;
        hVar.D0 = -1;
        hVar.E0 = -1;
        hVar.F0 = -1;
        hVar.G0 = -1;
        hVar.H0 = -1;
        hVar.I0 = 0.5f;
        hVar.J0 = 0.5f;
        hVar.K0 = 0.5f;
        hVar.L0 = 0.5f;
        hVar.M0 = 0.5f;
        hVar.N0 = 0.5f;
        hVar.O0 = 0;
        hVar.P0 = 0;
        hVar.Q0 = 2;
        hVar.R0 = 2;
        hVar.S0 = 0;
        hVar.T0 = -1;
        hVar.U0 = 0;
        hVar.V0 = new ArrayList();
        hVar.W0 = null;
        hVar.X0 = null;
        hVar.Y0 = null;
        hVar.f235a1 = 0;
        this.B = hVar;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p.f3968b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i9 = 0; i9 < indexCount; i9++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i9);
                if (index == 0) {
                    this.B.U0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    h hVar2 = this.B;
                    int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    hVar2.f236r0 = dimensionPixelSize;
                    hVar2.f237s0 = dimensionPixelSize;
                    hVar2.f238t0 = dimensionPixelSize;
                    hVar2.f239u0 = dimensionPixelSize;
                } else if (index == 18) {
                    h hVar3 = this.B;
                    int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    hVar3.f238t0 = dimensionPixelSize2;
                    hVar3.f240v0 = dimensionPixelSize2;
                    hVar3.f241w0 = dimensionPixelSize2;
                } else if (index == 19) {
                    this.B.f239u0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.B.f240v0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.B.f236r0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.B.f241w0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.B.f237s0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 54) {
                    this.B.S0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 44) {
                    this.B.C0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 53) {
                    this.B.D0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 38) {
                    this.B.E0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 46) {
                    this.B.G0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 40) {
                    this.B.F0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 48) {
                    this.B.H0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 42) {
                    this.B.I0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 37) {
                    this.B.K0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 45) {
                    this.B.M0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 39) {
                    this.B.L0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 47) {
                    this.B.N0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 51) {
                    this.B.J0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 41) {
                    this.B.Q0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 50) {
                    this.B.R0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 43) {
                    this.B.O0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 52) {
                    this.B.P0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 49) {
                    this.B.T0 = typedArrayObtainStyledAttributes.getInt(index, -1);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f3823v = this.B;
        i();
    }

    @Override // d2.b
    public final void h(e eVar, boolean z) {
        h hVar = this.B;
        int i9 = hVar.f238t0;
        if (i9 > 0 || hVar.f239u0 > 0) {
            if (z) {
                hVar.f240v0 = hVar.f239u0;
                hVar.f241w0 = i9;
            } else {
                hVar.f240v0 = i9;
                hVar.f241w0 = hVar.f239u0;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0164  */
    /* JADX WARN: Code duplicated, block: B:102:0x0169 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x016b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0173  */
    /* JADX WARN: Code duplicated, block: B:110:0x017b  */
    /* JADX WARN: Code duplicated, block: B:116:0x0187  */
    /* JADX WARN: Code duplicated, block: B:125:0x019a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x019c  */
    /* JADX WARN: Code duplicated, block: B:127:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:132:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:141:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:144:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:146:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:148:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:159:0x0208  */
    /* JADX WARN: Code duplicated, block: B:164:0x021c  */
    /* JADX WARN: Code duplicated, block: B:169:0x023a  */
    /* JADX WARN: Code duplicated, block: B:171:0x0240 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:172:0x0242  */
    /* JADX WARN: Code duplicated, block: B:177:0x0252  */
    /* JADX WARN: Code duplicated, block: B:179:0x0258 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:180:0x025a  */
    /* JADX WARN: Code duplicated, block: B:185:0x026e  */
    /* JADX WARN: Code duplicated, block: B:189:0x0277  */
    /* JADX WARN: Code duplicated, block: B:190:0x0279  */
    /* JADX WARN: Code duplicated, block: B:195:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:197:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:198:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:200:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:202:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:204:0x030d  */
    /* JADX WARN: Code duplicated, block: B:222:0x0359 A[PHI: r7 r10 r28 r36 r37
      0x0359: PHI (r7v31 a2.g) = (r7v29 a2.g), (r7v34 a2.g) binds: [B:224:0x0363, B:221:0x0330] A[DONT_GENERATE, DONT_INLINE]
      0x0359: PHI (r10v13 a2.e) = (r10v10 a2.e), (r10v14 a2.e) binds: [B:224:0x0363, B:221:0x0330] A[DONT_GENERATE, DONT_INLINE]
      0x0359: PHI (r28v18 int) = (r28v16 int), (r28v19 int) binds: [B:224:0x0363, B:221:0x0330] A[DONT_GENERATE, DONT_INLINE]
      0x0359: PHI (r36v8 int) = (r36v6 int), (r36v9 int) binds: [B:224:0x0363, B:221:0x0330] A[DONT_GENERATE, DONT_INLINE]
      0x0359: PHI (r37v8 int) = (r37v6 int), (r37v9 int) binds: [B:224:0x0363, B:221:0x0330] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:225:0x0365  */
    /* JADX WARN: Code duplicated, block: B:229:0x037f  */
    /* JADX WARN: Code duplicated, block: B:231:0x0389  */
    /* JADX WARN: Code duplicated, block: B:233:0x0398  */
    /* JADX WARN: Code duplicated, block: B:251:0x03dc A[PHI: r7 r28
      0x03dc: PHI (r7v13 a2.g) = (r7v11 a2.g), (r7v16 a2.g) binds: [B:253:0x03e3, B:250:0x03bb] A[DONT_GENERATE, DONT_INLINE]
      0x03dc: PHI (r28v6 a2.e[]) = (r28v3 a2.e[]), (r28v7 a2.e[]) binds: [B:253:0x03e3, B:250:0x03bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:254:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:262:0x0412  */
    /* JADX WARN: Code duplicated, block: B:267:0x041a  */
    /* JADX WARN: Code duplicated, block: B:269:0x0422  */
    /* JADX WARN: Code duplicated, block: B:271:0x042c  */
    /* JADX WARN: Code duplicated, block: B:275:0x0445  */
    /* JADX WARN: Code duplicated, block: B:277:0x0451  */
    /* JADX WARN: Code duplicated, block: B:279:0x0455  */
    /* JADX WARN: Code duplicated, block: B:280:0x0467  */
    /* JADX WARN: Code duplicated, block: B:283:0x0499  */
    /* JADX WARN: Code duplicated, block: B:285:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:287:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:288:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:291:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:295:0x04fb A[PHI: r27 r29 r30 r31 r32 r33 r34 r35 r36 r37
      0x04fb: PHI (r27v1 int) = (r27v0 int), (r27v3 int), (r27v3 int) binds: [B:297:0x0518, B:294:0x04f6, B:197:0x02b1] A[DONT_GENERATE, DONT_INLINE]
      0x04fb: PHI (r29v1 int[]) = (r29v0 int[]), (r29v3 int[]), (r29v4 int[]) binds: [B:297:0x0518, B:294:0x04f6, B:197:0x02b1] A[DONT_GENERATE, DONT_INLINE]
      0x04fb: PHI (r30v1 int) = (r30v0 int), (r30v3 int), (r30v4 int) binds: [B:297:0x0518, B:294:0x04f6, B:197:0x02b1] A[DONT_GENERATE, DONT_INLINE]
      0x04fb: PHI (r31v1 int) = (r31v0 int), (r31v3 int), (r31v4 int) binds: [B:297:0x0518, B:294:0x04f6, B:197:0x02b1] A[DONT_GENERATE, DONT_INLINE]
      0x04fb: PHI (r32v1 int) = (r32v0 int), (r32v3 int), (r32v4 int) binds: [B:297:0x0518, B:294:0x04f6, B:197:0x02b1] A[DONT_GENERATE, DONT_INLINE]
      0x04fb: PHI (r33v1 int) = (r33v0 int), (r33v3 int), (r33v4 int) binds: [B:297:0x0518, B:294:0x04f6, B:197:0x02b1] A[DONT_GENERATE, DONT_INLINE]
      0x04fb: PHI (r34v1 int) = (r34v0 int), (r34v3 int), (r34v4 int) binds: [B:297:0x0518, B:294:0x04f6, B:197:0x02b1] A[DONT_GENERATE, DONT_INLINE]
      0x04fb: PHI (r35v1 char) = (r35v0 char), (r35v3 char), (r35v4 char) binds: [B:297:0x0518, B:294:0x04f6, B:197:0x02b1] A[DONT_GENERATE, DONT_INLINE]
      0x04fb: PHI (r36v1 int) = (r36v0 int), (r36v4 int), (r36v10 int) binds: [B:297:0x0518, B:294:0x04f6, B:197:0x02b1] A[DONT_GENERATE, DONT_INLINE]
      0x04fb: PHI (r37v1 int) = (r37v0 int), (r37v4 int), (r37v10 int) binds: [B:297:0x0518, B:294:0x04f6, B:197:0x02b1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:296:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:299:0x051b  */
    /* JADX WARN: Code duplicated, block: B:301:0x0521  */
    /* JADX WARN: Code duplicated, block: B:302:0x0537  */
    /* JADX WARN: Code duplicated, block: B:305:0x057a A[LOOP:14: B:304:0x0578->B:305:0x057a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:309:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:310:0x05a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:311:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:313:0x05b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:314:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:315:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:317:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:318:0x05bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:319:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:320:0x05c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:321:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:322:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:325:0x05db  */
    /* JADX WARN: Code duplicated, block: B:326:0x05de  */
    /* JADX WARN: Code duplicated, block: B:335:0x00d7 A[EDGE_INSN: B:335:0x00d7->B:60:0x00d7 BREAK  A[LOOP:1: B:54:0x00c3->B:59:0x00d3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:340:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:341:0x0158 A[EDGE_INSN: B:341:0x0158->B:96:0x0158 BREAK  A[LOOP:3: B:84:0x013a->B:95:0x0153], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:342:0x0158 A[EDGE_INSN: B:342:0x0158->B:96:0x0158 BREAK  A[LOOP:3: B:84:0x013a->B:95:0x0153], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:344:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:356:0x024b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:0x0263 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x0181 A[EDGE_INSN: B:361:0x0181->B:112:0x0181 BREAK  A[LOOP:9: B:101:0x0167->B:111:0x017e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:363:0x017e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:70:0x0102  */
    /* JADX WARN: Code duplicated, block: B:73:0x0112  */
    /* JADX WARN: Code duplicated, block: B:75:0x0115  */
    /* JADX WARN: Code duplicated, block: B:77:0x0118  */
    /* JADX WARN: Code duplicated, block: B:79:0x012f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0133  */
    /* JADX WARN: Code duplicated, block: B:83:0x0137  */
    /* JADX WARN: Code duplicated, block: B:86:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0140  */
    /* JADX WARN: Code duplicated, block: B:91:0x0148  */
    /* JADX WARN: Code duplicated, block: B:94:0x0150  */
    /* JADX WARN: Code duplicated, block: B:97:0x015a  */
    /* JADX WARN: Code duplicated, block: B:98:0x015e  */
    @Override // d2.r
    public final void j(h hVar, int i9, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int[] iArr;
        int i15;
        int i16;
        e[] eVarArr;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        e[] eVarArr2;
        int i23;
        ArrayList arrayList;
        int i24;
        int i25;
        int i26;
        char c9;
        int i27;
        int i28;
        g gVar;
        int i29;
        char c10;
        int i30;
        int i31;
        int i32;
        int iMin;
        int iMin2;
        int i33;
        g gVar2;
        int i34;
        g gVar3;
        int i35;
        int i36;
        int i37;
        e eVar;
        int iO;
        boolean z;
        e[] eVarArr3;
        int i38;
        int i39;
        int size;
        int i40;
        int i41;
        int i42;
        int i43;
        int[] iArr2;
        boolean z8;
        d dVar;
        d dVar2;
        d dVar3;
        d dVar4;
        d dVar5;
        d dVar6;
        int i44;
        int i45;
        int i46;
        d dVar7;
        g gVar4;
        int iD;
        int iC;
        int i47;
        g gVar5;
        int iC2;
        g gVar6;
        int i48;
        int i49;
        e eVar2;
        int i50;
        int iP;
        boolean z9;
        int i51;
        int i52;
        e eVar3;
        int i53;
        int i54;
        int i55;
        int iCeil;
        int iCeil2;
        int i56;
        int i57;
        int i58;
        e eVar4;
        int iO2;
        boolean z10;
        e[] eVarArr4;
        e[] eVarArr5;
        int i59;
        int i60;
        int iP2;
        int i61;
        int iO3;
        e eVar5;
        e eVar6;
        int i62;
        int i63;
        int i64;
        e eVar7;
        int i65;
        e eVar8;
        e eVar9;
        int i66;
        int i67;
        int i68;
        e eVar10;
        int iP3;
        int i69;
        e eVar11;
        int mode = View.MeasureSpec.getMode(i9);
        int size2 = View.MeasureSpec.getSize(i9);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size3 = View.MeasureSpec.getSize(i10);
        boolean z11 = false;
        if (hVar == null) {
            setMeasuredDimension(0, 0);
            return;
        }
        if (hVar.f252q0 <= 0) {
            i11 = hVar.f240v0;
            i12 = hVar.f241w0;
            i13 = hVar.f236r0;
            i14 = hVar.f237s0;
            iArr = new int[2];
            i15 = (size2 - i11) - i12;
            i16 = hVar.U0;
            if (i16 == 1) {
                i15 = (size3 - i13) - i14;
            }
            if (i16 == 0) {
                if (hVar.C0 == -1) {
                    hVar.C0 = 0;
                }
                if (hVar.D0 == -1) {
                    hVar.D0 = 0;
                }
            } else {
                if (hVar.C0 == -1) {
                    hVar.C0 = 0;
                }
                if (hVar.D0 == -1) {
                    hVar.D0 = 0;
                }
            }
            eVarArr = hVar.f251p0;
            i17 = 0;
            i18 = 0;
            while (true) {
                i19 = hVar.f252q0;
                if (i17 < i19) {
                    break;
                }
                if (hVar.f251p0[i17].f178f0 == 8) {
                    i18++;
                }
                i17++;
            }
            if (i18 > 0) {
                eVarArr = new e[i19 - i18];
                i69 = 0;
                i22 = 0;
                while (i69 < hVar.f252q0) {
                    eVar11 = hVar.f251p0[i69];
                    int i70 = i14;
                    int i71 = i13;
                    if (eVar11.f178f0 != 8) {
                        eVarArr[i22] = eVar11;
                        i22++;
                    }
                    i69++;
                    i14 = i70;
                    i13 = i71;
                }
                i20 = i14;
                i21 = i13;
            } else {
                i20 = i14;
                i21 = i13;
                i22 = i19;
            }
            eVarArr2 = eVarArr;
            hVar.Z0 = eVarArr2;
            hVar.f235a1 = i22;
            i23 = hVar.S0;
            arrayList = hVar.V0;
            if (i23 != 0) {
                iArr = iArr;
                i24 = i12;
                i25 = i11;
                mode = mode;
                size2 = size2;
                mode2 = mode2;
                i26 = size3;
                i20 = i20;
                i21 = i21;
                c9 = 1;
                i27 = i15;
                i28 = hVar.U0;
                if (i22 == 0) {
                    c10 = 0;
                } else {
                    if (arrayList.size() == 0) {
                        gVar = new g(hVar, i28, hVar.H, hVar.I, hVar.J, hVar.K, i27);
                        arrayList.add(gVar);
                    } else {
                        gVar = (g) arrayList.get(0);
                        gVar.f219c = 0;
                        gVar.f218b = null;
                        gVar.f228l = 0;
                        gVar.f229m = 0;
                        gVar.f230n = 0;
                        gVar.f231o = 0;
                        gVar.f232p = 0;
                        gVar.f(i28, hVar.H, hVar.I, hVar.J, hVar.K, hVar.f240v0, hVar.f236r0, hVar.f241w0, hVar.f237s0, i27);
                    }
                    for (i29 = 0; i29 < i22; i29++) {
                        gVar.a(eVarArr2[i29]);
                    }
                    c10 = 0;
                    iArr[0] = gVar.d();
                    iArr[1] = gVar.c();
                }
            } else if (i23 != 1) {
                if (i23 != 2) {
                    i24 = i12;
                    i25 = i11;
                    i26 = size3;
                } else {
                    i54 = hVar.U0;
                    if (i54 == 0) {
                        i66 = hVar.T0;
                        if (i66 <= 0) {
                            i67 = 0;
                            i68 = 0;
                            iCeil2 = 0;
                            while (true) {
                                i55 = i12;
                                if (i67 >= i22) {
                                    break;
                                }
                                if (i67 > 0) {
                                    i68 += hVar.O0;
                                }
                                eVar10 = eVarArr2[i67];
                                if (eVar10 != null) {
                                    iP3 = hVar.P(i15, eVar10) + i68;
                                    if (iP3 > i15) {
                                        break;
                                    }
                                    iCeil2++;
                                    i68 = iP3;
                                }
                                i67++;
                                i12 = i55;
                            }
                        } else {
                            i55 = i12;
                            iCeil2 = i66;
                        }
                        iCeil = 0;
                    } else {
                        i55 = i12;
                        iCeil = hVar.T0;
                        if (iCeil <= 0) {
                            i57 = 0;
                            i58 = 0;
                            for (i56 = 0; i56 < i22; i56++) {
                                if (i56 > 0) {
                                    i57 += hVar.P0;
                                }
                                eVar4 = eVarArr2[i56];
                                if (eVar4 != null) {
                                    iO2 = hVar.O(i15, eVar4) + i57;
                                    if (iO2 > i15) {
                                        break;
                                    }
                                    i58++;
                                    i57 = iO2;
                                }
                            }
                            iCeil = i58;
                        }
                        iCeil2 = 0;
                    }
                    if (hVar.Y0 == null) {
                        hVar.Y0 = new int[2];
                    }
                    z10 = (iCeil != 0 && i54 == 1) || (iCeil2 == 0 && i54 == 0);
                    while (!z10) {
                        if (i54 == 0) {
                            iCeil = (int) Math.ceil(i22 / iCeil2);
                        } else {
                            iCeil2 = (int) Math.ceil(i22 / iCeil);
                        }
                        eVarArr4 = hVar.X0;
                        if (eVarArr4 != null || eVarArr4.length < iCeil2) {
                            hVar.X0 = new e[iCeil2];
                        } else {
                            Arrays.fill(eVarArr4, (Object) null);
                        }
                        eVarArr5 = hVar.W0;
                        if (eVarArr5 != null || eVarArr5.length < iCeil) {
                            hVar.W0 = new e[iCeil];
                        } else {
                            Arrays.fill(eVarArr5, (Object) null);
                        }
                        for (i59 = 0; i59 < iCeil2; i59++) {
                            i62 = 0;
                            while (i62 < iCeil) {
                                i63 = (i62 * iCeil2) + i59;
                                int i72 = i11;
                                if (i54 == 1) {
                                    i63 = (i59 * iCeil) + i62;
                                }
                                i64 = i63;
                                if (i64 >= eVarArr2.length && (eVar7 = eVarArr2[i64]) != null) {
                                    int iP4 = hVar.P(i15, eVar7);
                                    i65 = size3;
                                    eVar8 = hVar.X0[i59];
                                    if (eVar8 != null || eVar8.o() < iP4) {
                                        hVar.X0[i59] = eVar7;
                                    }
                                    int iO4 = hVar.O(i15, eVar7);
                                    eVar9 = hVar.W0[i62];
                                    if (eVar9 != null || eVar9.l() < iO4) {
                                        hVar.W0[i62] = eVar7;
                                    }
                                } else {
                                    i65 = size3;
                                }
                                i62++;
                                i11 = i72;
                                size3 = i65;
                            }
                        }
                        int i73 = i11;
                        int i74 = size3;
                        iP2 = 0;
                        for (i60 = 0; i60 < iCeil2; i60++) {
                            eVar6 = hVar.X0[i60];
                            if (eVar6 == null) {
                                if (i60 > 0) {
                                    iP2 += hVar.O0;
                                }
                                iP2 = hVar.P(i15, eVar6) + iP2;
                            }
                        }
                        iO3 = 0;
                        for (i61 = 0; i61 < iCeil; i61++) {
                            eVar5 = hVar.W0[i61];
                            if (eVar5 == null) {
                                if (i61 > 0) {
                                    iO3 += hVar.P0;
                                }
                                iO3 = hVar.O(i15, eVar5) + iO3;
                            }
                        }
                        iArr[0] = iP2;
                        iArr[1] = iO3;
                        if (i54 == 0) {
                            if (iP2 > i15 || iCeil2 <= 1) {
                                z10 = true;
                            } else {
                                iCeil2--;
                                z10 = z10;
                            }
                        } else if (iO3 > i15 || iCeil <= 1) {
                            z10 = true;
                        } else {
                            iCeil--;
                            z10 = z10;
                        }
                        i11 = i73;
                        size3 = i74;
                    }
                    i26 = size3;
                    int[] iArr3 = hVar.Y0;
                    iArr3[0] = iCeil2;
                    iArr3[1] = iCeil;
                    i24 = i55;
                    i25 = i11;
                }
                c10 = 0;
                c9 = 1;
            } else {
                i26 = size3;
                i33 = hVar.U0;
                if (i22 == 0) {
                    iArr = iArr;
                    mode = mode;
                    size2 = size2;
                    mode2 = mode2;
                    i24 = i12;
                    i20 = i20;
                    i21 = i21;
                    i25 = i11;
                    c9 = 1;
                } else {
                    arrayList.clear();
                    i34 = i15;
                    iArr = iArr;
                    i20 = i20;
                    i21 = i21;
                    i24 = i12;
                    i25 = i11;
                    mode2 = mode2;
                    c9 = 1;
                    gVar2 = new g(hVar, i33, hVar.H, hVar.I, hVar.J, hVar.K, i34);
                    arrayList.add(gVar2);
                    if (i33 == 0) {
                        i48 = 0;
                        i36 = 0;
                        i49 = 0;
                        while (i48 < i22) {
                            eVar2 = eVarArr2[i48];
                            i50 = i34;
                            iP = hVar.P(i50, eVar2);
                            if (eVar2.f196o0[0] == 3) {
                                gVar6 = gVar2;
                                i36++;
                            }
                            gVar6 = gVar2;
                            int i75 = i36;
                            z9 = (i49 != i50 || (hVar.O0 + i49) + iP > i50) && gVar6.f218b != null;
                            if ((!z9 || i48 <= 0 || (i53 = hVar.T0) <= 0 || i48 % i53 != 0) && !z9) {
                                i34 = i50;
                                i51 = mode;
                                i52 = size2;
                                eVar3 = eVar2;
                                if (i48 > 0) {
                                    i49 = hVar.O0 + iP + i49;
                                }
                                gVar6.a(eVar3);
                                i48++;
                                i36 = i75;
                                size2 = i52;
                                mode = i51;
                            } else {
                                i34 = i50;
                                i52 = size2;
                                i51 = mode;
                                eVar3 = eVar2;
                                g gVar7 = new g(hVar, i33, hVar.H, hVar.I, hVar.J, hVar.K, i34);
                                gVar7.f230n = i48;
                                arrayList.add(gVar7);
                                gVar6 = gVar7;
                            }
                            i49 = iP;
                            gVar6.a(eVar3);
                            i48++;
                            i36 = i75;
                            size2 = i52;
                            mode = i51;
                        }
                        gVar6 = gVar2;
                        mode = mode;
                        size2 = size2;
                    } else {
                        mode = mode;
                        size2 = size2;
                        i35 = 0;
                        i36 = 0;
                        i37 = 0;
                        while (i35 < i22) {
                            eVar = eVarArr2[i35];
                            int i76 = i34;
                            iO = hVar.O(i76, eVar);
                            if (eVar.f196o0[1] == 3) {
                                gVar3 = gVar2;
                                i36++;
                            }
                            gVar3 = gVar2;
                            int i77 = i36;
                            z = (i37 != i76 || (hVar.P0 + i37) + iO > i76) && gVar3.f218b != null;
                            if ((!z || i35 <= 0 || (i38 = hVar.T0) <= 0 || i35 % i38 != 0) && !z) {
                                eVarArr3 = eVarArr2;
                                if (i35 > 0) {
                                    i37 = hVar.P0 + iO + i37;
                                }
                                gVar3.a(eVar);
                                i35++;
                                i36 = i77;
                                eVarArr2 = eVarArr3;
                                i34 = i76;
                            } else {
                                eVarArr3 = eVarArr2;
                                g gVar8 = new g(hVar, i33, hVar.H, hVar.I, hVar.J, hVar.K, i76);
                                gVar8.f230n = i35;
                                arrayList.add(gVar8);
                                gVar3 = gVar8;
                            }
                            i37 = iO;
                            gVar3.a(eVar);
                            i35++;
                            i36 = i77;
                            eVarArr2 = eVarArr3;
                            i34 = i76;
                        }
                        gVar3 = gVar2;
                    }
                    i39 = i34;
                    size = arrayList.size();
                    i40 = hVar.f240v0;
                    i41 = hVar.f236r0;
                    i42 = hVar.f241w0;
                    i43 = hVar.f237s0;
                    iArr2 = hVar.f196o0;
                    if (iArr2[0] != 2 || iArr2[1] == 2) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (i36 > 0 && z8) {
                        for (i47 = 0; i47 < size; i47++) {
                            gVar5 = (g) arrayList.get(i47);
                            if (i33 == 0) {
                                iC2 = gVar5.d();
                            } else {
                                iC2 = gVar5.c();
                            }
                            gVar5.e(i39 - iC2);
                        }
                    }
                    dVar = hVar.K;
                    dVar2 = hVar.J;
                    dVar3 = hVar.H;
                    dVar4 = hVar.I;
                    dVar5 = dVar;
                    dVar6 = dVar2;
                    i44 = 0;
                    i45 = 0;
                    i46 = 0;
                    while (i44 < size) {
                        dVar7 = dVar;
                        gVar4 = (g) arrayList.get(i44);
                        if (i33 == 0) {
                            if (i44 < size - 1) {
                                dVar5 = ((g) arrayList.get(i44 + 1)).f218b.I;
                                i43 = 0;
                            } else {
                                i43 = hVar.f237s0;
                                dVar5 = dVar7;
                            }
                            d dVar8 = gVar4.f218b.K;
                            gVar4.f(i33, dVar3, dVar4, dVar6, dVar5, i40, i41, i42, i43, i39);
                            int iMax = Math.max(i45, gVar4.d());
                            iC = gVar4.c() + i46;
                            if (i44 > 0) {
                                iC += hVar.P0;
                            }
                            i46 = iC;
                            i45 = iMax;
                            dVar4 = dVar8;
                            i41 = 0;
                        } else {
                            dVar2 = dVar2;
                            if (i44 < size - 1) {
                                dVar6 = ((g) arrayList.get(i44 + 1)).f218b.H;
                                i42 = 0;
                            } else {
                                i42 = hVar.f241w0;
                                dVar6 = dVar2;
                            }
                            d dVar9 = gVar4.f218b.J;
                            gVar4.f(i33, dVar3, dVar4, dVar6, dVar5, i40, i41, i42, i43, i39);
                            iD = gVar4.d() + i45;
                            int iMax2 = Math.max(i46, gVar4.c());
                            if (i44 > 0) {
                                iD += hVar.O0;
                            }
                            i46 = iMax2;
                            i45 = iD;
                            dVar3 = dVar9;
                            i40 = 0;
                        }
                        i44++;
                        dVar = dVar7;
                        dVar2 = dVar2;
                    }
                    iArr[0] = i45;
                    iArr[1] = i46;
                }
                c10 = 0;
            }
            i30 = iArr[c10] + i25 + i24;
            i31 = iArr[c9] + i21 + i20;
            i32 = mode;
            if (i32 == 1073741824) {
                iMin = size2;
            } else if (i32 == Integer.MIN_VALUE) {
                iMin = Math.min(i30, size2);
            } else if (i32 == 0) {
                iMin = i30;
            } else {
                iMin = 0;
            }
            if (mode2 == 1073741824) {
                iMin2 = i26;
            } else if (mode2 == -2147483648) {
                iMin2 = Math.min(i31, i26);
            } else if (mode2 == 0) {
                iMin2 = i31;
            } else {
                iMin2 = 0;
            }
            hVar.f243y0 = iMin;
            hVar.f244z0 = iMin2;
            hVar.K(iMin);
            hVar.H(iMin2);
            if (hVar.f252q0 > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            e eVar12 = hVar.S;
            n nVar = eVar12 != null ? ((f) eVar12).f210t0 : null;
            if (nVar == null) {
                hVar.f243y0 = 0;
                hVar.f244z0 = 0;
            } else {
                for (int i78 = 0; i78 < hVar.f252q0; i78++) {
                    e eVar13 = hVar.f251p0[i78];
                    if (eVar13 != null && !(eVar13 instanceof i)) {
                        int iK = eVar13.k(0);
                        int iK2 = eVar13.k(1);
                        if (iK != 3 || eVar13.f198q == 1 || iK2 != 3 || eVar13.f199r == 1) {
                            if (iK == 3) {
                                iK = 2;
                            }
                            if (iK2 == 3) {
                                iK2 = 2;
                            }
                            b bVar = hVar.A0;
                            bVar.f2247a = iK;
                            bVar.f2248b = iK2;
                            bVar.f2249c = eVar13.o();
                            hVar.A0.f2250d = eVar13.l();
                            nVar.b(eVar13, hVar.A0);
                            eVar13.K(hVar.A0.f2251e);
                            eVar13.H(hVar.A0.f2252f);
                            eVar13.E(hVar.A0.f2253g);
                        }
                    }
                }
                i11 = hVar.f240v0;
                i12 = hVar.f241w0;
                i13 = hVar.f236r0;
                i14 = hVar.f237s0;
                iArr = new int[2];
                i15 = (size2 - i11) - i12;
                i16 = hVar.U0;
                if (i16 == 1) {
                    i15 = (size3 - i13) - i14;
                }
                if (i16 == 0) {
                    if (hVar.C0 == -1) {
                        hVar.C0 = 0;
                    }
                    if (hVar.D0 == -1) {
                        hVar.D0 = 0;
                    }
                } else {
                    if (hVar.C0 == -1) {
                        hVar.C0 = 0;
                    }
                    if (hVar.D0 == -1) {
                        hVar.D0 = 0;
                    }
                }
                eVarArr = hVar.f251p0;
                i17 = 0;
                i18 = 0;
                while (true) {
                    i19 = hVar.f252q0;
                    if (i17 < i19) {
                        break;
                        break;
                    } else {
                        if (hVar.f251p0[i17].f178f0 == 8) {
                            i18++;
                        }
                        i17++;
                    }
                }
                if (i18 > 0) {
                    eVarArr = new e[i19 - i18];
                    i69 = 0;
                    i22 = 0;
                    while (i69 < hVar.f252q0) {
                        eVar11 = hVar.f251p0[i69];
                        int i79 = i14;
                        int i710 = i13;
                        if (eVar11.f178f0 != 8) {
                            eVarArr[i22] = eVar11;
                            i22++;
                        }
                        i69++;
                        i14 = i79;
                        i13 = i710;
                    }
                    i20 = i14;
                    i21 = i13;
                } else {
                    i20 = i14;
                    i21 = i13;
                    i22 = i19;
                }
                eVarArr2 = eVarArr;
                hVar.Z0 = eVarArr2;
                hVar.f235a1 = i22;
                i23 = hVar.S0;
                arrayList = hVar.V0;
                if (i23 != 0) {
                    iArr = iArr;
                    i24 = i12;
                    i25 = i11;
                    mode = mode;
                    size2 = size2;
                    mode2 = mode2;
                    i26 = size3;
                    i20 = i20;
                    i21 = i21;
                    c9 = 1;
                    i27 = i15;
                    i28 = hVar.U0;
                    if (i22 == 0) {
                        c10 = 0;
                    } else {
                        if (arrayList.size() == 0) {
                            gVar = new g(hVar, i28, hVar.H, hVar.I, hVar.J, hVar.K, i27);
                            arrayList.add(gVar);
                        } else {
                            gVar = (g) arrayList.get(0);
                            gVar.f219c = 0;
                            gVar.f218b = null;
                            gVar.f228l = 0;
                            gVar.f229m = 0;
                            gVar.f230n = 0;
                            gVar.f231o = 0;
                            gVar.f232p = 0;
                            gVar.f(i28, hVar.H, hVar.I, hVar.J, hVar.K, hVar.f240v0, hVar.f236r0, hVar.f241w0, hVar.f237s0, i27);
                        }
                        while (i29 < i22) {
                            gVar.a(eVarArr2[i29]);
                        }
                        c10 = 0;
                        iArr[0] = gVar.d();
                        iArr[1] = gVar.c();
                    }
                } else if (i23 != 1) {
                    if (i23 != 2) {
                        i24 = i12;
                        i25 = i11;
                        i26 = size3;
                    } else {
                        i54 = hVar.U0;
                        if (i54 == 0) {
                            i66 = hVar.T0;
                            if (i66 <= 0) {
                                i67 = 0;
                                i68 = 0;
                                iCeil2 = 0;
                                while (true) {
                                    i55 = i12;
                                    if (i67 >= i22) {
                                        break;
                                        break;
                                    }
                                    if (i67 > 0) {
                                        i68 += hVar.O0;
                                    }
                                    eVar10 = eVarArr2[i67];
                                    if (eVar10 != null) {
                                        iP3 = hVar.P(i15, eVar10) + i68;
                                        if (iP3 > i15) {
                                            break;
                                            break;
                                        } else {
                                            iCeil2++;
                                            i68 = iP3;
                                        }
                                    }
                                    i67++;
                                    i12 = i55;
                                }
                            } else {
                                i55 = i12;
                                iCeil2 = i66;
                            }
                            iCeil = 0;
                        } else {
                            i55 = i12;
                            iCeil = hVar.T0;
                            if (iCeil <= 0) {
                                i57 = 0;
                                i58 = 0;
                                while (i56 < i22) {
                                    if (i56 > 0) {
                                        i57 += hVar.P0;
                                    }
                                    eVar4 = eVarArr2[i56];
                                    if (eVar4 != null) {
                                        iO2 = hVar.O(i15, eVar4) + i57;
                                        if (iO2 > i15) {
                                            break;
                                            break;
                                        } else {
                                            i58++;
                                            i57 = iO2;
                                        }
                                    }
                                }
                                iCeil = i58;
                            }
                            iCeil2 = 0;
                        }
                        if (hVar.Y0 == null) {
                            hVar.Y0 = new int[2];
                        }
                        if (iCeil != 0) {
                        }
                        while (!z10) {
                            if (i54 == 0) {
                                iCeil = (int) Math.ceil(i22 / iCeil2);
                            } else {
                                iCeil2 = (int) Math.ceil(i22 / iCeil);
                            }
                            eVarArr4 = hVar.X0;
                            if (eVarArr4 != null) {
                                hVar.X0 = new e[iCeil2];
                            } else {
                                hVar.X0 = new e[iCeil2];
                            }
                            eVarArr5 = hVar.W0;
                            if (eVarArr5 != null) {
                                hVar.W0 = new e[iCeil];
                            } else {
                                hVar.W0 = new e[iCeil];
                            }
                            while (i59 < iCeil2) {
                                i62 = 0;
                                while (i62 < iCeil) {
                                    i63 = (i62 * iCeil2) + i59;
                                    int i711 = i11;
                                    if (i54 == 1) {
                                        i63 = (i59 * iCeil) + i62;
                                    }
                                    i64 = i63;
                                    if (i64 >= eVarArr2.length) {
                                        i65 = size3;
                                    } else {
                                        int iP5 = hVar.P(i15, eVar7);
                                        i65 = size3;
                                        eVar8 = hVar.X0[i59];
                                        if (eVar8 != null) {
                                            hVar.X0[i59] = eVar7;
                                        } else {
                                            hVar.X0[i59] = eVar7;
                                        }
                                        int iO5 = hVar.O(i15, eVar7);
                                        eVar9 = hVar.W0[i62];
                                        if (eVar9 != null) {
                                            hVar.W0[i62] = eVar7;
                                        } else {
                                            hVar.W0[i62] = eVar7;
                                        }
                                    }
                                    i62++;
                                    i11 = i711;
                                    size3 = i65;
                                }
                            }
                            int i712 = i11;
                            int i713 = size3;
                            iP2 = 0;
                            while (i60 < iCeil2) {
                                eVar6 = hVar.X0[i60];
                                if (eVar6 == null) {
                                    if (i60 > 0) {
                                        iP2 += hVar.O0;
                                    }
                                    iP2 = hVar.P(i15, eVar6) + iP2;
                                }
                            }
                            iO3 = 0;
                            while (i61 < iCeil) {
                                eVar5 = hVar.W0[i61];
                                if (eVar5 == null) {
                                    if (i61 > 0) {
                                        iO3 += hVar.P0;
                                    }
                                    iO3 = hVar.O(i15, eVar5) + iO3;
                                }
                            }
                            iArr[0] = iP2;
                            iArr[1] = iO3;
                            if (i54 == 0) {
                                if (iP2 > i15) {
                                }
                                z10 = true;
                            } else {
                                if (iO3 > i15) {
                                }
                                z10 = true;
                            }
                            i11 = i712;
                            size3 = i713;
                        }
                        i26 = size3;
                        int[] iArr4 = hVar.Y0;
                        iArr4[0] = iCeil2;
                        iArr4[1] = iCeil;
                        i24 = i55;
                        i25 = i11;
                    }
                    c10 = 0;
                    c9 = 1;
                } else {
                    i26 = size3;
                    i33 = hVar.U0;
                    if (i22 == 0) {
                        iArr = iArr;
                        mode = mode;
                        size2 = size2;
                        mode2 = mode2;
                        i24 = i12;
                        i20 = i20;
                        i21 = i21;
                        i25 = i11;
                        c9 = 1;
                    } else {
                        arrayList.clear();
                        i34 = i15;
                        iArr = iArr;
                        i20 = i20;
                        i21 = i21;
                        i24 = i12;
                        i25 = i11;
                        mode2 = mode2;
                        c9 = 1;
                        gVar2 = new g(hVar, i33, hVar.H, hVar.I, hVar.J, hVar.K, i34);
                        arrayList.add(gVar2);
                        if (i33 == 0) {
                            i48 = 0;
                            i36 = 0;
                            i49 = 0;
                            while (i48 < i22) {
                                eVar2 = eVarArr2[i48];
                                i50 = i34;
                                iP = hVar.P(i50, eVar2);
                                if (eVar2.f196o0[0] == 3) {
                                    gVar6 = gVar2;
                                    i36++;
                                }
                                gVar6 = gVar2;
                                int i714 = i36;
                                if (i49 != i50) {
                                }
                                if (z9) {
                                    i34 = i50;
                                    i51 = mode;
                                    i52 = size2;
                                    eVar3 = eVar2;
                                    if (i48 > 0) {
                                        i49 = hVar.O0 + iP + i49;
                                    } else {
                                        i49 = iP;
                                    }
                                } else {
                                    i34 = i50;
                                    i51 = mode;
                                    i52 = size2;
                                    eVar3 = eVar2;
                                    if (i48 > 0) {
                                        i49 = hVar.O0 + iP + i49;
                                    } else {
                                        i49 = iP;
                                    }
                                }
                                gVar6.a(eVar3);
                                i48++;
                                i36 = i714;
                                size2 = i52;
                                mode = i51;
                            }
                            gVar6 = gVar2;
                            mode = mode;
                            size2 = size2;
                        } else {
                            mode = mode;
                            size2 = size2;
                            i35 = 0;
                            i36 = 0;
                            i37 = 0;
                            while (i35 < i22) {
                                eVar = eVarArr2[i35];
                                int i715 = i34;
                                iO = hVar.O(i715, eVar);
                                if (eVar.f196o0[1] == 3) {
                                    gVar3 = gVar2;
                                    i36++;
                                }
                                gVar3 = gVar2;
                                int i716 = i36;
                                if (i37 != i715) {
                                }
                                if (z) {
                                    eVarArr3 = eVarArr2;
                                    if (i35 > 0) {
                                        i37 = hVar.P0 + iO + i37;
                                    } else {
                                        i37 = iO;
                                    }
                                } else {
                                    eVarArr3 = eVarArr2;
                                    if (i35 > 0) {
                                        i37 = hVar.P0 + iO + i37;
                                    } else {
                                        i37 = iO;
                                    }
                                }
                                gVar3.a(eVar);
                                i35++;
                                i36 = i716;
                                eVarArr2 = eVarArr3;
                                i34 = i715;
                            }
                            gVar3 = gVar2;
                        }
                        i39 = i34;
                        size = arrayList.size();
                        i40 = hVar.f240v0;
                        i41 = hVar.f236r0;
                        i42 = hVar.f241w0;
                        i43 = hVar.f237s0;
                        iArr2 = hVar.f196o0;
                        if (iArr2[0] != 2) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        if (i36 > 0) {
                            while (i47 < size) {
                                gVar5 = (g) arrayList.get(i47);
                                if (i33 == 0) {
                                    iC2 = gVar5.d();
                                } else {
                                    iC2 = gVar5.c();
                                }
                                gVar5.e(i39 - iC2);
                            }
                        }
                        dVar = hVar.K;
                        dVar2 = hVar.J;
                        dVar3 = hVar.H;
                        dVar4 = hVar.I;
                        dVar5 = dVar;
                        dVar6 = dVar2;
                        i44 = 0;
                        i45 = 0;
                        i46 = 0;
                        while (i44 < size) {
                            dVar7 = dVar;
                            gVar4 = (g) arrayList.get(i44);
                            if (i33 == 0) {
                                if (i44 < size - 1) {
                                    dVar5 = ((g) arrayList.get(i44 + 1)).f218b.I;
                                    i43 = 0;
                                } else {
                                    i43 = hVar.f237s0;
                                    dVar5 = dVar7;
                                }
                                d dVar10 = gVar4.f218b.K;
                                gVar4.f(i33, dVar3, dVar4, dVar6, dVar5, i40, i41, i42, i43, i39);
                                int iMax3 = Math.max(i45, gVar4.d());
                                iC = gVar4.c() + i46;
                                if (i44 > 0) {
                                    iC += hVar.P0;
                                }
                                i46 = iC;
                                i45 = iMax3;
                                dVar4 = dVar10;
                                i41 = 0;
                            } else {
                                dVar2 = dVar2;
                                if (i44 < size - 1) {
                                    dVar6 = ((g) arrayList.get(i44 + 1)).f218b.H;
                                    i42 = 0;
                                } else {
                                    i42 = hVar.f241w0;
                                    dVar6 = dVar2;
                                }
                                d dVar11 = gVar4.f218b.J;
                                gVar4.f(i33, dVar3, dVar4, dVar6, dVar5, i40, i41, i42, i43, i39);
                                iD = gVar4.d() + i45;
                                int iMax4 = Math.max(i46, gVar4.c());
                                if (i44 > 0) {
                                    iD += hVar.O0;
                                }
                                i46 = iMax4;
                                i45 = iD;
                                dVar3 = dVar11;
                                i40 = 0;
                            }
                            i44++;
                            dVar = dVar7;
                            dVar2 = dVar2;
                        }
                        iArr[0] = i45;
                        iArr[1] = i46;
                    }
                    c10 = 0;
                }
                i30 = iArr[c10] + i25 + i24;
                i31 = iArr[c9] + i21 + i20;
                i32 = mode;
                if (i32 == 1073741824) {
                    iMin = size2;
                } else if (i32 == Integer.MIN_VALUE) {
                    iMin = Math.min(i30, size2);
                } else if (i32 == 0) {
                    iMin = i30;
                } else {
                    iMin = 0;
                }
                if (mode2 == 1073741824) {
                    iMin2 = i26;
                } else if (mode2 == -2147483648) {
                    iMin2 = Math.min(i31, i26);
                } else if (mode2 == 0) {
                    iMin2 = i31;
                } else {
                    iMin2 = 0;
                }
                hVar.f243y0 = iMin;
                hVar.f244z0 = iMin2;
                hVar.K(iMin);
                hVar.H(iMin2);
                if (hVar.f252q0 > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
        }
        hVar.f242x0 = z11;
        setMeasuredDimension(hVar.f243y0, hVar.f244z0);
    }

    @Override // d2.b, android.view.View
    public final void onMeasure(int i9, int i10) {
        j(this.B, i9, i10);
    }

    public void setFirstHorizontalBias(float f9) {
        this.B.K0 = f9;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i9) {
        this.B.E0 = i9;
        requestLayout();
    }

    public void setFirstVerticalBias(float f9) {
        this.B.L0 = f9;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i9) {
        this.B.F0 = i9;
        requestLayout();
    }

    public void setHorizontalAlign(int i9) {
        this.B.Q0 = i9;
        requestLayout();
    }

    public void setHorizontalBias(float f9) {
        this.B.I0 = f9;
        requestLayout();
    }

    public void setHorizontalGap(int i9) {
        this.B.O0 = i9;
        requestLayout();
    }

    public void setHorizontalStyle(int i9) {
        this.B.C0 = i9;
        requestLayout();
    }

    public void setLastHorizontalBias(float f9) {
        this.B.M0 = f9;
        requestLayout();
    }

    public void setLastHorizontalStyle(int i9) {
        this.B.G0 = i9;
        requestLayout();
    }

    public void setLastVerticalBias(float f9) {
        this.B.N0 = f9;
        requestLayout();
    }

    public void setLastVerticalStyle(int i9) {
        this.B.H0 = i9;
        requestLayout();
    }

    public void setMaxElementsWrap(int i9) {
        this.B.T0 = i9;
        requestLayout();
    }

    public void setOrientation(int i9) {
        this.B.U0 = i9;
        requestLayout();
    }

    public void setPadding(int i9) {
        h hVar = this.B;
        hVar.f236r0 = i9;
        hVar.f237s0 = i9;
        hVar.f238t0 = i9;
        hVar.f239u0 = i9;
        requestLayout();
    }

    public void setPaddingBottom(int i9) {
        this.B.f237s0 = i9;
        requestLayout();
    }

    public void setPaddingLeft(int i9) {
        this.B.f240v0 = i9;
        requestLayout();
    }

    public void setPaddingRight(int i9) {
        this.B.f241w0 = i9;
        requestLayout();
    }

    public void setPaddingTop(int i9) {
        this.B.f236r0 = i9;
        requestLayout();
    }

    public void setVerticalAlign(int i9) {
        this.B.R0 = i9;
        requestLayout();
    }

    public void setVerticalBias(float f9) {
        this.B.J0 = f9;
        requestLayout();
    }

    public void setVerticalGap(int i9) {
        this.B.P0 = i9;
        requestLayout();
    }

    public void setVerticalStyle(int i9) {
        this.B.D0 = i9;
        requestLayout();
    }

    public void setWrapMode(int i9) {
        this.B.S0 = i9;
        requestLayout();
    }
}
