package com.nezukosamp.game.ui.widgets.nezukomenu;

import androidx.compose.material3.n;
import androidx.compose.ui.platform.f1;
import androidx.compose.ui.platform.h2;
import b1.h0;
import c0.d0;
import c0.e0;
import c0.m;
import c0.r1;
import c0.s2;
import c0.t2;
import c0.u1;
import e1.v;
import g1.j;
import g1.k;
import i7.c;
import i7.e;
import i7.f;
import j7.h;
import j7.i;
import java.util.Arrays;
import java.util.List;
import n0.g;
import n0.o;
import r.l0;
import r.y1;
import s0.g0;
import s0.z;
import u.c0;
import u.j0;
import u.k0;
import u.r;
import u.s;
import u.w;
import u.x;
import v4.d;
import w0.b1;
import y6.l;

/* JADX INFO: loaded from: classes.dex */
public final class NezukoComponentsKt {

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoComponentsKt$AspectRatioSelector$2, reason: invalid class name */
    public static final class AnonymousClass2 extends i implements e {
        final /* synthetic */ int $$changed;
        final /* synthetic */ c $onSelect;
        final /* synthetic */ List<String> $options;
        final /* synthetic */ int $selectedIndex;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(List<String> list, int i9, c cVar, int i10) {
            super(2);
            this.$options = list;
            this.$selectedIndex = i9;
            this.$onSelect = cVar;
            this.$$changed = i10;
        }

        @Override // i7.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((m) obj, ((Number) obj2).intValue());
            return l.f10897a;
        }

