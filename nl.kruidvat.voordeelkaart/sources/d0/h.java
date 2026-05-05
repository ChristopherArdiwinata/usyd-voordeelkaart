package d0;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.view.C1366i0;
import androidx.view.e0;
import com.adyen.threeds2.R;
import kotlin.AbstractC3870l3;
import kotlin.C3804c0;
import kotlin.C3881n0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.u;

/* JADX INFO: compiled from: BackHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u00058G¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Ld0/h;", "", "<init>", "()V", "Lz3/l3;", "Landroidx/activity/e0;", "b", "Lz3/l3;", "LocalOnBackPressedDispatcherOwner", "a", "(Lz3/q;I)Landroidx/activity/e0;", "current", "activity-compose_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f22955a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final AbstractC3870l3<e0> LocalOnBackPressedDispatcherOwner = C3881n0.h(null, a.f22957b, 1, null);

    /* JADX INFO: compiled from: BackHandler.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/activity/e0;", "a", "()Landroidx/activity/e0;"}, k = 3, mv = {1, 8, 0})
    static final class a extends u implements z30.a<e0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f22957b = new a();

        a() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e0 invoke() {
            return null;
        }
    }

    private h() {
    }

    public final e0 a(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-2068013981, i11, -1, "androidx.activity.compose.LocalOnBackPressedDispatcherOwner.<get-current> (BackHandler.kt:50)");
        }
        e0 e0VarA = (e0) interfaceC3901q.Q(LocalOnBackPressedDispatcherOwner);
        if (e0VarA == null) {
            interfaceC3901q.Y(544166745);
            e0VarA = C1366i0.a((View) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.h()));
            interfaceC3901q.R();
        } else {
            interfaceC3901q.Y(544164296);
            interfaceC3901q.R();
        }
        if (e0VarA == null) {
            interfaceC3901q.Y(544168748);
            Object baseContext = (Context) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d());
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof e0) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            e0VarA = (e0) baseContext;
            interfaceC3901q.R();
        } else {
            interfaceC3901q.Y(544164377);
            interfaceC3901q.R();
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return e0VarA;
    }
}
