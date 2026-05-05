package xd;

import com.adyen.threeds2.R;
import ef.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import ne.CardComponentState;

/* JADX INFO: compiled from: BcmcComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B3\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0010\u0010\u000b\u001a\f\u0012\b\u0012\u00060\tj\u0002`\n0\b¢\u0006\u0004\b\f\u0010\rR$\u0010\u000b\u001a\f\u0012\b\u0012\u00060\tj\u0002`\n0\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lxd/a;", "Lne/c;", "Lte/c;", "cardDelegate", "Ldd/c;", "genericActionDelegate", "Lbd/c;", "actionHandlingComponent", "Lef/l;", "Lne/d;", "Lcom/adyen/checkout/bcmc/BcmcComponentState;", "componentEventHandler", "<init>", "(Lte/c;Ldd/c;Lbd/c;Lef/l;)V", "j", "Lef/l;", "C", "()Lef/l;", "k", "a", "bcmc_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends ne.c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final yd.a f87170l = new yd.a(null, null, null, 7, null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final List<String> f87171m = u.e("bcmc");

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final l<CardComponentState> componentEventHandler;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(te.c cardDelegate, dd.c genericActionDelegate, bd.c actionHandlingComponent, l<CardComponentState> componentEventHandler) {
        super(cardDelegate, genericActionDelegate, actionHandlingComponent, componentEventHandler);
        s.i(cardDelegate, "cardDelegate");
        s.i(genericActionDelegate, "genericActionDelegate");
        s.i(actionHandlingComponent, "actionHandlingComponent");
        s.i(componentEventHandler, "componentEventHandler");
        this.componentEventHandler = componentEventHandler;
    }

    public final l<CardComponentState> C() {
        return this.componentEventHandler;
    }
}
