package lh;

import com.adyen.threeds2.R;
import f70.p;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import sr.j;
import z30.l;

/* JADX INFO: compiled from: TaskExtensions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a2\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0080@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"T", "Lsr/j;", "Lsr/b;", "cancellationTokenSource", "a", "(Lsr/j;Lsr/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "googlepay_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {

    /* JADX INFO: compiled from: TaskExtensions.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "it", "Ll30/j0;", "a", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements l<Throwable, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ sr.b f48398b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(sr.b bVar) {
            super(1);
            this.f48398b = bVar;
        }

        public final void a(Throwable th2) {
            this.f48398b.a();
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Throwable th2) {
            a(th2);
            return j0.f45804a;
        }
    }

    public static final <T> Object a(j<T> jVar, sr.b bVar, Continuation<? super j<T>> continuation) {
        if (jVar.o()) {
            return jVar;
        }
        final p pVar = new p(q30.b.c(continuation), 1);
        pVar.B();
        jVar.c(new lh.a(), new sr.e() { // from class: lh.g.a
            @Override // sr.e
            public final void a(j<T> p02) {
                s.i(p02, "p0");
                pVar.resumeWith(l30.u.b(p02));
            }
        });
        if (bVar != null) {
            pVar.v(new b(bVar));
        }
        Object objU = pVar.u();
        if (objU == q30.b.f()) {
            h.c(continuation);
        }
        return objU;
    }

    public static /* synthetic */ Object b(j jVar, sr.b bVar, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bVar = null;
        }
        return a(jVar, bVar, continuation);
    }
}
