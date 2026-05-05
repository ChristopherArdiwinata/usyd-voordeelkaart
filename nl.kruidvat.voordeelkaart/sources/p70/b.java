package p70;

import com.adyen.threeds2.R;
import f70.n;
import f70.p;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.h;
import l30.j0;
import l30.u;
import l30.v;
import sr.e;
import sr.j;
import z30.l;

/* JADX INFO: compiled from: Tasks.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a \u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@¢\u0006\u0004\b\u0002\u0010\u0003\u001a*\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0082@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"T", "Lsr/j;", "a", "(Lsr/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lsr/b;", "cancellationTokenSource", "b", "(Lsr/j;Lsr/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-play-services"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: compiled from: Tasks.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a<TResult> implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n<T> f61096a;

        /* JADX WARN: Multi-variable type inference failed */
        a(n<? super T> nVar) {
            this.f61096a = nVar;
        }

        @Override // sr.e
        public final void a(j<T> jVar) {
            Exception excK = jVar.k();
            if (excK != null) {
                Continuation continuation = this.f61096a;
                u.Companion companion = u.INSTANCE;
                continuation.resumeWith(u.b(v.a(excK)));
            } else {
                if (jVar.n()) {
                    n.a.a(this.f61096a, null, 1, null);
                    return;
                }
                Continuation continuation2 = this.f61096a;
                u.Companion companion2 = u.INSTANCE;
                continuation2.resumeWith(u.b(jVar.l()));
            }
        }
    }

    /* JADX INFO: renamed from: p70.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Tasks.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C0936b implements l<Throwable, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ sr.b f61097a;

        C0936b(sr.b bVar) {
            this.f61097a = bVar;
        }

        public final void a(Throwable th2) {
            this.f61097a.a();
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Throwable th2) {
            a(th2);
            return j0.f45804a;
        }
    }

    public static final <T> Object a(j<T> jVar, Continuation<? super T> continuation) {
        return b(jVar, null, continuation);
    }

    private static final <T> Object b(j<T> jVar, sr.b bVar, Continuation<? super T> continuation) throws Exception {
        if (!jVar.o()) {
            p pVar = new p(q30.b.c(continuation), 1);
            pVar.B();
            jVar.c(p70.a.f61095a, new a(pVar));
            if (bVar != null) {
                pVar.v(new C0936b(bVar));
            }
            Object objU = pVar.u();
            if (objU == q30.b.f()) {
                h.c(continuation);
            }
            return objU;
        }
        Exception excK = jVar.k();
        if (excK != null) {
            throw excK;
        }
        if (!jVar.n()) {
            return jVar.l();
        }
        throw new CancellationException("Task " + jVar + " was cancelled normally.");
    }
}
