package u9;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: compiled from: Transactor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lu9/m;", "", "sql", "Ll30/j0;", "b", "(Lu9/m;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "room-runtime_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f0 {
    public static final Object b(m mVar, String str, Continuation<? super j0> continuation) {
        Object objB = mVar.b(str, new z30.l() { // from class: u9.e0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(f0.c((fa.d) obj));
            }
        }, continuation);
        return objB == q30.b.f() ? objB : j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(fa.d it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it.K1();
    }
}
