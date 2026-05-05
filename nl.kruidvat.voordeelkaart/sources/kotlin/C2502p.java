package kotlin;

import android.os.Handler;
import android.os.Looper;
import androidx.compose.runtime.snapshots.k;
import androidx.constraintlayout.core.parser.CLParsingException;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.C2502p;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC3836g4;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import z30.l;

/* JADX INFO: renamed from: o6.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConstraintLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001dR\"\u0010$\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001c\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Lo6/p;", "Lo6/o;", "Lz3/g4;", "Lo6/l;", "scope", "<init>", "(Lo6/l;)V", "Lo6/c0;", "state", "", "Ll5/u0;", "measurables", "Ll30/j0;", "b", "(Lo6/c0;Ljava/util/List;)V", "", "a", "(Ljava/util/List;)Z", "c", "()V", "h", "d", "Lo6/l;", "i", "()Lo6/l;", "Landroid/os/Handler;", "Landroid/os/Handler;", "handler", "Landroidx/compose/runtime/snapshots/k;", "Landroidx/compose/runtime/snapshots/k;", "observer", "Z", "getKnownDirty", "()Z", "j", "(Z)V", "knownDirty", "Lkotlin/Function1;", "e", "Lz30/l;", "onCommitAffectingConstrainLambdas", "", "Lo6/k;", "f", "Ljava/util/List;", "previousDatas", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2502p implements InterfaceC2501o, InterfaceC3836g4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C2498l scope;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Handler handler;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final k observer = new k(new Function0());

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean knownDirty = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final l<j0, j0> onCommitAffectingConstrainLambdas = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final List<C2497k> previousDatas = new ArrayList();

    /* JADX INFO: renamed from: o6.p$a */
    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {1, 8, 0})
    static final class a extends u implements z30.a<j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<InterfaceC2451u0> f56777b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f56778c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C2486c0 f56779d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(List<? extends InterfaceC2451u0> list, C2502p c2502p, C2486c0 c2486c0) {
            super(0);
            this.f56777b = list;
            this.f56778c = c2502p;
            this.f56779d = c2486c0;
        }

        public final void a() throws CLParsingException {
            List<InterfaceC2451u0> list = this.f56777b;
            C2502p c2502p = this.f56778c;
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                Object parentData = list.get(i11).getParentData();
                C2497k c2497k = parentData instanceof C2497k ? (C2497k) parentData : null;
                if (c2497k != null) {
                    C2491f ref = c2497k.getRef();
                    c2497k.a().invoke(new C2489e(ref.getId(), c2502p.getScope().b(ref)));
                }
                c2502p.previousDatas.add(c2497k);
            }
            this.f56778c.getScope().a(this.f56779d);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() throws CLParsingException {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: o6.p$b, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/Function0;", "Ll30/j0;", "it", "b", "(Lz30/a;)V"}, k = 3, mv = {1, 8, 0})
    static final class Function0 extends u implements l<z30.a<? extends j0>, j0> {
        Function0() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(z30.a aVar) {
            aVar.invoke();
        }

        public final void b(final z30.a<j0> aVar) {
            if (s.e(Looper.myLooper(), Looper.getMainLooper())) {
                aVar.invoke();
                return;
            }
            Handler handler = C2502p.this.handler;
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
                C2502p.this.handler = handler;
            }
            handler.post(new Runnable() { // from class: o6.q
                @Override // java.lang.Runnable
                public final void run() {
                    C2502p.Function0.c(aVar);
                }
            });
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(z30.a<? extends j0> aVar) {
            b(aVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: o6.p$c */
    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll30/j0;", "<anonymous parameter 0>", "a", "(Ll30/j0;)V"}, k = 3, mv = {1, 8, 0})
    static final class c extends u implements l<j0, j0> {
        c() {
            super(1);
        }

        public final void a(j0 j0Var) {
            C2502p.this.j(true);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(j0 j0Var) {
            a(j0Var);
            return j0.f45804a;
        }
    }

    public C2502p(C2498l c2498l) {
        this.scope = c2498l;
    }

    @Override // kotlin.InterfaceC2501o
    public boolean a(List<? extends InterfaceC2451u0> measurables) {
        if (this.knownDirty || measurables.size() != this.previousDatas.size()) {
            return true;
        }
        int size = measurables.size();
        for (int i11 = 0; i11 < size; i11++) {
            Object parentData = measurables.get(i11).getParentData();
            if (!s.e(parentData instanceof C2497k ? (C2497k) parentData : null, this.previousDatas.get(i11))) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.InterfaceC2501o
    public void b(C2486c0 state, List<? extends InterfaceC2451u0> measurables) {
        this.previousDatas.clear();
        this.observer.k(j0.f45804a, this.onCommitAffectingConstrainLambdas, new a(measurables, this, state));
        this.knownDirty = false;
    }

    @Override // kotlin.InterfaceC3836g4
    public void c() {
        this.observer.q();
    }

    @Override // kotlin.InterfaceC3836g4
    public void h() {
        this.observer.r();
        this.observer.f();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final C2498l getScope() {
        return this.scope;
    }

    public final void j(boolean z11) {
        this.knownDirty = z11;
    }

    @Override // kotlin.InterfaceC3836g4
    public void d() {
    }
}
