// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import recovered.androidx.compose.material3.IconKt;
import recovered.androidx.compose.ui.platform.AndroidCompositionLocalsKtHolder;
import androidx.compose.ui.platform.ViewConfiguration;
import recovered.b1.ModifierPointerInput;
import androidx.compose.runtime.ComposerImpl;
import recovered.c0.AndroidxComposeRuntimeCompositionLocalKt;
import androidx.compose.runtime.Composer;
import recovered.c0.PathBuilderVector;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StaticCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.ui.layout.MeasurePolicy;
import recovered.g1.SetterLayoutNodeMerged;
import recovered.g1.FactoryLayoutNodeMerged;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections;
import kotlin.jvm.internal.Lambda;
import java.util.Arrays;
import java.util.List;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.RectangleShape;
import recovered.r.DpTextUnitLayoutNodeEmit;
import androidx.compose.ui.graphics.SolidColor;
import recovered.s0.GraphicsShapeHolderCanvas;
import recovered.u.OffsetModifier;
import recovered.u.RowKt;
import recovered.u.SizeModifierKtModifierSizeWidth;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import recovered.u.BoxWithConstraintsScopeImpl;
import androidx.compose.foundation.layout.ColumnScope;
import recovered.u.ColumnScopeInstance;
import recovered.v4.DiDalamnyaXLong;
import recovered.w0.VectorStatikKosong;
import kotlin.Unit;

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

        @Override // kotlin.jvm.functions.Function2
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

        @Override // kotlin.jvm.functions.Function2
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

        @Override // kotlin.jvm.functions.Function2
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
        final /* synthetic */ kotlin.jvm.functions.Function0 $onClose;
        final /* synthetic */ kotlin.jvm.functions.Function0 $onReset;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00012(kotlin.jvm.functions.Function0 aVar, kotlin.jvm.functions.Function0 aVar2, int i9) {
            super(2);
            this.$onReset = aVar;
            this.$onClose = aVar2;
            this.$$changed = i9;
        }

        @Override // kotlin.jvm.functions.Function2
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

        @Override // kotlin.jvm.functions.Function1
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
        final /* synthetic */ kotlin.ranges.ClosedRange $range;
        final /* synthetic */ float $step;
        final /* synthetic */ float $value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00032(kotlin.ranges.ClosedRange bVar, float f9, float f10, c cVar, boolean z, c cVar2) {
            super(3);
            this.$range = bVar;
            this.$value = f9;
            this.$step = f10;
            this.$onDragStateChange = cVar;
            this.$isDecimal = z;
            this.$onValueChange = cVar2;
        }

        @Override // kotlin.jvm.functions.Function3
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
            androidx.appcompat.app.AppCompatDialog(rVar, "$this$BoxWithConstraints");
            if ((((i9 & 14) == 0 ? i9 | (((d0) mVar).e(rVar) ? 4 : 2) : i9) & 91) == 18) {
                d0 d0Var2 = (d0) mVar;
                if (d0Var2.x()) {
                    d0Var2.P();
                    return;
                }
            }
            float f9 = androidx.compose.ui.unit.Constraints.f(((s) rVar).f8924b);
            if (f9 < 1.0f) {
                f9 = 1.0f;
            }
            float fFloatValue = Float.valueOf(((kotlin.ranges.ClosedFloatingPointRange) this.$range).f6868b).floatValue() - Float.valueOf(((kotlin.ranges.ClosedFloatingPointRange) this.$range).f6867a).floatValue();
            if (fFloatValue < 1.0f) {
                fFloatValue = 1.0f;
            }
            float fT = d.t((this.$value - Float.valueOf(((kotlin.ranges.ClosedFloatingPointRange) this.$range).f6867a).floatValue()) / fFloatValue, 0.0f, 1.0f);
            recovered.n0.AndroidxComposeUiModifier lVar = recovered.n0.AndroidxComposeUiModifier.f6638s;
            float f10 = 6;
            float f11 = 3;
            o oVarB = androidx.compose.ui.draw.a.b(recovered.k0.RememberSaveable(androidx.compose.runtime.saveable.SaverScope(lVar, 1.0f), f10), recovered.w.RoundedCornerShapeFactory.a(f11));
            long nezukoCardInner = NezukoStateKt.getNezukoCardInner();
            l0 l0Var = z.f8414a;
            recovered.u.BoxKt.a(recovered.s7.KBCoroutinesJobChannel.q(h.l(oVarB, nezukoCardInner, l0Var), (float) 0.8d, NezukoStateKt.getNezukoBorder(), recovered.w.RoundedCornerShapeFactory.a(f11)), mVar, 0);
            recovered.u.BoxKt.a(h.l(androidx.compose.ui.draw.a.b(recovered.k0.RememberSaveable(androidx.compose.runtime.saveable.SaverScope(lVar, fT), f10), recovered.w.RoundedCornerShapeFactory.a(f11)), NezukoStateKt.getNezukoPinkPrimary(), l0Var), mVar, 0);
            d0 d0Var3 = (d0) mVar;
            float f12 = 14;
            float fR = f9 - ((androidx.compose.ui.unit.Density) d0Var3.k(f1.f973e)).r(f12);
            float f13 = (fR >= 1.0f ? fR : 1.0f) * fT;
            o oVarA = recovered.k0.DisposableUnregisterSaveableEntry();
            kotlin.ranges.ClosedRange bVar = this.$range;
            Float fValueOf = Float.valueOf(this.$step);
            c cVar = this.$onValueChange;
            Object[] objArr = {this.$onDragStateChange, Float.valueOf(f9), this.$range, Float.valueOf(fFloatValue), Boolean.valueOf(this.$isDecimal), Float.valueOf(this.$step), cVar};
            c cVar2 = this.$onDragStateChange;
            kotlin.ranges.ClosedRange bVar2 = this.$range;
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
            recovered.s5.CaseComposerEmptySentinel eVar = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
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
            kotlin.ranges.ClosedRange bVar3 = this.$range;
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
            kotlin.ranges.ClosedRange bVar4 = this.$range;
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
            recovered.u.BoxKt.a(h0.b(oVarB2, bVar3, fValueOf2, (e) objA2), mVar, 0);
            o oVarC = recovered.k0.RememberSaveable(recovered.k0.SaveableStateRegistryEntryInner(new c0(((androidx.compose.ui.unit.Density) d0Var.k(f1.f973e)).E(f13), 0), f12), 18);
            float f16 = 4;
            recovered.u.BoxKt.a(recovered.s7.KBCoroutinesJobChannel.q(h.l(androidx.compose.ui.draw.a.b(oVarC, recovered.w.RoundedCornerShapeFactory.a(f16)), recovered.s0.AndroidxComposeUiGraphics.f8398c, l0Var), 1, NezukoStateKt.getNezukoPinkPrimary(), recovered.w.RoundedCornerShapeFactory.a(f16)), mVar, 0);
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
        final /* synthetic */ kotlin.ranges.ClosedRange $range;
        final /* synthetic */ float $step;
        final /* synthetic */ float $value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00043(float f9, kotlin.ranges.ClosedRange bVar, float f10, boolean z, c cVar, c cVar2, o oVar, int i9, int i10) {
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

        @Override // kotlin.jvm.functions.Function2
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

        @Override // kotlin.jvm.functions.Function1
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
        final /* synthetic */ kotlin.ranges.ClosedRange $range;
        final /* synthetic */ float $step;
        final /* synthetic */ String $unit;
        final /* synthetic */ float $value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00063(String str, float f9, kotlin.ranges.ClosedRange bVar, float f10, String str2, boolean z, c cVar, c cVar2, int i9, int i10) {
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

        @Override // kotlin.jvm.functions.Function2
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
        final /* synthetic */ kotlin.jvm.functions.Function0 $onClick;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00073(String str, kotlin.jvm.functions.Function0 aVar, int i9) {
            super(2);
            this.$label = str;
            this.$onClick = aVar;
            this.$$changed = i9;
        }

        @Override // kotlin.jvm.functions.Function2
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
        final /* synthetic */ androidx.compose.ui.graphics.vector.ImageVector $icon;
        final /* synthetic */ String $title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00081(f fVar, int i9, androidx.compose.ui.graphics.vector.ImageVector eVar, String str) {
            super(3);
            this.$content = fVar;
            this.$$dirty = i9;
            this.$icon = eVar;
            this.$title = str;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((w) obj, (m) obj2, ((Number) obj3).intValue());
            return l.f10897a;
        }

        public final void invoke(w wVar, m mVar, int i9) {
            androidx.appcompat.app.AppCompatDialog(wVar, "$this$Card");
            if ((i9 & 81) == 16) {
                d0 d0Var = (d0) mVar;
                if (d0Var.x()) {
                    d0Var.P();
                    return;
                }
            }
            recovered.n0.AndroidxComposeUiModifier lVar = recovered.n0.AndroidxComposeUiModifier.f6638s;
            o oVarG = recovered.s7.KBCoroutinesJobChannel.G(androidx.compose.runtime.saveable.SaverScope(lVar, 1.0f), 8);
            f fVar = this.$content;
            int i10 = this.$$dirty;
            androidx.compose.ui.graphics.vector.ImageVector eVar = this.$icon;
            String str = this.$title;
            d0 d0Var2 = (d0) mVar;
            d0Var2.U(-483455358);
            v vVarA = recovered.u.ColumnKt.a(recovered.u.AndroidxComposeFoundationLayout.f8866b, d0Var2);
            d0Var2.U(-1323940314);
            t2 t2Var = f1.f973e;
            androidx.compose.ui.unit.Density bVar = (androidx.compose.ui.unit.Density) d0Var2.k(t2Var);
            t2 t2Var2 = f1.f979k;
            androidx.compose.ui.unit.LayoutDirection iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(t2Var2);
            t2 t2Var3 = f1.f984p;
            h2 h2Var = (h2) d0Var2.k(t2Var3);
            recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
            k kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
            androidx.compose.runtime.internal.ComposableLambdaImpl bVarG = androidx.compose.ui.layout.a.g(oVarG);
            boolean z = d0Var2.f2429a instanceof androidx.compose.runtime.Applier;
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
            j jVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4538e;
            e0.G(d0Var2, vVarA, jVar);
            j jVar2 = recovered.g1.CompanionLayoutNodeFactorySetter.f4537d;
            e0.G(d0Var2, bVar, jVar2);
            j jVar3 = recovered.g1.CompanionLayoutNodeFactorySetter.f4539f;
            e0.G(d0Var2, iVar, jVar3);
            j jVar4 = recovered.g1.CompanionLayoutNodeFactorySetter.f4540g;
            y1.l(0, bVarG, y1.h(d0Var2, h2Var, jVar4, d0Var2), d0Var2, 2058660585);
            x xVar = x.f8931a;
            androidx.compose.ui.Alignment_Vertical fVar2 = androidx.compose.ui.Alignment_Companion.f6627y;
            float f9 = 6;
            recovered.u.ArrangementSpacedAligned eVar2 = new recovered.u.ArrangementSpacedAligned(f9);
            d0Var2.U(693286680);
            v vVarA2 = recovererecovered.d.HandlerAppCompatDialogHandler0.AndroidxComposeRuntimeInternal(eVar2, fVar2, d0Var2);
            d0Var2.U(-1323940314);
            androidx.compose.ui.unit.Density bVar2 = (androidx.compose.ui.unit.Density) d0Var2.k(t2Var);
            androidx.compose.ui.unit.LayoutDirection iVar2 = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(t2Var2);
            h2 h2Var2 = (h2) d0Var2.k(t2Var3);
            androidx.compose.runtime.internal.ComposableLambdaImpl bVarG2 = androidx.compose.ui.layout.a.g(lVar);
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
            n.b(eVar, null, androidx.compose.runtime.saveable.SaveableStateRegistry(lVar, 14), NezukoStateKt.getNezukoPinkPrimary(), d0Var2, (i11 & 14) | 3504, 0);
            recovered.androidx.compose.material3.TextKtKBInlined.b(str, null, NezukoStateKt.getNezukoPinkPrimary(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7034x, null, recovered.s4.ComposeUnitParcelFirebase.K(0.3d), null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (14 & i10) | 12782976, 0, 130898);
            recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var2, false, true, false, false);
            h.d(recovered.k0.RememberSaveable(lVar, 4), d0Var2);
            recovered.s7.KBCoroutinesJobChannel.d(null, (float) 0.8d, NezukoStateKt.getNezukoBorder(), d0Var2, 432, 1);
            h.d(recovered.k0.RememberSaveable(lVar, f9), d0Var2);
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
        final /* synthetic */ androidx.compose.ui.graphics.vector.ImageVector $icon;
        final /* synthetic */ String $title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00092(String str, androidx.compose.ui.graphics.vector.ImageVector eVar, f fVar, int i9) {
            super(2);
            this.$title = str;
            this.$icon = eVar;
            this.$content = fVar;
            this.$$changed = i9;
        }

        @Override // kotlin.jvm.functions.Function2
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

        @Override // kotlin.jvm.functions.Function2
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
        androidx.appcompat.app.AppCompatDialog(list, "options");
        androidx.appcompat.app.AppCompatDialog(cVar, "onSelect");
        d0 d0Var = (d0) mVar;
        d0Var.V(-945016302);
        float f9 = 6;
        o oVarB = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaverScope(recovered.n0.AndroidxComposeUiModifier.f6638s, 1.0f), recovered.w.RoundedCornerShapeFactory.a(f9));
        long nezukoCardInner = NezukoStateKt.getNezukoCardInner();
        l0 l0Var = z.f8414a;
        o oVarQ = recovered.s7.KBCoroutinesJobChannel.q(h.l(oVarB, nezukoCardInner, l0Var), 1, NezukoStateKt.getNezukoBorder(), recovered.w.RoundedCornerShapeFactory.a(f9));
        float f10 = 2;
        o oVarG = recovered.s7.KBCoroutinesJobChannel.G(oVarQ, f10);
        recovered.u.ArrangementStart cVar2 = recovered.u.AndroidxComposeFoundationLayout.f8865a;
        recovered.u.ArrangementSpacedAligned eVar = new recovered.u.ArrangementSpacedAligned(f10);
        d0Var.U(693286680);
        v vVarA = recovererecovered.d.HandlerAppCompatDialogHandler0.AndroidxComposeRuntimeInternal(eVar, androidx.compose.ui.Alignment_Companion.f6626x, d0Var);
        int i11 = -1323940314;
        d0Var.U(-1323940314);
        androidx.compose.ui.unit.Density bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
        androidx.compose.ui.unit.LayoutDirection iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
        h2 h2Var = (h2) d0Var.k(f1.f984p);
        recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
        k kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
        androidx.compose.runtime.internal.ComposableLambdaImpl bVarG = androidx.compose.ui.layout.a.g(oVarG);
        boolean z = d0Var.f2429a instanceof androidx.compose.runtime.Applier;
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
        e0.G(d0Var, vVarA, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
        e0.G(d0Var, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
        e0.G(d0Var, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
        y1.l(0, bVarG, y1.h(d0Var, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var), d0Var, 2058660585);
        d0Var.U(-1740266793);
        int i12 = 0;
        d0 d0Var2 = d0Var;
        for (Object obj : list) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                androidx.appcompat.app.AppCompatActivity0();
                throw null;
            }
            String str = (String) obj;
            boolean z8 = i12 == i9;
            float f11 = 5;
            boolean z9 = z8;
            o oVarL = h.l(androidx.compose.ui.draw.a.b(y1.q(), recovered.w.RoundedCornerShapeFactory.a(f11)), z8 ? NezukoStateKt.getNezukoPinkPrimary() : recovered.s0.AndroidxComposeUiGraphics.f8401f, l0Var);
            Integer numValueOf = Integer.valueOf(i12);
            d0Var2.U(511388516);
            boolean zE = d0Var2.e(numValueOf) | d0Var2.e(cVar);
            Object objA = d0Var2.A();
            if (zE || objA == recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s) {
                objA = new NezukoComponentsKt$AspectRatioSelector$1$1$1$1(cVar, i12);
                d0Var2.e0(objA);
            }
            d0Var2.q(r14);
            o oVarH = recovered.s7.KBCoroutinesJobChannel.H(recovered.s7.KBCoroutinesJobChannel.w(oVarL, (kotlin.jvm.functions.Function0) objA), (float) r14, f11);
            g gVar = androidx.compose.ui.Alignment_Companion.f6623u;
            d0Var2.U(733328855);
            v vVarB = recovered.u.BoxKt.b(gVar, r14, d0Var2);
            d0Var2.U(i11);
            androidx.compose.ui.unit.Density bVar2 = (androidx.compose.ui.unit.Density) d0Var2.k(f1.f973e);
            androidx.compose.ui.unit.LayoutDirection iVar2 = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(f1.f979k);
            h2 h2Var2 = (h2) d0Var2.k(f1.f984p);
            recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
            k kVar2 = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
            androidx.compose.runtime.internal.ComposableLambdaImpl bVarG2 = androidx.compose.ui.layout.a.g(oVarH);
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
            e0.G(d0Var2, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
            e0.G(d0Var2, bVar2, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
            e0.G(d0Var2, iVar2, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
            y1.l(r14, bVarG2, y1.h(d0Var2, h2Var2, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var2), d0Var2, 2058660585);
            d0 d0Var3 = d0Var2;
            recovered.androidx.compose.material3.TextKtKBInlined.b(str, null, z9 ? recovered.s0.AndroidxComposeUiGraphics.f8398c : NezukoStateKt.getNezukoTextMuted(), recovered.s4.ComposeUnitParcelFirebase.L(10), null, z9 ? androidx.compose.ui.text.font.FontWeight.f7034x : androidx.compose.ui.text.font.FontWeight.f7031u, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var3, 3072, 0, 131026);
            recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var3, false, true, false, false);
            d0Var2 = d0Var3;
            i12 = i13;
            l0Var = l0Var;
            z = z;
            i11 = -1323940314;
            r14 = 0;
        }
        d0 d0Var4 = d0Var2;
        recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var4, false, false, true, false);
        d0Var4.q(false);
        u1 u1VarS = d0Var4.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new AnonymousClass2(list, i9, cVar, i10);
    }

    public static final void CompactSwitch(boolean z, c cVar, m mVar, int i9) {
        int i10;
        androidx.appcompat.app.AppCompatDialog(cVar, "onCheckedChange");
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
            g gVar = z ? androidx.compose.ui.Alignment_Companion.f6624v : androidx.compose.ui.Alignment_Companion.f6622t;
            recovered.n0.AndroidxComposeUiModifier lVar = recovered.n0.AndroidxComposeUiModifier.f6638s;
            float f9 = 10;
            o oVarB = androidx.compose.ui.draw.a.b(recovered.k0.RememberSaveable(recovered.k0.SaveableStateRegistryEntryInner(lVar, 36), 20), recovered.w.RoundedCornerShapeFactory.a(f9));
            long nezukoPinkPrimary = z ? NezukoStateKt.getNezukoPinkPrimary() : NezukoStateKt.getNezukoCardInner();
            l0 l0Var = z.f8414a;
            o oVarQ = recovered.s7.KBCoroutinesJobChannel.q(h.l(oVarB, nezukoPinkPrimary, l0Var), 1, z ? NezukoStateKt.getNezukoPinkSecondary() : NezukoStateKt.getNezukoBorder(), recovered.w.RoundedCornerShapeFactory.a(f9));
            Boolean boolValueOf = Boolean.valueOf(z);
            d0Var.U(511388516);
            boolean zE = d0Var.e(boolValueOf) | d0Var.e(cVar);
            Object objA = d0Var.A();
            if (zE || objA == recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s) {
                objA = new NezukoComponentsKt$CompactSwitch$1$1(cVar, z);
                d0Var.e0(objA);
            }
            d0Var.q(false);
            o oVarG = recovered.s7.KBCoroutinesJobChannel.G(recovered.s7.KBCoroutinesJobChannel.w(oVarQ, (kotlin.jvm.functions.Function0) objA), 2);
            d0Var.U(733328855);
            v vVarB = recovered.u.BoxKt.b(gVar, false, d0Var);
            d0Var.U(-1323940314);
            androidx.compose.ui.unit.Density bVar = (androidx.compose.ui.unit.Density) d0Var.k(f1.f973e);
            androidx.compose.ui.unit.LayoutDirection iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var.k(f1.f979k);
            h2 h2Var = (h2) d0Var.k(f1.f984p);
            recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
            k kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
            androidx.compose.runtime.internal.ComposableLambdaImpl bVarG = androidx.compose.ui.layout.a.g(oVarG);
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
            recovered.u.BoxKt.a(h.l(androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(lVar, 16), recovered.w.RoundedCornerShapeFactory.f9404a), recovered.s0.AndroidxComposeUiGraphics.f8398c, l0Var), d0Var, 0);
            d0Var.q(false);
            d0Var.q(true);
            d0Var.q(false);
            d0Var.q(false);
        }
        u1 u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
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
        u1 u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new AnonymousClass1(i9);
    }

    public static final void HeaderSection(kotlin.jvm.functions.Function0 aVar, kotlin.jvm.functions.Function0 aVar2, m mVar, int i9) {
        int i10;
        k kVar;
        d0 d0Var;
        androidx.appcompat.app.AppCompatDialog(aVar, "onReset");
        androidx.appcompat.app.AppCompatDialog(aVar2, "onClose");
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
            recovered.n0.AndroidxComposeUiModifier lVar = recovered.n0.AndroidxComposeUiModifier.f6638s;
            o oVarB = androidx.compose.runtime.saveable.SaverScope(lVar, 1.0f);
            u.b bVar = recovered.u.AndroidxComposeFoundationLayout.f8867c;
            androidx.compose.ui.Alignment_Vertical fVar = androidx.compose.ui.Alignment_Companion.f6627y;
            d0Var2.U(693286680);
            v vVarA = recovererecovered.d.HandlerAppCompatDialogHandler0.AndroidxComposeRuntimeInternal(bVar, fVar, d0Var2);
            d0Var2.U(-1323940314);
            t2 t2Var = f1.f973e;
            androidx.compose.ui.unit.Density bVar2 = (androidx.compose.ui.unit.Density) d0Var2.k(t2Var);
            t2 t2Var2 = f1.f979k;
            androidx.compose.ui.unit.LayoutDirection iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(t2Var2);
            t2 t2Var3 = f1.f984p;
            h2 h2Var = (h2) d0Var2.k(t2Var3);
            recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
            k kVar2 = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
            androidx.compose.runtime.internal.ComposableLambdaImpl bVarG = androidx.compose.ui.layout.a.g(oVarB);
            androidx.compose.runtime.Applier eVar = d0Var2.f2429a;
            boolean z = eVar instanceof androidx.compose.runtime.Applier;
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
            j jVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4538e;
            e0.G(d0Var2, vVarA, jVar);
            j jVar2 = recovered.g1.CompanionLayoutNodeFactorySetter.f4537d;
            e0.G(d0Var2, bVar2, jVar2);
            j jVar3 = recovered.g1.CompanionLayoutNodeFactorySetter.f4539f;
            e0.G(d0Var2, iVar, jVar3);
            j jVar4 = recovered.g1.CompanionLayoutNodeFactorySetter.f4540g;
            y1.l(0, bVarG, y1.h(d0Var2, h2Var, jVar4, d0Var2), d0Var2, 2058660585);
            recovered.u.ArrangementSpacedAligned eVar2 = new recovered.u.ArrangementSpacedAligned(8);
            d0Var2.U(693286680);
            v vVarA2 = recovererecovered.d.HandlerAppCompatDialogHandler0.AndroidxComposeRuntimeInternal(eVar2, fVar, d0Var2);
            d0Var2.U(-1323940314);
            androidx.compose.ui.unit.Density bVar3 = (androidx.compose.ui.unit.Density) d0Var2.k(t2Var);
            androidx.compose.ui.unit.LayoutDirection iVar2 = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(t2Var2);
            h2 h2Var2 = (h2) d0Var2.k(t2Var3);
            androidx.compose.runtime.internal.ComposableLambdaImpl bVarG2 = androidx.compose.ui.layout.a.g(lVar);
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
            o oVarB2 = androidx.compose.ui.draw.a.b(androidx.compose.runtime.saveable.SaveableStateRegistry(lVar, 30), recovered.w.RoundedCornerShapeFactory.a(f9));
            long nezukoPinkPrimary = NezukoStateKt.getNezukoPinkPrimary();
            l0 l0Var = z.f8414a;
            float f10 = 1;
            o oVarQ = recovered.s7.KBCoroutinesJobChannel.q(h.l(oVarB2, nezukoPinkPrimary, l0Var), f10, NezukoStateKt.getNezukoPinkSecondary(), recovered.w.RoundedCornerShapeFactory.a(f9));
            g gVar = androidx.compose.ui.Alignment_Companion.f6623u;
            d0Var2.U(733328855);
            v vVarB = recovered.u.BoxKt.b(gVar, false, d0Var2);
            d0Var2.U(-1323940314);
            androidx.compose.ui.unit.Density bVar4 = (androidx.compose.ui.unit.Density) d0Var2.k(t2Var);
            androidx.compose.ui.unit.LayoutDirection iVar3 = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(t2Var2);
            h2 h2Var3 = (h2) d0Var2.k(t2Var3);
            androidx.compose.runtime.internal.ComposableLambdaImpl bVarG3 = androidx.compose.ui.layout.a.g(oVarQ);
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
            androidx.compose.ui.graphics.vector.ImageVector eVarB = d.f9160b;
            if (eVarB == null) {
                recovered.w0.ImageVectorBuilder dVar = new recovered.w0.ImageVectorBuilder("Filled.Settings");
                int i12 = b1.f9434a;
                g0 g0Var = new g0(recovered.s0.AndroidxComposeUiGraphics.f8397b);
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
                recovered.w0.PathSegmentReflectiveCurveTo mVar2 = new recovered.w0.PathSegmentReflectiveCurveTo(13.98f, 15.6f, 12.0f, 15.6f);
                List list = r1Var.f2607a;
                list.add(mVar2);
                r1Var.b();
                recovered.w0.ImageVectorBuilder.a(dVar, list, g0Var);
                eVarB = dVar.b();
                d.f9160b = eVarB;
            }
            n.b(eVarB, "Menu Icon", androidx.compose.runtime.saveable.SaveableStateRegistry(lVar, 16), recovered.s0.AndroidxComposeUiGraphics.f8398c, d0Var2, 3504, 0);
            recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var2, false, true, false, false);
            d0Var2.U(-483455358);
            v vVarA3 = recovered.u.ColumnKt.a(recovered.u.AndroidxComposeFoundationLayout.f8866b, d0Var2);
            d0Var2.U(-1323940314);
            androidx.compose.ui.unit.Density bVar5 = (androidx.compose.ui.unit.Density) d0Var2.k(t2Var);
            androidx.compose.ui.unit.LayoutDirection iVar4 = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(t2Var2);
            h2 h2Var4 = (h2) d0Var2.k(t2Var3);
            androidx.compose.runtime.internal.ComposableLambdaImpl bVarG4 = androidx.compose.ui.layout.a.g(lVar);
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
            v vVarA4 = recovererecovered.d.HandlerAppCompatDialogHandler0.AndroidxComposeRuntimeInternal(recovered.u.AndroidxComposeFoundationLayout.f8865a, fVar, d0Var2);
            d0Var2.U(-1323940314);
            androidx.compose.ui.unit.Density bVar6 = (androidx.compose.ui.unit.Density) d0Var2.k(t2Var);
            androidx.compose.ui.unit.LayoutDirection iVar5 = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(t2Var2);
            h2 h2Var5 = (h2) d0Var2.k(t2Var3);
            androidx.compose.runtime.internal.ComposableLambdaImpl bVarG5 = androidx.compose.ui.layout.a.g(lVar);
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
            long jL = recovered.s4.ComposeUnitParcelFirebase.L(14);
            androidx.compose.ui.text.font.FontWeight lVar2 = androidx.compose.ui.text.font.FontWeight.f7034x;
            recovered.androidx.compose.material3.TextKtKBInlined.b("NEZUKO", null, nezukoPinkPrimary2, jL, null, lVar2, null, recovered.s4.ComposeUnitParcelFirebase.K(0.5d), null, null, 0L, 0, false, 0, 0, null, null, d0Var2, 12782982, 0, 130898);
            h.d(recovered.k0.SaveableStateRegistryEntryInner(lVar, 4), d0Var2);
            recovered.androidx.compose.material3.TextKtKBInlined.b("MENU", null, NezukoStateKt.getNezukoTextWhite(), recovered.s4.ComposeUnitParcelFirebase.L(14), null, lVar2, null, recovered.s4.ComposeUnitParcelFirebase.K(0.5d), null, null, 0L, 0, false, 0, 0, null, null, d0Var2, 12782982, 0, 130898);
            d0Var2.q(false);
            d0Var2.q(true);
            d0Var2.q(false);
            d0Var2.q(false);
            recovered.androidx.compose.material3.TextKtKBInlined.b("Game Settings", null, NezukoStateKt.getNezukoTextMuted(), recovered.s4.ComposeUnitParcelFirebase.L(9), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, 3462, 0, 131058);
            recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var2, false, true, false, false);
            d0Var2.q(false);
            d0Var2.q(true);
            d0Var2.q(false);
            d0Var2.q(false);
            recovered.u.ArrangementSpacedAligned eVar3 = new recovered.u.ArrangementSpacedAligned(f9);
            d0Var2.U(693286680);
            v vVarA5 = recovererecovered.d.HandlerAppCompatDialogHandler0.AndroidxComposeRuntimeInternal(eVar3, fVar, d0Var2);
            d0Var2.U(-1323940314);
            androidx.compose.ui.unit.Density bVar7 = (androidx.compose.ui.unit.Density) d0Var2.k(t2Var);
            androidx.compose.ui.unit.LayoutDirection iVar6 = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(t2Var2);
            h2 h2Var6 = (h2) d0Var2.k(t2Var3);
            androidx.compose.runtime.internal.ComposableLambdaImpl bVarG6 = androidx.compose.ui.layout.a.g(lVar);
            if (!(eVar instanceof androidx.compose.runtime.Applier)) {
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
            o oVarQ2 = recovered.s7.KBCoroutinesJobChannel.q(h.l(androidx.compose.ui.draw.a.b(lVar, recovered.w.RoundedCornerShapeFactory.a(f9)), NezukoStateKt.getNezukoCardInner(), l0Var), f10, NezukoStateKt.getNezukoBorder(), recovered.w.RoundedCornerShapeFactory.a(f9));
            float f11 = 28;
            o oVarD = androidx.compose.runtime.saveable.SaveableStateRegistry(oVarQ2, f11);
            ComposableSingletons$NezukoComponentsKt composableSingletons$NezukoComponentsKt = ComposableSingletons$NezukoComponentsKt.INSTANCE;
            d0Var = d0Var2;
            recovered.q4.KBComposeRuntimeAndroidX.d(aVar, oVarD, false, null, null, composableSingletons$NezukoComponentsKkotlinx.coroutines.sync.MutexImpl26getLambda1$app_release(), d0Var2, (i11 & 14) | 196608, 28);
            recovered.q4.KBComposeRuntimeAndroidX.d(aVar2, androidx.compose.runtime.saveable.SaveableStateRegistry(recovered.s7.KBCoroutinesJobChannel.q(h.l(androidx.compose.ui.draw.a.b(lVar, recovered.w.RoundedCornerShapeFactory.a(f9)), recovered.s0.AndroidxComposeUiGraphics.b(NezukoStateKt.getNezukoPinkPrimary(), 0.2f), l0Var), f10, NezukoStateKt.getNezukoPinkPrimary(), recovered.w.RoundedCornerShapeFactory.a(f9)), f11), false, null, null, composableSingletons$NezukoComponentsKkotlinx.coroutines.sync.MutexImpl27getLambda2$app_release(), d0Var, ((i11 >> 3) & 14) | 196608, 28);
            recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
            recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
        }
        u1 u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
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
    public static final void NezukoCustomSlider(float f9, kotlin.ranges.ClosedRange bVar, float f10, boolean z, c cVar, c cVar2, o oVar, m mVar, int i9, int i10) {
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
        androidx.appcompat.app.AppCompatDialog(bVar, "range");
        androidx.appcompat.app.AppCompatDialog(cVar, "onValueChange");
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
                            oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        } else {
                            oVar3 = oVar2;
                        }
                        recovered.q4.KBComposeRuntimeAndroidX.c(recovered.k0.RememberSaveable(androidx.compose.runtime.saveable.SaverScope(oVar3, 1.0f), 22), androidx.compose.ui.Alignment_Companion.f6622t, false, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
                        z10 = z9;
                        cVar5 = cVar4;
                        oVar4 = oVar3;
                    } else {
                        d0Var.P();
                        oVar4 = oVar2;
                        cVar5 = cVar3;
                        z10 = z8;
                    }
                    u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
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
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    recovered.q4.KBComposeRuntimeAndroidX.c(recovered.k0.RememberSaveable(androidx.compose.runtime.saveable.SaverScope(oVar3, 1.0f), 22), androidx.compose.ui.Alignment_Companion.f6622t, false, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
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
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    recovered.q4.KBComposeRuntimeAndroidX.c(recovered.k0.RememberSaveable(androidx.compose.runtime.saveable.SaverScope(oVar3, 1.0f), 22), androidx.compose.ui.Alignment_Companion.f6622t, false, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
                    z10 = z9;
                    cVar5 = cVar4;
                    oVar4 = oVar3;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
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
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    recovered.q4.KBComposeRuntimeAndroidX.c(recovered.k0.RememberSaveable(androidx.compose.runtime.saveable.SaverScope(oVar3, 1.0f), 22), androidx.compose.ui.Alignment_Companion.f6622t, false, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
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
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    recovered.q4.KBComposeRuntimeAndroidX.c(recovered.k0.RememberSaveable(androidx.compose.runtime.saveable.SaverScope(oVar3, 1.0f), 22), androidx.compose.ui.Alignment_Companion.f6622t, false, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
                    z10 = z9;
                    cVar5 = cVar4;
                    oVar4 = oVar3;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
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
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                recovered.q4.KBComposeRuntimeAndroidX.c(recovered.k0.RememberSaveable(androidx.compose.runtime.saveable.SaverScope(oVar3, 1.0f), 22), androidx.compose.ui.Alignment_Companion.f6622t, false, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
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
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                recovered.q4.KBComposeRuntimeAndroidX.c(recovered.k0.RememberSaveable(androidx.compose.runtime.saveable.SaverScope(oVar3, 1.0f), 22), androidx.compose.ui.Alignment_Companion.f6622t, false, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
                z10 = z9;
                cVar5 = cVar4;
                oVar4 = oVar3;
            }
            u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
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
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    recovered.q4.KBComposeRuntimeAndroidX.c(recovered.k0.RememberSaveable(androidx.compose.runtime.saveable.SaverScope(oVar3, 1.0f), 22), androidx.compose.ui.Alignment_Companion.f6622t, false, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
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
                        oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    } else {
                        oVar3 = oVar2;
                    }
                    recovered.q4.KBComposeRuntimeAndroidX.c(recovered.k0.RememberSaveable(androidx.compose.runtime.saveable.SaverScope(oVar3, 1.0f), 22), androidx.compose.ui.Alignment_Companion.f6622t, false, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
                    z10 = z9;
                    cVar5 = cVar4;
                    oVar4 = oVar3;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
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
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                recovered.q4.KBComposeRuntimeAndroidX.c(recovered.k0.RememberSaveable(androidx.compose.runtime.saveable.SaverScope(oVar3, 1.0f), 22), androidx.compose.ui.Alignment_Companion.f6622t, false, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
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
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                recovered.q4.KBComposeRuntimeAndroidX.c(recovered.k0.RememberSaveable(androidx.compose.runtime.saveable.SaverScope(oVar3, 1.0f), 22), androidx.compose.ui.Alignment_Companion.f6622t, false, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
                z10 = z9;
                cVar5 = cVar4;
                oVar4 = oVar3;
            }
            u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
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
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                recovered.q4.KBComposeRuntimeAndroidX.c(recovered.k0.RememberSaveable(androidx.compose.runtime.saveable.SaverScope(oVar3, 1.0f), 22), androidx.compose.ui.Alignment_Companion.f6622t, false, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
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
                    oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
                } else {
                    oVar3 = oVar2;
                }
                recovered.q4.KBComposeRuntimeAndroidX.c(recovered.k0.RememberSaveable(androidx.compose.runtime.saveable.SaverScope(oVar3, 1.0f), 22), androidx.compose.ui.Alignment_Companion.f6622t, false, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
                z10 = z9;
                cVar5 = cVar4;
                oVar4 = oVar3;
            }
            u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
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
                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
            } else {
                oVar3 = oVar2;
            }
            recovered.q4.KBComposeRuntimeAndroidX.c(recovered.k0.RememberSaveable(androidx.compose.runtime.saveable.SaverScope(oVar3, 1.0f), 22), androidx.compose.ui.Alignment_Companion.f6622t, false, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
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
                oVar3 = recovered.n0.AndroidxComposeUiModifier.f6638s;
            } else {
                oVar3 = oVar2;
            }
            recovered.q4.KBComposeRuntimeAndroidX.c(recovered.k0.RememberSaveable(androidx.compose.runtime.saveable.SaverScope(oVar3, 1.0f), 22), androidx.compose.ui.Alignment_Companion.f6622t, false, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var, 1420341798, new C00032(bVar, f9, f10, cVar4, z9, cVar)), d0Var, 3120, 4);
            z10 = z9;
            cVar5 = cVar4;
            oVar4 = oVar3;
        }
        u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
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
    public static final void PrecisionSliderItem(String str, float f9, kotlin.ranges.ClosedRange bVar, float f10, String str2, boolean z, c cVar, c cVar2, m mVar, int i9, int i10) {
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
        recovered.n0.AndroidxComposeUiModifier lVar;
        v vVarA;
        androidx.compose.ui.unit.Density bVar2;
        androidx.compose.ui.unit.LayoutDirection iVar;
        h2 h2Var;
        k kVar;
        androidx.compose.runtime.internal.ComposableLambdaImpl bVarG;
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
        androidx.appcompat.app.AppCompatDialog(str, "label");
        androidx.appcompat.app.AppCompatDialog(bVar, "range");
        androidx.appcompat.app.AppCompatDialog(str2, "unit");
        androidx.appcompat.app.AppCompatDialog(cVar, "onValueChange");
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
                        s2 s2VarA = recovered.q.AnimateAsStateKt.a(f11, recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(150, null, 6), "SliderItemFade", d0Var2);
                        lVar = recovered.n0.AndroidxComposeUiModifier.f6638s;
                        o oVarH = recovered.s7.KBCoroutinesJobChannel.H(androidx.compose.ui.draw.a.a(androidx.compose.runtime.saveable.SaverScope(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA)), 0, 3);
                        androidx.compose.ui.Alignment_Vertical fVar = androidx.compose.ui.Alignment_Companion.f6627y;
                        recovered.u.ArrangementStart cVar7 = recovered.u.AndroidxComposeFoundationLayout.f8865a;
                        recovered.u.ArrangementSpacedAligned eVar2 = new recovered.u.ArrangementSpacedAligned(8);
                        d0Var2.U(693286680);
                        vVarA = recovererecovered.d.HandlerAppCompatDialogHandler0.AndroidxComposeRuntimeInternal(eVar2, fVar, d0Var2);
                        d0Var2.U(-1323940314);
                        bVar2 = (androidx.compose.ui.unit.Density) d0Var2.k(f1.f973e);
                        iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(f1.f979k);
                        h2Var = (h2) d0Var2.k(f1.f984p);
                        recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                        kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                        bVarG = androidx.compose.ui.layout.a.g(oVarH);
                        if (!(d0Var2.f2429a instanceof androidx.compose.runtime.Applier)) {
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
                        e0.G(d0Var2, vVarA, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                        e0.G(d0Var2, bVar2, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                        e0.G(d0Var2, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                        bVarG.invoke(y1.h(d0Var2, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var2), d0Var2, 0);
                        d0Var2.U(2058660585);
                        cVar5 = cVar4;
                        recovered.androidx.compose.material3.TextKtKBInlined.b(str, recovered.k0.SaveableStateRegistryEntryInner(lVar, 75), NezukoStateKt.getNezukoTextWhite(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
                        d0Var2.U(1618982084);
                        zE = d0Var2.e(eVar) | d0Var2.e(str) | d0Var2.e(cVar5);
                        objA = d0Var2.A();
                        if (zE || objA == recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s) {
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
                        recovered.androidx.compose.material3.TextKtKBInlined.b(str4, recovered.k0.SaveableStateRegistryEntryInner(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7034x, null, 0L, null, new androidx.compose.ui.text.style.TextAlign(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
                        d0Var = d0Var2;
                        recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                        z10 = z9;
                        cVar6 = cVar5;
                    } else {
                        d0Var2.P();
                        z10 = z8;
                        cVar6 = cVar3;
                        d0Var = d0Var2;
                    }
                    u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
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
                    s2 s2VarA2 = recovered.q.AnimateAsStateKt.a(f11, recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(150, null, 6), "SliderItemFade", d0Var2);
                    lVar = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    o oVarH2 = recovered.s7.KBCoroutinesJobChannel.H(androidx.compose.ui.draw.a.a(androidx.compose.runtime.saveable.SaverScope(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA2)), 0, 3);
                    androidx.compose.ui.Alignment_Vertical fVar2 = androidx.compose.ui.Alignment_Companion.f6627y;
                    recovered.u.ArrangementStart cVar8 = recovered.u.AndroidxComposeFoundationLayout.f8865a;
                    recovered.u.ArrangementSpacedAligned eVar3 = new recovered.u.ArrangementSpacedAligned(8);
                    d0Var2.U(693286680);
                    vVarA = recovererecovered.d.HandlerAppCompatDialogHandler0.AndroidxComposeRuntimeInternal(eVar3, fVar2, d0Var2);
                    d0Var2.U(-1323940314);
                    bVar2 = (androidx.compose.ui.unit.Density) d0Var2.k(f1.f973e);
                    iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(f1.f979k);
                    h2Var = (h2) d0Var2.k(f1.f984p);
                    recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                    kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                    bVarG = androidx.compose.ui.layout.a.g(oVarH2);
                    if (!(d0Var2.f2429a instanceof androidx.compose.runtime.Applier)) {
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
                    e0.G(d0Var2, vVarA, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                    e0.G(d0Var2, bVar2, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                    e0.G(d0Var2, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                    bVarG.invoke(y1.h(d0Var2, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var2), d0Var2, 0);
                    d0Var2.U(2058660585);
                    cVar5 = cVar4;
                    recovered.androidx.compose.material3.TextKtKBInlined.b(str, recovered.k0.SaveableStateRegistryEntryInner(lVar, 75), NezukoStateKt.getNezukoTextWhite(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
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
                    recovered.androidx.compose.material3.TextKtKBInlined.b(str4, recovered.k0.SaveableStateRegistryEntryInner(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7034x, null, 0L, null, new androidx.compose.ui.text.style.TextAlign(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
                    d0Var = d0Var2;
                    recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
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
                    s2 s2VarA3 = recovered.q.AnimateAsStateKt.a(f11, recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(150, null, 6), "SliderItemFade", d0Var2);
                    lVar = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    o oVarH3 = recovered.s7.KBCoroutinesJobChannel.H(androidx.compose.ui.draw.a.a(androidx.compose.runtime.saveable.SaverScope(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA3)), 0, 3);
                    androidx.compose.ui.Alignment_Vertical fVar3 = androidx.compose.ui.Alignment_Companion.f6627y;
                    recovered.u.ArrangementStart cVar9 = recovered.u.AndroidxComposeFoundationLayout.f8865a;
                    recovered.u.ArrangementSpacedAligned eVar4 = new recovered.u.ArrangementSpacedAligned(8);
                    d0Var2.U(693286680);
                    vVarA = recovererecovered.d.HandlerAppCompatDialogHandler0.AndroidxComposeRuntimeInternal(eVar4, fVar3, d0Var2);
                    d0Var2.U(-1323940314);
                    bVar2 = (androidx.compose.ui.unit.Density) d0Var2.k(f1.f973e);
                    iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(f1.f979k);
                    h2Var = (h2) d0Var2.k(f1.f984p);
                    recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                    kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                    bVarG = androidx.compose.ui.layout.a.g(oVarH3);
                    if (!(d0Var2.f2429a instanceof androidx.compose.runtime.Applier)) {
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
                    e0.G(d0Var2, vVarA, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                    e0.G(d0Var2, bVar2, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                    e0.G(d0Var2, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                    bVarG.invoke(y1.h(d0Var2, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var2), d0Var2, 0);
                    d0Var2.U(2058660585);
                    cVar5 = cVar4;
                    recovered.androidx.compose.material3.TextKtKBInlined.b(str, recovered.k0.SaveableStateRegistryEntryInner(lVar, 75), NezukoStateKt.getNezukoTextWhite(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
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
                    recovered.androidx.compose.material3.TextKtKBInlined.b(str4, recovered.k0.SaveableStateRegistryEntryInner(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7034x, null, 0L, null, new androidx.compose.ui.text.style.TextAlign(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
                    d0Var = d0Var2;
                    recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                    z10 = z9;
                    cVar6 = cVar5;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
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
                    s2 s2VarA4 = recovered.q.AnimateAsStateKt.a(f11, recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(150, null, 6), "SliderItemFade", d0Var2);
                    lVar = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    o oVarH4 = recovered.s7.KBCoroutinesJobChannel.H(androidx.compose.ui.draw.a.a(androidx.compose.runtime.saveable.SaverScope(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA4)), 0, 3);
                    androidx.compose.ui.Alignment_Vertical fVar4 = androidx.compose.ui.Alignment_Companion.f6627y;
                    recovered.u.ArrangementStart cVar10 = recovered.u.AndroidxComposeFoundationLayout.f8865a;
                    recovered.u.ArrangementSpacedAligned eVar5 = new recovered.u.ArrangementSpacedAligned(8);
                    d0Var2.U(693286680);
                    vVarA = recovererecovered.d.HandlerAppCompatDialogHandler0.AndroidxComposeRuntimeInternal(eVar5, fVar4, d0Var2);
                    d0Var2.U(-1323940314);
                    bVar2 = (androidx.compose.ui.unit.Density) d0Var2.k(f1.f973e);
                    iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(f1.f979k);
                    h2Var = (h2) d0Var2.k(f1.f984p);
                    recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                    kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                    bVarG = androidx.compose.ui.layout.a.g(oVarH4);
                    if (!(d0Var2.f2429a instanceof androidx.compose.runtime.Applier)) {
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
                    e0.G(d0Var2, vVarA, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                    e0.G(d0Var2, bVar2, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                    e0.G(d0Var2, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                    bVarG.invoke(y1.h(d0Var2, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var2), d0Var2, 0);
                    d0Var2.U(2058660585);
                    cVar5 = cVar4;
                    recovered.androidx.compose.material3.TextKtKBInlined.b(str, recovered.k0.SaveableStateRegistryEntryInner(lVar, 75), NezukoStateKt.getNezukoTextWhite(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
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
                    recovered.androidx.compose.material3.TextKtKBInlined.b(str4, recovered.k0.SaveableStateRegistryEntryInner(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7034x, null, 0L, null, new androidx.compose.ui.text.style.TextAlign(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
                    d0Var = d0Var2;
                    recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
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
                    s2 s2VarA5 = recovered.q.AnimateAsStateKt.a(f11, recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(150, null, 6), "SliderItemFade", d0Var2);
                    lVar = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    o oVarH5 = recovered.s7.KBCoroutinesJobChannel.H(androidx.compose.ui.draw.a.a(androidx.compose.runtime.saveable.SaverScope(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA5)), 0, 3);
                    androidx.compose.ui.Alignment_Vertical fVar5 = androidx.compose.ui.Alignment_Companion.f6627y;
                    recovered.u.ArrangementStart cVar11 = recovered.u.AndroidxComposeFoundationLayout.f8865a;
                    recovered.u.ArrangementSpacedAligned eVar6 = new recovered.u.ArrangementSpacedAligned(8);
                    d0Var2.U(693286680);
                    vVarA = recovererecovered.d.HandlerAppCompatDialogHandler0.AndroidxComposeRuntimeInternal(eVar6, fVar5, d0Var2);
                    d0Var2.U(-1323940314);
                    bVar2 = (androidx.compose.ui.unit.Density) d0Var2.k(f1.f973e);
                    iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(f1.f979k);
                    h2Var = (h2) d0Var2.k(f1.f984p);
                    recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                    kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                    bVarG = androidx.compose.ui.layout.a.g(oVarH5);
                    if (!(d0Var2.f2429a instanceof androidx.compose.runtime.Applier)) {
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
                    e0.G(d0Var2, vVarA, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                    e0.G(d0Var2, bVar2, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                    e0.G(d0Var2, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                    bVarG.invoke(y1.h(d0Var2, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var2), d0Var2, 0);
                    d0Var2.U(2058660585);
                    cVar5 = cVar4;
                    recovered.androidx.compose.material3.TextKtKBInlined.b(str, recovered.k0.SaveableStateRegistryEntryInner(lVar, 75), NezukoStateKt.getNezukoTextWhite(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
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
                    recovered.androidx.compose.material3.TextKtKBInlined.b(str4, recovered.k0.SaveableStateRegistryEntryInner(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7034x, null, 0L, null, new androidx.compose.ui.text.style.TextAlign(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
                    d0Var = d0Var2;
                    recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                    z10 = z9;
                    cVar6 = cVar5;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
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
                s2 s2VarA6 = recovered.q.AnimateAsStateKt.a(f11, recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(150, null, 6), "SliderItemFade", d0Var2);
                lVar = recovered.n0.AndroidxComposeUiModifier.f6638s;
                o oVarH6 = recovered.s7.KBCoroutinesJobChannel.H(androidx.compose.ui.draw.a.a(androidx.compose.runtime.saveable.SaverScope(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA6)), 0, 3);
                androidx.compose.ui.Alignment_Vertical fVar6 = androidx.compose.ui.Alignment_Companion.f6627y;
                recovered.u.ArrangementStart cVar12 = recovered.u.AndroidxComposeFoundationLayout.f8865a;
                recovered.u.ArrangementSpacedAligned eVar7 = new recovered.u.ArrangementSpacedAligned(8);
                d0Var2.U(693286680);
                vVarA = recovererecovered.d.HandlerAppCompatDialogHandler0.AndroidxComposeRuntimeInternal(eVar7, fVar6, d0Var2);
                d0Var2.U(-1323940314);
                bVar2 = (androidx.compose.ui.unit.Density) d0Var2.k(f1.f973e);
                iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(f1.f979k);
                h2Var = (h2) d0Var2.k(f1.f984p);
                recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                bVarG = androidx.compose.ui.layout.a.g(oVarH6);
                if (!(d0Var2.f2429a instanceof androidx.compose.runtime.Applier)) {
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
                e0.G(d0Var2, vVarA, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                e0.G(d0Var2, bVar2, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                e0.G(d0Var2, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                bVarG.invoke(y1.h(d0Var2, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var2), d0Var2, 0);
                d0Var2.U(2058660585);
                cVar5 = cVar4;
                recovered.androidx.compose.material3.TextKtKBInlined.b(str, recovered.k0.SaveableStateRegistryEntryInner(lVar, 75), NezukoStateKt.getNezukoTextWhite(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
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
                recovered.androidx.compose.material3.TextKtKBInlined.b(str4, recovered.k0.SaveableStateRegistryEntryInner(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7034x, null, 0L, null, new androidx.compose.ui.text.style.TextAlign(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
                d0Var = d0Var2;
                recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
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
                s2 s2VarA7 = recovered.q.AnimateAsStateKt.a(f11, recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(150, null, 6), "SliderItemFade", d0Var2);
                lVar = recovered.n0.AndroidxComposeUiModifier.f6638s;
                o oVarH7 = recovered.s7.KBCoroutinesJobChannel.H(androidx.compose.ui.draw.a.a(androidx.compose.runtime.saveable.SaverScope(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA7)), 0, 3);
                androidx.compose.ui.Alignment_Vertical fVar7 = androidx.compose.ui.Alignment_Companion.f6627y;
                recovered.u.ArrangementStart cVar13 = recovered.u.AndroidxComposeFoundationLayout.f8865a;
                recovered.u.ArrangementSpacedAligned eVar8 = new recovered.u.ArrangementSpacedAligned(8);
                d0Var2.U(693286680);
                vVarA = recovererecovered.d.HandlerAppCompatDialogHandler0.AndroidxComposeRuntimeInternal(eVar8, fVar7, d0Var2);
                d0Var2.U(-1323940314);
                bVar2 = (androidx.compose.ui.unit.Density) d0Var2.k(f1.f973e);
                iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(f1.f979k);
                h2Var = (h2) d0Var2.k(f1.f984p);
                recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                bVarG = androidx.compose.ui.layout.a.g(oVarH7);
                if (!(d0Var2.f2429a instanceof androidx.compose.runtime.Applier)) {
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
                e0.G(d0Var2, vVarA, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                e0.G(d0Var2, bVar2, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                e0.G(d0Var2, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                bVarG.invoke(y1.h(d0Var2, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var2), d0Var2, 0);
                d0Var2.U(2058660585);
                cVar5 = cVar4;
                recovered.androidx.compose.material3.TextKtKBInlined.b(str, recovered.k0.SaveableStateRegistryEntryInner(lVar, 75), NezukoStateKt.getNezukoTextWhite(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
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
                recovered.androidx.compose.material3.TextKtKBInlined.b(str4, recovered.k0.SaveableStateRegistryEntryInner(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7034x, null, 0L, null, new androidx.compose.ui.text.style.TextAlign(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
                d0Var = d0Var2;
                recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                z10 = z9;
                cVar6 = cVar5;
            }
            u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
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
                    s2 s2VarA8 = recovered.q.AnimateAsStateKt.a(f11, recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(150, null, 6), "SliderItemFade", d0Var2);
                    lVar = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    o oVarH8 = recovered.s7.KBCoroutinesJobChannel.H(androidx.compose.ui.draw.a.a(androidx.compose.runtime.saveable.SaverScope(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA8)), 0, 3);
                    androidx.compose.ui.Alignment_Vertical fVar8 = androidx.compose.ui.Alignment_Companion.f6627y;
                    recovered.u.ArrangementStart cVar14 = recovered.u.AndroidxComposeFoundationLayout.f8865a;
                    recovered.u.ArrangementSpacedAligned eVar9 = new recovered.u.ArrangementSpacedAligned(8);
                    d0Var2.U(693286680);
                    vVarA = recovererecovered.d.HandlerAppCompatDialogHandler0.AndroidxComposeRuntimeInternal(eVar9, fVar8, d0Var2);
                    d0Var2.U(-1323940314);
                    bVar2 = (androidx.compose.ui.unit.Density) d0Var2.k(f1.f973e);
                    iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(f1.f979k);
                    h2Var = (h2) d0Var2.k(f1.f984p);
                    recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                    kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                    bVarG = androidx.compose.ui.layout.a.g(oVarH8);
                    if (!(d0Var2.f2429a instanceof androidx.compose.runtime.Applier)) {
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
                    e0.G(d0Var2, vVarA, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                    e0.G(d0Var2, bVar2, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                    e0.G(d0Var2, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                    bVarG.invoke(y1.h(d0Var2, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var2), d0Var2, 0);
                    d0Var2.U(2058660585);
                    cVar5 = cVar4;
                    recovered.androidx.compose.material3.TextKtKBInlined.b(str, recovered.k0.SaveableStateRegistryEntryInner(lVar, 75), NezukoStateKt.getNezukoTextWhite(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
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
                    recovered.androidx.compose.material3.TextKtKBInlined.b(str4, recovered.k0.SaveableStateRegistryEntryInner(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7034x, null, 0L, null, new androidx.compose.ui.text.style.TextAlign(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
                    d0Var = d0Var2;
                    recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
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
                    s2 s2VarA9 = recovered.q.AnimateAsStateKt.a(f11, recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(150, null, 6), "SliderItemFade", d0Var2);
                    lVar = recovered.n0.AndroidxComposeUiModifier.f6638s;
                    o oVarH9 = recovered.s7.KBCoroutinesJobChannel.H(androidx.compose.ui.draw.a.a(androidx.compose.runtime.saveable.SaverScope(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA9)), 0, 3);
                    androidx.compose.ui.Alignment_Vertical fVar9 = androidx.compose.ui.Alignment_Companion.f6627y;
                    recovered.u.ArrangementStart cVar15 = recovered.u.AndroidxComposeFoundationLayout.f8865a;
                    recovered.u.ArrangementSpacedAligned eVar10 = new recovered.u.ArrangementSpacedAligned(8);
                    d0Var2.U(693286680);
                    vVarA = recovererecovered.d.HandlerAppCompatDialogHandler0.AndroidxComposeRuntimeInternal(eVar10, fVar9, d0Var2);
                    d0Var2.U(-1323940314);
                    bVar2 = (androidx.compose.ui.unit.Density) d0Var2.k(f1.f973e);
                    iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(f1.f979k);
                    h2Var = (h2) d0Var2.k(f1.f984p);
                    recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                    kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                    bVarG = androidx.compose.ui.layout.a.g(oVarH9);
                    if (!(d0Var2.f2429a instanceof androidx.compose.runtime.Applier)) {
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
                    e0.G(d0Var2, vVarA, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                    e0.G(d0Var2, bVar2, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                    e0.G(d0Var2, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                    bVarG.invoke(y1.h(d0Var2, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var2), d0Var2, 0);
                    d0Var2.U(2058660585);
                    cVar5 = cVar4;
                    recovered.androidx.compose.material3.TextKtKBInlined.b(str, recovered.k0.SaveableStateRegistryEntryInner(lVar, 75), NezukoStateKt.getNezukoTextWhite(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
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
                    recovered.androidx.compose.material3.TextKtKBInlined.b(str4, recovered.k0.SaveableStateRegistryEntryInner(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7034x, null, 0L, null, new androidx.compose.ui.text.style.TextAlign(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
                    d0Var = d0Var2;
                    recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                    z10 = z9;
                    cVar6 = cVar5;
                }
                u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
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
                s2 s2VarA10 = recovered.q.AnimateAsStateKt.a(f11, recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(150, null, 6), "SliderItemFade", d0Var2);
                lVar = recovered.n0.AndroidxComposeUiModifier.f6638s;
                o oVarH10 = recovered.s7.KBCoroutinesJobChannel.H(androidx.compose.ui.draw.a.a(androidx.compose.runtime.saveable.SaverScope(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA10)), 0, 3);
                androidx.compose.ui.Alignment_Vertical fVar10 = androidx.compose.ui.Alignment_Companion.f6627y;
                recovered.u.ArrangementStart cVar16 = recovered.u.AndroidxComposeFoundationLayout.f8865a;
                recovered.u.ArrangementSpacedAligned eVar11 = new recovered.u.ArrangementSpacedAligned(8);
                d0Var2.U(693286680);
                vVarA = recovererecovered.d.HandlerAppCompatDialogHandler0.AndroidxComposeRuntimeInternal(eVar11, fVar10, d0Var2);
                d0Var2.U(-1323940314);
                bVar2 = (androidx.compose.ui.unit.Density) d0Var2.k(f1.f973e);
                iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(f1.f979k);
                h2Var = (h2) d0Var2.k(f1.f984p);
                recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                bVarG = androidx.compose.ui.layout.a.g(oVarH10);
                if (!(d0Var2.f2429a instanceof androidx.compose.runtime.Applier)) {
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
                e0.G(d0Var2, vVarA, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                e0.G(d0Var2, bVar2, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                e0.G(d0Var2, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                bVarG.invoke(y1.h(d0Var2, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var2), d0Var2, 0);
                d0Var2.U(2058660585);
                cVar5 = cVar4;
                recovered.androidx.compose.material3.TextKtKBInlined.b(str, recovered.k0.SaveableStateRegistryEntryInner(lVar, 75), NezukoStateKt.getNezukoTextWhite(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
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
                recovered.androidx.compose.material3.TextKtKBInlined.b(str4, recovered.k0.SaveableStateRegistryEntryInner(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7034x, null, 0L, null, new androidx.compose.ui.text.style.TextAlign(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
                d0Var = d0Var2;
                recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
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
                s2 s2VarA11 = recovered.q.AnimateAsStateKt.a(f11, recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(150, null, 6), "SliderItemFade", d0Var2);
                lVar = recovered.n0.AndroidxComposeUiModifier.f6638s;
                o oVarH11 = recovered.s7.KBCoroutinesJobChannel.H(androidx.compose.ui.draw.a.a(androidx.compose.runtime.saveable.SaverScope(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA11)), 0, 3);
                androidx.compose.ui.Alignment_Vertical fVar11 = androidx.compose.ui.Alignment_Companion.f6627y;
                recovered.u.ArrangementStart cVar17 = recovered.u.AndroidxComposeFoundationLayout.f8865a;
                recovered.u.ArrangementSpacedAligned eVar12 = new recovered.u.ArrangementSpacedAligned(8);
                d0Var2.U(693286680);
                vVarA = recovererecovered.d.HandlerAppCompatDialogHandler0.AndroidxComposeRuntimeInternal(eVar12, fVar11, d0Var2);
                d0Var2.U(-1323940314);
                bVar2 = (androidx.compose.ui.unit.Density) d0Var2.k(f1.f973e);
                iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(f1.f979k);
                h2Var = (h2) d0Var2.k(f1.f984p);
                recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                bVarG = androidx.compose.ui.layout.a.g(oVarH11);
                if (!(d0Var2.f2429a instanceof androidx.compose.runtime.Applier)) {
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
                e0.G(d0Var2, vVarA, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                e0.G(d0Var2, bVar2, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                e0.G(d0Var2, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                bVarG.invoke(y1.h(d0Var2, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var2), d0Var2, 0);
                d0Var2.U(2058660585);
                cVar5 = cVar4;
                recovered.androidx.compose.material3.TextKtKBInlined.b(str, recovered.k0.SaveableStateRegistryEntryInner(lVar, 75), NezukoStateKt.getNezukoTextWhite(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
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
                recovered.androidx.compose.material3.TextKtKBInlined.b(str4, recovered.k0.SaveableStateRegistryEntryInner(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7034x, null, 0L, null, new androidx.compose.ui.text.style.TextAlign(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
                d0Var = d0Var2;
                recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                z10 = z9;
                cVar6 = cVar5;
            }
            u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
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
                s2 s2VarA12 = recovered.q.AnimateAsStateKt.a(f11, recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(150, null, 6), "SliderItemFade", d0Var2);
                lVar = recovered.n0.AndroidxComposeUiModifier.f6638s;
                o oVarH12 = recovered.s7.KBCoroutinesJobChannel.H(androidx.compose.ui.draw.a.a(androidx.compose.runtime.saveable.SaverScope(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA12)), 0, 3);
                androidx.compose.ui.Alignment_Vertical fVar12 = androidx.compose.ui.Alignment_Companion.f6627y;
                recovered.u.ArrangementStart cVar18 = recovered.u.AndroidxComposeFoundationLayout.f8865a;
                recovered.u.ArrangementSpacedAligned eVar13 = new recovered.u.ArrangementSpacedAligned(8);
                d0Var2.U(693286680);
                vVarA = recovererecovered.d.HandlerAppCompatDialogHandler0.AndroidxComposeRuntimeInternal(eVar13, fVar12, d0Var2);
                d0Var2.U(-1323940314);
                bVar2 = (androidx.compose.ui.unit.Density) d0Var2.k(f1.f973e);
                iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(f1.f979k);
                h2Var = (h2) d0Var2.k(f1.f984p);
                recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                bVarG = androidx.compose.ui.layout.a.g(oVarH12);
                if (!(d0Var2.f2429a instanceof androidx.compose.runtime.Applier)) {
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
                e0.G(d0Var2, vVarA, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                e0.G(d0Var2, bVar2, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                e0.G(d0Var2, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                bVarG.invoke(y1.h(d0Var2, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var2), d0Var2, 0);
                d0Var2.U(2058660585);
                cVar5 = cVar4;
                recovered.androidx.compose.material3.TextKtKBInlined.b(str, recovered.k0.SaveableStateRegistryEntryInner(lVar, 75), NezukoStateKt.getNezukoTextWhite(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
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
                recovered.androidx.compose.material3.TextKtKBInlined.b(str4, recovered.k0.SaveableStateRegistryEntryInner(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7034x, null, 0L, null, new androidx.compose.ui.text.style.TextAlign(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
                d0Var = d0Var2;
                recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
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
                s2 s2VarA13 = recovered.q.AnimateAsStateKt.a(f11, recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(150, null, 6), "SliderItemFade", d0Var2);
                lVar = recovered.n0.AndroidxComposeUiModifier.f6638s;
                o oVarH13 = recovered.s7.KBCoroutinesJobChannel.H(androidx.compose.ui.draw.a.a(androidx.compose.runtime.saveable.SaverScope(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA13)), 0, 3);
                androidx.compose.ui.Alignment_Vertical fVar13 = androidx.compose.ui.Alignment_Companion.f6627y;
                recovered.u.ArrangementStart cVar19 = recovered.u.AndroidxComposeFoundationLayout.f8865a;
                recovered.u.ArrangementSpacedAligned eVar14 = new recovered.u.ArrangementSpacedAligned(8);
                d0Var2.U(693286680);
                vVarA = recovererecovered.d.HandlerAppCompatDialogHandler0.AndroidxComposeRuntimeInternal(eVar14, fVar13, d0Var2);
                d0Var2.U(-1323940314);
                bVar2 = (androidx.compose.ui.unit.Density) d0Var2.k(f1.f973e);
                iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(f1.f979k);
                h2Var = (h2) d0Var2.k(f1.f984p);
                recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                bVarG = androidx.compose.ui.layout.a.g(oVarH13);
                if (!(d0Var2.f2429a instanceof androidx.compose.runtime.Applier)) {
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
                e0.G(d0Var2, vVarA, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                e0.G(d0Var2, bVar2, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                e0.G(d0Var2, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                bVarG.invoke(y1.h(d0Var2, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var2), d0Var2, 0);
                d0Var2.U(2058660585);
                cVar5 = cVar4;
                recovered.androidx.compose.material3.TextKtKBInlined.b(str, recovered.k0.SaveableStateRegistryEntryInner(lVar, 75), NezukoStateKt.getNezukoTextWhite(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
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
                recovered.androidx.compose.material3.TextKtKBInlined.b(str4, recovered.k0.SaveableStateRegistryEntryInner(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7034x, null, 0L, null, new androidx.compose.ui.text.style.TextAlign(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
                d0Var = d0Var2;
                recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
                z10 = z9;
                cVar6 = cVar5;
            }
            u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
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
            s2 s2VarA14 = recovered.q.AnimateAsStateKt.a(f11, recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(150, null, 6), "SliderItemFade", d0Var2);
            lVar = recovered.n0.AndroidxComposeUiModifier.f6638s;
            o oVarH14 = recovered.s7.KBCoroutinesJobChannel.H(androidx.compose.ui.draw.a.a(androidx.compose.runtime.saveable.SaverScope(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA14)), 0, 3);
            androidx.compose.ui.Alignment_Vertical fVar14 = androidx.compose.ui.Alignment_Companion.f6627y;
            recovered.u.ArrangementStart cVar110 = recovered.u.AndroidxComposeFoundationLayout.f8865a;
            recovered.u.ArrangementSpacedAligned eVar15 = new recovered.u.ArrangementSpacedAligned(8);
            d0Var2.U(693286680);
            vVarA = recovererecovered.d.HandlerAppCompatDialogHandler0.AndroidxComposeRuntimeInternal(eVar15, fVar14, d0Var2);
            d0Var2.U(-1323940314);
            bVar2 = (androidx.compose.ui.unit.Density) d0Var2.k(f1.f973e);
            iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(f1.f979k);
            h2Var = (h2) d0Var2.k(f1.f984p);
            recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
            kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
            bVarG = androidx.compose.ui.layout.a.g(oVarH14);
            if (!(d0Var2.f2429a instanceof androidx.compose.runtime.Applier)) {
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
            e0.G(d0Var2, vVarA, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
            e0.G(d0Var2, bVar2, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
            e0.G(d0Var2, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
            bVarG.invoke(y1.h(d0Var2, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var2), d0Var2, 0);
            d0Var2.U(2058660585);
            cVar5 = cVar4;
            recovered.androidx.compose.material3.TextKtKBInlined.b(str, recovered.k0.SaveableStateRegistryEntryInner(lVar, 75), NezukoStateKt.getNezukoTextWhite(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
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
            recovered.androidx.compose.material3.TextKtKBInlined.b(str4, recovered.k0.SaveableStateRegistryEntryInner(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7034x, null, 0L, null, new androidx.compose.ui.text.style.TextAlign(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
            d0Var = d0Var2;
            recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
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
            s2 s2VarA15 = recovered.q.AnimateAsStateKt.a(f11, recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.Z(150, null, 6), "SliderItemFade", d0Var2);
            lVar = recovered.n0.AndroidxComposeUiModifier.f6638s;
            o oVarH15 = recovered.s7.KBCoroutinesJobChannel.H(androidx.compose.ui.draw.a.a(androidx.compose.runtime.saveable.SaverScope(lVar, 1.0f), PrecisionSliderItem$lambda$16(s2VarA15)), 0, 3);
            androidx.compose.ui.Alignment_Vertical fVar15 = androidx.compose.ui.Alignment_Companion.f6627y;
            recovered.u.ArrangementStart cVar111 = recovered.u.AndroidxComposeFoundationLayout.f8865a;
            recovered.u.ArrangementSpacedAligned eVar16 = new recovered.u.ArrangementSpacedAligned(8);
            d0Var2.U(693286680);
            vVarA = recovererecovered.d.HandlerAppCompatDialogHandler0.AndroidxComposeRuntimeInternal(eVar16, fVar15, d0Var2);
            d0Var2.U(-1323940314);
            bVar2 = (androidx.compose.ui.unit.Density) d0Var2.k(f1.f973e);
            iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(f1.f979k);
            h2Var = (h2) d0Var2.k(f1.f984p);
            recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
            kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
            bVarG = androidx.compose.ui.layout.a.g(oVarH15);
            if (!(d0Var2.f2429a instanceof androidx.compose.runtime.Applier)) {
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
            e0.G(d0Var2, vVarA, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
            e0.G(d0Var2, bVar2, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
            e0.G(d0Var2, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
            bVarG.invoke(y1.h(d0Var2, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var2), d0Var2, 0);
            d0Var2.U(2058660585);
            cVar5 = cVar4;
            recovered.androidx.compose.material3.TextKtKBInlined.b(str, recovered.k0.SaveableStateRegistryEntryInner(lVar, 75), NezukoStateKt.getNezukoTextWhite(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i15 & 14) | 200112, 0, 131024);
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
            recovered.androidx.compose.material3.TextKtKBInlined.b(str4, recovered.k0.SaveableStateRegistryEntryInner(lVar, 52), NezukoStateKt.getNezukoPinkPrimary(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7034x, null, 0L, null, new androidx.compose.ui.text.style.TextAlign(6), 0L, 0, false, 0, 0, null, null, d0Var2, 200112, 0, 130512);
            d0Var = d0Var2;
            recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
            z10 = z9;
            cVar6 = cVar5;
        }
        u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new C00063(str, f9, bVar, f10, str2, z10, cVar, cVar6, i9, i10);
    }

    private static final float PrecisionSliderItem$lambda$16(s2 s2Var) {
        return ((Number) s2Var.getValue()).floatValue();
    }

    public static final void PresetChip(String str, kotlin.jvm.functions.Function0 aVar, m mVar, int i9) {
        int i10;
        d0 d0Var;
        androidx.appcompat.app.AppCompatDialog(str, "label");
        androidx.appcompat.app.AppCompatDialog(aVar, "onClick");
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
            o oVarQ = recovered.s7.KBCoroutinesJobChannel.q(h.l(androidx.compose.ui.draw.a.b(recovered.n0.AndroidxComposeUiModifier.f6638s, recovered.w.RoundedCornerShapeFactory.a(f9)), NezukoStateKt.getNezukoCardBg(), z.f8414a), 1, NezukoStateKt.getNezukoBorder(), recovered.w.RoundedCornerShapeFactory.a(f9));
            d0Var2.U(1157296644);
            boolean zE = d0Var2.e(aVar);
            Object objA = d0Var2.A();
            if (zE || objA == recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s) {
                objA = new NezukoComponentsKt$PresetChip$1$1(aVar);
                d0Var2.e0(objA);
            }
            d0Var2.q(false);
            o oVarH = recovered.s7.KBCoroutinesJobChannel.H(recovered.s7.KBCoroutinesJobChannel.w(oVarQ, (kotlin.jvm.functions.Function0) objA), 8, 4);
            g gVar = androidx.compose.ui.Alignment_Companion.f6623u;
            d0Var2.U(733328855);
            v vVarB = recovered.u.BoxKt.b(gVar, false, d0Var2);
            d0Var2.U(-1323940314);
            androidx.compose.ui.unit.Density bVar = (androidx.compose.ui.unit.Density) d0Var2.k(f1.f973e);
            androidx.compose.ui.unit.LayoutDirection iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(f1.f979k);
            h2 h2Var = (h2) d0Var2.k(f1.f984p);
            recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
            k kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
            androidx.compose.runtime.internal.ComposableLambdaImpl bVarG = androidx.compose.ui.layout.a.g(oVarH);
            if (!(d0Var2.f2429a instanceof androidx.compose.runtime.Applier)) {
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
            e0.G(d0Var2, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
            e0.G(d0Var2, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
            e0.G(d0Var2, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
            bVarG.invoke(y1.h(d0Var2, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var2), d0Var2, 0);
            d0Var2.U(2058660585);
            recovered.androidx.compose.material3.TextKtKBInlined.b(str, null, NezukoStateKt.getNezukoPinkPrimary(), recovered.s4.ComposeUnitParcelFirebase.L(10), null, androidx.compose.ui.text.font.FontWeight.f7032v, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i10 & 14) | 200064, 0, 131026);
            d0Var = d0Var2;
            recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
        }
        u1 u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new C00073(str, aVar, i9);
    }

    public static final void SectionCard(String str, androidx.compose.ui.graphics.vector.ImageVector eVar, f fVar, m mVar, int i9) {
        int i10;
        androidx.appcompat.app.AppCompatDialog(str, "title");
        androidx.appcompat.app.AppCompatDialog(eVar, "icon");
        androidx.appcompat.app.AppCompatDialog(fVar, "content");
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
            h.a(androidx.compose.runtime.saveable.SaverScope(recovered.n0.AndroidxComposeUiModifier.f6638s, 1.0f), recovered.w.RoundedCornerShapeFactory.a(6), recovered.androidx.compose.material3.MaterialThemeKt.b(NezukoStateKt.getNezukoCardBg(), d0Var, 6, 14), null, new androidx.compose.foundation.BorderStroke(1, new g0(NezukoStateKt.getNezukoBorder())), recovered.q4.KBComposeRuntimeAndroidX.C(d0Var, -1072056641, new C00081(fVar, i10, eVar, str)), d0Var, 221190, 8);
        }
        u1 u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new C00092(str, eVar, fVar, i9);
    }

    public static final void ToggleItem(String str, String str2, boolean z, c cVar, m mVar, int i9) {
        int i10;
        d0 d0Var;
        androidx.appcompat.app.AppCompatDialog(str, "label");
        androidx.appcompat.app.AppCompatDialog(str2, "subtitle");
        androidx.appcompat.app.AppCompatDialog(cVar, "onCheckedChange");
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
            o oVarH = recovered.s7.KBCoroutinesJobChannel.H(androidx.compose.runtime.saveable.SaverScope(recovered.n0.AndroidxComposeUiModifier.f6638s, 1.0f), 0, 3);
            u.b bVar = recovered.u.AndroidxComposeFoundationLayout.f8867c;
            androidx.compose.ui.Alignment_Vertical fVar = androidx.compose.ui.Alignment_Companion.f6627y;
            d0Var2.U(693286680);
            v vVarA = recovererecovered.d.HandlerAppCompatDialogHandler0.AndroidxComposeRuntimeInternal(bVar, fVar, d0Var2);
            d0Var2.U(-1323940314);
            t2 t2Var = f1.f973e;
            androidx.compose.ui.unit.Density bVar2 = (androidx.compose.ui.unit.Density) d0Var2.k(t2Var);
            t2 t2Var2 = f1.f979k;
            androidx.compose.ui.unit.LayoutDirection iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(t2Var2);
            t2 t2Var3 = f1.f984p;
            h2 h2Var = (h2) d0Var2.k(t2Var3);
            recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
            k kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
            androidx.compose.runtime.internal.ComposableLambdaImpl bVarG = androidx.compose.ui.layout.a.g(oVarH);
            boolean z8 = d0Var2.f2429a instanceof androidx.compose.runtime.Applier;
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
            j jVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4538e;
            e0.G(d0Var2, vVarA, jVar);
            j jVar2 = recovered.g1.CompanionLayoutNodeFactorySetter.f4537d;
            e0.G(d0Var2, bVar2, jVar2);
            j jVar3 = recovered.g1.CompanionLayoutNodeFactorySetter.f4539f;
            e0.G(d0Var2, iVar, jVar3);
            j jVar4 = recovered.g1.CompanionLayoutNodeFactorySetter.f4540g;
            bVarG.invoke(y1.h(d0Var2, h2Var, jVar4, d0Var2), d0Var2, 0);
            d0Var2.U(2058660585);
            o oVarQ = y1.q();
            d0Var2.U(-483455358);
            v vVarA2 = recovered.u.ColumnKt.a(recovered.u.AndroidxComposeFoundationLayout.f8866b, d0Var2);
            d0Var2.U(-1323940314);
            androidx.compose.ui.unit.Density bVar3 = (androidx.compose.ui.unit.Density) d0Var2.k(t2Var);
            androidx.compose.ui.unit.LayoutDirection iVar2 = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(t2Var2);
            h2 h2Var2 = (h2) d0Var2.k(t2Var3);
            androidx.compose.runtime.internal.ComposableLambdaImpl bVarG2 = androidx.compose.ui.layout.a.g(oVarQ);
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
            recovered.androidx.compose.material3.TextKtKBInlined.b(str, null, NezukoStateKt.getNezukoTextWhite(), recovered.s4.ComposeUnitParcelFirebase.L(11), null, androidx.compose.ui.text.font.FontWeight.f7033w, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, (i11 & 14) | 200064, 0, 131026);
            recovered.androidx.compose.material3.TextKtKBInlined.b(str2, null, NezukoStateKt.getNezukoTextMuted(), recovered.s4.ComposeUnitParcelFirebase.L(9), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, d0Var2, ((i11 >> 3) & 14) | 3456, 0, 131058);
            d0Var = d0Var2;
            recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
            int i12 = i11 >> 6;
            CompactSwitch(z, cVar, d0Var, (i12 & 112) | (i12 & 14));
            recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var, false, true, false, false);
        }
        u1 u1VarS = d0Vaandroidx.compose.foundation.BorderStroke();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new C00102(str, str2, z, cVar, i9);
    }
}
