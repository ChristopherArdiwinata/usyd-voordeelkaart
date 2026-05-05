package a3;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import n2.h0;
import n2.t1;
import n5.b2;
import r2.m;
import u5.g0;
import u5.i0;
import u5.l;

/* JADX INFO: compiled from: Selectable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010JQ\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\r*\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"La3/e;", "Ln2/h0;", "", "selected", "Lr2/m;", "interactionSource", "Ln2/t1;", "indicationNodeFactory", "useLocalIndication", "enabled", "Lu5/l;", "role", "Lkotlin/Function0;", "Ll30/j0;", "onClick", "<init>", "(ZLr2/m;Ln2/t1;ZZLu5/l;Lz30/a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Q3", "(ZLr2/m;Ln2/t1;ZZLu5/l;Lz30/a;)V", "Lu5/i0;", "q3", "(Lu5/i0;)V", "c2", "Z", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class e extends h0 {

    /* JADX INFO: renamed from: c2, reason: collision with root package name and from kotlin metadata */
    private boolean selected;

    public /* synthetic */ e(boolean z11, m mVar, t1 t1Var, boolean z12, boolean z13, l lVar, z30.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(z11, mVar, t1Var, z12, z13, lVar, aVar);
    }

    public final void Q3(boolean selected, m interactionSource, t1 indicationNodeFactory, boolean useLocalIndication, boolean enabled, l role, z30.a<j0> onClick) {
        if (this.selected != selected) {
            this.selected = selected;
            b2.b(this);
        }
        super.P3(interactionSource, indicationNodeFactory, useLocalIndication, enabled, null, role, onClick);
    }

    @Override // n2.d
    public void q3(i0 i0Var) {
        g0.q0(i0Var, this.selected);
    }

    private e(boolean z11, m mVar, t1 t1Var, boolean z12, boolean z13, l lVar, z30.a<j0> aVar) {
        super(mVar, t1Var, z12, z13, null, lVar, aVar, null);
        this.selected = z11;
    }
}
