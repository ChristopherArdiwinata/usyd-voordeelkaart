package d00;

import com.adyen.threeds2.R;
import f70.o0;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import z30.p;

/* JADX INFO: compiled from: GandalfKVImageCarouselComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a;\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\u000e²\u0006\u000e\u0010\n\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\f\u001a\u0004\u0018\u00010\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0001\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\r\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, d2 = {"", "isVisible", "Lkotlin/Function2;", "Lf70/o0;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "onVisible", "b", "(ZLz30/p;Lz3/q;I)V", "isRestarting", "", "minAspectRatio", "isTracked", "kv_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: compiled from: GandalfKVImageCarouselComponent.kt */
    @f(c = "com.ovolab.aswgandalf.ui.kv.components.imageCarousel.GandalfKVImageCarouselComponentKt$VisibleEffect$1$1", f = "GandalfKVImageCarouselComponent.kt", l = {217}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f22989a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f22990b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f22991c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p<o0, Continuation<? super j0>, Object> f22992d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f22993e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(boolean z11, p<? super o0, ? super Continuation<? super j0>, ? extends Object> pVar, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f22991c = z11;
            this.f22992d = pVar;
            this.f22993e = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f22991c, this.f22992d, this.f22993e, continuation);
            aVar.f22990b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            o0 o0Var = (o0) this.f22990b;
            Object objF = q30.b.f();
            int i11 = this.f22989a;
            if (i11 == 0) {
                v.b(obj);
                if (!this.f22991c) {
                    b.d(this.f22993e, false);
                } else if (!b.c(this.f22993e)) {
                    b.d(this.f22993e, true);
                    p<o0, Continuation<? super j0>, Object> pVar = this.f22992d;
                    this.f22990b = l.a(o0Var);
                    this.f22989a = 1;
                    if (pVar.invoke(o0Var, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    public static final void b(final boolean z11, final p<? super o0, ? super Continuation<? super j0>, ? extends Object> onVisible, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        s.i(onVisible, "onVisible");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(2065314352);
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
                C3804c0.q(2065314352, i12, -1, "com.ovolab.aswgandalf.ui.kv.components.imageCarousel.VisibleEffect (GandalfKVImageCarouselComponent.kt:210)");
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
            C3833g1.f(boolValueOf, (p) objE2, interfaceC3901qJ, i13);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: d00.a
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return b.e(z11, onVisible, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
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
    public static final j0 e(boolean z11, p pVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        b(z11, pVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }
}
