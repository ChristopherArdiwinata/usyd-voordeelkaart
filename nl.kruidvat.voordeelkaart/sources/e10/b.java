package e10;

import android.webkit.JavascriptInterface;
import com.adyen.threeds2.R;
import com.ovolab.waiting_room.networking.service.data.QueueStatusPayload;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import org.json.JSONException;

/* JADX INFO: compiled from: waitingRoom.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\u000eB\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Le10/b;", "", "Lkotlin/Function0;", "Ll30/j0;", "onQueuePassed", "<init>", "(Lz30/a;)V", "", "body", "postMessage", "(Ljava/lang/String;)V", "", "c", "()Z", "a", "Lz30/a;", "b", "Z", "queuePassed", "waiting-room_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f24634d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z30.a<j0> onQueuePassed;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean queuePassed;

    /* JADX WARN: Multi-variable type inference failed */
    public b() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 b() {
        return j0.f45804a;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getQueuePassed() {
        return this.queuePassed;
    }

    @JavascriptInterface
    public final void postMessage(String body) {
        QueueStatusPayload queueStatusPayloadA;
        if (body != null) {
            try {
                queueStatusPayloadA = k10.c.a(body);
            } catch (JSONException e11) {
                e11.printStackTrace();
                this.onQueuePassed.invoke();
                return;
            }
        } else {
            queueStatusPayloadA = null;
        }
        if (!(queueStatusPayloadA != null ? s.e(queueStatusPayloadA.getWrEnabled(), Boolean.FALSE) : false)) {
            if ((queueStatusPayloadA != null ? queueStatusPayloadA.getWrEnabled() : null) != null && s.e(queueStatusPayloadA.getStatus(), "waiting")) {
                return;
            }
        }
        this.queuePassed = true;
        this.onQueuePassed.invoke();
    }

    public b(z30.a<j0> onQueuePassed) {
        s.i(onQueuePassed, "onQueuePassed");
        this.onQueuePassed = onQueuePassed;
    }

    public /* synthetic */ b(z30.a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new z30.a() { // from class: e10.a
            @Override // z30.a
            public final Object invoke() {
                return b.b();
            }
        } : aVar);
    }
}
