package d0;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.view.LifecycleOwner;
import androidx.view.OnBackPressedDispatcher;
import androidx.view.e0;
import com.adyen.threeds2.R;
import f70.o0;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3905q3;
import kotlin.C3909r0;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.v;
import z30.p;

/* JADX INFO: compiled from: PredictiveBackHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u001aC\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002(\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\f²\u0006.\u0010\u000b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\nX\u008a\u0084\u0002"}, d2 = {"", "enabled", "Lkotlin/Function2;", "Li70/g;", "Landroidx/activity/b;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "onBack", "a", "(ZLz30/p;Lz3/q;II)V", "currentOnBack", "activity-compose_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l {

    /* JADX INFO: compiled from: PredictiveBackHandler.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$2$1", f = "PredictiveBackHandler.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f22975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k f22976b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f22977c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k kVar, boolean z11, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f22976b = kVar;
            this.f22977c = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f22976b, this.f22977c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f22975a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            this.f22976b.b(this.f22977c);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PredictiveBackHandler.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lz3/d1;", "Lz3/c1;", "a", "(Lz3/d1;)Lz3/c1;"}, k = 3, mv = {1, 8, 0})
    static final class b extends u implements z30.l<C3812d1, InterfaceC3805c1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ OnBackPressedDispatcher f22978b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ LifecycleOwner f22979c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ k f22980d;

        /* JADX INFO: compiled from: Effects.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"d0/l$b$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements InterfaceC3805c1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ k f22981a;

            public a(k kVar) {
                this.f22981a = kVar;
            }

            @Override // kotlin.InterfaceC3805c1
            public void d() {
                this.f22981a.remove();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(OnBackPressedDispatcher onBackPressedDispatcher, LifecycleOwner lifecycleOwner, k kVar) {
            super(1);
            this.f22978b = onBackPressedDispatcher;
            this.f22979c = lifecycleOwner;
            this.f22980d = kVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3805c1 invoke(C3812d1 c3812d1) {
            this.f22978b.i(this.f22979c, this.f22980d);
            return new a(this.f22980d);
        }
    }

    /* JADX INFO: compiled from: PredictiveBackHandler.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f22982b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p<i70.g<androidx.view.b>, Continuation<j0>, Object> f22983c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f22984d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f22985e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(boolean z11, p<i70.g<androidx.view.b>, ? super Continuation<j0>, ? extends Object> pVar, int i11, int i12) {
            super(2);
            this.f22982b = z11;
            this.f22983c = pVar;
            this.f22984d = i11;
            this.f22985e = i12;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            l.a(this.f22982b, this.f22983c, interfaceC3901q, C3905q3.a(this.f22984d | 1), this.f22985e);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(boolean z11, p<i70.g<androidx.view.b>, ? super Continuation<j0>, ? extends Object> pVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        int i13;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-642000585);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.b(z11) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(pVar) ? 32 : 16;
        }
        if ((i13 & 19) == 18 && interfaceC3901qJ.k()) {
            interfaceC3901qJ.N();
        } else {
            if (i14 != 0) {
                z11 = true;
            }
            if (C3804c0.m()) {
                C3804c0.q(-642000585, i13, -1, "androidx.activity.compose.PredictiveBackHandler (PredictiveBackHandler.kt:76)");
            }
            InterfaceC3928t5 interfaceC3928t5P = C3837g5.p(pVar, interfaceC3901qJ, (i13 >> 3) & 14);
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                C3909r0 c3909r0 = new C3909r0(C3833g1.j(p30.i.f60821a, interfaceC3901qJ));
                interfaceC3901qJ.w(c3909r0);
                objE = c3909r0;
            }
            o0 o0VarA = ((C3909r0) objE).getCoroutineScope();
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = new k(z11, o0VarA, b(interfaceC3928t5P));
                interfaceC3901qJ.w(objE2);
            }
            k kVar = (k) objE2;
            boolean zX = interfaceC3901qJ.X(b(interfaceC3928t5P)) | interfaceC3901qJ.X(o0VarA);
            Object objE3 = interfaceC3901qJ.E();
            if (zX || objE3 == companion.a()) {
                kVar.a(b(interfaceC3928t5P));
                kVar.c(o0VarA);
                interfaceC3901qJ.w(j0.f45804a);
            }
            Boolean boolValueOf = Boolean.valueOf(z11);
            int i15 = i13 & 14;
            boolean zG = interfaceC3901qJ.G(kVar) | (i15 == 4);
            Object objE4 = interfaceC3901qJ.E();
            if (zG || objE4 == companion.a()) {
                objE4 = new a(kVar, z11, null);
                interfaceC3901qJ.w(objE4);
            }
            C3833g1.f(boolValueOf, (p) objE4, interfaceC3901qJ, i15);
            e0 e0VarA = h.f22955a.a(interfaceC3901qJ, 6);
            if (e0VarA == null) {
                throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner");
            }
            OnBackPressedDispatcher onBackPressedDispatcher = e0VarA.getOnBackPressedDispatcher();
            LifecycleOwner lifecycleOwner = (LifecycleOwner) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            boolean zG2 = interfaceC3901qJ.G(onBackPressedDispatcher) | interfaceC3901qJ.G(lifecycleOwner) | interfaceC3901qJ.G(kVar);
            Object objE5 = interfaceC3901qJ.E();
            if (zG2 || objE5 == companion.a()) {
                objE5 = new b(onBackPressedDispatcher, lifecycleOwner, kVar);
                interfaceC3901qJ.w(objE5);
            }
            C3833g1.b(lifecycleOwner, onBackPressedDispatcher, (z30.l) objE5, interfaceC3901qJ, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new c(z11, pVar, i11, i12));
        }
    }

    private static final p<i70.g<androidx.view.b>, Continuation<j0>, Object> b(InterfaceC3928t5<? extends p<i70.g<androidx.view.b>, ? super Continuation<j0>, ? extends Object>> interfaceC3928t5) {
        return (p) interfaceC3928t5.getValue();
    }
}
