package kotlin;

import com.adyen.threeds2.R;
import f70.o0;
import i70.g;
import i70.h;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: j70.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FlowCoroutine.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a<\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002$\b\u0001\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001H\u0080@¢\u0006\u0004\b\u0006\u0010\u0007\u001aM\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u000020\b\u0001\u0010\u0005\u001a*\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\bH\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"R", "Lkotlin/Function2;", "Lf70/o0;", "Lkotlin/coroutines/Continuation;", "", "block", "a", "(Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function3;", "Li70/h;", "Ll30/j0;", "Li70/g;", "b", "(Lz30/q;)Li70/g;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2357m {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: j70.m$a */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"j70/m$a", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<R> implements g<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q f41539a;

        public a(q qVar) {
            this.f41539a = qVar;
        }

        @Override // i70.g
        public Object collect(h<? super R> hVar, Continuation<? super j0> continuation) {
            Object objA = C2357m.a(new b(this.f41539a, hVar, null), continuation);
            return objA == q30.b.f() ? objA : j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: j70.m$b */
    /* JADX INFO: compiled from: FlowCoroutine.kt */
    @f(c = "kotlinx.coroutines.flow.internal.FlowCoroutineKt$scopedFlow$1$1", f = "FlowCoroutine.kt", l = {R.styleable.AppCompatTheme_buttonStyleSmall}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f41540a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f41541b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ q<o0, h<? super R>, Continuation<? super j0>, Object> f41542c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ h<R> f41543d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(q<? super o0, ? super h<? super R>, ? super Continuation<? super j0>, ? extends Object> qVar, h<? super R> hVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f41542c = qVar;
            this.f41543d = hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f41542c, this.f41543d, continuation);
            bVar.f41541b = obj;
            return bVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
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
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f41540a;
            if (i11 == 0) {
                v.b(obj);
                o0 o0Var = (o0) this.f41541b;
                q<o0, h<? super R>, Continuation<? super j0>, Object> qVar = this.f41542c;
                Object obj2 = this.f41543d;
                this.f41540a = 1;
                if (qVar.invoke(o0Var, obj2, this) == objF) {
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

    public static final <R> Object a(p<? super o0, ? super Continuation<? super R>, ? extends Object> pVar, Continuation<? super R> continuation) {
        C2356l c2356l = new C2356l(continuation.getContext(), continuation);
        Object objD = l70.b.d(c2356l, c2356l, pVar);
        if (objD == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objD;
    }

    public static final <R> g<R> b(q<? super o0, ? super h<? super R>, ? super Continuation<? super j0>, ? extends Object> qVar) {
        return new a(qVar);
    }
}
