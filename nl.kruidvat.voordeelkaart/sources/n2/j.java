package n2;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import v4.e4;
import v4.x3;

/* JADX INFO: compiled from: Background.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a/\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lo4/m;", "Lv4/r1;", "color", "Lv4/e4;", "shape", "c", "(Lo4/m;JLv4/e4;)Lo4/m;", "Lv4/j1;", "brush", "", "alpha", "a", "(Lo4/m;Lv4/j1;Lv4/e4;F)Lo4/m;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a2;)V"}, k = 3, mv = {2, 0, 0})
    public static final class a extends kotlin.jvm.internal.u implements z30.l<androidx.compose.ui.platform.a2, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f50666b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ v4.j1 f50667c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e4 f50668d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f11, v4.j1 j1Var, e4 e4Var) {
            super(1);
            this.f50666b = f11;
            this.f50667c = j1Var;
            this.f50668d = e4Var;
        }

        public final void a(androidx.compose.ui.platform.a2 a2Var) {
            a2Var.b("background");
            a2Var.getProperties().b("alpha", Float.valueOf(this.f50666b));
            a2Var.getProperties().b("brush", this.f50667c);
            a2Var.getProperties().b("shape", this.f50668d);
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
        final /* synthetic */ long f50669b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e4 f50670c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j11, e4 e4Var) {
            super(1);
            this.f50669b = j11;
            this.f50670c = e4Var;
        }

        public final void a(androidx.compose.ui.platform.a2 a2Var) {
            a2Var.b("background");
            a2Var.c(v4.r1.j(this.f50669b));
            a2Var.getProperties().b("color", v4.r1.j(this.f50669b));
            a2Var.getProperties().b("shape", this.f50670c);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(androidx.compose.ui.platform.a2 a2Var) {
            a(a2Var);
            return l30.j0.f45804a;
        }
    }

    public static final o4.m a(o4.m mVar, v4.j1 j1Var, e4 e4Var, float f11) {
        return mVar.x(new i(0L, j1Var, f11, e4Var, androidx.compose.ui.platform.y1.b() ? new a(f11, j1Var, e4Var) : androidx.compose.ui.platform.y1.a(), 1, null));
    }

    public static /* synthetic */ o4.m b(o4.m mVar, v4.j1 j1Var, e4 e4Var, float f11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            e4Var = x3.a();
        }
        if ((i11 & 4) != 0) {
            f11 = 1.0f;
        }
        return a(mVar, j1Var, e4Var, f11);
    }

    public static final o4.m c(o4.m mVar, long j11, e4 e4Var) {
        return mVar.x(new i(j11, null, 1.0f, e4Var, androidx.compose.ui.platform.y1.b() ? new b(j11, e4Var) : androidx.compose.ui.platform.y1.a(), 2, null));
    }

    public static /* synthetic */ o4.m d(o4.m mVar, long j11, e4 e4Var, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            e4Var = x3.a();
        }
        return c(mVar, j11, e4Var);
    }
}
