package p30;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import p30.h;
import z30.p;

/* JADX INFO: compiled from: CoroutineContextImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001e\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lp30/a;", "Lp30/h$b;", "Lp30/h$c;", "key", "<init>", "(Lp30/h$c;)V", "Lp30/h$c;", "getKey", "()Lp30/h$c;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class a implements h.b {
    private final h.c<?> key;

    public a(h.c<?> key) {
        s.i(key, "key");
        this.key = key;
    }

    @Override // p30.h
    public /* bridge */ <R> R fold(R r11, p<? super R, ? super h.b, ? extends R> pVar) {
        return (R) h.b.a.a(this, r11, pVar);
    }

    @Override // p30.h.b, p30.h
    public /* bridge */ <E extends h.b> E get(h.c<E> cVar) {
        return (E) h.b.a.b(this, cVar);
    }

    @Override // p30.h.b
    public h.c<?> getKey() {
        return this.key;
    }

    @Override // p30.h
    public /* bridge */ h minusKey(h.c<?> cVar) {
        return h.b.a.c(this, cVar);
    }

    @Override // p30.h
    public /* bridge */ h plus(h hVar) {
        return h.b.a.d(this, hVar);
    }
}
