package kotlin;

import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.f3;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import androidx.view.q0;
import com.adyen.threeds2.R;
import f70.o0;
import kotlin.C3480r9;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import q30.b;
import v8.c;
import z30.p;

/* JADX INFO: renamed from: ca0.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ComposeExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a=\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\"\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/platform/ComposeView;", "Lkotlin/Function0;", "Ll30/j0;", "content", "e", "(Landroidx/compose/ui/platform/ComposeView;Lz30/p;)Landroidx/compose/ui/platform/ComposeView;", "Landroidx/lifecycle/Lifecycle$State;", "state", "Lkotlin/Function2;", "Lf70/o0;", "Lkotlin/coroutines/Continuation;", "", "block", "c", "(Landroidx/lifecycle/Lifecycle$State;Lz30/p;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1424e {

    /* JADX INFO: renamed from: ca0.e$a */
    /* JADX INFO: compiled from: ComposeExt.kt */
    @f(c = "nl.kruidvat.customer.app.ext.ComposeExtKt$LifecycleEffect$1$1", f = "ComposeExt.kt", l = {32}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12563a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LifecycleOwner f12564b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Lifecycle.State f12565c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p<o0, Continuation<? super j0>, Object> f12566d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(LifecycleOwner lifecycleOwner, Lifecycle.State state, p<? super o0, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f12564b = lifecycleOwner;
            this.f12565c = state;
            this.f12566d = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f12564b, this.f12565c, this.f12566d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.f12563a;
            if (i11 == 0) {
                v.b(obj);
                LifecycleOwner lifecycleOwner = this.f12564b;
                Lifecycle.State state = this.f12565c;
                p<o0, Continuation<? super j0>, Object> pVar = this.f12566d;
                this.f12563a = 1;
                if (q0.b(lifecycleOwner, state, pVar, this) == objF) {
                    return objF;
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

    public static final void c(final Lifecycle.State state, final p<? super o0, ? super Continuation<? super j0>, ? extends Object> block, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        s.i(block, "block");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(253202446);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.d(state == null ? -1 : state.ordinal()) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(block) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            if (i14 != 0) {
                state = Lifecycle.State.RESUMED;
            }
            if (C3804c0.m()) {
                C3804c0.q(253202446, i13, -1, "nl.kruidvat.customer.app.ext.LifecycleEffect (ComposeExt.kt:28)");
            }
            LifecycleOwner lifecycleOwner = (LifecycleOwner) interfaceC3901qJ.Q(c.c());
            j0 j0Var = j0.f45804a;
            boolean zG = interfaceC3901qJ.G(lifecycleOwner) | ((i13 & 14) == 4) | interfaceC3901qJ.G(block);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(lifecycleOwner, state, block, null);
                interfaceC3901qJ.w(objE);
            }
            C3833g1.f(j0Var, (p) objE, interfaceC3901qJ, 6);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: ca0.d
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C1424e.d(state, block, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d(Lifecycle.State state, p pVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        c(state, pVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final ComposeView e(ComposeView composeView, final p<? super InterfaceC3901q, ? super Integer, j0> content) {
        s.i(composeView, "<this>");
        s.i(content, "content");
        composeView.setViewCompositionStrategy(f3.b.f4566b);
        composeView.setContent(h4.m.c(352878422, true, new p() { // from class: ca0.c
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return C1424e.f(content, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(p pVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(352878422, i11, -1, "nl.kruidvat.customer.app.ext.setContentKV.<anonymous>.<anonymous> (ComposeExt.kt:17)");
            }
            C3480r9.c(null, null, ce0.a.c(), 0L, 0.0f, 0.0f, null, pVar, interfaceC3901q, 384, R.styleable.AppCompatTheme_windowFixedWidthMinor);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }
}
