package l9;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Pager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001BM\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u0000\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0007\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n0\t¢\u0006\u0004\b\f\u0010\rB7\b\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u0000\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n0\t¢\u0006\u0004\b\f\u0010\u000eR)\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00100\u000f8\u0006¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0017"}, d2 = {"Ll9/l0;", "", "Key", "Value", "Ll9/m0;", "config", "initialKey", "Ll9/a1;", "remoteMediator", "Lkotlin/Function0;", "Ll9/x0;", "pagingSourceFactory", "<init>", "(Ll9/m0;Ljava/lang/Object;Ll9/a1;Lz30/a;)V", "(Ll9/m0;Ljava/lang/Object;Lz30/a;)V", "Li70/g;", "Ll9/n0;", "a", "Li70/g;", "()Li70/g;", "getFlow$annotations", "()V", "flow", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l0<Key, Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i70.g<n0<Value>> flow;

    /* JADX INFO: compiled from: Pager.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class a extends kotlin.jvm.internal.p implements z30.l<Continuation<? super x0<Key, Value>>, Object> {
        a(Object obj) {
            super(1, obj, h1.class, "create", "create(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super x0<Key, Value>> continuation) {
            return ((h1) this.receiver).b(continuation);
        }
    }

    /* JADX INFO: compiled from: Pager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.Pager$flow$2", f = "Pager.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Key", "Value", "Ll9/x0;", "<anonymous>", "()Ll9/x0;"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super x0<Key, Value>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a<x0<Key, Value>> f46836b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(z30.a<? extends x0<Key, Value>> aVar, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f46836b = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Continuation<?> continuation) {
            return new b(this.f46836b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f46835a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            return this.f46836b.invoke();
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super x0<Key, Value>> continuation) {
            return ((b) create(continuation)).invokeSuspend(l30.j0.f45804a);
        }
    }

    public l0(m0 config, Key key, a1<Key, Value> a1Var, z30.a<? extends x0<Key, Value>> pagingSourceFactory) {
        kotlin.jvm.internal.s.i(config, "config");
        kotlin.jvm.internal.s.i(pagingSourceFactory, "pagingSourceFactory");
        this.flow = new g0(pagingSourceFactory instanceof h1 ? new a((h1) pagingSourceFactory) : new b(pagingSourceFactory, null), key, config, a1Var).i();
    }

    public final i70.g<n0<Value>> a() {
        return this.flow;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l0(m0 config, Key key, z30.a<? extends x0<Key, Value>> pagingSourceFactory) {
        this(config, key, null, pagingSourceFactory);
        kotlin.jvm.internal.s.i(config, "config");
        kotlin.jvm.internal.s.i(pagingSourceFactory, "pagingSourceFactory");
    }
}
