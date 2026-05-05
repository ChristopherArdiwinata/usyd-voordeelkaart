package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import p30.h;
import z30.p;

/* JADX INFO: renamed from: j70.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SafeCollector.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J*\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\b*\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0096\u0003¢\u0006\u0004\b\u000b\u0010\fJ>\u0010\u0012\u001a\u00028\u0000\"\n\b\u0000\u0010\u000e*\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00028\u00002\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0010H\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0001H\u0096\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u001c\u0010\u0017\u001a\u00020\u00012\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lj70/k;", "Lp30/h;", "", "e", "originalContext", "<init>", "(Ljava/lang/Throwable;Lp30/h;)V", "Lp30/h$b;", "E", "Lp30/h$c;", "key", "get", "(Lp30/h$c;)Lp30/h$b;", "", "R", "initial", "Lkotlin/Function2;", "operation", "fold", "(Ljava/lang/Object;Lz30/p;)Ljava/lang/Object;", "context", "plus", "(Lp30/h;)Lp30/h;", "minusKey", "(Lp30/h$c;)Lp30/h;", "b", "Ljava/lang/Throwable;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2355k implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ h f41537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final Throwable e;

    public C2355k(Throwable th2, h hVar) {
        this.f41537a = hVar;
        this.e = th2;
    }

    @Override // p30.h
    public <R> R fold(R initial, p<? super R, ? super h.b, ? extends R> operation) {
        return (R) this.f41537a.fold(initial, operation);
    }

    @Override // p30.h
    public <E extends h.b> E get(h.c<E> key) {
        return (E) this.f41537a.get(key);
    }

    @Override // p30.h
    public h minusKey(h.c<?> key) {
        return this.f41537a.minusKey(key);
    }

    @Override // p30.h
    public h plus(h context) {
        return this.f41537a.plus(context);
    }
}
