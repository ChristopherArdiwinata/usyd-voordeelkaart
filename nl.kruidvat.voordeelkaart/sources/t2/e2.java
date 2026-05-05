package t2;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: Intrinsic.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lo4/m;", "Lt2/g2;", "intrinsicSize", "b", "(Lo4/m;Lt2/g2;)Lo4/m;", "a", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e2 {

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a2;)V"}, k = 3, mv = {2, 0, 0})
    public static final class a extends kotlin.jvm.internal.u implements z30.l<androidx.compose.ui.platform.a2, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2 f70548b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(g2 g2Var) {
            super(1);
            this.f70548b = g2Var;
        }

        public final void a(androidx.compose.ui.platform.a2 a2Var) {
            a2Var.b(OTUXParamsKeys.OT_UX_HEIGHT);
            a2Var.getProperties().b("intrinsicSize", this.f70548b);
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

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2 f70549b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(g2 g2Var) {
            super(1);
            this.f70549b = g2Var;
        }

        public final void a(androidx.compose.ui.platform.a2 a2Var) {
            a2Var.b(OTUXParamsKeys.OT_UX_WIDTH);
            a2Var.getProperties().b("intrinsicSize", this.f70549b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(androidx.compose.ui.platform.a2 a2Var) {
            a(a2Var);
            return l30.j0.f45804a;
        }
    }

    public static final o4.m a(o4.m mVar, g2 g2Var) {
        return mVar.x(new c2(g2Var, true, androidx.compose.ui.platform.y1.b() ? new a(g2Var) : androidx.compose.ui.platform.y1.a()));
    }

    public static final o4.m b(o4.m mVar, g2 g2Var) {
        return mVar.x(new j2(g2Var, true, androidx.compose.ui.platform.y1.b() ? new b(g2Var) : androidx.compose.ui.platform.y1.a()));
    }
}
