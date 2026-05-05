package t2;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: Box.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0004*\u00020\u0004H\u0017¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lt2/y;", "Lt2/x;", "<init>", "()V", "Lo4/m;", "Lo4/e;", "alignment", "j", "(Lo4/m;Lo4/e;)Lo4/m;", "g", "(Lo4/m;)Lo4/m;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f70889a = new y();

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a2;)V"}, k = 3, mv = {2, 0, 0})
    public static final class a extends kotlin.jvm.internal.u implements z30.l<androidx.compose.ui.platform.a2, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o4.e f70890b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(o4.e eVar) {
            super(1);
            this.f70890b = eVar;
        }

        public final void a(androidx.compose.ui.platform.a2 a2Var) {
            a2Var.b("align");
            a2Var.c(this.f70890b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(androidx.compose.ui.platform.a2 a2Var) {
            a(a2Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a2;)V"}, k = 3, mv = {2, 0, 0})
    public static final class b extends kotlin.jvm.internal.u implements z30.l<androidx.compose.ui.platform.a2, l30.j0> {
        public b() {
            super(1);
        }

        public final void a(androidx.compose.ui.platform.a2 a2Var) {
            a2Var.b("matchParentSize");
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(androidx.compose.ui.platform.a2 a2Var) {
            a(a2Var);
            return l30.j0.f45804a;
        }
    }

    private y() {
    }

    @Override // t2.x
    public o4.m g(o4.m mVar) {
        return mVar.x(new o(o4.e.INSTANCE.e(), true, androidx.compose.ui.platform.y1.b() ? new b() : androidx.compose.ui.platform.y1.a()));
    }

    @Override // t2.x
    public o4.m j(o4.m mVar, o4.e eVar) {
        return mVar.x(new o(eVar, false, androidx.compose.ui.platform.y1.b() ? new a(eVar) : androidx.compose.ui.platform.y1.a()));
    }
}
