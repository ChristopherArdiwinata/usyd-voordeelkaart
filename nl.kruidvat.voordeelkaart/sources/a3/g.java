package a3;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import n2.l1;
import n2.p1;
import n2.t1;
import o4.m;
import u5.l;
import z30.q;

/* JADX INFO: compiled from: Toggleable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aW\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lo4/m;", "", "value", "Lr2/m;", "interactionSource", "Ln2/l1;", "indication", "enabled", "Lu5/l;", "role", "Lkotlin/Function1;", "Ll30/j0;", "onValueChange", "a", "(Lo4/m;ZLr2/m;Ln2/l1;ZLu5/l;Lz30/l;)Lo4/m;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements q<m, InterfaceC3901q, Integer, m> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l1 f555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f556b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f557c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l f558d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.l f559e;

        public a(l1 l1Var, boolean z11, boolean z12, l lVar, z30.l lVar2) {
            this.f555a = l1Var;
            this.f556b = z11;
            this.f557c = z12;
            this.f558d = lVar;
            this.f559e = lVar2;
        }

        public final m a(m mVar, InterfaceC3901q interfaceC3901q, int i11) {
            interfaceC3901q.Y(-1525724089);
            if (C3804c0.m()) {
                C3804c0.q(-1525724089, i11, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:634)");
            }
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = r2.l.a();
                interfaceC3901q.w(objE);
            }
            r2.m mVar2 = (r2.m) objE;
            m mVarX = p1.e(m.INSTANCE, mVar2, this.f555a).x(new f(this.f556b, mVar2, null, false, this.f557c, this.f558d, this.f559e, null));
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.R();
            return mVarX;
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ m invoke(m mVar, InterfaceC3901q interfaceC3901q, Integer num) {
            return a(mVar, interfaceC3901q, num.intValue());
        }
    }

    public static final m a(m mVar, boolean z11, r2.m mVar2, l1 l1Var, boolean z12, l lVar, z30.l<? super Boolean, j0> lVar2) {
        return mVar.x(l1Var instanceof t1 ? new f(z11, mVar2, (t1) l1Var, false, z12, lVar, lVar2, null) : l1Var == null ? new f(z11, mVar2, null, false, z12, lVar, lVar2, null) : mVar2 != null ? p1.e(m.INSTANCE, mVar2, l1Var).x(new f(z11, mVar2, null, false, z12, lVar, lVar2, null)) : o4.k.c(m.INSTANCE, null, new a(l1Var, z11, z12, lVar, lVar2), 1, null));
    }
}
