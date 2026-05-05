package i10;

import com.adyen.threeds2.R;
import gk0.y;
import k10.CheckQueueData;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: WaitingRoomRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Li10/a;", "", "Lj10/a;", "waitingRoomService", "<init>", "(Lj10/a;)V", "", "baseUrl", "siteId", "language", "Lgk0/y;", "Lk10/a;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lj10/a;", "waiting-room_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final j10.a waitingRoomService;

    public a(j10.a waitingRoomService) {
        s.i(waitingRoomService, "waitingRoomService");
        this.waitingRoomService = waitingRoomService;
    }

    public final Object a(String str, String str2, String str3, Continuation<? super y<CheckQueueData>> continuation) {
        return this.waitingRoomService.a("https://" + str + "/wroom-api/" + str2 + "/check-queue", str3, continuation);
    }
}
