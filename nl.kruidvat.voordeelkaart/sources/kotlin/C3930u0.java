package kotlin;

import com.adyen.threeds2.R;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import z30.a;
import z30.l;

/* JADX INFO: renamed from: z3.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CompositionLocal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\b\u001a\u00028\u0000H\u0010¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\f8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lz3/u0;", "T", "Lz3/l3;", "Lkotlin/Function1;", "Lz3/k0;", "defaultComputation", "<init>", "(Lz30/l;)V", "value", "Lz3/m3;", "c", "(Ljava/lang/Object;)Lz3/m3;", "Lz3/v0;", "b", "Lz3/v0;", "i", "()Lz3/v0;", "defaultValueHolder", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3930u0<T> extends AbstractC3870l3<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ComputedValueHolder<T> defaultValueHolder;

    public C3930u0(l<? super InterfaceC3860k0, ? extends T> lVar) {
        super(new a() { // from class: z3.t0
            @Override // z30.a
            public final Object invoke() {
                return C3930u0.h();
            }
        });
        this.defaultValueHolder = new ComputedValueHolder<>(lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object h() {
        C3804c0.d("Unexpected call to default provider");
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.AbstractC3870l3
    public C3877m3<T> c(T value) {
        return new C3877m3<>(this, value, value == null, null, null, null, true);
    }

    @Override // kotlin.AbstractC3853j0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public ComputedValueHolder<T> a() {
        return this.defaultValueHolder;
    }
}
