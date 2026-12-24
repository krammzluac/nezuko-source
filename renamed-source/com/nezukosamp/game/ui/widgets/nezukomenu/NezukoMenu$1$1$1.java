// [reconstructed] Decompiled from Nezuko SA-MP 1.0.3 APK (jadx, strings decrypted).
// [reconstructed] Class name was not obfuscated; original comments are NOT stored in the APK.
package com.nezukosamp.game.ui.widgets.nezukomenu;

import recovered.androidx.compose.ui.platform.AndroidCompositionLocalsKtHolder;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotMutableStateImpl;
import androidx.compose.runtime.State;
import androidx.compose.ui.layout.MeasurePolicy;
import recovered.g1.FactoryLayoutNodeMerged;
import kotlin.jvm.functions.Function2;
import recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial;
import recovererecovered.d.HandlerAppCompatDialogHandler7.ComposeAnimationBackgroundCollections;
import kotlin.jvm.internal.Lambda;
import androidx.compose.ui.Modifier;
import androidx.compose.animation.core.MutableTransitionState;
import recovered.q.AnimateAsStateKt;
import recovered.r.DpTextUnitLayoutNodeEmit;
import recovered.s0.AndroidxComposeUiGraphics;
import recovered.s0.GraphicsShapeHolderCanvas;
import kotlinx.coroutines.CoroutineScope;
import recovered.u.SizeModifierKtModifierSizeWidth;
import recovered.w4.FirebaseAnalyticsAndroidXDrawable;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final class NezukoMenu$1$1$1 extends i implements e {
    final /* synthetic */ NezukoMenu this$0;

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu$1$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends i implements e {
        final /* synthetic */ NezukoMenu this$0;

        /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu$1$1$1$1$1", f = "NezukoMenu.kt", l = {}, m = "invokeSuspend")
        public static final class C00001 extends kotlin.coroutines.jvm.internal.SuspendLambda implements e {
            final /* synthetic */ e0 $transitionState;
            int label;
            final /* synthetic */ NezukoMenu this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00001(e0 e0Var, NezukoMenu nezukoMenu, kotlin.coroutines.Continuation eVar) {
                super(2, eVar);
                this.$transitionState = e0Var;
                this.this$0 = nezukoMenu;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation create(Object obj, kotlin.coroutines.Continuation eVar) {
                return new C00001(this.$transitionState, this.this$0, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6.w(obj);
                e0 e0Var = this.$transitionState;
                e0Var.f7163b.a(((n2) this.this$0.isVisibleState).getValue());
                return l.f10897a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(y yVar, kotlin.coroutines.Continuation eVar) {
                return ((C00001) create(yVar, eVar)).invokeSuspend(l.f10897a);
            }
        }

        /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu$1$1$1$1$3, reason: invalid class name */
        public static final class AnonymousClass3 extends i implements kotlin.jvm.functions.Function0 {
            final /* synthetic */ NezukoMenu this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(NezukoMenu nezukoMenu) {
                super(0);
                this.this$0 = nezukoMenu;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m47invoke();
                return l.f10897a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m47invoke() {
                this.this$0.hide();
                NezukoMenuListener nezukoMenuListener = this.this$0.listener;
                if (nezukoMenuListener != null) {
                    nezukoMenuListener.onMenuClosed();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(NezukoMenu nezukoMenu) {
            super(2);
            this.this$0 = nezukoMenu;
        }

        private static final float invoke$lambda$2(s2 s2Var) {
            return ((Number) s2Var.getValue()).floatValue();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((m) obj, ((Number) obj2).intValue());
            return l.f10897a;
        }

        public final void invoke(m mVar, int i9) {
            if ((i9 & 11) == 2) {
                d0 d0Var = (d0) mVar;
                if (d0Var.x()) {
                    d0Var.P();
                    return;
                }
            }
            NezukoMenu nezukoMenu = this.this$0;
            d0 d0Var2 = (d0) mVar;
            d0Var2.U(-492369756);
            Object objA = d0Var2.A();
            recovered.s5.CaseComposerEmptySentinel eVar = recovered.c0.AndroidxComposeRuntimeComposerKt.f2533s;
            Object obj = objA;
            if (objA == eVar) {
                e0 e0Var = new e0(((n2) nezukoMenu.isVisibleState).getValue());
                e0Var.f7163b.a(((n2) nezukoMenu.isVisibleState).getValue());
                d0Var2.e0(e0Var);
                obj = e0Var;
            }
            d0Var2.q(false);
            e0 e0Var2 = (e0) obj;
            recovered.c0.AndroidxComposeRuntimeCompositionLocalKt.c(((n2) this.this$0.isVisibleState).getValue(), new C00001(e0Var2, this.this$0, null), d0Var2);
            boolean zBooleanValue = ((Boolean) e0Var2.f7162a.getValue()).booleanValue();
            m1 m1Var = e0Var2.f7163b;
            if (zBooleanValue || ((Boolean) m1Var.getValue()).booleanValue()) {
                o oVarL = h.l(recovered.k0.DisposableUnregisterSaveableEntry(), r.b(r.f8397b, invoke$lambda$2(g.a(((Boolean) m1Var.getValue()).booleanValue() ? 0.5f : 0.0f, d.Z(250, null, 6), "BgAlpha", d0Var2))), z.f8414a);
                d0Var2.U(-492369756);
                Object objA2 = d0Var2.A();
                if (objA2 == eVar) {
                    objA2 = new kotlinx.coroutines.sync.MutexImpl();
                    d0Var2.e0(objA2);
                }
                d0Var2.q(false);
                o oVarV = recovered.s7.KBCoroutinesJobChannel.v(oVarL, (kotlinx.coroutines.sync.MutexImpl) objA2, null, false, null, new AnonymousClass3(this.this$0), 28);
                androidx.compose.ui.BiasAlignment gVar = androidx.compose.ui.Alignment_Companion.f6623u;
                NezukoMenu nezukoMenu2 = this.this$0;
                d0Var2.U(733328855);
                v vVarB = recovered.u.BoxKt.b(gVar, false, d0Var2);
                d0Var2.U(-1323940314);
                androidx.compose.ui.unit.Density bVar = (androidx.compose.ui.unit.Density) d0Var2.k(f1.f973e);
                androidx.compose.ui.unit.LayoutDirection iVar = (androidx.compose.ui.unit.LayoutDirection) d0Var2.k(f1.f979k);
                h2 h2Var = (h2) d0Var2.k(f1.f984p);
                recovered.g1.NodeComposeUILayoutNode.f4551k.getClass();
                k kVar = recovered.g1.CompanionLayoutNodeFactorySetter.f4535b;
                androidx.compose.runtime.internal.ComposableLambdaImpl bVarG = androidx.compose.ui.layout.a.g(oVarV);
                if (!(d0Var2.f2429a instanceof androidx.compose.runtime.Applier)) {
                    recovered.c0.AndroidxComposeRuntimeCompositionLocalKt.w();
                    throw null;
                }
                d0Var2.W();
                if (d0Var2.L) {
                    d0Var2.l(kVar);
                } else {
                    d0Var2.g0();
                }
                d0Var2.f2452x = false;
                recovered.c0.AndroidxComposeRuntimeCompositionLocalKt.G(d0Var2, vVarB, recovered.g1.CompanionLayoutNodeFactorySetter.f4538e);
                recovered.c0.AndroidxComposeRuntimeCompositionLocalKt.G(d0Var2, bVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4537d);
                recovered.c0.AndroidxComposeRuntimeCompositionLocalKt.G(d0Var2, iVar, recovered.g1.CompanionLayoutNodeFactorySetter.f4539f);
                y1.l(0, bVarG, y1.h(d0Var2, h2Var, recovered.g1.CompanionLayoutNodeFactorySetter.f4540g, d0Var2), d0Var2, 2058660585);
                recovered.q4.KBComposeRuntimeAndroidX.b(e0Var2, null, recovereandroidx.appcompat.app.AppCompatActivity.EnterExitTransitionFactory.a(d.Z(250, null, 6), 2), recovereandroidx.appcompat.app.AppCompatActivity.EnterExitTransitionFactory.b(d.Z(200, null, 6), 2), null, recovered.q4.KBComposeRuntimeAndroidX.C(d0Var2, -114961462, new NezukoMenu$1$1$1$1$4$1(nezukoMenu2)), d0Var2, 200064, 18);
                recovered.a2.StringBuilderConstraintLayoutCompose.t(d0Var2, false, true, false, false);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NezukoMenu$1$1$1(NezukoMenu nezukoMenu) {
        super(2);
        this.this$0 = nezukoMenu;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((m) obj, ((Number) obj2).intValue());
        return l.f10897a;
    }

    public final void invoke(m mVar, int i9) {
        if ((i9 & 11) == 2) {
            d0 d0Var = (d0) mVar;
            if (d0Var.x()) {
                d0Var.P();
                return;
            }
        }
        NezukoStateKt.NezukoTheme(recovered.q4.KBComposeRuntimeAndroidX.C(mVar, -1262209903, new AnonymousClass1(this.this$0)), mVar, 6);
    }
}
