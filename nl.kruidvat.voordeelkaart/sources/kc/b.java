package kc;

import com.adyen.threeds2.R;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import f70.p;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.h;
import ve0.d0;

/* JADX INFO: compiled from: calls.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0080@¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lve0/e;", "Lve0/d0;", "a", "(Lve0/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "coil-network-okhttp"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public static final Object a(ve0.e eVar, Continuation<? super d0> continuation) {
        p pVar = new p(q30.b.c(continuation), 1);
        pVar.B();
        c cVar = new c(eVar, pVar);
        FirebasePerfOkHttpClient.enqueue(eVar, cVar);
        pVar.v(cVar);
        Object objU = pVar.u();
        if (objU == q30.b.f()) {
            h.c(continuation);
        }
        return objU;
    }
}
