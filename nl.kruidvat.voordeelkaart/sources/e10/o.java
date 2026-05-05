package e10;

import androidx.view.d1;
import com.adyen.threeds2.R;
import com.ovolab.waiting_room.manager.WaitingRoomManagerState;
import i70.p0;
import kj0.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o0;

/* JADX INFO: compiled from: WaitingRoomViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0004R\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Le10/o;", "Landroidx/lifecycle/d1;", "Lkj0/a;", "<init>", "()V", "Ll30/j0;", "s", "Lcom/ovolab/waiting_room/manager/a;", "b", "Ll30/m;", "t", "()Lcom/ovolab/waiting_room/manager/a;", "manager", "Li70/p0;", "Lcom/ovolab/waiting_room/manager/WaitingRoomManagerState;", "c", "Li70/p0;", "getState", "()Li70/p0;", "state", "waiting-room_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o extends d1 implements kj0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l30.m manager = l30.n.a(ck0.b.f13105a.b(), new a(this, null, null));

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p0<WaitingRoomManagerState> state = t().k();

    /* JADX INFO: compiled from: KoinComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements z30.a<com.ovolab.waiting_room.manager.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kj0.a f24684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f24685b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f24686c;

        public a(kj0.a aVar, uj0.a aVar2, z30.a aVar3) {
            this.f24684a = aVar;
            this.f24685b = aVar2;
            this.f24686c = aVar3;
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [com.ovolab.waiting_room.manager.a, java.lang.Object] */
        @Override // z30.a
        public final com.ovolab.waiting_room.manager.a invoke() {
            kj0.a aVar = this.f24684a;
            return (aVar instanceof kj0.b ? ((kj0.b) aVar).e() : aVar.h().getScopeRegistry().getRootScope()).b(o0.c(com.ovolab.waiting_room.manager.a.class), this.f24685b, this.f24686c);
        }
    }

    private final com.ovolab.waiting_room.manager.a t() {
        return (com.ovolab.waiting_room.manager.a) this.manager.getValue();
    }

    @Override // kj0.a
    public /* bridge */ jj0.a h() {
        return a.C0639a.a(this);
    }

    @Override // androidx.view.d1
    protected void s() {
        super.s();
        t().h();
    }
}
