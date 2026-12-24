package com.nezukosamp.game.ui.widgets.nezukomenu;

import c0.m;
import c0.n2;
import i7.c;
import i7.f;
import j7.i;
import p.k;
import v4.d;
import y6.l;

/* JADX INFO: loaded from: classes.dex */
public final class NezukoMenu$1$1$1$1$4$1 extends i implements f {
    final /* synthetic */ NezukoMenu this$0;

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu$1$1$1$1$4$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends i implements c {
        final /* synthetic */ NezukoMenu this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(NezukoMenu nezukoMenu) {
            super(1);
            this.this$0 = nezukoMenu;
        }

        @Override // i7.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((NezukoSettingsState) obj);
            return l.f10897a;
        }

        public final void invoke(NezukoSettingsState nezukoSettingsState) {
            d.m(nezukoSettingsState, "updatedState");
            ((n2) this.this$0.getCurrentState()).a(nezukoSettingsState);
            NezukoMenuListener nezukoMenuListener = this.this$0.listener;
            if (nezukoMenuListener != null) {
                nezukoMenuListener.onSettingsSaved(nezukoSettingsState);
            }
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu$1$1$1$1$4$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends i implements i7.a {
        final /* synthetic */ NezukoMenu this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(NezukoMenu nezukoMenu) {
            super(0);
            this.this$0 = nezukoMenu;
        }

        @Override // i7.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m48invoke();
            return l.f10897a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m48invoke() {
            this.this$0.hide();
            NezukoMenuListener nezukoMenuListener = this.this$0.listener;
            if (nezukoMenuListener != null) {
                nezukoMenuListener.onMenuClosed();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NezukoMenu$1$1$1$1$4$1(NezukoMenu nezukoMenu) {
        super(3);
        this.this$0 = nezukoMenu;
    }

    @Override // i7.f
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((k) obj, (m) obj2, ((Number) obj3).intValue());
        return l.f10897a;
    }

    public final void invoke(k kVar, m mVar, int i9) {
        d.m(kVar, "$this$AnimatedVisibility");
        NezukoMenuKt.NezukoMenuContent((NezukoSettingsState) ((n2) this.this$0.getCurrentState()).getValue(), new AnonymousClass1(this.this$0), new AnonymousClass2(this.this$0), mVar, 0);
    }
}
