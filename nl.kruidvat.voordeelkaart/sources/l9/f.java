package l9;

import com.adyen.threeds2.R;
import f70.b2;
import h70.x;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l9.f;

/* JADX INFO: compiled from: CancelableChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aM\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012(\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"T", "Lf70/b2;", "controller", "Lkotlin/Function2;", "Ll9/e1;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "block", "Li70/g;", "a", "(Lf70/b2;Lz30/p;)Li70/g;", "paging-common"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: CancelableChannelFlow.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.CancelableChannelFlowKt$cancelableChannelFlow$1", f = "CancelableChannelFlow.kt", l = {31}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Ll9/e1;", "Ll30/j0;", "<anonymous>", "(Ll9/e1;)V"}, k = 3, mv = {2, 0, 0})
    static final class a<T> extends kotlin.coroutines.jvm.internal.m implements z30.p<e1<T>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46498a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f46499b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b2 f46500c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.p<e1<T>, Continuation<? super l30.j0>, Object> f46501d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(b2 b2Var, z30.p<? super e1<T>, ? super Continuation<? super l30.j0>, ? extends Object> pVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f46500c = b2Var;
            this.f46501d = pVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 m(e1 e1Var, Throwable th2) {
            x.a.a(e1Var, null, 1, null);
            return l30.j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f46500c, this.f46501d, continuation);
            aVar.f46499b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f46498a;
            if (i11 == 0) {
                l30.v.b(obj);
                final e1<T> e1Var = (e1) this.f46499b;
                this.f46500c.W0(new z30.l() { // from class: l9.e
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return f.a.m(e1Var, (Throwable) obj2);
                    }
                });
                z30.p<e1<T>, Continuation<? super l30.j0>, Object> pVar = this.f46501d;
                this.f46498a = 1;
                if (pVar.invoke(e1Var, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(e1<T> e1Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(e1Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }
    }

    public static final <T> i70.g<T> a(b2 controller, z30.p<? super e1<T>, ? super Continuation<? super l30.j0>, ? extends Object> block) {
        kotlin.jvm.internal.s.i(controller, "controller");
        kotlin.jvm.internal.s.i(block, "block");
        return d1.a(new a(controller, block, null));
    }
}
