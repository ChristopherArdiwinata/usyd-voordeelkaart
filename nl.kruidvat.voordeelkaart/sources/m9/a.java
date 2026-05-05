package m9;

import com.adyen.threeds2.R;
import i70.f0;
import i70.g;
import i70.i;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import l9.CombinedLoadStates;
import l9.n0;
import l9.q0;
import l9.s0;
import p30.h;
import z30.p;

/* JADX INFO: compiled from: LazyPagingItems.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u001a\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u001d\b\u0000\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u0004\u0018\u00018\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0086\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\nJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0011\u001a\u00020\bH\u0080@¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\bH\u0080@¢\u0006\u0004\b\u0013\u0010\u0012R \u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR7\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R+\u0010+\u001a\u00020&2\u0006\u0010\u001f\u001a\u00020&8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010 \u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0011\u0010.\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lm9/a;", "", "T", "Li70/g;", "Ll9/n0;", "flow", "<init>", "(Li70/g;)V", "Ll30/j0;", "n", "()V", "", "index", "f", "(I)Ljava/lang/Object;", "k", "j", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "a", "Li70/g;", "Lp30/h;", "b", "Lp30/h;", "mainDispatcher", "m9/a$c", "c", "Lm9/a$c;", "pagingDataPresenter", "Ll9/v;", "<set-?>", "Lz3/i2;", "h", "()Ll9/v;", "l", "(Ll9/v;)V", "itemSnapshotList", "Ll9/i;", "i", "()Ll9/i;", "m", "(Ll9/i;)V", "loadState", "g", "()I", "itemCount", "paging-compose"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f49656f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final g<n0<T>> flow;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final h mainDispatcher;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final c pagingDataPresenter;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 itemSnapshotList;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 loadState;

    /* JADX INFO: renamed from: m9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LazyPagingItems.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C0740a<T> implements i70.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a<T> f49662a;

        C0740a(a<T> aVar) {
            this.f49662a = aVar;
        }

        @Override // i70.h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object emit(CombinedLoadStates combinedLoadStates, Continuation<? super j0> continuation) {
            this.f49662a.m(combinedLoadStates);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LazyPagingItems.kt */
    @f(c = "androidx.paging.compose.LazyPagingItems$collectPagingData$2", f = "LazyPagingItems.kt", l = {168}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Ll9/n0;", "it", "Ll30/j0;", "<anonymous>", "(Ll9/n0;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends m implements p<n0<T>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f49663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f49664b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a<T> f49665c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(a<T> aVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f49665c = aVar;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(n0<T> n0Var, Continuation<? super j0> continuation) {
            return ((b) create(n0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f49665c, continuation);
            bVar.f49664b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f49663a;
            if (i11 == 0) {
                v.b(obj);
                n0<T> n0Var = (n0) this.f49664b;
                c cVar = ((a) this.f49665c).pagingDataPresenter;
                this.f49663a = 1;
                if (cVar.o(n0Var, this) == objF) {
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

    /* JADX INFO: compiled from: LazyPagingItems.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"m9/a$c", "Ll9/s0;", "Ll9/q0;", "event", "Ll30/j0;", "s", "(Ll9/q0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paging-compose"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c extends s0<T> {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ a<T> f49666m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(a<T> aVar, h hVar, n0<T> n0Var) {
            super(hVar, n0Var);
            this.f49666m = aVar;
        }

        @Override // l9.s0
        public Object s(q0<T> q0Var, Continuation<? super j0> continuation) {
            this.f49666m.n();
            return j0.f45804a;
        }
    }

    public a(g<n0<T>> gVar) {
        this.flow = gVar;
        h hVarA = m9.c.a();
        this.mainDispatcher = hVarA;
        c cVar = new c(this, hVarA, gVar instanceof f0 ? (n0) u.u0(((f0) gVar).c()) : null);
        this.pagingDataPresenter = cVar;
        this.itemSnapshotList = C3886n5.e(cVar.w(), null, 2, null);
        CombinedLoadStates value = cVar.q().getValue();
        this.loadState = C3886n5.e(value == null ? new CombinedLoadStates(m9.b.f49668b.getRefresh(), m9.b.f49668b.getPrepend(), m9.b.f49668b.getAppend(), m9.b.f49668b, null, 16, null) : value, null, 2, null);
    }

    private final void l(l9.v<T> vVar) {
        this.itemSnapshotList.setValue(vVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(CombinedLoadStates combinedLoadStates) {
        this.loadState.setValue(combinedLoadStates);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n() {
        l(this.pagingDataPresenter.w());
    }

    public final Object d(Continuation<? super j0> continuation) {
        Object objCollect = i.A(this.pagingDataPresenter.q()).collect(new C0740a(this), continuation);
        return objCollect == q30.b.f() ? objCollect : j0.f45804a;
    }

    public final Object e(Continuation<? super j0> continuation) {
        Object objJ = i.j(this.flow, new b(this, null), continuation);
        return objJ == q30.b.f() ? objJ : j0.f45804a;
    }

    public final T f(int index) {
        this.pagingDataPresenter.p(index);
        return h().get(index);
    }

    public final int g() {
        return h().size();
    }

    public final l9.v<T> h() {
        return (l9.v) this.itemSnapshotList.getValue();
    }

    public final CombinedLoadStates i() {
        return (CombinedLoadStates) this.loadState.getValue();
    }

    public final void j() {
        this.pagingDataPresenter.t();
    }

    public final void k() {
        this.pagingDataPresenter.u();
    }
}
