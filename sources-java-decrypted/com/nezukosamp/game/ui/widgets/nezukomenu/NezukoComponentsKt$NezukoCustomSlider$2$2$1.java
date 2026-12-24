package com.nezukosamp.game.ui.widgets.nezukomenu;

import b1.q;
import b1.w;
import e7.e;
import e7.i;
import i7.c;
import s.u;
import s7.z;
import v4.d;
import w4.c6;
import y6.l;

/* JADX INFO: loaded from: classes.dex */
@e(c = "com.nezukosamp.game.ui.widgets.nezukomenu.NezukoComponentsKt$NezukoCustomSlider$2$2$1", f = "NezukoComponents.kt", l = {364}, m = "invokeSuspend")
public final class NezukoComponentsKt$NezukoCustomSlider$2$2$1 extends i implements i7.e {
    final /* synthetic */ boolean $isDecimal;
    final /* synthetic */ c $onDragStateChange;
    final /* synthetic */ c $onValueChange;
    final /* synthetic */ o7.b $range;
    final /* synthetic */ float $rangeLength;
    final /* synthetic */ float $step;
    final /* synthetic */ float $widthPx;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoComponentsKt$NezukoCustomSlider$2$2$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends j7.i implements c {
        final /* synthetic */ c $onDragStateChange;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(c cVar) {
            super(1);
            this.$onDragStateChange = cVar;
        }

        @Override // i7.c
        public /* synthetic */ Object invoke(Object obj) {
            m43invokek4lQ0M(((r0.c) obj).f7787a);
            return l.f10897a;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m43invokek4lQ0M(long j5) {
            this.$onDragStateChange.invoke(Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoComponentsKt$NezukoCustomSlider$2$2$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends j7.i implements i7.a {
        final /* synthetic */ c $onDragStateChange;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(c cVar) {
            super(0);
            this.$onDragStateChange = cVar;
        }

        @Override // i7.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m44invoke();
            return l.f10897a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m44invoke() {
            this.$onDragStateChange.invoke(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoComponentsKt$NezukoCustomSlider$2$2$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends j7.i implements i7.a {
        final /* synthetic */ c $onDragStateChange;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(c cVar) {
            super(0);
            this.$onDragStateChange = cVar;
        }

        @Override // i7.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m45invoke();
            return l.f10897a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m45invoke() {
            this.$onDragStateChange.invoke(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: com.nezukosamp.game.ui.widgets.nezukomenu.NezukoComponentsKt$NezukoCustomSlider$2$2$1$4, reason: invalid class name */
    public static final class AnonymousClass4 extends j7.i implements i7.e {
        final /* synthetic */ boolean $isDecimal;
        final /* synthetic */ c $onValueChange;
        final /* synthetic */ o7.b $range;
        final /* synthetic */ float $rangeLength;
        final /* synthetic */ float $step;
        final /* synthetic */ float $widthPx;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(float f9, o7.b bVar, float f10, boolean z, float f11, c cVar) {
            super(2);
            this.$widthPx = f9;
            this.$range = bVar;
            this.$rangeLength = f10;
            this.$isDecimal = z;
            this.$step = f11;
            this.$onValueChange = cVar;
        }

        @Override // i7.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((q) obj, ((Number) obj2).floatValue());
            return l.f10897a;
        }

        public final void invoke(q qVar, float f9) {
            d.m(qVar, "change");
            qVar.a();
            float fT = (d.t(r0.c.c(qVar.f2216c) / this.$widthPx, 0.0f, 1.0f) * this.$rangeLength) + Float.valueOf(((o7.a) this.$range).f6867a).floatValue();
            this.$onValueChange.invoke(Float.valueOf(d.t(this.$isDecimal ? ((float) Math.rint(fT / this.$step)) * this.$step : (float) Math.rint(fT), Float.valueOf(((o7.a) this.$range).f6867a).floatValue(), Float.valueOf(((o7.a) this.$range).f6868b).floatValue())));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NezukoComponentsKt$NezukoCustomSlider$2$2$1(c cVar, float f9, o7.b bVar, float f10, boolean z, float f11, c cVar2, c7.e eVar) {
        super(2, eVar);
        this.$onDragStateChange = cVar;
        this.$widthPx = f9;
        this.$range = bVar;
        this.$rangeLength = f10;
        this.$isDecimal = z;
        this.$step = f11;
        this.$onValueChange = cVar2;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        NezukoComponentsKt$NezukoCustomSlider$2$2$1 nezukoComponentsKt$NezukoCustomSlider$2$2$1 = new NezukoComponentsKt$NezukoCustomSlider$2$2$1(this.$onDragStateChange, this.$widthPx, this.$range, this.$rangeLength, this.$isDecimal, this.$step, this.$onValueChange, eVar);
        nezukoComponentsKt$NezukoCustomSlider$2$2$1.L$0 = obj;
        return nezukoComponentsKt$NezukoCustomSlider$2$2$1;
    }

    @Override // i7.e
    public final Object invoke(w wVar, c7.e eVar) {
        return ((NezukoComponentsKt$NezukoCustomSlider$2$2$1) create(wVar, eVar)).invokeSuspend(l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.label;
        l lVar = l.f10897a;
        if (i9 == 0) {
            c6.w(obj);
            w wVar = (w) this.L$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$onDragStateChange);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$onDragStateChange);
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$onDragStateChange);
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$widthPx, this.$range, this.$rangeLength, this.$isDecimal, this.$step, this.$onValueChange);
            this.label = 1;
            s.q qVar = s.w.f8289a;
            Object objN = z.n(wVar, new u(null, anonymousClass2, anonymousClass3, anonymousClass1, anonymousClass4), this);
            if (objN != aVar) {
                objN = lVar;
            }
            if (objN == aVar) {
                return aVar;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6.w(obj);
        }
        return lVar;
    }
}
