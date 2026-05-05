package q9;

import androidx.concurrent.futures.c;
import com.adyen.threeds2.R;
import com.google.common.util.concurrent.f;
import f70.v0;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import z30.l;

/* JADX INFO: compiled from: CoroutineAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "Lf70/v0;", "", "tag", "Lcom/google/common/util/concurrent/f;", "b", "(Lf70/v0;Ljava/lang/Object;)Lcom/google/common/util/concurrent/f;", "ads-adservices-java_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: compiled from: CoroutineAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "it", "Ll30/j0;", "a", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 8, 0})
    static final class a extends u implements l<Throwable, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c.a<T> f62591b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ v0<T> f62592c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(c.a<T> aVar, v0<? extends T> v0Var) {
            super(1);
            this.f62591b = aVar;
            this.f62592c = v0Var;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final void a(Throwable th2) {
            if (th2 == null) {
                this.f62591b.c((T) this.f62592c.E());
            } else if (th2 instanceof CancellationException) {
                this.f62591b.d();
            } else {
                this.f62591b.f(th2);
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Throwable th2) {
            a(th2);
            return j0.f45804a;
        }
    }

    public static final <T> f<T> b(final v0<? extends T> v0Var, final Object obj) {
        s.i(v0Var, "<this>");
        f<T> fVarA = c.a(new c.InterfaceC0062c() { // from class: q9.a
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return b.d(v0Var, obj, aVar);
            }
        });
        s.h(fVarA, "getFuture { completer ->…      }\n        tag\n    }");
        return fVarA;
    }

    public static /* synthetic */ f c(v0 v0Var, Object obj, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            obj = "Deferred.asListenableFuture";
        }
        return b(v0Var, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(v0 this_asListenableFuture, Object obj, c.a completer) {
        s.i(this_asListenableFuture, "$this_asListenableFuture");
        s.i(completer, "completer");
        this_asListenableFuture.W0(new a(completer, this_asListenableFuture));
        return obj;
    }
}
