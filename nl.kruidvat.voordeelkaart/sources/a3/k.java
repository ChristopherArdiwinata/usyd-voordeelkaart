package a3;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import n2.h0;
import n2.t1;
import n5.b2;
import p4.a0;
import p4.v;
import p4.z;
import r2.m;
import u5.g0;
import u5.i0;
import z30.l;

/* JADX INFO: compiled from: Toggleable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010JW\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\r*\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\"\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"La3/k;", "Ln2/h0;", "", "value", "Lr2/m;", "interactionSource", "Ln2/t1;", "indicationNodeFactory", "useLocalIndication", "enabled", "Lu5/l;", "role", "Lkotlin/Function1;", "Ll30/j0;", "onValueChange", "<init>", "(ZLr2/m;Ln2/t1;ZZLu5/l;Lz30/l;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "W3", "(ZLr2/m;Ln2/t1;ZZLu5/l;Lz30/l;)V", "Lu5/i0;", "q3", "(Lu5/i0;)V", "c2", "Z", "d2", "Lz30/l;", "Lkotlin/Function0;", "e2", "Lz30/a;", "get_onClick", "()Lz30/a;", "_onClick", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class k extends h0 {

    /* JADX INFO: renamed from: c2, reason: collision with root package name and from kotlin metadata */
    private boolean value;

    /* JADX INFO: renamed from: d2, reason: collision with root package name and from kotlin metadata */
    private l<? super Boolean, j0> onValueChange;

    /* JADX INFO: renamed from: e2, reason: collision with root package name and from kotlin metadata */
    private final z30.a<j0> _onClick;

    public /* synthetic */ k(boolean z11, m mVar, t1 t1Var, boolean z12, boolean z13, u5.l lVar, l lVar2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z11, mVar, t1Var, z12, z13, lVar, lVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 T3(l lVar, boolean z11) {
        lVar.invoke(Boolean.valueOf(!z11));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 U3(k kVar) {
        kVar.onValueChange.invoke(Boolean.valueOf(!kVar.value));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean V3(i0 i0Var, z zVar) {
        Boolean boolB = zVar.b();
        if (boolB == null) {
            return false;
        }
        g0.D0(i0Var, w5.b.a(boolB.booleanValue()));
        return true;
    }

    public final void W3(boolean value, m interactionSource, t1 indicationNodeFactory, boolean useLocalIndication, boolean enabled, u5.l role, l<? super Boolean, j0> onValueChange) {
        if (this.value != value) {
            this.value = value;
            b2.b(this);
        }
        this.onValueChange = onValueChange;
        super.P3(interactionSource, indicationNodeFactory, useLocalIndication, enabled, null, role, this._onClick);
    }

    @Override // n2.d
    public void q3(final i0 i0Var) {
        g0.D0(i0Var, w5.b.a(this.value));
        g0.a0(i0Var, v.INSTANCE.b());
        z zVarA = a0.a(z.INSTANCE, this.value);
        if (zVarA != null) {
            g0.g0(i0Var, zVarA);
        }
        g0.z(i0Var, null, new l() { // from class: a3.h
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(k.V3(i0Var, (z) obj));
            }
        }, 1, null);
    }

    private k(final boolean z11, m mVar, t1 t1Var, boolean z12, boolean z13, u5.l lVar, final l<? super Boolean, j0> lVar2) {
        super(mVar, t1Var, z12, z13, null, lVar, new z30.a() { // from class: a3.i
            @Override // z30.a
            public final Object invoke() {
                return k.T3(lVar2, z11);
            }
        }, null);
        this.value = z11;
        this.onValueChange = lVar2;
        this._onClick = new z30.a() { // from class: a3.j
            @Override // z30.a
            public final Object invoke() {
                return k.U3(this.f563a);
            }
        };
    }
}
