package h70;

import com.adyen.threeds2.R;
import f70.o0;
import h70.k;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import l30.u;

/* JADX INFO: compiled from: Channels.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"E", "Lh70/x;", "element", "Lh70/k;", "Ll30/j0;", "a", "(Lh70/x;Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle, xs = "kotlinx/coroutines/channels/ChannelsKt")
final /* synthetic */ class o {

    /* JADX INFO: compiled from: Channels.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.channels.ChannelsKt__ChannelsKt$trySendBlocking$2", f = "Channels.kt", l = {39}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lf70/o0;", "Lh70/k;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)Lh70/k;"}, k = 3, mv = {2, 1, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super k<? extends j0>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f34723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f34724b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ x<E> f34725c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ E f34726d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(x<? super E> xVar, E e11, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f34725c = xVar;
            this.f34726d = e11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f34725c, this.f34726d, continuation);
            aVar.f34724b = obj;
            return aVar;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(o0 o0Var, Continuation<? super k<j0>> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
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
            Object objB;
            Object objF = q30.b.f();
            int i11 = this.f34723a;
            try {
                if (i11 == 0) {
                    l30.v.b(obj);
                    x<E> xVar = this.f34725c;
                    E e11 = this.f34726d;
                    u.Companion companion = l30.u.INSTANCE;
                    this.f34723a = 1;
                    if (xVar.j(e11, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                objB = l30.u.b(j0.f45804a);
            } catch (Throwable th2) {
                u.Companion companion2 = l30.u.INSTANCE;
                objB = l30.u.b(l30.v.a(th2));
            }
            return k.b(l30.u.h(objB) ? k.INSTANCE.c(j0.f45804a) : k.INSTANCE.a(l30.u.e(objB)));
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(o0 o0Var, Continuation<? super k<? extends j0>> continuation) {
            return invoke2(o0Var, (Continuation<? super k<j0>>) continuation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <E> Object a(x<? super E> xVar, E e11) {
        Object objA = xVar.a(e11);
        if (objA instanceof k.c) {
            return ((k) f70.j.b(null, new a(xVar, e11, null), 1, null)).getHolder();
        }
        return k.INSTANCE.c(j0.f45804a);
    }
}
