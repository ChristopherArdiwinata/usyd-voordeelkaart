package kotlin;

import com.adyen.threeds2.R;
import f2.o;
import java.util.List;
import kotlin.C2385d2;
import kotlin.Metadata;
import kotlin.collections.u;
import x60.r;

/* JADX INFO: renamed from: l5.i2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SubcomposeLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\f8VX\u0096\u0004¢\u0006\f\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Ll5/i2;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "Lf2/o;", "operations", "", "slotId", "", "cause", "<init>", "(Lf2/o;Ljava/lang/Object;Ljava/lang/Throwable;)V", "", "", "a", "()Ljava/util/List;", "Lf2/o;", "b", "Ljava/lang/Object;", "getMessage", "()Ljava/lang/String;", "getMessage$annotations", "()V", "message", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2405i2 extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final o operations;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Object slotId;

    public C2405i2(o oVar, Object obj, Throwable th2) {
        super(th2);
        this.operations = oVar;
        this.slotId = obj;
    }

    private final List<String> a() {
        String str;
        List listC = u.c();
        for (int i11 = this.operations._size - 1; i11 >= 0; i11 += -1) {
            int iE = this.operations.e(i11);
            int iS = C2385d2.s(iE);
            C2385d2.Companion companion = C2385d2.INSTANCE;
            if (C2385d2.t(iS, companion.b())) {
                str = "CancelPausedPrecomposition";
            } else if (C2385d2.t(iS, companion.h())) {
                str = "ReuseForceSyncDeactivation";
            } else if (C2385d2.t(iS, companion.i())) {
                str = "ReuseScheduleOutOfFrameDeactivation";
            } else if (C2385d2.t(iS, companion.j())) {
                str = "ReuseSyncDeactivation";
            } else if (C2385d2.t(iS, companion.g())) {
                str = "ReuseDeactivationViaHost";
            } else if (C2385d2.t(iS, companion.r())) {
                str = "TookFromPrecomposeMap";
            } else if (C2385d2.t(iS, companion.n())) {
                str = "Subcompose";
            } else if (C2385d2.t(iS, companion.p())) {
                str = "SubcomposeNew";
            } else if (C2385d2.t(iS, companion.q())) {
                str = "SubcomposePausable";
            } else if (C2385d2.t(iS, companion.o())) {
                str = "SubcomposeForceReuse";
            } else if (C2385d2.t(iS, companion.c())) {
                str = "DeactivateOutOfFrame";
            } else if (C2385d2.t(iS, companion.d())) {
                str = "DeactivateOutOfFrameCancelled";
            } else if (C2385d2.t(iS, companion.l())) {
                str = "SlotToReusedFromOnDeactivate";
            } else if (C2385d2.t(iS, companion.m())) {
                str = "SlotToReusedFromOnReuse";
            } else if (C2385d2.t(iS, companion.k())) {
                str = "Reused";
            } else if (C2385d2.t(iS, companion.f())) {
                str = "ResumePaused";
            } else if (C2385d2.t(iS, companion.e())) {
                str = "PausePaused";
            } else if (C2385d2.t(iS, companion.a())) {
                str = "ApplyPaused";
            } else {
                str = "Unexpected " + iE;
            }
            listC.add(i11 + ": " + str);
        }
        return u.a(listC);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return r.p("\n            |slotid=" + this.slotId + ". Last operations:\n            |" + u.C0(a(), "\n", null, null, 0, null, null, 62, null) + "\n            ", null, 1, null);
    }
}
