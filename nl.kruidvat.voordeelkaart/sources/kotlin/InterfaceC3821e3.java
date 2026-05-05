package kotlin;

import c4.f;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: renamed from: z3.e3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CompositionLocalMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b`\u0018\u00002\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00040\u00012\u00020\u00052\u00020\u0006:\u0001\u000fJ/\u0010\t\u001a\u00020\u00002\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0004H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rR$\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u00028\u00000\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Lz3/e3;", "Lc4/f;", "Lz3/j0;", "", "Lz3/a6;", "Lz3/o0;", "Lz3/k0;", "key", "value", "i", "(Lz3/j0;Lz3/a6;)Lz3/e3;", "Lz3/e3$a;", "builder", "()Lz3/e3$a;", "T", "a", "(Lz3/j0;)Ljava/lang/Object;", "currentValue", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface InterfaceC3821e3 extends f<AbstractC3853j0<Object>, InterfaceC3795a6<Object>>, InterfaceC3888o0, InterfaceC3860k0 {

    /* JADX INFO: renamed from: z3.e3$a */
    /* JADX INFO: compiled from: CompositionLocalMap.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00040\u0001J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lz3/e3$a;", "Lc4/f$a;", "Lz3/j0;", "", "Lz3/a6;", "Lz3/e3;", "build", "()Lz3/e3;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface a extends f.a<AbstractC3853j0<Object>, InterfaceC3795a6<Object>> {
        @Override // c4.f.a
        f<AbstractC3853j0<Object>, InterfaceC3795a6<Object>> build();
    }

    @Override // kotlin.InterfaceC3860k0
    default <T> T a(AbstractC3853j0<T> abstractC3853j0) {
        return (T) C3895p0.b(this, abstractC3853j0);
    }

    @Override // c4.f
    f.a<AbstractC3853j0<Object>, InterfaceC3795a6<Object>> builder();

    InterfaceC3821e3 i(AbstractC3853j0<Object> key, InterfaceC3795a6<Object> value);
}
