package n2;

import com.adyen.threeds2.R;
import kotlin.AbstractC3870l3;
import kotlin.C3804c0;
import kotlin.C3881n0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: Indication.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a#\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006\"\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lo4/m;", "Lr2/k;", "interactionSource", "Ln2/l1;", "indication", "e", "(Lo4/m;Lr2/k;Ln2/l1;)Lo4/m;", "Lz3/l3;", "a", "Lz3/l3;", "d", "()Lz3/l3;", "LocalIndication", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC3870l3<l1> f50744a = C3881n0.h(null, new z30.a() { // from class: n2.n1
        @Override // z30.a
        public final Object invoke() {
            return p1.c();
        }
    }, 1, null);

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a2;)V"}, k = 3, mv = {2, 0, 0})
    public static final class a extends kotlin.jvm.internal.u implements z30.l<androidx.compose.ui.platform.a2, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r2.k f50745b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l1 f50746c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(r2.k kVar, l1 l1Var) {
            super(1);
            this.f50745b = kVar;
            this.f50746c = l1Var;
        }

        public final void a(androidx.compose.ui.platform.a2 a2Var) {
            a2Var.b("indication");
            a2Var.getProperties().b("interactionSource", this.f50745b);
            a2Var.getProperties().b("indication", this.f50746c);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(androidx.compose.ui.platform.a2 a2Var) {
            a(a2Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l1 c() {
        return r0.f50772a;
    }

    public static final AbstractC3870l3<l1> d() {
        return f50744a;
    }

    public static final o4.m e(o4.m mVar, final r2.k kVar, final l1 l1Var) {
        if (l1Var == null) {
            return mVar;
        }
        if (l1Var instanceof t1) {
            return mVar.x(new r1(kVar, (t1) l1Var));
        }
        return o4.k.b(mVar, androidx.compose.ui.platform.y1.b() ? new a(kVar, l1Var) : androidx.compose.ui.platform.y1.a(), new z30.q() { // from class: n2.o1
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return p1.f(l1Var, kVar, (o4.m) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o4.m f(l1 l1Var, r2.k kVar, o4.m mVar, InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.Y(-353972293);
        if (C3804c0.m()) {
            C3804c0.q(-353972293, i11, -1, "androidx.compose.foundation.indication.<anonymous> (Indication.kt:176)");
        }
        m1 m1VarB = l1Var.b(kVar, interfaceC3901q, 0);
        boolean zX = interfaceC3901q.X(m1VarB);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new q1(m1VarB);
            interfaceC3901q.w(objE);
        }
        q1 q1Var = (q1) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return q1Var;
    }
}
