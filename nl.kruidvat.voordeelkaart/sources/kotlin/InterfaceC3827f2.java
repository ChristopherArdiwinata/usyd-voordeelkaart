package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: renamed from: z3.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SnapshotFloatState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\bg\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002R$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00038W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\f\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lz3/f2;", "Lz3/h1;", "Lz3/i2;", "", "value", "getValue", "()Ljava/lang/Float;", "A", "(F)V", "a", "()F", "J", "floatValue", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface InterfaceC3827f2 extends InterfaceC3840h1, InterfaceC3848i2<Float> {
    default void A(float f11) {
        J(f11);
    }

    void J(float f11);

    @Override // kotlin.InterfaceC3840h1
    float a();

    @Override // kotlin.InterfaceC3848i2
    /* bridge */ /* synthetic */ default void setValue(Float f11) {
        A(f11.floatValue());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.InterfaceC3928t5
    default Float getValue() {
        return Float.valueOf(a());
    }
}
