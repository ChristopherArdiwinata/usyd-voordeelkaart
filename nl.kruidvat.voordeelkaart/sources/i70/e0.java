package i70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B1\u0012(\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@¢\u0006\u0004\b\f\u0010\rR6\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Li70/e0;", "T", "Li70/a;", "Lkotlin/Function2;", "Li70/h;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "block", "<init>", "(Lz30/p;)V", "collector", "f", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lz30/p;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class e0<T> extends a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z30.p<h<? super T>, Continuation<? super l30.j0>, Object> block;

    /* JADX WARN: Multi-variable type inference failed */
    public e0(z30.p<? super h<? super T>, ? super Continuation<? super l30.j0>, ? extends Object> pVar) {
        this.block = pVar;
    }

    @Override // i70.a
    public Object f(h<? super T> hVar, Continuation<? super l30.j0> continuation) {
        Object objInvoke = this.block.invoke(hVar, continuation);
        return objInvoke == q30.b.f() ? objInvoke : l30.j0.f45804a;
    }
}
