package w3;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import o4.m;

/* JADX INFO: compiled from: ChildParentSemantics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0005*\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fR.\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\b¨\u0006\u0012"}, d2 = {"Lw3/t0;", "Lo4/m$c;", "Ln5/a2;", "Lkotlin/Function1;", "Lu5/i0;", "Ll30/j0;", "properties", "<init>", "(Lz30/l;)V", "s2", "(Lu5/i0;)V", "J2", "()V", "p", "Lz30/l;", "getProperties", "()Lz30/l;", "d3", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t0 extends m.c implements n5.a2 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super u5.i0, l30.j0> properties;

    public t0(z30.l<? super u5.i0, l30.j0> lVar) {
        this.properties = lVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b3(u5.i0 i0Var, n5.i2 i2Var) {
        kotlin.jvm.internal.s.g(i2Var, "null cannot be cast to non-null type androidx.compose.material3.internal.ParentSemanticsNode");
        ((u1) i2Var).Z2(i0Var);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c3(n5.i2 i2Var) {
        kotlin.jvm.internal.s.g(i2Var, "null cannot be cast to non-null type androidx.compose.material3.internal.ParentSemanticsNode");
        ((u1) i2Var).a3();
        return false;
    }

    @Override // o4.m.c
    public void J2() {
        super.J2();
        n5.j2.c(this, w1.f82806a, new z30.l() { // from class: w3.s0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(t0.c3((n5.i2) obj));
            }
        });
    }

    public final void d3(z30.l<? super u5.i0, l30.j0> lVar) {
        this.properties = lVar;
    }

    @Override // n5.a2
    public void s2(final u5.i0 i0Var) {
        n5.j2.c(this, w1.f82806a, new z30.l() { // from class: w3.r0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(t0.b3(i0Var, (n5.i2) obj));
            }
        });
        this.properties.invoke(i0Var);
    }
}