        public final void invoke(m mVar, int i9) {
            NezukoComponentsKt.AspectRatioSelector(this.$options, this.$selectedIndex, this.$onSelect, mVar, e0.H(this.$$changed | 1));
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoComponentsKt$CompactSwitch$3, reason: invalid class name */
    public static final class AnonymousClass3 extends i implements e {
        final /* synthetic */ int $$changed;
        final /* synthetic */ boolean $checked;
        final /* synthetic */ c $onCheckedChange;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(boolean z, c cVar, int i9) {
            super(2);
            this.$checked = z;
            this.$onCheckedChange = cVar;
            this.$$changed = i9;
        }

        @Override // i7.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((m) obj, ((Number) obj2).intValue());
            return l.f10897a;
        }

        public final void invoke(m mVar, int i9) {
            NezukoComponentsKt.CompactSwitch(this.$checked, this.$onCheckedChange, mVar, e0.H(this.$$changed | 1));
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoComponentsKt$ComponentsPreview$1, reason: invalid class name */
    public static final class AnonymousClass1 extends i implements e {
        final /* synthetic */ int $$changed;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i9) {
            super(2);
            this.$$changed = i9;
        }

        @Override // i7.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((m) obj, ((Number) obj2).intValue());
            return l.f10897a;
        }

        public final void invoke(m mVar, int i9) {
            NezukoComponentsKt.ComponentsPreview(mVar, e0.H(this.$$changed | 1));
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoComponentsKt$HeaderSection$2, reason: invalid class name and case insensitive filesystem */
    public static final class C00012 extends i implements e {
        final /* synthetic */ int $$changed;
        final /* synthetic */ i7.a $onClose;
        final /* synthetic */ i7.a $onReset;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00012(i7.a aVar, i7.a aVar2, int i9) {
            super(2);
            this.$onReset = aVar;
            this.$onClose = aVar2;
            this.$$changed = i9;
        }

        @Override // i7.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((m) obj, ((Number) obj2).intValue());
            return l.f10897a;
        }

        public final void invoke(m mVar, int i9) {
            NezukoComponentsKt.HeaderSection(this.$onReset, this.$onClose, mVar, e0.H(this.$$changed | 1));
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoComponentsKt$NezukoCustomSlider$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00021 extends i implements c {
        public static final C00021 INSTANCE = new C00021();

        public C00021() {
            super(1);
        }

        @Override // i7.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return l.f10897a;
        }

        public final void invoke(boolean z) {
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoComponentsKt$NezukoCustomSlider$2, reason: invalid class name and case insensitive filesystem */
    public static final class C00032 extends i implements f {
        final /* synthetic */ boolean $isDecimal;
        final /* synthetic */ c $onDragStateChange;
        final /* synthetic */ c $onValueChange;
        final /* synthetic */ o7.b $range;
        final /* synthetic */ float $step;
        final /* synthetic */ float $value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00032(o7.b bVar, float f9, float f10, c cVar, boolean z, c cVar2) {
            super(3);
            this.$range = bVar;
            this.$value = f9;
            this.$step = f10;
            this.$onDragStateChange = cVar;
            this.$isDecimal = z;
            this.$onValueChange = cVar2;
        }

        @Override // i7.f
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((r) obj, (m) obj2, ((Number) obj3).intValue());
            return l.f10897a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v13 */
        /* JADX WARN: Type inference failed for: r8v14, types: [boolean] */
        /* JADX WARN: Type inference failed for: r8v27 */
        public final void invoke(r rVar, m mVar, int i9) {
            char c9;
            ?? r8;
            d0 d0Var;
            d.m(rVar, "$this$BoxWithConstraints");
            if ((((i9 & 14) == 0 ? i9 | (((d0) mVar).e(rVar) ? 4 : 2) : i9) & 91) == 18) {
                d0 d0Var2 = (d0) mVar;
                if (d0Var2.x()) {
                    d0Var2.P();
                    return;
                }
            }
            float f9 = w1.a.f(((s) rVar).f8924b);
            if (f9 < 1.0f) {
                f9 = 1.0f;
            }
            float fFloatValue = Float.valueOf(((o7.a) this.$range).f6868b).floatValue() - Float.valueOf(((o7.a) this.$range).f6867a).floatValue();
            if (fFloatValue < 1.0f) {
                fFloatValue = 1.0f;
            }
            float fT = d.t((this.$value - Float.valueOf(((o7.a) this.$range).f6867a).floatValue()) / fFloatValue, 0.0f, 1.0f);
            n0.l lVar = n0.l.f6638s;
            float f10 = 6;
            float f11 = 3;
            o oVarB = androidx.compose.ui.draw.a.b(k0.c(k0.b(lVar, 1.0f), f10), w.f.a(f11));
            long nezukoCardInner = NezukoStateKt.getNezukoCardInner();
            l0 l0Var = z.f8414a;
            u.o.a(s7.z.q(h.l(oVarB, nezukoCardInner, l0Var), (float) 0.8d, NezukoStateKt.getNezukoBorder(), w.f.a(f11)), mVar, 0);
            u.o.a(h.l(androidx.compose.ui.draw.a.b(k0.c(k0.b(lVar, fT), f10), w.f.a(f11)), NezukoStateKt.getNezukoPinkPrimary(), l0Var), mVar, 0);
            d0 d0Var3 = (d0) mVar;
            float f12 = 14;
            float fR = f9 - ((w1.b) d0Var3.k(f1.f973e)).r(f12);
            float f13 = (fR >= 1.0f ? fR : 1.0f) * fT;
            o oVarA = k0.a();
            o7.b bVar = this.$range;
            Float fValueOf = Float.valueOf(this.$step);
            c cVar = this.$onValueChange;
            Object[] objArr = {this.$onDragStateChange, Float.valueOf(f9), this.$range, Float.valueOf(fFloatValue), Boolean.valueOf(this.$isDecimal), Float.valueOf(this.$step), cVar};
            c cVar2 = this.$onDragStateChange;
            o7.b bVar2 = this.$range;
            boolean z = this.$isDecimal;
            float f14 = this.$step;
            d0Var3.U(-568225417);
            int i10 = 0;
            boolean zE = false;
            for (int i11 = 7; i10 < i11; i11 = 7) {
                zE |= d0Var3.e(objArr[i10]);
                i10++;
            }
            Object objA = d0Var3.A();
            s5.e eVar = c0.l.f2533s;
            if (zE || objA == eVar) {
                c9 = 3;
                d0 d0Var4 = d0Var3;
                objA = new NezukoComponentsKt$NezukoCustomSlider$2$1$1(cVar2, f9, bVar2, fFloatValue, z, f14, cVar, null);
                d0Var4.e0(objA);
                r8 = 0;
                d0Var = d0Var4;
            } else {
                d0Var = d0Var3;
                r8 = 0;
                c9 = 3;
            }
            d0Var.q(r8);
            o oVarB2 = h0.b(oVarA, bVar, fValueOf, (e) objA);
            o7.b bVar3 = this.$range;
            Float fValueOf2 = Float.valueOf(this.$step);
            Object[] objArr2 = new Object[7];
            objArr2[r8] = this.$onDragStateChange;
            objArr2[1] = Float.valueOf(f9);
            objArr2[2] = this.$range;
            objArr2[c9] = Float.valueOf(fFloatValue);
            objArr2[4] = Boolean.valueOf(this.$isDecimal);
            objArr2[5] = Float.valueOf(this.$step);
            c cVar3 = this.$onValueChange;
            objArr2[6] = cVar3;
            c cVar4 = this.$onDragStateChange;
            o7.b bVar4 = this.$range;
            boolean z8 = this.$isDecimal;
            float f15 = this.$step;
            d0Var.U(-568225417);
            boolean zE2 = false;
            for (int i12 = 0; i12 < 7; i12++) {
                zE2 |= d0Var.e(objArr2[i12]);
            }
            Object objA2 = d0Var.A();
            if (zE2 || objA2 == eVar) {
                NezukoComponentsKt$NezukoCustomSlider$2$2$1 nezukoComponentsKt$NezukoCustomSlider$2$2$1 = new NezukoComponentsKt$NezukoCustomSlider$2$2$1(cVar4, f9, bVar4, fFloatValue, z8, f15, cVar3, null);
                d0Var.e0(nezukoComponentsKt$NezukoCustomSlider$2$2$1);
                objA2 = nezukoComponentsKt$NezukoCustomSlider$2$2$1;
            }
            d0Var.q(false);
            u.o.a(h0.b(oVarB2, bVar3, fValueOf2, (e) objA2), mVar, 0);
            o oVarC = k0.c(k0.e(new c0(((w1.b) d0Var.k(f1.f973e)).E(f13), 0), f12), 18);
            float f16 = 4;
            u.o.a(s7.z.q(h.l(androidx.compose.ui.draw.a.b(oVarC, w.f.a(f16)), s0.r.f8398c, l0Var), 1, NezukoStateKt.getNezukoPinkPrimary(), w.f.a(f16)), mVar, 0);
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoComponentsKt$NezukoCustomSlider$3, reason: invalid class name and case insensitive filesystem */
    public static final class C00043 extends i implements e {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ boolean $isDecimal;
        final /* synthetic */ o $modifier;
        final /* synthetic */ c $onDragStateChange;
        final /* synthetic */ c $onValueChange;
        final /* synthetic */ o7.b $range;
        final /* synthetic */ float $step;
        final /* synthetic */ float $value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00043(float f9, o7.b bVar, float f10, boolean z, c cVar, c cVar2, o oVar, int i9, int i10) {
            super(2);
            this.$value = f9;
            this.$range = bVar;
            this.$step = f10;
            this.$isDecimal = z;
            this.$onValueChange = cVar;
            this.$onDragStateChange = cVar2;
            this.$modifier = oVar;
            this.$$changed = i9;
            this.$$default = i10;
        }

        @Override // i7.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((m) obj, ((Number) obj2).intValue());
            return l.f10897a;
        }

        public final void invoke(m mVar, int i9) {
            NezukoComponentsKt.NezukoCustomSlider(this.$value, this.$range, this.$step, this.$isDecimal, this.$onValueChange, this.$onDragStateChange, this.$modifier, mVar, e0.H(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoComponentsKt$PrecisionSliderItem$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00051 extends i implements c {
        public static final C00051 INSTANCE = new C00051();

        public C00051() {
            super(1);
        }

        @Override // i7.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return l.f10897a;
        }

        public final void invoke(boolean z) {
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoComponentsKt$PrecisionSliderItem$3, reason: invalid class name and case insensitive filesystem */
    public static final class C00063 extends i implements e {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ boolean $isDecimal;
        final /* synthetic */ String $label;
        final /* synthetic */ c $onDragStateChange;
        final /* synthetic */ c $onValueChange;
        final /* synthetic */ o7.b $range;
        final /* synthetic */ float $step;
        final /* synthetic */ String $unit;
        final /* synthetic */ float $value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00063(String str, float f9, o7.b bVar, float f10, String str2, boolean z, c cVar, c cVar2, int i9, int i10) {
            super(2);
            this.$label = str;
            this.$value = f9;
            this.$range = bVar;
            this.$step = f10;
            this.$unit = str2;
            this.$isDecimal = z;
            this.$onValueChange = cVar;
            this.$onDragStateChange = cVar2;
            this.$$changed = i9;
            this.$$default = i10;
        }

        @Override // i7.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((m) obj, ((Number) obj2).intValue());
            return l.f10897a;
        }

        public final void invoke(m mVar, int i9) {
            NezukoComponentsKt.PrecisionSliderItem(this.$label, this.$value, this.$range, this.$step, this.$unit, this.$isDecimal, this.$onValueChange, this.$onDragStateChange, mVar, e0.H(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoComponentsKt$PresetChip$3, reason: invalid class name and case insensitive filesystem */
    public static final class C00073 extends i implements e {
        final /* synthetic */ int $$changed;
        final /* synthetic */ String $label;
        final /* synthetic */ i7.a $onClick;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00073(String str, i7.a aVar, int i9) {
            super(2);
            this.$label = str;
            this.$onClick = aVar;
            this.$$changed = i9;
        }

        @Override // i7.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((m) obj, ((Number) obj2).intValue());
            return l.f10897a;
        }

        public final void invoke(m mVar, int i9) {
            NezukoComponentsKt.PresetChip(this.$label, this.$onClick, mVar, e0.H(this.$$changed | 1));
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoComponentsKt$SectionCard$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00081 extends i implements f {
        final /* synthetic */ int $$dirty;
        final /* synthetic */ f $content;
        final /* synthetic */ w0.e $icon;
        final /* synthetic */ String $title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00081(f fVar, int i9, w0.e eVar, String str) {
            super(3);
            this.$content = fVar;
            this.$$dirty = i9;
            this.$icon = eVar;
            this.$title = str;
        }

        @Override // i7.f
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((w) obj, (m) obj2, ((Number) obj3).intValue());
            return l.f10897a;
        }

        public final void invoke(w wVar, m mVar, int i9) {
            d.m(wVar, "$this$Card");
            if ((i9 & 81) == 16) {
                d0 d0Var = (d0) mVar;
                if (d0Var.x()) {
                    d0Var.P();
                    return;
                }
            }
            n0.l lVar = n0.l.f6638s;
            o oVarG = s7.z.G(k0.b(lVar, 1.0f), 8);
            f fVar = this.$content;
            int i10 = this.$$dirty;
            w0.e eVar = this.$icon;
            String str = this.$title;
            d0 d0Var2 = (d0) mVar;
            d0Var2.U(-483455358);
            v vVarA = u.v.a(u.h.f8866b, d0Var2);
            d0Var2.U(-1323940314);
            t2 t2Var = f1.f973e;
            w1.b bVar = (w1.b) d0Var2.k(t2Var);
            t2 t2Var2 = f1.f979k;
            w1.i iVar = (w1.i) d0Var2.k(t2Var2);
            t2 t2Var3 = f1.f984p;
            h2 h2Var = (h2) d0Var2.k(t2Var3);
            g1.m.f4551k.getClass();
            k kVar = g1.l.f4535b;
            j0.b bVarG = androidx.compose.ui.layout.a.g(oVarG);
            boolean z = d0Var2.f2429a instanceof c0.e;
            if (!z) {
                e0.w();
                throw null;
            }
            d0Var2.W();
            if (d0Var2.L) {
                d0Var2.l(kVar);
            } else {
                d0Var2.g0();
            }
            d0Var2.f2452x = false;
            j jVar = g1.l.f4538e;
            e0.G(d0Var2, vVarA, jVar);
            j jVar2 = g1.l.f4537d;
            e0.G(d0Var2, bVar, jVar2);
            j jVar3 = g1.l.f4539f;
            e0.G(d0Var2, iVar, jVar3);
            j jVar4 = g1.l.f4540g;
            y1.l(0, bVarG, y1.h(d0Var2, h2Var, jVar4, d0Var2), d0Var2, 2058660585);
            x xVar = x.f8931a;
            n0.f fVar2 = n0.a.f6627y;
            float f9 = 6;
            u.e eVar2 = new u.e(f9);
            d0Var2.U(693286680);
            v vVarA2 = j0.a(eVar2, fVar2, d0Var2);
            d0Var2.U(-1323940314);
            w1.b bVar2 = (w1.b) d0Var2.k(t2Var);
            w1.i iVar2 = (w1.i) d0Var2.k(t2Var2);
            h2 h2Var2 = (h2) d0Var2.k(t2Var3);
            j0.b bVarG2 = androidx.compose.ui.layout.a.g(lVar);
            if (!z) {
                e0.w();
                throw null;
            }
            d0Var2.W();
            if (d0Var2.L) {
                d0Var2.l(kVar);
            } else {
                d0Var2.g0();
            }
            d0Var2.f2452x = false;
            e0.G(d0Var2, vVarA2, jVar);
            e0.G(d0Var2, bVar2, jVar2);
            e0.G(d0Var2, iVar2, jVar3);
            bVarG2.invoke(y1.h(d0Var2, h2Var2, jVar4, d0Var2), d0Var2, 0);
            d0Var2.U(2058660585);
            int i11 = i10 >> 3;
            n.b(eVar, null, k0.d(lVar, 14), NezukoStateKt.getNezukoPinkPrimary(), d0Var2, (i11 & 14) | 3504, 0);
            androidx.compose.material3.c0.b(str, null, NezukoStateKt.getNezukoPinkPrimary(), s4.h.L(11), null, p1.l.f7034x, null, s4.h.K(0.3d), null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (14 & i10) | 12782976, 0, 130898);
            a2.a.t(d0Var2, false, true, false, false);
            h.d(k0.c(lVar, 4), d0Var2);
            s7.z.d(null, (float) 0.8d, NezukoStateKt.getNezukoBorder(), d0Var2, 432, 1);
            h.d(k0.c(lVar, f9), d0Var2);
            fVar.invoke(xVar, d0Var2, Integer.valueOf((i11 & 112) | 6));
            d0Var2.q(false);
            d0Var2.q(true);
            d0Var2.q(false);
            d0Var2.q(false);
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoComponentsKt$SectionCard$2, reason: invalid class name and case insensitive filesystem */
    public static final class C00092 extends i implements e {
        final /* synthetic */ int $$changed;
        final /* synthetic */ f $content;
        final /* synthetic */ w0.e $icon;
        final /* synthetic */ String $title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00092(String str, w0.e eVar, f fVar, int i9) {
            super(2);
            this.$title = str;
            this.$icon = eVar;
            this.$content = fVar;
            this.$$changed = i9;
        }

        @Override // i7.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((m) obj, ((Number) obj2).intValue());
            return l.f10897a;
        }

        public final void invoke(m mVar, int i9) {
            NezukoComponentsKt.SectionCard(this.$title, this.$icon, this.$content, mVar, e0.H(this.$$changed | 1));
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoComponentsKt$ToggleItem$2, reason: invalid class name and case insensitive filesystem */
    public static final class C00102 extends i implements e {
        final /* synthetic */ int $$changed;
        final /* synthetic */ boolean $checked;
        final /* synthetic */ String $label;
        final /* synthetic */ c $onCheckedChange;
        final /* synthetic */ String $subtitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00102(String str, String str2, boolean z, c cVar, int i9) {
            super(2);
            this.$label = str;
            this.$subtitle = str2;
            this.$checked = z;
            this.$onCheckedChange = cVar;
            this.$$changed = i9;
        }

        @Override // i7.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((m) obj, ((Number) obj2).intValue());
            return l.f10897a;
        }

        public final void invoke(m mVar, int i9) {
            NezukoComponentsKt.ToggleItem(this.$label, this.$subtitle, this.$checked, this.$onCheckedChange, mVar, e0.H(this.$$changed | 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v3 */
    public static final void AspectRatioSelector(List<String> list, int i9, c cVar, m mVar, int i10) {
        d.m(list, "options");
        d.m(cVar, "onSelect");
        d0 d0Var = (d0) mVar;
        d0Var.V(-945016302);
        float f9 = 6;
        o oVarB = androidx.compose.ui.draw.a.b(k0.b(n0.l.f6638s, 1.0f), w.f.a(f9));
        long nezukoCardInner = NezukoStateKt.getNezukoCardInner();
        l0 l0Var = z.f8414a;
        o oVarQ = s7.z.q(h.l(oVarB, nezukoCardInner, l0Var), 1, NezukoStateKt.getNezukoBorder(), w.f.a(f9));
        float f10 = 2;
        o oVarG = s7.z.G(oVarQ, f10);
        u.c cVar2 = u.h.f8865a;
        u.e eVar = new u.e(f10);
        d0Var.U(693286680);
        v vVarA = j0.a(eVar, n0.a.f6626x, d0Var);
        int i11 = -1323940314;
        d0Var.U(-1323940314);
        w1.b bVar = (w1.b) d0Var.k(f1.f973e);
        w1.i iVar = (w1.i) d0Var.k(f1.f979k);
        h2 h2Var = (h2) d0Var.k(f1.f984p);
        g1.m.f4551k.getClass();
        k kVar = g1.l.f4535b;
        j0.b bVarG = androidx.compose.ui.layout.a.g(oVarG);
        boolean z = d0Var.f2429a instanceof c0.e;
        if (!z) {
            e0.w();
            throw null;
        }
        d0Var.W();
        if (d0Var.L) {
            d0Var.l(kVar);
        } else {
            d0Var.g0();
        }
        ?? r14 = 0;
        d0Var.f2452x = false;
        e0.G(d0Var, vVarA, g1.l.f4538e);
        e0.G(d0Var, bVar, g1.l.f4537d);
        e0.G(d0Var, iVar, g1.l.f4539f);
        y1.l(0, bVarG, y1.h(d0Var, h2Var, g1.l.f4540g, d0Var), d0Var, 2058660585);
        d0Var.U(-1740266793);
        int i12 = 0;
        d0 d0Var2 = d0Var;
        for (Object obj : list) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                d.p0();
                throw null;
            }
            String str = (String) obj;
            boolean z8 = i12 == i9;
            float f11 = 5;
            boolean z9 = z8;
            o oVarL = h.l(androidx.compose.ui.draw.a.b(y1.q(), w.f.a(f11)), z8 ? NezukoStateKt.getNezukoPinkPrimary() : s0.r.f8401f, l0Var);
            Integer numValueOf = Integer.valueOf(i12);
            d0Var2.U(511388516);
            boolean zE = d0Var2.e(numValueOf) | d0Var2.e(cVar);
            Object objA = d0Var2.A();
            if (zE || objA == c0.l.f2533s) {
                objA = new NezukoComponentsKt$AspectRatioSelector$1$1$1$1(cVar, i12);
                d0Var2.e0(objA);
            }
            d0Var2.q(r14);
            o oVarH = s7.z.H(s7.z.w(oVarL, (i7.a) objA), (float) r14, f11);
            g gVar = n0.a.f6623u;
            d0Var2.U(733328855);
            v vVarB = u.o.b(gVar, r14, d0Var2);
            d0Var2.U(i11);
            w1.b bVar2 = (w1.b) d0Var2.k(f1.f973e);
            w1.i iVar2 = (w1.i) d0Var2.k(f1.f979k);
            h2 h2Var2 = (h2) d0Var2.k(f1.f984p);
            g1.m.f4551k.getClass();
            k kVar2 = g1.l.f4535b;
            j0.b bVarG2 = androidx.compose.ui.layout.a.g(oVarH);
            if (!z) {
                e0.w();
                throw null;
            }
            d0Var2.W();
            if (d0Var2.L) {
                d0Var2.l(kVar2);
            } else {
                d0Var2.g0();
            }
            d0Var2.f2452x = r14;
            e0.G(d0Var2, vVarB, g1.l.f4538e);
            e0.G(d0Var2, bVar2, g1.l.f4537d);
            e0.G(d0Var2, iVar2, g1.l.f4539f);
            y1.l(r14, bVarG2, y1.h(d0Var2, h2Var2, g1.l.f4540g, d0Var2), d0Var2, 2058660585);
            d0 d0Var3 = d0Var2;
            androidx.compose.material3.c0.b(str, null, z9 ? s0.r.f8398c : NezukoStateKt.getNezukoTextMuted(), s4.h.L(10), null, z9 ? p1.l.f7034x : p1.l.f7031u, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var3, 3072, 0, 131026);
            a2.a.t(d0Var3, false, true, false, false);
            d0Var2 = d0Var3;
            i12 = i13;
            l0Var = l0Var;
            z = z;
            i11 = -1323940314;
            r14 = 0;
        }
        d0 d0Var4 = d0Var2;
        a2.a.t(d0Var4, false, false, true, false);
        d0Var4.q(false);
        u1 u1VarS = d0Var4.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new AnonymousClass2(list, i9, cVar, i10);
    }

    public static final void CompactSwitch(boolean z, c cVar, m mVar, int i9) {
        int i10;
        d.m(cVar, "onCheckedChange");
        d0 d0Var = (d0) mVar;
        d0Var.V(1800741078);
        if ((i9 & 14) == 0) {
            i10 = (d0Var.f(z) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        if ((i9 & 112) == 0) {
            i10 |= d0Var.g(cVar) ? 32 : 16;
        }
        if ((i10 & 91) == 18 && d0Var.x()) {
            d0Var.P();
        } else {
            g gVar = z ? n0.a.f6624v : n0.a.f6622t;
            n0.l lVar = n0.l.f6638s;
            float f9 = 10;
            o oVarB = androidx.compose.ui.draw.a.b(k0.c(k0.e(lVar, 36), 20), w.f.a(f9));
            long nezukoPinkPrimary = z ? NezukoStateKt.getNezukoPinkPrimary() : NezukoStateKt.getNezukoCardInner();
            l0 l0Var = z.f8414a;
            o oVarQ = s7.z.q(h.l(oVarB, nezukoPinkPrimary, l0Var), 1, z ? NezukoStateKt.getNezukoPinkSecondary() : NezukoStateKt.getNezukoBorder(), w.f.a(f9));
            Boolean boolValueOf = Boolean.valueOf(z);
            d0Var.U(511388516);
            boolean zE = d0Var.e(boolValueOf) | d0Var.e(cVar);
            Object objA = d0Var.A();
            if (zE || objA == c0.l.f2533s) {
                objA = new NezukoComponentsKt$CompactSwitch$1$1(cVar, z);
                d0Var.e0(objA);
            }
            d0Var.q(false);
            o oVarG = s7.z.G(s7.z.w(oVarQ, (i7.a) objA), 2);
            d0Var.U(733328855);
            v vVarB = u.o.b(gVar, false, d0Var);
            d0Var.U(-1323940314);
            w1.b bVar = (w1.b) d0Var.k(f1.f973e);
            w1.i iVar = (w1.i) d0Var.k(f1.f979k);
            h2 h2Var = (h2) d0Var.k(f1.f984p);
            g1.m.f4551k.getClass();
            k kVar = g1.l.f4535b;
            j0.b bVarG = androidx.compose.ui.layout.a.g(oVarG);
            if (!(d0Var.f2429a instanceof c0.e)) {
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
            e0.G(d0Var, vVarB, g1.l.f4538e);
            e0.G(d0Var, bVar, g1.l.f4537d);
            e0.G(d0Var, iVar, g1.l.f4539f);
            y1.l(0, bVarG, y1.h(d0Var, h2Var, g1.l.f4540g, d0Var), d0Var, 2058660585);
            u.o.a(h.l(androidx.compose.ui.draw.a.b(k0.d(lVar, 16), w.f.f9404a), s0.r.f8398c, l0Var), d0Var, 0);
            d0Var.q(false);
            d0Var.q(true);
            d0Var.q(false);
            d0Var.q(false);
        }
        u1 u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new AnonymousClass3(z, cVar, i9);
    }

    public static final void ComponentsPreview(m mVar, int i9) {
        d0 d0Var = (d0) mVar;
        d0Var.V(1201538596);
        if (i9 == 0 && d0Var.x()) {
            d0Var.P();
        } else {
            NezukoStateKt.NezukoTheme(ComposableSingletons$NezukoComponentsKt.INSTANCE.m29getLambda4$app_release(), d0Var, 6);
        }
        u1 u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new AnonymousClass1(i9);
    }

    public static final void HeaderSection(i7.a aVar, i7.a aVar2, m mVar, int i9) {
        int i10;
        k kVar;
        d0 d0Var;
        d.m(aVar, "onReset");
        d.m(aVar2, "onClose");
        d0 d0Var2 = (d0) mVar;
        d0Var2.V(-2070670170);
        if ((i9 & 14) == 0) {
            i10 = (d0Var2.g(aVar) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        if ((i9 & 112) == 0) {
            i10 |= d0Var2.g(aVar2) ? 32 : 16;
        }
        int i11 = i10;
        if ((i11 & 91) == 18 && d0Var2.x()) {
            d0Var2.P();
            d0Var = d0Var2;
        } else {
            n0.l lVar = n0.l.f6638s;
            o oVarB = k0.b(lVar, 1.0f);
            u.b bVar = u.h.f8867c;
            n0.f fVar = n0.a.f6627y;
            d0Var2.U(693286680);
            v vVarA = j0.a(bVar, fVar, d0Var2);
            d0Var2.U(-1323940314);
            t2 t2Var = f1.f973e;
            w1.b bVar2 = (w1.b) d0Var2.k(t2Var);
            t2 t2Var2 = f1.f979k;
            w1.i iVar = (w1.i) d0Var2.k(t2Var2);
            t2 t2Var3 = f1.f984p;
            h2 h2Var = (h2) d0Var2.k(t2Var3);
            g1.m.f4551k.getClass();
            k kVar2 = g1.l.f4535b;
            j0.b bVarG = androidx.compose.ui.layout.a.g(oVarB);
            c0.e eVar = d0Var2.f2429a;
            boolean z = eVar instanceof c0.e;
            if (!z) {
                e0.w();
                throw null;
            }
            d0Var2.W();
            if (d0Var2.L) {
                d0Var2.l(kVar2);
            } else {
                d0Var2.g0();
            }
            d0Var2.f2452x = false;
            j jVar = g1.l.f4538e;
            e0.G(d0Var2, vVarA, jVar);
            j jVar2 = g1.l.f4537d;
            e0.G(d0Var2, bVar2, jVar2);
            j jVar3 = g1.l.f4539f;
            e0.G(d0Var2, iVar, jVar3);
            j jVar4 = g1.l.f4540g;
            y1.l(0, bVarG, y1.h(d0Var2, h2Var, jVar4, d0Var2), d0Var2, 2058660585);
            u.e eVar2 = new u.e(8);
            d0Var2.U(693286680);
            v vVarA2 = j0.a(eVar2, fVar, d0Var2);
            d0Var2.U(-1323940314);
            w1.b bVar3 = (w1.b) d0Var2.k(t2Var);
            w1.i iVar2 = (w1.i) d0Var2.k(t2Var2);
            h2 h2Var2 = (h2) d0Var2.k(t2Var3);
            j0.b bVarG2 = androidx.compose.ui.layout.a.g(lVar);
            if (!z) {
                e0.w();
                throw null;
            }
            d0Var2.W();
            if (d0Var2.L) {
                d0Var2.l(kVar2);
            } else {
                d0Var2.g0();
            }
            d0Var2.f2452x = false;
            e0.G(d0Var2, vVarA2, jVar);
            e0.G(d0Var2, bVar3, jVar2);
            e0.G(d0Var2, iVar2, jVar3);
            y1.l(0, bVarG2, y1.h(d0Var2, h2Var2, jVar4, d0Var2), d0Var2, 2058660585);
            float f9 = 6;
            o oVarB2 = androidx.compose.ui.draw.a.b(k0.d(lVar, 30), w.f.a(f9));
            long nezukoPinkPrimary = NezukoStateKt.getNezukoPinkPrimary();
            l0 l0Var = z.f8414a;
            float f10 = 1;
            o oVarQ = s7.z.q(h.l(oVarB2, nezukoPinkPrimary, l0Var), f10, NezukoStateKt.getNezukoPinkSecondary(), w.f.a(f9));
            g gVar = n0.a.f6623u;
            d0Var2.U(733328855);
            v vVarB = u.o.b(gVar, false, d0Var2);
            d0Var2.U(-1323940314);
            w1.b bVar4 = (w1.b) d0Var2.k(t2Var);
            w1.i iVar3 = (w1.i) d0Var2.k(t2Var2);
            h2 h2Var3 = (h2) d0Var2.k(t2Var3);
            j0.b bVarG3 = androidx.compose.ui.layout.a.g(oVarQ);
            if (!z) {
                e0.w();
                throw null;
            }
            d0Var2.W();
            if (d0Var2.L) {
                d0Var2.l(kVar2);
            } else {
                d0Var2.g0();
            }
            d0Var2.f2452x = false;
            e0.G(d0Var2, vVarB, jVar);
            e0.G(d0Var2, bVar4, jVar2);
            e0.G(d0Var2, iVar3, jVar3);
            y1.l(0, bVarG3, y1.h(d0Var2, h2Var3, jVar4, d0Var2), d0Var2, 2058660585);
            w0.e eVarB = d.f9160b;
            if (eVarB == null) {
                w0.d dVar = new w0.d("Filled.Settings");
                int i12 = b1.f9434a;
                g0 g0Var = new g0(s0.r.f8397b);
                r1 r1Var = new r1(0);
                r1Var.i(19.14f, 12.94f);
                r1Var.d(0.04f, -0.3f, 0.06f, -0.61f, 0.06f, -0.94f);
                r1Var.d(0.0f, -0.32f, -0.02f, -0.64f, -0.07f, -0.94f);
                r1Var.h(2.03f, -1.58f);
                r1Var.d(0.18f, -0.14f, 0.23f, -0.41f, 0.12f, -0.61f);
                r1Var.h(-1.92f, -3.32f);
                r1Var.d(-0.12f, -0.22f, -0.37f, -0.29f, -0.59f, -0.22f);
                r1Var.h(-2.39f, 0.96f);
                r1Var.d(-0.5f, -0.38f, -1.03f, -0.7f, -1.62f, -0.94f);
                r1Var.g(14.4f, 2.81f);
                r1Var.d(-0.04f, -0.24f, -0.24f, -0.41f, -0.48f, -0.41f);
                r1Var.f(-3.84f);
                r1Var.d(-0.24f, 0.0f, -0.43f, 0.17f, -0.47f, 0.41f);
                r1Var.g(9.25f, 5.35f);
                r1Var.c(8.66f, 5.59f, 8.12f, 5.92f, 7.63f, 6.29f);
                r1Var.g(5.24f, 5.33f);
                r1Var.d(-0.22f, -0.08f, -0.47f, 0.0f, -0.59f, 0.22f);
                r1Var.g(2.74f, 8.87f);
                r1Var.c(2.62f, 9.08f, 2.66f, 9.34f, 2.86f, 9.48f);
                r1Var.h(2.03f, 1.58f);
                r1Var.c(4.84f, 11.36f, 4.8f, 11.69f, 4.8f, 12.0f);
                r1Var.j(0.02f, 0.64f, 0.07f, 0.94f);
                r1Var.h(-2.03f, 1.58f);
                r1Var.d(-0.18f, 0.14f, -0.23f, 0.41f, -0.12f, 0.61f);
                r1Var.h(1.92f, 3.32f);
                r1Var.d(0.12f, 0.22f, 0.37f, 0.29f, 0.59f, 0.22f);
                r1Var.h(2.39f, -0.96f);
                r1Var.d(0.5f, 0.38f, 1.03f, 0.7f, 1.62f, 0.94f);
                r1Var.h(0.36f, 2.54f);
                r1Var.d(0.05f, 0.24f, 0.24f, 0.41f, 0.48f, 0.41f);
                r1Var.f(3.84f);
                r1Var.d(0.24f, 0.0f, 0.44f, -0.17f, 0.47f, -0.41f);
                r1Var.h(0.36f, -2.54f);
                r1Var.d(0.59f, -0.24f, 1.13f, -0.56f, 1.62f, -0.94f);
                r1Var.h(2.39f, 0.96f);
                r1Var.d(0.22f, 0.08f, 0.47f, 0.0f, 0.59f, -0.22f);
                r1Var.h(1.92f, -3.32f);
                r1Var.d(0.12f, -0.22f, 0.07f, -0.47f, -0.12f, -0.61f);
                r1Var.g(19.14f, 12.94f);
                r1Var.b();
                r1Var.i(12.0f, 15.6f);
                r1Var.d(-1.98f, 0.0f, -3.6f, -1.62f, -3.6f, -3.6f);
                r1Var.j(1.62f, -3.6f, 3.6f, -3.6f);
                r1Var.j(3.6f, 1.62f, 3.6f, 3.6f);
                w0.m mVar2 = new w0.m(13.98f, 15.6f, 12.0f, 15.6f);
                List list = r1Var.f2607a;
                list.add(mVar2);
                r1Var.b();
                w0.d.a(dVar, list, g0Var);
                eVarB = dVar.b();
                d.f9160b = eVarB;
            }
            n.b(eVarB, "Menu Icon", k0.d(lVar, 16), s0.r.f8398c, d0Var2, 3504, 0);
            a2.a.t(d0Var2, false, true, false, false);
            d0Var2.U(-483455358);
            v vVarA3 = u.v.a(u.h.f8866b, d0Var2);
            d0Var2.U(-1323940314);
            w1.b bVar5 = (w1.b) d0Var2.k(t2Var);
            w1.i iVar4 = (w1.i) d0Var2.k(t2Var2);
            h2 h2Var4 = (h2) d0Var2.k(t2Var3);
            j0.b bVarG4 = androidx.compose.ui.layout.a.g(lVar);
            if (!z) {
                e0.w();
                throw null;
            }
            d0Var2.W();
            if (d0Var2.L) {
                kVar = kVar2;
                d0Var2.l(kVar);
            } else {
                kVar = kVar2;
                d0Var2.g0();
            }
            d0Var2.f2452x = false;
            e0.G(d0Var2, vVarA3, jVar);
            e0.G(d0Var2, bVar5, jVar2);
            e0.G(d0Var2, iVar4, jVar3);
            y1.l(0, bVarG4, y1.h(d0Var2, h2Var4, jVar4, d0Var2), d0Var2, 2058660585);
            d0Var2.U(693286680);
            v vVarA4 = j0.a(u.h.f8865a, fVar, d0Var2);
            d0Var2.U(-1323940314);
            w1.b bVar6 = (w1.b) d0Var2.k(t2Var);
            w1.i iVar5 = (w1.i) d0Var2.k(t2Var2);
            h2 h2Var5 = (h2) d0Var2.k(t2Var3);
            j0.b bVarG5 = androidx.compose.ui.layout.a.g(lVar);
            if (!z) {
                e0.w();
                throw null;
            }
            d0Var2.W();
            if (d0Var2.L) {
                d0Var2.l(kVar);
            } else {
                d0Var2.g0();
            }
            d0Var2.f2452x = false;
            e0.G(d0Var2, vVarA4, jVar);
            e0.G(d0Var2, bVar6, jVar2);
            e0.G(d0Var2, iVar5, jVar3);
            bVarG5.invoke(y1.h(d0Var2, h2Var5, jVar4, d0Var2), d0Var2, 0);
            d0Var2.U(2058660585);
            long nezukoPinkPrimary2 = NezukoStateKt.getNezukoPinkPrimary();
            long jL = s4.h.L(14);
            p1.l lVar2 = p1.l.f7034x;
            androidx.compose.material3.c0.b("NEZUKO", null, nezukoPinkPrimary2, jL, null, lVar2, null, s4.h.K(0.5d), null, null, 0L, 0, false, 0, 0, null, null, d0Var2, 12782982, 0, 130898);
            h.d(k0.e(lVar, 4), d0Var2);
            androidx.compose.material3.c0.b("MENU", null, NezukoStateKt.getNezukoTextWhite(), s4.h.L(14), null, lVar2, null, s4.h.K(0.5d), null, null, 0L, 0, false, 0, 0, null, null, d0Var2, 12782982, 0, 130898);
            d0Var2.q(false);
            d0Var2.q(true);
            d0Var2.q(false);
            d0Var2.q(false);
            androidx.compose.material3.c0.b("Game Settings", null, NezukoStateKt.getNezukoTextMuted(), s4.h.L(9), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, 3462, 0, 131058);
            a2.a.t(d0Var2, false, true, false, false);
            d0Var2.q(false);
            d0Var2.q(true);
            d0Var2.q(false);
            d0Var2.q(false);
            u.e eVar3 = new u.e(f9);
            d0Var2.U(693286680);
            v vVarA5 = j0.a(eVar3, fVar, d0Var2);
            d0Var2.U(-1323940314);
            w1.b bVar7 = (w1.b) d0Var2.k(t2Var);
            w1.i iVar6 = (w1.i) d0Var2.k(t2Var2);
            h2 h2Var6 = (h2) d0Var2.k(t2Var3);
            j0.b bVarG6 = androidx.compose.ui.layout.a.g(lVar);
            if (!(eVar instanceof c0.e)) {
                e0.w();
                throw null;
            }
            d0Var2.W();
            if (d0Var2.L) {
                d0Var2.l(kVar);
            } else {
                d0Var2.g0();
            }
            d0Var2.f2452x = false;
            e0.G(d0Var2, vVarA5, jVar);
            e0.G(d0Var2, bVar7, jVar2);
            e0.G(d0Var2, iVar6, jVar3);
            y1.l(0, bVarG6, y1.h(d0Var2, h2Var6, jVar4, d0Var2), d0Var2, 2058660585);
            o oVarQ2 = s7.z.q(h.l(androidx.compose.ui.draw.a.b(lVar, w.f.a(f9)), NezukoStateKt.getNezukoCardInner(), l0Var), f10, NezukoStateKt.getNezukoBorder(), w.f.a(f9));
            float f11 = 28;
            o oVarD = k0.d(oVarQ2, f11);
            ComposableSingletons$NezukoComponentsKt composableSingletons$NezukoComponentsKt = ComposableSingletons$NezukoComponentsKt.INSTANCE;
            d0Var = d0Var2;
            q4.a.d(aVar, oVarD, false, null, null, composableSingletons$NezukoComponentsKt.m26getLambda1$app_release(), d0Var2, (i11 & 14) | 196608, 28);
            q4.a.d(aVar2, k0.d(s7.z.q(h.l(androidx.compose.ui.draw.a.b(lVar, w.f.a(f9)), s0.r.b(NezukoStateKt.getNezukoPinkPrimary(), 0.2f), l0Var), f10, NezukoStateKt.getNezukoPinkPrimary(), w.f.a(f9)), f11), false, null, null, composableSingletons$NezukoComponentsKt.m27getLambda2$app_release(), d0Var, ((i11 >> 3) & 14) | 196608, 28);
            a2.a.t(d0Var, false, true, false, false);
            a2.a.t(d0Var, false, true, false, false);
        }
        u1 u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new C00012(aVar, aVar2, i9);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0086  */
    /* JADX WARN: Code duplicated, block: B:47:0x0089  */
    /* JADX WARN: Code duplicated, block: B:49:0x008f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0095  */
    /* JADX WARN: Code duplicated, block: B:52:0x0098  */
    /* JADX WARN: Code duplicated, block: B:56:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00de  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:90:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:95:0x0140  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    public static final void NezukoCustomSlider(float f9, o7.b bVar, float f10, boolean z, c cVar, c cVar2, o oVar, m mVar, int i9, int i10) {
        int i11;
        boolean z8;
        int i12;
        int i13;
        c cVar3;
        int i14;
        int i15;
        o oVar2;
        int i16;
        boolean z9;
        c cVar4;
        o oVar3;
        boolean z10;
        c cVar5;
        o oVar4;
        u1 u1VarS;
        d.m(bVar, "range");
        d.m(cVar, "onValueChange");
        d0 d0Var = (d0) mVar;
        d0Var.V(-1235636932);
        if ((i10 & 1) != 0) {
            i11 = i9 | 6;
        } else if ((i9 & 14) == 0) {
            i11 = (d0Var.b(f9) ? 4 : 2) | i9;
        } else {
            i11 = i9;
        }
        if ((i10 & 2) != 0) {
            i11 |= 48;
        } else if ((i9 & 112) == 0) {
            i11 |= d0Var.e(bVar) ? 32 : 16;
        }
        if ((i10 & 4) != 0) {
            i11 |= 384;
        } else if ((i9 & 896) == 0) {
            i11 |= d0Var.b(f10) ? 256 : 128;
        }
        int i17 = i10 & 8;
        if (i17 == 0) {
            if ((i9 & 7168) == 0) {
                z8 = z;
                i11 |= d0Var.f(z8) ? 2048 : 1024;
            }
            if ((i10 & 16) != 0) {
                i11 |= 24576;
            } else if ((57344 & i9) == 0) {
                if (d0Var.g(cVar)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i11 |= i12;
            }
            i13 = i10 & 32;
            if (i13 != 0) {
                if ((458752 & i9) == 0) {
                    cVar3 = cVar2;
                    if (d0Var.g(cVar3)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i11 |= i14;
                }
                i15 = i10 & 64;
                if (i15 != 0) {
                    if ((3670016 & i9) == 0) {
                        oVar2 = oVar;
                        if (d0Var.e(oVar2)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i11 |= i16;
                    }
                    if ((i11 & 2995931) == 599186 || !d0Var.x()) {
                        if (i17 != 0) {
                            z9 = false;
                        } else {
                            z9 = z8;
                        }
                        if (i13 != 0) {
                            cVar4 = C00021.INSTANCE;
                        } else {
                            cVar4 = cVar3;
                        }
                        if (i15 != 0) {
                            oVar3 = n0.l.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        q4.a.c(k0.c(k0.b(oVar3, 1.0f), 22), n0.a.f6622t, false, q4.a.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
                        z10 = z9;
                        cVar5 = cVar4;
                        oVar4 = oVar3;
                    } else {
                        d0Var.P();
                        oVar4 = oVar2;
                        cVar5 = cVar3;
                        z10 = z8;
                    }
                    u1VarS = d0Var.s();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new C00043(f9, bVar, f10, z10, cVar, cVar5, oVar4, i9, i10);
                }
                i11 |= 1572864;
                oVar2 = oVar;
                if ((i11 & 2995931) == 599186) {
                    if (i17 != 0) {
                        z9 = false;
                    } else {
                        z9 = z8;
                    }
                    if (i13 != 0) {
                        cVar4 = C00021.INSTANCE;
                    } else {
                        cVar4 = cVar3;
                    }
                    if (i15 != 0) {
                        oVar3 = n0.l.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    q4.a.c(k0.c(k0.b(oVar3, 1.0f), 22), n0.a.f6622t, false, q4.a.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
                    z10 = z9;
                    cVar5 = cVar4;
                    oVar4 = oVar3;
                } else {
                    if (i17 != 0) {
                        z9 = false;
                    } else {
                        z9 = z8;
                    }
                    if (i13 != 0) {
                        cVar4 = C00021.INSTANCE;
                    } else {
                        cVar4 = cVar3;
                    }
                    if (i15 != 0) {
                        oVar3 = n0.l.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    q4.a.c(k0.c(k0.b(oVar3, 1.0f), 22), n0.a.f6622t, false, q4.a.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
                    z10 = z9;
                    cVar5 = cVar4;
                    oVar4 = oVar3;
                }
                u1VarS = d0Var.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new C00043(f9, bVar, f10, z10, cVar, cVar5, oVar4, i9, i10);
            }
            i11 |= 196608;
            cVar3 = cVar2;
            i15 = i10 & 64;
            if (i15 != 0) {
                if ((3670016 & i9) == 0) {
                    oVar2 = oVar;
                    if (d0Var.e(oVar2)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i11 |= i16;
                }
                if ((i11 & 2995931) == 599186) {
                    if (i17 != 0) {
                        z9 = false;
                    } else {
                        z9 = z8;
                    }
                    if (i13 != 0) {
                        cVar4 = C00021.INSTANCE;
                    } else {
                        cVar4 = cVar3;
                    }
                    if (i15 != 0) {
                        oVar3 = n0.l.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    q4.a.c(k0.c(k0.b(oVar3, 1.0f), 22), n0.a.f6622t, false, q4.a.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
                    z10 = z9;
                    cVar5 = cVar4;
                    oVar4 = oVar3;
                } else {
                    if (i17 != 0) {
                        z9 = false;
                    } else {
                        z9 = z8;
                    }
                    if (i13 != 0) {
                        cVar4 = C00021.INSTANCE;
                    } else {
                        cVar4 = cVar3;
                    }
                    if (i15 != 0) {
                        oVar3 = n0.l.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    q4.a.c(k0.c(k0.b(oVar3, 1.0f), 22), n0.a.f6622t, false, q4.a.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
                    z10 = z9;
                    cVar5 = cVar4;
                    oVar4 = oVar3;
                }
                u1VarS = d0Var.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new C00043(f9, bVar, f10, z10, cVar, cVar5, oVar4, i9, i10);
            }
            i11 |= 1572864;
            oVar2 = oVar;
            if ((i11 & 2995931) == 599186) {
                if (i17 != 0) {
                    z9 = false;
                } else {
                    z9 = z8;
                }
                if (i13 != 0) {
                    cVar4 = C00021.INSTANCE;
                } else {
                    cVar4 = cVar3;
                }
                if (i15 != 0) {
                    oVar3 = n0.l.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                q4.a.c(k0.c(k0.b(oVar3, 1.0f), 22), n0.a.f6622t, false, q4.a.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
                z10 = z9;
                cVar5 = cVar4;
                oVar4 = oVar3;
            } else {
                if (i17 != 0) {
                    z9 = false;
                } else {
                    z9 = z8;
                }
                if (i13 != 0) {
                    cVar4 = C00021.INSTANCE;
                } else {
                    cVar4 = cVar3;
                }
                if (i15 != 0) {
                    oVar3 = n0.l.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                q4.a.c(k0.c(k0.b(oVar3, 1.0f), 22), n0.a.f6622t, false, q4.a.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
                z10 = z9;
                cVar5 = cVar4;
                oVar4 = oVar3;
            }
            u1VarS = d0Var.s();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new C00043(f9, bVar, f10, z10, cVar, cVar5, oVar4, i9, i10);
        }
        i11 |= 3072;
        z8 = z;
        if ((i10 & 16) != 0) {
            i11 |= 24576;
        } else if ((57344 & i9) == 0) {
            if (d0Var.g(cVar)) {
                i12 = 16384;
            } else {
                i12 = 8192;
            }
            i11 |= i12;
        }
        i13 = i10 & 32;
        if (i13 != 0) {
            if ((458752 & i9) == 0) {
                cVar3 = cVar2;
                if (d0Var.g(cVar3)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i11 |= i14;
            }
            i15 = i10 & 64;
            if (i15 != 0) {
                if ((3670016 & i9) == 0) {
                    oVar2 = oVar;
                    if (d0Var.e(oVar2)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i11 |= i16;
                }
                if ((i11 & 2995931) == 599186) {
                    if (i17 != 0) {
                        z9 = false;
                    } else {
                        z9 = z8;
                    }
                    if (i13 != 0) {
                        cVar4 = C00021.INSTANCE;
                    } else {
                        cVar4 = cVar3;
                    }
                    if (i15 != 0) {
                        oVar3 = n0.l.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    q4.a.c(k0.c(k0.b(oVar3, 1.0f), 22), n0.a.f6622t, false, q4.a.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
                    z10 = z9;
                    cVar5 = cVar4;
                    oVar4 = oVar3;
                } else {
                    if (i17 != 0) {
                        z9 = false;
                    } else {
                        z9 = z8;
                    }
                    if (i13 != 0) {
                        cVar4 = C00021.INSTANCE;
                    } else {
                        cVar4 = cVar3;
                    }
                    if (i15 != 0) {
                        oVar3 = n0.l.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    q4.a.c(k0.c(k0.b(oVar3, 1.0f), 22), n0.a.f6622t, false, q4.a.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
                    z10 = z9;
                    cVar5 = cVar4;
                    oVar4 = oVar3;
                }
                u1VarS = d0Var.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new C00043(f9, bVar, f10, z10, cVar, cVar5, oVar4, i9, i10);
            }
            i11 |= 1572864;
            oVar2 = oVar;
            if ((i11 & 2995931) == 599186) {
                if (i17 != 0) {
                    z9 = false;
                } else {
                    z9 = z8;
                }
                if (i13 != 0) {
                    cVar4 = C00021.INSTANCE;
                } else {
                    cVar4 = cVar3;
                }
                if (i15 != 0) {
                    oVar3 = n0.l.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                q4.a.c(k0.c(k0.b(oVar3, 1.0f), 22), n0.a.f6622t, false, q4.a.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
                z10 = z9;
                cVar5 = cVar4;
                oVar4 = oVar3;
            } else {
                if (i17 != 0) {
                    z9 = false;
                } else {
                    z9 = z8;
                }
                if (i13 != 0) {
                    cVar4 = C00021.INSTANCE;
                } else {
                    cVar4 = cVar3;
                }
                if (i15 != 0) {
                    oVar3 = n0.l.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                q4.a.c(k0.c(k0.b(oVar3, 1.0f), 22), n0.a.f6622t, false, q4.a.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
                z10 = z9;
                cVar5 = cVar4;
                oVar4 = oVar3;
            }
            u1VarS = d0Var.s();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new C00043(f9, bVar, f10, z10, cVar, cVar5, oVar4, i9, i10);
        }
        i11 |= 196608;
        cVar3 = cVar2;
        i15 = i10 & 64;
        if (i15 != 0) {
            if ((3670016 & i9) == 0) {
                oVar2 = oVar;
                if (d0Var.e(oVar2)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i11 |= i16;
            }
            if ((i11 & 2995931) == 599186) {
                if (i17 != 0) {
                    z9 = false;
                } else {
                    z9 = z8;
                }
                if (i13 != 0) {
                    cVar4 = C00021.INSTANCE;
                } else {
                    cVar4 = cVar3;
                }
                if (i15 != 0) {
                    oVar3 = n0.l.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                q4.a.c(k0.c(k0.b(oVar3, 1.0f), 22), n0.a.f6622t, false, q4.a.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
                z10 = z9;
                cVar5 = cVar4;
                oVar4 = oVar3;
            } else {
                if (i17 != 0) {
                    z9 = false;
                } else {
                    z9 = z8;
                }
                if (i13 != 0) {
                    cVar4 = C00021.INSTANCE;
                } else {
                    cVar4 = cVar3;
                }
                if (i15 != 0) {
                    oVar3 = n0.l.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                q4.a.c(k0.c(k0.b(oVar3, 1.0f), 22), n0.a.f6622t, false, q4.a.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
                z10 = z9;
                cVar5 = cVar4;
                oVar4 = oVar3;
            }
            u1VarS = d0Var.s();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new C00043(f9, bVar, f10, z10, cVar, cVar5, oVar4, i9, i10);
        }
        i11 |= 1572864;
        oVar2 = oVar;
        if ((i11 & 2995931) == 599186) {
            if (i17 != 0) {
                z9 = false;
            } else {
                z9 = z8;
            }
            if (i13 != 0) {
                cVar4 = C00021.INSTANCE;
            } else {
                cVar4 = cVar3;
            }
            if (i15 != 0) {
                oVar3 = n0.l.f6638s;
            } else {
                oVar3 = oVar2;
            }
            q4.a.c(k0.c(k0.b(oVar3, 1.0f), 22), n0.a.f6622t, false, q4.a.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
            z10 = z9;
            cVar5 = cVar4;
            oVar4 = oVar3;
        } else {
            if (i17 != 0) {
                z9 = false;
            } else {
                z9 = z8;
            }
            if (i13 != 0) {
                cVar4 = C00021.INSTANCE;
            } else {
                cVar4 = cVar3;
            }
            if (i15 != 0) {
                oVar3 = n0.l.f6638s;
            } else {
                oVar3 = oVar2;
            }
            q4.a.c(k0.c(k0.b(oVar3, 1.0f), 22), n0.a.f6622t, false, q4.a.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
            z10 = z9;
            cVar5 = cVar4;
            oVar4 = oVar3;
        }
        u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new C00043(f9, bVar, f10, z10, cVar, cVar5, oVar4, i9, i10);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0143 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:103:0x0149  */
    /* JADX WARN: Code duplicated, block: B:106:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:108:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:110:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:113:0x025b  */
    /* JADX WARN: Code duplicated, block: B:117:0x0262  */
    /* JADX WARN: Code duplicated, block: B:120:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:122:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:127:0x031f  */
    /* JADX WARN: Code duplicated, block: B:129:0x0338  */
    /* JADX WARN: Code duplicated, block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00db  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:88:0x0108  */
    /* JADX WARN: Code duplicated, block: B:92:0x0117  */
    /* JADX WARN: Code duplicated, block: B:94:0x011a  */
    /* JADX WARN: Code duplicated, block: B:95:0x011d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0121  */
    /* JADX WARN: Code duplicated, block: B:98:0x0125  */
    public static final void PrecisionSliderItem(String str, float f9, o7.b bVar, float f10, String str2, boolean z, c cVar, c cVar2, m mVar, int i9, int i10) {
        int i11;
        boolean z8;
        int i12;
        int i13;
        c cVar3;
        int i14;
        int i15;
        boolean z9;
        c cVar4;
        String str3;
        e eVar;
        float f11;
        n0.l lVar;
        v vVarA;
        w1.b bVar2;
        w1.i iVar;
        h2 h2Var;
        k kVar;
        j0.b bVarG;
        c cVar5;
        boolean zE;
        Object objA;
        Object[] objArr;
        Float fValueOf;
        String str4;
        d0 d0Var;
        boolean z10;
        c cVar6;
        u1 u1VarS;
        d.m(str, "label");
        d.m(bVar, "range");
        d.m(str2, "unit");
        d.m(cVar, "onValueChange");
        d0 d0Var2 = (d0) mVar;
        d0Var2.V(1003055837);
        if ((i10 & 1) != 0) {
            i11 = i9 | 6;
        } else if ((i9 & 14) == 0) {
            i11 = (d0Var2.e(str) ? 4 : 2) | i9;
        } else {
            i11 = i9;
        }
        if ((i10 & 2) != 0) {
            i11 |= 48;
        } else if ((i9 & 112) == 0) {
            i11 |= d0Var2.b(f9) ? 32 : 16;
        }
        if ((i10 & 4) != 0) {
            i11 |= 384;
        } else if ((i9 & 896) == 0) {
            i11 |= d0Var2.e(bVar) ? 256 : 128;
        }
        if ((i10 & 8) != 0) {
            i11 |= 3072;
        } else if ((i9 & 7168) == 0) {
            i11 |= d0Var2.b(f10) ? 2048 : 1024;
        }
        if ((i10 & 16) != 0) {
            i11 |= 24576;
        } else if ((i9 & 57344) == 0) {
            i11 |= d0Var2.e(str2) ? 16384 : 8192;
        }
        int i16 = i10 & 32;
        if (i16 == 0) {
            if ((458752 & i9) == 0) {
                z8 = z;
                i11 |= d0Var2.f(z8) ? 131072 : 65536;
            }
            if ((i10 & 64) != 0) {
                if ((3670016 & i9) == 0) {
                    if (d0Var2.g(cVar)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                }
                i13 = i10 & 128;
                if (i13 != 0) {
                    if ((29360128 & i9) == 0) {
                        cVar3 = cVar2;
                        if (d0Var2.g(cVar3)) {
                            i14 = 8388608;
                        } else {
                            i14 = 4194304;
                        }
                        i11 |= i14;
                    }
                    i15 = i11;
                    if ((i15 & 23967451) == 4793490 || !d0Var2.x()) {
                        if (i16 != 0) {
                            z9 = false;
                        } else {
                            z9 = z8;
                        }
                        if (i13 != 0) {
                            cVar4 = C00051.INSTANCE;
                        } else {
                            cVar4 = cVar3;
                        }
                        str3 = (String) d0Var2.k(NezukoMenuKt.getLocalActiveDraggingSlider());
                        eVar = (e) d0Var2.k(NezukoMenuKt.getLocalDraggingChanged());
                        boolean zC = d.c(str3, str);
                        if (str3 != null || zC) {
                            f11 = 1.0f;
                        } else {
                            f11 = 0.05f;
                        }
                        s2 s2VarA = q.g.a(f11, i8.d.Z(150, null, 6), "SliderItemFade", d0Var2);
                        lVar = n0.l.f6638s;
                        o oVarH = s7.z.H(androidx.compose.ui.draw.a.a(k0.b(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA)), 0, 3);
                        n0.f fVar = n0.a.f6627y;
                        u.c cVar7 = u.h.f8865a;
                        u.e eVar2 = new u.e(8);
                        d0Var2.U(693286680);
                        vVarA = j0.a(eVar2, fVar, d0Var2);
                        d0Var2.U(-1323940314);
                        bVar2 = (w1.b) d0Var2.k(f1.f973e);
                        iVar = (w1.i) d0Var2.k(f1.f979k);
                        h2Var = (h2) d0Var2.k(f1.f984p);
                        g1.m.f4551k.getClass();
                        kVar = g1.l.f4535b;
                        bVarG = androidx.compose.ui.layout.a.g(oVarH);
                        if (!(d0Var2.f2429a instanceof c0.e)) {
                            e0.w();
                            throw null;
                        }
                        d0Var2.W();
                        if (d0Var2.L) {
                            d0Var2.l(kVar);
                        } else {
                            d0Var2.g0();
                        }
                        d0Var2.f2452x = false;
                        e0.G(d0Var2, vVarA, g1.l.f4538e);
                        e0.G(d0Var2, bVar2, g1.l.f4537d);
                        e0.G(d0Var2, iVar, g1.l.f4539f);
                        bVarG.invoke(y1.h(d0Var2, h2Var, g1.l.f4540g, d0Var2), d0Var2, 0);
                        d0Var2.U(2058660585);
                        cVar5 = cVar4;
                        androidx.compose.material3.c0.b(str, k0.e(lVar, 75), NezukoStateKt.getNezukoTextWhite(), s4.h.L(11), null, p1.l.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
                        d0Var2.U(1618982084);
                        zE = d0Var2.e(eVar) | d0Var2.e(str) | d0Var2.e(cVar5);
                        objA = d0Var2.A();
                        if (zE || objA == c0.l.f2533s) {
                            objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                            d0Var2.e0(objA);
                        }
                        d0Var2.q(false);
                        int i17 = i15 >> 3;
                        int i18 = i15 >> 6;
                        NezukoCustomSlider(f9, bVar, f10, z9, cVar, (c) objA, y1.q(), d0Var2, (i17 & 896) | (i17 & 14) | (i17 & 112) | (i18 & 7168) | (i18 & 57344), 0);
                        objArr = new Object[2];
                        fValueOf = Float.valueOf(f9);
                        if (z9) {
                            objArr[0] = fValueOf;
                            objArr[1] = str2;
                            str4 = String.format("%.2f %s", Arrays.copyOf(objArr, 2));
                        } else {
                            objArr[0] = fValueOf;
                            objArr[1] = str2;
                            str4 = String.format("%.0f %s", Arrays.copyOf(objArr, 2));
                        }
                        d.l(str4, "format(format, *args)");
                        androidx.compose.material3.c0.b(str4, k0.e(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), s4.h.L(11), null, p1.l.f7034x, null, 0L, null, new v1.k(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
                        d0Var = d0Var2;
                        a2.a.t(d0Var, false, true, false, false);
                        z10 = z9;
                        cVar6 = cVar5;
                    } else {
                        d0Var2.P();
                        z10 = z8;
                        cVar6 = cVar3;
                        d0Var = d0Var2;
                    }
                    u1VarS = d0Var.s();
                    if (u1VarS == null) {
                        return;
                    }
                    u1VarS.f2632d = new C00063(str, f9, bVar, f10, str2, z10, cVar, cVar6, i9, i10);
                }
                i11 |= 12582912;
                cVar3 = cVar2;
                i15 = i11;
                if ((i15 & 23967451) == 4793490) {
                    if (i16 != 0) {
                        z9 = false;
                    } else {
                        z9 = z8;
                    }
                    if (i13 != 0) {
                        cVar4 = C00051.INSTANCE;
                    } else {
                        cVar4 = cVar3;
                    }
                    str3 = (String) d0Var2.k(NezukoMenuKt.getLocalActiveDraggingSlider());
                    eVar = (e) d0Var2.k(NezukoMenuKt.getLocalDraggingChanged());
                    boolean zC2 = d.c(str3, str);
                    if (str3 != null) {
                        f11 = 1.0f;
                    } else {
                        f11 = 1.0f;
                    }
                    s2 s2VarA2 = q.g.a(f11, i8.d.Z(150, null, 6), "SliderItemFade", d0Var2);
                    lVar = n0.l.f6638s;
                    o oVarH2 = s7.z.H(androidx.compose.ui.draw.a.a(k0.b(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA2)), 0, 3);
                    n0.f fVar2 = n0.a.f6627y;
                    u.c cVar8 = u.h.f8865a;
                    u.e eVar3 = new u.e(8);
                    d0Var2.U(693286680);
                    vVarA = j0.a(eVar3, fVar2, d0Var2);
                    d0Var2.U(-1323940314);
                    bVar2 = (w1.b) d0Var2.k(f1.f973e);
                    iVar = (w1.i) d0Var2.k(f1.f979k);
                    h2Var = (h2) d0Var2.k(f1.f984p);
                    g1.m.f4551k.getClass();
                    kVar = g1.l.f4535b;
                    bVarG = androidx.compose.ui.layout.a.g(oVarH2);
                    if (!(d0Var2.f2429a instanceof c0.e)) {
                        e0.w();
                        throw null;
                    }
                    d0Var2.W();
                    if (d0Var2.L) {
                        d0Var2.l(kVar);
                    } else {
                        d0Var2.g0();
                    }
                    d0Var2.f2452x = false;
                    e0.G(d0Var2, vVarA, g1.l.f4538e);
                    e0.G(d0Var2, bVar2, g1.l.f4537d);
                    e0.G(d0Var2, iVar, g1.l.f4539f);
                    bVarG.invoke(y1.h(d0Var2, h2Var, g1.l.f4540g, d0Var2), d0Var2, 0);
                    d0Var2.U(2058660585);
                    cVar5 = cVar4;
                    androidx.compose.material3.c0.b(str, k0.e(lVar, 75), NezukoStateKt.getNezukoTextWhite(), s4.h.L(11), null, p1.l.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
                    d0Var2.U(1618982084);
                    zE = d0Var2.e(eVar) | d0Var2.e(str) | d0Var2.e(cVar5);
                    objA = d0Var2.A();
                    if (zE) {
                        objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                        d0Var2.e0(objA);
                    } else {
                        objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                        d0Var2.e0(objA);
                    }
                    d0Var2.q(false);
                    int i19 = i15 >> 3;
                    int i110 = i15 >> 6;
                    NezukoCustomSlider(f9, bVar, f10, z9, cVar, (c) objA, y1.q(), d0Var2, (i19 & 896) | (i19 & 14) | (i19 & 112) | (i110 & 7168) | (i110 & 57344), 0);
                    objArr = new Object[2];
                    fValueOf = Float.valueOf(f9);
                    if (z9) {
                        objArr[0] = fValueOf;
                        objArr[1] = str2;
                        str4 = String.format("%.2f %s", Arrays.copyOf(objArr, 2));
                    } else {
                        objArr[0] = fValueOf;
                        objArr[1] = str2;
                        str4 = String.format("%.0f %s", Arrays.copyOf(objArr, 2));
                    }
                    d.l(str4, "format(format, *args)");
                    androidx.compose.material3.c0.b(str4, k0.e(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), s4.h.L(11), null, p1.l.f7034x, null, 0L, null, new v1.k(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
                    d0Var = d0Var2;
                    a2.a.t(d0Var, false, true, false, false);
                    z10 = z9;
                    cVar6 = cVar5;
                } else {
                    if (i16 != 0) {
                        z9 = false;
                    } else {
                        z9 = z8;
                    }
                    if (i13 != 0) {
                        cVar4 = C00051.INSTANCE;
                    } else {
                        cVar4 = cVar3;
                    }
                    str3 = (String) d0Var2.k(NezukoMenuKt.getLocalActiveDraggingSlider());
                    eVar = (e) d0Var2.k(NezukoMenuKt.getLocalDraggingChanged());
                    boolean zC3 = d.c(str3, str);
                    if (str3 != null) {
                        f11 = 1.0f;
                    } else {
                        f11 = 1.0f;
                    }
                    s2 s2VarA3 = q.g.a(f11, i8.d.Z(150, null, 6), "SliderItemFade", d0Var2);
                    lVar = n0.l.f6638s;
                    o oVarH3 = s7.z.H(androidx.compose.ui.draw.a.a(k0.b(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA3)), 0, 3);
                    n0.f fVar3 = n0.a.f6627y;
                    u.c cVar9 = u.h.f8865a;
                    u.e eVar4 = new u.e(8);
                    d0Var2.U(693286680);
                    vVarA = j0.a(eVar4, fVar3, d0Var2);
                    d0Var2.U(-1323940314);
                    bVar2 = (w1.b) d0Var2.k(f1.f973e);
                    iVar = (w1.i) d0Var2.k(f1.f979k);
                    h2Var = (h2) d0Var2.k(f1.f984p);
                    g1.m.f4551k.getClass();
                    kVar = g1.l.f4535b;
                    bVarG = androidx.compose.ui.layout.a.g(oVarH3);
                    if (!(d0Var2.f2429a instanceof c0.e)) {
                        e0.w();
                        throw null;
                    }
                    d0Var2.W();
                    if (d0Var2.L) {
                        d0Var2.l(kVar);
                    } else {
                        d0Var2.g0();
                    }
                    d0Var2.f2452x = false;
                    e0.G(d0Var2, vVarA, g1.l.f4538e);
                    e0.G(d0Var2, bVar2, g1.l.f4537d);
                    e0.G(d0Var2, iVar, g1.l.f4539f);
                    bVarG.invoke(y1.h(d0Var2, h2Var, g1.l.f4540g, d0Var2), d0Var2, 0);
                    d0Var2.U(2058660585);
                    cVar5 = cVar4;
                    androidx.compose.material3.c0.b(str, k0.e(lVar, 75), NezukoStateKt.getNezukoTextWhite(), s4.h.L(11), null, p1.l.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
                    d0Var2.U(1618982084);
                    zE = d0Var2.e(eVar) | d0Var2.e(str) | d0Var2.e(cVar5);
                    objA = d0Var2.A();
                    if (zE) {
                        objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                        d0Var2.e0(objA);
                    } else {
                        objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                        d0Var2.e0(objA);
                    }
                    d0Var2.q(false);
                    int i111 = i15 >> 3;
                    int i112 = i15 >> 6;
                    NezukoCustomSlider(f9, bVar, f10, z9, cVar, (c) objA, y1.q(), d0Var2, (i111 & 896) | (i111 & 14) | (i111 & 112) | (i112 & 7168) | (i112 & 57344), 0);
                    objArr = new Object[2];
                    fValueOf = Float.valueOf(f9);
                    if (z9) {
                        objArr[0] = fValueOf;
                        objArr[1] = str2;
                        str4 = String.format("%.2f %s", Arrays.copyOf(objArr, 2));
                    } else {
                        objArr[0] = fValueOf;
                        objArr[1] = str2;
                        str4 = String.format("%.0f %s", Arrays.copyOf(objArr, 2));
                    }
                    d.l(str4, "format(format, *args)");
                    androidx.compose.material3.c0.b(str4, k0.e(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), s4.h.L(11), null, p1.l.f7034x, null, 0L, null, new v1.k(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
                    d0Var = d0Var2;
                    a2.a.t(d0Var, false, true, false, false);
                    z10 = z9;
                    cVar6 = cVar5;
                }
                u1VarS = d0Var.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new C00063(str, f9, bVar, f10, str2, z10, cVar, cVar6, i9, i10);
            }
            i12 = 1572864;
            i11 |= i12;
            i13 = i10 & 128;
            if (i13 != 0) {
                if ((29360128 & i9) == 0) {
                    cVar3 = cVar2;
                    if (d0Var2.g(cVar3)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i11 |= i14;
                }
                i15 = i11;
                if ((i15 & 23967451) == 4793490) {
                    if (i16 != 0) {
                        z9 = false;
                    } else {
                        z9 = z8;
                    }
                    if (i13 != 0) {
                        cVar4 = C00051.INSTANCE;
                    } else {
                        cVar4 = cVar3;
                    }
                    str3 = (String) d0Var2.k(NezukoMenuKt.getLocalActiveDraggingSlider());
                    eVar = (e) d0Var2.k(NezukoMenuKt.getLocalDraggingChanged());
                    boolean zC4 = d.c(str3, str);
                    if (str3 != null) {
                        f11 = 1.0f;
                    } else {
                        f11 = 1.0f;
                    }
                    s2 s2VarA4 = q.g.a(f11, i8.d.Z(150, null, 6), "SliderItemFade", d0Var2);
                    lVar = n0.l.f6638s;
                    o oVarH4 = s7.z.H(androidx.compose.ui.draw.a.a(k0.b(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA4)), 0, 3);
                    n0.f fVar4 = n0.a.f6627y;
                    u.c cVar10 = u.h.f8865a;
                    u.e eVar5 = new u.e(8);
                    d0Var2.U(693286680);
                    vVarA = j0.a(eVar5, fVar4, d0Var2);
                    d0Var2.U(-1323940314);
                    bVar2 = (w1.b) d0Var2.k(f1.f973e);
                    iVar = (w1.i) d0Var2.k(f1.f979k);
                    h2Var = (h2) d0Var2.k(f1.f984p);
                    g1.m.f4551k.getClass();
                    kVar = g1.l.f4535b;
                    bVarG = androidx.compose.ui.layout.a.g(oVarH4);
                    if (!(d0Var2.f2429a instanceof c0.e)) {
                        e0.w();
                        throw null;
                    }
                    d0Var2.W();
                    if (d0Var2.L) {
                        d0Var2.l(kVar);
                    } else {
                        d0Var2.g0();
                    }
                    d0Var2.f2452x = false;
                    e0.G(d0Var2, vVarA, g1.l.f4538e);
                    e0.G(d0Var2, bVar2, g1.l.f4537d);
                    e0.G(d0Var2, iVar, g1.l.f4539f);
                    bVarG.invoke(y1.h(d0Var2, h2Var, g1.l.f4540g, d0Var2), d0Var2, 0);
                    d0Var2.U(2058660585);
                    cVar5 = cVar4;
                    androidx.compose.material3.c0.b(str, k0.e(lVar, 75), NezukoStateKt.getNezukoTextWhite(), s4.h.L(11), null, p1.l.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
                    d0Var2.U(1618982084);
                    zE = d0Var2.e(eVar) | d0Var2.e(str) | d0Var2.e(cVar5);
                    objA = d0Var2.A();
                    if (zE) {
                        objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                        d0Var2.e0(objA);
                    } else {
                        objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                        d0Var2.e0(objA);
                    }
                    d0Var2.q(false);
                    int i113 = i15 >> 3;
                    int i114 = i15 >> 6;
                    NezukoCustomSlider(f9, bVar, f10, z9, cVar, (c) objA, y1.q(), d0Var2, (i113 & 896) | (i113 & 14) | (i113 & 112) | (i114 & 7168) | (i114 & 57344), 0);
                    objArr = new Object[2];
                    fValueOf = Float.valueOf(f9);
                    if (z9) {
                        objArr[0] = fValueOf;
                        objArr[1] = str2;
                        str4 = String.format("%.2f %s", Arrays.copyOf(objArr, 2));
                    } else {
                        objArr[0] = fValueOf;
                        objArr[1] = str2;
                        str4 = String.format("%.0f %s", Arrays.copyOf(objArr, 2));
                    }
                    d.l(str4, "format(format, *args)");
                    androidx.compose.material3.c0.b(str4, k0.e(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), s4.h.L(11), null, p1.l.f7034x, null, 0L, null, new v1.k(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
                    d0Var = d0Var2;
                    a2.a.t(d0Var, false, true, false, false);
                    z10 = z9;
                    cVar6 = cVar5;
                } else {
                    if (i16 != 0) {
                        z9 = false;
                    } else {
                        z9 = z8;
                    }
                    if (i13 != 0) {
                        cVar4 = C00051.INSTANCE;
                    } else {
                        cVar4 = cVar3;
                    }
                    str3 = (String) d0Var2.k(NezukoMenuKt.getLocalActiveDraggingSlider());
                    eVar = (e) d0Var2.k(NezukoMenuKt.getLocalDraggingChanged());
                    boolean zC5 = d.c(str3, str);
                    if (str3 != null) {
                        f11 = 1.0f;
                    } else {
                        f11 = 1.0f;
                    }
                    s2 s2VarA5 = q.g.a(f11, i8.d.Z(150, null, 6), "SliderItemFade", d0Var2);
                    lVar = n0.l.f6638s;
                    o oVarH5 = s7.z.H(androidx.compose.ui.draw.a.a(k0.b(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA5)), 0, 3);
                    n0.f fVar5 = n0.a.f6627y;
                    u.c cVar11 = u.h.f8865a;
                    u.e eVar6 = new u.e(8);
                    d0Var2.U(693286680);
                    vVarA = j0.a(eVar6, fVar5, d0Var2);
                    d0Var2.U(-1323940314);
                    bVar2 = (w1.b) d0Var2.k(f1.f973e);
                    iVar = (w1.i) d0Var2.k(f1.f979k);
                    h2Var = (h2) d0Var2.k(f1.f984p);
                    g1.m.f4551k.getClass();
                    kVar = g1.l.f4535b;
                    bVarG = androidx.compose.ui.layout.a.g(oVarH5);
                    if (!(d0Var2.f2429a instanceof c0.e)) {
                        e0.w();
                        throw null;
                    }
                    d0Var2.W();
                    if (d0Var2.L) {
                        d0Var2.l(kVar);
                    } else {
                        d0Var2.g0();
                    }
                    d0Var2.f2452x = false;
                    e0.G(d0Var2, vVarA, g1.l.f4538e);
                    e0.G(d0Var2, bVar2, g1.l.f4537d);
                    e0.G(d0Var2, iVar, g1.l.f4539f);
                    bVarG.invoke(y1.h(d0Var2, h2Var, g1.l.f4540g, d0Var2), d0Var2, 0);
                    d0Var2.U(2058660585);
                    cVar5 = cVar4;
                    androidx.compose.material3.c0.b(str, k0.e(lVar, 75), NezukoStateKt.getNezukoTextWhite(), s4.h.L(11), null, p1.l.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
                    d0Var2.U(1618982084);
                    zE = d0Var2.e(eVar) | d0Var2.e(str) | d0Var2.e(cVar5);
                    objA = d0Var2.A();
                    if (zE) {
                        objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                        d0Var2.e0(objA);
                    } else {
                        objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                        d0Var2.e0(objA);
                    }
                    d0Var2.q(false);
                    int i115 = i15 >> 3;
                    int i116 = i15 >> 6;
                    NezukoCustomSlider(f9, bVar, f10, z9, cVar, (c) objA, y1.q(), d0Var2, (i115 & 896) | (i115 & 14) | (i115 & 112) | (i116 & 7168) | (i116 & 57344), 0);
                    objArr = new Object[2];
                    fValueOf = Float.valueOf(f9);
                    if (z9) {
                        objArr[0] = fValueOf;
                        objArr[1] = str2;
                        str4 = String.format("%.2f %s", Arrays.copyOf(objArr, 2));
                    } else {
                        objArr[0] = fValueOf;
                        objArr[1] = str2;
                        str4 = String.format("%.0f %s", Arrays.copyOf(objArr, 2));
                    }
                    d.l(str4, "format(format, *args)");
                    androidx.compose.material3.c0.b(str4, k0.e(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), s4.h.L(11), null, p1.l.f7034x, null, 0L, null, new v1.k(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
                    d0Var = d0Var2;
                    a2.a.t(d0Var, false, true, false, false);
                    z10 = z9;
                    cVar6 = cVar5;
                }
                u1VarS = d0Var.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new C00063(str, f9, bVar, f10, str2, z10, cVar, cVar6, i9, i10);
            }
            i11 |= 12582912;
            cVar3 = cVar2;
            i15 = i11;
            if ((i15 & 23967451) == 4793490) {
                if (i16 != 0) {
                    z9 = false;
                } else {
                    z9 = z8;
                }
                if (i13 != 0) {
                    cVar4 = C00051.INSTANCE;
                } else {
                    cVar4 = cVar3;
                }
                str3 = (String) d0Var2.k(NezukoMenuKt.getLocalActiveDraggingSlider());
                eVar = (e) d0Var2.k(NezukoMenuKt.getLocalDraggingChanged());
                boolean zC6 = d.c(str3, str);
                if (str3 != null) {
                    f11 = 1.0f;
                } else {
                    f11 = 1.0f;
                }
                s2 s2VarA6 = q.g.a(f11, i8.d.Z(150, null, 6), "SliderItemFade", d0Var2);
                lVar = n0.l.f6638s;
                o oVarH6 = s7.z.H(androidx.compose.ui.draw.a.a(k0.b(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA6)), 0, 3);
                n0.f fVar6 = n0.a.f6627y;
                u.c cVar12 = u.h.f8865a;
                u.e eVar7 = new u.e(8);
                d0Var2.U(693286680);
                vVarA = j0.a(eVar7, fVar6, d0Var2);
                d0Var2.U(-1323940314);
                bVar2 = (w1.b) d0Var2.k(f1.f973e);
                iVar = (w1.i) d0Var2.k(f1.f979k);
                h2Var = (h2) d0Var2.k(f1.f984p);
                g1.m.f4551k.getClass();
                kVar = g1.l.f4535b;
                bVarG = androidx.compose.ui.layout.a.g(oVarH6);
                if (!(d0Var2.f2429a instanceof c0.e)) {
                    e0.w();
                    throw null;
                }
                d0Var2.W();
                if (d0Var2.L) {
                    d0Var2.l(kVar);
                } else {
                    d0Var2.g0();
                }
                d0Var2.f2452x = false;
                e0.G(d0Var2, vVarA, g1.l.f4538e);
                e0.G(d0Var2, bVar2, g1.l.f4537d);
                e0.G(d0Var2, iVar, g1.l.f4539f);
                bVarG.invoke(y1.h(d0Var2, h2Var, g1.l.f4540g, d0Var2), d0Var2, 0);
                d0Var2.U(2058660585);
                cVar5 = cVar4;
                androidx.compose.material3.c0.b(str, k0.e(lVar, 75), NezukoStateKt.getNezukoTextWhite(), s4.h.L(11), null, p1.l.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
                d0Var2.U(1618982084);
                zE = d0Var2.e(eVar) | d0Var2.e(str) | d0Var2.e(cVar5);
                objA = d0Var2.A();
                if (zE) {
                    objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                    d0Var2.e0(objA);
                } else {
                    objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                    d0Var2.e0(objA);
                }
                d0Var2.q(false);
                int i117 = i15 >> 3;
                int i118 = i15 >> 6;
                NezukoCustomSlider(f9, bVar, f10, z9, cVar, (c) objA, y1.q(), d0Var2, (i117 & 896) | (i117 & 14) | (i117 & 112) | (i118 & 7168) | (i118 & 57344), 0);
                objArr = new Object[2];
                fValueOf = Float.valueOf(f9);
                if (z9) {
                    objArr[0] = fValueOf;
                    objArr[1] = str2;
                    str4 = String.format("%.2f %s", Arrays.copyOf(objArr, 2));
                } else {
                    objArr[0] = fValueOf;
                    objArr[1] = str2;
                    str4 = String.format("%.0f %s", Arrays.copyOf(objArr, 2));
                }
                d.l(str4, "format(format, *args)");
                androidx.compose.material3.c0.b(str4, k0.e(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), s4.h.L(11), null, p1.l.f7034x, null, 0L, null, new v1.k(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
                d0Var = d0Var2;
                a2.a.t(d0Var, false, true, false, false);
                z10 = z9;
                cVar6 = cVar5;
            } else {
                if (i16 != 0) {
                    z9 = false;
                } else {
                    z9 = z8;
                }
                if (i13 != 0) {
                    cVar4 = C00051.INSTANCE;
                } else {
                    cVar4 = cVar3;
                }
                str3 = (String) d0Var2.k(NezukoMenuKt.getLocalActiveDraggingSlider());
                eVar = (e) d0Var2.k(NezukoMenuKt.getLocalDraggingChanged());
                boolean zC7 = d.c(str3, str);
                if (str3 != null) {
                    f11 = 1.0f;
                } else {
                    f11 = 1.0f;
                }
                s2 s2VarA7 = q.g.a(f11, i8.d.Z(150, null, 6), "SliderItemFade", d0Var2);
                lVar = n0.l.f6638s;
                o oVarH7 = s7.z.H(androidx.compose.ui.draw.a.a(k0.b(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA7)), 0, 3);
                n0.f fVar7 = n0.a.f6627y;
                u.c cVar13 = u.h.f8865a;
                u.e eVar8 = new u.e(8);
                d0Var2.U(693286680);
                vVarA = j0.a(eVar8, fVar7, d0Var2);
                d0Var2.U(-1323940314);
                bVar2 = (w1.b) d0Var2.k(f1.f973e);
                iVar = (w1.i) d0Var2.k(f1.f979k);
                h2Var = (h2) d0Var2.k(f1.f984p);
                g1.m.f4551k.getClass();
                kVar = g1.l.f4535b;
                bVarG = androidx.compose.ui.layout.a.g(oVarH7);
                if (!(d0Var2.f2429a instanceof c0.e)) {
                    e0.w();
                    throw null;
                }
                d0Var2.W();
                if (d0Var2.L) {
                    d0Var2.l(kVar);
                } else {
                    d0Var2.g0();
                }
                d0Var2.f2452x = false;
                e0.G(d0Var2, vVarA, g1.l.f4538e);
                e0.G(d0Var2, bVar2, g1.l.f4537d);
                e0.G(d0Var2, iVar, g1.l.f4539f);
                bVarG.invoke(y1.h(d0Var2, h2Var, g1.l.f4540g, d0Var2), d0Var2, 0);
                d0Var2.U(2058660585);
                cVar5 = cVar4;
                androidx.compose.material3.c0.b(str, k0.e(lVar, 75), NezukoStateKt.getNezukoTextWhite(), s4.h.L(11), null, p1.l.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
                d0Var2.U(1618982084);
                zE = d0Var2.e(eVar) | d0Var2.e(str) | d0Var2.e(cVar5);
                objA = d0Var2.A();
                if (zE) {
                    objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                    d0Var2.e0(objA);
                } else {
                    objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                    d0Var2.e0(objA);
                }
                d0Var2.q(false);
                int i119 = i15 >> 3;
                int i1110 = i15 >> 6;
                NezukoCustomSlider(f9, bVar, f10, z9, cVar, (c) objA, y1.q(), d0Var2, (i119 & 896) | (i119 & 14) | (i119 & 112) | (i1110 & 7168) | (i1110 & 57344), 0);
                objArr = new Object[2];
                fValueOf = Float.valueOf(f9);
                if (z9) {
                    objArr[0] = fValueOf;
                    objArr[1] = str2;
                    str4 = String.format("%.2f %s", Arrays.copyOf(objArr, 2));
                } else {
                    objArr[0] = fValueOf;
                    objArr[1] = str2;
                    str4 = String.format("%.0f %s", Arrays.copyOf(objArr, 2));
                }
                d.l(str4, "format(format, *args)");
                androidx.compose.material3.c0.b(str4, k0.e(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), s4.h.L(11), null, p1.l.f7034x, null, 0L, null, new v1.k(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
                d0Var = d0Var2;
                a2.a.t(d0Var, false, true, false, false);
                z10 = z9;
                cVar6 = cVar5;
            }
            u1VarS = d0Var.s();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new C00063(str, f9, bVar, f10, str2, z10, cVar, cVar6, i9, i10);
        }
        i11 |= 196608;
        z8 = z;
        if ((i10 & 64) != 0) {
            if ((3670016 & i9) == 0) {
                if (d0Var2.g(cVar)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
            }
            i13 = i10 & 128;
            if (i13 != 0) {
                if ((29360128 & i9) == 0) {
                    cVar3 = cVar2;
                    if (d0Var2.g(cVar3)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i11 |= i14;
                }
                i15 = i11;
                if ((i15 & 23967451) == 4793490) {
                    if (i16 != 0) {
                        z9 = false;
                    } else {
                        z9 = z8;
                    }
                    if (i13 != 0) {
                        cVar4 = C00051.INSTANCE;
                    } else {
                        cVar4 = cVar3;
                    }
                    str3 = (String) d0Var2.k(NezukoMenuKt.getLocalActiveDraggingSlider());
                    eVar = (e) d0Var2.k(NezukoMenuKt.getLocalDraggingChanged());
                    boolean zC8 = d.c(str3, str);
                    if (str3 != null) {
                        f11 = 1.0f;
                    } else {
                        f11 = 1.0f;
                    }
                    s2 s2VarA8 = q.g.a(f11, i8.d.Z(150, null, 6), "SliderItemFade", d0Var2);
                    lVar = n0.l.f6638s;
                    o oVarH8 = s7.z.H(androidx.compose.ui.draw.a.a(k0.b(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA8)), 0, 3);
                    n0.f fVar8 = n0.a.f6627y;
                    u.c cVar14 = u.h.f8865a;
                    u.e eVar9 = new u.e(8);
                    d0Var2.U(693286680);
                    vVarA = j0.a(eVar9, fVar8, d0Var2);
                    d0Var2.U(-1323940314);
                    bVar2 = (w1.b) d0Var2.k(f1.f973e);
                    iVar = (w1.i) d0Var2.k(f1.f979k);
                    h2Var = (h2) d0Var2.k(f1.f984p);
                    g1.m.f4551k.getClass();
                    kVar = g1.l.f4535b;
                    bVarG = androidx.compose.ui.layout.a.g(oVarH8);
                    if (!(d0Var2.f2429a instanceof c0.e)) {
                        e0.w();
                        throw null;
                    }
                    d0Var2.W();
                    if (d0Var2.L) {
                        d0Var2.l(kVar);
                    } else {
                        d0Var2.g0();
                    }
                    d0Var2.f2452x = false;
                    e0.G(d0Var2, vVarA, g1.l.f4538e);
                    e0.G(d0Var2, bVar2, g1.l.f4537d);
                    e0.G(d0Var2, iVar, g1.l.f4539f);
                    bVarG.invoke(y1.h(d0Var2, h2Var, g1.l.f4540g, d0Var2), d0Var2, 0);
                    d0Var2.U(2058660585);
                    cVar5 = cVar4;
                    androidx.compose.material3.c0.b(str, k0.e(lVar, 75), NezukoStateKt.getNezukoTextWhite(), s4.h.L(11), null, p1.l.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
                    d0Var2.U(1618982084);
                    zE = d0Var2.e(eVar) | d0Var2.e(str) | d0Var2.e(cVar5);
                    objA = d0Var2.A();
                    if (zE) {
                        objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                        d0Var2.e0(objA);
                    } else {
                        objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                        d0Var2.e0(objA);
                    }
                    d0Var2.q(false);
                    int i1111 = i15 >> 3;
                    int i1112 = i15 >> 6;
                    NezukoCustomSlider(f9, bVar, f10, z9, cVar, (c) objA, y1.q(), d0Var2, (i1111 & 896) | (i1111 & 14) | (i1111 & 112) | (i1112 & 7168) | (i1112 & 57344), 0);
                    objArr = new Object[2];
                    fValueOf = Float.valueOf(f9);
                    if (z9) {
                        objArr[0] = fValueOf;
                        objArr[1] = str2;
                        str4 = String.format("%.2f %s", Arrays.copyOf(objArr, 2));
                    } else {
                        objArr[0] = fValueOf;
                        objArr[1] = str2;
                        str4 = String.format("%.0f %s", Arrays.copyOf(objArr, 2));
                    }
                    d.l(str4, "format(format, *args)");
                    androidx.compose.material3.c0.b(str4, k0.e(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), s4.h.L(11), null, p1.l.f7034x, null, 0L, null, new v1.k(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
                    d0Var = d0Var2;
                    a2.a.t(d0Var, false, true, false, false);
                    z10 = z9;
                    cVar6 = cVar5;
                } else {
                    if (i16 != 0) {
                        z9 = false;
                    } else {
                        z9 = z8;
                    }
                    if (i13 != 0) {
                        cVar4 = C00051.INSTANCE;
                    } else {
                        cVar4 = cVar3;
                    }
                    str3 = (String) d0Var2.k(NezukoMenuKt.getLocalActiveDraggingSlider());
                    eVar = (e) d0Var2.k(NezukoMenuKt.getLocalDraggingChanged());
                    boolean zC9 = d.c(str3, str);
                    if (str3 != null) {
                        f11 = 1.0f;
                    } else {
                        f11 = 1.0f;
                    }
                    s2 s2VarA9 = q.g.a(f11, i8.d.Z(150, null, 6), "SliderItemFade", d0Var2);
                    lVar = n0.l.f6638s;
                    o oVarH9 = s7.z.H(androidx.compose.ui.draw.a.a(k0.b(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA9)), 0, 3);
                    n0.f fVar9 = n0.a.f6627y;
                    u.c cVar15 = u.h.f8865a;
                    u.e eVar10 = new u.e(8);
                    d0Var2.U(693286680);
                    vVarA = j0.a(eVar10, fVar9, d0Var2);
                    d0Var2.U(-1323940314);
                    bVar2 = (w1.b) d0Var2.k(f1.f973e);
                    iVar = (w1.i) d0Var2.k(f1.f979k);
                    h2Var = (h2) d0Var2.k(f1.f984p);
                    g1.m.f4551k.getClass();
                    kVar = g1.l.f4535b;
                    bVarG = androidx.compose.ui.layout.a.g(oVarH9);
                    if (!(d0Var2.f2429a instanceof c0.e)) {
                        e0.w();
                        throw null;
                    }
                    d0Var2.W();
                    if (d0Var2.L) {
                        d0Var2.l(kVar);
                    } else {
                        d0Var2.g0();
                    }
                    d0Var2.f2452x = false;
                    e0.G(d0Var2, vVarA, g1.l.f4538e);
                    e0.G(d0Var2, bVar2, g1.l.f4537d);
                    e0.G(d0Var2, iVar, g1.l.f4539f);
                    bVarG.invoke(y1.h(d0Var2, h2Var, g1.l.f4540g, d0Var2), d0Var2, 0);
                    d0Var2.U(2058660585);
                    cVar5 = cVar4;
                    androidx.compose.material3.c0.b(str, k0.e(lVar, 75), NezukoStateKt.getNezukoTextWhite(), s4.h.L(11), null, p1.l.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
                    d0Var2.U(1618982084);
                    zE = d0Var2.e(eVar) | d0Var2.e(str) | d0Var2.e(cVar5);
                    objA = d0Var2.A();
                    if (zE) {
                        objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                        d0Var2.e0(objA);
                    } else {
                        objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                        d0Var2.e0(objA);
                    }
                    d0Var2.q(false);
                    int i1113 = i15 >> 3;
                    int i1114 = i15 >> 6;
                    NezukoCustomSlider(f9, bVar, f10, z9, cVar, (c) objA, y1.q(), d0Var2, (i1113 & 896) | (i1113 & 14) | (i1113 & 112) | (i1114 & 7168) | (i1114 & 57344), 0);
                    objArr = new Object[2];
                    fValueOf = Float.valueOf(f9);
                    if (z9) {
                        objArr[0] = fValueOf;
                        objArr[1] = str2;
                        str4 = String.format("%.2f %s", Arrays.copyOf(objArr, 2));
                    } else {
                        objArr[0] = fValueOf;
                        objArr[1] = str2;
                        str4 = String.format("%.0f %s", Arrays.copyOf(objArr, 2));
                    }
                    d.l(str4, "format(format, *args)");
                    androidx.compose.material3.c0.b(str4, k0.e(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), s4.h.L(11), null, p1.l.f7034x, null, 0L, null, new v1.k(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
                    d0Var = d0Var2;
                    a2.a.t(d0Var, false, true, false, false);
                    z10 = z9;
                    cVar6 = cVar5;
                }
                u1VarS = d0Var.s();
                if (u1VarS == null) {
                    return;
                }
                u1VarS.f2632d = new C00063(str, f9, bVar, f10, str2, z10, cVar, cVar6, i9, i10);
            }
            i11 |= 12582912;
            cVar3 = cVar2;
            i15 = i11;
            if ((i15 & 23967451) == 4793490) {
                if (i16 != 0) {
                    z9 = false;
                } else {
                    z9 = z8;
                }
                if (i13 != 0) {
                    cVar4 = C00051.INSTANCE;
                } else {
                    cVar4 = cVar3;
                }
                str3 = (String) d0Var2.k(NezukoMenuKt.getLocalActiveDraggingSlider());
                eVar = (e) d0Var2.k(NezukoMenuKt.getLocalDraggingChanged());
                boolean zC10 = d.c(str3, str);
                if (str3 != null) {
                    f11 = 1.0f;
                } else {
                    f11 = 1.0f;
                }
                s2 s2VarA10 = q.g.a(f11, i8.d.Z(150, null, 6), "SliderItemFade", d0Var2);
                lVar = n0.l.f6638s;
                o oVarH10 = s7.z.H(androidx.compose.ui.draw.a.a(k0.b(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA10)), 0, 3);
                n0.f fVar10 = n0.a.f6627y;
                u.c cVar16 = u.h.f8865a;
                u.e eVar11 = new u.e(8);
                d0Var2.U(693286680);
                vVarA = j0.a(eVar11, fVar10, d0Var2);
                d0Var2.U(-1323940314);
                bVar2 = (w1.b) d0Var2.k(f1.f973e);
                iVar = (w1.i) d0Var2.k(f1.f979k);
                h2Var = (h2) d0Var2.k(f1.f984p);
                g1.m.f4551k.getClass();
                kVar = g1.l.f4535b;
                bVarG = androidx.compose.ui.layout.a.g(oVarH10);
                if (!(d0Var2.f2429a instanceof c0.e)) {
                    e0.w();
                    throw null;
                }
                d0Var2.W();
                if (d0Var2.L) {
                    d0Var2.l(kVar);
                } else {
                    d0Var2.g0();
                }
                d0Var2.f2452x = false;
                e0.G(d0Var2, vVarA, g1.l.f4538e);
                e0.G(d0Var2, bVar2, g1.l.f4537d);
                e0.G(d0Var2, iVar, g1.l.f4539f);
                bVarG.invoke(y1.h(d0Var2, h2Var, g1.l.f4540g, d0Var2), d0Var2, 0);
                d0Var2.U(2058660585);
                cVar5 = cVar4;
                androidx.compose.material3.c0.b(str, k0.e(lVar, 75), NezukoStateKt.getNezukoTextWhite(), s4.h.L(11), null, p1.l.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
                d0Var2.U(1618982084);
                zE = d0Var2.e(eVar) | d0Var2.e(str) | d0Var2.e(cVar5);
                objA = d0Var2.A();
                if (zE) {
                    objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                    d0Var2.e0(objA);
                } else {
                    objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                    d0Var2.e0(objA);
                }
                d0Var2.q(false);
                int i1115 = i15 >> 3;
                int i1116 = i15 >> 6;
                NezukoCustomSlider(f9, bVar, f10, z9, cVar, (c) objA, y1.q(), d0Var2, (i1115 & 896) | (i1115 & 14) | (i1115 & 112) | (i1116 & 7168) | (i1116 & 57344), 0);
                objArr = new Object[2];
                fValueOf = Float.valueOf(f9);
                if (z9) {
                    objArr[0] = fValueOf;
                    objArr[1] = str2;
                    str4 = String.format("%.2f %s", Arrays.copyOf(objArr, 2));
                } else {
                    objArr[0] = fValueOf;
                    objArr[1] = str2;
                    str4 = String.format("%.0f %s", Arrays.copyOf(objArr, 2));
                }
                d.l(str4, "format(format, *args)");
                androidx.compose.material3.c0.b(str4, k0.e(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), s4.h.L(11), null, p1.l.f7034x, null, 0L, null, new v1.k(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
                d0Var = d0Var2;
                a2.a.t(d0Var, false, true, false, false);
                z10 = z9;
                cVar6 = cVar5;
            } else {
                if (i16 != 0) {
                    z9 = false;
                } else {
                    z9 = z8;
                }
                if (i13 != 0) {
                    cVar4 = C00051.INSTANCE;
                } else {
                    cVar4 = cVar3;
                }
                str3 = (String) d0Var2.k(NezukoMenuKt.getLocalActiveDraggingSlider());
                eVar = (e) d0Var2.k(NezukoMenuKt.getLocalDraggingChanged());
                boolean zC11 = d.c(str3, str);
                if (str3 != null) {
                    f11 = 1.0f;
                } else {
                    f11 = 1.0f;
                }
                s2 s2VarA11 = q.g.a(f11, i8.d.Z(150, null, 6), "SliderItemFade", d0Var2);
                lVar = n0.l.f6638s;
                o oVarH11 = s7.z.H(androidx.compose.ui.draw.a.a(k0.b(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA11)), 0, 3);
                n0.f fVar11 = n0.a.f6627y;
                u.c cVar17 = u.h.f8865a;
                u.e eVar12 = new u.e(8);
                d0Var2.U(693286680);
                vVarA = j0.a(eVar12, fVar11, d0Var2);
                d0Var2.U(-1323940314);
                bVar2 = (w1.b) d0Var2.k(f1.f973e);
                iVar = (w1.i) d0Var2.k(f1.f979k);
                h2Var = (h2) d0Var2.k(f1.f984p);
                g1.m.f4551k.getClass();
                kVar = g1.l.f4535b;
                bVarG = androidx.compose.ui.layout.a.g(oVarH11);
                if (!(d0Var2.f2429a instanceof c0.e)) {
                    e0.w();
                    throw null;
                }
                d0Var2.W();
                if (d0Var2.L) {
                    d0Var2.l(kVar);
                } else {
                    d0Var2.g0();
                }
                d0Var2.f2452x = false;
                e0.G(d0Var2, vVarA, g1.l.f4538e);
                e0.G(d0Var2, bVar2, g1.l.f4537d);
                e0.G(d0Var2, iVar, g1.l.f4539f);
                bVarG.invoke(y1.h(d0Var2, h2Var, g1.l.f4540g, d0Var2), d0Var2, 0);
                d0Var2.U(2058660585);
                cVar5 = cVar4;
                androidx.compose.material3.c0.b(str, k0.e(lVar, 75), NezukoStateKt.getNezukoTextWhite(), s4.h.L(11), null, p1.l.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
                d0Var2.U(1618982084);
                zE = d0Var2.e(eVar) | d0Var2.e(str) | d0Var2.e(cVar5);
                objA = d0Var2.A();
                if (zE) {
                    objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                    d0Var2.e0(objA);
                } else {
                    objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                    d0Var2.e0(objA);
                }
                d0Var2.q(false);
                int i1117 = i15 >> 3;
                int i1118 = i15 >> 6;
                NezukoCustomSlider(f9, bVar, f10, z9, cVar, (c) objA, y1.q(), d0Var2, (i1117 & 896) | (i1117 & 14) | (i1117 & 112) | (i1118 & 7168) | (i1118 & 57344), 0);
                objArr = new Object[2];
                fValueOf = Float.valueOf(f9);
                if (z9) {
                    objArr[0] = fValueOf;
                    objArr[1] = str2;
                    str4 = String.format("%.2f %s", Arrays.copyOf(objArr, 2));
                } else {
                    objArr[0] = fValueOf;
                    objArr[1] = str2;
                    str4 = String.format("%.0f %s", Arrays.copyOf(objArr, 2));
                }
                d.l(str4, "format(format, *args)");
                androidx.compose.material3.c0.b(str4, k0.e(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), s4.h.L(11), null, p1.l.f7034x, null, 0L, null, new v1.k(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
                d0Var = d0Var2;
                a2.a.t(d0Var, false, true, false, false);
                z10 = z9;
                cVar6 = cVar5;
            }
            u1VarS = d0Var.s();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new C00063(str, f9, bVar, f10, str2, z10, cVar, cVar6, i9, i10);
        }
        i12 = 1572864;
        i11 |= i12;
        i13 = i10 & 128;
        if (i13 != 0) {
            if ((29360128 & i9) == 0) {
                cVar3 = cVar2;
                if (d0Var2.g(cVar3)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i11 |= i14;
            }
            i15 = i11;
            if ((i15 & 23967451) == 4793490) {
                if (i16 != 0) {
                    z9 = false;
                } else {
                    z9 = z8;
                }
                if (i13 != 0) {
                    cVar4 = C00051.INSTANCE;
                } else {
                    cVar4 = cVar3;
                }
                str3 = (String) d0Var2.k(NezukoMenuKt.getLocalActiveDraggingSlider());
                eVar = (e) d0Var2.k(NezukoMenuKt.getLocalDraggingChanged());
                boolean zC12 = d.c(str3, str);
                if (str3 != null) {
                    f11 = 1.0f;
                } else {
                    f11 = 1.0f;
                }
                s2 s2VarA12 = q.g.a(f11, i8.d.Z(150, null, 6), "SliderItemFade", d0Var2);
                lVar = n0.l.f6638s;
                o oVarH12 = s7.z.H(androidx.compose.ui.draw.a.a(k0.b(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA12)), 0, 3);
                n0.f fVar12 = n0.a.f6627y;
                u.c cVar18 = u.h.f8865a;
                u.e eVar13 = new u.e(8);
                d0Var2.U(693286680);
                vVarA = j0.a(eVar13, fVar12, d0Var2);
                d0Var2.U(-1323940314);
                bVar2 = (w1.b) d0Var2.k(f1.f973e);
                iVar = (w1.i) d0Var2.k(f1.f979k);
                h2Var = (h2) d0Var2.k(f1.f984p);
                g1.m.f4551k.getClass();
                kVar = g1.l.f4535b;
                bVarG = androidx.compose.ui.layout.a.g(oVarH12);
                if (!(d0Var2.f2429a instanceof c0.e)) {
                    e0.w();
                    throw null;
                }
                d0Var2.W();
                if (d0Var2.L) {
                    d0Var2.l(kVar);
                } else {
                    d0Var2.g0();
                }
                d0Var2.f2452x = false;
                e0.G(d0Var2, vVarA, g1.l.f4538e);
                e0.G(d0Var2, bVar2, g1.l.f4537d);
                e0.G(d0Var2, iVar, g1.l.f4539f);
                bVarG.invoke(y1.h(d0Var2, h2Var, g1.l.f4540g, d0Var2), d0Var2, 0);
                d0Var2.U(2058660585);
                cVar5 = cVar4;
                androidx.compose.material3.c0.b(str, k0.e(lVar, 75), NezukoStateKt.getNezukoTextWhite(), s4.h.L(11), null, p1.l.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
                d0Var2.U(1618982084);
                zE = d0Var2.e(eVar) | d0Var2.e(str) | d0Var2.e(cVar5);
                objA = d0Var2.A();
                if (zE) {
                    objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                    d0Var2.e0(objA);
                } else {
                    objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                    d0Var2.e0(objA);
                }
                d0Var2.q(false);
                int i1119 = i15 >> 3;
                int i11110 = i15 >> 6;
                NezukoCustomSlider(f9, bVar, f10, z9, cVar, (c) objA, y1.q(), d0Var2, (i1119 & 896) | (i1119 & 14) | (i1119 & 112) | (i11110 & 7168) | (i11110 & 57344), 0);
                objArr = new Object[2];
                fValueOf = Float.valueOf(f9);
                if (z9) {
                    objArr[0] = fValueOf;
                    objArr[1] = str2;
                    str4 = String.format("%.2f %s", Arrays.copyOf(objArr, 2));
                } else {
                    objArr[0] = fValueOf;
                    objArr[1] = str2;
                    str4 = String.format("%.0f %s", Arrays.copyOf(objArr, 2));
                }
                d.l(str4, "format(format, *args)");
                androidx.compose.material3.c0.b(str4, k0.e(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), s4.h.L(11), null, p1.l.f7034x, null, 0L, null, new v1.k(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
                d0Var = d0Var2;
                a2.a.t(d0Var, false, true, false, false);
                z10 = z9;
                cVar6 = cVar5;
            } else {
                if (i16 != 0) {
                    z9 = false;
                } else {
                    z9 = z8;
                }
                if (i13 != 0) {
                    cVar4 = C00051.INSTANCE;
                } else {
                    cVar4 = cVar3;
                }
                str3 = (String) d0Var2.k(NezukoMenuKt.getLocalActiveDraggingSlider());
                eVar = (e) d0Var2.k(NezukoMenuKt.getLocalDraggingChanged());
                boolean zC13 = d.c(str3, str);
                if (str3 != null) {
                    f11 = 1.0f;
                } else {
                    f11 = 1.0f;
                }
                s2 s2VarA13 = q.g.a(f11, i8.d.Z(150, null, 6), "SliderItemFade", d0Var2);
                lVar = n0.l.f6638s;
                o oVarH13 = s7.z.H(androidx.compose.ui.draw.a.a(k0.b(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA13)), 0, 3);
                n0.f fVar13 = n0.a.f6627y;
                u.c cVar19 = u.h.f8865a;
                u.e eVar14 = new u.e(8);
                d0Var2.U(693286680);
                vVarA = j0.a(eVar14, fVar13, d0Var2);
                d0Var2.U(-1323940314);
                bVar2 = (w1.b) d0Var2.k(f1.f973e);
                iVar = (w1.i) d0Var2.k(f1.f979k);
                h2Var = (h2) d0Var2.k(f1.f984p);
                g1.m.f4551k.getClass();
                kVar = g1.l.f4535b;
                bVarG = androidx.compose.ui.layout.a.g(oVarH13);
                if (!(d0Var2.f2429a instanceof c0.e)) {
                    e0.w();
                    throw null;
                }
                d0Var2.W();
                if (d0Var2.L) {
                    d0Var2.l(kVar);
                } else {
                    d0Var2.g0();
                }
                d0Var2.f2452x = false;
                e0.G(d0Var2, vVarA, g1.l.f4538e);
                e0.G(d0Var2, bVar2, g1.l.f4537d);
                e0.G(d0Var2, iVar, g1.l.f4539f);
                bVarG.invoke(y1.h(d0Var2, h2Var, g1.l.f4540g, d0Var2), d0Var2, 0);
                d0Var2.U(2058660585);
                cVar5 = cVar4;
                androidx.compose.material3.c0.b(str, k0.e(lVar, 75), NezukoStateKt.getNezukoTextWhite(), s4.h.L(11), null, p1.l.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
                d0Var2.U(1618982084);
                zE = d0Var2.e(eVar) | d0Var2.e(str) | d0Var2.e(cVar5);
                objA = d0Var2.A();
                if (zE) {
                    objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                    d0Var2.e0(objA);
                } else {
                    objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                    d0Var2.e0(objA);
                }
                d0Var2.q(false);
                int i11111 = i15 >> 3;
                int i11112 = i15 >> 6;
                NezukoCustomSlider(f9, bVar, f10, z9, cVar, (c) objA, y1.q(), d0Var2, (i11111 & 896) | (i11111 & 14) | (i11111 & 112) | (i11112 & 7168) | (i11112 & 57344), 0);
                objArr = new Object[2];
                fValueOf = Float.valueOf(f9);
                if (z9) {
                    objArr[0] = fValueOf;
                    objArr[1] = str2;
                    str4 = String.format("%.2f %s", Arrays.copyOf(objArr, 2));
                } else {
                    objArr[0] = fValueOf;
                    objArr[1] = str2;
                    str4 = String.format("%.0f %s", Arrays.copyOf(objArr, 2));
                }
                d.l(str4, "format(format, *args)");
                androidx.compose.material3.c0.b(str4, k0.e(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), s4.h.L(11), null, p1.l.f7034x, null, 0L, null, new v1.k(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
                d0Var = d0Var2;
                a2.a.t(d0Var, false, true, false, false);
                z10 = z9;
                cVar6 = cVar5;
            }
            u1VarS = d0Var.s();
            if (u1VarS == null) {
                return;
            }
            u1VarS.f2632d = new C00063(str, f9, bVar, f10, str2, z10, cVar, cVar6, i9, i10);
        }
        i11 |= 12582912;
        cVar3 = cVar2;
        i15 = i11;
        if ((i15 & 23967451) == 4793490) {
            if (i16 != 0) {
                z9 = false;
            } else {
                z9 = z8;
            }
            if (i13 != 0) {
                cVar4 = C00051.INSTANCE;
            } else {
                cVar4 = cVar3;
            }
            str3 = (String) d0Var2.k(NezukoMenuKt.getLocalActiveDraggingSlider());
            eVar = (e) d0Var2.k(NezukoMenuKt.getLocalDraggingChanged());
            boolean zC14 = d.c(str3, str);
            if (str3 != null) {
                f11 = 1.0f;
            } else {
                f11 = 1.0f;
            }
            s2 s2VarA14 = q.g.a(f11, i8.d.Z(150, null, 6), "SliderItemFade", d0Var2);
            lVar = n0.l.f6638s;
            o oVarH14 = s7.z.H(androidx.compose.ui.draw.a.a(k0.b(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA14)), 0, 3);
            n0.f fVar14 = n0.a.f6627y;
            u.c cVar110 = u.h.f8865a;
            u.e eVar15 = new u.e(8);
            d0Var2.U(693286680);
            vVarA = j0.a(eVar15, fVar14, d0Var2);
            d0Var2.U(-1323940314);
            bVar2 = (w1.b) d0Var2.k(f1.f973e);
            iVar = (w1.i) d0Var2.k(f1.f979k);
            h2Var = (h2) d0Var2.k(f1.f984p);
            g1.m.f4551k.getClass();
            kVar = g1.l.f4535b;
            bVarG = androidx.compose.ui.layout.a.g(oVarH14);
            if (!(d0Var2.f2429a instanceof c0.e)) {
                e0.w();
                throw null;
            }
            d0Var2.W();
            if (d0Var2.L) {
                d0Var2.l(kVar);
            } else {
                d0Var2.g0();
            }
            d0Var2.f2452x = false;
            e0.G(d0Var2, vVarA, g1.l.f4538e);
            e0.G(d0Var2, bVar2, g1.l.f4537d);
            e0.G(d0Var2, iVar, g1.l.f4539f);
            bVarG.invoke(y1.h(d0Var2, h2Var, g1.l.f4540g, d0Var2), d0Var2, 0);
            d0Var2.U(2058660585);
            cVar5 = cVar4;
            androidx.compose.material3.c0.b(str, k0.e(lVar, 75), NezukoStateKt.getNezukoTextWhite(), s4.h.L(11), null, p1.l.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
            d0Var2.U(1618982084);
            zE = d0Var2.e(eVar) | d0Var2.e(str) | d0Var2.e(cVar5);
            objA = d0Var2.A();
            if (zE) {
                objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                d0Var2.e0(objA);
            } else {
                objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                d0Var2.e0(objA);
            }
            d0Var2.q(false);
            int i11113 = i15 >> 3;
            int i11114 = i15 >> 6;
            NezukoCustomSlider(f9, bVar, f10, z9, cVar, (c) objA, y1.q(), d0Var2, (i11113 & 896) | (i11113 & 14) | (i11113 & 112) | (i11114 & 7168) | (i11114 & 57344), 0);
            objArr = new Object[2];
            fValueOf = Float.valueOf(f9);
            if (z9) {
                objArr[0] = fValueOf;
                objArr[1] = str2;
                str4 = String.format("%.2f %s", Arrays.copyOf(objArr, 2));
            } else {
                objArr[0] = fValueOf;
                objArr[1] = str2;
                str4 = String.format("%.0f %s", Arrays.copyOf(objArr, 2));
            }
            d.l(str4, "format(format, *args)");
            androidx.compose.material3.c0.b(str4, k0.e(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), s4.h.L(11), null, p1.l.f7034x, null, 0L, null, new v1.k(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
            d0Var = d0Var2;
            a2.a.t(d0Var, false, true, false, false);
            z10 = z9;
            cVar6 = cVar5;
        } else {
            if (i16 != 0) {
                z9 = false;
            } else {
                z9 = z8;
            }
            if (i13 != 0) {
                cVar4 = C00051.INSTANCE;
            } else {
                cVar4 = cVar3;
            }
            str3 = (String) d0Var2.k(NezukoMenuKt.getLocalActiveDraggingSlider());
            eVar = (e) d0Var2.k(NezukoMenuKt.getLocalDraggingChanged());
            boolean zC15 = d.c(str3, str);
            if (str3 != null) {
                f11 = 1.0f;
            } else {
                f11 = 1.0f;
            }
            s2 s2VarA15 = q.g.a(f11, i8.d.Z(150, null, 6), "SliderItemFade", d0Var2);
            lVar = n0.l.f6638s;
            o oVarH15 = s7.z.H(androidx.compose.ui.draw.a.a(k0.b(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA15)), 0, 3);
            n0.f fVar15 = n0.a.f6627y;
            u.c cVar111 = u.h.f8865a;
            u.e eVar16 = new u.e(8);
            d0Var2.U(693286680);
            vVarA = j0.a(eVar16, fVar15, d0Var2);
            d0Var2.U(-1323940314);
            bVar2 = (w1.b) d0Var2.k(f1.f973e);
            iVar = (w1.i) d0Var2.k(f1.f979k);
            h2Var = (h2) d0Var2.k(f1.f984p);
            g1.m.f4551k.getClass();
            kVar = g1.l.f4535b;
            bVarG = androidx.compose.ui.layout.a.g(oVarH15);
            if (!(d0Var2.f2429a instanceof c0.e)) {
                e0.w();
                throw null;
            }
            d0Var2.W();
            if (d0Var2.L) {
                d0Var2.l(kVar);
            } else {
                d0Var2.g0();
            }
            d0Var2.f2452x = false;
            e0.G(d0Var2, vVarA, g1.l.f4538e);
            e0.G(d0Var2, bVar2, g1.l.f4537d);
            e0.G(d0Var2, iVar, g1.l.f4539f);
            bVarG.invoke(y1.h(d0Var2, h2Var, g1.l.f4540g, d0Var2), d0Var2, 0);
            d0Var2.U(2058660585);
            cVar5 = cVar4;
            androidx.compose.material3.c0.b(str, k0.e(lVar, 75), NezukoStateKt.getNezukoTextWhite(), s4.h.L(11), null, p1.l.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
            d0Var2.U(1618982084);
            zE = d0Var2.e(eVar) | d0Var2.e(str) | d0Var2.e(cVar5);
            objA = d0Var2.A();
            if (zE) {
                objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                d0Var2.e0(objA);
            } else {
                objA = new NezukoComponentsKt$PrecisionSliderItem$2$1$1(eVar, str, cVar5);
                d0Var2.e0(objA);
            }
            d0Var2.q(false);
            int i11115 = i15 >> 3;
            int i11116 = i15 >> 6;
            NezukoCustomSlider(f9, bVar, f10, z9, cVar, (c) objA, y1.q(), d0Var2, (i11115 & 896) | (i11115 & 14) | (i11115 & 112) | (i11116 & 7168) | (i11116 & 57344), 0);
            objArr = new Object[2];
            fValueOf = Float.valueOf(f9);
            if (z9) {
                objArr[0] = fValueOf;
                objArr[1] = str2;
                str4 = String.format("%.2f %s", Arrays.copyOf(objArr, 2));
            } else {
                objArr[0] = fValueOf;
                objArr[1] = str2;
                str4 = String.format("%.0f %s", Arrays.copyOf(objArr, 2));
            }
            d.l(str4, "format(format, *args)");
            androidx.compose.material3.c0.b(str4, k0.e(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), s4.h.L(11), null, p1.l.f7034x, null, 0L, null, new v1.k(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
            d0Var = d0Var2;
            a2.a.t(d0Var, false, true, false, false);
            z10 = z9;
            cVar6 = cVar5;
        }
        u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new C00063(str, f9, bVar, f10, str2, z10, cVar, cVar6, i9, i10);
    }

    private static final float PrecisionSliderItem$lambda$16(s2 s2Var) {
        return ((Number) s2Var.getValue()).floatValue();
    }

    public static final void PresetChip(String str, i7.a aVar, m mVar, int i9) {
        int i10;
        d0 d0Var;
        d.m(str, "label");
        d.m(aVar, "onClick");
        d0 d0Var2 = (d0) mVar;
        d0Var2.V(-1826877396);
        if ((i9 & 14) == 0) {
            i10 = (d0Var2.e(str) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        if ((i9 & 112) == 0) {
            i10 |= d0Var2.g(aVar) ? 32 : 16;
        }
        if ((i10 & 91) == 18 && d0Var2.x()) {
            d0Var2.P();
            d0Var = d0Var2;
        } else {
            float f9 = 6;
            o oVarQ = s7.z.q(h.l(androidx.compose.ui.draw.a.b(n0.l.f6638s, w.f.a(f9)), NezukoStateKt.getNezukoCardBg(), z.f8414a), 1, NezukoStateKt.getNezukoBorder(), w.f.a(f9));
            d0Var2.U(1157296644);
            boolean zE = d0Var2.e(aVar);
            Object objA = d0Var2.A();
            if (zE || objA == c0.l.f2533s) {
                objA = new NezukoComponentsKt$PresetChip$1$1(aVar);
                d0Var2.e0(objA);
            }
            d0Var2.q(false);
            o oVarH = s7.z.H(s7.z.w(oVarQ, (i7.a) objA), 8, 4);
            g gVar = n0.a.f6623u;
            d0Var2.U(733328855);
            v vVarB = u.o.b(gVar, false, d0Var2);
            d0Var2.U(-1323940314);
            w1.b bVar = (w1.b) d0Var2.k(f1.f973e);
            w1.i iVar = (w1.i) d0Var2.k(f1.f979k);
            h2 h2Var = (h2) d0Var2.k(f1.f984p);
            g1.m.f4551k.getClass();
            k kVar = g1.l.f4535b;
            j0.b bVarG = androidx.compose.ui.layout.a.g(oVarH);
            if (!(d0Var2.f2429a instanceof c0.e)) {
                e0.w();
                throw null;
            }
            d0Var2.W();
            if (d0Var2.L) {
                d0Var2.l(kVar);
            } else {
                d0Var2.g0();
            }
            d0Var2.f2452x = false;
            e0.G(d0Var2, vVarB, g1.l.f4538e);
            e0.G(d0Var2, bVar, g1.l.f4537d);
            e0.G(d0Var2, iVar, g1.l.f4539f);
            bVarG.invoke(y1.h(d0Var2, h2Var, g1.l.f4540g, d0Var2), d0Var2, 0);
            d0Var2.U(2058660585);
            androidx.compose.material3.c0.b(str, null, NezukoStateKt.getNezukoPinkPrimary(), s4.h.L(10), null, p1.l.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i10 & 14) | 200064, 0, 131026);
            d0Var = d0Var2;
            a2.a.t(d0Var, false, true, false, false);
        }
        u1 u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new C00073(str, aVar, i9);
    }

    public static final void SectionCard(String str, w0.e eVar, f fVar, m mVar, int i9) {
        int i10;
        d.m(str, "title");
        d.m(eVar, "icon");
        d.m(fVar, "content");
        d0 d0Var = (d0) mVar;
        d0Var.V(-2124679055);
        if ((i9 & 14) == 0) {
            i10 = (d0Var.e(str) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        if ((i9 & 112) == 0) {
            i10 |= d0Var.e(eVar) ? 32 : 16;
        }
        if ((i9 & 896) == 0) {
            i10 |= d0Var.g(fVar) ? 256 : 128;
        }
        if ((i10 & 731) == 146 && d0Var.x()) {
            d0Var.P();
        } else {
            h.a(k0.b(n0.l.f6638s, 1.0f), w.f.a(6), androidx.compose.material3.g.b(NezukoStateKt.getNezukoCardBg(), d0Var, 6, 14), null, new r.s(1, new g0(NezukoStateKt.getNezukoBorder())), q4.a.C(d0Var, -1072056641, new C00081(fVar, i10, eVar, str)), d0Var, 221190, 8);
        }
        u1 u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new C00092(str, eVar, fVar, i9);
    }

    public static final void ToggleItem(String str, String str2, boolean z, c cVar, m mVar, int i9) {
        int i10;
        d0 d0Var;
        d.m(str, "label");
        d.m(str2, "subtitle");
        d.m(cVar, "onCheckedChange");
        d0 d0Var2 = (d0) mVar;
        d0Var2.V(1466540770);
        if ((i9 & 14) == 0) {
            i10 = (d0Var2.e(str) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        if ((i9 & 112) == 0) {
            i10 |= d0Var2.e(str2) ? 32 : 16;
        }
        if ((i9 & 896) == 0) {
            i10 |= d0Var2.f(z) ? 256 : 128;
        }
        if ((i9 & 7168) == 0) {
            i10 |= d0Var2.g(cVar) ? 2048 : 1024;
        }
        int i11 = i10;
        if ((i11 & 5851) == 1170 && d0Var2.x()) {
            d0Var2.P();
            d0Var = d0Var2;
        } else {
            o oVarH = s7.z.H(k0.b(n0.l.f6638s, 1.0f), 0, 3);
            u.b bVar = u.h.f8867c;
            n0.f fVar = n0.a.f6627y;
            d0Var2.U(693286680);
            v vVarA = j0.a(bVar, fVar, d0Var2);
            d0Var2.U(-1323940314);
            t2 t2Var = f1.f973e;
            w1.b bVar2 = (w1.b) d0Var2.k(t2Var);
            t2 t2Var2 = f1.f979k;
            w1.i iVar = (w1.i) d0Var2.k(t2Var2);
            t2 t2Var3 = f1.f984p;
            h2 h2Var = (h2) d0Var2.k(t2Var3);
            g1.m.f4551k.getClass();
            k kVar = g1.l.f4535b;
            j0.b bVarG = androidx.compose.ui.layout.a.g(oVarH);
            boolean z8 = d0Var2.f2429a instanceof c0.e;
            if (!z8) {
                e0.w();
                throw null;
            }
            d0Var2.W();
            if (d0Var2.L) {
                d0Var2.l(kVar);
            } else {
                d0Var2.g0();
            }
            d0Var2.f2452x = false;
            j jVar = g1.l.f4538e;
            e0.G(d0Var2, vVarA, jVar);
            j jVar2 = g1.l.f4537d;
            e0.G(d0Var2, bVar2, jVar2);
            j jVar3 = g1.l.f4539f;
            e0.G(d0Var2, iVar, jVar3);
            j jVar4 = g1.l.f4540g;
            bVarG.invoke(y1.h(d0Var2, h2Var, jVar4, d0Var2), d0Var2, 0);
            d0Var2.U(2058660585);
            o oVarQ = y1.q();
            d0Var2.U(-483455358);
            v vVarA2 = u.v.a(u.h.f8866b, d0Var2);
            d0Var2.U(-1323940314);
            w1.b bVar3 = (w1.b) d0Var2.k(t2Var);
            w1.i iVar2 = (w1.i) d0Var2.k(t2Var2);
            h2 h2Var2 = (h2) d0Var2.k(t2Var3);
            j0.b bVarG2 = androidx.compose.ui.layout.a.g(oVarQ);
            if (!z8) {
                e0.w();
                throw null;
            }
            d0Var2.W();
            if (d0Var2.L) {
                d0Var2.l(kVar);
            } else {
                d0Var2.g0();
            }
            d0Var2.f2452x = false;
            e0.G(d0Var2, vVarA2, jVar);
            e0.G(d0Var2, bVar3, jVar2);
            e0.G(d0Var2, iVar2, jVar3);
            bVarG2.invoke(y1.h(d0Var2, h2Var2, jVar4, d0Var2), d0Var2, 0);
            d0Var2.U(2058660585);
            androidx.compose.material3.c0.b(str, null, NezukoStateKt.getNezukoTextWhite(), s4.h.L(11), null, p1.l.f7033w, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i11 & 14) | 200064, 0, 131026);
            androidx.compose.material3.c0.b(str2, null, NezukoStateKt.getNezukoTextMuted(), s4.h.L(9), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, ((i11 >> 3) & 14) | 3456, 0, 131058);
            d0Var = d0Var2;
            a2.a.t(d0Var, false, true, false, false);
            int i12 = i11 >> 6;
            CompactSwitch(z, cVar, d0Var, (i12 & 112) | (i12 & 14));
            a2.a.t(d0Var, false, true, false, false);
        }
        u1 u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new C00102(str, str2, z, cVar, i9);
    }
}
