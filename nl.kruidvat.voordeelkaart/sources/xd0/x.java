package xd0;

import android.app.Application;
import android.content.Context;
import androidx.view.C1387b;
import androidx.view.e1;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.UserRepository;
import com.ovolab.asw.consumer2.UserState;
import com.ovolab.asw.consumer2.app.versioning.VersionChecker;
import com.ovolab.asw.consumer2.app.versioning.VersionCheckerExtKt;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.network.OAuthManager;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.ext.OAuthManagerExtKt;
import com.ovolab.waiting_room.manager.WaitingRoomManagerState;
import f10.WaitingRoomConfiguration;
import f70.b2;
import f70.o0;
import gk0.y;
import i70.b0;
import i70.p0;
import i70.r0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.service.KruidvatFirebaseMessagingService;

/* JADX INFO: compiled from: SplashViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0004')TUB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u0010J\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u0010J\r\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u0010J\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u0010J\u000f\u0010\u001d\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001d\u0010\u0010J\r\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u0010J\r\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010\u0010J\r\u0010 \u001a\u00020\f¢\u0006\u0004\b \u0010\u0010J\u001d\u0010%\u001a\u00020\f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001a\u00107\u001a\b\u0012\u0004\u0012\u000204038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001d\u0010;\u001a\b\u0012\u0004\u0012\u000204038\u0006¢\u0006\f\n\u0004\b8\u00106\u001a\u0004\b9\u0010:R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020<038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00106R\u001d\u0010E\u001a\b\u0012\u0004\u0012\u00020@0?8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\"\u0010L\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020N0M8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R¨\u0006V"}, d2 = {"Lxd0/x;", "Landroidx/lifecycle/b;", "Landroid/app/Application;", "application", "Lnl/kruidvat/customer/utils/n;", "connectivityHandler", "Lcom/ovolab/waiting_room/manager/a;", "waitingRoomManager", "<init>", "(Landroid/app/Application;Lnl/kruidvat/customer/utils/n;Lcom/ovolab/waiting_room/manager/a;)V", "Landroid/content/Context;", "context", "Ll30/j0;", m20.a.f49006c, "(Landroid/content/Context;)V", "B", "()V", "C", "", "code", "", "K", "(Ljava/lang/Integer;)Z", "M", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "O", "T", "Q", "E", "s", m20.a.f49005b, "N", "R", "Lf10/a;", "configuration", "Lf70/o0;", "scope", "I", "(Lf10/a;Lf70/o0;)V", "c", "Landroid/app/Application;", "d", "Lnl/kruidvat/customer/utils/n;", "e", "Lcom/ovolab/waiting_room/manager/a;", "getWaitingRoomManager", "()Lcom/ovolab/waiting_room/manager/a;", "Lf70/b2;", "f", "Lf70/b2;", "job", "Li70/b0;", "Lxd0/x$d;", "g", "Li70/b0;", "_uiState", "h", "G", "()Li70/b0;", "uiState", "Lxd0/x$b;", "i", "_queueUiState", "Li70/p0;", "Lcom/ovolab/waiting_room/manager/WaitingRoomManagerState;", "j", "Li70/p0;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "()Li70/p0;", "waitingRoomState", "k", "Z", "J", "()Z", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Z)V", "isAuthBeenTried", "Li70/g;", "Lxd0/x$c;", "l", "Li70/g;", "F", "()Li70/g;", "splashNavigation", "b", "a", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x extends C1387b {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Application application;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final nl.kruidvat.customer.utils.n connectivityHandler;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final com.ovolab.waiting_room.manager.a waitingRoomManager;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private b2 job;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final b0<d> _uiState;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final b0<d> uiState;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final b0<QueueUiState> _queueUiState;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final p0<WaitingRoomManagerState> waitingRoomState;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean isAuthBeenTried;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final i70.g<c> splashNavigation;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: SplashViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lxd0/x$a;", "", "<init>", "(Ljava/lang/String;I)V", "SHOW_QUEUE", "LOYALTY", "SKIP_QUEUE", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a SHOW_QUEUE = new a("SHOW_QUEUE", 0);
        public static final a LOYALTY = new a("LOYALTY", 1);
        public static final a SKIP_QUEUE = new a("SKIP_QUEUE", 2);

        static {
            a[] aVarArrA = a();
            $VALUES = aVarArrA;
            $ENTRIES = r30.b.a(aVarArrA);
        }

        private a(String str, int i11) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{SHOW_QUEUE, LOYALTY, SKIP_QUEUE};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: xd0.x$b, reason: from toString */
    /* JADX INFO: compiled from: SplashViewModel.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJJ\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u0003\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lxd0/x$b;", "", "", "isQueueShown", "Lxd0/x$a;", "queueState", "Lm10/e;", "result", "", "timestamp", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "<init>", "(ZLxd0/x$a;Lm10/e;Ljava/lang/Long;Lcom/ovolab/asw/consumer2/network/model/user/User;)V", "a", "(ZLxd0/x$a;Lm10/e;Ljava/lang/Long;Lcom/ovolab/asw/consumer2/network/model/user/User;)Lxd0/x$b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "()Z", "b", "Lxd0/x$a;", "getQueueState", "()Lxd0/x$a;", "c", "Ljava/lang/Long;", "getTimestamp", "()Ljava/lang/Long;", "d", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "getUser", "()Lcom/ovolab/asw/consumer2/network/model/user/User;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class QueueUiState {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isQueueShown;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final a queueState;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final Long timestamp;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final User user;

        public QueueUiState() {
            this(false, null, null, null, null, 31, null);
        }

        public static /* synthetic */ QueueUiState b(QueueUiState queueUiState, boolean z11, a aVar, m10.e eVar, Long l11, User user, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                z11 = queueUiState.isQueueShown;
            }
            if ((i11 & 2) != 0) {
                aVar = queueUiState.queueState;
            }
            if ((i11 & 4) != 0) {
                queueUiState.getClass();
                eVar = null;
            }
            if ((i11 & 8) != 0) {
                l11 = queueUiState.timestamp;
            }
            if ((i11 & 16) != 0) {
                user = queueUiState.user;
            }
            User user2 = user;
            m10.e eVar2 = eVar;
            return queueUiState.a(z11, aVar, eVar2, l11, user2);
        }

        public final QueueUiState a(boolean isQueueShown, a queueState, m10.e result, Long timestamp, User user) {
            return new QueueUiState(isQueueShown, queueState, result, timestamp, user);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QueueUiState)) {
                return false;
            }
            QueueUiState queueUiState = (QueueUiState) other;
            return this.isQueueShown == queueUiState.isQueueShown && this.queueState == queueUiState.queueState && kotlin.jvm.internal.s.e(null, null) && kotlin.jvm.internal.s.e(this.timestamp, queueUiState.timestamp) && kotlin.jvm.internal.s.e(this.user, queueUiState.user);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.isQueueShown) * 31;
            a aVar = this.queueState;
            int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 961;
            Long l11 = this.timestamp;
            int iHashCode3 = (iHashCode2 + (l11 == null ? 0 : l11.hashCode())) * 31;
            User user = this.user;
            return iHashCode3 + (user != null ? user.hashCode() : 0);
        }

        public String toString() {
            return "QueueUiState(isQueueShown=" + this.isQueueShown + ", queueState=" + this.queueState + ", result=" + ((Object) null) + ", timestamp=" + this.timestamp + ", user=" + this.user + ")";
        }

        public QueueUiState(boolean z11, a aVar, m10.e eVar, Long l11, User user) {
            this.isQueueShown = z11;
            this.queueState = aVar;
            this.timestamp = l11;
            this.user = user;
        }

        /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
            java.lang.NullPointerException
            */
        public /* synthetic */ QueueUiState(boolean r2, xd0.x.a r3, m10.e r4, java.lang.Long r5, com.ovolab.asw.consumer2.network.model.user.User r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
            /*
                r1 = this;
                r8 = r7 & 1
                if (r8 == 0) goto L5
                r2 = 0
            L5:
                r8 = r7 & 2
                r0 = 0
                if (r8 == 0) goto Lb
                r3 = r0
            Lb:
                r8 = r7 & 4
                if (r8 == 0) goto L10
                r4 = r0
            L10:
                r8 = r7 & 8
                if (r8 == 0) goto L15
                r5 = r0
            L15:
                r7 = r7 & 16
                if (r7 == 0) goto L20
                r8 = r0
                r6 = r4
                r7 = r5
                r4 = r2
                r5 = r3
                r3 = r1
                goto L26
            L20:
                r8 = r6
                r7 = r5
                r5 = r3
                r6 = r4
                r3 = r1
                r4 = r2
            L26:
                r3.<init>(r4, r5, r6, r7, r8)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: xd0.x.QueueUiState.<init>(boolean, xd0.x$a, m10.e, java.lang.Long, com.ovolab.asw.consumer2.network.model.user.User, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }
    }

    /* JADX INFO: compiled from: SplashViewModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lxd0/x$c;", "", "<init>", "()V", "d", "c", "a", "b", "Lxd0/x$c$a;", "Lxd0/x$c$b;", "Lxd0/x$c$c;", "Lxd0/x$c$d;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static abstract class c {

        /* JADX INFO: renamed from: xd0.x$c$a, reason: from toString */
        /* JADX INFO: compiled from: SplashViewModel.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lxd0/x$c$a;", "Lxd0/x$c;", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/user/User;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "()Lcom/ovolab/asw/consumer2/network/model/user/User;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* data */ class ShowLoyaltyQueue extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            private final User user;

            public ShowLoyaltyQueue(User user) {
                super(null);
                this.user = user;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final User getUser() {
                return this.user;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ShowLoyaltyQueue) && kotlin.jvm.internal.s.e(this.user, ((ShowLoyaltyQueue) other).user);
            }

            public int hashCode() {
                User user = this.user;
                if (user == null) {
                    return 0;
                }
                return user.hashCode();
            }

            public String toString() {
                return "ShowLoyaltyQueue(user=" + this.user + ")";
            }
        }

        /* JADX INFO: compiled from: SplashViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lxd0/x$c$b;", "Lxd0/x$c;", "<init>", "()V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class b extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f87293a = new b();

            private b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: xd0.x$c$c, reason: collision with other inner class name and from toString */
        /* JADX INFO: compiled from: SplashViewModel.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lxd0/x$c$c;", "Lxd0/x$c;", "Lcom/ovolab/waiting_room/manager/WaitingRoomManagerState$e;", "result", "<init>", "(Lcom/ovolab/waiting_room/manager/WaitingRoomManagerState$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/ovolab/waiting_room/manager/WaitingRoomManagerState$e;", "getResult", "()Lcom/ovolab/waiting_room/manager/WaitingRoomManagerState$e;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* data */ class ShowQueue extends c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final int f87294b = WaitingRoomManagerState.Waiting.f21571c;

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            private final WaitingRoomManagerState.Waiting result;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowQueue(WaitingRoomManagerState.Waiting result) {
                super(null);
                kotlin.jvm.internal.s.i(result, "result");
                this.result = result;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ShowQueue) && kotlin.jvm.internal.s.e(this.result, ((ShowQueue) other).result);
            }

            public int hashCode() {
                return this.result.hashCode();
            }

            public String toString() {
                return "ShowQueue(result=" + this.result + ")";
            }
        }

        /* JADX INFO: compiled from: SplashViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lxd0/x$c$d;", "Lxd0/x$c;", "<init>", "()V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class d extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final d f87296a = new d();

            private d() {
                super(null);
            }
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: SplashViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lxd0/x$d;", "", "<init>", "(Ljava/lang/String;I)V", "Success", "Loading", "AuthFail", "ServerError", "Offline", "Maintenance", "ShowWaitingRoom", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ d[] $VALUES;
        public static final d Success = new d("Success", 0);
        public static final d Loading = new d("Loading", 1);
        public static final d AuthFail = new d("AuthFail", 2);
        public static final d ServerError = new d("ServerError", 3);
        public static final d Offline = new d("Offline", 4);
        public static final d Maintenance = new d("Maintenance", 5);
        public static final d ShowWaitingRoom = new d("ShowWaitingRoom", 6);

        static {
            d[] dVarArrA = a();
            $VALUES = dVarArrA;
            $ENTRIES = r30.b.a(dVarArrA);
        }

        private d(String str, int i11) {
        }

        private static final /* synthetic */ d[] a() {
            return new d[]{Success, Loading, AuthFail, ServerError, Offline, Maintenance, ShowWaitingRoom};
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: SplashViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.splash.SplashViewModel$authGuestUser$2", f = "SplashViewModel.kt", l = {180}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f87297a;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return x.this.new e(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object value2;
            Object value3;
            Object objF = q30.b.f();
            int i11 = this.f87297a;
            if (i11 == 0) {
                l30.v.b(obj);
                OAuthManager oauth = KVApp.INSTANCE.getOauth();
                this.f87297a = 1;
                obj = OAuthManager.getGuestToken$default(oauth, false, this, 1, null);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            ResponseApi responseApi = (ResponseApi) obj;
            y response = responseApi.getResponse();
            Integer numD = response != null ? kotlin.coroutines.jvm.internal.b.d(response.b()) : null;
            com.google.firebase.c cVar = com.google.firebase.c.f18974a;
            ou.h.a(cVar).d("authGuestUser: success: " + responseApi.isSuccessful() + " code: " + numD);
            if (responseApi.isSuccessful()) {
                x.this._uiState.setValue(d.Success);
            } else if (x.this.L(numD)) {
                b0 b0Var = x.this._uiState;
                do {
                    value3 = b0Var.getValue();
                } while (!b0Var.d(value3, d.Maintenance));
            } else if (x.this.M(numD)) {
                ou.h.a(cVar).d("authGuestUser display server error");
                b0 b0Var2 = x.this._uiState;
                do {
                    value2 = b0Var2.getValue();
                } while (!b0Var2.d(value2, d.ServerError));
            } else {
                ou.h.a(cVar).d("authGuestUser display auth fail");
                b0 b0Var3 = x.this._uiState;
                do {
                    value = b0Var3.getValue();
                } while (!b0Var3.d(value, d.AuthFail));
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SplashViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.splash.SplashViewModel$authLoggedUser$2", f = "SplashViewModel.kt", l = {215}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f87299a;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return x.this.new f(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0042 A[Catch: all -> 0x004b, TryCatch #2 {all -> 0x004b, blocks: (B:17:0x003a, B:19:0x0042, B:23:0x0050, B:25:0x0096, B:26:0x00a8, B:28:0x00b0, B:29:0x00b6, B:35:0x00cc, B:37:0x00d4, B:38:0x0102, B:39:0x0108, B:42:0x0118, B:43:0x0127, B:14:0x0033), top: B:57:0x0033 }] */
        /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0096 A[Catch: all -> 0x004b, TryCatch #2 {all -> 0x004b, blocks: (B:17:0x003a, B:19:0x0042, B:23:0x0050, B:25:0x0096, B:26:0x00a8, B:28:0x00b0, B:29:0x00b6, B:35:0x00cc, B:37:0x00d4, B:38:0x0102, B:39:0x0108, B:42:0x0118, B:43:0x0127, B:14:0x0033), top: B:57:0x0033 }] */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00a8 A[Catch: all -> 0x004b, TryCatch #2 {all -> 0x004b, blocks: (B:17:0x003a, B:19:0x0042, B:23:0x0050, B:25:0x0096, B:26:0x00a8, B:28:0x00b0, B:29:0x00b6, B:35:0x00cc, B:37:0x00d4, B:38:0x0102, B:39:0x0108, B:42:0x0118, B:43:0x0127, B:14:0x0033), top: B:57:0x0033 }] */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 348
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: xd0.x.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g implements i70.g<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i70.g f87301a;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i70.h f87302a;

            /* JADX INFO: renamed from: xd0.x$g$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.splash.SplashViewModel$special$$inlined$filterIsInstance$1$2", f = "SplashViewModel.kt", l = {50}, m = "emit", v = 1)
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C1283a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f87303a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f87304b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f87305c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                Object f87306d;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                Object f87308f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                Object f87309g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                int f87310h;

                public C1283a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f87303a = obj;
                    this.f87304b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(i70.h hVar) {
                this.f87302a = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // i70.h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof xd0.x.g.a.C1283a
                    if (r0 == 0) goto L13
                    r0 = r6
                    xd0.x$g$a$a r0 = (xd0.x.g.a.C1283a) r0
                    int r1 = r0.f87304b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f87304b = r1
                    goto L18
                L13:
                    xd0.x$g$a$a r0 = new xd0.x$g$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f87303a
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f87304b
                    r3 = 1
                    if (r2 == 0) goto L39
                    if (r2 != r3) goto L31
                    java.lang.Object r5 = r0.f87309g
                    i70.h r5 = (i70.h) r5
                    java.lang.Object r5 = r0.f87306d
                    xd0.x$g$a$a r5 = (xd0.x.g.a.C1283a) r5
                    l30.v.b(r6)
                    goto L66
                L31:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L39:
                    l30.v.b(r6)
                    i70.h r6 = r4.f87302a
                    boolean r2 = r5 instanceof com.ovolab.asw.consumer2.UserState.Result
                    if (r2 == 0) goto L66
                    java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r5)
                    r0.f87305c = r2
                    java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r0)
                    r0.f87306d = r2
                    java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r5)
                    r0.f87308f = r2
                    java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r6)
                    r0.f87309g = r2
                    r2 = 0
                    r0.f87310h = r2
                    r0.f87304b = r3
                    java.lang.Object r5 = r6.emit(r5, r0)
                    if (r5 != r1) goto L66
                    return r1
                L66:
                    l30.j0 r5 = l30.j0.f45804a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: xd0.x.g.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public g(i70.g gVar) {
            this.f87301a = gVar;
        }

        @Override // i70.g
        public Object collect(i70.h<? super Object> hVar, Continuation continuation) {
            Object objCollect = this.f87301a.collect(new a(hVar), continuation);
            return objCollect == q30.b.f() ? objCollect : j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SplashViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.splash.SplashViewModel$splashNavigation$1", f = "SplashViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lxd0/x$d;", "uiState", "Lcom/ovolab/waiting_room/manager/WaitingRoomManagerState;", "waitingRoomState", "", "isOneTrustStarted", "Lcom/ovolab/asw/consumer2/UserState$Result;", "user", "Lxd0/x$c;", "<anonymous>", "(Lxd0/x$d;Lcom/ovolab/waiting_room/manager/WaitingRoomManagerState;ZLcom/ovolab/asw/consumer2/UserState$Result;)Lxd0/x$c;"}, k = 3, mv = {2, 2, 0})
    static final class h extends kotlin.coroutines.jvm.internal.m implements z30.s<d, WaitingRoomManagerState, Boolean, UserState.Result, Continuation<? super c>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f87311a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f87312b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f87313c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ boolean f87314d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f87315e;

        h(Continuation<? super h> continuation) {
            super(5, continuation);
        }

        public final Object c(d dVar, WaitingRoomManagerState waitingRoomManagerState, boolean z11, UserState.Result result, Continuation<? super c> continuation) {
            h hVar = x.this.new h(continuation);
            hVar.f87312b = dVar;
            hVar.f87313c = waitingRoomManagerState;
            hVar.f87314d = z11;
            hVar.f87315e = result;
            return hVar.invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            d dVar = (d) this.f87312b;
            WaitingRoomManagerState waitingRoomManagerState = (WaitingRoomManagerState) this.f87313c;
            boolean z11 = this.f87314d;
            UserState.Result result = (UserState.Result) this.f87315e;
            q30.b.f();
            if (this.f87311a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (!z11) {
                return c.d.f87296a;
            }
            if (waitingRoomManagerState instanceof WaitingRoomManagerState.Waiting) {
                x.this.Q();
                User user = result.getUser();
                return user != null ? kotlin.jvm.internal.s.e(user.getLoyalty(), kotlin.coroutines.jvm.internal.b.a(true)) : false ? new c.ShowLoyaltyQueue(result.getUser()) : new c.ShowQueue((WaitingRoomManagerState.Waiting) waitingRoomManagerState);
            }
            if (dVar == d.Success) {
                return c.b.f87293a;
            }
            if (!(waitingRoomManagerState instanceof WaitingRoomManagerState.d) && !(waitingRoomManagerState instanceof WaitingRoomManagerState.Error)) {
                return c.d.f87296a;
            }
            if (x.this.getIsAuthBeenTried()) {
                return c.d.f87296a;
            }
            x.this.P(true);
            x.this.T();
            return c.d.f87296a;
        }

        @Override // z30.s
        public /* bridge */ /* synthetic */ Object y(d dVar, WaitingRoomManagerState waitingRoomManagerState, Boolean bool, UserState.Result result, Continuation<? super c> continuation) {
            return c(dVar, waitingRoomManagerState, bool.booleanValue(), result, continuation);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Application application, nl.kruidvat.customer.utils.n connectivityHandler, com.ovolab.waiting_room.manager.a waitingRoomManager) {
        super(application);
        kotlin.jvm.internal.s.i(application, "application");
        kotlin.jvm.internal.s.i(connectivityHandler, "connectivityHandler");
        kotlin.jvm.internal.s.i(waitingRoomManager, "waitingRoomManager");
        this.application = application;
        this.connectivityHandler = connectivityHandler;
        this.waitingRoomManager = waitingRoomManager;
        b0<d> b0VarA = r0.a(d.Loading);
        this._uiState = b0VarA;
        this.uiState = b0VarA;
        this._queueUiState = r0.a(new QueueUiState(false, null, null, null, null, 31, null));
        p0<WaitingRoomManagerState> p0VarK = waitingRoomManager.k();
        this.waitingRoomState = p0VarK;
        this.splashNavigation = i70.i.q(i70.i.l(b0VarA, p0VarK, pe0.b.f61408a.i(), new g(UserRepository.INSTANCE.getUserState()), new h(null)));
    }

    private final void B() {
        b0<d> b0Var = this._uiState;
        while (!b0Var.d(b0Var.getValue(), d.Loading)) {
        }
        this.job = f70.k.d(e1.a(this), f70.e1.c(), null, new e(null), 2, null);
    }

    private final void C() {
        b0<d> b0Var = this._uiState;
        while (!b0Var.d(b0Var.getValue(), d.Loading)) {
        }
        this.job = f70.k.d(e1.a(this), f70.e1.c(), null, new f(null), 2, null);
    }

    private final void D(Context context) {
        VersionCheckerExtKt.checkAppVersion$default(context, (VersionChecker.Events) null, true, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean K(Integer code) {
        return code != null && code.intValue() == 401;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean L(Integer code) {
        return code != null && code.intValue() == 503;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean M(Integer code) {
        return code != null && code.intValue() == 500;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O() {
        KruidvatFirebaseMessagingService.INSTANCE.b(KVApp.INSTANCE.get());
    }

    public final void E() {
        this.isAuthBeenTried = false;
        b0<QueueUiState> b0Var = this._queueUiState;
        do {
        } while (!b0Var.d(b0Var.getValue(), new QueueUiState(false, null, null, null, null, 31, null)));
    }

    public final i70.g<c> F() {
        return this.splashNavigation;
    }

    public final b0<d> G() {
        return this.uiState;
    }

    public final p0<WaitingRoomManagerState> H() {
        return this.waitingRoomState;
    }

    public final void I(WaitingRoomConfiguration configuration, o0 scope) {
        kotlin.jvm.internal.s.i(configuration, "configuration");
        kotlin.jvm.internal.s.i(scope, "scope");
        this.waitingRoomManager.l(configuration, scope);
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final boolean getIsAuthBeenTried() {
        return this.isAuthBeenTried;
    }

    public final void N() {
        this.waitingRoomManager.m();
    }

    public final void P(boolean z11) {
        this.isAuthBeenTried = z11;
    }

    public final void Q() {
        QueueUiState value;
        b0<QueueUiState> b0Var = this._queueUiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, QueueUiState.b(value, true, null, null, null, null, 30, null)));
    }

    public final void R() {
        b0<d> b0Var = this._uiState;
        while (!b0Var.d(b0Var.getValue(), d.ShowWaitingRoom)) {
        }
    }

    public final void S() {
        this.waitingRoomManager.i();
    }

    public final void T() {
        Context applicationContext = this.application.getApplicationContext();
        boolean zIsLoggedUser = OAuthManagerExtKt.isLoggedUser(applicationContext);
        lk0.a.INSTANCE.a("tryAuth isLoggedUser " + zIsLoggedUser, new Object[0]);
        if (!kotlin.jvm.internal.s.e(this.connectivityHandler.d().getValue().getConnectionState(), "CONNECTED")) {
            ou.h.a(com.google.firebase.c.f18974a).d("TryAuth display offline");
            b0<d> b0Var = this._uiState;
            while (!b0Var.d(b0Var.getValue(), d.Offline)) {
            }
            lk0.a.INSTANCE.a("tryAuth offline", new Object[0]);
            return;
        }
        kotlin.jvm.internal.s.f(applicationContext);
        D(applicationContext);
        ou.h.a(com.google.firebase.c.f18974a).d("TryAuth isLoggedUser: " + zIsLoggedUser);
        if (zIsLoggedUser) {
            C();
        } else {
            B();
        }
    }

    @Override // androidx.view.d1
    protected void s() {
        super.s();
        b2 b2Var = this.job;
        if (b2Var != null) {
            b2.a.a(b2Var, null, 1, null);
        }
    }
}
