package kotlin;

import com.adyen.threeds2.R;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import z30.l;

/* JADX INFO: renamed from: z3.m3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Composer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b#\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002Bg\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00028\u0000\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R(\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00028\u0000\u0018\u00010\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010!\u001a\u0004\b\u0019\u0010\"R\u001a\u0010\u000f\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b#\u0010$R\u0016\u0010'\u001a\u0004\u0018\u00018\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R$\u0010(\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068\u0007@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0018\u001a\u0004\b\u0014\u0010$R\u0017\u0010\u0005\u001a\u00028\u00008F¢\u0006\f\u0012\u0004\b*\u0010+\u001a\u0004\b%\u0010)R\u001a\u0010-\u001a\u00028\u00008@X\u0080\u0004¢\u0006\f\u0012\u0004\b,\u0010+\u001a\u0004\b\u001d\u0010)R\u0014\u0010/\u001a\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b.\u0010$¨\u00060"}, d2 = {"Lz3/m3;", "T", "", "Lz3/j0;", "compositionLocal", "value", "", "explicitNull", "Lz3/f5;", "mutationPolicy", "Lz3/i2;", "state", "Lkotlin/Function1;", "Lz3/k0;", "compute", "isDynamic", "<init>", "(Lz3/j0;Ljava/lang/Object;ZLz3/f5;Lz3/i2;Lz30/l;Z)V", "h", "()Lz3/m3;", "a", "Lz3/j0;", "b", "()Lz3/j0;", "Z", "c", "Lz3/f5;", "e", "()Lz3/f5;", "d", "Lz3/i2;", "f", "()Lz3/i2;", "Lz30/l;", "()Lz30/l;", "i", "()Z", "g", "Ljava/lang/Object;", "providedValue", "canOverride", "()Ljava/lang/Object;", "getValue$annotations", "()V", "getEffectiveValue$runtime$annotations", "effectiveValue", "j", "isStatic", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3877m3<T> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f91614i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AbstractC3853j0<T> compositionLocal;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean explicitNull;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3830f5<T> mutationPolicy;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2<T> state;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final l<InterfaceC3860k0, T> compute;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean isDynamic;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final T providedValue;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean canOverride = true;

    /* JADX WARN: Multi-variable type inference failed */
    public C3877m3(AbstractC3853j0<T> abstractC3853j0, T t11, boolean z11, InterfaceC3830f5<T> interfaceC3830f5, InterfaceC3848i2<T> interfaceC3848i2, l<? super InterfaceC3860k0, ? extends T> lVar, boolean z12) {
        this.compositionLocal = abstractC3853j0;
        this.explicitNull = z11;
        this.mutationPolicy = interfaceC3830f5;
        this.state = interfaceC3848i2;
        this.compute = lVar;
        this.isDynamic = z12;
        this.providedValue = t11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getCanOverride() {
        return this.canOverride;
    }

    public final AbstractC3853j0<T> b() {
        return this.compositionLocal;
    }

    public final l<InterfaceC3860k0, T> c() {
        return this.compute;
    }

    public final T d() {
        if (this.explicitNull) {
            return null;
        }
        InterfaceC3848i2<T> interfaceC3848i2 = this.state;
        if (interfaceC3848i2 != null) {
            return interfaceC3848i2.getValue();
        }
        T t11 = this.providedValue;
        if (t11 != null) {
            return t11;
        }
        C3804c0.d("Unexpected form of a provided value");
        throw new KotlinNothingValueException();
    }

    public final InterfaceC3830f5<T> e() {
        return this.mutationPolicy;
    }

    public final InterfaceC3848i2<T> f() {
        return this.state;
    }

    public final T g() {
        return this.providedValue;
    }

    public final C3877m3<T> h() {
        this.canOverride = false;
        return this;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getIsDynamic() {
        return this.isDynamic;
    }

    public final boolean j() {
        return (this.explicitNull || g() != null) && !this.isDynamic;
    }
}
