package q70;

import com.adyen.threeds2.R;
import f70.l0;
import kotlin.Metadata;
import p30.h;
import z30.p;

/* JADX INFO: compiled from: ExceptionCollector.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b\u0011\u0010\u0012J*\u0010\u0017\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0014*\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0096\u0003¢\u0006\u0004\b\u0017\u0010\u0018J>\u0010\u001d\u001a\u00028\u0000\"\n\b\u0000\u0010\u0019*\u0004\u0018\u00010\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0018\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00028\u00000\u001bH\u0096\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001c\u0010\u001f\u001a\u00020\f2\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u0015H\u0096\u0001¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0096\u0003¢\u0006\u0004\b!\u0010\"R\u0018\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u00158\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lq70/b;", "Lf70/l0;", "<init>", "()V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lp30/h;", "context", "", "exception", "Ll30/j0;", "handleException", "(Lp30/h;Ljava/lang/Throwable;)V", "Lp30/h$b;", "E", "Lp30/h$c;", "key", "get", "(Lp30/h$c;)Lp30/h$b;", "R", "initial", "Lkotlin/Function2;", "operation", "fold", "(Ljava/lang/Object;Lz30/p;)Ljava/lang/Object;", "minusKey", "(Lp30/h$c;)Lp30/h;", "plus", "(Lp30/h;)Lp30/h;", "getKey", "()Lp30/h$c;", "kotlinx-coroutines-test"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ a f62552a = a.f62547a;

    public boolean equals(Object other) {
        return (other instanceof b) || (other instanceof a);
    }

    @Override // p30.h
    public <R> R fold(R initial, p<? super R, ? super h.b, ? extends R> operation) {
        return (R) this.f62552a.fold(initial, operation);
    }

    @Override // p30.h.b, p30.h
    public <E extends h.b> E get(h.c<E> key) {
        return (E) this.f62552a.get(key);
    }

    @Override // p30.h.b
    public h.c<?> getKey() {
        return this.f62552a.getKey();
    }

    @Override // f70.l0
    public void handleException(h context, Throwable exception) {
        this.f62552a.handleException(context, exception);
    }

    public int hashCode() {
        return a.f62547a.hashCode();
    }

    @Override // p30.h
    public h minusKey(h.c<?> key) {
        return this.f62552a.minusKey(key);
    }

    @Override // p30.h
    public h plus(h context) {
        return this.f62552a.plus(context);
    }
}
