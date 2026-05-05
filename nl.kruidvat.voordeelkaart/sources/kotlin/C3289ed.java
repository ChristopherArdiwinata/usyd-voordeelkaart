package kotlin;

import androidx.compose.ui.window.u;
import com.adyen.threeds2.R;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import z30.a;

/* JADX INFO: renamed from: v3.ed, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Tooltip.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003*\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rR\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u0012\u0010\r¨\u0006\u0013"}, d2 = {"Lv3/ed;", "Lv3/dd;", "Lkotlin/Function0;", "Ll5/a0;", "getAnchorBounds", "Landroidx/compose/ui/window/u;", "positionProvider", "<init>", "(Lz30/a;Landroidx/compose/ui/window/u;)V", "Ll5/x0;", "b", "(Ll5/x0;)Ll5/a0;", "a", "()Landroidx/compose/ui/window/u;", "Lz30/a;", "getGetAnchorBounds", "()Lz30/a;", "Landroidx/compose/ui/window/u;", "getPositionProvider", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3289ed implements InterfaceC3274dd {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final a<InterfaceC2371a0> getAnchorBounds;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final u positionProvider;

    /* JADX WARN: Multi-variable type inference failed */
    public C3289ed(a<? extends InterfaceC2371a0> aVar, u uVar) {
        this.getAnchorBounds = aVar;
        this.positionProvider = uVar;
    }

    @Override // kotlin.InterfaceC3274dd
    /* JADX INFO: renamed from: a, reason: from getter */
    public u getPositionProvider() {
        return this.positionProvider;
    }

    @Override // kotlin.InterfaceC3274dd
    public InterfaceC2371a0 b(InterfaceC2461x0 interfaceC2461x0) {
        return this.getAnchorBounds.invoke();
    }
}
