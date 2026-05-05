package kotlin;

import com.adyen.threeds2.R;
import h70.x;
import i70.h;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import q30.b;

/* JADX INFO: renamed from: j70.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SendingCollector.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lj70/x;", "T", "Li70/h;", "Lh70/x;", "channel", "<init>", "(Lh70/x;)V", "value", "Ll30/j0;", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lh70/x;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2367x<T> implements h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final x<T> channel;

    /* JADX WARN: Multi-variable type inference failed */
    public C2367x(x<? super T> xVar) {
        this.channel = xVar;
    }

    @Override // i70.h
    public Object emit(T t11, Continuation<? super j0> continuation) {
        Object objJ = this.channel.j(t11, continuation);
        return objJ == b.f() ? objJ : j0.f45804a;
    }
}
