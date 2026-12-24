package u;

import java.util.Iterator;
import java.util.List;
import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class g0 implements e1.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i7.h f8861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f8862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f8863d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q4.a f8864e;

    public g0(int i9, i7.h hVar, float f9, y yVar) {
        this.f8860a = i9;
        this.f8861b = hVar;
        this.f8862c = f9;
        this.f8864e = yVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v8, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // e1.v
    public final e1.w a(e1.y yVar, List list, long j5) {
        String str;
        List list2;
        i0[] i0VarArr;
        e1.i0[] i0VarArr2;
        int i9;
        float f9;
        int i10;
        int i11;
        int i12;
        int i13;
        v4.d.m(yVar, "$this$measure");
        e1.i0[] i0VarArr3 = new e1.i0[list.size()];
        int i14 = this.f8860a;
        i7.h hVar = this.f8861b;
        float f10 = this.f8862c;
        h0 h0Var = new h0(i14, hVar, f10, this.f8863d, this.f8864e, list, i0VarArr3);
        int size = list.size();
        int iH = i14 == 1 ? w1.a.h(j5) : w1.a.g(j5);
        int iF = i14 == 1 ? w1.a.f(j5) : w1.a.e(j5);
        int iG = i14 == 1 ? w1.a.g(j5) : w1.a.h(j5);
        int iE = i14 == 1 ? w1.a.e(j5) : w1.a.f(j5);
        int iG2 = yVar.g(f10);
        int i15 = 0;
        int i16 = 0;
        float f11 = 0.0f;
        int iB = 0;
        int iMin = 0;
        int iMax = 0;
        while (true) {
            str = "orientation";
            list2 = h0Var.f8872e;
            i0VarArr = h0Var.f8874g;
            i0VarArr2 = h0Var.f8873f;
            if (i15 >= size) {
                break;
            }
            e1.u uVar = (e1.u) list2.get(i15);
            i0 i0Var = i0VarArr[i15];
            float f12 = i0Var != null ? i0Var.f8878a : 0.0f;
            if (f12 > 0.0f) {
                f11 += f12;
                i16++;
            } else {
                e1.i0 i0VarA = i0VarArr2[i15];
                if (i0VarA == null) {
                    int i17 = iF == Integer.MAX_VALUE ? Integer.MAX_VALUE : iF - iB;
                    y1.m(i14, "orientation");
                    i0VarA = uVar.a(i14 == 1 ? a6.b.a(0, i17, 0, iE) : a6.b.a(0, iE, 0, i17));
                }
                iMin = Math.min(iG2, (iF - iB) - h0Var.b(i0VarA));
                iB = h0Var.b(i0VarA) + iMin + iB;
                iMax = Math.max(iMax, h0Var.a(i0VarA));
                i0VarArr2[i15] = i0VarA;
            }
            i15++;
        }
        if (i16 == 0) {
            iB -= iMin;
            i11 = size;
            i10 = iMax;
            i12 = 0;
        } else {
            int i18 = (i16 - 1) * iG2;
            int i19 = (((f11 <= 0.0f || iF == Integer.MAX_VALUE) ? iH : iF) - iB) - i18;
            if (f11 > 0.0f) {
                f9 = i19 / f11;
                i9 = 0;
            } else {
                i9 = 0;
                f9 = 0.0f;
            }
            Iterator it = v4.d.v0(i9, size).iterator();
            int iX = 0;
            while (((o7.d) it).f6874u) {
                i0 i0Var2 = i0VarArr[((o7.d) it).b()];
                iX += i8.d.X((i0Var2 != null ? i0Var2.f8878a : 0.0f) * f9);
            }
            int i20 = i19 - iX;
            i10 = iMax;
            int i21 = 0;
            int i22 = 0;
            while (i21 < size) {
                if (i0VarArr2[i21] == null) {
                    e1.u uVar2 = (e1.u) list2.get(i21);
                    i0 i0Var3 = i0VarArr[i21];
                    float f13 = i0Var3 != null ? i0Var3.f8878a : 0.0f;
                    if (f13 <= 0.0f) {
                        throw new IllegalStateException("All weights <= 0 should have placeables".toString());
                    }
                    int i23 = i20 < 0 ? -1 : i20 > 0 ? 1 : 0;
                    int i24 = i20 - i23;
                    int iMax2 = Math.max(0, i8.d.X(f13 * f9) + i23);
                    int i25 = ((i0Var3 == null || i0Var3.f8879b) && iMax2 != Integer.MAX_VALUE) ? iMax2 : 0;
                    y1.m(i14, str);
                    e1.i0 i0VarA2 = uVar2.a(i14 == 1 ? a6.b.a(i25, iMax2, 0, iE) : a6.b.a(0, iE, i25, iMax2));
                    int iB2 = h0Var.b(i0VarA2) + i22;
                    int iMax3 = Math.max(i10, h0Var.a(i0VarA2));
                    i0VarArr2[i21] = i0VarA2;
                    i20 = i24;
                    i10 = iMax3;
                    i22 = iB2;
                } else {
                    i0VarArr = i0VarArr;
                }
                i21++;
                str = str;
                size = size;
                list2 = list2;
                i0VarArr = i0VarArr;
            }
            i11 = size;
            int i26 = i22 + i18;
            int i27 = iF - iB;
            i12 = i26 > i27 ? i27 : i26;
        }
        int iMax4 = Math.max(iB + i12, iH);
        if (iE == Integer.MAX_VALUE || h0Var.f8870c != 2) {
            i13 = 0;
            iE = Math.max(i10, Math.max(iG, 0));
        } else {
            i13 = 0;
        }
        ?? r9 = new int[i11];
        for (int i28 = 0; i28 < i11; i28++) {
            r9[i28] = i13;
        }
        int[] iArr = new int[i11];
        while (i13 < i11) {
            e1.i0 i0Var4 = i0VarArr2[i13];
            v4.d.j(i0Var4);
            iArr[i13] = h0Var.b(i0Var4);
            i13++;
        }
        h0Var.f8869b.i(Integer.valueOf(iMax4), iArr, yVar.getLayoutDirection(), yVar, r9);
        androidx.recyclerview.widget.r rVar = new androidx.recyclerview.widget.r(iE, iMax4, i11, r9);
        if (this.f8860a != 1) {
            int i29 = iE;
            iE = iMax4;
            iMax4 = i29;
        }
        return yVar.f(iMax4, iE, z6.r.f11104s, new p.v(h0Var, rVar, yVar, 6));
    }
}
