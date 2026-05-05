package t2;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import o4.m;

/* JADX INFO: compiled from: WindowInsetsPadding.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\b!\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0004R$\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u001c\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lt2/v1;", "Lo4/m$c;", "Ln5/i2;", "<init>", "()V", "Lt2/o4;", "ancestorConsumedInsets", "Ll30/j0;", "i3", "(Lt2/o4;)V", "f3", "b3", "(Lt2/o4;)Lt2/o4;", "I2", "J2", "K2", "e3", "value", "p", "Lt2/o4;", "c3", "()Lt2/o4;", "q", "d3", "consumedInsets", "", "U", "()Ljava/lang/Object;", "traverseKey", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class v1 extends m.c implements n5.i2 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private o4 ancestorConsumedInsets = r4.a();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private o4 consumedInsets = r4.a();

    private final void f3() {
        n5.j2.e(this, U(), new z30.l() { // from class: t2.t1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return v1.g3(this.f70793a, (n5.i2) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n5.h2 g3(v1 v1Var, n5.i2 i2Var) {
        kotlin.jvm.internal.s.g(i2Var, "null cannot be cast to non-null type androidx.compose.foundation.layout.InsetsConsumingModifierNode");
        ((v1) i2Var).i3(v1Var.consumedInsets);
        return n5.h2.SkipSubtreeAndContinueTraversal;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h3(v1 v1Var, n5.i2 i2Var) {
        kotlin.jvm.internal.s.g(i2Var, "null cannot be cast to non-null type androidx.compose.foundation.layout.InsetsConsumingModifierNode");
        v1Var.ancestorConsumedInsets = ((v1) i2Var).consumedInsets;
        return false;
    }

    private final void i3(o4 ancestorConsumedInsets) {
        if (kotlin.jvm.internal.s.e(this.ancestorConsumedInsets, ancestorConsumedInsets)) {
            return;
        }
        this.ancestorConsumedInsets = ancestorConsumedInsets;
        e3();
    }

    @Override // o4.m.c
    public void I2() {
        n5.j2.c(this, U(), new z30.l() { // from class: t2.u1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(v1.h3(this.f70806a, (n5.i2) obj));
            }
        });
        e3();
        super.I2();
    }

    @Override // o4.m.c
    public void J2() {
        this.consumedInsets = this.ancestorConsumedInsets;
        f3();
        super.J2();
    }

    @Override // o4.m.c
    public void K2() {
        super.K2();
        this.ancestorConsumedInsets = r4.a();
    }

    @Override // n5.i2
    public Object U() {
        return "androidx.compose.foundation.layout.ConsumedInsetsProvider";
    }

    public abstract o4 b3(o4 ancestorConsumedInsets);

    /* JADX INFO: renamed from: c3, reason: from getter */
    public final o4 getAncestorConsumedInsets() {
        return this.ancestorConsumedInsets;
    }

    /* JADX INFO: renamed from: d3, reason: from getter */
    public final o4 getConsumedInsets() {
        return this.consumedInsets;
    }

    public void e3() {
        this.consumedInsets = b3(this.ancestorConsumedInsets);
        f3();
    }
}
