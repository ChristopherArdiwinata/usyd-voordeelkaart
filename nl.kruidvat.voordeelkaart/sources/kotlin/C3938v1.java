package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l30.m;
import l30.n;
import z30.a;

/* JADX INFO: renamed from: z3.v1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ValueHolders.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u000e\u001a\u00028\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lz3/v1;", "T", "Lz3/a6;", "Lkotlin/Function0;", "valueProducer", "<init>", "(Lz30/a;)V", "Lz3/e3;", "map", "a", "(Lz3/e3;)Ljava/lang/Object;", "Ll30/m;", "b", "()Ljava/lang/Object;", "current", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3938v1<T> implements InterfaceC3795a6<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final m current;

    public C3938v1(a<? extends T> aVar) {
        this.current = n.b(aVar);
    }

    private final T b() {
        return (T) this.current.getValue();
    }

    @Override // kotlin.InterfaceC3795a6
    public T a(InterfaceC3821e3 map) {
        return b();
    }
}
