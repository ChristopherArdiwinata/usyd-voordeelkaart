package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import z30.a;

/* JADX INFO: renamed from: z3.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CompositionLocal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\t\u001a\u00028\u0000H\u0010¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lz3/e1;", "T", "Lz3/l3;", "Lz3/f5;", "policy", "Lkotlin/Function0;", "defaultFactory", "<init>", "(Lz3/f5;Lz30/a;)V", "value", "Lz3/m3;", "c", "(Ljava/lang/Object;)Lz3/m3;", "b", "Lz3/f5;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3819e1<T> extends AbstractC3870l3<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3830f5<T> policy;

    public C3819e1(InterfaceC3830f5<T> interfaceC3830f5, a<? extends T> aVar) {
        super(aVar);
        this.policy = interfaceC3830f5;
    }

    @Override // kotlin.AbstractC3870l3
    public C3877m3<T> c(T value) {
        return new C3877m3<>(this, value, value == null, this.policy, null, null, true);
    }
}
