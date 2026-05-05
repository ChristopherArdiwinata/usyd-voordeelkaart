package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import p30.h;

/* JADX INFO: renamed from: z3.k3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProduceState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0011\u001a\u00028\u00008\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lz3/k3;", "T", "Lz3/j3;", "Lz3/i2;", "state", "Lp30/h;", "coroutineContext", "<init>", "(Lz3/i2;Lp30/h;)V", "b", "Lp30/h;", "getCoroutineContext", "()Lp30/h;", "getValue", "()Ljava/lang/Object;", "setValue", "(Ljava/lang/Object;)V", "value", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3863k3<T> implements InterfaceC3856j3<T>, InterfaceC3848i2<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ InterfaceC3848i2<T> f91587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final h coroutineContext;

    public C3863k3(InterfaceC3848i2<T> interfaceC3848i2, h hVar) {
        this.f91587a = interfaceC3848i2;
        this.coroutineContext = hVar;
    }

    @Override // f70.o0
    public h getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // kotlin.InterfaceC3848i2, kotlin.InterfaceC3928t5
    public T getValue() {
        return this.f91587a.getValue();
    }

    @Override // kotlin.InterfaceC3848i2
    public void setValue(T t11) {
        this.f91587a.setValue(t11);
    }
}
