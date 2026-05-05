package l9;

import com.adyen.threeds2.R;
import java.util.Iterator;
import kotlin.Metadata;
import l9.w;

/* JADX INFO: compiled from: MutableCombinedLoadStateCollection.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00072\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ+\u0010\u000e\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0014\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0010¢\u0006\u0004\b\u001f\u0010 R&\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\u00040!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001c\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001f\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050)8\u0006¢\u0006\f\n\u0004\b\u0014\u0010*\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Ll9/d0;", "", "<init>", "()V", "Lkotlin/Function1;", "Ll9/i;", "computeNewState", "Ll30/j0;", "e", "(Lz30/l;)V", "previousState", "Ll9/x;", "newSource", "newRemote", "d", "(Ll9/i;Ll9/x;Ll9/x;)Ll9/i;", "Ll9/w;", "sourceRefreshState", "sourceState", "remoteState", "c", "(Ll9/w;Ll9/w;Ll9/w;Ll9/w;)Ll9/w;", "sourceLoadStates", "remoteLoadStates", "g", "(Ll9/x;Ll9/x;)V", "Ll9/y;", "type", "", "remote", "state", "h", "(Ll9/y;ZLl9/w;)V", "Ln9/a;", "a", "Ln9/a;", "listeners", "Li70/b0;", "b", "Li70/b0;", "_stateFlow", "Li70/p0;", "Li70/p0;", "f", "()Li70/p0;", "stateFlow", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final n9.a<z30.l<CombinedLoadStates, l30.j0>> listeners = new n9.a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<CombinedLoadStates> _stateFlow;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<CombinedLoadStates> stateFlow;

    public d0() {
        i70.b0<CombinedLoadStates> b0VarA = i70.r0.a(null);
        this._stateFlow = b0VarA;
        this.stateFlow = i70.i.b(b0VarA);
    }

    private final w c(w previousState, w sourceRefreshState, w sourceState, w remoteState) {
        return remoteState == null ? sourceState : previousState instanceof w.Loading ? (((sourceRefreshState instanceof w.NotLoading) && (remoteState instanceof w.NotLoading)) || (remoteState instanceof w.Error)) ? remoteState : previousState : remoteState;
    }

    private final CombinedLoadStates d(CombinedLoadStates previousState, LoadStates newSource, LoadStates newRemote) {
        w wVarB;
        w wVarB2;
        w wVarB3;
        if (previousState == null || (wVarB = previousState.getRefresh()) == null) {
            wVarB = w.NotLoading.INSTANCE.b();
        }
        w wVarC = c(wVarB, newSource.getRefresh(), newSource.getRefresh(), newRemote != null ? newRemote.getRefresh() : null);
        if (previousState == null || (wVarB2 = previousState.getPrepend()) == null) {
            wVarB2 = w.NotLoading.INSTANCE.b();
        }
        w wVarC2 = c(wVarB2, newSource.getRefresh(), newSource.getPrepend(), newRemote != null ? newRemote.getPrepend() : null);
        if (previousState == null || (wVarB3 = previousState.getAppend()) == null) {
            wVarB3 = w.NotLoading.INSTANCE.b();
        }
        return new CombinedLoadStates(wVarC, wVarC2, c(wVarB3, newSource.getRefresh(), newSource.getAppend(), newRemote != null ? newRemote.getAppend() : null), newSource, newRemote);
    }

    private final void e(z30.l<? super CombinedLoadStates, CombinedLoadStates> computeNewState) {
        CombinedLoadStates value;
        CombinedLoadStates combinedLoadStatesInvoke;
        i70.b0<CombinedLoadStates> b0Var = this._stateFlow;
        do {
            value = b0Var.getValue();
            CombinedLoadStates combinedLoadStates = value;
            combinedLoadStatesInvoke = computeNewState.invoke(combinedLoadStates);
            if (kotlin.jvm.internal.s.e(combinedLoadStates, combinedLoadStatesInvoke)) {
                return;
            }
        } while (!b0Var.d(value, combinedLoadStatesInvoke));
        if (combinedLoadStatesInvoke != null) {
            Iterator<z30.l<CombinedLoadStates, l30.j0>> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().invoke(combinedLoadStatesInvoke);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CombinedLoadStates i(d0 d0Var, LoadStates loadStates, LoadStates loadStates2, CombinedLoadStates combinedLoadStates) {
        return d0Var.d(combinedLoadStates, loadStates, loadStates2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CombinedLoadStates j(boolean z11, y yVar, w wVar, d0 d0Var, CombinedLoadStates combinedLoadStates) {
        LoadStates loadStatesA;
        if (combinedLoadStates == null || (loadStatesA = combinedLoadStates.getSource()) == null) {
            loadStatesA = LoadStates.INSTANCE.a();
        }
        LoadStates mediator = combinedLoadStates != null ? combinedLoadStates.getMediator() : null;
        if (z11) {
            mediator = LoadStates.INSTANCE.a().i(yVar, wVar);
        } else {
            loadStatesA = loadStatesA.i(yVar, wVar);
        }
        return d0Var.d(combinedLoadStates, loadStatesA, mediator);
    }

    public final i70.p0<CombinedLoadStates> f() {
        return this.stateFlow;
    }

    public final void g(final LoadStates sourceLoadStates, final LoadStates remoteLoadStates) {
        kotlin.jvm.internal.s.i(sourceLoadStates, "sourceLoadStates");
        e(new z30.l() { // from class: l9.c0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return d0.i(this.f46458a, sourceLoadStates, remoteLoadStates, (CombinedLoadStates) obj);
            }
        });
    }

    public final void h(final y type, final boolean remote, final w state) {
        kotlin.jvm.internal.s.i(type, "type");
        kotlin.jvm.internal.s.i(state, "state");
        e(new z30.l() { // from class: l9.b0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return d0.j(remote, type, state, this, (CombinedLoadStates) obj);
            }
        });
    }
}
