package nl.kruidvat.customer.app.ui.gandalf.composable;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: VisibleEffect.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u001a;\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b²\u0006\u000e\u0010\n\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, d2 = {"", "isVisible", "Lkotlin/Function2;", "Lf70/o0;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "onVisible", "b", "(ZLz30/p;Lz3/q;I)V", "isTracked", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e7 {

    /* JADX INFO: compiled from: VisibleEffect.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.composable.VisibleEffectKt$VisibleEffect$1$1", f = "VisibleEffect.kt", l = {21}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f53399a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f53400b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f53401c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.p<f70.o0, Continuation<? super l30.j0>, Object> f53402d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f53403e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(boolean z11, z30.p<? super f70.o0, ? super Continuation<? super l30.j0>, ? extends Object> pVar, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f53401c = z11;
            this.f53402d = pVar;
            this.f53403e = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f53401c, this.f53402d, this.f53403e, continuation);
            aVar.f53400b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            f70.o0 o0Var = (f70.o0) this.f53400b;
            Object objF = q30.b.f();
            int i11 = this.f53399a;
            if (i11 == 0) {
                l30.v.b(obj);
                if (!this.f53401c) {
                    e7.d(this.f53403e, false);
                } else if (!e7.c(this.f53403e)) {
                    e7.d(this.f53403e, true);
                    z30.p<f70.o0, Continuation<? super l30.j0>, Object> pVar = this.f53402d;
                    this.f53400b = kotlin.coroutines.jvm.internal.l.a(o0Var);
                    this.f53399a = 1;
                    if (pVar.invoke(o0Var, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    public static final void b(final boolean z11, final z30.p<? super f70.o0, ? super Continuation<? super l30.j0>, ? extends Object> onVisible, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        kotlin.jvm.internal.s.i(onVisible, "onVisible");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-690585128);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.b(z11) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(onVisible) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-690585128, i12, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.VisibleEffect (VisibleEffect.kt:14)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            Boolean boolValueOf = Boolean.valueOf(z11);
            int i13 = i12 & 14;
            boolean zG = interfaceC3901qJ.G(onVisible) | (i13 == 4);
            Object objE2 = interfaceC3901qJ.E();
            if (zG || objE2 == companion.a()) {
                objE2 = new a(z11, onVisible, interfaceC3848i2, null);
                interfaceC3901qJ.w(objE2);
            }
            C3833g1.f(boolValueOf, (z30.p) objE2, interfaceC3901qJ, i13);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.d7
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return e7.e(z11, onVisible, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(boolean z11, z30.p pVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        b(z11, pVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }
}
