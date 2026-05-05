package jg;

import androidx.view.d1;
import androidx.view.s0;
import com.adyen.threeds2.R;
import jg.a0;
import kotlin.Metadata;
import sf.b;

/* JADX INFO: compiled from: GooglePayViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0000\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001#B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R/\u0010!\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00198B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Ljg/b0;", "Landroidx/lifecycle/d1;", "Lef/x;", "Landroidx/lifecycle/s0;", "savedStateHandle", "<init>", "(Landroidx/lifecycle/s0;)V", "Ll30/j0;", "v", "()V", "b", "Landroidx/lifecycle/s0;", "x", "()Landroidx/lifecycle/s0;", "Lh70/g;", "Ljg/a0;", "c", "Lh70/g;", "eventChannel", "Li70/g;", "d", "Li70/g;", "t", "()Li70/g;", "eventsFlow", "", "<set-?>", "e", "Lef/y;", "u", "()Ljava/lang/Boolean;", "w", "(Ljava/lang/Boolean;)V", "isGooglePayStarted", "f", "a", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b0 extends d1 implements ef.x {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final s0 savedStateHandle;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final h70.g<a0> eventChannel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final i70.g<a0> eventsFlow;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ef.y isGooglePayStarted;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f42105g = {kotlin.jvm.internal.o0.f(new kotlin.jvm.internal.z(b0.class, "isGooglePayStarted", "isGooglePayStarted()Ljava/lang/Boolean;", 0))};

    public b0(s0 savedStateHandle) {
        kotlin.jvm.internal.s.i(savedStateHandle, "savedStateHandle");
        this.savedStateHandle = savedStateHandle;
        h70.g<a0> gVarA = pf.c.a();
        this.eventChannel = gVarA;
        this.eventsFlow = i70.i.S(gVarA);
        this.isGooglePayStarted = new ef.y("IS_GOOGLE_PAY_STARTED");
    }

    private final Boolean u() {
        return (Boolean) this.isGooglePayStarted.getValue(this, f42105g[0]);
    }

    private final void w(Boolean bool) {
        this.isGooglePayStarted.a(this, f42105g[0], bool);
    }

    public final i70.g<a0> t() {
        return this.eventsFlow;
    }

    public final void v() {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = b0.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onFragmentLoaded", null);
        }
        Boolean boolU = u();
        Boolean bool = Boolean.TRUE;
        if (kotlin.jvm.internal.s.e(boolU, bool)) {
            return;
        }
        w(bool);
        this.eventChannel.a(a0.a.f42102a);
    }

    @Override // ef.x
    /* JADX INFO: renamed from: x, reason: from getter */
    public s0 getSavedStateHandle() {
        return this.savedStateHandle;
    }
}
