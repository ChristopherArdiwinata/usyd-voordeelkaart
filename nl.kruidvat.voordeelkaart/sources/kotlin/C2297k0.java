package kotlin;

import com.adyen.threeds2.R;
import f70.o0;
import ir.c;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3905q3;
import kotlin.InterfaceC3810d;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.v;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: ix.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MapEffect.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\b\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002(\u0010\u0007\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0002H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "key1", "Lkotlin/Function3;", "Lf70/o0;", "Lir/c;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "block", "a", "(Ljava/lang/Object;Lz30/q;Lz3/q;I)V", "maps-compose_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2297k0 {

    /* JADX INFO: renamed from: ix.k0$a */
    /* JADX INFO: compiled from: MapEffect.kt */
    @f(c = "com.google.maps.android.compose.MapEffectKt$MapEffect$1", f = "MapEffect.kt", l = {26}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f40194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f40195b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ q<o0, c, Continuation<? super j0>, Object> f40196c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c f40197d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(q<? super o0, ? super c, ? super Continuation<? super j0>, ? extends Object> qVar, c cVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f40196c = qVar;
            this.f40197d = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f40196c, this.f40197d, continuation);
            aVar.f40195b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f40194a;
            if (i11 == 0) {
                v.b(obj);
                o0 o0Var = (o0) this.f40195b;
                q<o0, c, Continuation<? super j0>, Object> qVar = this.f40196c;
                c cVar = this.f40197d;
                this.f40194a = 1;
                if (qVar.invoke(o0Var, cVar, this) == objF) {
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

    /* JADX INFO: renamed from: ix.k0$b */
    /* JADX INFO: compiled from: MapEffect.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f40198b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ q<o0, c, Continuation<? super j0>, Object> f40199c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f40200d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Object obj, q<? super o0, ? super c, ? super Continuation<? super j0>, ? extends Object> qVar, int i11) {
            super(2);
            this.f40198b = obj;
            this.f40199c = qVar;
            this.f40200d = i11;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            C2297k0.a(this.f40198b, this.f40199c, interfaceC3901q, C3905q3.a(this.f40200d | 1));
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    public static final void a(Object obj, q<? super o0, ? super c, ? super Continuation<? super j0>, ? extends Object> block, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(block, "block");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-357282938);
        if (C3804c0.m()) {
            C3804c0.q(-357282938, i11, -1, "com.google.maps.android.compose.MapEffect (MapEffect.kt:22)");
        }
        InterfaceC3810d<?> interfaceC3810dL = interfaceC3901qJ.l();
        s.g(interfaceC3810dL, "null cannot be cast to non-null type com.google.maps.android.compose.MapApplier");
        C3833g1.f(obj, new a(block, ((C2341z) interfaceC3810dL).getMap(), null), interfaceC3901qJ, 72);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new b(obj, block, i11));
        }
    }
}
