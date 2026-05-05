package o2;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.adyen.threeds2.R;
import h5.h0;
import h5.t0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: compiled from: ContextMenuGestures.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lo4/m;", "Lkotlin/Function1;", "Lu4/e;", "Ll30/j0;", "onOpenGesture", "a", "(Lo4/m;Lz30/l;)Lo4/m;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {

    /* JADX INFO: compiled from: ContextMenuGestures.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.l<u4.e, j0> f55476a;

        /* JADX WARN: Multi-variable type inference failed */
        a(z30.l<? super u4.e, j0> lVar) {
            this.f55476a = lVar;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(h0 h0Var, Continuation<? super j0> continuation) {
            Object objC = g3.a.c(h0Var, this.f55476a, continuation);
            return objC == q30.b.f() ? objC : j0.f45804a;
        }
    }

    public static final o4.m a(o4.m mVar, z30.l<? super u4.e, j0> lVar) {
        return t0.c(mVar, l.f55477a, new a(lVar));
    }
}
